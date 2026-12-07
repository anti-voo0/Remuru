package com.google.common.hash;

import java.lang.reflect.Field;
import java.security.AccessController;
import java.security.PrivilegedActionException;
import java.security.PrivilegedExceptionAction;
import java.util.Random;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: Striped64.java */
/* JADX INFO: loaded from: classes4.dex */
@com.google.common.annotations.c
@k
abstract class k0 extends Number {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final ThreadLocal<int[]> f84086d = new ThreadLocal<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final Random f84087e = new Random();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final int f84088f = Runtime.getRuntime().availableProcessors();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Unsafe f84089g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final long f84090h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final long f84091i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @tb.a
    volatile transient b[] f84092a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    volatile transient long f84093b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    volatile transient int f84094c;

    /* JADX INFO: compiled from: Striped64.java */
    class a implements PrivilegedExceptionAction<Unsafe> {
        a() {
        }

        @Override // java.security.PrivilegedExceptionAction
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Unsafe run() throws Exception {
            for (Field field : Unsafe.class.getDeclaredFields()) {
                field.setAccessible(true);
                Object obj = field.get(null);
                if (Unsafe.class.isInstance(obj)) {
                    return (Unsafe) Unsafe.class.cast(obj);
                }
            }
            throw new NoSuchFieldError("the Unsafe");
        }
    }

    /* JADX INFO: compiled from: Striped64.java */
    static final class b {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private static final Unsafe f84095p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private static final long f84096q;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        volatile long f84097a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        volatile long f84098b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        volatile long f84099c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        volatile long f84100d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        volatile long f84101e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        volatile long f84102f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        volatile long f84103g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        volatile long f84104h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        volatile long f84105i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        volatile long f84106j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        volatile long f84107k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        volatile long f84108l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        volatile long f84109m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        volatile long f84110n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        volatile long f84111o;

        static {
            try {
                Unsafe unsafeF = k0.f();
                f84095p = unsafeF;
                f84096q = unsafeF.objectFieldOffset(b.class.getDeclaredField("h"));
            } catch (Exception e10) {
                throw new Error(e10);
            }
        }

        b(long x10) {
            this.f84104h = x10;
        }

        final boolean a(long cmp, long val) {
            return f84095p.compareAndSwapLong(this, f84096q, cmp, val);
        }
    }

    static {
        try {
            Unsafe unsafeF = f();
            f84089g = unsafeF;
            f84090h = unsafeF.objectFieldOffset(k0.class.getDeclaredField("b"));
            f84091i = unsafeF.objectFieldOffset(k0.class.getDeclaredField("c"));
        } catch (Exception e10) {
            throw new Error(e10);
        }
    }

    k0() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Unsafe f() {
        try {
            try {
                return Unsafe.getUnsafe();
            } catch (PrivilegedActionException e10) {
                throw new RuntimeException("Could not initialize intrinsics", e10.getCause());
            }
        } catch (SecurityException unused) {
            return (Unsafe) AccessController.doPrivileged(new a());
        }
    }

    final boolean c(long cmp, long val) {
        return f84089g.compareAndSwapLong(this, f84090h, cmp, val);
    }

    final boolean d() {
        return f84089g.compareAndSwapInt(this, f84091i, 0, 1);
    }

    abstract long e(long currentValue, long newValue);

    final void g(long initialValue) {
        b[] bVarArr = this.f84092a;
        this.f84093b = initialValue;
        if (bVarArr != null) {
            for (b bVar : bVarArr) {
                if (bVar != null) {
                    bVar.f84104h = initialValue;
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:120:0x0023 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x00f1 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    final void h(long x10, @tb.a int[] hc2, boolean wasUncontended) {
        int iNextInt;
        int[] iArr;
        boolean z10;
        int length;
        boolean z11;
        int length2;
        if (hc2 == null) {
            iArr = new int[1];
            f84086d.set(iArr);
            iNextInt = f84087e.nextInt();
            if (iNextInt == 0) {
                iNextInt = 1;
            }
            iArr[0] = iNextInt;
        } else {
            iNextInt = hc2[0];
            iArr = hc2;
        }
        boolean z12 = false;
        int i10 = iNextInt;
        boolean z13 = wasUncontended;
        while (true) {
            b[] bVarArr = this.f84092a;
            if (bVarArr != null && (length = bVarArr.length) > 0) {
                b bVar = bVarArr[(length - 1) & i10];
                if (bVar == null) {
                    if (this.f84094c == 0) {
                        b bVar2 = new b(x10);
                        if (this.f84094c == 0 && d()) {
                            try {
                                b[] bVarArr2 = this.f84092a;
                                if (bVarArr2 == null || (length2 = bVarArr2.length) <= 0) {
                                    z11 = false;
                                    if (!z11) {
                                        return;
                                    }
                                } else {
                                    int i11 = (length2 - 1) & i10;
                                    if (bVarArr2[i11] == null) {
                                        bVarArr2[i11] = bVar2;
                                        z11 = true;
                                    }
                                    if (!z11) {
                                    }
                                }
                            } finally {
                            }
                        }
                    }
                    z12 = false;
                } else if (z13) {
                    long j10 = bVar.f84104h;
                    if (bVar.a(j10, e(j10, x10))) {
                        return;
                    }
                    if (length >= f84088f || this.f84092a != bVarArr) {
                        z12 = false;
                    } else if (!z12) {
                        z12 = true;
                    } else if (this.f84094c == 0 && d()) {
                        try {
                            if (this.f84092a == bVarArr) {
                                b[] bVarArr3 = new b[length << 1];
                                for (int i12 = 0; i12 < length; i12++) {
                                    bVarArr3[i12] = bVarArr[i12];
                                }
                                this.f84092a = bVarArr3;
                            }
                            this.f84094c = 0;
                            z12 = false;
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                } else {
                    z13 = true;
                }
                int i13 = i10 ^ (i10 << 13);
                int i14 = i13 ^ (i13 >>> 17);
                i10 = i14 ^ (i14 << 5);
                iArr[0] = i10;
            } else if (this.f84094c == 0 && this.f84092a == bVarArr && d()) {
                try {
                    if (this.f84092a == bVarArr) {
                        b[] bVarArr4 = new b[2];
                        bVarArr4[i10 & 1] = new b(x10);
                        this.f84092a = bVarArr4;
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (z10) {
                        return;
                    }
                } finally {
                }
            } else {
                long j11 = this.f84093b;
                if (c(j11, e(j11, x10))) {
                    return;
                }
            }
        }
    }
}