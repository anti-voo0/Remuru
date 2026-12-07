package com.sand.airdroidkids;

import android.app.Application;
import android.content.Context;
import android.content.pm.Signature;
import com.google.common.base.c;
import com.google.common.primitives.t;
import java.io.InputStream;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import kotlin.io.encoding.Base64;
import okio.h1;

/* JADX INFO: loaded from: classes.dex */
public class ProtectedSandApp extends Application {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Object f94611a;

    public ProtectedSandApp() {
        f94611a = this;
    }

    public static native InputStream a(Object obj, String str);

    public static byte[] a(byte[] bArr) {
        byte[] bArr2 = {-53, -34, -113, -101, -109, -114, -38, -33, c.f81826q, 105, -4, -77, -41, 116, 62, 2, 126, -72, -99, 119, -83, 10, 60, 77, -10, 26, 19, -55, -122, 52, -77, 68, -82, -80, -12, 10, -112, -32, 51, 115, 127, 66, -51, -57, 56, 40, -117, 48, -89, 110, -20, -59, 50, 73, -49, 36, 68, 123, t.f84657a, 44, -11, c.f81825p, 100, -8, 78, -44, 89, 44, 10, -30, -80, c.f81834y, 76, 7, 3, 36, -28, -124, 40, -9, 85, -101, -115, 85, 84, -51, -6, c.H, -95, 90, 90, -51, 115, -24, -115, -36, -88, -123, -66, 122, -69, 80, -4, 38, 3, 102, 123, 45, -4, 7, 68, -123, -126, -105, -101, 103, 26, -52, 26, -5, 123, 101, -118, 81, 97, 65, -62, -98, c.f81825p, Base64.f108130k, -17, -34, -117, -53, 75, 67, -4, c.C, -45, c.f81830u, -116, 27, -104, -30, -1, 58, -100, h1.f115764a, -75, 17, -49, -112, c.A, -99, -127, -78, -51, c.H, 120, 83, -58, -115, 109, -126, -115, 60, -53, 55, 68, -21, -116, 111, -35, c.f81826q, -55, -21, 80, 79, 127, -49, 115, 56, -53, -37, -13, -67, 60, 101, -50, -43, 45, 0, 74, -80, -90, -10, 117, 26, -122, -35, -43, 100, 90, -9, -87, 100, 117, 117, -87, -79, -54, 71, -51, 83, 44, 108, 104, -25, -113, -73, 118, -121, 104, -24, -78, 62, -106, c.f81827r, 4, 62, 82, -36, -63, 102, 37, -19, -110, 81, -17, 73, -102, -105, 49, 56, h1.f115764a, 119, c.A, 117, -2, 49, -32, -75, -122, -124, -24, 119};
        byte[] bArr3 = {-59, 13, -112, 126, -3, -111, -14, 120, -44, -30, 127, -110, 69, 98, -21, 62, 91, c.f81823n, -107, -101, -18, -15, -58, -104, -42, -7, -35, -113, -86, 35, -113, 41, c.f81822m, 69, -104, -53, -89, -110, 52, -75, c.f81823n, c.f81823n, 60, -58, -61, c.f81833x, -46, -6, c.A, 113, 87, -79, -26, 120, -104, 32, c.F, -127, t.f84657a, 59, -33, 13, c.f81823n, -98, 72, 40, -11, 122, 120, 102, -47, 103, -45, -117, 37, -45, 99, 34, -47, 116, 66, -60, 107, -115, -119, -62, -68, -51, h1.f115764a, -95, -80, 1, -118, 56, 56, 52, 85, -47, -23, -82, -78, -18, 90, -61, -71, 8, -126, 26, -126, -109, c.f81823n, -37, 4, -68, 103, -33, 91, 52, -10, -60, -41, 9, -22, -114, -31, -14, 83, 67, c.f81823n, -113, 92, -34, -91, -47, Base64.f108130k, -106, 74, c.f81834y, -83, c.f81822m, 36, -58, 105, 6, 47, 86, -67, 50, -84, -4, -41, 83, 51, c.f81827r, 81, 107, -34, -1, -88, c.f81826q, -115, 51, -13, 104, 44, 67, h1.f115764a, -9, 92, -106, 126, 78, -128, -10, 81, -99, 62, 4, -3, -43, -86, 122, -97, -36, 8, -117, -53, 126, -29, 54, 51, -97, 107, -51, -89, -41, 103, 7, 26, -57, -49, 2, 37, -58, c.A, 107, 90, 93, 69, 85, 66, 35, -116, 54, -51, -54, -59, -1, 48, 90, 79, 98, 68, c.f81825p, -119, -27, 72, -122, 93, -45, 107, 74, -45, -84, 124, 52, -15, 72, -101, 19, 115, -84, 69, -34, 47, 111, 54, 2, 6, 4, c.f81830u, c.f81833x, -15, -42, -93, -123};
        byte[] bArr4 = new byte[32];
        for (int i10 = 0; i10 < 32; i10++) {
            bArr4[i10] = bArr2[bArr3[bArr[i10] & 255] & 255];
        }
        return bArr4;
    }

    private void b() throws NoSuchAlgorithmException {
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        Signature[] signatureArr = getPackageManager().getPackageInfo(getPackageName(), 64).signatures;
        if (signatureArr == null || signatureArr.length == 0) {
            throw new RuntimeException("Signing certificates not found");
        }
        if (signatureArr.length != 1) {
            throw new RuntimeException("Package is signed by multiple signing certificates [" + signatureArr.length + "]");
        }
        String string = new BigInteger(1, messageDigest.digest(signatureArr[0].toByteArray())).toString(16);
        if (!"5f718936b3e83b442dbe4b50ee6e0b0c8e7fea851fb14ce644614f1ba070ce63".equals(string)) {
            throw new RuntimeException("Certificate mismatch. Expecting sha256[5f718936b3e83b442dbe4b50ee6e0b0c8e7fea851fb14ce644614f1ba070ce63], current sha256[" + string + "]");
        }
    }

    private static native void c();

    public static native String s(String str);

    @Override // android.content.ContextWrapper
    protected void attachBaseContext(Context context) throws NoSuchAlgorithmException {
        super.attachBaseContext(context);
        b();
        System.loadLibrary("dexprotector");
    }

    @Override // android.app.Application
    public void onCreate() {
        super.onCreate();
        c();
    }
}