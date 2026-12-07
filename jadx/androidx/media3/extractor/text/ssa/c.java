package androidx.media3.extractor.text.ssa;

import android.graphics.Color;
import android.graphics.PointF;
import android.text.TextUtils;
import androidx.annotation.l;
import androidx.annotation.q0;
import androidx.media3.common.util.c0;
import androidx.media3.common.util.r1;
import com.google.common.base.j0;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: SsaStyle.java */
/* JADX INFO: loaded from: classes3.dex */
final class c {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f56785k = "SsaStyle";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f56786l = -1;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int f56787m = 1;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int f56788n = 2;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int f56789o = 3;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int f56790p = 4;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int f56791q = 5;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int f56792r = 6;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final int f56793s = 7;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final int f56794t = 8;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final int f56795u = 9;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final int f56796v = -1;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final int f56797w = 1;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final int f56798x = 3;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f56799a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f56800b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @l
    @q0
    public final Integer f56801c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @l
    @q0
    public final Integer f56802d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f56803e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f56804f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f56805g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f56806h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f56807i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f56808j;

    /* JADX INFO: compiled from: SsaStyle.java */
    static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f56809a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f56810b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f56811c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f56812d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f56813e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f56814f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f56815g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final int f56816h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final int f56817i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final int f56818j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final int f56819k;

        private a(int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19, int i20) {
            this.f56809a = i10;
            this.f56810b = i11;
            this.f56811c = i12;
            this.f56812d = i13;
            this.f56813e = i14;
            this.f56814f = i15;
            this.f56815g = i16;
            this.f56816h = i17;
            this.f56817i = i18;
            this.f56818j = i19;
            this.f56819k = i20;
        }

        /* JADX WARN: Removed duplicated region for block: B:46:0x00bf  */
        @q0
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public static a a(String str) {
            String[] strArrSplit = TextUtils.split(str.substring(7), ",");
            int i10 = -1;
            int i11 = -1;
            int i12 = -1;
            int i13 = -1;
            int i14 = -1;
            int i15 = -1;
            int i16 = -1;
            int i17 = -1;
            int i18 = -1;
            int i19 = -1;
            for (int i20 = 0; i20 < strArrSplit.length; i20++) {
                String strG = com.google.common.base.c.g(strArrSplit[i20].trim());
                strG.getClass();
                switch (strG) {
                    case "italic":
                        i16 = i20;
                        break;
                    case "underline":
                        i17 = i20;
                        break;
                    case "strikeout":
                        i18 = i20;
                        break;
                    case "primarycolour":
                        i12 = i20;
                        break;
                    case "bold":
                        i15 = i20;
                        break;
                    case "name":
                        i10 = i20;
                        break;
                    case "fontsize":
                        i14 = i20;
                        break;
                    case "borderstyle":
                        i19 = i20;
                        break;
                    case "alignment":
                        i11 = i20;
                        break;
                    case "outlinecolour":
                        i13 = i20;
                        break;
                }
            }
            if (i10 != -1) {
                return new a(i10, i11, i12, i13, i14, i15, i16, i17, i18, i19, strArrSplit.length);
            }
            return null;
        }
    }

    /* JADX INFO: compiled from: SsaStyle.java */
    static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f56826a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @q0
        public final PointF f56827b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final String f56820c = "SsaStyle.Overrides";

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final String f56822e = "\\s*\\d+(?:\\.\\d+)?\\s*";

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final Pattern f56821d = Pattern.compile("\\{([^}]*)\\}");

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final Pattern f56823f = Pattern.compile(r1.V("\\\\pos\\((%1$s),(%1$s)\\)", "\\s*\\d+(?:\\.\\d+)?\\s*"));

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final Pattern f56824g = Pattern.compile(String.format(Locale.US, "\\\\move\\(%1$s,%1$s,(%1$s),(%1$s)(?:,%1$s,%1$s)?\\)", "\\s*\\d+(?:\\.\\d+)?\\s*"));

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final Pattern f56825h = Pattern.compile("\\\\an(\\d+)");

        private b(int i10, @q0 PointF pointF) {
            this.f56826a = i10;
            this.f56827b = pointF;
        }

        private static int a(String str) {
            Matcher matcher = f56825h.matcher(str);
            if (!matcher.find()) {
                return -1;
            }
            String strGroup = matcher.group(1);
            strGroup.getClass();
            return c.e(strGroup);
        }

        public static b b(String str) {
            Matcher matcher = f56821d.matcher(str);
            PointF pointF = null;
            int i10 = -1;
            while (matcher.find()) {
                String strGroup = matcher.group(1);
                strGroup.getClass();
                try {
                    PointF pointFC = c(strGroup);
                    if (pointFC != null) {
                        pointF = pointFC;
                    }
                } catch (RuntimeException unused) {
                }
                try {
                    int iA = a(strGroup);
                    if (iA != -1) {
                        i10 = iA;
                    }
                } catch (RuntimeException unused2) {
                }
            }
            return new b(i10, pointF);
        }

        @q0
        private static PointF c(String str) {
            String strGroup;
            String strGroup2;
            Matcher matcher = f56823f.matcher(str);
            Matcher matcher2 = f56824g.matcher(str);
            boolean zFind = matcher.find();
            boolean zFind2 = matcher2.find();
            if (zFind) {
                if (zFind2) {
                    c0.h("SsaStyle.Overrides", "Override has both \\pos(x,y) and \\move(x1,y1,x2,y2); using \\pos values. override='" + str + "'");
                }
                strGroup = matcher.group(1);
                strGroup2 = matcher.group(2);
            } else {
                if (!zFind2) {
                    return null;
                }
                strGroup = matcher2.group(1);
                strGroup2 = matcher2.group(2);
            }
            strGroup.getClass();
            float f10 = Float.parseFloat(strGroup.trim());
            strGroup2.getClass();
            return new PointF(f10, Float.parseFloat(strGroup2.trim()));
        }

        public static String d(String str) {
            return f56821d.matcher(str).replaceAll("");
        }
    }

    /* JADX INFO: renamed from: androidx.media3.extractor.text.ssa.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: SsaStyle.java */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface InterfaceC0475c {
    }

    /* JADX INFO: compiled from: SsaStyle.java */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface d {
    }

    private c(String str, int i10, @l @q0 Integer num, @l @q0 Integer num2, float f10, boolean z10, boolean z11, boolean z12, boolean z13, int i11) {
        this.f56799a = str;
        this.f56800b = i10;
        this.f56801c = num;
        this.f56802d = num2;
        this.f56803e = f10;
        this.f56804f = z10;
        this.f56805g = z11;
        this.f56806h = z12;
        this.f56807i = z13;
        this.f56808j = i11;
    }

    @q0
    public static c b(String str, a aVar) {
        boolean z10;
        boolean z11;
        j0.d(str.startsWith("Style:"));
        String[] strArrSplit = TextUtils.split(str.substring(6), ",");
        int length = strArrSplit.length;
        int i10 = aVar.f56819k;
        if (length != i10) {
            c0.n("SsaStyle", r1.V("Skipping malformed 'Style:' line (expected %s values, found %s): '%s'", Integer.valueOf(i10), Integer.valueOf(strArrSplit.length), str));
            return null;
        }
        try {
            String strTrim = strArrSplit[aVar.f56809a].trim();
            int i11 = aVar.f56810b;
            int iE = i11 != -1 ? e(strArrSplit[i11].trim()) : -1;
            int i12 = aVar.f56811c;
            Integer numH = i12 != -1 ? h(strArrSplit[i12].trim()) : null;
            int i13 = aVar.f56812d;
            Integer numH2 = i13 != -1 ? h(strArrSplit[i13].trim()) : null;
            int i14 = aVar.f56813e;
            float fI = i14 != -1 ? i(strArrSplit[i14].trim()) : -3.4028235E38f;
            int i15 = aVar.f56814f;
            boolean z12 = false;
            boolean z13 = true;
            if (i15 == -1 || !f(strArrSplit[i15].trim())) {
                z10 = false;
            } else {
                z10 = false;
                z12 = true;
            }
            int i16 = aVar.f56815g;
            if (i16 == -1 || !f(strArrSplit[i16].trim())) {
                z11 = true;
                z13 = z10;
            } else {
                z11 = true;
            }
            int i17 = aVar.f56816h;
            if (i17 == -1 || !f(strArrSplit[i17].trim())) {
                z11 = false;
            }
            int i18 = aVar.f56817i;
            boolean z14 = i18 != -1 && f(strArrSplit[i18].trim());
            int i19 = aVar.f56818j;
            return new c(strTrim, iE, numH, numH2, fI, z12, z13, z11, z14, i19 != -1 ? g(strArrSplit[i19].trim()) : -1);
        } catch (RuntimeException e10) {
            c0.o("SsaStyle", "Skipping malformed 'Style:' line: '" + str + "'", e10);
            return null;
        }
    }

    private static boolean c(int i10) {
        switch (i10) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
                return true;
            default:
                return false;
        }
    }

    private static boolean d(int i10) {
        return i10 == 1 || i10 == 3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int e(String str) {
        boolean z10;
        try {
            int i10 = Integer.parseInt(str.trim());
            switch (i10) {
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                case 9:
                    z10 = true;
                    break;
                default:
                    z10 = false;
                    break;
            }
            if (z10) {
                return i10;
            }
        } catch (NumberFormatException unused) {
        }
        androidx.media3.common.util.l.a("Ignoring unknown alignment: ", str, "SsaStyle");
        return -1;
    }

    private static boolean f(String str) {
        try {
            int i10 = Integer.parseInt(str);
            return i10 == 1 || i10 == -1;
        } catch (NumberFormatException e10) {
            c0.o("SsaStyle", "Failed to parse boolean value: '" + str + "'", e10);
            return false;
        }
    }

    private static int g(String str) {
        try {
            int i10 = Integer.parseInt(str.trim());
            if (d(i10)) {
                return i10;
            }
        } catch (NumberFormatException unused) {
        }
        androidx.media3.common.util.l.a("Ignoring unknown BorderStyle: ", str, "SsaStyle");
        return -1;
    }

    @l
    @q0
    public static Integer h(String str) {
        try {
            long j10 = str.startsWith("&H") ? Long.parseLong(str.substring(2), 16) : Long.parseLong(str);
            j0.d(j10 <= 4294967295L);
            return Integer.valueOf(Color.argb(com.google.common.primitives.l.e(((j10 >> 24) & 255) ^ 255), com.google.common.primitives.l.e(j10 & 255), com.google.common.primitives.l.e((j10 >> 8) & 255), com.google.common.primitives.l.e((j10 >> 16) & 255)));
        } catch (IllegalArgumentException e10) {
            c0.o("SsaStyle", "Failed to parse color expression: '" + str + "'", e10);
            return null;
        }
    }

    private static float i(String str) {
        try {
            return Float.parseFloat(str);
        } catch (NumberFormatException e10) {
            c0.o("SsaStyle", "Failed to parse font size: '" + str + "'", e10);
            return -3.4028235E38f;
        }
    }
}