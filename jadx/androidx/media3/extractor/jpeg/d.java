package androidx.media3.extractor.jpeg;

import androidx.annotation.q0;
import androidx.camera.core.k;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.c0;
import androidx.media3.common.util.d2;
import androidx.media3.extractor.jpeg.c;
import com.google.common.collect.k6;
import java.io.IOException;
import java.io.StringReader;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* JADX INFO: compiled from: XmpMotionPhotoDescriptionParser.java */
/* JADX INFO: loaded from: classes3.dex */
final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f55536a = "MotionPhotoXmpParser";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String[] f55537b = {"Camera:MotionPhoto", "GCamera:MotionPhoto", "Camera:MicroVideo", "GCamera:MicroVideo"};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String[] f55538c = {"Camera:MotionPhotoPresentationTimestampUs", "GCamera:MotionPhotoPresentationTimestampUs", "Camera:MicroVideoPresentationTimestampUs", "GCamera:MicroVideoPresentationTimestampUs"};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String[] f55539d = {"Camera:MicroVideoOffset", "GCamera:MicroVideoOffset"};

    private d() {
    }

    public static boolean a(@q0 String str) {
        if (str == null) {
            return false;
        }
        for (String str2 : f55537b) {
            if (str.contains(str2 + "=\"1\"")) {
                return true;
            }
        }
        return false;
    }

    @q0
    public static c b(String str) throws IOException {
        try {
            return c(str);
        } catch (ParserException | NumberFormatException | XmlPullParserException unused) {
            c0.n("MotionPhotoXmpParser", "Ignoring unexpected XMP metadata");
            return null;
        }
    }

    @q0
    private static c c(String str) throws XmlPullParserException, IOException {
        XmlPullParser xmlPullParserNewPullParser = XmlPullParserFactory.newInstance().newPullParser();
        xmlPullParserNewPullParser.setInput(new StringReader(str));
        xmlPullParserNewPullParser.next();
        if (!d2.f(xmlPullParserNewPullParser, "x:xmpmeta")) {
            throw ParserException.a("Couldn't find xmp metadata", null);
        }
        k6<c.a> k6VarI = k6.I();
        long jF = -9223372036854775807L;
        do {
            xmlPullParserNewPullParser.next();
            if (d2.f(xmlPullParserNewPullParser, "rdf:Description")) {
                if (!e(xmlPullParserNewPullParser)) {
                    return null;
                }
                jF = f(xmlPullParserNewPullParser);
                k6VarI = d(xmlPullParserNewPullParser);
            } else if (d2.f(xmlPullParserNewPullParser, "Container:Directory")) {
                k6VarI = g(xmlPullParserNewPullParser, "Container", "Item");
            } else if (d2.f(xmlPullParserNewPullParser, "GContainer:Directory")) {
                k6VarI = g(xmlPullParserNewPullParser, "GContainer", "GContainerItem");
            }
        } while (!d2.d(xmlPullParserNewPullParser, "x:xmpmeta"));
        if (k6VarI.isEmpty()) {
            return null;
        }
        return new c(jF, k6VarI);
    }

    private static k6<c.a> d(XmlPullParser xmlPullParser) {
        for (String str : f55539d) {
            String strA = d2.a(xmlPullParser, str);
            if (strA != null) {
                return k6.M(new c.a("image/jpeg", "Primary", 0L, 0L), new c.a("video/mp4", "MotionPhoto", Long.parseLong(strA), 0L));
            }
        }
        return k6.I();
    }

    private static boolean e(XmlPullParser xmlPullParser) {
        for (String str : f55537b) {
            String strA = d2.a(xmlPullParser, str);
            if (strA != null) {
                return Integer.parseInt(strA) == 1;
            }
        }
        return false;
    }

    private static long f(XmlPullParser xmlPullParser) {
        for (String str : f55538c) {
            String strA = d2.a(xmlPullParser, str);
            if (strA != null) {
                long j10 = Long.parseLong(strA);
                if (j10 == -1) {
                    return -9223372036854775807L;
                }
                return j10;
            }
        }
        return -9223372036854775807L;
    }

    private static k6<c.a> g(XmlPullParser xmlPullParser, String str, String str2) throws XmlPullParserException, IOException {
        k6.a aVarS = k6.s();
        String strA = k.a(str, ":Item");
        String strA2 = k.a(str, ":Directory");
        do {
            xmlPullParser.next();
            if (d2.f(xmlPullParser, strA)) {
                String strA3 = k.a(str2, ":Mime");
                String strA4 = k.a(str2, ":Semantic");
                String strA5 = k.a(str2, ":Length");
                String strA6 = k.a(str2, ":Padding");
                String strA7 = d2.a(xmlPullParser, strA3);
                String strA8 = d2.a(xmlPullParser, strA4);
                String strA9 = d2.a(xmlPullParser, strA5);
                String strA10 = d2.a(xmlPullParser, strA6);
                if (strA7 == null || strA8 == null) {
                    return k6.I();
                }
                aVarS.j(new c.a(strA7, strA8, strA9 != null ? Long.parseLong(strA9) : 0L, strA10 != null ? Long.parseLong(strA10) : 0L));
            }
        } while (!d2.d(xmlPullParser, strA2));
        return aVarS.e();
    }
}