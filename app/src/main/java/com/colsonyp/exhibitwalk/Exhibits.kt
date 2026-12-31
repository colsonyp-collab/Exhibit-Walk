package com.colsonyp.exhibitwalk

import org.json.JSONArray
import org.json.JSONObject

data class Fact(val value: String, val label: String)

data class Page(val heading: String, val text: String)

data class Exhibit(
    val id: String,
    val title: String,
    val subtitle: String,
    val color: String,
    val facts: List<Fact>,
    val pages: List<Page>,
)

/**
 * Reads the exhibits from JSON, so a museum can change its content without touching the code.
 * Mistakes stop the app with a message that names the exhibit, instead of showing a blank panel.
 */
fun parseExhibits(json: String): List<Exhibit> {
    val exhibits = JSONObject(json).getJSONArray("exhibits").objects().map { item ->
        val id = item.getString("id")
        Exhibit(
            id = id,
            title = item.getString("title"),
            subtitle = item.optString("subtitle"),
            color = item.getString("color").also {
                require(Regex("#[0-9A-Fa-f]{6}").matches(it)) { "$id: color must look like #2F5D8A" }
            },
            facts = item.optJSONArray("facts")?.objects().orEmpty()
                .map { Fact(it.getString("value"), it.getString("label")) },
            pages = item.getJSONArray("pages").objects()
                .map { Page(it.getString("heading"), it.getString("text")) }
                .also { require(it.isNotEmpty()) { "$id: needs at least one page" } },
        )
    }
    require(exhibits.map { it.id }.toSet().size == exhibits.size) { "Every exhibit needs its own id" }
    return exhibits
}

private fun JSONArray.objects(): List<JSONObject> = List(length()) { getJSONObject(it) }

/** Turns "#2F5D8A" into red, green and blue from 0 to 1. */
fun rgb(hex: String): Triple<Float, Float, Float> {
    fun part(at: Int) = hex.substring(at, at + 2).toInt(16) / 255f
    return Triple(part(1), part(3), part(5))
}
