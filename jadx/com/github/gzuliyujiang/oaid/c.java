package com.github.gzuliyujiang.oaid;

import android.annotation.SuppressLint;
import android.app.Application;
import android.content.Context;
import android.media.MediaDrm;
import android.os.Build;
import android.os.Environment;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.github.gzuliyujiang.oaid.impl.l;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.UUID;

/* JADX INFO: compiled from: DeviceID.java */
/* JADX INFO: loaded from: classes3.dex */
public final class c implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Application f77156a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f77157b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f77158c;

    /* JADX INFO: compiled from: DeviceID.java */
    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final c f77159a = new c();

        private b() {
        }
    }

    private c() {
    }

    public static String c(String str, String algorithm) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            byte[] bArrDigest = MessageDigest.getInstance(algorithm).digest(str.getBytes());
            StringBuilder sb2 = new StringBuilder();
            for (byte b10 : bArrDigest) {
                sb2.append(String.format("%02x", Byte.valueOf(b10)));
            }
            return sb2.toString();
        } catch (Exception e10) {
            g.b(e10);
            return "";
        }
    }

    @SuppressLint({"HardwareIds"})
    public static String d(Context context) {
        String string;
        return (context == null || (string = Settings.Secure.getString(context.getContentResolver(), "android_id")) == null || "9774d56d682e549c".equals(string)) ? "" : string;
    }

    public static String e() {
        String str = b.f77159a.f77157b;
        return str == null ? "" : str;
    }

    public static String f() {
        return c(e(), "MD5");
    }

    public static String g() {
        return c(e(), "SHA-1");
    }

    public static String h(Context context) {
        String strQ = q(context);
        if (TextUtils.isEmpty(strQ)) {
            strQ = o(context);
        }
        if (TextUtils.isEmpty(strQ)) {
            strQ = p(context);
        }
        if (!TextUtils.isEmpty(strQ)) {
            return strQ;
        }
        String string = UUID.randomUUID().toString();
        g.b("Generate uuid by random: " + string);
        u(context, string);
        v(context, string);
        t(context, string);
        return string;
    }

    private static File i(Context context) {
        if (Build.VERSION.SDK_INT < 30 && context != null && context.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") == 0 && "mounted".equals(Environment.getExternalStorageState())) {
            return new File(Environment.getExternalStorageDirectory(), "Android/.GUID_uuid");
        }
        return null;
    }

    @SuppressLint({"HardwareIds", "MissingPermission"})
    private static String j(Context context) {
        if (context == null) {
            return "";
        }
        try {
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            String imei = telephonyManager.getImei();
            return TextUtils.isEmpty(imei) ? telephonyManager.getMeid() : imei;
        } catch (Error e10) {
            g.b(e10);
            return "";
        } catch (Exception e11) {
            g.b(e11);
            return "";
        }
    }

    public static String k() {
        String str = b.f77159a.f77158c;
        return str == null ? "" : str;
    }

    public static void l(Context context, e getter) {
        l.a(context).b(getter);
    }

    public static String m() {
        StringBuilder sb2 = new StringBuilder();
        com.github.gzuliyujiang.oaid.b.a(Build.BOARD, 10, sb2);
        com.github.gzuliyujiang.oaid.b.a(Arrays.deepToString(Build.SUPPORTED_ABIS), 10, sb2);
        com.github.gzuliyujiang.oaid.b.a(Build.DEVICE, 10, sb2);
        com.github.gzuliyujiang.oaid.b.a(Build.DISPLAY, 10, sb2);
        com.github.gzuliyujiang.oaid.b.a(Build.HOST, 10, sb2);
        com.github.gzuliyujiang.oaid.b.a(Build.ID, 10, sb2);
        com.github.gzuliyujiang.oaid.b.a(Build.MANUFACTURER, 10, sb2);
        com.github.gzuliyujiang.oaid.b.a(Build.BRAND, 10, sb2);
        com.github.gzuliyujiang.oaid.b.a(Build.MODEL, 10, sb2);
        com.github.gzuliyujiang.oaid.b.a(Build.PRODUCT, 10, sb2);
        com.github.gzuliyujiang.oaid.b.a(Build.BOOTLOADER, 10, sb2);
        com.github.gzuliyujiang.oaid.b.a(Build.HARDWARE, 10, sb2);
        com.github.gzuliyujiang.oaid.b.a(Build.TAGS, 10, sb2);
        com.github.gzuliyujiang.oaid.b.a(Build.TYPE, 10, sb2);
        sb2.append(Build.USER.length() % 10);
        return sb2.toString();
    }

    public static String n(Context context) {
        if (Build.VERSION.SDK_INT >= 29) {
            g.b("IMEI/MEID not allowed on Android 10+");
            return "";
        }
        if (context == null) {
            return "";
        }
        if (context.checkSelfPermission("android.permission.READ_PHONE_STATE") == 0) {
            return j(context);
        }
        g.b("android.permission.READ_PHONE_STATE not granted");
        return "";
    }

    private static String o(Context context) {
        String line = "";
        if (context == null) {
            return "";
        }
        File fileI = i(context);
        if (fileI != null) {
            try {
                BufferedReader bufferedReader = new BufferedReader(new FileReader(fileI));
                try {
                    line = bufferedReader.readLine();
                    bufferedReader.close();
                } finally {
                }
            } catch (Exception e10) {
                g.b(e10);
            }
        }
        g.b("Get uuid from external storage: " + line);
        return line;
    }

    private static String p(Context context) {
        if (context == null) {
            return "";
        }
        String string = context.getSharedPreferences("GUID", 0).getString("uuid", "");
        g.b("Get uuid from shared preferences: " + string);
        return string;
    }

    private static String q(Context context) {
        if (context == null) {
            return "";
        }
        String string = Settings.System.getString(context.getContentResolver(), "GUID_uuid");
        g.b("Get uuid from system settings: " + string);
        return string;
    }

    public static String r() {
        try {
            byte[] propertyByteArray = new MediaDrm(new UUID(-1301668207276963122L, -6645017420763422227L)).getPropertyByteArray("deviceUniqueId");
            if (propertyByteArray == null) {
                return "";
            }
            StringBuilder sb2 = new StringBuilder();
            for (byte b10 : propertyByteArray) {
                sb2.append(String.format("%02x", Byte.valueOf(b10)));
            }
            return sb2.toString();
        } catch (Error e10) {
            g.b(e10);
            return "";
        } catch (Exception e11) {
            g.b(e11);
            return "";
        }
    }

    public static void s(Application application) {
        if (application == null) {
            return;
        }
        c cVar = b.f77159a;
        cVar.f77156a = application;
        String strN = n(application);
        if (TextUtils.isEmpty(strN)) {
            l(application, cVar);
            return;
        }
        cVar.f77157b = strN;
        g.b("Client id is IMEI/MEID: " + cVar.f77157b);
    }

    private static void t(Context context, String uuid) {
        if (context == null) {
            return;
        }
        File fileI = i(context);
        if (fileI == null) {
            g.b("UUID file in external storage is null");
            return;
        }
        try {
            BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(fileI));
            try {
                if (!fileI.exists()) {
                    fileI.createNewFile();
                }
                bufferedWriter.write(uuid);
                bufferedWriter.flush();
                g.b("Save uuid to external storage: " + uuid);
                bufferedWriter.close();
            } finally {
            }
        } catch (Exception e10) {
            g.b(e10);
        }
    }

    private static void u(Context context, String uuid) {
        if (context == null) {
            return;
        }
        context.getSharedPreferences("GUID", 0).edit().putString("uuid", uuid).apply();
        g.b("Save uuid to shared preferences: " + uuid);
    }

    private static void v(Context context, String uuid) {
        if (context == null) {
            return;
        }
        if (!Settings.System.canWrite(context)) {
            g.b("android.permission.WRITE_SETTINGS not granted");
            return;
        }
        try {
            Settings.System.putString(context.getContentResolver(), "GUID_uuid", uuid);
            g.b("Save uuid to system settings: " + uuid);
        } catch (Exception e10) {
            g.b(e10);
        }
    }

    public static boolean w(Context context) {
        return l.a(context).a();
    }

    @Override // com.github.gzuliyujiang.oaid.e
    public void a(String result) {
        if (TextUtils.isEmpty(result)) {
            b(new OAIDException("OAID is empty"));
            return;
        }
        this.f77157b = result;
        this.f77158c = result;
        g.b("Client id is OAID/AAID: " + this.f77157b);
    }

    @Override // com.github.gzuliyujiang.oaid.e
    public void b(Exception error) {
        String strR = r();
        if (!TextUtils.isEmpty(strR)) {
            this.f77157b = strR;
            g.b("Client id is WidevineID: " + this.f77157b);
            return;
        }
        String strD = d(this.f77156a);
        if (TextUtils.isEmpty(strD)) {
            this.f77157b = h(this.f77156a);
            g.b("Client id is GUID: " + this.f77157b);
            return;
        }
        this.f77157b = strD;
        g.b("Client id is AndroidID: " + this.f77157b);
    }

    c(a aVar) {
    }
}