package com.colsonyp.exhibitwalk

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import com.pico.spatial.core.ecs.Entity
import com.pico.spatial.core.ecs.ModelEntity
import com.pico.spatial.core.ecs.TransformComponent
import com.pico.spatial.core.ecs.resource.BlendingMode
import com.pico.spatial.core.ecs.resource.MeshResource
import com.pico.spatial.core.ecs.resource.UnlitMaterial
import com.pico.spatial.core.math.Color4
import com.pico.spatial.core.math.EulerAngles
import com.pico.spatial.core.math.Vector3
import com.pico.spatial.ui.design.PicoTheme
import com.pico.spatial.ui.foundation.content.SpatialView
import com.pico.spatial.ui.platform.LengthUnit
import com.pico.spatial.ui.platform.LocalPhysicalLengthConverter

/** How wide each panel appears in the room, in metres. */
private const val PANEL_METRES = 0.8f
private const val PLINTH_HEIGHT = 0.8f
private val PLINTH = Color4(0.79f, 0.72f, 0.61f, 1f)

/** A small gallery in the visitor's own room: plinths on an arc, each with a panel above it. */
@Composable
fun ExhibitStage() {
    val context = LocalContext.current
    val converter = LocalPhysicalLengthConverter.current
    val exhibits = remember {
        parseExhibits(context.assets.open("exhibits.json").bufferedReader().use { it.readText() })
    }

    SpatialView(
        modifier = Modifier.fillMaxSize(),
        attachments = {
            for (exhibit in exhibits) {
                AttachmentPanel(exhibit.id) {
                    PicoTheme { ExhibitPanel(exhibit) }
                }
            }
        },
        initial = { content, attachments ->
            val panelWidth = converter.dpToLength(PANEL_WIDTH, LengthUnit.Meters).coerceAtLeast(0.01f)
            exhibits.zip(arc(exhibits.size)).forEach { (exhibit, place) ->
                val stand = Entity()
                stand.components[TransformComponent::class.java]?.apply {
                    setPosition(Vector3(place.x, 0f, place.z))
                    setEulerAngles(EulerAngles(0f, place.yawDegrees, 0f))
                }
                val (r, g, b) = rgb(exhibit.color)
                stand.addChild(box(Vector3(0.4f, PLINTH_HEIGHT, 0.4f), PLINTH_HEIGHT / 2f, PLINTH))
                // A plain block stands in for the object until there are 3D models.
                stand.addChild(box(Vector3(0.22f, 0.22f, 0.12f), PLINTH_HEIGHT + 0.11f, Color4(r, g, b, 1f)))
                content.addEntity(stand)

                attachments.entity(exhibit.id)?.let { panel ->
                    // The panel has to join the scene before it is attached to its stand.
                    content.addEntity(panel)
                    stand.addChild(panel)
                    panel.components[TransformComponent::class.java]?.apply {
                        setPosition(Vector3(0f, 1.45f, 0f))
                        setScaleVector(Vector3(PANEL_METRES / panelWidth))
                    }
                }
            }
        },
    )
}

private fun box(size: Vector3, centreHeight: Float, color: Color4): Entity {
    val material = UnlitMaterial.create(BlendingMode.OPAQUE).apply { setBaseColor(color) }
    return ModelEntity(MeshResource.createBox(size), material).apply {
        components[TransformComponent::class.java]?.setPosition(Vector3(0f, centreHeight, 0f))
    }
}
