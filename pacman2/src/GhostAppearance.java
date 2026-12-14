import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.image.BufferedImage;

enum GhostAppearance {
    CLASSIC("Classic"),
    PASTEL("Pastel");

    private final String displayName;

    GhostAppearance(String displayName) {
        this.displayName = displayName;
    }

    String displayName() {
        return displayName;
    }

    GhostAppearance next() {
        GhostAppearance[] appearances = values();
        return appearances[(ordinal() + 1)%appearances.length];
    }

    Color bodyColor(GhostType ghostType) {
        if (this == CLASSIC) {
            if (ghostType == GhostType.BLUE) return new Color(111, 200, 194);
            if (ghostType == GhostType.ORANGE) return new Color(252, 183, 74);
            if (ghostType == GhostType.PINK) return new Color(252, 175, 211);
            return new Color(238, 40, 36);
        }

        if (ghostType == GhostType.BLUE) return new Color(111, 205, 255);
        if (ghostType == GhostType.ORANGE) return new Color(255, 205, 120);
        if (ghostType == GhostType.PINK) return new Color(220, 140, 255);
        return new Color(255, 120, 130);
    }

    Color frightenedBodyColor() {
        return this == CLASSIC ? new Color(33, 33, 255) : new Color(145, 120, 255);
    }

    Image normalImage(Image source, GhostType ghostType) {
        if (this == CLASSIC) {
            return source;
        }
        return recolor(source, bodyColor(ghostType), false);
    }

    Image frightenedImage(Image source) {
        if (this == CLASSIC) {
            return source;
        }
        return recolor(source, frightenedBodyColor(), true);
    }

    private Image recolor(Image source, Color color, boolean frightened) {
        int width = source.getWidth(null);
        int height = source.getHeight(null);
        BufferedImage original = new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);
        Graphics2D graphics = original.createGraphics();
        graphics.drawImage(source, 0, 0, null);
        graphics.dispose();

        BufferedImage recolored = new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);
        for (int y = 0; y < height; y += 1) {
            for (int x = 0; x < width; x += 1) {
                int pixel = original.getRGB(x, y);
                int alpha = (pixel >>> 24) & 0xFF;
                if (alpha == 0) {
                    continue;
                }

                Color originalColor = new Color(pixel, true);
                if (frightened ? isFrightenedFace(originalColor) : isEye(originalColor)) {
                    recolored.setRGB(x, y, pixel);
                }
                else {
                    int coloredPixel = (alpha << 24) | (color.getRGB() & 0x00FFFFFF);
                    recolored.setRGB(x, y, coloredPixel);
                }
            }
        }
        return recolored;
    }

    private boolean isEye(Color color) {
        boolean white = color.getRed() > 230 && color.getGreen() > 230 && color.getBlue() > 230;
        boolean bluePupil = color.getBlue() > color.getRed() + 40 &&
                color.getBlue() > color.getGreen() + 40;
        return white || bluePupil;
    }

    private boolean isFrightenedFace(Color color) {
        return color.getRed() > 200 && color.getGreen() > 100 && color.getBlue() > 100;
    }
}
