SUMMARY = "uv: Python package and project manager, official static binary"
HOMEPAGE = "https://github.com/astral-sh/uv"
LICENSE = "Apache-2.0 | MIT"
LIC_FILES_CHKSUM = " \
    file://${COMMON_LICENSE_DIR}/Apache-2.0;md5=89aea4e17d99a7cacdbeed46a0096b10 \
    file://${COMMON_LICENSE_DIR}/MIT;md5=0835ade698e0bcf8506ecda2f7b4f302 \
"

SRC_URI = "https://github.com/astral-sh/uv/releases/download/${PV}/uv-aarch64-unknown-linux-musl.tar.gz"
SRC_URI[sha256sum] = "b2e6fd5c9810c7a510850c23d53b673c46c38cbdf88c20c20a4e2f2fcc6c699c"

S = "${UNPACKDIR}/uv-aarch64-unknown-linux-musl"

COMPATIBLE_HOST = "aarch64.*-linux"
INHIBIT_DEFAULT_DEPS = "1"
INHIBIT_PACKAGE_STRIP = "1"
INHIBIT_PACKAGE_DEBUG_SPLIT = "1"
INSANE_SKIP:${PN} = "already-stripped ldflags"

do_configure[noexec] = "1"
do_compile[noexec] = "1"

do_install() {
    install -d ${D}${bindir}
    install -m 0755 ${S}/uv ${S}/uvx ${D}${bindir}/
}
