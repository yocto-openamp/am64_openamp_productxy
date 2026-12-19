# Additions for the OpenAMP evaluation on the phyCORE-AM64x.
#
# ti-rpmsg-char-examples: Linux side of the rpmsg char ping pong test
# (rpmsg_char_simple, rpmsg_char_benchmark), a subpackage of
# meta-ti-bsp/recipes-ti/ti-rpmsg-char/ti-rpmsg-char_git.bb.
IMAGE_INSTALL:append = " ti-rpmsg-char-examples"
