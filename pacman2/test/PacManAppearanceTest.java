import static org.junit.jupiter.api.Assertions.assertEquals;

import java.awt.Color;
import java.awt.image.BufferedImage;
import org.junit.jupiter.api.Test;

class PacManAppearanceTest {
    @Test
    void cyclesBetweenClassicAndNeonAppearances() {
        assertEquals("Classic Yellow", PacManAppearance.CLASSIC_YELLOW.displayName());
        assertEquals(Color.YELLOW, PacManAppearance.CLASSIC_YELLOW.bodyColor());
        assertEquals("Neon Cyan", PacManAppearance.NEON_CYAN.displayName());
        assertEquals(new Color(0, 255, 255), PacManAppearance.NEON_CYAN.bodyColor());
        assertEquals(PacManAppearance.NEON_CYAN, PacManAppearance.CLASSIC_YELLOW.next());
        assertEquals(PacManAppearance.CLASSIC_YELLOW, PacManAppearance.NEON_CYAN.next());
    }

    @Test
    void recoloringPreservesTransparencyAndChangesBodyPixels() {
        BufferedImage source = new BufferedImage(2, 1, BufferedImage.TYPE_INT_ARGB);
        source.setRGB(0, 0, Color.YELLOW.getRGB());
        source.setRGB(1, 0, new Color(0, 0, 0, 0).getRGB());

        BufferedImage recolored = (BufferedImage) PacManAppearance.NEON_CYAN.recolor(source);

        assertEquals(PacManAppearance.NEON_CYAN.bodyColor().getRGB(), recolored.getRGB(0, 0));
        assertEquals(0, (recolored.getRGB(1, 0) >>> 24) & 0xFF);
    }
}
