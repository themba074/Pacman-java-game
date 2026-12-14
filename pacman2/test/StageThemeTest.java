import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

import java.awt.Color;
import java.awt.image.BufferedImage;
import org.junit.jupiter.api.Test;

class StageThemeTest {
    @Test
    void selectsAndCyclesAThemeForEachStage() {
        assertEquals(3, StageTheme.count());
        assertEquals("Classic", StageTheme.forLevel(1).name());
        assertEquals("Violet", StageTheme.forLevel(2).name());
        assertEquals("Teal", StageTheme.forLevel(3).name());
        assertEquals("Classic", StageTheme.forLevel(4).name());
        assertEquals("Teal", StageTheme.forLevel(6).name());
        assertEquals("Classic", StageTheme.forLevel(0).name());
    }

    @Test
    void usesDistinctWallAndBackgroundColors() {
        StageTheme classic = StageTheme.forLevel(1);
        StageTheme violet = StageTheme.forLevel(2);
        StageTheme teal = StageTheme.forLevel(3);

        assertEquals(new Color(63, 72, 204), classic.wallColor());
        assertEquals(Color.BLACK, classic.backgroundColor());
        assertNotEquals(classic.wallColor(), violet.wallColor());
        assertNotEquals(violet.wallColor(), teal.wallColor());
        assertNotEquals(classic.backgroundColor(), violet.backgroundColor());
        assertNotEquals(violet.backgroundColor(), teal.backgroundColor());
    }

    @Test
    void tintingPreservesTransparencyAndAppliesTheThemeColor() {
        BufferedImage source = new BufferedImage(2, 1, BufferedImage.TYPE_INT_ARGB);
        source.setRGB(0, 0, new Color(10, 20, 30, 255).getRGB());
        source.setRGB(1, 0, new Color(0, 0, 0, 0).getRGB());

        BufferedImage tinted = (BufferedImage) StageTheme.forLevel(2).tintWall(source);

        assertEquals(StageTheme.forLevel(2).wallColor().getRGB(), tinted.getRGB(0, 0));
        assertEquals(0, (tinted.getRGB(1, 0) >>> 24) & 0xFF);
    }
}
