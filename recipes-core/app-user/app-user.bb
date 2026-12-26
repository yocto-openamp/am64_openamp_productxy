SUMMARY = "User 'app' with ssh key login and passwordless sudo"
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/MIT;md5=0835ade698e0bcf8506ecda2f7b4f302"

SRC_URI = " \
    file://10-app-user.conf \
    file://sudoers-app \
    file://app-home.conf \
    file://app-home-setup.service \
"

S = "${UNPACKDIR}"

inherit useradd systemd

# Public ssh keys which may log in as 'app', separated by ';'.
# Set it in build/conf/local.conf: the keys are personal and do not belong into this repo.
APP_AUTHORIZED_KEYS ?= ""

# Fixed ids: /home/app is shared by RAUC system A and B, so both have to agree.
APP_UID = "1000"
APP_GID = "1000"

# Hardcoded password 'secret', for the serial console. ssh only accepts keys,
# see files/10-app-user.conf.
# Created with: openssl passwd -6 -salt appuser secret   ('$' escaped as '\$')
APP_PASSWORD_HASH = "\$6\$appuser\$cM549fCfHDCN9sIC8NZyAqBnaxb9BLQmt8WFvqindiqM1l7Avu0N5NLBP3rRg9ZunQuEyQHD3vq6snPftFkrP/"

USERADD_PACKAGES = "${PN}"
GROUPADD_PARAM:${PN} = "--gid ${APP_GID} app"
USERADD_PARAM:${PN} = "--uid ${APP_UID} --gid app --home-dir /home/app --no-create-home --shell /bin/bash --password '${APP_PASSWORD_HASH}' app"

# Only RAUC builds have a separate partition for /home/app.
SYSTEMD_SERVICE:${PN} = "${@bb.utils.contains('DISTRO_FEATURES', 'rauc', 'app-home-setup.service', '', d)}"

do_install() {
    # Used directly without RAUC, and as fallback if the partition does not mount.
    install -d -m 0750 ${D}/home/app
    install -m 0644 ${STAGING_DIR_TARGET}${sysconfdir}/skel/.profile ${D}/home/app/.profile
    install -m 0644 ${STAGING_DIR_TARGET}${sysconfdir}/skel/.bashrc ${D}/home/app/.bashrc
    chown -R app:app ${D}/home/app

    # Outside of /home/app: login works even if the partition does not mount.
    install -d ${D}${sysconfdir}/ssh/authorized_keys
    echo "${APP_AUTHORIZED_KEYS}" | tr ';' '\n' | sed 's/^ *//' > ${D}${sysconfdir}/ssh/authorized_keys/app
    chmod 0644 ${D}${sysconfdir}/ssh/authorized_keys/app
    install -D -m 0600 ${UNPACKDIR}/10-app-user.conf ${D}${sysconfdir}/ssh/sshd_config.d/10-app-user.conf

    # Same directory mode as in the sudo package
    install -d -m 0750 ${D}${sysconfdir}/sudoers.d
    install -m 0440 ${UNPACKDIR}/sudoers-app ${D}${sysconfdir}/sudoers.d/app

    if ${@bb.utils.contains('DISTRO_FEATURES', 'rauc', 'true', 'false', d)}; then
        install -D -m 0644 ${UNPACKDIR}/app-home.conf ${D}${datadir}/app-user/app-home.conf
        install -D -m 0644 ${UNPACKDIR}/app-home-setup.service ${D}${systemd_system_unitdir}/app-home-setup.service
    fi

    if ! grep -qE '^(ssh|ecdsa|sk)-' ${D}${sysconfdir}/ssh/authorized_keys/app; then
        bbwarn "APP_AUTHORIZED_KEYS is not set in conf/local.conf: ssh login as 'app' will not work."
    fi
}

FILES:${PN} += "/home/app ${datadir}/app-user"

RDEPENDS:${PN} = "bash sudo-sudo"
