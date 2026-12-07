package com.amap.api.col.s;

import android.text.TextUtils;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: ConstConfig.java */
/* JADX INFO: loaded from: classes3.dex */
public final class e1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static byte[] f71011d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static boolean f71012e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static boolean f71013f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static String f71008a = "9aj&#k81";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static String f71009b = "IaHR0cDovL2xvZ3MuYW1hcC5jb20vd3MvbG9nL3VwbG9hZD9wcm9kdWN0PSVzJnR5cGU9JXMmcGxhdGZvcm09JXMmY2hhbm5lbD0lcyZzaWduPSVz";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static String f71010c = "ADgAIwBbAA8AagAIAHIAEwCFAD8AxABDAQcAIQEoADgBYAA8AZwAnwI7APADKwAHAzIADAM+AA9LWVc1a2NtOXBaQzV2Y3k1VFpYSjJhV05sVFdGdVlXZGxjZ1FaMlYwVTJWeWRtbGpaUUljR2h2Ym1VVWFYQm9iMjVsYzNWaWFXNW1id01ZMjl0TG1GdVpISnZhV1F1YVc1MFpYSnVZV3d1ZEdWc1pYQm9iMjU1TGtsVVpXeGxjR2h2Ym5ra1UzUjFZZ1FZMjl0TG1GdVpISnZhV1F1YVc1MFpYSnVZV3d1ZEdWc1pYQm9iMjU1TGtsUWFHOXVaVk4xWWtsdVptOGtVM1IxWWdHVkZKQlRsTkJRMVJKVDA1ZloyVjBSR1YyYVdObFNXUT1FWTI5dExtRnVaSEp2YVdRdWFXNTBaWEp1WVd3dWRHVnNaWEJvYjI1NUxrbFVaV3hsY0dodmJua0lZMjl0TG1GdVpISnZhV1F1YVc1MFpYSnVZV3d1ZEdWc1pYQm9iMjU1TGtsUWFHOXVaVk4xWWtsdVptOEVJbXRsZVNJNklpVnpJaXdpY0d4aGRHWnZjbTBpT2lKaGJtUnliMmxrSWl3aVpHbDFJam9pSlhNaUxDSndhMmNpT2lJbGN5SXNJbTF2WkdWc0lqb2lKWE1pTENKaGNIQnVZVzFsSWpvaUpYTWlMQ0poY0hCMlpYSnphVzl1SWpvaUpYTWlMQ0p6ZVhOMlpYSnphVzl1SWpvaUpYTWlMQUdJbXRsZVNJNklpVnpJaXdpY0d4aGRHWnZjbTBpT2lKaGJtUnliMmxrSWl3aVpHbDFJam9pSlhNaUxDSnRZV01pT2lJbGN5SXNJblJwWkNJNklpVnpJaXdpZFcxcFpIUWlPaUlsY3lJc0ltMWhiblZtWVdOMGRYSmxJam9pSlhNaUxDSmtaWFpwWTJVaU9pSWxjeUlzSW5OcGJTSTZJaVZ6SWl3aWNHdG5Jam9pSlhNaUxDSnRiMlJsYkNJNklpVnpJaXdpWVhCd2RtVnljMmx2YmlJNklpVnpJaXdpWVhCd2JtRnRaU0k2SWlWeklnPUlZV2xrUFFNZkhObGNtbGhiRDBRWVc1a2NtOXBaRjlwWkE=";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static volatile ConcurrentHashMap<String, String> f71014g = new ConcurrentHashMap<>(8);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Integer f71015h = 1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Integer f71016i = 2;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Integer f71017j = 3;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Integer f71018k = 4;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final Integer f71019l = 5;

    public static String a(String str) {
        String str2 = "";
        try {
            synchronized (f71014g) {
                try {
                    if (f71014g != null && f71014g.containsKey(str)) {
                        str2 = f71014g.get(str);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return str2;
        } catch (Throwable unused) {
            return str2;
        }
    }

    public static void b(String str, String str2) {
        try {
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                synchronized (f71014g) {
                    try {
                        if (f71014g == null) {
                            f71014g = new ConcurrentHashMap<>(8);
                        }
                        if (!f71014g.containsKey(str)) {
                            f71014g.put(str, str2);
                        }
                    } finally {
                    }
                }
            }
        } catch (Throwable unused) {
        }
    }

    public static byte[] c(int i10) {
        if (f71011d == null) {
            f71011d = p0.g(f71010c);
        }
        byte[] bArr = new byte[4];
        System.arraycopy(f71011d, i10 * 4, bArr, 0, 4);
        int i11 = ((bArr[0] & 255) * 256) + (bArr[1] & 255);
        int i12 = ((bArr[2] & 255) * 256) + (bArr[3] & 255);
        byte[] bArr2 = new byte[i12];
        System.arraycopy(f71011d, i11, bArr2, 0, i12);
        return bArr2;
    }
}