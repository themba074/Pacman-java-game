import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.image.BufferedImage;

enum PacManAppearance {
    CLASSIC_YELLOW("Classic Yellow", Color.YELLOW),
    NEON_CYAN("Neon Cyan", new Color(0, 255, 255));

    private final String displayName;
    private final Color bodyColor;

    PacManAppearance(String displayName, Color bodyColor) {
        this.displayName = displayName;
        this.bodyColor = bodyColor;
    }

    String displayName() {
        return displayName;
    }

    Color bodyColor() {
        return bodyColor;
    }

    PacManAppearance next() {
        PacManAppearance[] appearances = values();
        return appearances[(ordinal() + 1)%appearances.length];
    }

    Image recolor(Image source) {
        int width = source.getWidth(null);
        int height = source.getHeight(null);
        BufferedImage original = new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);
        Graphics2D graphics = original.createGraphics();
        graphics.drawImage(source, 0, 0, null);
        graphics.dispose();

        BufferedImage recolored = new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);
        for (int y = 0; y < height; y += 1) {
            for (int x = 0; x < width; x += 1) {
                int alpha = (original.getRGB(x, y) >>> 24) & 0xFF;
                if (alpha > 0) {
                    int coloredPixel = (alpha << 24) | (bodyColor.getRGB() & 0x00FFFFFF);
                    recolored.setRGB(x, y, coloredPixel);
                }
            }
        }
        return recolored;
    }
}
