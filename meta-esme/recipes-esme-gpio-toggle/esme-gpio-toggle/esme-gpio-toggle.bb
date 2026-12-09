# Recipe created by recipetool
# This is the basis of a recipe and may need further editing in order to be fully functional.
# (Feel free to remove these comments when editing.)

# Unable to find any files that looked like license statements. Check the accompanying
# documentation and source headers and set LICENSE and LIC_FILES_CHKSUM accordingly.
#
# NOTE: LICENSE is being set to "CLOSED" to allow you to at least start building - if
# this is not accurate with respect to the licensing of the software being built (it
# will not be in most cases) you must specify the correct value before using this
# recipe for anything other than initial testing/development!
LICENSE = "CLOSED"
LIC_FILES_CHKSUM = ""

# No information for SRC_URI yet (only an external source tree was specified)
SRC_URI = "git://github.com/raam13-69/esme-gpio-toggle.git;protocol=https;branch=master \
           file://0002-Ignore-generated-build-files.patch \
           file://0001-Update-Makefile-for-Yocto-build.patch \
           "
SRCREV = "90e59850c5000a1aceaef49159b84bba39be4e2f"


# NOTE: this is a Makefile-only piece of software, so we cannot generate much of the
# recipe automatically - you will need to examine the Makefile yourself and ensure
# that the appropriate arguments are passed in.

do_configure () {
	# Specify any needed configure commands here
	:
}

do_compile () {
	# You will almost certainly need to add additional arguments here
	oe_runmake
}

do_install () {
	# This is a guess; additional arguments may be required
oe_runmake install INSTALL_DIR=${D}
}
inherit pkgconfig update-rc.d

DEPENDS += "libgpiod (< 2.0)"

INITSCRIPT_PACKAGES = "${PN}"
INITSCRIPT_NAME:${PN} = "esme-gpio26-toggle"
