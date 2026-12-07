package com.google.crypto.tink;

import com.google.crypto.tink.proto.e6;
import com.google.crypto.tink.proto.q5;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: CryptoFormat.java */
/* JADX INFO: loaded from: classes5.dex */
public final class q0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f86687a = 5;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f86688b = 5;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final byte f86689c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f86690d = 5;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final byte f86691e = 1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f86692f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final byte[] f86693g = new byte[0];

    /* JADX INFO: compiled from: CryptoFormat.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f86694a;

        static {
            int[] iArr = new int[e6.values().length];
            f86694a = iArr;
            try {
                iArr[e6.LEGACY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f86694a[e6.CRUNCHY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f86694a[e6.TINK.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f86694a[e6.RAW.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    private q0() {
    }

    public static byte[] a(q5.c key) throws GeneralSecurityException {
        int i10 = a.f86694a[key.e0().ordinal()];
        if (i10 == 1 || i10 == 2) {
            return com.google.crypto.tink.internal.g0.a(key.E1()).d();
        }
        if (i10 == 3) {
            return com.google.crypto.tink.internal.g0.b(key.E1()).d();
        }
        if (i10 == 4) {
            return f86693g;
        }
        throw new GeneralSecurityException("unknown output prefix type");
    }
}