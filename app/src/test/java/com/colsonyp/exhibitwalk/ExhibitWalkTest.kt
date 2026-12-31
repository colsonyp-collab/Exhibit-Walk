package com.colsonyp.exhibitwalk

import kotlin.math.hypot
import org.junit.Assert.assertEquals
import org.junit.Assert.assertThrows
import org.junit.Assert.assertTrue
import org.junit.Test

class ExhibitWalkTest {
    private val shipped = parseExhibits(javaClass.getResource("/exhibits.json")!!.readText())

    private fun one(color: String = "#112233", pages: String = """[{"heading":"h","text":"t"}]""") =
        """{"id":"a","title":"A","color":"$color","pages":$pages}"""

    @Test
    fun `the exhibits that ship with the app can be read`() {
        assertEquals(listOf("rosetta", "wave", "antikythera"), shipped.map { it.id })
    }

    @Test
    fun `text is short enough for its panel`() {
        for (exhibit in shipped) {
            assertTrue(exhibit.title, exhibit.title.length <= 28)
            assertTrue(exhibit.title, exhibit.facts.size <= 2)
            for (page in exhibit.pages) assertTrue(page.heading, page.text.length <= 130)
        }
    }

    @Test
    fun `mistakes in the content are refused`() {
        fun read(vararg items: String) = parseExhibits("""{"exhibits":[${items.joinToString()}]}""")
        assertEquals(1, read(one()).size)
        assertThrows(IllegalArgumentException::class.java) { read(one(color = "blue")) }
        assertThrows(IllegalArgumentException::class.java) { read(one(pages = "[]")) }
        assertThrows(IllegalArgumentException::class.java) { read(one(), one()) }
    }

    @Test
    fun `exhibits stand on an even arc and face the visitor`() {
        val (left, middle, right) = arc(3)
        assertEquals(0f, middle.x, 0.001f)
        assertEquals(-2f, middle.z, 0.001f)
        assertEquals(-left.x, right.x, 0.001f)
        assertTrue(left.x < 0 && left.yawDegrees > 0)
        for (place in listOf(left, middle, right)) assertEquals(2f, hypot(place.x, place.z), 0.001f)
    }

    @Test
    fun `panels on the arc do not overlap`() {
        val (a, b) = arc(3)
        assertTrue(hypot(a.x - b.x, a.z - b.z) > 0.9f)
    }

    @Test
    fun `colours are read from hex`() = assertEquals(Triple(1f, 0f, 0.2f), rgb("#FF0033"))
}
