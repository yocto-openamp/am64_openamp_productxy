SUMMARY = "Fixed ssh host key: the fingerprint survives reflashing and RAUC updates"
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/MIT;md5=0835ade698e0bcf8506ecda2f7b4f302"

# Absolute path of the private key. Set it in build/conf/local.conf: the key does not belong into this repo.
# ECDSA is the only type used by sshd_config of this BSP.
SSH_HOST_ECDSA_KEY_FILE ?= ""

SRC_URI = "${@'file://' + d.getVar('SSH_HOST_ECDSA_KEY_FILE') if d.getVar('SSH_HOST_ECDSA_KEY_FILE') else ''}"

S = "${UNPACKDIR}"

do_install() {
    install -d ${D}${sysconfdir}/ssh
    if [ -n "${SSH_HOST_ECDSA_KEY_FILE}" ]; then
        # sshd_check_keys only generates a key if this file is missing
        install -m 0600 "${UNPACKDIR}${SSH_HOST_ECDSA_KEY_FILE}" ${D}${sysconfdir}/ssh/ssh_host_ecdsa_key
    else
        bbwarn "SSH_HOST_ECDSA_KEY_FILE is not set in conf/local.conf: every new system gets its own ssh fingerprint."
    fi
}

PACKAGE_ARCH = "${MACHINE_ARCH}"

# Without a key, the image still has to build
ALLOW_EMPTY:${PN} = "1"
