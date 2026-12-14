import java.io.IOException;
import java.io.OutputStream;
import java.io.StringReader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.KeyFactory;
import java.security.spec.X509EncodedKeySpec;
import java.time.Instant;
import java.util.Arrays;
import java.util.Base64;
import java.util.Date;
import org.bouncycastle.bcpg.ArmoredOutputStream;
import org.bouncycastle.bcpg.HashAlgorithmTags;
import org.bouncycastle.bcpg.PublicKeyAlgorithmTags;
import org.bouncycastle.bcpg.PublicKeyPacket;
import org.bouncycastle.bcpg.sig.KeyFlags;
import org.bouncycastle.crypto.digests.SHA384Digest;
import org.bouncycastle.crypto.io.DigestOutputStream;
import org.bouncycastle.openpgp.PGPException;
import org.bouncycastle.openpgp.PGPPrivateKey;
import org.bouncycastle.openpgp.PGPPublicKey;
import org.bouncycastle.openpgp.PGPSignature;
import org.bouncycastle.openpgp.PGPSignatureGenerator;
import org.bouncycastle.openpgp.PGPSignatureSubpacketGenerator;
import org.bouncycastle.openpgp.operator.PGPContentSigner;
import org.bouncycastle.openpgp.operator.jcajce.JcaPGPKeyConverter;
import org.bouncycastle.util.io.pem.PemReader;

/** Run by kms-sign with: public key PEM, key creation time, user ID, public key's output path, files to sign. */
class KmsSign {
    public static void main(String[] args) throws Exception {
        byte[] der = new PemReader(new StringReader(args[0])).readPemObject().getContent();
        PGPPublicKey key = new JcaPGPKeyConverter()
                .getPGPPublicKey(
                        PublicKeyPacket.VERSION_4,
                        PublicKeyAlgorithmTags.ECDSA,
                        KeyFactory.getInstance("EC").generatePublic(new X509EncodedKeySpec(der)),
                        Date.from(Instant.parse(args[1])));

        String user = args[2];
        var certification = generator(key, PGPSignature.POSITIVE_CERTIFICATION).generateCertification(user, key);
        write(args[3], PGPPublicKey.addCertification(key, user, certification).getEncoded());

        for (String file : Arrays.copyOfRange(args, 4, args.length)) {
            var generator = generator(key, PGPSignature.BINARY_DOCUMENT);
            generator.update(Files.readAllBytes(Path.of(file)));
            write(file + ".asc", generator.generate().getEncoded());
        }
    }

    static PGPSignatureGenerator generator(PGPPublicKey key, int type) throws PGPException {
        var generator = new PGPSignatureGenerator((unusedType, unusedKey) -> new KmsSigner(key, type), key);
        generator.init(type, new PGPPrivateKey(key.getKeyID(), key.getPublicKeyPacket(), null));
        var subpackets = new PGPSignatureSubpacketGenerator();
        subpackets.setIssuerFingerprint(false, key);
        if (type == PGPSignature.POSITIVE_CERTIFICATION) {
            subpackets.setKeyFlags(false, KeyFlags.CERTIFY_OTHER | KeyFlags.SIGN_DATA);
        }
        generator.setHashedSubpackets(subpackets.generate());
        return generator;
    }

    static void write(String path, byte[] packets) throws IOException {
        try (var file = Files.newOutputStream(Path.of(path));
                var armored = ArmoredOutputStream.builder().build(file)) {
            armored.write(packets);
        }
    }

    /** Makes one signature, with kms-sign's sign_digest. */
    static class KmsSigner implements PGPContentSigner {
        final PGPPublicKey key;
        final int type;
        final DigestOutputStream content = new DigestOutputStream(new SHA384Digest());
        byte[] digest;

        KmsSigner(PGPPublicKey key, int type) {
            this.key = key;
            this.type = type;
        }

        public byte[] getSignature() {
            String command = "sign_digest " + Base64.getEncoder().encodeToString(getDigest());
            try {
                Process process = new ProcessBuilder("bash", "-o", "pipefail", "-c", command)
                        .redirectError(ProcessBuilder.Redirect.INHERIT)
                        .start();
                byte[] signature = process.getInputStream().readAllBytes();
                if (process.waitFor() != 0) {
                    throw new IllegalStateException("Cloud KMS did not sign");
                }
                return signature;
            } catch (IOException | InterruptedException e) {
                throw new IllegalStateException(e);
            }
        }

        public byte[] getDigest() {
            if (digest == null) {
                digest = content.getDigest();
            }
            return digest;
        }

        public OutputStream getOutputStream() {
            return content;
        }

        public int getType() {
            return type;
        }

        public int getHashAlgorithm() {
            return HashAlgorithmTags.SHA384;
        }

        public int getKeyAlgorithm() {
            return key.getAlgorithm();
        }

        public long getKeyID() {
            return key.getKeyID();
        }
    }
}
