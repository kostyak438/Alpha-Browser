# Security

This is beta software. No independent security audit is claimed. Use the latest beta and keep Android System WebView updated. Do not rely on private mode to erase downloads or anonymize traffic.

Report security issues using the repository's **Security → Report a vulnerability** option if enabled. Otherwise request a private contact from the maintainer without publishing sensitive details. Do not include credentials, cookies or private URLs.

## Official release signing certificate (SHA-256)

`a404bc92cfda8880dacb7bc8c7c4c2c336de2bee63e270b4bee3b4edd9a710fc`

Verify using Android SDK Build Tools: `apksigner verify --print-certs Alpha-Browser-1.0.0.apk`. This fingerprint identifies the signer, not the contents of a particular file. Compare the file hash separately with SHA256SUMS.txt. Never commit certificates containing private keys, passwords or signing exports.
