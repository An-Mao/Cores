package dev.anye.mc.cores.helper.component;

import dev.anye.core.color._ColorCDT;
import net.minecraft.network.chat.TextColor;

public class ComponentStyleCDT {
    public static final TextColor blackTextColor = TextColor.fromRgb(_ColorCDT.BLACK);
    public static final TextColor whiteTextColor = TextColor.fromRgb(_ColorCDT.WHITE);
    public static final TextColor redTextColor = TextColor.fromRgb(_ColorCDT.RED);
    public static final TextColor orangeTextColor = TextColor.fromRgb(_ColorCDT.ORANGE);
    public static final TextColor yellowTextColor = TextColor.fromRgb(_ColorCDT.YELLOW);
    public static final TextColor greenTextColor = TextColor.fromRgb(_ColorCDT.GREEN);
    public static final TextColor cyanTextColor = TextColor.fromRgb(_ColorCDT.CYAN);
    public static final TextColor blueTextColor = TextColor.fromRgb(_ColorCDT.BLUE);
    public static final TextColor violetTextColor = TextColor.fromRgb(_ColorCDT.VIOLET);
    /**
     * rainbow（彩虹色）
     */
    public static final TextColor[] rainbow = {
            redTextColor,//0
            orangeTextColor,//1
            yellowTextColor,//2
            greenTextColor,//3
            cyanTextColor,//4
            blueTextColor,//5
            violetTextColor//6
    };
    /**
     * 黑白色
     */
    public static final TextColor[] blackWithWhite = {
            blackTextColor,//0
            whiteTextColor
    };
}
