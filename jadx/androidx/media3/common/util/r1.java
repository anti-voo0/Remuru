package androidx.media3.common.util;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.Service;
import android.app.UiModeManager;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.database.DatabaseUtils;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.hardware.display.DisplayManager;
import android.media.AudioFormat;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcel;
import android.os.SystemClock;
import android.security.NetworkSecurityPolicy;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.Base64;
import android.util.SparseArray;
import android.util.SparseLongArray;
import android.view.Display;
import android.view.WindowManager;
import androidx.camera.camera2.internal.y4;
import androidx.compose.foundation.layout.o9;
import androidx.compose.material3.ob;
import androidx.media3.common.ParserException;
import androidx.media3.common.PlaybackException;
import androidx.media3.common.a0;
import androidx.media3.common.audio.AudioProcessor;
import androidx.media3.common.m0;
import androidx.media3.common.m1;
import androidx.media3.common.z0;
import com.google.common.collect.k6;
import com.google.common.io.BaseEncoding;
import com.google.common.util.concurrent.m2;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Formatter;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.MissingResourceException;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.TimeZone;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.DataFormatException;
import java.util.zip.GZIPOutputStream;
import java.util.zip.Inflater;
import org.apache.http.HttpStatus;

/* JADX INFO: compiled from: Util.java */
/* JADX INFO: loaded from: classes3.dex */
public final class r1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @h1
    @Deprecated
    public static final int f48983a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @h1
    @Deprecated
    public static final String f48984b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @h1
    @Deprecated
    public static final String f48985c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @h1
    @Deprecated
    public static final String f48986d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @h1
    public static final String f48987e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @h1
    public static final byte[] f48988f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @h1
    public static final long[] f48989g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final Pattern f48991i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final Pattern f48992j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final Pattern f48993k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final Pattern f48994l;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final int f48997o = 120;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @androidx.annotation.q0
    private static HashMap<String, String> f48998p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final String[] f48999q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final String[] f49000r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final int[] f49001s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final int[] f49002t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final int[] f49003u;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f48990h = "Util";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final String f48995m = "format=m3u8-aapl";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final String f48996n = "format=mpd-time-csf";

    /* JADX INFO: compiled from: Util.java */
    @androidx.annotation.x0(24)
    private static class a {
        private a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void b(Service service, boolean z10) {
            service.stopForeground(z10 ? 1 : 2);
        }
    }

    /* JADX INFO: compiled from: Util.java */
    @androidx.annotation.x0(26)
    private static class b {
        private b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void b(NotificationManager notificationManager, String str, String str2) {
            NotificationChannel notificationChannel = new NotificationChannel(str, str2, 2);
            if (Build.VERSION.SDK_INT <= 27) {
                notificationChannel.setShowBadge(false);
            }
            notificationManager.createNotificationChannel(notificationChannel);
        }
    }

    /* JADX INFO: compiled from: Util.java */
    @androidx.annotation.x0(29)
    private static class c {
        private c() {
        }

        public static void a(Service service, int i10, Notification notification, int i11, String str) {
            try {
                service.startForeground(i10, notification, i11);
            } catch (RuntimeException e10) {
                c0.d("Util", "The service must be declared with a foregroundServiceType that includes " + str);
                throw e10;
            }
        }
    }

    static {
        int i10 = Build.VERSION.SDK_INT;
        f48983a = i10;
        String str = Build.DEVICE;
        f48984b = str;
        String str2 = Build.MANUFACTURER;
        f48985c = str2;
        String str3 = Build.MODEL;
        f48986d = str3;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append(", ");
        sb2.append(str3);
        sb2.append(", ");
        sb2.append(str2);
        f48987e = q1.a(sb2, ", ", i10);
        f48988f = new byte[0];
        f48989g = new long[0];
        f48991i = Pattern.compile("(\\d\\d\\d\\d)\\-(\\d\\d)\\-(\\d\\d)[Tt ](\\d\\d):(\\d\\d):(\\d\\d)([\\.,](\\d+))?([Zz]|((\\+|\\-)(\\d?\\d):?(\\d\\d)?))?");
        f48992j = Pattern.compile("^(-)?P(([0-9]*)Y)?(([0-9]*)M)?(([0-9]*)D)?(T(([0-9]*)H)?(([0-9]*)M)?(([0-9.]*)S)?)?$");
        f48993k = Pattern.compile("%([A-Fa-f0-9]{2})");
        f48994l = Pattern.compile("(?:.*\\.)?isml?(?:/(manifest(.*))?)?", 2);
        f48999q = new String[]{"alb", "sq", "arm", "hy", "baq", "eu", "bur", "my", "tib", "bo", "chi", "zh", "cze", "cs", "dut", "nl", "ger", "de", "gre", "el", "fre", "fr", "geo", "ka", "ice", "is", "mac", "mk", "mao", "mi", "may", "ms", "per", "fa", "rum", "ro", "scc", "hbs-srp", "slo", "sk", "wel", "cy", "id", "ms-ind", "iw", "he", "heb", "he", "ji", "yi", "arb", "ar-arb", "in", "ms-ind", "ind", "ms-ind", "nb", "no-nob", "nob", "no-nob", "nn", "no-nno", "nno", "no-nno", "tw", "ak-twi", "twi", "ak-twi", "bs", "hbs-bos", "bos", "hbs-bos", "hr", "hbs-hrv", "hrv", "hbs-hrv", "sr", "hbs-srp", "srp", "hbs-srp", "cmn", "zh-cmn", "hak", "zh-hak", "nan", "zh-nan", "hsn", "zh-hsn"};
        f49000r = new String[]{"i-lux", "lb", "i-hak", "zh-hak", "i-navajo", "nv", "no-bok", "no-nob", "no-nyn", "no-nno", "zh-guoyu", "zh-cmn", "zh-hakka", "zh-hak", "zh-min-nan", "zh-nan", "zh-xiang", "zh-hsn"};
        f49001s = new int[]{0, 79764919, 159529838, 222504665, 319059676, 398814059, 445009330, 507990021, 638119352, 583659535, 797628118, 726387553, 890018660, 835552979, 1015980042, 944750013, 1276238704, 1221641927, 1167319070, 1095957929, 1595256236, 1540665371, 1452775106, 1381403509, 1780037320, 1859660671, 1671105958, 1733955601, 2031960084, 2111593891, 1889500026, 1952343757, -1742489888, -1662866601, -1851683442, -1788833735, -1960329156, -1880695413, -2103051438, -2040207643, -1104454824, -1159051537, -1213636554, -1284997759, -1389417084, -1444007885, -1532160278, -1603531939, -734892656, -789352409, -575645954, -646886583, -952755380, -1007220997, -827056094, -898286187, -231047128, -151282273, -71779514, -8804623, -515967244, -436212925, -390279782, -327299027, 881225847, 809987520, 1023691545, 969234094, 662832811, 591600412, 771767749, 717299826, 311336399, 374308984, 453813921, 533576470, 25881363, 88864420, 134795389, 214552010, 2023205639, 2086057648, 1897238633, 1976864222, 1804852699, 1867694188, 1645340341, 1724971778, 1587496639, 1516133128, 1461550545, 1406951526, 1302016099, 1230646740, 1142491917, 1087903418, -1398421865, -1469785312, -1524105735, -1578704818, -1079922613, -1151291908, -1239184603, -1293773166, -1968362705, -1905510760, -2094067647, -2014441994, -1716953613, -1654112188, -1876203875, -1796572374, -525066777, -462094256, -382327159, -302564546, -206542021, -143559028, -97365931, -17609246, -960696225, -1031934488, -817968335, -872425850, -709327229, -780559564, -600130067, -654598054, 1762451694, 1842216281, 1619975040, 1682949687, 2047383090, 2127137669, 1938468188, 2001449195, 1325665622, 1271206113, 1183200824, 1111960463, 1543535498, 1489069629, 1434599652, 1363369299, 622672798, 568075817, 748617968, 677256519, 907627842, 853037301, 1067152940, 995781531, 51762726, 131386257, 177728840, 240578815, 269590778, 349224269, 429104020, 491947555, -248556018, -168932423, -122852000, -60002089, -500490030, -420856475, -341238852, -278395381, -685261898, -739858943, -559578920, -630940305, -1004286614, -1058877219, -845023740, -916395085, -1119974018, -1174433591, -1262701040, -1333941337, -1371866206, -1426332139, -1481064244, -1552294533, -1690935098, -1611170447, -1833673816, -1770699233, -2009983462, -1930228819, -2119160460, -2056179517, 1569362073, 1498123566, 1409854455, 1355396672, 1317987909, 1246755826, 1192025387, 1137557660, 2072149281, 2135122070, 1912620623, 1992383480, 1753615357, 1816598090, 1627664531, 1707420964, 295390185, 358241886, 404320391, 483945776, 43990325, 106832002, 186451547, 266083308, 932423249, 861060070, 1041341759, 986742920, 613929101, 542559546, 756411363, 701822548, -978770311, -1050133554, -869589737, -924188512, -693284699, -764654318, -550540341, -605129092, -475935807, -413084042, -366743377, -287118056, -257573603, -194731862, -114850189, -35218492, -1984365303, -1921392450, -2143631769, -2063868976, -1698919467, -1635936670, -1824608069, -1744851700, -1347415887, -1418654458, -1506661409, -1561119128, -1129027987, -1200260134, -1254728445, -1309196108};
        f49002t = new int[]{0, 4129, 8258, 12387, 16516, 20645, 24774, 28903, 33032, 37161, 41290, 45419, 49548, 53677, 57806, 61935};
        f49003u = new int[]{0, 7, 14, 9, 28, 27, 18, 21, 56, 63, 54, 49, 36, 35, 42, 45, org.objectweb.asm.w.Y1, org.objectweb.asm.w.f117665f2, 126, org.objectweb.asm.w.f117675h2, 108, org.objectweb.asm.w.T1, 98, 101, 72, 79, 70, 65, 84, 83, 90, 93, 224, 231, 238, 233, 252, 251, 242, 245, 216, 223, 214, 209, 196, org.objectweb.asm.w.D3, 202, HttpStatus.SC_RESET_CONTENT, 144, org.objectweb.asm.w.L2, org.objectweb.asm.w.S2, 153, 140, 139, 130, 133, 168, org.objectweb.asm.w.f117686j3, org.objectweb.asm.w.f117641a3, org.objectweb.asm.w.V2, org.objectweb.asm.w.f117711o3, org.objectweb.asm.w.f117706n3, org.objectweb.asm.w.f117741u3, 189, 199, 192, 201, 206, 219, 220, 213, 210, 255, 248, 241, 246, 227, 228, 237, 234, org.objectweb.asm.w.f117726r3, 176, org.objectweb.asm.w.f117736t3, org.objectweb.asm.w.f117761y3, org.objectweb.asm.w.f117666f3, 172, org.objectweb.asm.w.Z2, org.objectweb.asm.w.W2, org.objectweb.asm.w.D2, 136, 129, 134, org.objectweb.asm.w.H2, org.objectweb.asm.w.I2, org.objectweb.asm.w.R2, org.objectweb.asm.w.O2, 39, 32, 41, 46, 59, 60, 53, 50, 31, 24, 17, 22, 3, 4, 13, 10, 87, 80, 89, 94, 75, 76, 69, 66, org.objectweb.asm.w.X1, 104, 97, 102, org.objectweb.asm.w.f117645b2, 116, 125, 122, org.objectweb.asm.w.f117755x2, org.objectweb.asm.w.C2, 135, 128, org.objectweb.asm.w.J2, org.objectweb.asm.w.G2, org.objectweb.asm.w.P2, org.objectweb.asm.w.Q2, org.objectweb.asm.w.f117696l3, org.objectweb.asm.w.f117721q3, org.objectweb.asm.w.f117766z3, 184, org.objectweb.asm.w.f117676h3, org.objectweb.asm.w.f117661e3, org.objectweb.asm.w.X2, org.objectweb.asm.w.Y2, 249, 254, 247, androidx.media3.extractor.ts.c0.A, 229, 226, 235, 236, org.objectweb.asm.w.B3, org.objectweb.asm.w.F3, 207, 200, 221, 218, 211, 212, 105, org.objectweb.asm.w.W1, org.objectweb.asm.w.P1, 96, org.objectweb.asm.w.f117655d2, org.objectweb.asm.w.f117640a2, org.objectweb.asm.w.f117685j2, org.objectweb.asm.w.f117690k2, 81, 86, 95, 88, 77, 74, 67, 68, 25, 30, 23, 16, 5, 2, 11, 12, 33, 38, 47, 40, 61, 58, 51, 52, 78, 73, 64, 71, 82, 85, 92, 91, org.objectweb.asm.w.f117660e2, org.objectweb.asm.w.Z1, 120, 127, org.objectweb.asm.w.S1, 109, 100, 99, 62, 57, 48, 55, 34, 37, 44, 43, 6, 1, 8, 15, 26, 29, 20, 19, org.objectweb.asm.w.f117681i3, org.objectweb.asm.w.f117656d3, 160, org.objectweb.asm.w.f117646b3, org.objectweb.asm.w.f117701m3, org.objectweb.asm.w.f117716p3, 188, org.objectweb.asm.w.f117746v3, 150, org.objectweb.asm.w.F2, 152, org.objectweb.asm.w.T2, 138, org.objectweb.asm.w.B2, 132, 131, 222, 217, 208, 215, org.objectweb.asm.w.C3, org.objectweb.asm.w.E3, 204, 203, 230, 225, 232, 239, 250, 253, 244, 243};
    }

    private r1() {
    }

    @h1
    public static boolean A(Object[] objArr, @androidx.annotation.q0 Object obj) {
        for (Object obj2 : objArr) {
            if (Objects.equals(obj2, obj)) {
                return true;
            }
        }
        return false;
    }

    @h1
    public static String A0(int i10) {
        if (i10 == 0) {
            return "NO";
        }
        if (i10 == 1) {
            return "NO_UNSUPPORTED_SUBTYPE";
        }
        if (i10 == 2) {
            return "NO_UNSUPPORTED_DRM";
        }
        if (i10 == 3) {
            return "NO_EXCEEDS_CAPABILITIES";
        }
        if (i10 == 4) {
            return "YES";
        }
        throw new IllegalStateException();
    }

    @h1
    public static int A1(int[] iArr, int i10) {
        for (int i11 = 0; i11 < iArr.length; i11++) {
            if (iArr[i11] == i10) {
                return i11;
            }
        }
        return -1;
    }

    @h1
    public static String[] A2(String str, String str2) {
        return str.split(str2, 2);
    }

    @h1
    public static <T> boolean B(@androidx.annotation.q0 SparseArray<T> sparseArray, @androidx.annotation.q0 SparseArray<T> sparseArray2) {
        if (sparseArray == null) {
            return sparseArray2 == null;
        }
        if (sparseArray2 == null) {
            return false;
        }
        if (Build.VERSION.SDK_INT >= 31) {
            return sparseArray.contentEquals(sparseArray2);
        }
        int size = sparseArray.size();
        if (size != sparseArray2.size()) {
            return false;
        }
        for (int i10 = 0; i10 < size; i10++) {
            if (!Objects.equals(sparseArray.valueAt(i10), sparseArray2.get(sparseArray.keyAt(i10)))) {
                return false;
            }
        }
        return true;
    }

    @h1
    public static int B0(ByteBuffer byteBuffer, int i10) {
        ByteOrder byteOrderOrder = byteBuffer.order();
        ByteOrder byteOrder = ByteOrder.BIG_ENDIAN;
        byte b10 = byteBuffer.get(byteOrderOrder == byteOrder ? i10 : i10 + 2);
        byte b11 = byteBuffer.get(i10 + 1);
        if (byteBuffer.order() == byteOrder) {
            i10 += 2;
        }
        return (((byteBuffer.get(i10) << 8) & 65280) | (((b10 << com.google.common.base.c.B) & (-16777216)) | ((b11 << com.google.common.base.c.f81827r) & 16711680))) >> 8;
    }

    @h1
    public static int B1(long[] jArr, long j10) {
        for (int i10 = 0; i10 < jArr.length; i10++) {
            if (jArr[i10] == j10) {
                return i10;
            }
        }
        return -1;
    }

    @h1
    public static String[] B2(@androidx.annotation.q0 String str) {
        return TextUtils.isEmpty(str) ? new String[0] : str.trim().split("(\\s*,\\s*)", -1);
    }

    @h1
    public static <T> int C(SparseArray<T> sparseArray) {
        if (Build.VERSION.SDK_INT >= 31) {
            return sparseArray.contentHashCode();
        }
        int iHashCode = 17;
        for (int i10 = 0; i10 < sparseArray.size(); i10++) {
            iHashCode = Objects.hashCode(sparseArray.valueAt(i10)) + ((sparseArray.keyAt(i10) + (iHashCode * 31)) * 31);
        }
        return iHashCode;
    }

    @h1
    public static int C0(String str) {
        int length = str.length();
        com.google.common.base.j0.d(length <= 4);
        int iCharAt = 0;
        for (int i10 = 0; i10 < length; i10++) {
            iCharAt = (iCharAt << 8) | str.charAt(i10);
        }
        return iCharAt;
    }

    @h1
    public static String C1(Context context, String str) throws IOException {
        InputStream inputStreamOpen = null;
        try {
            inputStreamOpen = context.getAssets().open(str);
            return W(com.google.common.io.h.u(inputStreamOpen));
        } finally {
            t(inputStreamOpen);
        }
    }

    @androidx.annotation.q0
    @h1
    public static ComponentName C2(Context context, Intent intent) {
        return context.startForegroundService(intent);
    }

    @androidx.annotation.q0
    @h1
    @y5.b
    public static Bundle D(@androidx.annotation.q0 Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        ClassLoader classLoader = r1.class.getClassLoader();
        classLoader.getClass();
        bundle.setClassLoader(classLoader);
        try {
            bundle.isEmpty();
            return bundle;
        } catch (RuntimeException e10) {
            c0.e("Util", "Ignoring invalid bundle", e10);
            return null;
        }
    }

    @h1
    public static String D0(Locale locale) {
        return locale.toLanguageTag();
    }

    @h1
    public static String D1(Context context, int i10) throws IOException {
        InputStream inputStreamOpenRawResource = null;
        try {
            inputStreamOpenRawResource = context.getResources().openRawResource(i10);
            return W(com.google.common.io.h.u(inputStreamOpenRawResource));
        } finally {
            t(inputStreamOpenRawResource);
        }
    }

    @h1
    public static void D2(Service service, boolean z10) {
        a.b(service, z10);
    }

    @h1
    public static int E(byte[] bArr, int i10, int i11, int i12) {
        while (i10 < i11) {
            byte b10 = bArr[i10];
            i12 = F(b10 & com.google.common.base.c.f81826q, F((b10 & 255) >> 4, i12));
            i10++;
        }
        return i12;
    }

    @h1
    public static int E0(Context context) {
        return q1(context) ? 1 : 5;
    }

    @h1
    public static long E1(SparseLongArray sparseLongArray) {
        if (sparseLongArray.size() == 0) {
            throw new NoSuchElementException();
        }
        long jMax = Long.MIN_VALUE;
        for (int i10 = 0; i10 < sparseLongArray.size(); i10++) {
            jMax = Math.max(jMax, sparseLongArray.valueAt(i10));
        }
        return jMax;
    }

    @h1
    public static long E2(long j10, long j11, long j12) {
        long jA = com.google.common.math.h.A(j10, j11);
        return ((jA != Long.MIN_VALUE || j10 - j11 == Long.MIN_VALUE) && (jA != Long.MAX_VALUE || j10 - j11 == Long.MAX_VALUE)) ? jA : j12;
    }

    private static int F(int i10, int i11) {
        return (f49002t[(i10 ^ ((i11 >> 12) & 255)) & 255] ^ ((i11 << 4) & 65535)) & 65535;
    }

    @h1
    public static long F0(long j10, float f10) {
        return f10 == 1.0f ? j10 : Math.round(j10 * ((double) f10));
    }

    @h1
    public static boolean F1(s0 s0Var, s0 s0Var2, @androidx.annotation.q0 Inflater inflater) {
        return s0Var.a() > 0 && s0Var.r() == 120 && j1(s0Var, s0Var2, inflater);
    }

    @h1
    public static long F2(long... jArr) {
        long j10 = 0;
        for (long j11 : jArr) {
            j10 += j11;
        }
        return j10;
    }

    @h1
    public static int G(byte[] bArr, int i10, int i11, int i12) {
        while (i10 < i11) {
            i12 = f49001s[((i12 >>> 24) ^ (bArr[i10] & 255)) & 255] ^ (i12 << 8);
            i10++;
        }
        return i12;
    }

    @h1
    public static long G0(long j10) {
        return j10 == androidx.media3.common.z.f49203b ? System.currentTimeMillis() : SystemClock.elapsedRealtime() + j10;
    }

    private static String G1(String str) {
        int i10 = 0;
        while (true) {
            String[] strArr = f49000r;
            if (i10 >= strArr.length) {
                return str;
            }
            if (str.startsWith(strArr[i10])) {
                return strArr[i10 + 1] + str.substring(strArr[i10].length());
            }
            i10 += 2;
        }
    }

    @h1
    public static boolean G2(SQLiteDatabase sQLiteDatabase, String str) {
        return DatabaseUtils.queryNumEntries(sQLiteDatabase, "sqlite_master", "tbl_name = ?", new String[]{str}) > 0;
    }

    @h1
    public static int H(byte[] bArr, int i10, int i11, int i12) {
        while (i10 < i11) {
            i12 = f49003u[i12 ^ (bArr[i10] & 255)];
            i10++;
        }
        return i12;
    }

    @h1
    public static int H0(int i10) {
        return I0(i10, ByteOrder.LITTLE_ENDIAN);
    }

    @Deprecated
    public static boolean H1(Activity activity, Uri... uriArr) {
        for (Uri uri : uriArr) {
            if (J1(activity, uri)) {
                return true;
            }
        }
        return false;
    }

    @h1
    public static byte[] H2(float f10) {
        return com.google.common.primitives.l.F(Float.floatToIntBits(f10));
    }

    @h1
    public static Handler I(Looper looper, @androidx.annotation.q0 Handler.Callback callback) {
        return new Handler(looper, callback);
    }

    @h1
    public static int I0(int i10, ByteOrder byteOrder) {
        if (i10 == 8) {
            return 3;
        }
        if (i10 == 16) {
            return byteOrder.equals(ByteOrder.LITTLE_ENDIAN) ? 2 : 268435456;
        }
        if (i10 == 24) {
            if (byteOrder.equals(ByteOrder.LITTLE_ENDIAN)) {
                return 21;
            }
            return androidx.media3.common.z.F;
        }
        if (i10 != 32) {
            return 0;
        }
        if (byteOrder.equals(ByteOrder.LITTLE_ENDIAN)) {
            return 22;
        }
        return androidx.media3.common.z.H;
    }

    @Deprecated
    public static boolean I1(Activity activity, androidx.media3.common.z0... z0VarArr) {
        return K1(activity, z0VarArr);
    }

    @h1
    @Deprecated
    public static byte[] I2(InputStream inputStream) throws IOException {
        return com.google.common.io.h.u(inputStream);
    }

    @h1
    public static Handler J() {
        return K(null);
    }

    @h1
    public static androidx.media3.common.m0 J0(int i10, int i11, int i12) {
        m0.b bVar = new m0.b();
        bVar.A0("audio/raw");
        bVar.U(i11);
        bVar.B0(i12);
        bVar.t0(i10);
        return bVar.Q();
    }

    private static boolean J1(Activity activity, Uri uri) {
        if (u1(activity, uri)) {
            return Build.VERSION.SDK_INT < 33 ? i2(activity) : j2(activity);
        }
        return false;
    }

    @h1
    public static byte[] J2(int... iArr) {
        byte[] bArr = new byte[iArr.length * 4];
        int i10 = 0;
        for (int i11 : iArr) {
            bArr[i10] = (byte) (i11 >> 24);
            bArr[i10 + 1] = (byte) (i11 >> 16);
            int i12 = i10 + 3;
            bArr[i10 + 2] = (byte) (i11 >> 8);
            i10 += 4;
            bArr[i12] = (byte) i11;
        }
        return bArr;
    }

    @h1
    public static Handler K(@androidx.annotation.q0 Handler.Callback callback) {
        Looper looperMyLooper = Looper.myLooper();
        looperMyLooper.getClass();
        return new Handler(looperMyLooper, callback);
    }

    @h1
    public static androidx.media3.common.m0 K0(AudioProcessor.a aVar) {
        return J0(aVar.f47608c, aVar.f47607b, aVar.f47606a);
    }

    public static boolean K1(Activity activity, androidx.media3.common.z0... z0VarArr) {
        for (androidx.media3.common.z0 z0Var : z0VarArr) {
            z0.h hVar = z0Var.f49337b;
            if (hVar != null) {
                if (J1(activity, hVar.f49438a)) {
                    return true;
                }
                k6<z0.k> k6Var = z0Var.f49337b.f49444g;
                for (int i10 = 0; i10 < k6Var.size(); i10++) {
                    if (J1(activity, k6Var.get(i10).f49465a)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @h1
    public static String K2(int i10) {
        return new String(com.google.common.primitives.l.F(i10), StandardCharsets.US_ASCII);
    }

    @h1
    public static Handler L() {
        return M(null);
    }

    @h1
    public static int L0(int i10, int i11) {
        return j0(i10) * i11;
    }

    @h1
    public static long L1(SparseLongArray sparseLongArray) {
        if (sparseLongArray.size() == 0) {
            throw new NoSuchElementException();
        }
        long jMin = Long.MAX_VALUE;
        for (int i10 = 0; i10 < sparseLongArray.size(); i10++) {
            jMin = Math.min(jMin, sparseLongArray.valueAt(i10));
        }
        return jMin;
    }

    @h1
    public static String L2(byte[] bArr) {
        return BaseEncoding.a().t().l(bArr);
    }

    @h1
    public static Handler M(@androidx.annotation.q0 Handler.Callback callback) {
        return new Handler(s0(), callback);
    }

    @h1
    public static long M0(long j10, float f10) {
        return f10 == 1.0f ? j10 : Math.round(j10 / ((double) f10));
    }

    @h1
    public static <T> void M1(List<T> list, int i10, int i11, int i12) {
        ArrayDeque arrayDeque = new ArrayDeque();
        for (int i13 = (i11 - i10) - 1; i13 >= 0; i13--) {
            arrayDeque.addFirst(list.remove(i10 + i13));
        }
        list.addAll(Math.min(i12, list.size()), arrayDeque);
    }

    @h1
    public static long M2(int i10, int i11) {
        return (((long) i11) & 4294967295L) | ((((long) i10) & 4294967295L) << 32);
    }

    private static HashMap<String, String> N() {
        String[] iSOLanguages = Locale.getISOLanguages();
        HashMap<String, String> map = new HashMap<>(iSOLanguages.length + f48999q.length);
        int i10 = 0;
        for (String str : iSOLanguages) {
            try {
                String iSO3Language = new Locale(str).getISO3Language();
                if (!TextUtils.isEmpty(iSO3Language)) {
                    map.put(iSO3Language, str);
                }
            } catch (MissingResourceException unused) {
            }
        }
        while (true) {
            String[] strArr = f48999q;
            if (i10 >= strArr.length) {
                return map;
            }
            map.put(strArr[i10], strArr[i10 + 1]);
            i10 += 2;
        }
    }

    @h1
    public static List<String> N0(int i10) {
        ArrayList arrayList = new ArrayList();
        if ((i10 & 1) != 0) {
            arrayList.add("main");
        }
        if ((i10 & 2) != 0) {
            arrayList.add("alt");
        }
        if ((i10 & 4) != 0) {
            arrayList.add("supplementary");
        }
        if ((i10 & 8) != 0) {
            arrayList.add("commentary");
        }
        if ((i10 & 16) != 0) {
            arrayList.add("dub");
        }
        if ((i10 & 32) != 0) {
            arrayList.add("emergency");
        }
        if ((i10 & 64) != 0) {
            arrayList.add("caption");
        }
        if ((i10 & 128) != 0) {
            arrayList.add("subtitle");
        }
        if ((i10 & 256) != 0) {
            arrayList.add("sign");
        }
        if ((i10 & 512) != 0) {
            arrayList.add("describes-video");
        }
        if ((i10 & 1024) != 0) {
            arrayList.add("describes-music");
        }
        if ((i10 & 2048) != 0) {
            arrayList.add("enhanced-intelligibility");
        }
        if ((i10 & 4096) != 0) {
            arrayList.add("transcribes-dialog");
        }
        if ((i10 & 8192) != 0) {
            arrayList.add("easy-read");
        }
        if ((i10 & 16384) != 0) {
            arrayList.add("trick-play");
        }
        if ((i10 & 32768) != 0) {
            arrayList.add("auxiliary");
        }
        return arrayList;
    }

    @h1
    public static long N1(long j10) {
        return (j10 == androidx.media3.common.z.f49203b || j10 == Long.MIN_VALUE) ? j10 : j10 * 1000;
    }

    @h1
    public static long N2(int i10) {
        return ((long) i10) & 4294967295L;
    }

    @h1
    public static ByteBuffer O(ByteBuffer byteBuffer) {
        return byteBuffer.asReadOnlyBuffer().order(byteBuffer.order());
    }

    @h1
    public static List<String> O0(int i10) {
        ArrayList arrayList = new ArrayList();
        if ((i10 & 4) != 0) {
            arrayList.add("auto");
        }
        if ((i10 & 1) != 0) {
            arrayList.add("default");
        }
        if ((i10 & 2) != 0) {
            arrayList.add("forced");
        }
        return arrayList;
    }

    @h1
    public static ExecutorService O1(final String str) {
        return Executors.newSingleThreadExecutor(new ThreadFactory() { // from class: androidx.media3.common.util.n1
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return r1.e(str, runnable);
            }
        });
    }

    @h1
    public static <T, U> com.google.common.util.concurrent.t1<T> O2(final com.google.common.util.concurrent.t1<U> t1Var, final com.google.common.util.concurrent.x<U, T> xVar) {
        final m2 m2VarA = m2.a();
        m2VarA.addListener(new Runnable() { // from class: androidx.media3.common.util.l1
            @Override // java.lang.Runnable
            public final void run() {
                r1.b(m2VarA, t1Var);
            }
        }, com.google.common.util.concurrent.a2.c());
        t1Var.addListener(new Runnable() { // from class: androidx.media3.common.util.m1
            @Override // java.lang.Runnable
            public final void run() {
                r1.c(t1Var, m2VarA, xVar);
            }
        }, com.google.common.util.concurrent.a2.c());
        return m2VarA;
    }

    @h1
    public static File P(Context context, String str) throws IOException {
        File fileQ = Q(context, str);
        fileQ.delete();
        fileQ.mkdir();
        return fileQ;
    }

    @h1
    @Deprecated
    public static int P0(int i10) {
        switch (i10) {
            case 2:
                return 0;
            case 3:
                return 8;
            case 4:
                return 4;
            case 5:
            case 7:
            case 8:
            case 9:
            case 10:
                return 5;
            case 6:
                return 2;
            case 11:
                return 10;
            case 12:
            default:
                return 3;
            case 13:
                return 1;
        }
    }

    @h1
    public static ScheduledExecutorService P1(final String str) {
        return Executors.newSingleThreadScheduledExecutor(new ThreadFactory() { // from class: androidx.media3.common.util.p1
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return r1.d(str, runnable);
            }
        });
    }

    @androidx.annotation.q0
    @h1
    public static String P2(String str) {
        int length = str.length();
        int iEnd = 0;
        int i10 = 0;
        for (int i11 = 0; i11 < length; i11++) {
            if (str.charAt(i11) == '%') {
                i10++;
            }
        }
        if (i10 == 0) {
            return str;
        }
        int i12 = length - (i10 * 2);
        StringBuilder sb2 = new StringBuilder(i12);
        Matcher matcher = f48993k.matcher(str);
        while (i10 > 0 && matcher.find()) {
            String strGroup = matcher.group(1);
            strGroup.getClass();
            char c10 = (char) Integer.parseInt(strGroup, 16);
            sb2.append((CharSequence) str, iEnd, matcher.start());
            sb2.append(c10);
            iEnd = matcher.end();
            i10--;
        }
        if (iEnd < length) {
            sb2.append((CharSequence) str, iEnd, length);
        }
        if (sb2.length() != i12) {
            return null;
        }
        return sb2.toString();
    }

    @h1
    public static File Q(Context context, String str) throws IOException {
        File cacheDir = context.getCacheDir();
        cacheDir.getClass();
        return File.createTempFile(str, null, cacheDir);
    }

    @h1
    public static String Q0(long j10) {
        StringBuilder sb2 = new StringBuilder();
        return R0(sb2, new Formatter(sb2, Locale.getDefault()), j10);
    }

    @h1
    public static String Q1(String str) {
        if (str == null) {
            return null;
        }
        String strReplace = str.replace('_', org.objectweb.asm.signature.b.f117578c);
        if (!strReplace.isEmpty() && !strReplace.equals("und")) {
            str = strReplace;
        }
        String strG = com.google.common.base.c.g(str);
        String str2 = strG.split("-", 2)[0];
        if (f48998p == null) {
            f48998p = N();
        }
        String str3 = f48998p.get(str2);
        if (str3 != null) {
            StringBuilder sbA = ob.a(str3);
            sbA.append(strG.substring(str2.length()));
            strG = sbA.toString();
            str2 = str3;
        }
        return ("no".equals(str2) || "i".equals(str2) || "zh".equals(str2)) ? G1(strG) : strG;
    }

    @h1
    public static long Q2(long j10) {
        return (j10 == androidx.media3.common.z.f49203b || j10 == Long.MIN_VALUE) ? j10 : j10 / 1000;
    }

    @h1
    public static long R(long j10, int i10) {
        return o2(j10, i10, 1000000L, RoundingMode.UP);
    }

    @h1
    public static String R0(StringBuilder sb2, Formatter formatter, long j10) {
        if (j10 == androidx.media3.common.z.f49203b) {
            j10 = 0;
        }
        String str = j10 < 0 ? "-" : "";
        long jAbs = (Math.abs(j10) + 500) / 1000;
        long j11 = jAbs % 60;
        long j12 = (jAbs / 60) % 60;
        long j13 = jAbs / 3600;
        sb2.setLength(0);
        return j13 > 0 ? formatter.format("%s%d:%02d:%02d", str, Long.valueOf(j13), Long.valueOf(j12), Long.valueOf(j11)).toString() : formatter.format("%s%02d:%02d", str, Long.valueOf(j12), Long.valueOf(j11)).toString();
    }

    @h1
    public static <T> T[] R1(T[] tArr, T t10) {
        T[] tArr2 = (T[]) Arrays.copyOf(tArr, tArr.length + 1);
        tArr2[tArr.length] = t10;
        return tArr2;
    }

    @h1
    public static void R2(Parcel parcel, boolean z10) {
        parcel.writeInt(z10 ? 1 : 0);
    }

    @h1
    public static void S(NotificationManager notificationManager, String str, String str2) {
        if (notificationManager.getNotificationChannel(str) != null) {
            return;
        }
        b.b(notificationManager, str, str2);
    }

    @h1
    public static String[] S0() {
        String[] strArrT0 = T0();
        for (int i10 = 0; i10 < strArrT0.length; i10++) {
            strArrT0[i10] = Q1(strArrT0[i10]);
        }
        return strArrT0;
    }

    @h1
    public static <T> T[] S1(T[] tArr, T[] tArr2) {
        T[] tArr3 = (T[]) Arrays.copyOf(tArr, tArr.length + tArr2.length);
        System.arraycopy(tArr2, 0, tArr3, tArr.length, tArr2.length);
        return tArr3;
    }

    @h1
    public static String T(String str) {
        int length = str.length();
        int i10 = 0;
        int i11 = 0;
        for (int i12 = 0; i12 < length; i12++) {
            if (u2(str.charAt(i12))) {
                i11++;
            }
        }
        if (i11 == 0) {
            return str;
        }
        StringBuilder sb2 = new StringBuilder((i11 * 2) + length);
        while (i11 > 0) {
            int i13 = i10 + 1;
            char cCharAt = str.charAt(i10);
            if (u2(cCharAt)) {
                sb2.append('%');
                sb2.append(Integer.toHexString(cCharAt));
                i11--;
            } else {
                sb2.append(cCharAt);
            }
            i10 = i13;
        }
        if (i10 < length) {
            sb2.append((CharSequence) str, i10, length);
        }
        return sb2.toString();
    }

    private static String[] T0() {
        return U0(Resources.getSystem().getConfiguration());
    }

    @h1
    public static <T> T[] T1(T[] tArr, int i10) {
        com.google.common.base.j0.d(i10 <= tArr.length);
        return (T[]) Arrays.copyOf(tArr, i10);
    }

    @h1
    public static Uri U(Uri uri) {
        String path = uri.getPath();
        if (path == null) {
            return uri;
        }
        Matcher matcher = f48994l.matcher(path);
        return (matcher.matches() && matcher.group(1) == null) ? Uri.withAppendedPath(uri, "Manifest") : uri;
    }

    @androidx.annotation.x0(24)
    private static String[] U0(Configuration configuration) {
        return configuration.getLocales().toLanguageTags().split(",", -1);
    }

    @h1
    public static <T> T[] U1(T[] tArr, int i10, int i11) {
        com.google.common.base.j0.d(i10 >= 0);
        com.google.common.base.j0.d(i11 <= tArr.length);
        return (T[]) Arrays.copyOfRange(tArr, i10, i11);
    }

    @h1
    public static String V(String str, Object... objArr) {
        return String.format(Locale.US, str, objArr);
    }

    @androidx.annotation.q0
    private static String V0(String str) {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getMethod("get", String.class).invoke(cls, str);
        } catch (Exception e10) {
            c0.e("Util", "Failed to read system property " + str, e10);
            return null;
        }
    }

    @h1
    public static <T> void V1(List<T> list, T[] tArr) {
        com.google.common.base.j0.g0(list.size() == tArr.length);
        list.toArray(tArr);
    }

    @h1
    public static String W(byte[] bArr) {
        return new String(bArr, StandardCharsets.UTF_8);
    }

    @h1
    public static String W0(int i10) {
        switch (i10) {
            case -2:
                return "none";
            case -1:
                return "unknown";
            case 0:
                return "default";
            case 1:
                return "audio";
            case 2:
                return "video";
            case 3:
                return "text";
            case 4:
                return "image";
            case 5:
                return "metadata";
            case 6:
                return "camera motion";
            default:
                return i10 >= 10000 ? y4.a("custom (", i10, ")") : "?";
        }
    }

    @h1
    public static long W1(String str) throws ParserException {
        Matcher matcher = f48991i.matcher(str);
        if (!matcher.matches()) {
            throw ParserException.a("Invalid date/time format: " + str, null);
        }
        int i10 = 0;
        if (matcher.group(9) != null && !matcher.group(9).equalsIgnoreCase("Z")) {
            int i11 = Integer.parseInt(matcher.group(12)) * 60;
            String strGroup = matcher.group(13);
            i10 = strGroup != null ? Integer.parseInt(strGroup) + i11 : i11;
            if ("-".equals(matcher.group(11))) {
                i10 *= -1;
            }
        }
        GregorianCalendar gregorianCalendar = new GregorianCalendar(TimeZone.getTimeZone("GMT"));
        gregorianCalendar.clear();
        gregorianCalendar.set(Integer.parseInt(matcher.group(1)), Integer.parseInt(matcher.group(2)) - 1, Integer.parseInt(matcher.group(3)), Integer.parseInt(matcher.group(4)), Integer.parseInt(matcher.group(5)), Integer.parseInt(matcher.group(6)));
        if (!TextUtils.isEmpty(matcher.group(8))) {
            gregorianCalendar.set(14, new BigDecimal("0." + matcher.group(8)).movePointRight(3).intValue());
        }
        long timeInMillis = gregorianCalendar.getTimeInMillis();
        return i10 != 0 ? timeInMillis - (((long) i10) * 60000) : timeInMillis;
    }

    @h1
    public static String X(byte[] bArr, int i10, int i11) {
        return new String(bArr, i10, i11, StandardCharsets.UTF_8);
    }

    public static String X0(Context context, String str) {
        String str2;
        try {
            str2 = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (PackageManager.NameNotFoundException unused) {
            str2 = "?";
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append("/");
        sb2.append(str2);
        sb2.append(" (Linux;Android ");
        return android.support.v4.media.c.a(sb2, Build.VERSION.RELEASE, ") AndroidXMedia3/1.10.1");
    }

    @h1
    public static long X1(String str) {
        Matcher matcher = f48992j.matcher(str);
        if (!matcher.matches()) {
            return (long) (Double.parseDouble(str) * 3600.0d * 1000.0d);
        }
        boolean zIsEmpty = TextUtils.isEmpty(matcher.group(1));
        String strGroup = matcher.group(3);
        double d10 = strGroup != null ? Double.parseDouble(strGroup) * 3.1556908E7d : 0.0d;
        String strGroup2 = matcher.group(5);
        double d11 = d10 + (strGroup2 != null ? Double.parseDouble(strGroup2) * 2629739.0d : 0.0d);
        String strGroup3 = matcher.group(7);
        double d12 = d11 + (strGroup3 != null ? Double.parseDouble(strGroup3) * 86400.0d : 0.0d);
        String strGroup4 = matcher.group(10);
        double d13 = d12 + (strGroup4 != null ? Double.parseDouble(strGroup4) * 3600.0d : 0.0d);
        String strGroup5 = matcher.group(12);
        double d14 = d13 + (strGroup5 != null ? Double.parseDouble(strGroup5) * 60.0d : 0.0d);
        String strGroup6 = matcher.group(14);
        long j10 = (long) ((d14 + (strGroup6 != null ? Double.parseDouble(strGroup6) : 0.0d)) * 1000.0d);
        return !zIsEmpty ? -j10 : j10;
    }

    @h1
    public static int Y(Context context) {
        int iGenerateAudioSessionId = androidx.media3.common.audio.m.c(context).generateAudioSessionId();
        if (iGenerateAudioSessionId != -1) {
            return iGenerateAudioSessionId;
        }
        return 0;
    }

    @h1
    public static byte[] Y0(String str) {
        return str.getBytes(StandardCharsets.UTF_8);
    }

    @h1
    public static float Y1(long j10, long j11) {
        if (j11 == 0 || j10 != j11) {
            return (j10 / j11) * 100.0f;
        }
        return 100.0f;
    }

    @androidx.annotation.q0
    public static String Z(int i10) {
        if (i10 == 0) {
            return "application/dash+xml";
        }
        if (i10 == 1) {
            return "application/vnd.ms-sstr+xml";
        }
        if (i10 != 2) {
            return null;
        }
        return "application/x-mpegURL";
    }

    @h1
    public static byte[] Z0(byte[] bArr) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
            try {
                gZIPOutputStream.write(bArr);
                gZIPOutputStream.close();
                return byteArrayOutputStream.toByteArray();
            } finally {
            }
        } catch (IOException e10) {
            throw new IllegalStateException(e10);
        }
    }

    @h1
    public static int Z1(long j10, long j11) {
        long jY = com.google.common.math.h.y(j10, 100L);
        return com.google.common.primitives.l.A((jY == Long.MAX_VALUE || jY == Long.MIN_VALUE) ? j10 / (j11 / 100) : jY / j11);
    }

    public static /* synthetic */ void a(m2 m2Var, Runnable runnable, Object obj) {
        try {
            if (m2Var.isCancelled()) {
                return;
            }
            runnable.run();
            m2Var.set(obj);
        } catch (Throwable th) {
            m2Var.setException(th);
        }
    }

    @h1
    public static int a0(int i10) {
        switch (i10) {
            case 2:
            case 3:
                return 3;
            case 4:
            case 5:
            case 6:
                return 21;
            case 7:
            case 8:
                return 23;
            case 9:
            case 10:
            case 11:
            case 12:
            case 15:
            case 16:
            case 17:
            case 18:
                return 28;
            case 13:
            case 19:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            default:
                return Integer.MAX_VALUE;
            case 14:
                return 25;
            case 20:
                return 30;
            case 21:
            case 22:
                return 31;
            case 30:
            case 31:
                return 34;
        }
    }

    public static boolean a1(@androidx.annotation.q0 androidx.media3.common.m1 m1Var) {
        if (m1Var == null || !m1Var.b0(1)) {
            return false;
        }
        m1Var.pause();
        return true;
    }

    @h1
    public static boolean a2(Handler handler, Runnable runnable) {
        Looper looper = handler.getLooper();
        if (!looper.getThread().isAlive()) {
            return false;
        }
        if (looper != Looper.myLooper()) {
            return handler.post(runnable);
        }
        runnable.run();
        return true;
    }

    public static /* synthetic */ void b(m2 m2Var, com.google.common.util.concurrent.t1 t1Var) {
        if (m2Var.isCancelled()) {
            t1Var.cancel(false);
        }
    }

    @h1
    @Deprecated
    public static int b0(int i10) {
        if (i10 != 0) {
            if (i10 == 1 || i10 == 2 || i10 == 4 || i10 == 5 || i10 == 8) {
                return 4;
            }
            if (i10 != 10) {
                return 2;
            }
        }
        return 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x002e A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean b1(@androidx.annotation.q0 androidx.media3.common.m1 m1Var) {
        boolean z10 = false;
        if (m1Var == null) {
            return false;
        }
        int playbackState = m1Var.getPlaybackState();
        if (playbackState != 1 || !m1Var.b0(2)) {
            if (playbackState == 4 && m1Var.b0(4)) {
                m1Var.m1();
            }
            if (m1Var.b0(1)) {
                return z10;
            }
            m1Var.play();
            return true;
        }
        m1Var.prepare();
        z10 = true;
        if (m1Var.b0(1)) {
        }
    }

    @h1
    public static boolean b2(x xVar, Runnable runnable) {
        Looper looperK = xVar.k();
        if (!looperK.getThread().isAlive()) {
            return false;
        }
        if (looperK != Looper.myLooper()) {
            return xVar.l(runnable);
        }
        runnable.run();
        return true;
    }

    public static /* synthetic */ void c(com.google.common.util.concurrent.t1 t1Var, m2 m2Var, com.google.common.util.concurrent.x xVar) {
        try {
            try {
                m2Var.setFuture(xVar.apply(com.google.common.util.concurrent.h1.j(t1Var)));
            } catch (Throwable th) {
                m2Var.setException(th);
            }
        } catch (Error e10) {
            e = e10;
            m2Var.setException(e);
        } catch (CancellationException unused) {
            m2Var.cancel(false);
        } catch (RuntimeException e11) {
            e = e11;
            m2Var.setException(e);
        } catch (ExecutionException e12) {
            e = e12;
            Throwable cause = e.getCause();
            if (cause != null) {
                e = cause;
            }
            m2Var.setException(e);
        }
    }

    @h1
    public static AudioFormat c0(int i10, int i11, int i12) {
        return new AudioFormat.Builder().setSampleRate(i10).setChannelMask(i11).setEncoding(i12).build();
    }

    public static boolean c1(@androidx.annotation.q0 androidx.media3.common.m1 m1Var) {
        return d1(m1Var, true);
    }

    @h1
    public static <T> com.google.common.util.concurrent.t1<T> c2(Handler handler, final Runnable runnable, final T t10) {
        final m2 m2VarA = m2.a();
        a2(handler, new Runnable() { // from class: androidx.media3.common.util.o1
            @Override // java.lang.Runnable
            public final void run() {
                r1.a(m2VarA, runnable, t10);
            }
        });
        return m2VarA;
    }

    public static /* synthetic */ Thread d(String str, Runnable runnable) {
        return new Thread(runnable, str);
    }

    @h1
    @SuppressLint({"InlinedApi"})
    public static int d0(int i10) {
        if (i10 == 10) {
            return Build.VERSION.SDK_INT >= 32 ? 737532 : 6396;
        }
        if (i10 == 16) {
            return Build.VERSION.SDK_INT >= 32 ? 205215996 : 0;
        }
        if (i10 == 24) {
            if (Build.VERSION.SDK_INT >= 32) {
                return androidx.media3.exoplayer.audio.v1.f51173y;
            }
            return 0;
        }
        switch (i10) {
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
            case 4:
                break;
            case 5:
                break;
            case 6:
                break;
            case 7:
                break;
            case 8:
                break;
            default:
                switch (i10) {
                    case 13:
                        if (Build.VERSION.SDK_INT >= 32) {
                        }
                        break;
                    case 14:
                        if (Build.VERSION.SDK_INT >= 32) {
                        }
                        break;
                }
                break;
        }
        return 0;
    }

    @h1
    public static boolean d1(@androidx.annotation.q0 androidx.media3.common.m1 m1Var, boolean z10) {
        return w2(m1Var, z10) ? b1(m1Var) : a1(m1Var);
    }

    @h1
    public static void d2(ByteBuffer byteBuffer, int i10) {
        com.google.common.base.j0.u(((-16777216) & i10) == 0 || (i10 & (-8388608)) == -8388608, "Value out of range of 24-bit integer: %s", Integer.toHexString(i10));
        com.google.common.base.j0.d(byteBuffer.remaining() >= 3);
        ByteOrder byteOrderOrder = byteBuffer.order();
        ByteOrder byteOrder = ByteOrder.BIG_ENDIAN;
        byteBuffer.put((byte) (byteOrderOrder == byteOrder ? (i10 & 16711680) >> 16 : i10 & 255)).put((byte) ((65280 & i10) >> 8)).put((byte) (byteBuffer.order() == byteOrder ? i10 & 255 : (i10 & 16711680) >> 16));
    }

    public static /* synthetic */ Thread e(String str, Runnable runnable) {
        return new Thread(runnable, str);
    }

    @h1
    public static int e0(int i10) {
        if (i10 == 0) {
            return 2;
        }
        if (i10 == 1) {
            return 13;
        }
        if (i10 == 2) {
            return 6;
        }
        int i11 = 4;
        if (i10 != 4) {
            i11 = 5;
            if (i10 != 5) {
                if (i10 != 8) {
                    return i10 != 10 ? 1 : 11;
                }
                return 3;
            }
        }
        return i11;
    }

    public static int e1(Uri uri) {
        int iH1;
        String scheme = uri.getScheme();
        if (scheme != null && (com.google.common.base.c.a("rtsp", scheme) || com.google.common.base.c.a("rtspt", scheme))) {
            return 3;
        }
        String lastPathSegment = uri.getLastPathSegment();
        if (lastPathSegment == null) {
            return 4;
        }
        int iLastIndexOf = lastPathSegment.lastIndexOf(46);
        if (iLastIndexOf >= 0 && (iH1 = h1(lastPathSegment.substring(iLastIndexOf + 1))) != 4) {
            return iH1;
        }
        Pattern pattern = f48994l;
        String path = uri.getPath();
        path.getClass();
        Matcher matcher = pattern.matcher(path);
        if (!matcher.matches()) {
            return 4;
        }
        String strGroup = matcher.group(2);
        if (strGroup != null) {
            if (strGroup.contains("format=mpd-time-csf")) {
                return 0;
            }
            if (strGroup.contains("format=m3u8-aapl")) {
                return 2;
            }
        }
        return 1;
    }

    @h1
    public static boolean e2(Parcel parcel) {
        return parcel.readInt() != 0;
    }

    @h1
    public static long f(long j10, long j11, long j12) {
        long jX = com.google.common.math.h.x(j10, j11);
        return ((jX != Long.MIN_VALUE || j10 + j11 == Long.MIN_VALUE) && (jX != Long.MAX_VALUE || j10 + j11 == Long.MAX_VALUE)) ? jX : j12;
    }

    @h1
    public static String f0(int i10) {
        if (i10 == 0) {
            return "undefined";
        }
        if (i10 == 1) {
            return "original";
        }
        if (i10 == 2) {
            return "depth-linear";
        }
        if (i10 == 3) {
            return "depth-inverse";
        }
        if (i10 == 4) {
            return "depth metadata";
        }
        throw new IllegalStateException("Unsupported auxiliary track type");
    }

    @h1
    @Deprecated
    public static int f1(Uri uri, @androidx.annotation.q0 String str) {
        return TextUtils.isEmpty(str) ? e1(uri) : h1(str);
    }

    @h1
    public static void f2(File file) {
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            for (File file2 : fileArrListFiles) {
                f2(file2);
            }
        }
        file.delete();
    }

    @y5.l(imports = {"java.util.Objects"}, replacement = "Objects.equals(o1, o2)")
    @h1
    @Deprecated
    public static boolean g(@androidx.annotation.q0 Object obj, @androidx.annotation.q0 Object obj2) {
        return Objects.equals(obj, obj2);
    }

    @h1
    public static m1.c g0(androidx.media3.common.m1 m1Var, m1.c cVar) {
        boolean zW = m1Var.w();
        boolean zJ0 = m1Var.J0();
        boolean zD2 = m1Var.d2();
        boolean zY = m1Var.Y();
        boolean zC1 = m1Var.c1();
        boolean zK1 = m1Var.K1();
        boolean z10 = m1Var.N1().z();
        m1.c.a aVar = new m1.c.a();
        aVar.b(cVar);
        aVar.e(4, !zW);
        boolean z11 = false;
        aVar.e(5, zJ0 && !zW);
        aVar.e(6, zD2 && !zW);
        aVar.e(7, !z10 && (zD2 || !zC1 || zJ0) && !zW);
        aVar.e(8, zY && !zW);
        aVar.e(9, !z10 && (zY || (zC1 && zK1)) && !zW);
        aVar.e(10, !zW);
        aVar.e(11, zJ0 && !zW);
        if (zJ0 && !zW) {
            z11 = true;
        }
        aVar.e(12, z11);
        return aVar.f();
    }

    @h1
    @Deprecated
    public static int g1(String str) {
        return e1(Uri.parse("file:///" + str));
    }

    @androidx.annotation.q0
    @h1
    public static Intent g2(Context context, @androidx.annotation.q0 BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
        return Build.VERSION.SDK_INT < 33 ? context.registerReceiver(broadcastReceiver, intentFilter) : context.registerReceiver(broadcastReceiver, intentFilter, 4);
    }

    @h1
    public static <T extends Comparable<? super T>> int h(List<? extends Comparable<? super T>> list, T t10, boolean z10, boolean z11) {
        int i10;
        int i11;
        int iBinarySearch = Collections.binarySearch(list, t10);
        if (iBinarySearch < 0) {
            i11 = ~iBinarySearch;
        } else {
            int size = list.size();
            while (true) {
                i10 = iBinarySearch + 1;
                if (i10 >= size || list.get(i10).compareTo(t10) != 0) {
                    break;
                }
                iBinarySearch = i10;
            }
            i11 = z10 ? iBinarySearch : i10;
        }
        return z11 ? Math.min(list.size() - 1, i11) : i11;
    }

    @h1
    public static int h0(ByteBuffer byteBuffer, int i10) {
        int i11 = byteBuffer.getInt(i10);
        return byteBuffer.order() == ByteOrder.BIG_ENDIAN ? i11 : Integer.reverseBytes(i11);
    }

    public static int h1(String str) {
        String strG = com.google.common.base.c.g(str);
        strG.getClass();
        switch (strG) {
            case "ism":
            case "isml":
                return 1;
            case "mpd":
                return 0;
            case "m3u8":
                return 2;
            default:
                return 4;
        }
    }

    @h1
    public static <T> void h2(List<T> list, int i10, int i11) {
        if (i10 < 0 || i11 > list.size() || i10 > i11) {
            throw new IllegalArgumentException();
        }
        if (i10 != i11) {
            list.subList(i10, i11).clear();
        }
    }

    @h1
    public static int i(int[] iArr, int i10, boolean z10, boolean z11) {
        int i11;
        int i12;
        int iBinarySearch = Arrays.binarySearch(iArr, i10);
        if (iBinarySearch < 0) {
            i12 = ~iBinarySearch;
        } else {
            while (true) {
                i11 = iBinarySearch + 1;
                if (i11 >= iArr.length || iArr[i11] != i10) {
                    break;
                }
                iBinarySearch = i11;
            }
            i12 = z10 ? iBinarySearch : i11;
        }
        return z11 ? Math.min(iArr.length - 1, i12) : i12;
    }

    @h1
    public static int i0(int i10) {
        int i11 = (i10 & 1) != 1 ? 0 : 1;
        return (i10 & 4) == 4 ? i11 | 4 : i11;
    }

    public static int i1(Uri uri, @androidx.annotation.q0 String str) {
        if (str == null) {
            return e1(uri);
        }
        switch (str) {
            case "application/x-mpegURL":
                return 2;
            case "application/vnd.ms-sstr+xml":
                return 1;
            case "application/dash+xml":
                return 0;
            case "application/x-rtsp":
                return 3;
            default:
                return 4;
        }
    }

    private static boolean i2(Activity activity) {
        if (activity.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") == 0) {
            return false;
        }
        activity.requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, 0);
        return true;
    }

    @h1
    public static int j(long[] jArr, long j10, boolean z10, boolean z11) {
        int i10;
        int i11;
        int iBinarySearch = Arrays.binarySearch(jArr, j10);
        if (iBinarySearch < 0) {
            i11 = ~iBinarySearch;
        } else {
            while (true) {
                i10 = iBinarySearch + 1;
                if (i10 >= jArr.length || jArr[i10] != j10) {
                    break;
                }
                iBinarySearch = i10;
            }
            i11 = z10 ? iBinarySearch : i10;
        }
        return z11 ? Math.min(jArr.length - 1, i11) : i11;
    }

    @h1
    public static int j0(int i10) {
        if (i10 != 2) {
            if (i10 == 3) {
                return 1;
            }
            if (i10 != 4) {
                if (i10 != 21) {
                    if (i10 != 22) {
                        if (i10 != 268435456) {
                            if (i10 != 1342177280) {
                                if (i10 != 1610612736) {
                                    if (i10 == 1879048192) {
                                        return 8;
                                    }
                                    throw new IllegalArgumentException();
                                }
                            }
                        }
                    }
                }
                return 3;
            }
            return 4;
        }
        return 2;
    }

    @h1
    public static boolean j1(s0 s0Var, s0 s0Var2, @androidx.annotation.q0 Inflater inflater) {
        if (s0Var.a() == 0) {
            return false;
        }
        if (s0Var2.b() < s0Var.a()) {
            s0Var2.d(s0Var.a() * 2);
        }
        if (inflater == null) {
            inflater = new Inflater();
        }
        inflater.setInput(s0Var.f(), s0Var.g(), s0Var.a());
        int iInflate = 0;
        while (true) {
            try {
                iInflate += inflater.inflate(s0Var2.f(), iInflate, s0Var2.b() - iInflate);
                if (!inflater.finished()) {
                    if (inflater.needsDictionary() || inflater.needsInput()) {
                        break;
                    }
                    if (iInflate == s0Var2.b()) {
                        s0Var2.d(s0Var2.b() * 2);
                    }
                } else {
                    s0Var2.i0(iInflate);
                    inflater.reset();
                    return true;
                }
            } catch (DataFormatException unused) {
                return false;
            } finally {
                inflater.reset();
            }
        }
        return false;
    }

    @androidx.annotation.x0(api = 33)
    private static boolean j2(Activity activity) {
        if (activity.checkSelfPermission("android.permission.READ_MEDIA_AUDIO") == 0 && activity.checkSelfPermission("android.permission.READ_MEDIA_VIDEO") == 0 && activity.checkSelfPermission("android.permission.READ_MEDIA_IMAGES") == 0) {
            return false;
        }
        activity.requestPermissions(new String[]{"android.permission.READ_MEDIA_AUDIO", "android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VIDEO"}, 0);
        return true;
    }

    @h1
    public static int k(d0 d0Var, long j10, boolean z10, boolean z11) {
        int i10;
        int iD = d0Var.d() - 1;
        int i11 = 0;
        while (i11 <= iD) {
            int i12 = (i11 + iD) >>> 1;
            if (d0Var.c(i12) < j10) {
                i11 = i12 + 1;
            } else {
                iD = i12 - 1;
            }
        }
        if (z10 && (i10 = iD + 1) < d0Var.d() && d0Var.c(i10) == j10) {
            return i10;
        }
        if (z11 && iD == -1) {
            return 0;
        }
        return iD;
    }

    @h1
    public static byte[] k0(String str) {
        return BaseEncoding.a().r().g(str);
    }

    @h1
    public static String k1(int i10) {
        return Integer.toString(i10, 36);
    }

    @h1
    public static long k2(long j10, int i10) {
        return o2(j10, 1000000L, i10, RoundingMode.DOWN);
    }

    @h1
    public static <T extends Comparable<? super T>> int l(List<? extends Comparable<? super T>> list, T t10, boolean z10, boolean z11) {
        int i10;
        int i11;
        int iBinarySearch = Collections.binarySearch(list, t10);
        if (iBinarySearch < 0) {
            i11 = -(iBinarySearch + 2);
        } else {
            while (true) {
                i10 = iBinarySearch - 1;
                if (i10 < 0 || list.get(i10).compareTo(t10) != 0) {
                    break;
                }
                iBinarySearch = i10;
            }
            i11 = z10 ? iBinarySearch : i10;
        }
        return z11 ? Math.max(0, i11) : i11;
    }

    @h1
    public static int l0(@androidx.annotation.q0 String str, int i10) {
        int i11 = 0;
        for (String str2 : B2(str)) {
            if (i10 == androidx.media3.common.h1.p(str2)) {
                i11++;
            }
        }
        return i11;
    }

    private static boolean l1(Activity activity, Uri uri) {
        try {
            String path = uri.getPath();
            if (path == null) {
                return false;
            }
            String canonicalPath = new File(path).getCanonicalPath();
            String canonicalPath2 = activity.getFilesDir().getCanonicalPath();
            String canonicalPath3 = null;
            File externalFilesDir = activity.getExternalFilesDir(null);
            if (externalFilesDir != null) {
                canonicalPath3 = externalFilesDir.getCanonicalPath();
            }
            if (canonicalPath.startsWith(canonicalPath2)) {
                return true;
            }
            if (canonicalPath3 != null) {
                if (canonicalPath.startsWith(canonicalPath3)) {
                    return true;
                }
            }
            return false;
        } catch (IOException unused) {
            return false;
        }
    }

    @h1
    public static long l2(long j10, long j11, long j12) {
        return o2(j10, j11, j12, RoundingMode.DOWN);
    }

    @h1
    public static int m(int[] iArr, int i10, boolean z10, boolean z11) {
        int i11;
        int i12;
        int iBinarySearch = Arrays.binarySearch(iArr, i10);
        if (iBinarySearch < 0) {
            i12 = -(iBinarySearch + 2);
        } else {
            while (true) {
                i11 = iBinarySearch - 1;
                if (i11 < 0 || iArr[i11] != i10) {
                    break;
                }
                iBinarySearch = i11;
            }
            i12 = z10 ? iBinarySearch : i11;
        }
        return z11 ? Math.max(0, i12) : i12;
    }

    @androidx.annotation.q0
    @h1
    public static String m0(@androidx.annotation.q0 String str, int i10) {
        String[] strArrB2 = B2(str);
        if (strArrB2.length == 0) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        for (String str2 : strArrB2) {
            if (i10 == androidx.media3.common.h1.p(str2)) {
                if (sb2.length() > 0) {
                    sb2.append(",");
                }
                sb2.append(str2);
            }
        }
        if (sb2.length() > 0) {
            return sb2.toString();
        }
        return null;
    }

    @h1
    public static boolean m1(Context context) {
        return context.getPackageManager().hasSystemFeature("android.hardware.type.automotive");
    }

    @h1
    public static long[] m2(List<Long> list, long j10, long j11) {
        return q2(list, j10, j11, RoundingMode.DOWN);
    }

    @h1
    public static int n(long[] jArr, long j10, boolean z10, boolean z11) {
        int i10;
        int i11;
        int iBinarySearch = Arrays.binarySearch(jArr, j10);
        if (iBinarySearch < 0) {
            i11 = -(iBinarySearch + 2);
        } else {
            while (true) {
                i10 = iBinarySearch - 1;
                if (i10 < 0 || jArr[i10] != j10) {
                    break;
                }
                iBinarySearch = i10;
            }
            i11 = z10 ? iBinarySearch : i10;
        }
        return z11 ? Math.max(0, i11) : i11;
    }

    @androidx.annotation.q0
    @h1
    public static String n0(@androidx.annotation.q0 String str, int i10) {
        String[] strArrB2 = B2(str);
        if (strArrB2.length == 0) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        for (String str2 : strArrB2) {
            if (i10 != androidx.media3.common.h1.p(str2)) {
                if (sb2.length() > 0) {
                    sb2.append(",");
                }
                sb2.append(str2);
            }
        }
        if (sb2.length() > 0) {
            return sb2.toString();
        }
        return null;
    }

    @h1
    public static boolean n1(String str) {
        str.getClass();
        switch (str) {
            case "image/avif":
                return Build.VERSION.SDK_INT >= 34;
            case "image/heic":
            case "image/heif":
            case "image/jpeg":
            case "image/webp":
            case "image/bmp":
            case "image/png":
                return true;
            default:
                return false;
        }
    }

    @h1
    public static void n2(long[] jArr, long j10, long j11) {
        r2(jArr, j10, j11, RoundingMode.DOWN);
    }

    @h1
    @xc.d({"#1"})
    public static <T> T o(@androidx.annotation.q0 T t10) {
        return t10;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0045 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0046  */
    @androidx.annotation.q0
    @h1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static androidx.media3.common.a0 o0(@androidx.annotation.q0 String str, @androidx.annotation.q0 String str2, @androidx.annotation.q0 String str3) {
        int i10;
        int i11;
        if (str == null || !androidx.media3.common.h1.s(str, str2)) {
            return null;
        }
        int i12 = 6;
        if (!str.startsWith("dvhe") && !str.startsWith("dvh1") && !str.startsWith("dav1")) {
            if (str3 != null) {
                i10 = 2;
                if (!str3.equals("db1p")) {
                    if (str3.startsWith("db4")) {
                        i11 = 7;
                    } else {
                        i11 = -1;
                        i10 = -1;
                        i12 = -1;
                    }
                }
            }
            if (i12 != -1) {
                return null;
            }
            a0.b bVar = new a0.b();
            bVar.d(i12);
            bVar.c(i10);
            bVar.e(i11);
            return bVar.a();
        }
        i10 = 1;
        i11 = 6;
        if (i12 != -1) {
        }
    }

    @h1
    public static boolean o1(int i10) {
        return i10 == 21 || i10 == 1342177280 || i10 == 22 || i10 == 1610612736 || i10 == 4 || i10 == 1879048192;
    }

    @h1
    public static long o2(long j10, long j11, long j12, RoundingMode roundingMode) {
        if (j10 == 0 || j11 == 0) {
            return 0L;
        }
        return (j12 < j11 || j12 % j11 != 0) ? (j12 >= j11 || j11 % j12 != 0) ? (j12 < j10 || j12 % j10 != 0) ? (j12 >= j10 || j10 % j12 != 0) ? p2(j10, j11, j12, roundingMode) : com.google.common.math.h.y(j11, com.google.common.math.h.g(j10, j12, RoundingMode.UNNECESSARY)) : com.google.common.math.h.g(j11, com.google.common.math.h.g(j12, j10, RoundingMode.UNNECESSARY), roundingMode) : com.google.common.math.h.y(j10, com.google.common.math.h.g(j11, j12, RoundingMode.UNNECESSARY)) : com.google.common.math.h.g(j10, com.google.common.math.h.g(j12, j11, RoundingMode.UNNECESSARY), roundingMode);
    }

    @h1
    @xc.d({"#1"})
    public static <T> T[] p(T[] tArr) {
        return tArr;
    }

    @h1
    public static String p0(@androidx.annotation.q0 Context context) {
        TelephonyManager telephonyManager;
        if (context != null && (telephonyManager = (TelephonyManager) context.getSystemService("phone")) != null) {
            String networkCountryIso = telephonyManager.getNetworkCountryIso();
            if (!TextUtils.isEmpty(networkCountryIso)) {
                return com.google.common.base.c.j(networkCountryIso);
            }
        }
        return com.google.common.base.c.j(Locale.getDefault().getCountry());
    }

    @h1
    public static boolean p1(int i10) {
        return i10 == 3 || i10 == 2 || i10 == 268435456 || i10 == 21 || i10 == 1342177280 || i10 == 22 || i10 == 1610612736 || i10 == 4 || i10 == 1879048192;
    }

    private static long p2(long j10, long j11, long j12, RoundingMode roundingMode) {
        long jY = com.google.common.math.h.y(j10, j11);
        if (jY != Long.MAX_VALUE && jY != Long.MIN_VALUE) {
            return com.google.common.math.h.g(jY, j12, roundingMode);
        }
        long jK = com.google.common.math.h.k(Math.abs(j11), Math.abs(j12));
        RoundingMode roundingMode2 = RoundingMode.UNNECESSARY;
        long jG = com.google.common.math.h.g(j11, jK, roundingMode2);
        long jG2 = com.google.common.math.h.g(j12, jK, roundingMode2);
        long jK2 = com.google.common.math.h.k(Math.abs(j10), Math.abs(jG2));
        long jG3 = com.google.common.math.h.g(j10, jK2, roundingMode2);
        long jG4 = com.google.common.math.h.g(jG2, jK2, roundingMode2);
        long jY2 = com.google.common.math.h.y(jG3, jG);
        if (jY2 != Long.MAX_VALUE && jY2 != Long.MIN_VALUE) {
            return com.google.common.math.h.g(jY2, jG4, roundingMode);
        }
        double d10 = jG3 * (jG / jG4);
        if (d10 > 9.223372036854776E18d) {
            return Long.MAX_VALUE;
        }
        if (d10 < -9.223372036854776E18d) {
            return Long.MIN_VALUE;
        }
        return com.google.common.math.c.q(d10, roundingMode);
    }

    @h1
    public static int q(int i10, int i11) {
        return o9.a(i10, i11, 1, i11);
    }

    @h1
    public static Point q0(Context context) {
        DisplayManager displayManager = (DisplayManager) context.getSystemService("display");
        Display display = displayManager != null ? displayManager.getDisplay(0) : null;
        if (display == null) {
            WindowManager windowManager = (WindowManager) context.getSystemService("window");
            windowManager.getClass();
            display = windowManager.getDefaultDisplay();
        }
        return r0(context, display);
    }

    @h1
    public static boolean q1(Context context) {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 < 29 || context.getApplicationInfo().targetSdkVersion < 29) {
            return true;
        }
        if (i10 == 30) {
            String str = Build.MODEL;
            if (com.google.common.base.c.a(str, "moto g(20)") || com.google.common.base.c.a(str, "rmx3231")) {
                return true;
            }
        }
        return i10 == 34 && com.google.common.base.c.a(Build.MODEL, "sm-x200");
    }

    @h1
    public static long[] q2(List<Long> list, long j10, long j11, RoundingMode roundingMode) {
        long j12 = j10;
        long j13 = j11;
        RoundingMode roundingMode2 = roundingMode;
        int size = list.size();
        long[] jArr = new long[size];
        if (j12 != 0) {
            int i10 = 0;
            if (j13 >= j12 && j13 % j12 == 0) {
                long jG = com.google.common.math.h.g(j13, j12, RoundingMode.UNNECESSARY);
                while (i10 < size) {
                    jArr[i10] = com.google.common.math.h.g(list.get(i10).longValue(), jG, roundingMode2);
                    i10++;
                }
            } else if (j13 >= j12 || j12 % j13 != 0) {
                int i11 = 0;
                while (i11 < size) {
                    long jLongValue = list.get(i11).longValue();
                    if (jLongValue != 0) {
                        if (j13 >= jLongValue && j13 % jLongValue == 0) {
                            jArr[i11] = com.google.common.math.h.g(j12, com.google.common.math.h.g(j13, jLongValue, RoundingMode.UNNECESSARY), roundingMode2);
                        } else if (j13 >= jLongValue || jLongValue % j13 != 0) {
                            jArr[i11] = p2(jLongValue, j12, j13, roundingMode2);
                        } else {
                            jArr[i11] = com.google.common.math.h.y(j12, com.google.common.math.h.g(jLongValue, j13, RoundingMode.UNNECESSARY));
                        }
                    }
                    i11++;
                    j12 = j10;
                    j13 = j11;
                    roundingMode2 = roundingMode;
                }
            } else {
                long jG2 = com.google.common.math.h.g(j12, j13, RoundingMode.UNNECESSARY);
                while (i10 < size) {
                    jArr[i10] = com.google.common.math.h.y(list.get(i10).longValue(), jG2);
                    i10++;
                }
            }
        }
        return jArr;
    }

    @h1
    public static long r(long j10, long j11) {
        return ((j10 + j11) - 1) / j11;
    }

    @h1
    public static Point r0(Context context, Display display) {
        if (display.getDisplayId() == 0 && y1(context)) {
            String strV0 = Build.VERSION.SDK_INT < 28 ? V0("sys.display-size") : V0("vendor.display-size");
            if (!TextUtils.isEmpty(strV0)) {
                try {
                    String[] strArrSplit = strV0.trim().split("x", -1);
                    if (strArrSplit.length == 2) {
                        int i10 = Integer.parseInt(strArrSplit[0]);
                        int i11 = Integer.parseInt(strArrSplit[1]);
                        if (i10 > 0 && i11 > 0) {
                            return new Point(i10, i11);
                        }
                    }
                } catch (NumberFormatException unused) {
                }
                c0.d("Util", "Invalid display size: " + strV0);
            }
            if ("Sony".equals(Build.MANUFACTURER) && Build.MODEL.startsWith("BRAVIA") && context.getPackageManager().hasSystemFeature("com.sony.dtv.hardware.panel.qfhd")) {
                return new Point(3840, 2160);
            }
        }
        Point point = new Point();
        v0(display, point);
        return point;
    }

    @h1
    public static boolean r1(int i10) {
        return i10 == 10 || i10 == 13;
    }

    @h1
    public static void r2(long[] jArr, long j10, long j11, RoundingMode roundingMode) {
        if (j10 == 0) {
            Arrays.fill(jArr, 0L);
            return;
        }
        int i10 = 0;
        if (j11 >= j10 && j11 % j10 == 0) {
            long jG = com.google.common.math.h.g(j11, j10, RoundingMode.UNNECESSARY);
            while (i10 < jArr.length) {
                jArr[i10] = com.google.common.math.h.g(jArr[i10], jG, roundingMode);
                i10++;
            }
            return;
        }
        if (j11 < j10 && j10 % j11 == 0) {
            long jG2 = com.google.common.math.h.g(j10, j11, RoundingMode.UNNECESSARY);
            while (i10 < jArr.length) {
                jArr[i10] = com.google.common.math.h.y(jArr[i10], jG2);
                i10++;
            }
            return;
        }
        for (int i11 = 0; i11 < jArr.length; i11++) {
            long j12 = jArr[i11];
            if (j12 != 0) {
                if (j11 >= j12 && j11 % j12 == 0) {
                    jArr[i11] = com.google.common.math.h.g(j10, com.google.common.math.h.g(j11, j12, RoundingMode.UNNECESSARY), roundingMode);
                } else if (j11 >= j12 || j12 % j11 != 0) {
                    jArr[i11] = p2(j12, j10, j11, roundingMode);
                } else {
                    jArr[i11] = com.google.common.math.h.y(j10, com.google.common.math.h.g(j12, j11, RoundingMode.UNNECESSARY));
                }
            }
        }
    }

    public static boolean s(androidx.media3.common.z0... z0VarArr) {
        for (androidx.media3.common.z0 z0Var : z0VarArr) {
            z0.h hVar = z0Var.f49337b;
            if (hVar != null) {
                if (x1(hVar.f49438a)) {
                    return false;
                }
                for (int i10 = 0; i10 < z0Var.f49337b.f49444g.size(); i10++) {
                    if (x1(z0Var.f49337b.f49444g.get(i10).f49465a)) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    @h1
    public static Looper s0() {
        Looper looperMyLooper = Looper.myLooper();
        return looperMyLooper != null ? looperMyLooper : Looper.getMainLooper();
    }

    @h1
    public static boolean s1(Uri uri) {
        String scheme = uri.getScheme();
        return TextUtils.isEmpty(scheme) || Objects.equals(scheme, "file");
    }

    @h1
    public static void s2(Service service, int i10, Notification notification, int i11, String str) {
        if (Build.VERSION.SDK_INT >= 29) {
            c.a(service, i10, notification, i11, str);
        } else {
            service.startForeground(i10, notification);
        }
    }

    @h1
    public static void t(@androidx.annotation.q0 Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    @h1
    public static Uri t0(String str, String str2) {
        StringBuilder sbA = androidx.appcompat.view.g.a("data:", str, ";base64,");
        sbA.append(Base64.encodeToString(str2.getBytes(), 2));
        return Uri.parse(sbA.toString());
    }

    private static boolean t1(Uri uri) {
        if (!Objects.equals(uri.getScheme(), "content") || !Objects.equals(uri.getAuthority(), "media")) {
            return false;
        }
        List<String> pathSegments = uri.getPathSegments();
        if (pathSegments.isEmpty()) {
            return false;
        }
        String str = pathSegments.get(0);
        return "external".equals(str) || "external_primary".equals(str);
    }

    @h1
    @xc.e(expression = {"#1"}, result = true)
    public static boolean t2(@androidx.annotation.q0 androidx.media3.common.m1 m1Var) {
        if (m1Var == null) {
            return false;
        }
        int playbackState = m1Var.getPlaybackState();
        return (!m1Var.b0(16) || m1Var.h1() != null) && (m1Var.b0(1) || (playbackState == 1 && m1Var.b0(2)) || (playbackState == 4 && m1Var.b0(4)));
    }

    @y5.l(replacement = "Long.compare(left, right)")
    @h1
    @Deprecated
    public static int u(long j10, long j11) {
        return Long.compare(j10, j11);
    }

    @h1
    public static Locale u0() {
        return Locale.getDefault(Locale.Category.DISPLAY);
    }

    private static boolean u1(Activity activity, Uri uri) {
        return s1(uri) ? !l1(activity, uri) : t1(uri);
    }

    private static boolean u2(char c10) {
        return c10 == '\"' || c10 == '%' || c10 == '*' || c10 == '/' || c10 == ':' || c10 == '<' || c10 == '\\' || c10 == '|' || c10 == '>' || c10 == '?';
    }

    @h1
    public static double v(double d10, double d11, double d12) {
        return Math.max(d11, Math.min(d10, d12));
    }

    private static void v0(Display display, Point point) {
        Display.Mode mode = display.getMode();
        point.x = mode.getPhysicalWidth();
        point.y = mode.getPhysicalHeight();
    }

    @h1
    public static boolean v1() {
        String strG = com.google.common.base.c.g(Build.DEVICE);
        return strG.contains("emulator") || strG.contains("emu64a") || strG.contains("emu64x") || strG.contains("generic");
    }

    @xc.e(expression = {"#1"}, result = false)
    public static boolean v2(@androidx.annotation.q0 androidx.media3.common.m1 m1Var) {
        return w2(m1Var, true);
    }

    @h1
    public static float w(float f10, float f11, float f12) {
        return Math.max(f11, Math.min(f10, f12));
    }

    @h1
    public static Drawable w0(Context context, Resources resources, @androidx.annotation.v int i10) {
        return resources.getDrawable(i10, context.getTheme());
    }

    @h1
    public static boolean w1(long[] jArr) {
        int i10 = 0;
        while (i10 < jArr.length - 1) {
            long j10 = jArr[i10];
            i10++;
            if (j10 > jArr[i10]) {
                return false;
            }
        }
        return true;
    }

    @h1
    @xc.e(expression = {"#1"}, result = false)
    public static boolean w2(@androidx.annotation.q0 androidx.media3.common.m1 m1Var, boolean z10) {
        return m1Var == null || !m1Var.p0() || m1Var.getPlaybackState() == 1 || m1Var.getPlaybackState() == 4 || !(!z10 || m1Var.M1() == 0 || m1Var.M1() == 4);
    }

    @h1
    public static int x(int i10, int i11, int i12) {
        return Math.max(i11, Math.min(i10, i12));
    }

    @androidx.annotation.q0
    public static UUID x0(String str) {
        String strG = com.google.common.base.c.g(str);
        strG.getClass();
        switch (strG) {
            case "playready":
                return androidx.media3.common.z.f49311w2;
            case "widevine":
                return androidx.media3.common.z.f49306v2;
            case "clearkey":
                return androidx.media3.common.z.f49301u2;
            default:
                try {
                    return UUID.fromString(str);
                } catch (RuntimeException unused) {
                    return null;
                }
        }
    }

    @androidx.annotation.x0(api = 24)
    private static boolean x1(Uri uri) {
        if (!"http".equals(uri.getScheme())) {
            return false;
        }
        NetworkSecurityPolicy networkSecurityPolicy = NetworkSecurityPolicy.getInstance();
        String host = uri.getHost();
        host.getClass();
        return !networkSecurityPolicy.isCleartextTrafficPermitted(host);
    }

    @h1
    public static void x2(Throwable th) throws Throwable {
        throw th;
    }

    @h1
    public static long y(long j10, long j11, long j12) {
        return Math.max(j11, Math.min(j10, j12));
    }

    @h1
    public static int y0(int i10) {
        if (i10 == 2 || i10 == 4) {
            return PlaybackException.B2;
        }
        if (i10 == 10) {
            return PlaybackException.A2;
        }
        if (i10 == 7) {
            return PlaybackException.B2;
        }
        if (i10 == 8) {
            return PlaybackException.f47554z2;
        }
        switch (i10) {
            case 15:
                return PlaybackException.f47554z2;
            case 16:
            case 18:
                return PlaybackException.B2;
            case 17:
            case 19:
            case 20:
            case 21:
            case 22:
                return PlaybackException.A2;
            default:
                switch (i10) {
                    case 24:
                    case 25:
                    case 26:
                    case 27:
                    case 28:
                        return PlaybackException.f47552y2;
                    default:
                        return PlaybackException.C2;
                }
        }
    }

    @h1
    public static boolean y1(Context context) {
        UiModeManager uiModeManager = (UiModeManager) context.getApplicationContext().getSystemService("uimode");
        return uiModeManager != null && uiModeManager.getCurrentModeType() == 4;
    }

    private static <T extends Throwable> void y2(Throwable th) throws Throwable {
        throw th;
    }

    @h1
    public static <T> boolean z(SparseArray<T> sparseArray, int i10) {
        return sparseArray.indexOfKey(i10) >= 0;
    }

    @h1
    public static int z0(@androidx.annotation.q0 String str) {
        String[] strArrSplit;
        int length;
        int i10 = 0;
        if (str == null || (length = (strArrSplit = str.split("_", -1)).length) < 2) {
            return 0;
        }
        String str2 = strArrSplit[length - 1];
        boolean z10 = length >= 3 && "neg".equals(strArrSplit[length - 2]);
        try {
            str2.getClass();
            i10 = Integer.parseInt(str2);
            if (z10) {
                return -i10;
            }
        } catch (NumberFormatException unused) {
        }
        return i10;
    }

    @h1
    public static boolean z1(Context context) {
        return context.getPackageManager().hasSystemFeature("android.hardware.type.watch");
    }

    @h1
    public static String[] z2(String str, String str2) {
        return str.split(str2, -1);
    }
}