import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

import java.awt.Color;
import java.awt.image.BufferedImage;
import org.junit.jupiter.api.Test;

class GhostAppearanceTest {
    @Test
    void cyclesBetweenClassicAndPastelSets() {
        assertEquals("Classic", GhostAppearance.CLASSIC.displayName());
        assertEquals("Pastel", GhostAppearance.PASTEL.displayName());
        assertEquals(GhostAppearance.PASTEL, GhostAppearance.CLASSIC.next());
        assertEquals(GhostAppearance.CLASSIC, GhostAppearance.PASTEL.next());

        for (GhostType ghostType : GhostType.values()) {
            assertNotEquals(GhostAppearance.CLASSIC.bodyColor(ghostType),
                    GhostAppearance.PASTEL.bodyColor(ghostType));
        }
        assertNotEquals(GhostAppearance.CLASSIC.frightenedBodyColor(),
                GhostAppearance.PASTEL.frightenedBodyColor());
    }

    @Test
    void normalRecolorPreservesEyesPupilsAndTransparency() {
        BufferedImage source = new BufferedImage(4, 1, BufferedImage.TYPE_INT_ARGB);
        Color originalBody = new Color(238, 40, 36);
        Color whiteEye = Color.WHITE;
        Color bluePupil = new Color(63, 96, 173);
        source.setRGB(0, 0, originalBody.getRGB());
        source.setRGB(1, 0, whiteEye.getRGB());
        source.setRGB(2, 0, bluePupil.getRGB());
        source.setRGB(3, 0, new Color(0, 0, 0, 0).getRGB());

        BufferedImage recolored = (BufferedImage) GhostAppearance.PASTEL.normalImage(
                source, GhostType.RED);

        assertEquals(GhostAppearance.PASTEL.bodyColor(GhostType.RED).getRGB(),
                recolored.getRGB(0, 0));
        assertEquals(whiteEye.getRGB(), recolored.getRGB(1, 0));
        assertEquals(bluePupil.getRGB(), recolored.getRGB(2, 0));
        assertEquals(0, (recolored.getRGB(3, 0) >>> 24) & 0xFF);
    }

    @Test
    void frightenedRecolorPreservesFacialDetails() {
        BufferedImage source = new BufferedImage(3, 1, BufferedImage.TYPE_INT_ARGB);
        Color originalBody = new Color(33, 33, 255);
        Color face = new Color(250, 185, 176);
        source.setRGB(0, 0, originalBody.getRGB());
        source.setRGB(1, 0, face.getRGB());
        source.setRGB(2, 0, new Color(0, 0, 0, 0).getRGB());

        BufferedImage recolored = (BufferedImage) GhostAppearance.PASTEL.frightenedImage(source);

        assertEquals(GhostAppearance.PASTEL.frightenedBodyColor().getRGB(),
                recolored.getRGB(0, 0));
        assertEquals(face.getRGB(), recolored.getRGB(1, 0));
        assertEquals(0, (recolored.getRGB(2, 0) >>> 24) & 0xFF);
    }
}
