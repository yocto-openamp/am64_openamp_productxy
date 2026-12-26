# Upstream removed the 1.10.1 release and tag from GitHub, but PD26.1.0 still
# uses it. Buildroot mirrors the identical tarball (same sha256sum as in the
# meta-security recipe).
# Remove this file once the BSP uses a version which is available upstream.
MIRRORS:prepend = "https://github.com/tpm2-software/tpm2-pkcs11/.* https://sources.buildroot.net/tpm2-pkcs11/ \n "
