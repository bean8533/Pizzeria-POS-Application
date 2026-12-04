package src;

import java.awt.*;
import java.io.File;
import java.io.InputStream;

public class Theme {
    // Colors
    public static final Color primaryRed = new Color(0xF05B48);
    public static final Color secondaryRed = new Color(0xFF7D7D);
    public static final Color tertiaryRed = new Color(0xF6D5D0);
    public static final Color primaryTan = new Color(0xEFEDE4);
    public static final Color secondaryTan = new Color(0xD0AE9A);
    public static final Color primaryGreen = new Color(0x32CD32);

    // Fonts
    public static Font CanvaSans;
    public static Font CanvaSansBold;
    public static Font Plantin;

    static {
        CanvaSans = loadFont("fonts/CanvaSans.ttf");
        CanvaSansBold = loadFont("fonts/CanvaSansBold.ttf");
        Plantin = loadFont("fonts/Plantin.TTF", "fonts/Plantin.ttf");
    }

    private static Font loadFont(String... paths) {
        for (String path : paths) {
            try (InputStream is = Theme.class.getResourceAsStream("/" + path)) {
                if (is != null) {
                    Font customFont = Font.createFont(Font.TRUETYPE_FONT, is);
                    GraphicsEnvironment.getLocalGraphicsEnvironment().registerFont(customFont);
                    return customFont.deriveFont(24f);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }

            File fontFile = new File(path);
            if (fontFile.exists()) {
                try {
                    Font customFont = Font.createFont(Font.TRUETYPE_FONT, fontFile);
                    GraphicsEnvironment.getLocalGraphicsEnvironment().registerFont(customFont);
                    return customFont.deriveFont(24f);
                } catch (Exception e) {
                    throw new RuntimeException(e);
                }
            }
        }
        return new Font("SansSerif", Font.PLAIN, 24);
    }
}
