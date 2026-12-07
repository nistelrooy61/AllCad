package com.nistelrooy61.allcad.parser

import com.nistelrooy61.allcad.crs.Itrf96Converter
import org.json.JSONArray
import org.json.JSONObject
import java.io.BufferedReader
import java.io.InputStream
import java.io.InputStreamReader

class DxfToGeoJsonParser(private val converter: Itrf96Converter) {

    fun parseDxfToGeoJson(inputStream: InputStream): String {
        val reader = BufferedReader(InputStreamReader(inputStream))
        val lines = reader.readLines()
        val features = JSONArray()

        var i = 0
        while (i < lines.size - 1) {
            val code = lines[i].trim()
            val value = lines[i + 1].trim()

            if (code == "0" && value == "LINE") {
                var layer = "0"
                var y1 = 0.0; var x1 = 0.0
                var y2 = 0.0; var x2 = 0.0
                i += 2
                while (i < lines.size - 1 && lines[i].trim() != "0") {
                    when (lines[i].trim()) {
                        "8" -> layer = lines[i + 1].trim()
                        "10" -> y1 = lines[i + 1].trim().toDoubleOrNull() ?: 0.0
                        "20" -> x1 = lines[i + 1].trim().toDoubleOrNull() ?: 0.0
                        "11" -> y2 = lines[i + 1].trim().toDoubleOrNull() ?: 0.0
                        "21" -> x2 = lines[i + 1].trim().toDoubleOrNull() ?: 0.0
                    }
                    i += 2
                }
                val p1 = converter.itrfToWgs84(y1, x1)
                val p2 = converter.itrfToWgs84(y2, x2)

                val coords = JSONArray().apply {
                    put(JSONArray().put(p1.second).put(p1.first))
                    put(JSONArray().put(p2.second).put(p2.first))
                }
                val geometry = JSONObject().apply {
                    put("type", "LineString")
                    put("coordinates", coords)
                }
                val properties = JSONObject().apply {
                    put("layer", layer)
                    put("entity", "LINE")
                }
                features.put(JSONObject().apply {
                    put("type", "Feature")
                    put("geometry", geometry)
                    put("properties", properties)
                })
                continue
            }
            i += 2
        }

        return JSONObject().apply {
            put("type", "FeatureCollection")
            put("features", features)
        }.toString()
    }
}
