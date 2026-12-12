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

# TLS settings for programs with OpenSSL, GnuTLS or Java
RUN printf '%s\n' '[default]' 'config_diagnostics = 0' '[openssl_init]' 'ssl_conf = ssl' '[ssl]' 'system_default = tls' '[tls]' \
  'CipherString = DEFAULT:!kDHE:!kDHEPSK:!aDSS' \
  'Groups = DEFAULT:-ffdhe2048:-ffdhe3072' \
  'SignatureAlgorithms = ECDSA+SHA256:ECDSA+SHA384:ECDSA+SHA512:ed25519:rsa_pss_pss_sha256:rsa_pss_pss_sha384:rsa_pss_pss_sha512:RSA-PSS+SHA256:RSA-PSS+SHA384:RSA-PSS+SHA512:RSA+SHA256:RSA+SHA384:RSA+SHA512:?mldsa65:?mldsa87' \
  >> /etc/ssl/openssl.cnf \
  && mkdir -p /etc/gnutls \
  && printf '%s\n' '[overrides]' 'tls-disabled-kx = dhe-rsa' >> /etc/gnutls/config \
  && printf 'tls-disabled-group = group-ffdhe%s\n' 2048 3072 4096 6144 8192 >> /etc/gnutls/config \
  && printf 'insecure-sig = dsa-sha%s\n' 1 224 256 384 512 3-224 3-256 3-384 3-512 >> /etc/gnutls/config \
  && find /usr/lib/jvm -name java.security -exec sed -i 's/^jdk.tls.disabledAlgorithms=/&DiffieHellman, DSA, /' {} + \
  && mkdir -p ~/.config && echo 'proto = "-sftp,-scp,-rtmpe,-rtmpte"' >> ~/.config/curlrc

# Ensure UTF-8 encoding
ENV LANG=C.UTF-8
ENV LC_ALL=C.UTF-8

WORKDIR /workspace

COPY . /workspace
