# Additions for the OpenAMP evaluation on the phyCORE-AM64x.
#
# ti-rpmsg-char-examples: Linux side of the rpmsg char ping pong test
# (rpmsg_char_simple, rpmsg_char_benchmark), a subpackage of
# meta-ti-bsp/recipes-ti/ti-rpmsg-char/ti-rpmsg-char_git.bb.
IMAGE_INSTALL:append = " ti-rpmsg-char-examples"

# User 'app', see recipes-core/app-user.
IMAGE_INSTALL:append = " app-user"

# Fixed ssh host key, see recipes-core/ssh-host-key.
IMAGE_INSTALL:append = " ssh-host-key"

# Tools
IMAGE_INSTALL:append = " \
    binutils \
    curl \
    dnsmasq \
    dtc \
    file \
    git \
    gperf \
    iperf3 \
    iproute2 \
    ldd \
    libgpiod \
    libgpiod-tools \
    lsof \
    openocd \
    tio \
    wget \
    xz \
"

# Installs dnf and keeps the package database, to add tools during development.
# The feed is the PC, by a ssh tunnel: tools/run_40_package_feed.sh in the repo am64_openamp.
IMAGE_FEATURES += "package-management"
PACKAGE_FEED_URIS = "http://127.0.0.1:8000"

# Containers. Configuration: recipes-containers/container-host-config.
IMAGE_INSTALL:append = " podman"

# Prebuilt binaries: nothing to compile
IMAGE_INSTALL:append = " uv-bin"

# RAUC builds (DISTRO = "ampliphy-rauc", override 'update'): persistent
# partition for /home/app, shared by system A and B.
# The layout and the fstab entry belong together.
PARTUP_LAYOUT_CONFIG:update:k3 = "layout-rauc-k3-app.yaml"

APP_HOME_DEV ?= "/dev/mmcblk${EMMC_DEV}p8"

add_app_home_to_fstab() {
    echo "${APP_HOME_DEV}  /home/app  ext4  defaults,nofail,noatime  0  2" >> ${IMAGE_ROOTFS}${sysconfdir}/fstab
}
ROOTFS_POSTPROCESS_COMMAND:append:update = " add_app_home_to_fstab"
