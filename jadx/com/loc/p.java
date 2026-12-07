package com.loc;

import android.annotation.SuppressLint;
import android.app.ActivityManager;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkInfo;
import android.net.NetworkRequest;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.IBinder;
import android.os.Looper;
import android.os.Parcel;
import android.os.StatFs;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.Xml;
import android.view.WindowManager;
import androidx.compose.material3.ob;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.RandomAccessFile;
import java.security.MessageDigest;
import java.util.Map;
import java.util.UUID;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: compiled from: DeviceInfo.java */
/* JADX INFO: loaded from: classes5.dex */
public final class p {
    private static boolean A = false;
    private static boolean C = false;
    private static boolean G = false;
    private static boolean H = false;
    private static boolean J = false;
    private static boolean K = false;
    private static long L = 0;
    private static int M = 0;
    private static String N = null;
    private static boolean P = true;
    private static boolean Q = false;
    private static boolean S = false;
    private static int T = -1;
    private static boolean U = false;
    private static int V = -1;
    private static boolean W = false;
    private static volatile b X = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static volatile boolean f92735c = true;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static boolean f92736d = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static boolean f92738f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static a f92739g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static int f92740h = -1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static String f92743k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static boolean f92744l = false;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static volatile boolean f92746n = false;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static boolean f92748p = false;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static boolean f92749q = true;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static String f92750r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static IBinder f92751s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static boolean f92752t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static boolean f92753u;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static boolean f92756x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static boolean f92757y;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static String f92733a = "";
    private static String B = "";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static String f92734b = "";
    private static String D = "";
    private static String E = "";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static String f92737e = "";
    private static String F = "";
    private static String I = "";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static String f92741i = "";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    static String f92742j = "";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static String f92745m = "";
    private static String O = "";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static String f92747o = "";
    private static String R = "";

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static String f92754v = "";

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static String f92755w = "";

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static String f92758z = "";

    /* JADX INFO: compiled from: DeviceInfo.java */
    public interface a {
        bu a(byte[] bArr, Map<String, String> map);

        String a();

        String a(Context context, String str);

        String a(String str, String str2, String str3, String str4);

        Map<String, String> b();
    }

    /* JADX INFO: compiled from: DeviceInfo.java */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static Context f92761a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static BroadcastReceiver f92762b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static ConnectivityManager f92763c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static NetworkRequest f92764d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static ConnectivityManager.NetworkCallback f92765e;

        /* JADX INFO: renamed from: com.loc.p$b$1, reason: invalid class name */
        /* JADX INFO: compiled from: DeviceInfo.java */
        final class AnonymousClass1 extends BroadcastReceiver {
            AnonymousClass1() {
            }

            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context, Intent intent) {
                if (y.c("WYW5kcm9pZC5uZXQuY29ubi5DT05ORUNUSVZJVFlfQ0hBTkdF").equals(intent.getAction())) {
                    p.q();
                }
            }
        }

        @SuppressLint({"WrongConstant"})
        public final void a(Context context) {
            if (p.b(context, y.c("AYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19ORVRXT1JLX1NUQVRF")) && context != null && f92763c == null) {
                ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
                f92763c = connectivityManager;
                if (connectivityManager != null) {
                    f92764d = new NetworkRequest.Builder().addCapability(12).addTransportType(1).addTransportType(0).build();
                    ConnectivityManager.NetworkCallback networkCallback = new ConnectivityManager.NetworkCallback() { // from class: com.loc.p.b.2
                        @Override // android.net.ConnectivityManager.NetworkCallback
                        public final void onAvailable(Network network) {
                            super.onAvailable(network);
                            p.q();
                        }

                        @Override // android.net.ConnectivityManager.NetworkCallback
                        public final void onLost(Network network) {
                            super.onLost(network);
                            p.q();
                        }
                    };
                    f92765e = networkCallback;
                    f92763c.registerNetworkCallback(f92764d, networkCallback);
                    f92761a = context;
                }
            }
        }
    }

    /* JADX INFO: compiled from: DeviceInfo.java */
    static class c implements ServiceConnection {
        c() {
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            IBinder unused = p.f92751s = iBinder;
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String A(Context context) {
        String strC = y.c("IeGlhb21p");
        String str = Build.MANUFACTURER;
        if (!strC.equalsIgnoreCase(str)) {
            String strC2 = y.c("IeGlhb21p");
            String str2 = Build.BRAND;
            if (!strC2.equalsIgnoreCase(str2) && !y.c("IUkVETUk=").equalsIgnoreCase(str) && !y.c("IUkVETUk=").equalsIgnoreCase(str2)) {
                if (y.c("Idml2bw").equalsIgnoreCase(str) || y.c("Idml2bw").equalsIgnoreCase(str2)) {
                    return z(context);
                }
                if (y.c("IaHVhd2Vp").equalsIgnoreCase(str) || y.c("IaHVhd2Vp").equalsIgnoreCase(str2) || y.c("ISE9OT1I=").equalsIgnoreCase(str)) {
                    return a(context, 2);
                }
                if (y.c("Mc2Ftc3VuZw").equalsIgnoreCase(str) || y.c("Mc2Ftc3VuZw").equalsIgnoreCase(str2)) {
                    return a(context, 4);
                }
                if (y.c("IT1BQTw").equalsIgnoreCase(str) || y.c("IT1BQTw").equalsIgnoreCase(str2) || y.c("MT25lUGx1cw").equalsIgnoreCase(str) || y.c("MT25lUGx1cw").equalsIgnoreCase(str2) || y.c("IUkVBTE1F").equalsIgnoreCase(str2)) {
                    return a(context, 5);
                }
                f92748p = true;
                return f92747o;
            }
        }
        return y(context);
    }

    private static String B(Context context) {
        if (!TextUtils.isEmpty(I)) {
            return I;
        }
        try {
            String strB = be.b(context, "open_common", "a1", "");
            if (TextUtils.isEmpty(strB)) {
                I = "amap" + UUID.randomUUID().toString().replace("_", "").toLowerCase();
                SharedPreferences.Editor editorA = be.a(context, "open_common");
                be.a(editorA, "a1", y.b(I));
                be.a(editorA);
            } else {
                I = y.c(strB);
            }
            return I;
        } catch (Throwable unused) {
            return I;
        }
    }

    private static String C(Context context) {
        if (S) {
            return R;
        }
        L(context);
        TelephonyManager telephonyManagerG = G(context);
        if (telephonyManagerG == null) {
            return R;
        }
        String simOperatorName = telephonyManagerG.getSimOperatorName();
        R = simOperatorName;
        if (TextUtils.isEmpty(simOperatorName)) {
            R = telephonyManagerG.getNetworkOperatorName();
        }
        S = true;
        return R;
    }

    private static int D(Context context) {
        if (U) {
            return T;
        }
        L(context);
        if (context == null || !b(context, y.c("AYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19ORVRXT1JLX1NUQVRF"))) {
            return T;
        }
        ConnectivityManager connectivityManagerE = E(context);
        if (connectivityManagerE == null) {
            return T;
        }
        NetworkInfo activeNetworkInfo = connectivityManagerE.getActiveNetworkInfo();
        if (activeNetworkInfo == null) {
            U = true;
            return T;
        }
        int type = activeNetworkInfo.getType();
        T = type;
        U = true;
        return type;
    }

    private static ConnectivityManager E(Context context) {
        return (ConnectivityManager) context.getSystemService("connectivity");
    }

    private static int F(Context context) {
        if (W) {
            return V;
        }
        L(context);
        if (!b(context, y.c("AYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19ORVRXT1JLX1NUQVRF"))) {
            return V;
        }
        ConnectivityManager connectivityManagerE = E(context);
        if (connectivityManagerE == null) {
            return V;
        }
        NetworkInfo activeNetworkInfo = connectivityManagerE.getActiveNetworkInfo();
        if (activeNetworkInfo != null && activeNetworkInfo.isAvailable()) {
            V = activeNetworkInfo.getSubtype();
            W = true;
        }
        return V;
    }

    private static TelephonyManager G(Context context) {
        return (TelephonyManager) context.getSystemService("phone");
    }

    private static String H(Context context) {
        String strI;
        if (!f92735c) {
            return "";
        }
        try {
            strI = I(context);
        } catch (Throwable unused) {
            strI = null;
        }
        if (TextUtils.isEmpty(strI)) {
            f92735c = false;
            return "";
        }
        try {
            byte[] bytes = y.c("MAAAAAAAAAAAAAAAAAAAAAA").getBytes("UTF-8");
            return new String(q.a(y.c("HYW1hcGFkaXVhbWFwYWRpdWFtYXBhZGl1YW1hcGFkaXU").getBytes("UTF-8"), q.b(strI), bytes), "UTF-8");
        } catch (Throwable unused2) {
            f92735c = false;
            return "";
        }
    }

    private static String I(Context context) {
        String strJ;
        try {
            strJ = J(context);
        } catch (Throwable unused) {
            strJ = "";
        }
        return !TextUtils.isEmpty(strJ) ? strJ : context == null ? "" : context.getSharedPreferences(y.c("SU2hhcmVkUHJlZmVyZW5jZUFkaXU"), 0).getString(t.a(y.c("RYW1hcF9kZXZpY2VfYWRpdQ")), "");
    }

    private static String J(Context context) {
        RandomAccessFile randomAccessFile;
        byte[] bArr;
        ByteArrayOutputStream byteArrayOutputStream;
        String[] strArrSplit;
        String strA = t.a(y.c("LYW1hcF9kZXZpY2VfYWRpdQ"));
        String strK = K(context);
        if (TextUtils.isEmpty(strK)) {
            return "";
        }
        StringBuilder sbA = ob.a(strK);
        sbA.append(File.separator);
        sbA.append(y.c("KYmFja3Vwcw"));
        File file = new File(sbA.toString(), y.c("MLmFkaXU"));
        if (file.exists() && file.canRead()) {
            if (file.length() == 0) {
                file.delete();
                return "";
            }
            ByteArrayOutputStream byteArrayOutputStream2 = null;
            try {
                randomAccessFile = new RandomAccessFile(file, "r");
                try {
                    bArr = new byte[1024];
                    byteArrayOutputStream = new ByteArrayOutputStream();
                } catch (Throwable unused) {
                }
            } catch (Throwable unused2) {
                randomAccessFile = null;
            }
            while (true) {
                try {
                    int i10 = randomAccessFile.read(bArr);
                    if (i10 == -1) {
                        break;
                    }
                    byteArrayOutputStream.write(bArr, 0, i10);
                } catch (Throwable unused3) {
                    byteArrayOutputStream2 = byteArrayOutputStream;
                    a(byteArrayOutputStream2);
                }
                a(randomAccessFile);
            }
            String str = new String(byteArrayOutputStream.toByteArray(), "UTF-8");
            if (!TextUtils.isEmpty(str) && str.contains(y.c("SIw")) && (strArrSplit = str.split(y.c("SIw"))) != null && strArrSplit.length == 2 && TextUtils.equals(strA, strArrSplit[0])) {
                String str2 = strArrSplit[1];
                a(byteArrayOutputStream);
                a(randomAccessFile);
                return str2;
            }
            a(byteArrayOutputStream);
            a(randomAccessFile);
        }
        return "";
    }

    private static String K(Context context) {
        try {
            File externalCacheDir = context.getExternalCacheDir();
            if (externalCacheDir == null) {
                externalCacheDir = context.getCacheDir();
            }
            if (externalCacheDir != null) {
                return externalCacheDir.getAbsolutePath();
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    private static synchronized b L(Context context) {
        try {
            if (X == null) {
                if (context == null) {
                    return null;
                }
                b bVar = new b();
                X = bVar;
                bVar.a(context.getApplicationContext());
            }
            return X;
        } catch (Throwable th) {
            throw th;
        }
    }

    public static String b() {
        try {
            if (!TextUtils.isEmpty(f92737e)) {
                return f92737e;
            }
            a aVar = f92739g;
            return aVar == null ? "" : aVar.a();
        } catch (Throwable unused) {
            return "";
        }
    }

    public static int c(Context context) {
        try {
            return F(context);
        } catch (Throwable th) {
            th.printStackTrace();
            return -1;
        }
    }

    public static int d(Context context) {
        try {
            return D(context);
        } catch (Throwable th) {
            th.printStackTrace();
            return -1;
        }
    }

    public static String e() {
        return "";
    }

    public static String f() {
        return "";
    }

    public static String g() {
        return "";
    }

    public static String h() {
        return f92758z;
    }

    public static int i(Context context) {
        try {
            return F(context);
        } catch (Throwable unused) {
            return -1;
        }
    }

    public static int j(Context context) {
        try {
            return D(context);
        } catch (Throwable unused) {
            return -1;
        }
    }

    public static NetworkInfo k(Context context) {
        ConnectivityManager connectivityManagerE;
        if (b(context, y.c("AYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19ORVRXT1JLX1NUQVRF")) && (connectivityManagerE = E(context)) != null) {
            return connectivityManagerE.getActiveNetworkInfo();
        }
        return null;
    }

    static String l(Context context) {
        try {
            NetworkInfo networkInfoK = k(context);
            if (networkInfoK == null) {
                return null;
            }
            return networkInfoK.getExtraInfo();
        } catch (Throwable unused) {
            return null;
        }
    }

    public static String m() {
        return "";
    }

    public static String n() {
        return "";
    }

    public static long o() {
        long j10 = L;
        if (j10 != 0) {
            return j10;
        }
        try {
            StatFs statFs = new StatFs(Environment.getRootDirectory().getAbsolutePath());
            StatFs statFs2 = new StatFs(Environment.getExternalStorageDirectory().getAbsolutePath());
            L = ((statFs.getBlockCountLong() * statFs.getBlockSizeLong()) / 1048576) + ((statFs2.getBlockCountLong() * statFs2.getBlockSizeLong()) / 1048576);
        } catch (Throwable unused) {
        }
        return L;
    }

    public static String p() {
        if (!TextUtils.isEmpty(N)) {
            return N;
        }
        String property = System.getProperty("os.arch");
        N = property;
        return property;
    }

    public static String q(Context context) {
        return k() + "#" + a(context) + "#" + p(context);
    }

    public static int r(Context context) {
        int i10 = M;
        if (i10 != 0) {
            return i10;
        }
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        if (activityManager == null) {
            return 0;
        }
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        activityManager.getMemoryInfo(memoryInfo);
        int i11 = ((int) (memoryInfo.totalMem / 1024)) / 1024;
        M = i11;
        return i11;
    }

    static String s(Context context) {
        try {
            return C(context);
        } catch (Throwable unused) {
            return "";
        }
    }

    public static String t(Context context) {
        try {
            if (TextUtils.isEmpty(f92745m)) {
                f92745m = af.a(context);
            }
        } catch (Throwable unused) {
        }
        return f92745m;
    }

    private static String v(Context context) {
        try {
            String strB = be.b(context, "Alvin2", "UTDID2", "");
            return TextUtils.isEmpty(strB) ? be.b(context, "Alvin2", "UTDID", "") : strB;
        } catch (Throwable unused) {
            return "";
        }
    }

    private static String w(Context context) {
        FileInputStream fileInputStream;
        XmlPullParser xmlPullParserNewPullParser;
        int eventType;
        try {
            File file = new File(context.getExternalCacheDir().getAbsolutePath() + "/.UTSystemConfig/Global/Alvin2.xml");
            xmlPullParserNewPullParser = Xml.newPullParser();
            fileInputStream = new FileInputStream(file);
        } catch (Throwable unused) {
            fileInputStream = null;
        }
        try {
            xmlPullParserNewPullParser.setInput(fileInputStream, "utf-8");
            boolean z10 = false;
            for (eventType = xmlPullParserNewPullParser.getEventType(); 1 != eventType; eventType = xmlPullParserNewPullParser.next()) {
                if (eventType != 2) {
                    if (eventType == 3) {
                        z10 = false;
                    } else if (eventType == 4 && z10) {
                        String text = xmlPullParserNewPullParser.getText();
                        try {
                            fileInputStream.close();
                        } catch (Throwable unused2) {
                        }
                        return text;
                    }
                } else if (xmlPullParserNewPullParser.getAttributeCount() > 0) {
                    int attributeCount = xmlPullParserNewPullParser.getAttributeCount();
                    for (int i10 = 0; i10 < attributeCount; i10++) {
                        String attributeValue = xmlPullParserNewPullParser.getAttributeValue(i10);
                        if ("UTDID2".equals(attributeValue) || "UTDID".equals(attributeValue)) {
                            z10 = true;
                        }
                    }
                }
            }
        } catch (Throwable unused3) {
            if (fileInputStream == null) {
                return "";
            }
        }
        try {
            fileInputStream.close();
            return "";
        } catch (Throwable unused4) {
            return "";
        }
    }

    private static String x(Context context) {
        try {
            if (!TextUtils.isEmpty(f92750r)) {
                return f92750r;
            }
            byte[] bArrDigest = MessageDigest.getInstance(y.c("IU0hBMQ")).digest(context.getPackageManager().getPackageInfo(context.getPackageName(), 64).signatures[0].toByteArray());
            StringBuffer stringBuffer = new StringBuffer();
            for (byte b10 : bArrDigest) {
                stringBuffer.append(Integer.toHexString((b10 & 255) | 256).substring(1, 3));
            }
            String string = stringBuffer.toString();
            if (!TextUtils.isEmpty(string)) {
                f92750r = string;
            }
            return string;
        } catch (Throwable unused) {
            return "";
        }
    }

    private static String y(Context context) {
        try {
            Class<?> cls = Class.forName(y.c("WY29tLmFuZHJvaWQuaWQuaW1wbC5JZFByb3ZpZGVySW1wbA"));
            Object objInvoke = cls.getMethod(y.c("MZ2V0T0FJRA"), Context.class).invoke(cls.newInstance(), context);
            if (objInvoke != null) {
                String str = (String) objInvoke;
                f92747o = str;
                return str;
            }
        } catch (Throwable th) {
            at.a(th, "oa", "xm");
            f92748p = true;
        }
        return f92747o;
    }

    private static String z(Context context) {
        try {
            Cursor cursorQuery = context.getContentResolver().query(Uri.parse(y.c("QY29udGVudDovL2NvbS52aXZvLnZtcy5JZFByb3ZpZGVyL0lkZW50aWZpZXJJZC9PQUlE")), null, null, null, null);
            if (cursorQuery != null) {
                while (cursorQuery.moveToNext()) {
                    int columnCount = cursorQuery.getColumnCount();
                    int i10 = 0;
                    while (true) {
                        if (i10 >= columnCount) {
                            break;
                        }
                        if (y.c("IdmFsdWU").equals(cursorQuery.getColumnName(i10))) {
                            f92747o = cursorQuery.getString(i10);
                            break;
                        }
                        i10++;
                    }
                }
                cursorQuery.close();
            }
        } catch (Throwable th) {
            f92748p = true;
            at.a(th, "oa", "vivo");
        }
        return f92747o;
    }

    public static String a() {
        return f92743k;
    }

    public static String b(Context context) {
        try {
            return C(context);
        } catch (Throwable th) {
            th.printStackTrace();
            return "";
        }
    }

    public static a c() {
        return f92739g;
    }

    public static String d() {
        if (Build.VERSION.SDK_INT >= 29) {
            return "";
        }
        try {
            String strN = n();
            return strN.length() < 5 ? "" : strN.substring(3, 5);
        } catch (Throwable th) {
            th.printStackTrace();
            return "";
        }
    }

    public static String e(final Context context) {
        if (!f92749q || f92748p) {
            return "";
        }
        if (TextUtils.isEmpty(f92747o) && !f92752t) {
            if (Looper.getMainLooper() == Looper.myLooper()) {
                ct.a().b(new cu() { // from class: com.loc.p.2
                    @Override // com.loc.cu
                    public final void a() {
                        p.A(context);
                        p.r();
                    }
                });
                return f92747o;
            }
            f92752t = true;
            return A(context);
        }
        return f92747o;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v2, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r4v8, types: [java.lang.String] */
    public static String f(Context context) {
        String str;
        if (f92753u) {
            String str2 = f92733a;
            return str2 == null ? "" : str2;
        }
        try {
            str = f92733a;
        } catch (Throwable unused) {
        }
        if (str == null || "".equals(str)) {
            if (b(context, y.c("WYW5kcm9pZC5wZXJtaXNzaW9uLldSSVRFX1NFVFRJTkdT"))) {
                f92733a = Settings.System.getString(context.getContentResolver(), "mqBRboGZkQPcAkyk");
            }
            if (!TextUtils.isEmpty(f92733a)) {
                f92753u = true;
            }
            try {
                String strV = v(context);
                f92733a = strV;
                if (!TextUtils.isEmpty(strV)) {
                    f92753u = true;
                    return f92733a;
                }
            } catch (Throwable unused2) {
            }
            try {
                f92733a = w(context);
                f92753u = true;
            } catch (Throwable unused3) {
            }
            String str3 = f92733a;
            return str3 == null ? "" : str3;
        }
        context = f92733a;
        return context;
    }

    static String g(Context context) {
        try {
            TelephonyManager telephonyManagerG = G(context);
            if (telephonyManagerG == null) {
                return "";
            }
            String networkOperator = telephonyManagerG.getNetworkOperator();
            if (!TextUtils.isEmpty(networkOperator) && networkOperator.length() >= 3) {
                return networkOperator.substring(0, 3);
            }
        } catch (Throwable unused) {
        }
        return "";
    }

    static String h(Context context) {
        TelephonyManager telephonyManagerG;
        if (C) {
            return B;
        }
        try {
            L(context);
            telephonyManagerG = G(context);
        } catch (Throwable unused) {
        }
        if (telephonyManagerG != null) {
            String networkOperator = telephonyManagerG.getNetworkOperator();
            if (!TextUtils.isEmpty(networkOperator) && networkOperator.length() >= 3) {
                B = networkOperator.substring(3);
                C = true;
                return B;
            }
            C = true;
        }
        return B;
    }

    static String[] i() {
        return new String[]{"", ""};
    }

    public static String j() {
        return f92741i;
    }

    public static String k() {
        return E;
    }

    public static void l() {
        try {
            as.a();
        } catch (Throwable unused) {
        }
    }

    static String m(Context context) {
        String str;
        StringBuilder sb2;
        try {
            str = D;
        } catch (Throwable unused) {
        }
        if (str != null && !"".equals(str)) {
            return D;
        }
        DisplayMetrics displayMetrics = new DisplayMetrics();
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        if (windowManager == null) {
            return "";
        }
        windowManager.getDefaultDisplay().getMetrics(displayMetrics);
        int i10 = displayMetrics.widthPixels;
        int i11 = displayMetrics.heightPixels;
        if (i11 > i10) {
            sb2 = new StringBuilder();
            sb2.append(i10);
            sb2.append("*");
            sb2.append(i11);
        } else {
            sb2 = new StringBuilder();
            sb2.append(i11);
            sb2.append("*");
            sb2.append(i10);
        }
        D = sb2.toString();
        return D;
    }

    public static String n(Context context) {
        try {
            if (!b(context, y.c("WYW5kcm9pZC5wZXJtaXNzaW9uLlJFQURfUEhPTkVfU1RBVEU="))) {
                return O;
            }
            TelephonyManager telephonyManagerG = G(context);
            return telephonyManagerG == null ? "" : telephonyManagerG.getNetworkOperatorName();
        } catch (Throwable unused) {
            return "";
        }
    }

    public static String o(Context context) {
        ConnectivityManager connectivityManagerE;
        NetworkInfo activeNetworkInfo;
        try {
            return (!b(context, y.c("AYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19ORVRXT1JLX1NUQVRF")) || (connectivityManagerE = E(context)) == null || (activeNetworkInfo = connectivityManagerE.getActiveNetworkInfo()) == null) ? "" : activeNetworkInfo.getTypeName();
        } catch (Throwable unused) {
            return "";
        }
    }

    public static String p(Context context) {
        try {
            String strK = k();
            try {
                if (TextUtils.isEmpty(strK)) {
                    strK = a(context);
                }
                if (TextUtils.isEmpty(strK)) {
                    strK = f(context);
                }
                if (TextUtils.isEmpty(strK)) {
                    strK = e(context);
                }
                if (TextUtils.isEmpty(strK)) {
                    strK = g();
                }
                return TextUtils.isEmpty(strK) ? B(context) : strK;
            } catch (Throwable unused) {
                return strK;
            }
        } catch (Throwable unused2) {
            return "";
        }
    }

    public static void q() {
        T = -1;
        U = false;
        V = -1;
        W = false;
        R = "";
        S = false;
        B = "";
        C = false;
    }

    static /* synthetic */ boolean r() {
        f92752t = true;
        return true;
    }

    public static String a(final Context context) {
        if (TextUtils.isEmpty(f92734b)) {
            if (context == null) {
                return "";
            }
            String strH = H(context);
            f92734b = strH;
            if (TextUtils.isEmpty(strH)) {
                if (c() != null && !f92746n) {
                    f92746n = true;
                    ct.a().b(new cu() { // from class: com.loc.p.1
                        @Override // com.loc.cu
                        public final void a() {
                            try {
                                Map<String, String> mapB = p.f92739g.b();
                                String strA = p.f92739g.a(p.f(context), "", "", p.n());
                                if (TextUtils.isEmpty(strA)) {
                                    return;
                                }
                                bp.a();
                                String strA2 = p.f92739g.a(context, new String(bp.a(p.f92739g.a(strA.getBytes(), mapB)).f91808a));
                                if (TextUtils.isEmpty(strA2)) {
                                    return;
                                }
                                p.f92734b = strA2;
                            } catch (Throwable unused) {
                            }
                        }
                    });
                    return "";
                }
                return "";
            }
        }
        return f92734b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean b(Context context, String str) {
        return context != null && context.checkCallingOrSelfPermission(str) == 0;
    }

    /* JADX WARN: Finally extract failed */
    private static String a(Context context, int i10) {
        String strC;
        try {
            Intent intent = new Intent();
            if (i10 == 2) {
                intent.setAction(y.c("WY29tLnVvZGlzLm9wZW5kZXZpY2UuT1BFTklEU19TRVJWSUNF"));
                intent.setPackage(y.c("UY29tLmh1YXdlaS5od2lk"));
            } else if (i10 == 4) {
                intent.setClassName(y.c("WY29tLnNhbXN1bmcuYW5kcm9pZC5kZXZpY2VpZHNlcnZpY2U"), y.c("QY29tLnNhbXN1bmcuYW5kcm9pZC5kZXZpY2VpZHNlcnZpY2UuRGV2aWNlSWRTZXJ2aWNl"));
            } else {
                if (i10 != 5) {
                    f92748p = true;
                    return f92747o;
                }
                intent.setClassName(y.c("YY29tLmhleXRhcC5vcGVuaWQ"), y.c("SY29tLmhleXRhcC5vcGVuaWQuSWRlbnRpZnlTZXJ2aWNl"));
                intent.setAction(y.c("EYWN0aW9uLmNvbS5oZXl0YXAub3BlbmlkLk9QRU5fSURfU0VSVklDRQ"));
            }
            c cVar = new c();
            if (context.bindService(intent, cVar, 1)) {
                int i11 = 0;
                while (i11 < 100 && TextUtils.isEmpty(f92747o)) {
                    i11++;
                    if (f92751s != null) {
                        Parcel parcelObtain = Parcel.obtain();
                        Parcel parcelObtain2 = Parcel.obtain();
                        if (i10 == 2) {
                            strC = y.c("UY29tLnVvZGlzLm9wZW5kZXZpY2UuYWlkbC5PcGVuRGV2aWNlSWRlbnRpZmllclNlcnZpY2U");
                        } else if (i10 != 4) {
                            if (i10 == 5) {
                                try {
                                    parcelObtain.writeInterfaceToken(y.c("KY29tLmhleXRhcC5vcGVuaWQuSU9wZW5JRA"));
                                    parcelObtain.writeString(context.getPackageName());
                                    parcelObtain.writeString(x(context));
                                    parcelObtain.writeString(y.c("IT1VJRA"));
                                    f92751s.transact(1, parcelObtain, parcelObtain2, 0);
                                    parcelObtain2.readException();
                                    f92747o = parcelObtain2.readString();
                                } catch (Throwable th) {
                                    try {
                                        at.a(th, "oac", String.valueOf(i10));
                                        parcelObtain2.recycle();
                                    } catch (Throwable th2) {
                                        parcelObtain2.recycle();
                                        parcelObtain.recycle();
                                        throw th2;
                                    }
                                }
                            }
                            parcelObtain2.recycle();
                            parcelObtain.recycle();
                        } else {
                            strC = y.c("UY29tLnNhbXN1bmcuYW5kcm9pZC5kZXZpY2VpZHNlcnZpY2UuSURldmljZUlkU2VydmljZQ");
                        }
                        parcelObtain.writeInterfaceToken(strC);
                        f92751s.transact(1, parcelObtain, parcelObtain2, 0);
                        parcelObtain2.readException();
                        f92747o = parcelObtain2.readString();
                        parcelObtain2.recycle();
                        parcelObtain.recycle();
                    }
                    Thread.sleep(15L);
                }
                context.unbindService(cVar);
                f92751s = null;
            }
            return f92747o;
        } catch (Throwable th3) {
            at.a(th3, "oa", String.valueOf(i10));
            f92748p = true;
            return f92747o;
        }
    }

    public static void a(a aVar) {
        if (f92739g == null) {
            f92739g = aVar;
        }
    }

    private static void a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Throwable unused) {
            }
        }
    }

    public static void a(String str) {
        f92743k = str;
    }

    public static void a(boolean z10) {
        f92749q = z10;
    }
}