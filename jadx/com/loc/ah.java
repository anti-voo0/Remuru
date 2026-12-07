package com.loc;

import android.text.TextUtils;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: ConstConfig.java */
/* JADX INFO: loaded from: classes5.dex */
public final class ah {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static byte[] f91520c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static boolean f91521d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static boolean f91522e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static String f91518a = "9aj&#k81";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static String f91519b = "IaHR0cDovL2xvZ3MuYW1hcC5jb20vd3MvbG9nL3VwbG9hZD9wcm9kdWN0PSVzJnR5cGU9JXMmcGxhdGZvcm09JXMmY2hhbm5lbD0lcyZzaWduPSVz";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static String f91528k = "ADgAJQBdABEAbgAJAHcAFQCMAEEAzQBFARIAIQEzADkBbAA9AakAoQJKATEDewAJA4QADQORABFLWVc1a2NtOXBaQzV2Y3k1VFpYSjJhV05sVFdGdVlXZGxjZz09UVoyVjBVMlZ5ZG1salpRPT1JY0dodmJtVT1VYVhCb2IyNWxjM1ZpYVc1bWJ3PT1NWTI5dExtRnVaSEp2YVdRdWFXNTBaWEp1WVd3dWRHVnNaWEJvYjI1NUxrbFVaV3hsY0dodmJua2tVM1IxWWc9PVFZMjl0TG1GdVpISnZhV1F1YVc1MFpYSnVZV3d1ZEdWc1pYQm9iMjU1TGtsUWFHOXVaVk4xWWtsdVptOGtVM1IxWWc9PUdWRkpCVGxOQlExUkpUMDVmWjJWMFJHVjJhV05sU1dRPUVZMjl0TG1GdVpISnZhV1F1YVc1MFpYSnVZV3d1ZEdWc1pYQm9iMjU1TGtsVVpXeGxjR2h2Ym5rPUlZMjl0TG1GdVpISnZhV1F1YVc1MFpYSnVZV3d1ZEdWc1pYQm9iMjU1TGtsUWFHOXVaVk4xWWtsdVptOD1FSW10bGVTSTZJaVZ6SWl3aWNHeGhkR1p2Y20waU9pSmhibVJ5YjJsa0lpd2laR2wxSWpvaUpYTWlMQ0p3YTJjaU9pSWxjeUlzSW0xdlpHVnNJam9pSlhNaUxDSmhjSEJ1WVcxbElqb2lKWE1pTENKaGNIQjJaWEp6YVc5dUlqb2lKWE1pTENKemVYTjJaWEp6YVc5dUlqb2lKWE1pTEE9PVNJbXRsZVNJNklpVnpJaXdpY0d4aGRHWnZjbTBpT2lKaGJtUnliMmxrSWl3aVpHbDFJam9pSlhNaUxDSnRZV01pT2lJbGN5SXNJblJwWkNJNklpVnpJaXdpZFcxcFpIUWlPaUlsY3lJc0ltMWhiblZtWVdOMGRYSmxJam9pSlhNaUxDSmtaWFpwWTJVaU9pSWxjeUlzSW5OcGJTSTZJaVZ6SWl3aWNHdG5Jam9pSlhNaUxDSnRiMlJsYkNJNklpVnpJaXdpWVhCd2RtVnljMmx2YmlJNklpVnpJaXdpWVhCd2JtRnRaU0k2SWlWeklpd2liMkZwWkNJNklpVnpJaXdpWVdScGRTSTZJaVZ6SWl3aWIzTmZkbVZ5SWpvaUpYTWlMQ0poWVdsa0lqb2lKWE1pSVlXbGtQUT09TWZITmxjbWxoYkQwPVFZVzVrY205cFpGOXBaQT09";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static volatile ConcurrentHashMap<String, String> f91529l = new ConcurrentHashMap<>(8);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Integer f91523f = 1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Integer f91524g = 2;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Integer f91525h = 3;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Integer f91526i = 4;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Integer f91527j = 5;

    public static String a(String str) {
        String str2 = "";
        try {
            synchronized (f91529l) {
                try {
                    if (f91529l != null && f91529l.containsKey(str)) {
                        str2 = f91529l.get(str);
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

    public static void a(String str, String str2) {
        try {
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                synchronized (f91529l) {
                    try {
                        if (f91529l == null) {
                            f91529l = new ConcurrentHashMap<>(8);
                        }
                        if (!f91529l.containsKey(str)) {
                            f91529l.put(str, str2);
                        }
                    } finally {
                    }
                }
            }
        } catch (Throwable unused) {
        }
    }

    public static byte[] a() {
        if (f91520c == null) {
            f91520c = q.b(f91528k);
        }
        byte[] bArr = new byte[4];
        System.arraycopy(f91520c, 40, bArr, 0, 4);
        int i10 = ((bArr[0] & 255) * 256) + (bArr[1] & 255);
        int i11 = ((bArr[2] & 255) * 256) + (bArr[3] & 255);
        byte[] bArr2 = new byte[i11];
        System.arraycopy(f91520c, i10, bArr2, 0, i11);
        return bArr2;
    }
}