# tiboot3.bin contains TI's system firmware, which has to match the chip.
# Our board has a GP chip, the default of the BSP is HS-FS (SR2.0).
#
# These images do not boot on a board with a HS-FS chip: remove this file for such a board.
SPL_BINARY:phyboard-electra-am64xx-2-k3r5 = "tiboot3-am64x-gp-phycore-som.bin"
