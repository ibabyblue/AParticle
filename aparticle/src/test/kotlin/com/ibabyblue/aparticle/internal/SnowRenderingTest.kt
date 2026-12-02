package com.ibabyblue.aparticle.internal

import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Color
import com.ibabyblue.aparticle.ParticleEffect
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.RuntimeEnvironment
import org.robolectric.annotation.Config
import org.robolectric.annotation.GraphicsMode

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [35])
@GraphicsMode(GraphicsMode.Mode.NATIVE)
class SnowRenderingTest {
    @Test
    fun maximumPerspectiveFieldDrawsOnlyWhiteSnow() {
        val resources = RuntimeEnvironment.getApplication().resources
        val atlas = SnowAtlas.load(resources, perspective = true)
        val field = SnowField(atlas, ParticleEffect.perspectiveSnow(600))
        val frame = Bitmap.createBitmap(240, 400, Bitmap.Config.ARGB_8888)
        val canvas = Canvas(frame)
        repeat(6) {
            frame.eraseColor(Color.TRANSPARENT)
            field.draw(canvas, 240f, 400f, 1f, 1_000_000_000L + 16_666_667L * it)
        }
        val pixels = IntArray(frame.width * frame.height)
        frame.getPixels(pixels, 0, frame.width, 0, 0, frame.width, frame.height)
        assertTrue(pixels.any { Color.alpha(it) > 128 })
        assertTrue(pixels.all { Color.red(it) == Color.green(it) && Color.green(it) == Color.blue(it) })
    }
}
