# syntax=docker/dockerfile:1
FROM debian:trixie-slim

RUN apt-get update && apt-get install -y --no-install-recommends \
  libxkbcommon0 \
  ca-certificates \
  ca-certificates-java \
  make \
  curl \
  git \
  openjdk-21-jdk-headless \
  unzip \
  libc++1 \
  vim \
  && apt-get clean autoclean

# TLS settings for programs with OpenSSL, GnuTLS, Node.js or Java. An older OpenSSL keeps the first list of groups, because it can't read the second.
RUN printf '%s\n' '[default]' 'config_diagnostics = 0' 'nodejs_conf = node' '[node]' 'ssl_conf = ssl' '[openssl_init]' 'ssl_conf = ssl' '[ssl]' 'system_default = tls' '[tls]' \
  'CipherString = DEFAULT:!kDHE:!kDHEPSK:!aDSS' \
  '1.Groups = P-384:P-521:P-256' \
  '2.Groups = secp384r1:secp384r1:?-secp384r1/?*X25519MLKEM768:?SecP384r1MLKEM1024/?P-521:?*P-384:?P-521:?none/?P-256:?P-256' \
  'SignatureAlgorithms = ECDSA+SHA256:ECDSA+SHA384:ECDSA+SHA512:rsa_pss_pss_sha256:rsa_pss_pss_sha384:rsa_pss_pss_sha512:RSA-PSS+SHA256:RSA-PSS+SHA384:RSA-PSS+SHA512:RSA+SHA256:RSA+SHA384:RSA+SHA512:?mldsa65:?mldsa87' \
  >> /etc/ssl/openssl.cnf \
  && mkdir -p /etc/gnutls \
  && printf '%s\n' '[overrides]' 'tls-disabled-kx = dhe-rsa' >> /etc/gnutls/config \
  && printf 'tls-disabled-group = group-%s\n' ffdhe2048 ffdhe3072 ffdhe4096 ffdhe6144 ffdhe8192 x25519 x448 >> /etc/gnutls/config \
  && printf 'insecure-sig = dsa-sha%s\n' 1 224 256 384 512 3-224 3-256 3-384 3-512 >> /etc/gnutls/config && printf 'insecure-sig = eddsa-ed%s\n' 25519 448 >> /etc/gnutls/config \
  && find /usr/lib/jvm -name java.security -exec sed -i 's/^jdk.tls.disabledAlgorithms=/&DiffieHellman, DSA, x25519, x448, Ed25519, Ed448, /' {} + \
  && mkdir -p ~/.config && echo 'proto = "-sftp,-scp,-rtmpe,-rtmpte"' >> ~/.config/curlrc

# Ensure UTF-8 encoding
ENV LANG=C.UTF-8
ENV LC_ALL=C.UTF-8

WORKDIR /workspace

COPY . /workspace
