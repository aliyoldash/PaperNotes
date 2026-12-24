package com.papernotes.desktop

import java.awt.Color
import java.awt.image.BufferedImage
import java.io.ByteArrayOutputStream
import java.util.Base64
import javax.imageio.ImageIO
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class DesktopPlatformHooksTest {

    private val support = DesktopImageSupport { null }

    @Test
    fun `invalid base64 or unknown bytes decode to null`() {
        assertNull(support.decodeImage("not base64 %%"))
        assertNull(support.decodeImage(Base64.getEncoder().encodeToString("not an image".toByteArray())))
    }

    @Test
    fun `picked png is resized and converted to jpeg for storage`() {
        val source = BufferedImage(200, 100, BufferedImage.TYPE_INT_ARGB)
        val graphics = source.createGraphics()
        graphics.color = Color(30, 120, 90, 180)
        graphics.fillRect(0, 0, source.width, source.height)
        graphics.dispose()
        val png = ByteArrayOutputStream().also { ImageIO.write(source, "png", it) }.toByteArray()

        val picked = encodeImageForNote(png, "image/png")

        assertNotNull(picked)
        assertEquals("image/jpeg", picked!!.mime)
        val decoded = support.decodeImage(picked.base64)
        assertNotNull(decoded)
        assertEquals(200, decoded!!.width)
        assertEquals(100, decoded.height)
        assertTrue(picked.base64.isNotBlank())
    }

    @Test
    fun `unreadable formats fall back to original bytes and mime`() {
        val bytes = byteArrayOf(1, 2, 3, 4)

        val picked = encodeImageForNote(bytes, "image/webp")

        assertNotNull(picked)
        assertEquals("image/webp", picked!!.mime)
        assertEquals("AQIDBA==", picked.base64)
    }
}
