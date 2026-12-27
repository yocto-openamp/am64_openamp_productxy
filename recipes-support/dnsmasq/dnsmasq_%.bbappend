# Installed as a tool: do not start a DNS server on every boot.
# Start it when required: systemctl start dnsmasq
SYSTEMD_AUTO_ENABLE:${PN} = "disable"
