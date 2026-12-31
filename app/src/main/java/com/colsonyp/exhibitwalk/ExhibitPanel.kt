package com.colsonyp.exhibitwalk

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.pico.spatial.ui.design.Button
import com.pico.spatial.ui.design.PicoTheme
import com.pico.spatial.ui.design.Text

val PANEL_WIDTH = 640.dp
val PANEL_HEIGHT = 640.dp

private val Paper = Color(0xFFF4F1EA)
private val Ink = Color(0xFF12343B)
private val Accent = Color(0xFFB4501B)

/** The information panel above one exhibit: a title, two big facts, and pages to read. */
@Composable
fun ExhibitPanel(exhibit: Exhibit) {
    var pageIndex by remember { mutableIntStateOf(0) }
    val page = exhibit.pages[pageIndex]
    val style = PicoTheme.typography.bodyLarge

    Column(
        modifier = Modifier
            .size(PANEL_WIDTH, PANEL_HEIGHT)
            .clip(RoundedCornerShape(28.dp))
            .background(Paper)
            .padding(32.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        Text(text = exhibit.title, color = Ink, style = style.copy(fontSize = 38.sp, lineHeight = 44.sp))
        Text(text = exhibit.subtitle, color = Accent, style = style.copy(fontSize = 22.sp, lineHeight = 28.sp))
        Row(horizontalArrangement = Arrangement.spacedBy(24.dp)) {
            for (fact in exhibit.facts) {
                Column(Modifier.weight(1f)) {
                    Text(text = fact.value, color = Accent, style = style.copy(fontSize = 44.sp, lineHeight = 50.sp))
                    Text(text = fact.label, color = Ink, style = style.copy(fontSize = 20.sp, lineHeight = 26.sp))
                }
            }
        }
        Text(text = page.heading, color = Ink, style = style.copy(fontSize = 28.sp, lineHeight = 34.sp))
        Text(text = page.text, color = Ink, style = style.copy(fontSize = 24.sp, lineHeight = 32.sp))
        Spacer(Modifier.weight(1f))
        if (exhibit.pages.size > 1) {
            Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                Button(onClick = { pageIndex -= 1 }, enabled = pageIndex > 0) { Text("Back") }
                Button(onClick = { pageIndex += 1 }, enabled = pageIndex < exhibit.pages.lastIndex) { Text("Next") }
                Text(
                    text = "${pageIndex + 1} of ${exhibit.pages.size}",
                    color = Ink,
                    style = style.copy(fontSize = 20.sp),
                )
            }
        }
    }
}
