# mDNS on end0 (X6): the board is reachable as <hostname>.local
FILESEXTRAPATHS:prepend := "${THISDIR}/${BPN}:"

SRC_URI += "file://end0-mdns.conf"

do_install:append() {
    install -D -m 0644 ${UNPACKDIR}/end0-mdns.conf ${D}${systemd_unitdir}/network/10-end0.network.d/mdns.conf
}
