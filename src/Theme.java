import java.awt.*;
import java.io.File;
import java.io.IOException;

public class Theme {
    // Colors
    public static final Color primaryRed = new Color(0xF05B48);
    public static final Color secondaryRed = new Color(0xFF7D7D);
    public static final Color tertiaryRed = new Color(0xF6D5D0);
    public static final Color primaryTan = new Color(0xEFEDE4);
    public static final Color secondaryTan = new Color(0xD0AE9A);

    // Fonts
    public static Font CanvaSans;
    public static Font CanvaSansBold;

    static {
        try {
            File fontFile = new File("fonts/CanvaSans.ttf");
            Font customFont = Font.createFont(Font.TRUETYPE_FONT, fontFile);

            GraphicsEnvironment ge = GraphicsEnvironment.getLocalGraphicsEnvironment();
            ge.registerFont(customFont);

            CanvaSans = customFont.deriveFont(24f);

            fontFile = new File("fonts/CanvaSansBold.ttf");
            try {
                customFont = Font.createFont(Font.TRUETYPE_FONT, fontFile);
            } catch (FontFormatException | IOException ex) {
                throw new RuntimeException(ex);
            }

            GraphicsEnvironment ge2 = GraphicsEnvironment.getLocalGraphicsEnvironment();
            ge2.registerFont(customFont);

            CanvaSansBold = customFont.deriveFont(24f);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
