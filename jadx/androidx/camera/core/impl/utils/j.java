package androidx.camera.core.impl.utils;

import android.location.Location;
import androidx.annotation.m1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.camera.core.c2;
import androidx.camera.core.j2;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: Exif.java */
/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final long f4816c = -1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final androidx.exifinterface.media.b f4827a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f4828b = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f4817d = "ThumbnailOrientation";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f4818e = "j";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f4822i = "K";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String f4823j = "M";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f4824k = "N";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final ThreadLocal<SimpleDateFormat> f4819f = new a();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final ThreadLocal<SimpleDateFormat> f4820g = new b();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final ThreadLocal<SimpleDateFormat> f4821h = new c();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final List<String> f4825l = o();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final List<String> f4826m = Arrays.asList("ImageWidth", "ImageLength", "PixelXDimension", "PixelYDimension", "Compression", "JPEGInterchangeFormat", "JPEGInterchangeFormatLength", "ThumbnailImageLength", "ThumbnailImageWidth", "ThumbnailOrientation");

    /* JADX INFO: compiled from: Exif.java */
    class a extends ThreadLocal<SimpleDateFormat> {
        a() {
        }

        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public SimpleDateFormat initialValue() {
            return new SimpleDateFormat("yyyy:MM:dd", Locale.US);
        }
    }

    /* JADX INFO: compiled from: Exif.java */
    class b extends ThreadLocal<SimpleDateFormat> {
        b() {
        }

        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public SimpleDateFormat initialValue() {
            return new SimpleDateFormat("HH:mm:ss", Locale.US);
        }
    }

    /* JADX INFO: compiled from: Exif.java */
    class c extends ThreadLocal<SimpleDateFormat> {
        c() {
        }

        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public SimpleDateFormat initialValue() {
            return new SimpleDateFormat("yyyy:MM:dd HH:mm:ss", Locale.US);
        }
    }

    /* JADX INFO: compiled from: Exif.java */
    private static final class d {

        /* JADX INFO: compiled from: Exif.java */
        static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final double f4829a;

            a(double d10) {
                this.f4829a = d10;
            }

            double a() {
                return this.f4829a / 2.23694d;
            }
        }

        private d() {
        }

        static a a(double d10) {
            return new a(d10 * 0.621371d);
        }

        static a b(double d10) {
            return new a(d10 * 1.15078d);
        }

        static a c(double d10) {
            return new a(d10);
        }
    }

    private j(androidx.exifinterface.media.b bVar) {
        this.f4827a = bVar;
    }

    private long B(@q0 String str) {
        if (str == null) {
            return -1L;
        }
        try {
            return e(str).getTime();
        } catch (ParseException unused) {
            return -1L;
        }
    }

    private long C(@q0 String str, @q0 String str2) {
        if (str == null && str2 == null) {
            return -1L;
        }
        if (str2 == null) {
            try {
                return d(str).getTime();
            } catch (ParseException unused) {
                return -1L;
            }
        }
        if (str != null) {
            return B(i.a(str, " ", str2));
        }
        try {
            return f(str2).getTime();
        } catch (ParseException unused2) {
            return -1L;
        }
    }

    private void a() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strG = g(jCurrentTimeMillis);
        this.f4827a.v0("DateTime", strG);
        try {
            this.f4827a.v0("SubSecTime", Long.toString(jCurrentTimeMillis - e(strG).getTime()));
        } catch (ParseException unused) {
        }
    }

    private static Date d(String str) throws ParseException {
        return f4819f.get().parse(str);
    }

    private static Date e(String str) throws ParseException {
        return f4821h.get().parse(str);
    }

    private static Date f(String str) throws ParseException {
        return f4820g.get().parse(str);
    }

    private static String g(long j10) {
        return f4821h.get().format(new Date(j10));
    }

    @o0
    public static j i(@o0 File file) throws IOException {
        return j(file.toString());
    }

    @o0
    public static j j(@o0 String str) throws IOException {
        return new j(new androidx.exifinterface.media.b(str));
    }

    @o0
    public static j k(@o0 c2 c2Var) throws IOException {
        ByteBuffer buffer = c2Var.w1()[0].getBuffer();
        buffer.rewind();
        byte[] bArr = new byte[buffer.capacity()];
        buffer.get(bArr);
        return l(new ByteArrayInputStream(bArr));
    }

    @o0
    public static j l(@o0 InputStream inputStream) throws IOException {
        return new j(new androidx.exifinterface.media.b(inputStream, 0));
    }

    @o0
    public static List<String> o() {
        return Arrays.asList("ImageWidth", "ImageLength", "BitsPerSample", "Compression", "PhotometricInterpretation", "Orientation", "SamplesPerPixel", "PlanarConfiguration", "YCbCrSubSampling", "YCbCrPositioning", "XResolution", "YResolution", "ResolutionUnit", "StripOffsets", "RowsPerStrip", "StripByteCounts", "JPEGInterchangeFormat", "JPEGInterchangeFormatLength", "TransferFunction", "WhitePoint", "PrimaryChromaticities", "YCbCrCoefficients", "ReferenceBlackWhite", "DateTime", "ImageDescription", "Make", "Model", "Software", "Artist", "Copyright", "ExifVersion", "FlashpixVersion", "ColorSpace", "Gamma", "PixelXDimension", "PixelYDimension", "ComponentsConfiguration", "CompressedBitsPerPixel", "MakerNote", "UserComment", "RelatedSoundFile", "DateTimeOriginal", "DateTimeDigitized", "OffsetTime", "OffsetTimeOriginal", "OffsetTimeDigitized", "SubSecTime", "SubSecTimeOriginal", "SubSecTimeDigitized", "ExposureTime", "FNumber", "ExposureProgram", "SpectralSensitivity", "PhotographicSensitivity", "OECF", "SensitivityType", "StandardOutputSensitivity", "RecommendedExposureIndex", "ISOSpeed", "ISOSpeedLatitudeyyy", "ISOSpeedLatitudezzz", "ShutterSpeedValue", "ApertureValue", "BrightnessValue", "ExposureBiasValue", "MaxApertureValue", "SubjectDistance", "MeteringMode", "LightSource", "Flash", "SubjectArea", "FocalLength", "FlashEnergy", "SpatialFrequencyResponse", "FocalPlaneXResolution", "FocalPlaneYResolution", "FocalPlaneResolutionUnit", "SubjectLocation", "ExposureIndex", "SensingMethod", "FileSource", "SceneType", "CFAPattern", "CustomRendered", "ExposureMode", "WhiteBalance", "DigitalZoomRatio", "FocalLengthIn35mmFilm", "SceneCaptureType", "GainControl", "Contrast", "Saturation", "Sharpness", "DeviceSettingDescription", "SubjectDistanceRange", "ImageUniqueID", "CameraOwnerName", "BodySerialNumber", "LensSpecification", "LensMake", "LensModel", "LensSerialNumber", "GPSVersionID", "GPSLatitudeRef", "GPSLatitude", "GPSLongitudeRef", "GPSLongitude", "GPSAltitudeRef", "GPSAltitude", "GPSTimeStamp", "GPSSatellites", "GPSStatus", "GPSMeasureMode", "GPSDOP", "GPSSpeedRef", "GPSSpeed", "GPSTrackRef", "GPSTrack", "GPSImgDirectionRef", "GPSImgDirection", "GPSMapDatum", "GPSDestLatitudeRef", "GPSDestLatitude", "GPSDestLongitudeRef", "GPSDestLongitude", "GPSDestBearingRef", "GPSDestBearing", "GPSDestDistanceRef", "GPSDestDistance", "GPSProcessingMethod", "GPSAreaInformation", "GPSDateStamp", "GPSDifferential", "GPSHPositioningError", "InteroperabilityIndex", "ThumbnailImageLength", "ThumbnailImageWidth", "ThumbnailOrientation", "DNGVersion", "DefaultCropSize", "ThumbnailImage", "PreviewImageStart", "PreviewImageLength", "AspectFrame", "SensorBottomBorder", "SensorLeftBorder", "SensorRightBorder", "SensorTopBorder", "ISO", "JpgFromRaw", "Xmp", "NewSubfileType", "SubfileType");
    }

    public boolean A() {
        int iV = v();
        return iV == 4 || iV == 5 || iV == 7;
    }

    public void D() {
        this.f4827a.v0("GPSProcessingMethod", null);
        this.f4827a.v0("GPSLatitude", null);
        this.f4827a.v0("GPSLatitudeRef", null);
        this.f4827a.v0("GPSLongitude", null);
        this.f4827a.v0("GPSLongitudeRef", null);
        this.f4827a.v0("GPSAltitude", null);
        this.f4827a.v0("GPSAltitudeRef", null);
        this.f4827a.v0("GPSSpeed", null);
        this.f4827a.v0("GPSSpeedRef", null);
        this.f4827a.v0("GPSDateStamp", null);
        this.f4827a.v0("GPSTimeStamp", null);
    }

    public void E() {
        this.f4827a.v0("DateTime", null);
        this.f4827a.v0("DateTimeOriginal", null);
        this.f4827a.v0("DateTimeDigitized", null);
        this.f4827a.v0("SubSecTime", null);
        this.f4827a.v0("SubSecTimeOriginal", null);
        this.f4827a.v0("SubSecTimeDigitized", null);
        this.f4828b = true;
    }

    public void F(int i10) {
        if (i10 % 90 != 0) {
            j2.q(f4818e, String.format(Locale.US, "Can only rotate in right angles (eg. 0, 90, 180, 270). %d is unsupported.", Integer.valueOf(i10)));
            this.f4827a.v0("Orientation", String.valueOf(0));
            return;
        }
        int i11 = i10 % 360;
        int iV = v();
        while (i11 < 0) {
            i11 += 90;
            switch (iV) {
                case 2:
                    iV = 5;
                    break;
                case 3:
                case 8:
                    iV = 6;
                    break;
                case 4:
                    iV = 7;
                    break;
                case 5:
                    iV = 4;
                    break;
                case 6:
                    iV = 1;
                    break;
                case 7:
                    iV = 2;
                    break;
                default:
                    iV = 8;
                    break;
            }
        }
        while (i11 > 0) {
            i11 -= 90;
            switch (iV) {
                case 2:
                    iV = 7;
                    break;
                case 3:
                    iV = 8;
                    break;
                case 4:
                    iV = 5;
                    break;
                case 5:
                    iV = 2;
                    break;
                case 6:
                    iV = 3;
                    break;
                case 7:
                    iV = 4;
                    break;
                case 8:
                    iV = 1;
                    break;
                default:
                    iV = 6;
                    break;
            }
        }
        this.f4827a.v0("Orientation", String.valueOf(iV));
    }

    public void G() throws IOException {
        if (!this.f4828b) {
            a();
        }
        this.f4827a.q0();
    }

    public void H(@q0 String str) {
        this.f4827a.v0("ImageDescription", str);
    }

    public void I(int i10) {
        this.f4827a.v0("Orientation", String.valueOf(i10));
    }

    public void b(@o0 Location location) {
        this.f4827a.x0(location);
    }

    public void c() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strG = g(jCurrentTimeMillis);
        this.f4827a.v0("DateTimeOriginal", strG);
        this.f4827a.v0("DateTimeDigitized", strG);
        try {
            String string = Long.toString(jCurrentTimeMillis - e(strG).getTime());
            this.f4827a.v0("SubSecTimeOriginal", string);
            this.f4827a.v0("SubSecTimeDigitized", string);
        } catch (ParseException unused) {
        }
        this.f4828b = false;
    }

    public void h(@o0 j jVar) {
        ArrayList arrayList = new ArrayList(f4825l);
        arrayList.removeAll(f4826m);
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            String str = (String) obj;
            String strI = this.f4827a.i(str);
            String strI2 = jVar.f4827a.i(str);
            if (strI != null && !strI.equals(strI2)) {
                jVar.f4827a.v0(str, strI);
            }
        }
    }

    public void m() {
        int i10;
        switch (v()) {
            case 2:
                i10 = 1;
                break;
            case 3:
                i10 = 4;
                break;
            case 4:
                i10 = 3;
                break;
            case 5:
                i10 = 6;
                break;
            case 6:
                i10 = 5;
                break;
            case 7:
                i10 = 8;
                break;
            case 8:
                i10 = 7;
                break;
            default:
                i10 = 2;
                break;
        }
        this.f4827a.v0("Orientation", String.valueOf(i10));
    }

    public void n() {
        int i10;
        switch (v()) {
            case 2:
                i10 = 3;
                break;
            case 3:
                i10 = 2;
                break;
            case 4:
                i10 = 1;
                break;
            case 5:
                i10 = 8;
                break;
            case 6:
                i10 = 7;
                break;
            case 7:
                i10 = 6;
                break;
            case 8:
                i10 = 5;
                break;
            default:
                i10 = 4;
                break;
        }
        this.f4827a.v0("Orientation", String.valueOf(i10));
    }

    @q0
    public String p() {
        return this.f4827a.i("ImageDescription");
    }

    @o0
    @m1
    public androidx.exifinterface.media.b q() {
        return this.f4827a;
    }

    public int r() {
        return this.f4827a.l("ImageLength", 0);
    }

    public long s() {
        long jB = B(this.f4827a.i("DateTime"));
        if (jB == -1) {
            return -1L;
        }
        String strI = this.f4827a.i("SubSecTime");
        if (strI == null) {
            return jB;
        }
        try {
            long j10 = Long.parseLong(strI);
            while (j10 > 1000) {
                j10 /= 10;
            }
            return jB + j10;
        } catch (NumberFormatException unused) {
            return jB;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00a9  */
    @q0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Location t() {
        byte b10;
        String strI = this.f4827a.i("GPSProcessingMethod");
        double[] dArrV = this.f4827a.v();
        double dH = this.f4827a.h(0.0d);
        double dK = this.f4827a.k("GPSSpeed", 0.0d);
        String strI2 = this.f4827a.i("GPSSpeedRef");
        if (strI2 == null) {
            strI2 = "K";
        }
        long jC = C(this.f4827a.i("GPSDateStamp"), this.f4827a.i("GPSTimeStamp"));
        if (dArrV == null) {
            return null;
        }
        if (strI == null) {
            strI = f4818e;
        }
        Location location = new Location(strI);
        location.setLatitude(dArrV[0]);
        location.setLongitude(dArrV[1]);
        if (dH != 0.0d) {
            location.setAltitude(dH);
        }
        if (dK != 0.0d) {
            int iHashCode = strI2.hashCode();
            if (iHashCode == 75) {
                if (strI2.equals("K")) {
                    b10 = 2;
                }
                location.setSpeed((float) (b10 != 0 ? b10 != 1 ? d.a(dK).a() : d.b(dK).a() : new d.a(dK).a()));
            } else if (iHashCode != 77) {
                b10 = (iHashCode == 78 && strI2.equals("N")) ? (byte) 1 : (byte) -1;
                location.setSpeed((float) (b10 != 0 ? b10 != 1 ? d.a(dK).a() : d.b(dK).a() : new d.a(dK).a()));
            } else {
                if (strI2.equals("M")) {
                    b10 = 0;
                }
                location.setSpeed((float) (b10 != 0 ? b10 != 1 ? d.a(dK).a() : d.b(dK).a() : new d.a(dK).a()));
            }
        }
        if (jC != -1) {
            location.setTime(jC);
        }
        return location;
    }

    public String toString() {
        return String.format(Locale.ENGLISH, "Exif{width=%s, height=%s, rotation=%d, isFlippedVertically=%s, isFlippedHorizontally=%s, location=%s, timestamp=%s, description=%s}", Integer.valueOf(y()), Integer.valueOf(r()), Integer.valueOf(w()), Boolean.valueOf(A()), Boolean.valueOf(z()), t(), Long.valueOf(x()), p());
    }

    @q0
    @m1
    public String u() {
        return this.f4827a.i("Xmp");
    }

    public int v() {
        return this.f4827a.l("Orientation", 0);
    }

    public int w() {
        switch (v()) {
            case 3:
            case 4:
                return org.objectweb.asm.w.f117711o3;
            case 5:
                return 270;
            case 6:
            case 7:
                return 90;
            case 8:
                return 270;
            default:
                return 0;
        }
    }

    public long x() {
        long jB = B(this.f4827a.i("DateTimeOriginal"));
        if (jB == -1) {
            return -1L;
        }
        String strI = this.f4827a.i("SubSecTimeOriginal");
        if (strI == null) {
            return jB;
        }
        try {
            long j10 = Long.parseLong(strI);
            while (j10 > 1000) {
                j10 /= 10;
            }
            return jB + j10;
        } catch (NumberFormatException unused) {
            return jB;
        }
    }

    public int y() {
        return this.f4827a.l("ImageWidth", 0);
    }

    public boolean z() {
        return v() == 2;
    }
}