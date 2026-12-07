package com.amap.api.col.s;

import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.Environment;
import android.os.IBinder;
import android.os.Looper;
import android.os.Parcel;
import android.os.StatFs;
import android.os.storage.StorageManager;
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
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.NetworkInterface;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: compiled from: DeviceInfo.java */
/* JADX INFO: loaded from: classes3.dex */
public final class o0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static volatile boolean f71343c = true;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static boolean f71344d = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static boolean f71346f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static String f71347g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static boolean f71348h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static c f71349i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static volatile boolean f71350j = false;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static boolean f71352l = false;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static boolean f71359s = false;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    static int f71360t = -1;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static long f71364x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static int f71365y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static String f71366z;
    private static String A = "";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static String f71341a = "";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static String f71342b = "";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static String f71345e = "";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static String f71351k = "";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static String f71353m = "";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static String f71354n = "";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static String f71355o = "";

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static String f71356p = "";

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static String f71357q = "";

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static String f71358r = "";

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    static String f71361u = "";

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    static String f71362v = "";

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static String f71363w = "";

    /* JADX INFO: compiled from: DeviceInfo.java */
    static class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f71367a;

        a(Context context) {
            this.f71367a = context;
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                Map<String, String> mapB = o0.f71349i.b();
                String strA = o0.f71349i.a(o0.J(this.f71367a), "", "", o0.X(this.f71367a));
                if (TextUtils.isEmpty(strA)) {
                    return;
                }
                v1.b();
                String strA2 = o0.f71349i.a(this.f71367a, new String(v1.d(o0.f71349i.a(strA.getBytes(), mapB)).f70961a));
                if (TextUtils.isEmpty(strA2)) {
                    return;
                }
                o0.f71342b = strA2;
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: compiled from: DeviceInfo.java */
    static class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f71368a;

        b(Context context) {
            this.f71368a = context;
        }

        @Override // java.lang.Runnable
        public final void run() {
            o0.c(this.f71368a);
        }
    }

    /* JADX INFO: compiled from: DeviceInfo.java */
    public interface c {
        b2 a(byte[] bArr, Map<String, String> map);

        String a();

        String a(Context context, String str);

        String a(String str, String str2, String str3, String str4);

        Map<String, String> b();
    }

    /* JADX INFO: compiled from: DeviceInfo.java */
    static class d implements ServiceConnection {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static String f71369c;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Context f71370a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f71371b;

        d(Context context, int i10) {
            this.f71370a = context;
            this.f71371b = i10;
        }

        private String a() {
            try {
                if (!TextUtils.isEmpty(f71369c)) {
                    return f71369c;
                }
                byte[] bArrDigest = MessageDigest.getInstance(u0.u("IU0hBMQ")).digest(this.f71370a.getPackageManager().getPackageInfo(this.f71370a.getPackageName(), 64).signatures[0].toByteArray());
                StringBuffer stringBuffer = new StringBuffer();
                for (byte b10 : bArrDigest) {
                    stringBuffer.append(Integer.toHexString((b10 & 255) | 256).substring(1, 3));
                }
                String string = stringBuffer.toString();
                if (!TextUtils.isEmpty(string)) {
                    f71369c = string;
                }
                return string;
            } catch (Throwable unused) {
                return "";
            }
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            int i10;
            Parcel parcelObtain = Parcel.obtain();
            Parcel parcelObtain2 = Parcel.obtain();
            try {
                i10 = this.f71371b;
            } finally {
                try {
                } finally {
                }
            }
            if (i10 == 2) {
                parcelObtain.writeInterfaceToken(u0.u("UY29tLnVvZGlzLm9wZW5kZXZpY2UuYWlkbC5PcGVuRGV2aWNlSWRlbnRpZmllclNlcnZpY2U"));
            } else if (i10 == 4) {
                parcelObtain.writeInterfaceToken(u0.u("UY29tLnNhbXN1bmcuYW5kcm9pZC5kZXZpY2VpZHNlcnZpY2UuSURldmljZUlkU2VydmljZQ"));
            } else {
                if (i10 != 5) {
                }
                parcelObtain.writeInterfaceToken(u0.u("KY29tLmhleXRhcC5vcGVuaWQuSU9wZW5JRA"));
                parcelObtain.writeString(this.f71370a.getPackageName());
                parcelObtain.writeString(a());
                parcelObtain.writeString(u0.u("IT1VJRA"));
            }
            iBinder.transact(1, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            String unused = o0.f71351k = parcelObtain2.readString();
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
        }
    }

    public static String A(Context context) {
        if (Build.VERSION.SDK_INT >= 29) {
            return "";
        }
        try {
            String strX = X(context);
            if (strX != null && strX.length() >= 5) {
                return strX.substring(3, 5);
            }
            return "";
        } catch (Throwable th) {
            th.printStackTrace();
            return "";
        }
    }

    public static int B(Context context) {
        try {
            return i(context);
        } catch (Throwable th) {
            th.printStackTrace();
            return -1;
        }
    }

    static String[] C() {
        return new String[]{"", ""};
    }

    public static int D(Context context) {
        try {
            return g(context);
        } catch (Throwable th) {
            th.printStackTrace();
            return -1;
        }
    }

    public static long E() {
        long j10 = f71364x;
        if (j10 != 0) {
            return j10;
        }
        try {
            StatFs statFs = new StatFs(Environment.getRootDirectory().getAbsolutePath());
            StatFs statFs2 = new StatFs(Environment.getExternalStorageDirectory().getAbsolutePath());
            f71364x = ((statFs.getBlockCountLong() * statFs.getBlockSizeLong()) / 1048576) + ((statFs2.getBlockCountLong() * statFs2.getBlockSizeLong()) / 1048576);
        } catch (Throwable unused) {
        }
        return f71364x;
    }

    public static String F() {
        if (!TextUtils.isEmpty(f71366z)) {
            return f71366z;
        }
        String property = System.getProperty("os.arch");
        f71366z = property;
        return property;
    }

    public static String G(Context context) {
        try {
            return e(context);
        } catch (Throwable th) {
            th.printStackTrace();
            return "";
        }
    }

    private static String H() {
        try {
            ArrayList list = Collections.list(NetworkInterface.getNetworkInterfaces());
            int size = list.size();
            int i10 = 0;
            while (i10 < size) {
                Object obj = list.get(i10);
                i10++;
                NetworkInterface networkInterface = (NetworkInterface) obj;
                if (networkInterface.getName().equalsIgnoreCase("wlan0")) {
                    byte[] hardwareAddress = networkInterface.getHardwareAddress();
                    if (hardwareAddress == null) {
                        return "";
                    }
                    StringBuilder sb2 = new StringBuilder();
                    for (byte b10 : hardwareAddress) {
                        String upperCase = Integer.toHexString(b10 & 255).toUpperCase();
                        if (upperCase.length() == 1) {
                            sb2.append("0");
                        }
                        sb2.append(upperCase);
                        sb2.append(":");
                    }
                    if (sb2.length() > 0) {
                        sb2.deleteCharAt(sb2.length() - 1);
                    }
                    return sb2.toString();
                }
            }
            return "";
        } catch (Exception unused) {
            return "";
        }
    }

    public static String I(Context context) {
        if (f71352l) {
            return "";
        }
        if (!TextUtils.isEmpty(f71351k)) {
            return f71351k;
        }
        if (Looper.getMainLooper() != Looper.myLooper()) {
            return c(context);
        }
        i1.n().submit(new b(context));
        return f71351k;
    }

    public static String J(Context context) {
        String str;
        try {
            str = f71341a;
        } catch (Throwable unused) {
        }
        if (str != null && !"".equals(str)) {
            return f71341a;
        }
        if (y(context, u0.u("WYW5kcm9pZC5wZXJtaXNzaW9uLldSSVRFX1NFVFRJTkdT"))) {
            f71341a = Settings.System.getString(context.getContentResolver(), "mqBRboGZkQPcAkyk");
        }
        String str2 = f71341a;
        if (str2 != null && !"".equals(str2)) {
            return f71341a;
        }
        try {
            f71341a = b0(context);
        } catch (Throwable unused2) {
        }
        String str3 = f71341a;
        return str3 == null ? "" : str3;
    }

    public static String K(Context context) {
        if (Build.VERSION.SDK_INT >= 29) {
            return "";
        }
        if (!TextUtils.isEmpty(f71354n)) {
            return f71354n;
        }
        if (!y(context, u0.u("WYW5kcm9pZC5wZXJtaXNzaW9uLlJFQURfUEhPTkVfU1RBVEU="))) {
            return "";
        }
        try {
            return (String) u0.h(Build.class, "MZ2V0U2VyaWFs", new Class[0]).invoke(Build.class, null);
        } catch (Throwable unused) {
            String str = f71354n;
            return str == null ? "" : str;
        }
    }

    public static String L(Context context) {
        if (!TextUtils.isEmpty(f71353m)) {
            return f71353m;
        }
        try {
            String string = Settings.Secure.getString(context.getContentResolver(), u0.u(new String(e1.c(13))));
            f71353m = string;
            return string == null ? "" : string;
        } catch (Throwable unused) {
            return f71353m;
        }
    }

    static String M(Context context) {
        WifiManager wifiManager;
        if (context == null) {
            return "";
        }
        try {
            return (y(context, u0.u("WYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19XSUZJX1NUQVRF")) && (wifiManager = (WifiManager) context.getSystemService("wifi")) != null && wifiManager.isWifiEnabled()) ? wifiManager.getConnectionInfo().getBSSID() : "";
        } catch (Throwable unused) {
            return "";
        }
    }

    static String N(Context context) {
        StringBuilder sb2 = new StringBuilder();
        if (context != null) {
            if (y(context, u0.u("WYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19XSUZJX1NUQVRF"))) {
                WifiManager wifiManager = (WifiManager) context.getSystemService("wifi");
                if (wifiManager == null) {
                    return "";
                }
                if (wifiManager.isWifiEnabled()) {
                    List<ScanResult> scanResults = wifiManager.getScanResults();
                    if (scanResults != null && scanResults.size() != 0) {
                        t(scanResults);
                        boolean z10 = true;
                        for (int i10 = 0; i10 < scanResults.size() && i10 < 7; i10++) {
                            ScanResult scanResult = scanResults.get(i10);
                            if (z10) {
                                z10 = false;
                            } else {
                                sb2.append(";");
                            }
                            sb2.append(scanResult.BSSID);
                        }
                    }
                    return sb2.toString();
                }
                return sb2.toString();
            }
        }
        return sb2.toString();
    }

    public static String O(Context context) {
        String str;
        try {
            str = f71355o;
        } catch (Throwable unused) {
        }
        if (str != null && !"".equals(str)) {
            return f71355o;
        }
        if (!y(context, u0.u("WYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19XSUZJX1NUQVRF"))) {
            return f71355o;
        }
        WifiManager wifiManager = (WifiManager) context.getSystemService("wifi");
        if (wifiManager == null) {
            return "";
        }
        f71355o = wifiManager.getConnectionInfo().getMacAddress();
        if (u0.u("YMDI6MDA6MDA6MDA6MDA6MDA").equals(f71355o) || u0.u("YMDA6MDA6MDA6MDA6MDA6MDA").equals(f71355o)) {
            f71355o = H();
        }
        return f71355o;
    }

    static String P(Context context) {
        try {
            TelephonyManager telephonyManagerJ = j(context);
            if (telephonyManagerJ == null) {
                return "";
            }
            String networkOperator = telephonyManagerJ.getNetworkOperator();
            if (!TextUtils.isEmpty(networkOperator) && networkOperator.length() >= 3) {
                return networkOperator.substring(3);
            }
        } catch (Throwable unused) {
        }
        return "";
    }

    public static int Q(Context context) {
        try {
            return i(context);
        } catch (Throwable unused) {
            return -1;
        }
    }

    public static int R(Context context) {
        try {
            return g(context);
        } catch (Throwable unused) {
            return -1;
        }
    }

    static String S(Context context) {
        String str;
        StringBuilder sb2;
        try {
            str = f71356p;
        } catch (Throwable unused) {
        }
        if (str != null && !"".equals(str)) {
            return f71356p;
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
        f71356p = sb2.toString();
        return f71356p;
    }

    public static String T(Context context) {
        ConnectivityManager connectivityManagerH;
        NetworkInfo activeNetworkInfo;
        try {
            return (!y(context, u0.u("AYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19ORVRXT1JLX1NUQVRF")) || (connectivityManagerH = h(context)) == null || (activeNetworkInfo = connectivityManagerH.getActiveNetworkInfo()) == null) ? "" : activeNetworkInfo.getTypeName();
        } catch (Throwable unused) {
            return "";
        }
    }

    public static String U(Context context) {
        try {
            String strV = V(context);
            try {
                if (TextUtils.isEmpty(strV)) {
                    strV = p(context);
                }
                if (TextUtils.isEmpty(strV)) {
                    strV = J(context);
                }
                if (TextUtils.isEmpty(strV)) {
                    strV = I(context);
                }
                if (TextUtils.isEmpty(strV)) {
                    strV = L(context);
                }
                return TextUtils.isEmpty(strV) ? d(context) : strV;
            } catch (Throwable unused) {
                return strV;
            }
        } catch (Throwable unused2) {
            return "";
        }
    }

    public static String V(Context context) {
        if (Build.VERSION.SDK_INT >= 29) {
            return "";
        }
        String str = f71357q;
        if (str != null && !"".equals(str)) {
            return f71357q;
        }
        if (!y(context, u0.u("WYW5kcm9pZC5wZXJtaXNzaW9uLlJFQURfUEhPTkVfU1RBVEU="))) {
            return f71357q;
        }
        TelephonyManager telephonyManagerJ = j(context);
        if (telephonyManagerJ == null) {
            return "";
        }
        u0.h(telephonyManagerJ.getClass(), "QZ2V0RGV2aWNlSWQ", new Class[0]);
        Method methodH = u0.h(telephonyManagerJ.getClass(), "QZ2V0SW1laQ==", new Class[0]);
        if (methodH != null) {
            f71357q = (String) methodH.invoke(telephonyManagerJ, null);
        }
        if (f71357q == null) {
            f71357q = "";
        }
        return f71357q;
    }

    public static String W(Context context) {
        String str;
        if (Build.VERSION.SDK_INT >= 29) {
            return "";
        }
        try {
            str = f71358r;
        } catch (Throwable unused) {
        }
        if (str != null && !"".equals(str)) {
            return f71358r;
        }
        if (!y(context, u0.u("WYW5kcm9pZC5wZXJtaXNzaW9uLlJFQURfUEhPTkVfU1RBVEU="))) {
            return f71358r;
        }
        TelephonyManager telephonyManagerJ = j(context);
        if (telephonyManagerJ == null) {
            return "";
        }
        Method methodH = u0.h(telephonyManagerJ.getClass(), "QZ2V0TWVpZA==", new Class[0]);
        if (methodH != null) {
            f71358r = (String) methodH.invoke(telephonyManagerJ, null);
        }
        if (f71358r == null) {
            f71358r = "";
        }
        return f71358r;
    }

    public static String X(Context context) {
        try {
            return e(context);
        } catch (Throwable unused) {
            return "";
        }
    }

    public static int Y(Context context) {
        int i10 = f71365y;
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
        f71365y = i11;
        return i11;
    }

    static String Z(Context context) {
        try {
            return f(context);
        } catch (Throwable unused) {
            return "";
        }
    }

    private static String a(Context context) {
        try {
            Class<?> cls = Class.forName(u0.u("WY29tLmFuZHJvaWQuaWQuaW1wbC5JZFByb3ZpZGVySW1wbA"));
            Object objInvoke = cls.getMethod(u0.u("MZ2V0T0FJRA"), Context.class).invoke(cls.newInstance(), context);
            if (objInvoke != null) {
                String str = (String) objInvoke;
                f71351k = str;
                return str;
            }
        } catch (Throwable th) {
            f1.e(th, "oa", "xm");
            f71352l = true;
        }
        return f71351k;
    }

    private static String b(Context context) {
        try {
            Cursor cursorQuery = context.getContentResolver().query(Uri.parse(u0.u("QY29udGVudDovL2NvbS52aXZvLnZtcy5JZFByb3ZpZGVyL0lkZW50aWZpZXJJZC9PQUlE")), null, null, null, null);
            if (cursorQuery != null) {
                while (cursorQuery.moveToNext()) {
                    int columnCount = cursorQuery.getColumnCount();
                    int i10 = 0;
                    while (true) {
                        if (i10 >= columnCount) {
                            break;
                        }
                        if (u0.u("IdmFsdWU").equals(cursorQuery.getColumnName(i10))) {
                            f71351k = cursorQuery.getString(i10);
                            break;
                        }
                        i10++;
                    }
                }
            }
        } catch (Throwable th) {
            f71352l = true;
            f1.e(th, "oa", "vivo");
        }
        return f71351k;
    }

    private static String b0(Context context) {
        FileInputStream fileInputStream = null;
        try {
            if (u0.m(context, "android.permission.READ_EXTERNAL_STORAGE") && "mounted".equals(Environment.getExternalStorageState())) {
                File file = new File(Environment.getExternalStorageDirectory().getAbsolutePath() + "/.UTSystemConfig/Global/Alvin2.xml");
                XmlPullParser xmlPullParserNewPullParser = Xml.newPullParser();
                FileInputStream fileInputStream2 = new FileInputStream(file);
                try {
                    xmlPullParserNewPullParser.setInput(fileInputStream2, "utf-8");
                    boolean z10 = false;
                    for (int eventType = xmlPullParserNewPullParser.getEventType(); 1 != eventType; eventType = xmlPullParserNewPullParser.next()) {
                        if (eventType != 2) {
                            if (eventType == 3) {
                                z10 = false;
                            } else if (eventType == 4 && z10) {
                                String text = xmlPullParserNewPullParser.getText();
                                try {
                                    fileInputStream2.close();
                                } catch (Throwable unused) {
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
                    fileInputStream = fileInputStream2;
                } catch (Throwable unused2) {
                    fileInputStream = fileInputStream2;
                    if (fileInputStream == null) {
                        return "";
                    }
                }
            }
            if (fileInputStream == null) {
                return "";
            }
        } catch (Throwable unused3) {
        }
        try {
            fileInputStream.close();
            return "";
        } catch (Throwable unused4) {
            return "";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String c(Context context) {
        String strU = u0.u("IeGlhb21p");
        String str = Build.MANUFACTURER;
        if (strU.equalsIgnoreCase(str)) {
            return a(context);
        }
        if (u0.u("Idml2bw").equalsIgnoreCase(str)) {
            return b(context);
        }
        if (u0.u("IaHVhd2Vp").equalsIgnoreCase(str)) {
            return q(context, 2);
        }
        if (u0.u("Mc2Ftc3VuZw").equalsIgnoreCase(str)) {
            return q(context, 4);
        }
        if (u0.u("IT1BQTw").equalsIgnoreCase(str) || u0.u("MT25lUGx1cw").equalsIgnoreCase(str)) {
            return q(context, 5);
        }
        f71352l = true;
        return f71351k;
    }

    private static String d(Context context) {
        if (!TextUtils.isEmpty(f71363w)) {
            return f71363w;
        }
        try {
            String strO = k1.o(context, "open_common", "a1", "");
            if (TextUtils.isEmpty(strO)) {
                f71363w = "amap" + UUID.randomUUID().toString().replace("_", "").toLowerCase();
                SharedPreferences.Editor editorB = k1.b(context, "open_common");
                k1.i(editorB, "a1", u0.r(f71363w));
                k1.e(editorB);
            } else {
                f71363w = u0.u(strO);
            }
            return f71363w;
        } catch (Throwable unused) {
            return f71363w;
        }
    }

    private static String e(Context context) throws IllegalAccessException, InvocationTargetException {
        if (Build.VERSION.SDK_INT >= 29) {
            return "";
        }
        String str = A;
        if (str != null && !"".equals(str)) {
            return A;
        }
        if (!y(context, u0.u("WYW5kcm9pZC5wZXJtaXNzaW9uLlJFQURfUEhPTkVfU1RBVEU="))) {
            return A;
        }
        TelephonyManager telephonyManagerJ = j(context);
        if (telephonyManagerJ == null) {
            return "";
        }
        Method methodH = u0.h(telephonyManagerJ.getClass(), "UZ2V0U3Vic2NyaWJlcklk", new Class[0]);
        if (methodH != null) {
            A = (String) methodH.invoke(telephonyManagerJ, null);
        }
        if (A == null) {
            A = "";
        }
        return A;
    }

    private static String f(Context context) {
        if (!y(context, u0.u("WYW5kcm9pZC5wZXJtaXNzaW9uLlJFQURfUEhPTkVfU1RBVEU="))) {
            return null;
        }
        TelephonyManager telephonyManagerJ = j(context);
        if (telephonyManagerJ == null) {
            return "";
        }
        String simOperatorName = telephonyManagerJ.getSimOperatorName();
        return TextUtils.isEmpty(simOperatorName) ? telephonyManagerJ.getNetworkOperatorName() : simOperatorName;
    }

    private static int g(Context context) {
        ConnectivityManager connectivityManager;
        NetworkInfo activeNetworkInfo;
        if (context == null || !y(context, u0.u("AYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19ORVRXT1JLX1NUQVRF")) || (connectivityManager = (ConnectivityManager) context.getSystemService("connectivity")) == null || (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) == null) {
            return -1;
        }
        return activeNetworkInfo.getType();
    }

    private static ConnectivityManager h(Context context) {
        return (ConnectivityManager) context.getSystemService("connectivity");
    }

    private static int i(Context context) {
        TelephonyManager telephonyManagerJ;
        if (y(context, u0.u("WYW5kcm9pZC5wZXJtaXNzaW9uLlJFQURfUEhPTkVfU1RBVEU=")) && (telephonyManagerJ = j(context)) != null) {
            return telephonyManagerJ.getNetworkType();
        }
        return -1;
    }

    private static TelephonyManager j(Context context) {
        return (TelephonyManager) context.getSystemService("phone");
    }

    private static String k(Context context) {
        String strL;
        if (!f71343c) {
            return "";
        }
        try {
            strL = l(context);
        } catch (Throwable unused) {
            strL = null;
        }
        if (TextUtils.isEmpty(strL)) {
            f71343c = false;
            return "";
        }
        try {
            byte[] bytes = u0.u("MAAAAAAAAAAAAAAAAAAAAAA").getBytes("UTF-8");
            return new String(p0.e(u0.u("HYW1hcGFkaXVhbWFwYWRpdWFtYXBhZGl1YW1hcGFkaXU").getBytes("UTF-8"), p0.g(strL), bytes), "UTF-8");
        } catch (Throwable unused2) {
            f71343c = false;
            return "";
        }
    }

    private static String l(Context context) {
        String strM;
        try {
            strM = m(context);
        } catch (Throwable unused) {
            strM = "";
        }
        return !TextUtils.isEmpty(strM) ? strM : context == null ? "" : context.getSharedPreferences(u0.u("SU2hhcmVkUHJlZmVyZW5jZUFkaXU"), 0).getString(s0.a(u0.u("RYW1hcF9kZXZpY2VfYWRpdQ")), "");
    }

    private static String m(Context context) {
        RandomAccessFile randomAccessFile;
        byte[] bArr;
        ByteArrayOutputStream byteArrayOutputStream;
        String[] strArrSplit;
        String strA = s0.a(u0.u("LYW1hcF9kZXZpY2VfYWRpdQ"));
        String strN = n(context);
        if (TextUtils.isEmpty(strN)) {
            return "";
        }
        StringBuilder sbA = ob.a(strN);
        sbA.append(File.separator);
        sbA.append(u0.u("KYmFja3Vwcw"));
        File file = new File(sbA.toString(), u0.u("MLmFkaXU"));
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
                    v(byteArrayOutputStream2);
                }
                v(randomAccessFile);
            }
            String str = new String(byteArrayOutputStream.toByteArray(), "UTF-8");
            if (!TextUtils.isEmpty(str) && str.contains(u0.u("SIw")) && (strArrSplit = str.split(u0.u("SIw"))) != null && strArrSplit.length == 2 && TextUtils.equals(strA, strArrSplit[0])) {
                String str2 = strArrSplit[1];
                v(byteArrayOutputStream);
                v(randomAccessFile);
                return str2;
            }
            v(byteArrayOutputStream);
            v(randomAccessFile);
        }
        return "";
    }

    private static String n(Context context) {
        try {
            StorageManager storageManager = (StorageManager) context.getSystemService("storage");
            Class<?> cls = Class.forName(u0.u("SYW5kcm9pZC5vcy5zdG9yYWdlLlN0b3JhZ2VWb2x1bWU"));
            Method method = storageManager.getClass().getMethod(u0.u("MZ2V0Vm9sdW1lTGlzdA"), null);
            Method method2 = cls.getMethod(u0.u("FZ2V0UGF0aA"), null);
            Method method3 = cls.getMethod(u0.u("DaXNSZW1vdmFibGU"), null);
            Object objInvoke = method.invoke(storageManager, null);
            int length = Array.getLength(objInvoke);
            for (int i10 = 0; i10 < length; i10++) {
                Object obj = Array.get(objInvoke, i10);
                String str = (String) method2.invoke(obj, null);
                if (!((Boolean) method3.invoke(obj, null)).booleanValue()) {
                    return str;
                }
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    public static String o() {
        return f71347g;
    }

    public static String p(Context context) {
        if (!TextUtils.isEmpty(f71342b)) {
            return f71342b;
        }
        if (context == null) {
            return "";
        }
        String strK = k(context);
        f71342b = strK;
        if (!TextUtils.isEmpty(strK)) {
            return f71342b;
        }
        if (f71349i == null || f71350j) {
            return "";
        }
        f71350j = true;
        i1.n().submit(new a(context));
        return "";
    }

    private static String q(Context context, int i10) {
        try {
            Intent intent = new Intent();
            if (i10 == 2) {
                intent.setAction(u0.u("WY29tLnVvZGlzLm9wZW5kZXZpY2UuT1BFTklEU19TRVJWSUNF"));
                intent.setPackage(u0.u("UY29tLmh1YXdlaS5od2lk"));
            } else if (i10 == 4) {
                intent.setClassName(u0.u("WY29tLnNhbXN1bmcuYW5kcm9pZC5kZXZpY2VpZHNlcnZpY2U"), u0.u("QY29tLnNhbXN1bmcuYW5kcm9pZC5kZXZpY2VpZHNlcnZpY2UuRGV2aWNlSWRTZXJ2aWNl"));
            } else {
                if (i10 != 5) {
                    f71352l = true;
                    return f71351k;
                }
                intent.setClassName(u0.u("YY29tLmhleXRhcC5vcGVuaWQ"), u0.u("SY29tLmhleXRhcC5vcGVuaWQuSWRlbnRpZnlTZXJ2aWNl"));
                intent.setAction(u0.u("EYWN0aW9uLmNvbS5oZXl0YXAub3BlbmlkLk9QRU5fSURfU0VSVklDRQ"));
            }
            d dVar = new d(context, i10);
            if (context.bindService(intent, dVar, 1)) {
                int i11 = 0;
                while (i11 < 100 && TextUtils.isEmpty(f71351k)) {
                    i11++;
                    Thread.sleep(15L);
                }
                context.unbindService(dVar);
            }
            return f71351k;
        } catch (Throwable th) {
            f1.e(th, "oa", String.valueOf(i10));
            f71352l = true;
            return f71351k;
        }
    }

    public static String r(Context context, String str) {
        if (Build.VERSION.SDK_INT >= 29) {
            return "";
        }
        try {
            if (!TextUtils.isEmpty(f71361u)) {
                return f71361u;
            }
            TelephonyManager telephonyManagerJ = j(context);
            if (f71360t == -1) {
                Method methodH = u0.h(TelephonyManager.class, "UZ2V0UGhvbmVDb3VudA=", new Class[0]);
                if (methodH != null) {
                    try {
                        f71360t = ((Integer) methodH.invoke(telephonyManagerJ, null)).intValue();
                    } catch (Throwable unused) {
                        f71360t = 0;
                    }
                } else {
                    f71360t = 0;
                }
            }
            Method methodH2 = u0.h(TelephonyManager.class, "MZ2V0SW1laQ=", Integer.TYPE);
            if (methodH2 == null) {
                f71360t = 0;
                return "";
            }
            StringBuilder sb2 = new StringBuilder();
            for (int i10 = 0; i10 < f71360t; i10++) {
                try {
                    sb2.append((String) methodH2.invoke(telephonyManagerJ, Integer.valueOf(i10)));
                    sb2.append(str);
                } catch (Throwable unused2) {
                }
            }
            String string = sb2.toString();
            if (string.length() == 0) {
                f71360t = 0;
                return "";
            }
            String strSubstring = string.substring(0, string.length() - 1);
            f71361u = strSubstring;
            return strSubstring;
        } catch (Throwable unused3) {
            return "";
        }
    }

    private static List<ScanResult> t(List<ScanResult> list) {
        int size = list.size();
        for (int i10 = 0; i10 < size - 1; i10++) {
            for (int i11 = 1; i11 < size - i10; i11++) {
                int i12 = i11 - 1;
                if (list.get(i12).level > list.get(i11).level) {
                    ScanResult scanResult = list.get(i12);
                    list.set(i12, list.get(i11));
                    list.set(i11, scanResult);
                }
            }
        }
        return list;
    }

    public static void u(c cVar) {
        if (f71349i == null) {
            f71349i = cVar;
        }
    }

    private static void v(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Throwable unused) {
            }
        }
    }

    public static String w() {
        try {
            if (!TextUtils.isEmpty(f71345e)) {
                return f71345e;
            }
            c cVar = f71349i;
            return cVar == null ? "" : cVar.a();
        } catch (Throwable unused) {
            return "";
        }
    }

    public static String x(Context context) {
        try {
            return f(context);
        } catch (Throwable th) {
            th.printStackTrace();
            return "";
        }
    }

    private static boolean y(Context context, String str) {
        return context != null && context.checkCallingOrSelfPermission(str) == 0;
    }

    public static c z() {
        return f71349i;
    }
}