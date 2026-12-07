package androidx.camera.core.impl.utils;

import android.os.Build;
import android.util.Pair;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.camera.camera2.internal.y4;
import androidx.camera.core.c2;
import androidx.camera.core.impl.u;
import androidx.camera.core.j2;
import androidx.collection.n3;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: ExifData.java */
/* JADX INFO: loaded from: classes.dex */
public class l {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final boolean f4853d = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final o[] f4859j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final o[] f4860k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final o[] f4861l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    static final o[] f4862m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final o[] f4863n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    static final o[][] f4864o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    static final int f4865p = 0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    static final int f4866q = 1;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    static final int f4867r = 2;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    static final int f4868s = 3;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    static final HashSet<String> f4869t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final int f4870u = 1000;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<Map<String, k>> f4871a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ByteOrder f4872b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f4852c = "ExifData";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final String f4855f = "ExifIFDPointer";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final String f4856g = "GPSInfoIFDPointer";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static final String f4857h = "InteroperabilityIFDPointer";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static final String f4858i = "SubIFDPointer";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final String[] f4854e = {"", "BYTE", "STRING", "USHORT", "ULONG", "URATIONAL", "SBYTE", "UNDEFINED", "SSHORT", "SLONG", "SRATIONAL", "SINGLE", "DOUBLE", "IFD"};

    /* JADX INFO: compiled from: ExifData.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f4873a;

        static {
            int[] iArr = new int[u.g.values().length];
            f4873a = iArr;
            try {
                iArr[u.g.READY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f4873a[u.g.NONE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f4873a[u.g.FIRED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: compiled from: ExifData.java */
    public static final class b {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final int f4877f = 19;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final List<Map<String, k>> f4879a = Collections.list(new C0019b());

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ByteOrder f4880b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final Pattern f4874c = Pattern.compile("^(\\d{2}):(\\d{2}):(\\d{2})$");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final Pattern f4875d = Pattern.compile("^(\\d{4}):(\\d{2}):(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final Pattern f4876e = Pattern.compile("^(\\d{4})-(\\d{2})-(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        static final List<HashMap<String, o>> f4878g = Collections.list(new a());

        /* JADX INFO: compiled from: ExifData.java */
        class a implements Enumeration<HashMap<String, o>> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f4881a = 0;

            a() {
            }

            @Override // java.util.Enumeration
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public HashMap<String, o> nextElement() {
                HashMap<String, o> map = new HashMap<>();
                for (o oVar : l.f4864o[this.f4881a]) {
                    map.put(oVar.f4912b, oVar);
                }
                this.f4881a++;
                return map;
            }

            @Override // java.util.Enumeration
            public boolean hasMoreElements() {
                return this.f4881a < l.f4864o.length;
            }
        }

        /* JADX INFO: renamed from: androidx.camera.core.impl.utils.l$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ExifData.java */
        class C0019b implements Enumeration<Map<String, k>> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f4882a = 0;

            C0019b() {
            }

            @Override // java.util.Enumeration
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Map<String, k> nextElement() {
                this.f4882a++;
                return new HashMap();
            }

            @Override // java.util.Enumeration
            public boolean hasMoreElements() {
                return this.f4882a < l.f4864o.length;
            }
        }

        /* JADX INFO: compiled from: ExifData.java */
        class c implements Enumeration<Map<String, k>> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final Enumeration<Map<String, k>> f4884a;

            c() {
                this.f4884a = Collections.enumeration(b.this.f4879a);
            }

            @Override // java.util.Enumeration
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Map<String, k> nextElement() {
                return new HashMap(this.f4884a.nextElement());
            }

            @Override // java.util.Enumeration
            public boolean hasMoreElements() {
                return this.f4884a.hasMoreElements();
            }
        }

        b(@o0 ByteOrder byteOrder) {
            this.f4880b = byteOrder;
        }

        private static Pair<Integer, Integer> b(String str) {
            if (str.contains(",")) {
                String[] strArrSplit = str.split(",", -1);
                Pair<Integer, Integer> pairB = b(strArrSplit[0]);
                if (((Integer) pairB.first).intValue() == 2) {
                    return pairB;
                }
                for (int i10 = 1; i10 < strArrSplit.length; i10++) {
                    Pair<Integer, Integer> pairB2 = b(strArrSplit[i10]);
                    int iIntValue = (((Integer) pairB2.first).equals(pairB.first) || ((Integer) pairB2.second).equals(pairB.first)) ? ((Integer) pairB.first).intValue() : -1;
                    int iIntValue2 = (((Integer) pairB.second).intValue() == -1 || !(((Integer) pairB2.first).equals(pairB.second) || ((Integer) pairB2.second).equals(pairB.second))) ? -1 : ((Integer) pairB.second).intValue();
                    if (iIntValue == -1 && iIntValue2 == -1) {
                        return new Pair<>(2, -1);
                    }
                    if (iIntValue == -1) {
                        pairB = new Pair<>(Integer.valueOf(iIntValue2), -1);
                    } else if (iIntValue2 == -1) {
                        pairB = new Pair<>(Integer.valueOf(iIntValue), -1);
                    }
                }
                return pairB;
            }
            if (!str.contains("/")) {
                try {
                    try {
                        long j10 = Long.parseLong(str);
                        return (j10 < 0 || j10 > okhttp3.internal.ws.g.f115525t) ? j10 < 0 ? new Pair<>(9, -1) : new Pair<>(4, -1) : new Pair<>(3, 4);
                    } catch (NumberFormatException unused) {
                        return new Pair<>(2, -1);
                    }
                } catch (NumberFormatException unused2) {
                    Double.parseDouble(str);
                    return new Pair<>(12, -1);
                }
            }
            String[] strArrSplit2 = str.split("/", -1);
            if (strArrSplit2.length == 2) {
                try {
                    long j11 = (long) Double.parseDouble(strArrSplit2[0]);
                    long j12 = (long) Double.parseDouble(strArrSplit2[1]);
                    if (j11 >= 0 && j12 >= 0) {
                        if (j11 <= n3.f6103c && j12 <= n3.f6103c) {
                            return new Pair<>(10, 5);
                        }
                        return new Pair<>(5, -1);
                    }
                    return new Pair<>(10, -1);
                } catch (NumberFormatException unused3) {
                }
            }
            return new Pair<>(2, -1);
        }

        private void e(@o0 String str, @o0 String str2, @o0 List<Map<String, k>> list) {
            Iterator<Map<String, k>> it = list.iterator();
            while (it.hasNext()) {
                if (it.next().containsKey(str)) {
                    return;
                }
            }
            f(str, str2, list);
        }

        /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Failed to find switch 'out' block (already processed)
            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.calcSwitchOut(SwitchRegionMaker.java:217)
            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:68)
            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:112)
            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
            	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:102)
            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
            	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:102)
            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
            	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:125)
            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:89)
            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:48)
            	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
            */
        private void f(@androidx.annotation.o0 java.lang.String r17, @androidx.annotation.q0 java.lang.String r18, @androidx.annotation.o0 java.util.List<java.util.Map<java.lang.String, androidx.camera.core.impl.utils.k>> r19) {
            /*
                Method dump skipped, instruction units count: 746
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.camera.core.impl.utils.l.b.f(java.lang.String, java.lang.String, java.util.List):void");
        }

        @o0
        public l a() {
            ArrayList list = Collections.list(new c());
            if (!list.get(1).isEmpty()) {
                e("ExposureProgram", String.valueOf(0), list);
                e("ExifVersion", "0230", list);
                e("ComponentsConfiguration", "1,2,3,0", list);
                e("MeteringMode", String.valueOf(0), list);
                e("LightSource", String.valueOf(0), list);
                e("FlashpixVersion", "0100", list);
                e("FocalPlaneResolutionUnit", String.valueOf(2), list);
                e("FileSource", String.valueOf(3), list);
                e("SceneType", String.valueOf(1), list);
                e("CustomRendered", String.valueOf(0), list);
                e("SceneCaptureType", String.valueOf(0), list);
                e("Contrast", String.valueOf(0), list);
                e("Saturation", String.valueOf(0), list);
                e("Sharpness", String.valueOf(0), list);
            }
            if (!list.get(2).isEmpty()) {
                e("GPSVersionID", "2300", list);
                e("GPSSpeedRef", "K", list);
                e("GPSTrackRef", "T", list);
                e("GPSImgDirectionRef", "T", list);
                e("GPSDestBearingRef", "T", list);
                e("GPSDestDistanceRef", "K", list);
            }
            return new l(this.f4880b, list);
        }

        @o0
        public b c(@o0 String str) {
            f(str, null, this.f4879a);
            return this;
        }

        @o0
        public b d(@o0 String str, @o0 String str2) {
            f(str, str2, this.f4879a);
            return this;
        }

        @o0
        public b g(long j10) {
            f("ExposureTime", String.valueOf(j10 / TimeUnit.SECONDS.toNanos(1L)), this.f4879a);
            return this;
        }

        @o0
        public b h(@o0 u.g gVar) {
            int i10;
            if (gVar == u.g.UNKNOWN) {
                return this;
            }
            int i11 = a.f4873a[gVar.ordinal()];
            if (i11 == 1) {
                i10 = 0;
            } else if (i11 == 2) {
                i10 = 32;
            } else {
                if (i11 != 3) {
                    j2.q("ExifData", "Unknown flash state: " + gVar);
                    return this;
                }
                i10 = 1;
            }
            if ((i10 & 1) == 1) {
                d("LightSource", String.valueOf(4));
            }
            f("Flash", String.valueOf(i10), this.f4879a);
            return this;
        }

        @o0
        public b i(float f10) {
            f("FocalLength", new p((long) (f10 * 1000.0f), 1000L).toString(), this.f4879a);
            return this;
        }

        @o0
        public b j(int i10) {
            f("ImageLength", String.valueOf(i10), this.f4879a);
            return this;
        }

        @o0
        public b k(int i10) {
            f("ImageWidth", String.valueOf(i10), this.f4879a);
            return this;
        }

        @o0
        public b l(int i10) {
            f("SensitivityType", String.valueOf(3), this.f4879a);
            f("PhotographicSensitivity", String.valueOf(Math.min(65535, i10)), this.f4879a);
            return this;
        }

        @o0
        public b m(float f10) {
            f("FNumber", String.valueOf(f10), this.f4879a);
            return this;
        }

        @o0
        public b n(int i10) {
            int i11;
            if (i10 == 0) {
                i11 = 1;
            } else if (i10 == 90) {
                i11 = 6;
            } else if (i10 == 180) {
                i11 = 3;
            } else if (i10 != 270) {
                j2.q("ExifData", "Unexpected orientation value: " + i10 + ". Must be one of 0, 90, 180, 270.");
                i11 = 0;
            } else {
                i11 = 8;
            }
            f("Orientation", String.valueOf(i11), this.f4879a);
            return this;
        }

        @o0
        public b o(@o0 c cVar) {
            int iOrdinal = cVar.ordinal();
            f("WhiteBalance", iOrdinal != 0 ? iOrdinal != 1 ? null : String.valueOf(1) : String.valueOf(0), this.f4879a);
            return this;
        }
    }

    /* JADX INFO: compiled from: ExifData.java */
    public enum c {
        AUTO,
        MANUAL
    }

    static {
        o[] oVarArr = {new o("ImageWidth", 256, 3, 4), new o("ImageLength", 257, 3, 4), new o("Make", 271, 2), new o("Model", 272, 2), new o("Orientation", 274, 3), new o("XResolution", 282, 5), new o("YResolution", 283, 5), new o("ResolutionUnit", 296, 3), new o("Software", 305, 2), new o("DateTime", 306, 2), new o("YCbCrPositioning", 531, 3), new o("SubIFDPointer", 330, 4), new o("ExifIFDPointer", 34665, 4), new o("GPSInfoIFDPointer", 34853, 4)};
        f4859j = oVarArr;
        o[] oVarArr2 = {new o("ExposureTime", 33434, 5), new o("FNumber", 33437, 5), new o("ExposureProgram", 34850, 3), new o("PhotographicSensitivity", 34855, 3), new o("SensitivityType", 34864, 3), new o("ExifVersion", 36864, 2), new o("DateTimeOriginal", 36867, 2), new o("DateTimeDigitized", 36868, 2), new o("ComponentsConfiguration", 37121, 7), new o("ShutterSpeedValue", 37377, 10), new o("ApertureValue", 37378, 5), new o("BrightnessValue", 37379, 10), new o("ExposureBiasValue", 37380, 10), new o("MaxApertureValue", 37381, 5), new o("MeteringMode", 37383, 3), new o("LightSource", 37384, 3), new o("Flash", 37385, 3), new o("FocalLength", 37386, 5), new o("SubSecTime", 37520, 2), new o("SubSecTimeOriginal", 37521, 2), new o("SubSecTimeDigitized", 37522, 2), new o("FlashpixVersion", org.apache.tools.zip.d.f116355i2, 7), new o("ColorSpace", 40961, 3), new o("PixelXDimension", 40962, 3, 4), new o("PixelYDimension", 40963, 3, 4), new o("InteroperabilityIFDPointer", 40965, 4), new o("FocalPlaneResolutionUnit", 41488, 3), new o("SensingMethod", 41495, 3), new o("FileSource", 41728, 7), new o("SceneType", 41729, 7), new o("CustomRendered", 41985, 3), new o("ExposureMode", 41986, 3), new o("WhiteBalance", 41987, 3), new o("SceneCaptureType", 41990, 3), new o("Contrast", 41992, 3), new o("Saturation", 41993, 3), new o("Sharpness", 41994, 3)};
        f4860k = oVarArr2;
        o[] oVarArr3 = {new o("GPSVersionID", 0, 1), new o("GPSLatitudeRef", 1, 2), new o("GPSLatitude", 2, 5, 10), new o("GPSLongitudeRef", 3, 2), new o("GPSLongitude", 4, 5, 10), new o("GPSAltitudeRef", 5, 1), new o("GPSAltitude", 6, 5), new o("GPSTimeStamp", 7, 5), new o("GPSSpeedRef", 12, 2), new o("GPSTrackRef", 14, 2), new o("GPSImgDirectionRef", 16, 2), new o("GPSDestBearingRef", 23, 2), new o("GPSDestDistanceRef", 25, 2)};
        f4861l = oVarArr3;
        f4862m = new o[]{new o("SubIFDPointer", 330, 4), new o("ExifIFDPointer", 34665, 4), new o("GPSInfoIFDPointer", 34853, 4), new o("InteroperabilityIFDPointer", 40965, 4)};
        o[] oVarArr4 = {new o("InteroperabilityIndex", 1, 2)};
        f4863n = oVarArr4;
        f4864o = new o[][]{oVarArr, oVarArr2, oVarArr3, oVarArr4};
        f4869t = new HashSet<>(Arrays.asList("FNumber", "ExposureTime", "GPSTimeStamp"));
    }

    l(ByteOrder byteOrder, List<Map<String, k>> list) {
        androidx.core.util.t.o(list.size() == f4864o.length, "Malformed attributes list. Number of IFDs mismatch.");
        this.f4872b = byteOrder;
        this.f4871a = list;
    }

    @o0
    public static b a() {
        b bVar = new b(ByteOrder.BIG_ENDIAN);
        bVar.d("Orientation", String.valueOf(1));
        bVar.d("XResolution", "72/1");
        bVar.d("YResolution", "72/1");
        bVar.d("ResolutionUnit", String.valueOf(2));
        bVar.d("YCbCrPositioning", String.valueOf(1));
        bVar.d("Make", Build.MANUFACTURER);
        bVar.d("Model", Build.MODEL);
        return bVar;
    }

    @o0
    public static l b(@o0 c2 c2Var, int i10) {
        b bVarA = a();
        if (c2Var.l2() != null) {
            c2Var.l2().b(bVarA);
        }
        bVarA.n(i10);
        bVarA.k(c2Var.getWidth());
        bVarA.j(c2Var.getHeight());
        return bVarA.a();
    }

    @q0
    private k f(@o0 String str) {
        if ("ISOSpeedRatings".equals(str)) {
            str = "PhotographicSensitivity";
        }
        for (int i10 = 0; i10 < f4864o.length; i10++) {
            k kVar = this.f4871a.get(i10).get(str);
            if (kVar != null) {
                return kVar;
            }
        }
        return null;
    }

    @q0
    public String c(@o0 String str) {
        k kVarF = f(str);
        if (kVarF != null) {
            if (!f4869t.contains(str)) {
                return kVarF.q(this.f4872b);
            }
            if (str.equals("GPSTimeStamp")) {
                int i10 = kVarF.f4848a;
                if (i10 != 5 && i10 != 10) {
                    j2.q("ExifData", "GPS Timestamp format is not rational. format=" + kVarF.f4848a);
                    return null;
                }
                p[] pVarArr = (p[]) kVarF.r(this.f4872b);
                if (pVarArr != null && pVarArr.length == 3) {
                    return String.format(Locale.US, "%02d:%02d:%02d", Integer.valueOf((int) (pVarArr[0].b() / pVarArr[0].a())), Integer.valueOf((int) (pVarArr[1].b() / pVarArr[1].a())), Integer.valueOf((int) (pVarArr[2].b() / pVarArr[2].a())));
                }
                j2.q("ExifData", "Invalid GPS Timestamp array. array=" + Arrays.toString(pVarArr));
                return null;
            }
            try {
                return Double.toString(kVarF.o(this.f4872b));
            } catch (NumberFormatException unused) {
            }
        }
        return null;
    }

    @o0
    Map<String, k> d(int i10) {
        androidx.core.util.t.g(i10, 0, f4864o.length, y4.a("Invalid IFD index: ", i10, ". Index should be between [0, EXIF_TAGS.length] "));
        return this.f4871a.get(i10);
    }

    @o0
    public ByteOrder e() {
        return this.f4872b;
    }
}