package androidx.media3.extractor.text.ttml;

import android.text.Layout;
import androidx.annotation.q0;
import androidx.camera.camera2.internal.q2;
import androidx.media3.common.util.c0;
import androidx.media3.common.util.d2;
import androidx.media3.common.util.h1;
import androidx.media3.common.util.l;
import androidx.media3.common.util.o;
import androidx.media3.common.util.r;
import androidx.media3.common.util.r1;
import androidx.media3.extractor.text.SubtitleDecoderException;
import androidx.media3.extractor.text.j;
import androidx.media3.extractor.text.q;
import com.google.common.base.j0;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* JADX INFO: compiled from: TtmlParser.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class d implements q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f56914b = 1;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final int f56930r = 30;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final int f56932t = 15;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final XmlPullParserFactory f56933a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f56915c = "TtmlParser";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f56916d = "http://www.w3.org/ns/ttml#parameter";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f56917e = "begin";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f56918f = "dur";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f56919g = "end";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f56920h = "style";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f56921i = "region";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String f56922j = "backgroundImage";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final Pattern f56923k = Pattern.compile("^([0-9][0-9]+):([0-9][0-9]):([0-9][0-9])(?:(\\.[0-9]+)|:([0-9][0-9])(?:\\.([0-9]+))?)?$");

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final Pattern f56924l = Pattern.compile("^([0-9]+(?:\\.[0-9]+)?)(h|m|s|ms|f|t)$");

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final Pattern f56925m = Pattern.compile("^(([0-9]*.)?[0-9]+)(px|em|%)$");

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    static final Pattern f56926n = Pattern.compile("^([-+]?\\d+\\.?\\d*?)%$");

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    static final Pattern f56927o = Pattern.compile("^([-+]?\\d+\\.?\\d*?)% ([-+]?\\d+\\.?\\d*?)%$");

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final Pattern f56928p = Pattern.compile("^([-+]?\\d+\\.?\\d*?)px ([-+]?\\d+\\.?\\d*?)px$");

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final Pattern f56929q = Pattern.compile("^(\\d+) (\\d+)$");

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final a f56931s = new a(30.0f, 1, 1);

    /* JADX INFO: compiled from: TtmlParser.java */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final float f56934a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f56935b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final int f56936c;

        a(float f10, int i10, int i11) {
            this.f56934a = f10;
            this.f56935b = i10;
            this.f56936c = i11;
        }
    }

    /* JADX INFO: compiled from: TtmlParser.java */
    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final int f56937a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f56938b;

        b(int i10, int i11) {
            this.f56937a = i10;
            this.f56938b = i11;
        }
    }

    public d() {
        try {
            XmlPullParserFactory xmlPullParserFactoryNewInstance = XmlPullParserFactory.newInstance();
            this.f56933a = xmlPullParserFactoryNewInstance;
            xmlPullParserFactoryNewInstance.setNamespaceAware(true);
        } catch (XmlPullParserException e10) {
            throw new RuntimeException("Couldn't create XmlPullParserFactory instance", e10);
        }
    }

    private static g e(@q0 g gVar) {
        return gVar == null ? new g() : gVar;
    }

    private static boolean f(String str) {
        return str.equals("tt") || str.equals("head") || str.equals("body") || str.equals("div") || str.equals("p") || str.equals("span") || str.equals("br") || str.equals("style") || str.equals("styling") || str.equals("layout") || str.equals("region") || str.equals("metadata") || str.equals("image") || str.equals("data") || str.equals("information");
    }

    @q0
    private static Layout.Alignment g(String str) {
        String strG = com.google.common.base.c.g(str);
        strG.getClass();
        switch (strG) {
            case "center":
                return Layout.Alignment.ALIGN_CENTER;
            case "end":
            case "right":
                return Layout.Alignment.ALIGN_OPPOSITE;
            case "left":
            case "start":
                return Layout.Alignment.ALIGN_NORMAL;
            default:
                return null;
        }
    }

    private static int h(XmlPullParser xmlPullParser, int i10) {
        String attributeValue = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "cellResolution");
        if (attributeValue == null) {
            return i10;
        }
        Matcher matcher = f56929q.matcher(attributeValue);
        if (!matcher.matches()) {
            c0.n("TtmlParser", "Ignoring malformed cell resolution: ".concat(attributeValue));
            return i10;
        }
        boolean z10 = true;
        try {
            String strGroup = matcher.group(1);
            strGroup.getClass();
            int i11 = Integer.parseInt(strGroup);
            String strGroup2 = matcher.group(2);
            strGroup2.getClass();
            int i12 = Integer.parseInt(strGroup2);
            if (i11 == 0 || i12 == 0) {
                z10 = false;
            }
            j0.m(z10, "Invalid cell resolution %s %s", i11, i12);
            return i12;
        } catch (NumberFormatException unused) {
            c0.n("TtmlParser", "Ignoring malformed cell resolution: ".concat(attributeValue));
            return i10;
        }
    }

    private static void i(String str, g gVar) throws SubtitleDecoderException {
        Matcher matcher;
        String strGroup;
        String[] strArrZ2 = r1.z2(str, "\\s+");
        if (strArrZ2.length == 1) {
            matcher = f56925m.matcher(str);
        } else {
            if (strArrZ2.length != 2) {
                throw new SubtitleDecoderException(android.support.v4.media.b.a(new StringBuilder("Invalid number of entries for fontSize: "), strArrZ2.length, "."));
            }
            matcher = f56925m.matcher(strArrZ2[1]);
            c0.n("TtmlParser", "Multiple values in fontSize attribute. Picking the second value for vertical font size and ignoring the first.");
        }
        if (!matcher.matches()) {
            throw new SubtitleDecoderException(android.support.v4.media.d.a("Invalid expression for fontSize: '", str, "'."));
        }
        strGroup = matcher.group(3);
        strGroup.getClass();
        switch (strGroup) {
            case "%":
                gVar.D(3);
                break;
            case "em":
                gVar.D(2);
                break;
            case "px":
                gVar.D(1);
                break;
            default:
                throw new SubtitleDecoderException(android.support.v4.media.d.a("Invalid unit for fontSize: '", strGroup, "'."));
        }
        String strGroup2 = matcher.group(1);
        strGroup2.getClass();
        gVar.C(Float.parseFloat(strGroup2));
    }

    private static a j(XmlPullParser xmlPullParser) {
        float f10;
        String attributeValue = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "frameRate");
        int i10 = attributeValue != null ? Integer.parseInt(attributeValue) : 30;
        String attributeValue2 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "frameRateMultiplier");
        if (attributeValue2 != null) {
            j0.e(r1.z2(attributeValue2, " ").length == 2, "frameRateMultiplier doesn't have 2 parts");
            f10 = Integer.parseInt(r2[0]) / Integer.parseInt(r2[1]);
        } else {
            f10 = 1.0f;
        }
        a aVar = f56931s;
        int i11 = aVar.f56935b;
        String attributeValue3 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "subFrameRate");
        if (attributeValue3 != null) {
            i11 = Integer.parseInt(attributeValue3);
        }
        int i12 = aVar.f56936c;
        String attributeValue4 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "tickRate");
        if (attributeValue4 != null) {
            i12 = Integer.parseInt(attributeValue4);
        }
        return new a(i10 * f10, i11, i12);
    }

    private static Map<String, g> k(XmlPullParser xmlPullParser, Map<String, g> map, int i10, @q0 b bVar, Map<String, e> map2, Map<String, String> map3) throws XmlPullParserException, IOException {
        do {
            xmlPullParser.next();
            if (d2.f(xmlPullParser, "style")) {
                String strA = d2.a(xmlPullParser, "style");
                g gVarP = p(xmlPullParser, new g());
                if (strA != null) {
                    for (String str : q(strA)) {
                        gVarP.a(map.get(str));
                    }
                }
                String strH = gVarP.h();
                if (strH != null) {
                    map.put(strH, gVarP);
                }
            } else if (d2.f(xmlPullParser, "region")) {
                e eVarN = n(xmlPullParser, i10, bVar, map);
                if (eVarN != null) {
                    map2.put(eVarN.f56939a, eVarN);
                }
            } else if (d2.f(xmlPullParser, "metadata")) {
                l(xmlPullParser, map3);
            }
        } while (!d2.d(xmlPullParser, "head"));
        return map;
    }

    private static void l(XmlPullParser xmlPullParser, Map<String, String> map) throws XmlPullParserException, IOException {
        String strA;
        do {
            xmlPullParser.next();
            if (d2.f(xmlPullParser, "image") && (strA = d2.a(xmlPullParser, "id")) != null) {
                map.put(strA, xmlPullParser.nextText());
            }
        } while (!d2.d(xmlPullParser, "metadata"));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0035  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static c m(XmlPullParser xmlPullParser, @q0 c cVar, Map<String, e> map, a aVar) throws SubtitleDecoderException {
        String attributeValue;
        int attributeCount = xmlPullParser.getAttributeCount();
        String[] strArr = null;
        g gVarP = p(xmlPullParser, null);
        long j10 = -9223372036854775807L;
        long jR = -9223372036854775807L;
        long jR2 = -9223372036854775807L;
        long jR3 = -9223372036854775807L;
        String str = "";
        int i10 = 0;
        String strSubstring = null;
        while (i10 < attributeCount) {
            String attributeName = xmlPullParser.getAttributeName(i10);
            long j11 = j10;
            attributeValue = xmlPullParser.getAttributeValue(i10);
            attributeName.getClass();
            switch (attributeName) {
                case "region":
                    if (map.containsKey(attributeValue)) {
                        str = attributeValue;
                        continue;
                    }
                    i10++;
                    j10 = j11;
                    break;
                case "dur":
                    jR3 = r(attributeValue, aVar);
                    break;
                case "end":
                    jR2 = r(attributeValue, aVar);
                    break;
                case "begin":
                    jR = r(attributeValue, aVar);
                    break;
                case "style":
                    String[] strArrQ = q(attributeValue);
                    if (strArrQ.length > 0) {
                        strArr = strArrQ;
                        break;
                    }
                    break;
                case "backgroundImage":
                    if (attributeValue.startsWith("#")) {
                        strSubstring = attributeValue.substring(1);
                        break;
                    }
                    break;
            }
            i10++;
            j10 = j11;
        }
        long j12 = j10;
        if (cVar != null) {
            long j13 = cVar.f56904d;
            if (j13 != j12) {
                if (jR != j12) {
                    jR += j13;
                }
                if (jR2 != j12) {
                    jR2 += j13;
                }
            }
        }
        long j14 = jR;
        if (jR2 == j12) {
            if (jR3 != j12) {
                jR2 = j14 + jR3;
            } else if (cVar != null) {
                long j15 = cVar.f56905e;
                if (j15 != j12) {
                    jR2 = j15;
                }
            }
        }
        return c.c(xmlPullParser.getName(), j14, jR2, gVarP, strArr, str, strSubstring, cVar);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01b9  */
    @q0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static e n(XmlPullParser xmlPullParser, int i10, @q0 b bVar, Map<String, g> map) {
        float f10;
        float f11;
        float f12;
        float f13;
        float f14;
        int i11;
        float f15;
        int i12;
        int i13;
        float f16;
        String strA;
        g gVar;
        String strA2;
        g gVar2;
        int i14 = 1;
        String strA3 = d2.a(xmlPullParser, "id");
        if (strA3 == null) {
            return null;
        }
        String strA4 = d2.a(xmlPullParser, "origin");
        if (strA4 == null && (strA2 = d2.a(xmlPullParser, "style")) != null && (gVar2 = map.get(strA2)) != null) {
            strA4 = gVar2.j();
        }
        if (strA4 != null) {
            Matcher matcher = f56927o.matcher(strA4);
            Matcher matcher2 = f56928p.matcher(strA4);
            if (matcher.matches()) {
                try {
                    String strGroup = matcher.group(1);
                    strGroup.getClass();
                    f11 = Float.parseFloat(strGroup) / 100.0f;
                    String strGroup2 = matcher.group(2);
                    strGroup2.getClass();
                    f10 = Float.parseFloat(strGroup2) / 100.0f;
                } catch (NumberFormatException unused) {
                    c0.n("TtmlParser", "Ignoring region with malformed origin: ".concat(strA4));
                    return null;
                }
            } else {
                if (!matcher2.matches()) {
                    c0.n("TtmlParser", "Ignoring region with unsupported origin: ".concat(strA4));
                    return null;
                }
                if (bVar == null) {
                    c0.n("TtmlParser", "Ignoring region with missing tts:extent: ".concat(strA4));
                    return null;
                }
                try {
                    String strGroup3 = matcher2.group(1);
                    strGroup3.getClass();
                    int i15 = Integer.parseInt(strGroup3);
                    String strGroup4 = matcher2.group(2);
                    strGroup4.getClass();
                    float f17 = i15 / bVar.f56937a;
                    f10 = Integer.parseInt(strGroup4) / bVar.f56938b;
                    f11 = f17;
                } catch (NumberFormatException unused2) {
                    c0.n("TtmlParser", "Ignoring region with malformed origin: ".concat(strA4));
                    return null;
                }
            }
        } else {
            f10 = 0.0f;
            f11 = 0.0f;
        }
        String strA5 = d2.a(xmlPullParser, "extent");
        if (strA5 == null && (strA = d2.a(xmlPullParser, "style")) != null && (gVar = map.get(strA)) != null) {
            strA5 = gVar.c();
        }
        if (strA5 != null) {
            Matcher matcher3 = f56927o.matcher(strA5);
            Matcher matcher4 = f56928p.matcher(strA5);
            f12 = 1.0f;
            if (matcher3.matches()) {
                try {
                    String strGroup5 = matcher3.group(1);
                    strGroup5.getClass();
                    f16 = Float.parseFloat(strGroup5) / 100.0f;
                    String strGroup6 = matcher3.group(2);
                    strGroup6.getClass();
                    f13 = Float.parseFloat(strGroup6) / 100.0f;
                } catch (NumberFormatException unused3) {
                    l.a("Ignoring region with malformed extent: ", strA4, "TtmlParser");
                    return null;
                }
            } else {
                if (!matcher4.matches()) {
                    l.a("Ignoring region with unsupported extent: ", strA4, "TtmlParser");
                    return null;
                }
                if (bVar == null) {
                    l.a("Ignoring region with missing tts:extent: ", strA4, "TtmlParser");
                    return null;
                }
                try {
                    String strGroup7 = matcher4.group(1);
                    strGroup7.getClass();
                    int i16 = Integer.parseInt(strGroup7);
                    String strGroup8 = matcher4.group(2);
                    strGroup8.getClass();
                    float f18 = i16 / bVar.f56937a;
                    f13 = Integer.parseInt(strGroup8) / bVar.f56938b;
                    f16 = f18;
                } catch (NumberFormatException unused4) {
                    l.a("Ignoring region with malformed extent: ", strA4, "TtmlParser");
                    return null;
                }
            }
            f14 = f16;
        } else {
            f12 = 1.0f;
            f13 = 1.0f;
            f14 = 1.0f;
        }
        String strA6 = d2.a(xmlPullParser, "displayAlign");
        if (strA6 != null) {
            String strG = com.google.common.base.c.g(strA6);
            strG.getClass();
            if (strG.equals("center")) {
                i11 = i10;
                f15 = f10 + (f13 / 2.0f);
                i12 = 1;
            } else if (strG.equals("after")) {
                i11 = i10;
                f15 = f10 + f13;
                i12 = 2;
            } else {
                i11 = i10;
                f15 = f10;
                i12 = 0;
            }
        }
        float f19 = f12 / i11;
        String strA7 = d2.a(xmlPullParser, "writingMode");
        if (strA7 != null) {
            String strG2 = com.google.common.base.c.g(strA7);
            strG2.getClass();
            byte b10 = -1;
            switch (strG2.hashCode()) {
                case 3694:
                    if (strG2.equals("tb")) {
                        b10 = 0;
                    }
                    break;
                case 3553396:
                    if (strG2.equals("tblr")) {
                        b10 = 1;
                    }
                    break;
                case 3553576:
                    if (strG2.equals("tbrl")) {
                        b10 = 2;
                    }
                    break;
            }
            switch (b10) {
                case 0:
                case 1:
                    i13 = 2;
                    break;
                default:
                    i14 = Integer.MIN_VALUE;
                case 2:
                    i13 = i14;
                    break;
            }
        }
        return new e(strA3, f11, f15, 0, i12, f14, f13, 1, f19, i13);
    }

    private static float o(String str) {
        Matcher matcher = f56926n.matcher(str);
        if (!matcher.matches()) {
            l.a("Invalid value for shear: ", str, "TtmlParser");
            return Float.MAX_VALUE;
        }
        try {
            String strGroup = matcher.group(1);
            strGroup.getClass();
            return Math.min(100.0f, Math.max(-100.0f, Float.parseFloat(strGroup)));
        } catch (NumberFormatException e10) {
            c0.o("TtmlParser", "Failed to parse shear: " + str, e10);
            return Float.MAX_VALUE;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private static g p(XmlPullParser xmlPullParser, g gVar) {
        byte b10;
        int attributeCount = xmlPullParser.getAttributeCount();
        for (int i10 = 0; i10 < attributeCount; i10++) {
            String attributeValue = xmlPullParser.getAttributeValue(i10);
            String attributeName = xmlPullParser.getAttributeName(i10);
            attributeName.getClass();
            switch (attributeName.hashCode()) {
                case -1550943582:
                    b10 = attributeName.equals("fontStyle") ? (byte) 0 : (byte) -1;
                    break;
                case -1289044182:
                    b10 = attributeName.equals("extent") ? (byte) 1 : (byte) -1;
                    break;
                case -1224696685:
                    b10 = attributeName.equals("fontFamily") ? (byte) 2 : (byte) -1;
                    break;
                case -1065511464:
                    b10 = attributeName.equals("textAlign") ? (byte) 3 : (byte) -1;
                    break;
                case -1008619738:
                    b10 = attributeName.equals("origin") ? (byte) 4 : (byte) -1;
                    break;
                case -879295043:
                    b10 = attributeName.equals("textDecoration") ? (byte) 5 : (byte) -1;
                    break;
                case -734428249:
                    b10 = attributeName.equals("fontWeight") ? (byte) 6 : (byte) -1;
                    break;
                case 3355:
                    b10 = attributeName.equals("id") ? (byte) 7 : (byte) -1;
                    break;
                case 3511770:
                    b10 = attributeName.equals("ruby") ? (byte) 8 : (byte) -1;
                    break;
                case 94842723:
                    b10 = attributeName.equals("color") ? (byte) 9 : (byte) -1;
                    break;
                case 109403361:
                    b10 = attributeName.equals("shear") ? (byte) 10 : (byte) -1;
                    break;
                case 110138194:
                    b10 = attributeName.equals("textCombine") ? com.google.common.base.c.f81822m : (byte) -1;
                    break;
                case 365601008:
                    b10 = attributeName.equals("fontSize") ? com.google.common.base.c.f81823n : (byte) -1;
                    break;
                case 921125321:
                    b10 = attributeName.equals("textEmphasis") ? (byte) 13 : (byte) -1;
                    break;
                case 1115953443:
                    b10 = attributeName.equals("rubyPosition") ? com.google.common.base.c.f81825p : (byte) -1;
                    break;
                case 1287124693:
                    b10 = attributeName.equals("backgroundColor") ? com.google.common.base.c.f81826q : (byte) -1;
                    break;
                case 1754920356:
                    b10 = attributeName.equals("multiRowAlign") ? com.google.common.base.c.f81827r : (byte) -1;
                    break;
                default:
                    b10 = -1;
                    break;
            }
            switch (b10) {
                case 0:
                    gVar = e(gVar);
                    gVar.F("italic".equalsIgnoreCase(attributeValue));
                    break;
                case 1:
                    gVar = e(gVar);
                    gVar.z(attributeValue);
                    break;
                case 2:
                    gVar = e(gVar);
                    gVar.B(attributeValue);
                    break;
                case 3:
                    gVar = e(gVar);
                    gVar.M(g(attributeValue));
                    break;
                case 4:
                    gVar = e(gVar);
                    gVar.I(attributeValue);
                    break;
                case 5:
                    String strG = com.google.common.base.c.g(attributeValue);
                    strG.getClass();
                    switch (strG) {
                        case "nounderline":
                            gVar = e(gVar);
                            gVar.P(false);
                            break;
                        case "underline":
                            gVar = e(gVar);
                            gVar.P(true);
                            break;
                        case "nolinethrough":
                            gVar = e(gVar);
                            gVar.G(false);
                            break;
                        case "linethrough":
                            gVar = e(gVar);
                            gVar.G(true);
                            break;
                    }
                    break;
                case 6:
                    gVar = e(gVar);
                    gVar.y("bold".equalsIgnoreCase(attributeValue));
                    break;
                case 7:
                    if ("style".equals(xmlPullParser.getName())) {
                        gVar = e(gVar);
                        gVar.E(attributeValue);
                    }
                    break;
                case 8:
                    String strG2 = com.google.common.base.c.g(attributeValue);
                    strG2.getClass();
                    switch (strG2) {
                        case "baseContainer":
                        case "base":
                            gVar = e(gVar);
                            gVar.K(2);
                            break;
                        case "container":
                            gVar = e(gVar);
                            gVar.K(1);
                            break;
                        case "delimiter":
                            gVar = e(gVar);
                            gVar.K(4);
                            break;
                        case "textContainer":
                        case "text":
                            gVar = e(gVar);
                            gVar.K(3);
                            break;
                    }
                    break;
                case 9:
                    gVar = e(gVar);
                    try {
                        gVar.A(o.c(attributeValue));
                    } catch (IllegalArgumentException unused) {
                        l.a("Failed parsing color value: ", attributeValue, "TtmlParser");
                    }
                    break;
                case 10:
                    gVar = e(gVar);
                    gVar.L(o(attributeValue));
                    break;
                case 11:
                    String strG3 = com.google.common.base.c.g(attributeValue);
                    strG3.getClass();
                    if (strG3.equals("all")) {
                        gVar = e(gVar);
                        gVar.N(true);
                    } else if (strG3.equals("none")) {
                        gVar = e(gVar);
                        gVar.N(false);
                    }
                    break;
                case 12:
                    try {
                        gVar = e(gVar);
                        i(attributeValue, gVar);
                    } catch (SubtitleDecoderException unused2) {
                        l.a("Failed parsing fontSize value: ", attributeValue, "TtmlParser");
                    }
                    break;
                case 13:
                    gVar = e(gVar);
                    gVar.O(androidx.media3.extractor.text.ttml.b.a(attributeValue));
                    break;
                case 14:
                    String strG4 = com.google.common.base.c.g(attributeValue);
                    strG4.getClass();
                    if (strG4.equals("before")) {
                        gVar = e(gVar);
                        gVar.J(1);
                    } else if (strG4.equals("after")) {
                        gVar = e(gVar);
                        gVar.J(2);
                    }
                    break;
                case 15:
                    gVar = e(gVar);
                    try {
                        gVar.x(o.c(attributeValue));
                    } catch (IllegalArgumentException unused3) {
                        l.a("Failed parsing background value: ", attributeValue, "TtmlParser");
                    }
                    break;
                case 16:
                    gVar = e(gVar);
                    gVar.H(g(attributeValue));
                    break;
            }
        }
        return gVar;
    }

    private static String[] q(String str) {
        String strTrim = str.trim();
        return strTrim.isEmpty() ? new String[0] : r1.z2(strTrim, "\\s+");
    }

    private static long r(String str, a aVar) throws SubtitleDecoderException {
        double d10;
        double d11;
        double d12;
        Matcher matcher = f56923k.matcher(str);
        if (matcher.matches()) {
            String strGroup = matcher.group(1);
            strGroup.getClass();
            double d13 = Long.parseLong(strGroup) * 3600;
            matcher.group(2).getClass();
            double d14 = d13 + (Long.parseLong(r13) * 60);
            matcher.group(3).getClass();
            double d15 = d14 + Long.parseLong(r13);
            String strGroup2 = matcher.group(4);
            return (long) ((d15 + (strGroup2 != null ? Double.parseDouble(strGroup2) : 0.0d) + (matcher.group(5) != null ? Long.parseLong(r13) / aVar.f56934a : 0.0d) + (matcher.group(6) != null ? (Long.parseLong(r13) / ((double) aVar.f56935b)) / ((double) aVar.f56934a) : 0.0d)) * 1000000.0d);
        }
        Matcher matcher2 = f56924l.matcher(str);
        if (!matcher2.matches()) {
            throw new SubtitleDecoderException(q2.a("Malformed time expression: ", str));
        }
        String strGroup3 = matcher2.group(1);
        strGroup3.getClass();
        d10 = Double.parseDouble(strGroup3);
        String strGroup4 = matcher2.group(2);
        strGroup4.getClass();
        switch (strGroup4) {
            case "f":
                d11 = aVar.f56934a;
                d10 /= d11;
                return (long) (d10 * 1000000.0d);
            case "h":
                d12 = 3600.0d;
                break;
            case "m":
                d12 = 60.0d;
                break;
            case "t":
                d11 = aVar.f56936c;
                d10 /= d11;
                return (long) (d10 * 1000000.0d);
            case "ms":
                d11 = 1000.0d;
                d10 /= d11;
                return (long) (d10 * 1000000.0d);
            default:
                return (long) (d10 * 1000000.0d);
        }
        d10 *= d12;
        return (long) (d10 * 1000000.0d);
    }

    @q0
    private static b s(XmlPullParser xmlPullParser) {
        String strA = d2.a(xmlPullParser, "extent");
        if (strA == null) {
            return null;
        }
        Matcher matcher = f56928p.matcher(strA);
        if (!matcher.matches()) {
            c0.n("TtmlParser", "Ignoring non-pixel tts extent: ".concat(strA));
            return null;
        }
        try {
            String strGroup = matcher.group(1);
            strGroup.getClass();
            int i10 = Integer.parseInt(strGroup);
            String strGroup2 = matcher.group(2);
            strGroup2.getClass();
            return new b(i10, Integer.parseInt(strGroup2));
        } catch (NumberFormatException unused) {
            c0.n("TtmlParser", "Ignoring malformed tts extent: ".concat(strA));
            return null;
        }
    }

    @Override // androidx.media3.extractor.text.q
    public void a(byte[] bArr, int i10, int i11, q.b bVar, r<androidx.media3.extractor.text.d> rVar) {
        androidx.media3.extractor.text.h.c(d(bArr, i10, i11), bVar, rVar);
    }

    @Override // androidx.media3.extractor.text.q
    public int b() {
        return 1;
    }

    @Override // androidx.media3.extractor.text.q
    public j d(byte[] bArr, int i10, int i11) {
        char c10;
        try {
            XmlPullParser xmlPullParserNewPullParser = this.f56933a.newPullParser();
            HashMap map = new HashMap();
            HashMap map2 = new HashMap();
            HashMap map3 = new HashMap();
            map2.put("", new e(""));
            h hVar = null;
            xmlPullParserNewPullParser.setInput(new ByteArrayInputStream(bArr, i10, i11), null);
            ArrayDeque arrayDeque = new ArrayDeque();
            int i12 = 0;
            int iH = 15;
            a aVarJ = f56931s;
            b bVarS = null;
            for (int eventType = xmlPullParserNewPullParser.getEventType(); eventType != 1; eventType = xmlPullParserNewPullParser.getEventType()) {
                c cVar = (c) arrayDeque.peek();
                if (i12 == 0) {
                    String name = xmlPullParserNewPullParser.getName();
                    if (eventType == 2) {
                        if ("tt".equals(name)) {
                            aVarJ = j(xmlPullParserNewPullParser);
                            c10 = 15;
                            iH = h(xmlPullParserNewPullParser, 15);
                            bVarS = s(xmlPullParserNewPullParser);
                        } else {
                            c10 = 15;
                        }
                        a aVar = aVarJ;
                        b bVar = bVarS;
                        int i13 = iH;
                        if (f(name)) {
                            if ("head".equals(name)) {
                                k(xmlPullParserNewPullParser, map, i13, bVar, map2, map3);
                            } else {
                                try {
                                    c cVarM = m(xmlPullParserNewPullParser, cVar, map2, aVar);
                                    arrayDeque.push(cVarM);
                                    if (cVar != null) {
                                        cVar.a(cVarM);
                                    }
                                } catch (SubtitleDecoderException e10) {
                                    c0.o("TtmlParser", "Suppressing parser error", e10);
                                    i12++;
                                }
                            }
                            iH = i13;
                            bVarS = bVar;
                            aVarJ = aVar;
                        } else {
                            c0.h("TtmlParser", "Ignoring unsupported tag: " + xmlPullParserNewPullParser.getName());
                        }
                        i12++;
                        iH = i13;
                        bVarS = bVar;
                        aVarJ = aVar;
                    } else {
                        c10 = 15;
                        if (eventType == 4) {
                            cVar.getClass();
                            cVar.a(c.d(xmlPullParserNewPullParser.getText()));
                        } else if (eventType == 3) {
                            if (xmlPullParserNewPullParser.getName().equals("tt")) {
                                c cVar2 = (c) arrayDeque.peek();
                                cVar2.getClass();
                                hVar = new h(cVar2, map, map2, map3);
                            }
                            arrayDeque.pop();
                        }
                    }
                } else if (eventType == 2) {
                    i12++;
                } else if (eventType == 3) {
                    i12--;
                }
                xmlPullParserNewPullParser.next();
            }
            hVar.getClass();
            return hVar;
        } catch (IOException e11) {
            throw new IllegalStateException("Unexpected error when reading input.", e11);
        } catch (XmlPullParserException e12) {
            throw new IllegalStateException("Unable to decode source", e12);
        }
    }
}