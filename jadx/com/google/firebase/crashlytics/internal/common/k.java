package com.google.firebase.crashlytics.internal.common;

import android.annotation.SuppressLint;
import android.app.ActivityManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.hardware.SensorManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.Debug;
import android.os.StatFs;
import android.text.TextUtils;
import com.hivemq.client.internal.shaded.io.netty.util.internal.StringUtil;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Scanner;

/* JADX INFO: compiled from: CommonUtils.java */
/* JADX INFO: loaded from: classes5.dex */
public class k {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int f88501m = 1;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int f88502n = 2;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int f88503o = 4;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int f88504p = 8;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int f88505q = 16;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int f88506r = 32;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f88489a = "SHA-1";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f88490b = "goldfish";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f88491c = "ranchu";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f88492d = "sdk";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f88493e = "com.google.firebase.crashlytics";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String f88494f = "com.crashlytics.prefs";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static final String f88496h = "com.google.firebase.crashlytics.mapping_file_id";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static final String f88497i = "com.crashlytics.android.build_id";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    static final String f88498j = "com.google.firebase.crashlytics.build_ids_lib";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    static final String f88499k = "com.google.firebase.crashlytics.build_ids_arch";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    static final String f88500l = "com.google.firebase.crashlytics.build_ids_build_id";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final char[] f88495g = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v0 com.google.firebase.crashlytics.internal.common.k$a, still in use, count: 1, list:
      (r0v0 com.google.firebase.crashlytics.internal.common.k$a) from 0x0084: INVOKE (r5v5 java.util.HashMap), ("x86"), (r0v0 com.google.firebase.crashlytics.internal.common.k$a) INTERFACE call: java.util.Map.put(java.lang.Object, java.lang.Object):java.lang.Object A[MD:(K, V):V (c)] (LINE:133)
    	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:162)
    	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:127)
    	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:99)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:98)
    	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:252)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:180)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: compiled from: CommonUtils.java */
    static final class a {
        X86_32,
        X86_64,
        ARM_UNKNOWN,
        PPC,
        PPC64,
        ARMV6,
        ARMV7,
        UNKNOWN,
        ARMV7S,
        ARM64;

        private static final Map<String, a> matcher;

        static {
            HashMap map = new HashMap(4);
            matcher = map;
            map.put("armeabi-v7a", new a());
            map.put("armeabi", new a());
            map.put("arm64-v8a", new a());
            map.put("x86", new a());
        }

        private a() {
        }

        static a b() {
            String str = Build.CPU_ABI;
            if (TextUtils.isEmpty(str)) {
                com.google.firebase.crashlytics.internal.g.f().k("Architecture#getValue()::Build.CPU_ABI returned null or empty");
                return UNKNOWN;
            }
            a aVar = matcher.get(str.toLowerCase(Locale.US));
            return aVar == null ? UNKNOWN : aVar;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) $VALUES.clone();
        }
    }

    public static boolean A(@androidx.annotation.q0 String str, @androidx.annotation.q0 String str2) {
        return str == null ? str2 == null : str.equals(str2);
    }

    public static String B(int i10) {
        if (i10 >= 0) {
            return String.format(Locale.US, "%1$10s", Integer.valueOf(i10)).replace(StringUtil.SPACE, '0');
        }
        throw new IllegalArgumentException("value must be zero or greater");
    }

    public static String C(String str) {
        return s(str, "SHA-1");
    }

    public static String D(InputStream inputStream) {
        Scanner scannerUseDelimiter = new Scanner(inputStream).useDelimiter("\\A");
        return scannerUseDelimiter.hasNext() ? scannerUseDelimiter.next() : "";
    }

    public static long a(Context context) {
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        ((ActivityManager) context.getSystemService("activity")).getMemoryInfo(memoryInfo);
        return memoryInfo.availMem;
    }

    public static synchronized long b(Context context) {
        ActivityManager.MemoryInfo memoryInfo;
        memoryInfo = new ActivityManager.MemoryInfo();
        ((ActivityManager) context.getSystemService("activity")).getMemoryInfo(memoryInfo);
        return memoryInfo.totalMem;
    }

    public static long c(String str) {
        StatFs statFs = new StatFs(str);
        long blockSize = statFs.getBlockSize();
        return (((long) statFs.getBlockCount()) * blockSize) - (blockSize * ((long) statFs.getAvailableBlocks()));
    }

    @SuppressLint({"MissingPermission"})
    public static boolean d(Context context) {
        if (!e(context, "android.permission.ACCESS_NETWORK_STATE")) {
            return true;
        }
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
        return activeNetworkInfo != null && activeNetworkInfo.isConnectedOrConnecting();
    }

    public static boolean e(Context context, String str) {
        return context.checkCallingOrSelfPermission(str) == 0;
    }

    public static void f(Closeable closeable, String str) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException e10) {
                com.google.firebase.crashlytics.internal.g.f().e(str, e10);
            }
        }
    }

    public static void g(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (RuntimeException e10) {
                throw e10;
            } catch (Exception unused) {
            }
        }
    }

    public static String h(String... strArr) {
        if (strArr != null && strArr.length != 0) {
            ArrayList arrayList = new ArrayList();
            int i10 = 0;
            for (String str : strArr) {
                if (str != null) {
                    arrayList.add(str.replace("-", "").toLowerCase(Locale.US));
                }
            }
            Collections.sort(arrayList);
            StringBuilder sb2 = new StringBuilder();
            int size = arrayList.size();
            while (i10 < size) {
                Object obj = arrayList.get(i10);
                i10++;
                sb2.append((String) obj);
            }
            String string = sb2.toString();
            if (string.length() > 0) {
                return s(string, "SHA-1");
            }
        }
        return null;
    }

    public static boolean i(Context context, String str, boolean z10) {
        Resources resources;
        if (context != null && (resources = context.getResources()) != null) {
            int identifier = context.getResources().getIdentifier(str, "bool", p(context));
            if (identifier > 0) {
                return resources.getBoolean(identifier);
            }
            int identifier2 = context.getResources().getIdentifier(str, "string", p(context));
            if (identifier2 > 0) {
                return Boolean.parseBoolean(context.getString(identifier2));
            }
        }
        return z10;
    }

    public static List<g> j(Context context) {
        ArrayList arrayList = new ArrayList();
        int iQ = q(context, "com.google.firebase.crashlytics.build_ids_lib", "array");
        int identifier = context.getResources().getIdentifier("com.google.firebase.crashlytics.build_ids_arch", "array", p(context));
        int identifier2 = context.getResources().getIdentifier("com.google.firebase.crashlytics.build_ids_build_id", "array", p(context));
        if (iQ == 0 || identifier == 0 || identifier2 == 0) {
            com.google.firebase.crashlytics.internal.g.f().b(String.format("Could not find resources: %d %d %d", Integer.valueOf(iQ), Integer.valueOf(identifier), Integer.valueOf(identifier2)));
            return arrayList;
        }
        String[] stringArray = context.getResources().getStringArray(iQ);
        String[] stringArray2 = context.getResources().getStringArray(identifier);
        String[] stringArray3 = context.getResources().getStringArray(identifier2);
        if (stringArray.length != stringArray3.length || stringArray2.length != stringArray3.length) {
            com.google.firebase.crashlytics.internal.g.f().b(String.format("Lengths did not match: %d %d %d", Integer.valueOf(stringArray.length), Integer.valueOf(stringArray2.length), Integer.valueOf(stringArray3.length)));
            return arrayList;
        }
        for (int i10 = 0; i10 < stringArray3.length; i10++) {
            arrayList.add(new g(stringArray[i10], stringArray2[i10], stringArray3[i10]));
        }
        return arrayList;
    }

    public static int k() {
        return a.b().ordinal();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    public static int l() {
        boolean zX = x();
        ?? r02 = zX;
        if (z()) {
            r02 = (zX ? 1 : 0) | 2;
        }
        return w() ? r02 | 4 : r02;
    }

    public static SharedPreferences m(Context context) {
        return context.getSharedPreferences("com.crashlytics.prefs", 0);
    }

    public static String n(Context context) {
        int iQ = q(context, "com.google.firebase.crashlytics.mapping_file_id", "string");
        if (iQ == 0) {
            iQ = context.getResources().getIdentifier("com.crashlytics.android.build_id", "string", p(context));
        }
        if (iQ != 0) {
            return context.getResources().getString(iQ);
        }
        return null;
    }

    public static boolean o(Context context) {
        return (x() || ((SensorManager) context.getSystemService("sensor")).getDefaultSensor(8) == null) ? false : true;
    }

    public static String p(Context context) {
        int i10 = context.getApplicationContext().getApplicationInfo().icon;
        if (i10 <= 0) {
            return context.getPackageName();
        }
        try {
            String resourcePackageName = context.getResources().getResourcePackageName(i10);
            return "android".equals(resourcePackageName) ? context.getPackageName() : resourcePackageName;
        } catch (Resources.NotFoundException unused) {
            return context.getPackageName();
        }
    }

    public static int q(Context context, String str, String str2) {
        return context.getResources().getIdentifier(str, str2, p(context));
    }

    public static SharedPreferences r(Context context) {
        return context.getSharedPreferences("com.google.firebase.crashlytics", 0);
    }

    private static String s(String str, String str2) {
        return t(str.getBytes(), str2);
    }

    private static String t(byte[] bArr, String str) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(str);
            messageDigest.update(bArr);
            return u(messageDigest.digest());
        } catch (NoSuchAlgorithmException e10) {
            com.google.firebase.crashlytics.internal.g.f().e("Could not create hashing algorithm: " + str + ", returning empty string.", e10);
            return "";
        }
    }

    public static String u(byte[] bArr) {
        char[] cArr = new char[bArr.length * 2];
        for (int i10 = 0; i10 < bArr.length; i10++) {
            byte b10 = bArr[i10];
            int i11 = i10 * 2;
            char[] cArr2 = f88495g;
            cArr[i11] = cArr2[(b10 & 255) >>> 4];
            cArr[i11 + 1] = cArr2[b10 & com.google.common.base.c.f81826q];
        }
        return new String(cArr);
    }

    public static boolean v(Context context) {
        return (context.getApplicationInfo().flags & 2) != 0;
    }

    public static boolean w() {
        return Debug.isDebuggerConnected() || Debug.waitingForDebugger();
    }

    public static boolean x() {
        if (Build.PRODUCT.contains("sdk")) {
            return true;
        }
        String str = Build.HARDWARE;
        return str.contains("goldfish") || str.contains("ranchu");
    }

    @Deprecated
    public static boolean y(Context context) {
        return false;
    }

    public static boolean z() {
        boolean zX = x();
        String str = Build.TAGS;
        if ((zX || str == null || !str.contains("test-keys")) && !j.a("/system/app/Superuser.apk")) {
            return !zX && new File("/system/xbin/su").exists();
        }
        return true;
    }
}