package com.nistelrooy61.allcad.crs

import org.locationtech.proj4j.CRSFactory
import org.locationtech.proj4j.CoordinateTransformFactory
import org.locationtech.proj4j.ProjCoordinate

enum class TurefZone(val dom: Int, val epsg: String, val label: String) {
    TM27(27, "EPSG:5253", "ITRF96 / TM27 (DOM 27)"),
    TM30(30, "EPSG:5254", "ITRF96 / TM30 (DOM 30)"),
    TM33(33, "EPSG:5255", "ITRF96 / TM33 (DOM 33)"),
    TM36(36, "EPSG:5256", "ITRF96 / TM36 (DOM 36)"),
    TM39(39, "EPSG:5257", "ITRF96 / TM39 (DOM 39)"),
    TM42(42, "EPSG:5258", "ITRF96 / TM42 (DOM 42)"),
    TM45(45, "EPSG:5259", "ITRF96 / TM45 (DOM 45)")
}

class Itrf96Converter(private var zone: TurefZone = TurefZone.TM39) {
    private val crsFactory = CRSFactory()
    private val ctFactory = CoordinateTransformFactory()
    private val wgs84 = crsFactory.createFromName("EPSG:4326")

    private fun getItrfCrs() = crsFactory.createFromParameters(
        "TUREF_TM_${zone.dom}",
        "+proj=tmerc +lat_0=0 +lon_0=${zone.dom} +k=1 +x_0=500000 +y_0=0 +ellps=GRS80 +units=m +no_defs"
    )

    fun setZone(newZone: TurefZone) {
        zone = newZone
    }

    // Netcad Y (Sağa) ve X (Yukarı) -> Harita Enlem (Lat) ve Boylam (Lon)
    fun itrfToWgs84(y: Double, x: Double): Pair<Double, Double> {
        val transform = ctFactory.createTransform(getItrfCrs(), wgs84)
        val src = ProjCoordinate(y, x)
        val dst = ProjCoordinate()
        transform.transform(src, dst)
        return Pair(dst.y, dst.x)
    }

    // Harita Enlem (Lat) ve Boylam (Lon) -> Netcad Y (Sağa) ve X (Yukarı)
    fun wgs84ToItrf(lat: Double, lon: Double): Pair<Double, Double> {
        val transform = ctFactory.createTransform(wgs84, getItrfCrs())
        val src = ProjCoordinate(lon, lat)
        val dst = ProjCoordinate()
        transform.transform(src, dst)
        return Pair(dst.x, dst.y)
    }
}
