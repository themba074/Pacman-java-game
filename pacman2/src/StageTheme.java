import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.image.BufferedImage;

final class StageTheme {
    private static final StageTheme[] THEMES = {
            new StageTheme("Classic", new Color(63, 72, 204), Color.BLACK),
            new StageTheme("Violet", new Color(166, 70, 214), new Color(16, 7, 24)),
            new StageTheme("Teal", new Color(0, 174, 153), new Color(0, 21, 18))
    };

    private final String name;
    private final Color wallColor;
    private final Color backgroundColor;

    private StageTheme(String name, Color wallColor, Color backgroundColor) {
        this.name = name;
        this.wallColor = wallColor;
        this.backgroundColor = backgroundColor;
    }

    static StageTheme forLevel(int level) {
        int themeIndex = Math.floorMod(Math.max(1, level) - 1, THEMES.length);
        return THEMES[themeIndex];
    }

    static int count() {
        return THEMES.length;
    }

    String name() {
        return name;
    }

    Color wallColor() {
        return wallColor;
    }

    Color backgroundColor() {
        return backgroundColor;
    }

    Image tintWall(Image source) {
        int width = source.getWidth(null);
        int height = source.getHeight(null);
        BufferedImage tinted = new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);
        BufferedImage original = new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);
        Graphics2D graphics = original.createGraphics();
        graphics.drawImage(source, 0, 0, null);
        graphics.dispose();

        for (int y = 0; y < height; y += 1) {
            for (int x = 0; x < width; x += 1) {
                int alpha = (original.getRGB(x, y) >>> 24) & 0xFF;
                if (alpha > 0) {
                    int themedPixel = (alpha << 24) | (wallColor.getRGB() & 0x00FFFFFF);
                    tinted.setRGB(x, y, themedPixel);
                }
            }
        }
        return tinted;
    }
}
