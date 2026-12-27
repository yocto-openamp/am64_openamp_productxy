SUMMARY = "Docker engine and client, official static binaries"
DESCRIPTION = "Building docker-moby or podman from source requires the Go toolchain (podman also Rust)."
HOMEPAGE = "https://docs.docker.com/engine/install/binaries/"
LICENSE = "Apache-2.0"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/Apache-2.0;md5=89aea4e17d99a7cacdbeed46a0096b10"

SRC_URI = " \
    https://download.docker.com/linux/static/stable/aarch64/docker-${PV}.tgz \
    file://docker.service \
    file://daemon.json \
"
SRC_URI[sha256sum] = "99b00c61e432feedd1c723fb95c9d8b639e7d46948d527346764f467611d205f"

S = "${UNPACKDIR}/docker"

inherit systemd useradd

COMPATIBLE_HOST = "aarch64.*-linux"
INHIBIT_PACKAGE_STRIP = "1"
INHIBIT_PACKAGE_DEBUG_SPLIT = "1"
INSANE_SKIP:${PN} = "already-stripped ldflags"

# 'app' may use docker without sudo
DEPENDS = "app-user"
USERADD_PACKAGES = "${PN}"
GROUPADD_PARAM:${PN} = "--system docker"
GROUPMEMS_PARAM:${PN} = "--add app --group docker"

SYSTEMD_SERVICE:${PN} = "docker.service"

do_configure[noexec] = "1"
do_compile[noexec] = "1"

do_install() {
    install -d ${D}${bindir}
    install -m 0755 ${S}/* ${D}${bindir}/
    install -D -m 0644 ${UNPACKDIR}/docker.service ${D}${systemd_system_unitdir}/docker.service
    install -D -m 0644 ${UNPACKDIR}/daemon.json ${D}${sysconfdir}/docker/daemon.json
}

RDEPENDS:${PN} = "app-user ca-certificates iptables"
RCONFLICTS:${PN} = "docker-moby podman-docker"
