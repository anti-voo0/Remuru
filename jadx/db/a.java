package db;

import android.annotation.SuppressLint;
import android.content.Context;
import android.media.MediaDrm;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.Environment;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import androidx.camera.core.k;
import com.sand.Utils.j;
import com.sand.oaid.tool.OAIDException;
import fb.b;
import fb.e;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Random;
import java.util.UUID;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements eb.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static LinkedList<InterfaceC1048a> f96503a = new LinkedList<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static String f96504b = "";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static String f96505c = "";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static String f96506d = "";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static String f96507e = "";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static String f96508f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static String f96509g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static a f96510h;

    /* JADX INFO: renamed from: db.a$a, reason: collision with other inner class name */
    public interface InterfaceC1048a {
        void a();
    }

    private a() {
    }

    public static String A() {
        String strQ = q();
        if (TextUtils.isEmpty(strQ)) {
            strQ = m();
        }
        if (TextUtils.isEmpty(strQ)) {
            strQ = p();
        }
        if (!TextUtils.isEmpty(strQ)) {
            return strQ;
        }
        String string = UUID.randomUUID().toString();
        b.b("Generate uuid by random: " + string);
        l(string);
        n(string);
        i(string);
        return string;
    }

    public static String B() {
        WifiInfo connectionInfo;
        if (!com.sand.Utils.b.o(f96509g)) {
            return f96509g;
        }
        try {
            connectionInfo = ((WifiManager) com.sand.Utils.a.b.getSystemService("wifi")).getConnectionInfo();
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        String macAddress = connectionInfo != null ? connectionInfo.getMacAddress() : "";
        if (com.sand.Utils.b.o(macAddress) || macAddress.equals("02:00:00:00:00:00")) {
            String strF = (String) com.sand.Utils.a.i("MacAddress", "");
            if (com.sand.Utils.b.o(strF)) {
                strF = F();
                com.sand.Utils.a.x("MacAddress", strF);
            }
            macAddress = strF;
        }
        f96509g = macAddress;
        return macAddress;
    }

    public static String C() {
        return f96505c;
    }

    public static String D() {
        return o(f96505c, "MD5");
    }

    public static String E() {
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

    public static String F() {
        StringBuilder sb2 = new StringBuilder();
        try {
            String[] strArr = {"0", "1", "2", "3", "4", "5", "6", "7", "8", "9", "A", "B", "C", "D", "E", "F"};
            Random random = new Random();
            for (int i10 = 0; i10 < 12; i10++) {
                int iNextInt = random.nextInt(11);
                if (i10 > 0 && i10 % 2 == 0) {
                    sb2.append(":");
                }
                sb2.append(strArr[iNextInt]);
            }
        } catch (Exception e10) {
            e10.getMessage();
        }
        return sb2.toString();
    }

    public static String G() {
        String str = (String) com.sand.Utils.a.o("UDID", "");
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        String strO = o(v() + z(), "MD5");
        com.sand.Utils.a.z("UDID", strO);
        return strO;
    }

    public static String H() {
        if (Build.VERSION.SDK_INT >= 29) {
            b.b("IMEI/MEID not allowed on Android 10+");
            return "";
        }
        if (com.sand.Utils.a.b.checkSelfPermission("android.permission.READ_PHONE_STATE") == 0) {
            return k();
        }
        b.b("android.permission.READ_PHONE_STATE not granted");
        return "";
    }

    public static String I() {
        return f96506d;
    }

    public static String J() {
        return o(f96506d, "MD5");
    }

    public static String K() {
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
            b.b(e10);
            return "";
        } catch (Exception e11) {
            b.b(e11);
            return "";
        }
    }

    public static void L() {
        M(false);
    }

    public static void M(boolean z10) {
        a aVar = f96510h;
        if (aVar == null) {
            a aVar2 = new a();
            f96510h = aVar2;
            h(aVar2);
        } else if (z10) {
            h(aVar);
        }
    }

    public static void N(InterfaceC1048a interfaceC1048a) {
        if (f96503a.contains(interfaceC1048a)) {
            f96503a.remove(interfaceC1048a);
        }
    }

    public static boolean O() {
        return fb.a.c(com.sand.Utils.a.b).a();
    }

    private static File g() {
        Context context;
        if (Build.VERSION.SDK_INT < 30 && (context = com.sand.Utils.a.b) != null && context.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") == 0 && "mounted".equals(Environment.getExternalStorageState())) {
            return new File(Environment.getExternalStorageDirectory(), "Android/.GUID_uuid");
        }
        return null;
    }

    private static void h(eb.a aVar) {
        eb.b bVarC = fb.a.c(com.sand.Utils.a.b);
        if (bVarC != null) {
            bVarC.b(aVar);
        }
    }

    private static void i(String str) {
        File fileG = g();
        if (fileG == null) {
            b.b("UUID file in external storage is null");
            return;
        }
        try {
            BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(fileG));
            try {
                if (!fileG.exists()) {
                    fileG.createNewFile();
                }
                bufferedWriter.write(str);
                bufferedWriter.flush();
                b.b("Save uuid to external storage: " + str);
                bufferedWriter.close();
            } finally {
            }
        } catch (Exception e10) {
            b.b(e10);
        }
    }

    public static void j(InterfaceC1048a interfaceC1048a) {
        if (f96503a.contains(interfaceC1048a)) {
            return;
        }
        f96503a.add(interfaceC1048a);
    }

    @SuppressLint({"HardwareIds", "MissingPermission"})
    private static String k() {
        try {
            TelephonyManager telephonyManager = (TelephonyManager) com.sand.Utils.a.b.getSystemService("phone");
            String imei = telephonyManager.getImei();
            return TextUtils.isEmpty(imei) ? telephonyManager.getMeid() : imei;
        } catch (Error e10) {
            b.b(e10);
            return "";
        } catch (Exception e11) {
            b.b(e11);
            return "";
        }
    }

    private static void l(String str) {
        com.sand.Utils.a.b.getSharedPreferences("GUID", 0).edit().putString("uuid", str).apply();
        b.b("Save uuid to shared preferences: " + str);
    }

    private static String m() {
        File fileG = g();
        String line = "";
        if (fileG != null) {
            try {
                BufferedReader bufferedReader = new BufferedReader(new FileReader(fileG));
                try {
                    line = bufferedReader.readLine();
                    bufferedReader.close();
                } finally {
                }
            } catch (Exception e10) {
                b.b(e10);
            }
        }
        b.b("Get uuid from external storage: " + line);
        return line;
    }

    private static void n(String str) {
        if (!Settings.System.canWrite(com.sand.Utils.a.b)) {
            b.b("android.permission.WRITE_SETTINGS not granted");
            return;
        }
        try {
            Settings.System.putString(com.sand.Utils.a.d, "GUID_uuid", str);
            b.b("Save uuid to system settings: " + str);
        } catch (Exception e10) {
            b.b(e10);
        }
    }

    public static String o(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            byte[] bArrDigest = MessageDigest.getInstance(str2).digest(str.getBytes());
            StringBuilder sb2 = new StringBuilder();
            for (byte b10 : bArrDigest) {
                sb2.append(String.format("%02x", Byte.valueOf(b10)));
            }
            return sb2.toString();
        } catch (Exception e10) {
            b.b(e10);
            return "";
        }
    }

    private static String p() {
        String string = com.sand.Utils.a.b.getSharedPreferences("GUID", 0).getString("uuid", "");
        b.b("Get uuid from shared preferences: " + string);
        return string;
    }

    private static String q() {
        String string = Settings.System.getString(com.sand.Utils.a.d, "GUID_uuid");
        b.b("Get uuid from system settings: " + string);
        return string;
    }

    private static void r() {
        Iterator<InterfaceC1048a> it = f96503a.iterator();
        while (it.hasNext()) {
            try {
                it.next().a();
            } catch (Exception e10) {
                j.n(e10, "DeviceID.onCallback");
            }
        }
    }

    public static String s() {
        return f96507e;
    }

    public static String t() {
        return o(f96507e, "MD5");
    }

    @SuppressLint({"HardwareIds"})
    public static String u() {
        try {
            String string = Settings.Secure.getString(com.sand.Utils.a.d, "android_id");
            return string == null ? "" : string;
        } catch (Exception e10) {
            b.b(e10);
            return "";
        }
    }

    public static String v() {
        String strSubstring = "";
        try {
            String strU = u();
            try {
                if ("9774d56d682e549c".equals(strU) || "0000000000000000".equals(strU)) {
                    strU = "";
                }
                if (!com.sand.Utils.b.o(strU)) {
                    return strU;
                }
                String str = (String) com.sand.Utils.a.o("AndroidID", "");
                try {
                    if (!com.sand.Utils.b.o(str)) {
                        return str;
                    }
                    strSubstring = UUID.randomUUID().toString().replace("-", "").substring(0, 16);
                    com.sand.Utils.a.z("AndroidID", strSubstring);
                    return strSubstring;
                } catch (Exception e10) {
                    e = e10;
                    strSubstring = str;
                }
            } catch (Exception e11) {
                e = e11;
                strSubstring = strU;
            }
        } catch (Exception e12) {
            e = e12;
        }
        b.b(e);
        return strSubstring;
    }

    public static String w() {
        return f96504b;
    }

    public static String x() {
        return o(f96504b, "MD5");
    }

    public static String y() {
        return o(f96504b, "SHA-1");
    }

    public static String z() {
        if (!com.sand.Utils.b.o(f96508f)) {
            return f96508f;
        }
        String strH = H();
        if (com.sand.Utils.b.o(strH)) {
            strH = (String) com.sand.Utils.a.o("DeviceID", "");
            if (com.sand.Utils.b.o(strH)) {
                strH = f96505c;
                if (com.sand.Utils.b.o(strH)) {
                    strH = UUID.randomUUID().toString();
                }
                com.sand.Utils.a.z("DeviceID", strH);
            }
        }
        f96508f = strH;
        return strH;
    }

    @Override // eb.a
    public void a(String str) {
        if (!e.a(str)) {
            b(new OAIDException("OAID is empty or zero"));
            return;
        }
        f96504b = str;
        f96505c = str;
        b.b("Client id is OAID/AAID: " + f96504b);
    }

    @Override // eb.a
    public void b(Exception exc) {
        String strK = K();
        if (!TextUtils.isEmpty(strK)) {
            f96504b = strK;
            b.b("Client id is WidevineID: " + f96504b);
            return;
        }
        String strU = u();
        if (TextUtils.isEmpty(strU)) {
            f96504b = A();
            b.b("Client id is GUID: " + f96504b);
            return;
        }
        f96504b = strU;
        b.b("Client id is AndroidID: " + f96504b);
    }

    @Override // eb.a
    public void c(String str) {
        f96507e = k.a(str, "");
        b.b("AAID: " + f96507e);
        r();
    }

    @Override // eb.a
    public void d(Exception exc) {
        StringBuilder sb2 = new StringBuilder("onVAIDGetError: ");
        sb2.append(exc != null ? exc.getMessage() : "");
        b.b(sb2.toString());
    }

    @Override // eb.a
    public void e(String str) {
        f96506d = k.a(str, "");
        b.b("VAID: " + f96506d);
    }

    @Override // eb.a
    public void f(Exception exc) {
        r();
        StringBuilder sb2 = new StringBuilder("onAAIDGetError: ");
        sb2.append(exc != null ? exc.getMessage() : "");
        b.b(sb2.toString());
    }
}