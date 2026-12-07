package com.google.crypto.tink.internal;

import android.os.Build;
import com.google.crypto.tink.w1;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.security.GeneralSecurityException;
import java.util.Objects;

/* JADX INFO: compiled from: Util.java */
/* JADX INFO: loaded from: classes5.dex */
public final class w0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Charset f86055a = Charset.forName("UTF-8");

    private w0() {
    }

    private static final byte a(char c10) throws GeneralSecurityException {
        if (c10 < '!' || c10 > '~') {
            throw new GeneralSecurityException(androidx.compose.runtime.tooling.f0.a("Not a printable ASCII character: ", c10));
        }
        return (byte) c10;
    }

    public static final x5.a b(String s10) throws GeneralSecurityException {
        byte[] bArr = new byte[s10.length()];
        for (int i10 = 0; i10 < s10.length(); i10++) {
            bArr[i10] = a(s10.charAt(i10));
        }
        return x5.a.a(bArr);
    }

    @tb.h
    public static Integer c() {
        if (d()) {
            return Integer.valueOf(Build.VERSION.SDK_INT);
        }
        return null;
    }

    public static boolean d() {
        return Objects.equals(System.getProperty("java.vendor"), "The Android Project");
    }

    public static boolean e(byte[] prefix, byte[] complete) {
        if (complete.length < prefix.length) {
            return false;
        }
        for (int i10 = 0; i10 < prefix.length; i10++) {
            if (complete[i10] != prefix[i10]) {
                return false;
            }
        }
        return true;
    }

    public static int f() {
        int i10 = 0;
        while (i10 == 0) {
            byte[] bArrD = s0.d(4);
            i10 = (bArrD[3] & 255) | ((bArrD[0] & 255) << 24) | ((bArrD[1] & 255) << 16) | ((bArrD[2] & 255) << 8);
        }
        return i10;
    }

    public static x5.c g(InputStream input, int length, w1 access) throws GeneralSecurityException {
        byte[] bArr = new byte[length];
        int i10 = 0;
        while (i10 < length) {
            try {
                int i11 = input.read(bArr, i10, length - i10);
                if (i11 == -1) {
                    throw new GeneralSecurityException("Not enough pseudorandomness provided");
                }
                i10 += i11;
            } catch (IOException unused) {
                throw new GeneralSecurityException("Reading pseudorandomness failed");
            }
        }
        return x5.c.a(bArr, access);
    }

    private static final byte h(char c10) {
        if (c10 < '!' || c10 > '~') {
            throw new TinkBugException(androidx.compose.runtime.tooling.f0.a("Not a printable ASCII character: ", c10));
        }
        return (byte) c10;
    }

    public static final x5.a i(String s10) {
        byte[] bArr = new byte[s10.length()];
        for (int i10 = 0; i10 < s10.length(); i10++) {
            bArr[i10] = h(s10.charAt(i10));
        }
        return x5.a.a(bArr);
    }
}