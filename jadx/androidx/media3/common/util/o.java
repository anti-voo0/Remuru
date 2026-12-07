package androidx.media3.common.util;

import android.graphics.Color;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: ColorParser.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f48955a = "rgb";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f48956b = "rgba";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Pattern f48957c = Pattern.compile("^rgb\\((\\d{1,3}),(\\d{1,3}),(\\d{1,3})\\)$");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Pattern f48958d = Pattern.compile("^rgba\\((\\d{1,3}),(\\d{1,3}),(\\d{1,3}),(\\d{1,3})\\)$");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Pattern f48959e = Pattern.compile("^rgba\\((\\d{1,3}),(\\d{1,3}),(\\d{1,3}),(\\d*\\.?\\d*?)\\)$");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Map<String, Integer> f48960f;

    static {
        HashMap map = new HashMap();
        f48960f = map;
        n.a(-984833, map, "aliceblue", -332841, "antiquewhite");
        map.put("aqua", -16711681);
        map.put("aquamarine", -8388652);
        n.a(-983041, map, "azure", -657956, "beige");
        n.a(-6972, map, "bisque", -16777216, "black");
        n.a(-5171, map, "blanchedalmond", -16776961, "blue");
        n.a(-7722014, map, "blueviolet", -5952982, "brown");
        n.a(-2180985, map, "burlywood", -10510688, "cadetblue");
        n.a(-8388864, map, "chartreuse", -2987746, "chocolate");
        n.a(-32944, map, "coral", -10185235, "cornflowerblue");
        n.a(-1828, map, "cornsilk", -2354116, "crimson");
        map.put("cyan", -16711681);
        map.put("darkblue", -16777077);
        n.a(-16741493, map, "darkcyan", -4684277, "darkgoldenrod");
        map.put("darkgray", -5658199);
        map.put("darkgreen", -16751616);
        map.put("darkgrey", -5658199);
        map.put("darkkhaki", -4343957);
        n.a(-7667573, map, "darkmagenta", -11179217, "darkolivegreen");
        n.a(-29696, map, "darkorange", -6737204, "darkorchid");
        n.a(-7667712, map, "darkred", -1468806, "darksalmon");
        n.a(-7357297, map, "darkseagreen", -12042869, "darkslateblue");
        map.put("darkslategray", -13676721);
        map.put("darkslategrey", -13676721);
        map.put("darkturquoise", -16724271);
        map.put("darkviolet", -7077677);
        n.a(-60269, map, "deeppink", -16728065, "deepskyblue");
        map.put("dimgray", -9868951);
        map.put("dimgrey", -9868951);
        map.put("dodgerblue", -14774017);
        map.put("firebrick", -5103070);
        n.a(-1296, map, "floralwhite", -14513374, "forestgreen");
        map.put("fuchsia", -65281);
        map.put("gainsboro", -2302756);
        n.a(-460545, map, "ghostwhite", -10496, "gold");
        map.put("goldenrod", -2448096);
        map.put("gray", -8355712);
        n.a(-16744448, map, "green", -5374161, "greenyellow");
        map.put("grey", -8355712);
        map.put("honeydew", -983056);
        n.a(-38476, map, "hotpink", -3318692, "indianred");
        n.a(-11861886, map, "indigo", -16, "ivory");
        n.a(-989556, map, "khaki", -1644806, "lavender");
        n.a(-3851, map, "lavenderblush", -8586240, "lawngreen");
        n.a(-1331, map, "lemonchiffon", -5383962, "lightblue");
        n.a(-1015680, map, "lightcoral", -2031617, "lightcyan");
        map.put("lightgoldenrodyellow", -329006);
        map.put("lightgray", -2894893);
        map.put("lightgreen", -7278960);
        map.put("lightgrey", -2894893);
        n.a(-18751, map, "lightpink", -24454, "lightsalmon");
        n.a(-14634326, map, "lightseagreen", -7876870, "lightskyblue");
        map.put("lightslategray", -8943463);
        map.put("lightslategrey", -8943463);
        map.put("lightsteelblue", -5192482);
        map.put("lightyellow", -32);
        n.a(-16711936, map, "lime", -13447886, "limegreen");
        map.put("linen", -331546);
        map.put("magenta", -65281);
        n.a(-8388608, map, "maroon", -10039894, "mediumaquamarine");
        n.a(-16777011, map, "mediumblue", -4565549, "mediumorchid");
        n.a(-7114533, map, "mediumpurple", -12799119, "mediumseagreen");
        n.a(-8689426, map, "mediumslateblue", -16713062, "mediumspringgreen");
        n.a(-12004916, map, "mediumturquoise", -3730043, "mediumvioletred");
        n.a(-15132304, map, "midnightblue", -655366, "mintcream");
        n.a(-6943, map, "mistyrose", -6987, "moccasin");
        n.a(-8531, map, "navajowhite", -16777088, "navy");
        n.a(-133658, map, "oldlace", -8355840, "olive");
        n.a(-9728477, map, "olivedrab", -23296, "orange");
        n.a(-47872, map, "orangered", -2461482, "orchid");
        n.a(-1120086, map, "palegoldenrod", -6751336, "palegreen");
        n.a(-5247250, map, "paleturquoise", -2396013, "palevioletred");
        n.a(-4139, map, "papayawhip", -9543, "peachpuff");
        n.a(-3308225, map, "peru", -16181, "pink");
        n.a(-2252579, map, "plum", -5185306, "powderblue");
        n.a(-8388480, map, "purple", -10079335, "rebeccapurple");
        n.a(-65536, map, "red", -4419697, "rosybrown");
        n.a(-12490271, map, "royalblue", -7650029, "saddlebrown");
        n.a(-360334, map, "salmon", -744352, "sandybrown");
        n.a(-13726889, map, "seagreen", -2578, "seashell");
        n.a(-6270419, map, "sienna", -4144960, "silver");
        n.a(-7876885, map, "skyblue", -9807155, "slateblue");
        map.put("slategray", -9404272);
        map.put("slategrey", -9404272);
        map.put("snow", -1286);
        map.put("springgreen", -16711809);
        n.a(-12156236, map, "steelblue", -2968436, "tan");
        n.a(-16744320, map, "teal", -2572328, "thistle");
        n.a(-40121, map, "tomato", 0, "transparent");
        n.a(-12525360, map, "turquoise", -1146130, "violet");
        n.a(-663885, map, "wheat", -1, "white");
        n.a(-657931, map, "whitesmoke", -256, "yellow");
        map.put("yellowgreen", -6632142);
    }

    private o() {
    }

    @androidx.annotation.l
    private static int a(String str, boolean z10) {
        int i10;
        com.google.common.base.j0.d(!TextUtils.isEmpty(str));
        String strReplace = str.replace(" ", "");
        if (strReplace.charAt(0) == '#') {
            int i11 = (int) Long.parseLong(strReplace.substring(1), 16);
            if (strReplace.length() == 7) {
                return (-16777216) | i11;
            }
            if (strReplace.length() == 9) {
                return ((i11 & 255) << 24) | (i11 >>> 8);
            }
            throw new IllegalArgumentException();
        }
        if (strReplace.startsWith("rgba")) {
            Matcher matcher = (z10 ? f48959e : f48958d).matcher(strReplace);
            if (matcher.matches()) {
                if (z10) {
                    String strGroup = matcher.group(4);
                    strGroup.getClass();
                    i10 = (int) (Float.parseFloat(strGroup) * 255.0f);
                } else {
                    String strGroup2 = matcher.group(4);
                    strGroup2.getClass();
                    i10 = Integer.parseInt(strGroup2, 10);
                }
                String strGroup3 = matcher.group(1);
                strGroup3.getClass();
                int i12 = Integer.parseInt(strGroup3, 10);
                String strGroup4 = matcher.group(2);
                strGroup4.getClass();
                int i13 = Integer.parseInt(strGroup4, 10);
                String strGroup5 = matcher.group(3);
                strGroup5.getClass();
                return Color.argb(i10, i12, i13, Integer.parseInt(strGroup5, 10));
            }
        } else if (strReplace.startsWith("rgb")) {
            Matcher matcher2 = f48957c.matcher(strReplace);
            if (matcher2.matches()) {
                String strGroup6 = matcher2.group(1);
                strGroup6.getClass();
                int i14 = Integer.parseInt(strGroup6, 10);
                String strGroup7 = matcher2.group(2);
                strGroup7.getClass();
                int i15 = Integer.parseInt(strGroup7, 10);
                String strGroup8 = matcher2.group(3);
                strGroup8.getClass();
                return Color.rgb(i14, i15, Integer.parseInt(strGroup8, 10));
            }
        } else {
            Integer num = f48960f.get(com.google.common.base.c.g(strReplace));
            if (num != null) {
                return num.intValue();
            }
        }
        throw new IllegalArgumentException();
    }

    @androidx.annotation.l
    public static int b(String str) {
        return a(str, true);
    }

    @androidx.annotation.l
    public static int c(String str) {
        return a(str, false);
    }
}