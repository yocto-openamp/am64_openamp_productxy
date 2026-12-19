# Additions for the OpenAMP evaluation on the phyCORE-AM64x.
#
# ti-rpmsg-char-examples: Linux side of the rpmsg char ping pong test
# (rpmsg_char_simple), see meta-ti-bsp/recipes-ti/ipc/.
IMAGE_INSTALL:append = " ti-rpmsg-char-examples"
