# Configuration of podman for this board. Our files replace those of meta-virtualization.
FILESEXTRAPATHS:prepend := "${THISDIR}/files:"

SRC_URI += "file://50-am64xx.conf"

do_install:append() {
    install -D -m 0644 ${UNPACKDIR}/50-am64xx.conf ${D}${sysconfdir}/containers/containers.conf.d/50-am64xx.conf
}
