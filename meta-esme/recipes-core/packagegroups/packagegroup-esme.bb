SUMMARY = "Package group for ESME applications"
DESCRIPTION = "Package group containing the ESME GPIO toggle application"

LICENSE = "MIT"

inherit packagegroup

PN = "packagegroup-esme-utils"

RDEPENDS:${PN} = "esme-gpio-toggle"
