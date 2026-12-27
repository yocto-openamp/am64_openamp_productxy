# podman works without a daemon. This is only the API for remote clients.
# Start it when required: systemctl start podman.socket
SYSTEMD_AUTO_ENABLE:${PN} = "disable"
