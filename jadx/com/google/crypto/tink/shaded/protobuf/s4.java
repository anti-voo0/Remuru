package com.google.crypto.tink.shaded.protobuf;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.security.PrivilegedExceptionAction;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: UnsafeUtil.java */
/* JADX INFO: loaded from: classes5.dex */
final class s4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Unsafe f87085a = T();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Class<?> f87086b = com.google.crypto.tink.shaded.protobuf.e.b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final boolean f87087c = s(Long.TYPE);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final boolean f87088d = s(Integer.TYPE);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final e f87089e = P();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final boolean f87090f = w0();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final boolean f87091g = v0();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static final long f87092h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final long f87093i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final long f87094j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final long f87095k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final long f87096l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final long f87097m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final long f87098n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final long f87099o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final long f87100p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final long f87101q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final long f87102r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final long f87103s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final long f87104t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final long f87105u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final int f87106v = 8;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final int f87107w = 7;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final int f87108x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    static final boolean f87109y;

    /* JADX INFO: compiled from: UnsafeUtil.java */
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
            return null;
        }
    }

    /* JADX INFO: compiled from: UnsafeUtil.java */
    private static final class b extends e {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final long f87110b = -1;

        b(Unsafe unsafe) {
            super(unsafe);
        }

        private static int C(long address) {
            return (int) address;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.s4.e
        public boolean B() {
            return false;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.s4.e
        public void c(long srcOffset, byte[] target, long targetIndex, long length) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.s4.e
        public void d(byte[] src, long srcIndex, long targetOffset, long length) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.s4.e
        public boolean e(Object target, long offset) {
            return s4.f87109y ? s4.y(target, offset) : s4.z(target, offset);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.s4.e
        public byte f(long address) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.s4.e
        public byte g(Object target, long offset) {
            return s4.f87109y ? s4.D(target, offset) : s4.E(target, offset);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.s4.e
        public double h(Object target, long offset) {
            return Double.longBitsToDouble(m(target, offset));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.s4.e
        public float i(Object target, long offset) {
            return Float.intBitsToFloat(k(target, offset));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.s4.e
        public int j(long address) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.s4.e
        public long l(long address) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.s4.e
        public Object o(Field field) {
            try {
                return field.get(null);
            } catch (IllegalAccessException unused) {
                return null;
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.s4.e
        public void q(Object target, long offset, boolean value) {
            if (s4.f87109y) {
                s4.i(target, offset, value);
            } else {
                s4.j(target, offset, value);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.s4.e
        public void r(long address, byte value) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.s4.e
        public void s(Object target, long offset, byte value) {
            if (s4.f87109y) {
                s4.h0(target, offset, value);
            } else {
                s4.i0(target, offset, value);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.s4.e
        public void t(Object target, long offset, double value) {
            y(target, offset, Double.doubleToLongBits(value));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.s4.e
        public void u(Object target, long offset, float value) {
            w(target, offset, Float.floatToIntBits(value));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.s4.e
        public void v(long address, int value) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.s4.e
        public void x(long address, long value) {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: compiled from: UnsafeUtil.java */
    private static final class c extends e {
        c(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.s4.e
        public boolean B() {
            return false;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.s4.e
        public void c(long srcOffset, byte[] target, long targetIndex, long length) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.s4.e
        public void d(byte[] src, long srcIndex, long targetOffset, long length) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.s4.e
        public boolean e(Object target, long offset) {
            return s4.f87109y ? s4.y(target, offset) : s4.z(target, offset);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.s4.e
        public byte f(long address) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.s4.e
        public byte g(Object target, long offset) {
            return s4.f87109y ? s4.D(target, offset) : s4.E(target, offset);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.s4.e
        public double h(Object target, long offset) {
            return Double.longBitsToDouble(m(target, offset));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.s4.e
        public float i(Object target, long offset) {
            return Float.intBitsToFloat(k(target, offset));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.s4.e
        public int j(long address) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.s4.e
        public long l(long address) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.s4.e
        public Object o(Field field) {
            try {
                return field.get(null);
            } catch (IllegalAccessException unused) {
                return null;
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.s4.e
        public void q(Object target, long offset, boolean value) {
            if (s4.f87109y) {
                s4.i(target, offset, value);
            } else {
                s4.j(target, offset, value);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.s4.e
        public void r(long address, byte value) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.s4.e
        public void s(Object target, long offset, byte value) {
            if (s4.f87109y) {
                s4.h0(target, offset, value);
            } else {
                s4.i0(target, offset, value);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.s4.e
        public void t(Object target, long offset, double value) {
            y(target, offset, Double.doubleToLongBits(value));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.s4.e
        public void u(Object target, long offset, float value) {
            w(target, offset, Float.floatToIntBits(value));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.s4.e
        public void v(long address, int value) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.s4.e
        public void x(long address, long value) {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: compiled from: UnsafeUtil.java */
    private static final class d extends e {
        d(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.s4.e
        public boolean A() {
            if (!super.A()) {
                return false;
            }
            try {
                Class<?> cls = this.f87111a.getClass();
                Class cls2 = Long.TYPE;
                cls.getMethod("getByte", Object.class, cls2);
                cls.getMethod("putByte", Object.class, cls2, Byte.TYPE);
                cls.getMethod("getBoolean", Object.class, cls2);
                cls.getMethod("putBoolean", Object.class, cls2, Boolean.TYPE);
                cls.getMethod("getFloat", Object.class, cls2);
                cls.getMethod("putFloat", Object.class, cls2, Float.TYPE);
                cls.getMethod("getDouble", Object.class, cls2);
                cls.getMethod("putDouble", Object.class, cls2, Double.TYPE);
                return true;
            } catch (Throwable th) {
                s4.X(th);
                return false;
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.s4.e
        public boolean B() {
            if (!super.B()) {
                return false;
            }
            try {
                Class<?> cls = this.f87111a.getClass();
                Class cls2 = Long.TYPE;
                cls.getMethod("getByte", cls2);
                cls.getMethod("putByte", cls2, Byte.TYPE);
                cls.getMethod("getInt", cls2);
                cls.getMethod("putInt", cls2, Integer.TYPE);
                cls.getMethod("getLong", cls2);
                cls.getMethod("putLong", cls2, cls2);
                cls.getMethod("copyMemory", cls2, cls2, cls2);
                cls.getMethod("copyMemory", Object.class, cls2, Object.class, cls2, cls2);
                return true;
            } catch (Throwable th) {
                s4.X(th);
                return false;
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.s4.e
        public void c(long srcOffset, byte[] target, long targetIndex, long length) {
            this.f87111a.copyMemory((Object) null, srcOffset, target, s4.f87092h + targetIndex, length);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.s4.e
        public void d(byte[] src, long srcIndex, long targetOffset, long length) {
            this.f87111a.copyMemory(src, s4.f87092h + srcIndex, (Object) null, targetOffset, length);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.s4.e
        public boolean e(Object target, long offset) {
            return this.f87111a.getBoolean(target, offset);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.s4.e
        public byte f(long address) {
            return this.f87111a.getByte(address);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.s4.e
        public byte g(Object target, long offset) {
            return this.f87111a.getByte(target, offset);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.s4.e
        public double h(Object target, long offset) {
            return this.f87111a.getDouble(target, offset);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.s4.e
        public float i(Object target, long offset) {
            return this.f87111a.getFloat(target, offset);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.s4.e
        public int j(long address) {
            return this.f87111a.getInt(address);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.s4.e
        public long l(long address) {
            return this.f87111a.getLong(address);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.s4.e
        public Object o(Field field) {
            return n(this.f87111a.staticFieldBase(field), this.f87111a.staticFieldOffset(field));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.s4.e
        public void q(Object target, long offset, boolean value) {
            this.f87111a.putBoolean(target, offset, value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.s4.e
        public void r(long address, byte value) {
            this.f87111a.putByte(address, value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.s4.e
        public void s(Object target, long offset, byte value) {
            this.f87111a.putByte(target, offset, value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.s4.e
        public void t(Object target, long offset, double value) {
            this.f87111a.putDouble(target, offset, value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.s4.e
        public void u(Object target, long offset, float value) {
            this.f87111a.putFloat(target, offset, value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.s4.e
        public void v(long address, int value) {
            this.f87111a.putInt(address, value);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.s4.e
        public void x(long address, long value) {
            this.f87111a.putLong(address, value);
        }
    }

    /* JADX INFO: compiled from: UnsafeUtil.java */
    private static abstract class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Unsafe f87111a;

        e(Unsafe unsafe) {
            this.f87111a = unsafe;
        }

        public boolean A() {
            Unsafe unsafe = this.f87111a;
            if (unsafe == null) {
                return false;
            }
            try {
                Class<?> cls = unsafe.getClass();
                cls.getMethod("objectFieldOffset", Field.class);
                cls.getMethod("arrayBaseOffset", Class.class);
                cls.getMethod("arrayIndexScale", Class.class);
                Class cls2 = Long.TYPE;
                cls.getMethod("getInt", Object.class, cls2);
                cls.getMethod("putInt", Object.class, cls2, Integer.TYPE);
                cls.getMethod("getLong", Object.class, cls2);
                cls.getMethod("putLong", Object.class, cls2, cls2);
                cls.getMethod("getObject", Object.class, cls2);
                cls.getMethod("putObject", Object.class, cls2, Object.class);
                return true;
            } catch (Throwable th) {
                s4.X(th);
                return false;
            }
        }

        public boolean B() {
            Unsafe unsafe = this.f87111a;
            if (unsafe == null) {
                return false;
            }
            try {
                Class<?> cls = unsafe.getClass();
                cls.getMethod("objectFieldOffset", Field.class);
                cls.getMethod("getLong", Object.class, Long.TYPE);
                return s4.o() != null;
            } catch (Throwable th) {
                s4.X(th);
                return false;
            }
        }

        public final int a(Class<?> clazz) {
            return this.f87111a.arrayBaseOffset(clazz);
        }

        public final int b(Class<?> clazz) {
            return this.f87111a.arrayIndexScale(clazz);
        }

        public abstract void c(long srcOffset, byte[] target, long targetIndex, long length);

        public abstract void d(byte[] src, long srcIndex, long targetOffset, long length);

        public abstract boolean e(Object target, long offset);

        public abstract byte f(long address);

        public abstract byte g(Object target, long offset);

        public abstract double h(Object target, long offset);

        public abstract float i(Object target, long offset);

        public abstract int j(long address);

        public final int k(Object target, long offset) {
            return this.f87111a.getInt(target, offset);
        }

        public abstract long l(long address);

        public final long m(Object target, long offset) {
            return this.f87111a.getLong(target, offset);
        }

        public final Object n(Object target, long offset) {
            return this.f87111a.getObject(target, offset);
        }

        public abstract Object o(Field field);

        public final long p(Field field) {
            return this.f87111a.objectFieldOffset(field);
        }

        public abstract void q(Object target, long offset, boolean value);

        public abstract void r(long address, byte value);

        public abstract void s(Object target, long offset, byte value);

        public abstract void t(Object target, long offset, double value);

        public abstract void u(Object target, long offset, float value);

        public abstract void v(long address, int value);

        public final void w(Object target, long offset, int value) {
            this.f87111a.putInt(target, offset, value);
        }

        public abstract void x(long address, long value);

        public final void y(Object target, long offset, long value) {
            this.f87111a.putLong(target, offset, value);
        }

        public final void z(Object target, long offset, Object value) {
            this.f87111a.putObject(target, offset, value);
        }
    }

    static {
        long jM = m(byte[].class);
        f87092h = jM;
        f87093i = m(boolean[].class);
        f87094j = n(boolean[].class);
        f87095k = m(int[].class);
        f87096l = n(int[].class);
        f87097m = m(long[].class);
        f87098n = n(long[].class);
        f87099o = m(float[].class);
        f87100p = n(float[].class);
        f87101q = m(double[].class);
        f87102r = n(double[].class);
        f87103s = m(Object[].class);
        f87104t = n(Object[].class);
        f87105u = u(o());
        f87108x = (int) (jM & 7);
        f87109y = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
    }

    private s4() {
    }

    static byte A(long address) {
        return f87089e.f(address);
    }

    static byte B(Object target, long offset) {
        return f87089e.g(target, offset);
    }

    static byte C(byte[] target, long index) {
        return f87089e.g(target, f87092h + index);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static byte D(Object target, long offset) {
        return (byte) ((f87089e.k(target, (-4) & offset) >>> ((int) (((~offset) & 3) << 3))) & 255);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static byte E(Object target, long offset) {
        return (byte) ((f87089e.k(target, (-4) & offset) >>> ((int) ((offset & 3) << 3))) & 255);
    }

    static double F(Object target, long offset) {
        return f87089e.h(target, offset);
    }

    static double G(double[] target, long index) {
        return f87089e.h(target, (index * f87102r) + f87101q);
    }

    static float H(Object target, long offset) {
        return f87089e.i(target, offset);
    }

    static float I(float[] target, long index) {
        return f87089e.i(target, (index * f87100p) + f87099o);
    }

    static int J(long address) {
        return f87089e.j(address);
    }

    static int K(Object target, long offset) {
        return f87089e.k(target, offset);
    }

    static int L(int[] target, long index) {
        return f87089e.k(target, (index * f87096l) + f87095k);
    }

    static long M(long address) {
        return f87089e.l(address);
    }

    static long N(Object target, long offset) {
        return f87089e.m(target, offset);
    }

    static long O(long[] target, long index) {
        return f87089e.m(target, (index * f87098n) + f87097m);
    }

    private static e P() {
        Unsafe unsafe = f87085a;
        if (unsafe == null) {
            return null;
        }
        if (!com.google.crypto.tink.shaded.protobuf.e.c()) {
            return new d(unsafe);
        }
        if (f87087c) {
            return new c(unsafe);
        }
        if (f87088d) {
            return new b(unsafe);
        }
        return null;
    }

    static Object Q(Object target, long offset) {
        return f87089e.n(target, offset);
    }

    static Object R(Object[] target, long index) {
        return f87089e.n(target, (index * f87104t) + f87103s);
    }

    static Object S(Field field) {
        return f87089e.o(field);
    }

    static Unsafe T() {
        try {
            return (Unsafe) AccessController.doPrivileged(new a());
        } catch (Throwable unused) {
            return null;
        }
    }

    static boolean U() {
        return f87091g;
    }

    static boolean V() {
        return f87090f;
    }

    static boolean W() {
        return f87087c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void X(Throwable e10) {
        Logger.getLogger(s4.class.getName()).log(Level.WARNING, "platform method missing - proto runtime falling back to safer methods: " + e10);
    }

    static int Y(byte[] left, int leftOff, byte[] right, int rightOff, int length) {
        if (leftOff < 0 || rightOff < 0 || length < 0 || leftOff + length > left.length || rightOff + length > right.length) {
            throw new IndexOutOfBoundsException();
        }
        int i10 = 0;
        if (f87091g) {
            for (int i11 = (f87108x + leftOff) & 7; i10 < length && (i11 & 7) != 0; i11++) {
                if (left[leftOff + i10] != right[rightOff + i10]) {
                    return i10;
                }
                i10++;
            }
            int i12 = ((length - i10) & (-8)) + i10;
            while (i10 < i12) {
                long j10 = f87092h;
                long j11 = i10;
                e eVar = f87089e;
                long jM = eVar.m(left, ((long) leftOff) + j10 + j11);
                long jM2 = eVar.m(right, j10 + ((long) rightOff) + j11);
                if (jM != jM2) {
                    return i10 + v(jM, jM2);
                }
                i10 += 8;
            }
        }
        while (i10 < length) {
            if (left[leftOff + i10] != right[rightOff + i10]) {
                return i10;
            }
            i10++;
        }
        return -1;
    }

    static long Z(Field field) {
        return f87089e.p(field);
    }

    static void a0(Object target, long offset, boolean value) {
        f87089e.q(target, offset, value);
    }

    static void b0(boolean[] target, long index, boolean value) {
        f87089e.q(target, (index * f87094j) + f87093i, value);
    }

    private static void c0(Object obj, long j10, boolean z10) {
        h0(obj, j10, z10 ? (byte) 1 : (byte) 0);
    }

    private static void d0(Object obj, long j10, boolean z10) {
        i0(obj, j10, z10 ? (byte) 1 : (byte) 0);
    }

    static void e0(long address, byte value) {
        f87089e.r(address, value);
    }

    static void f0(Object target, long offset, byte value) {
        f87089e.s(target, offset, value);
    }

    static void g0(byte[] target, long index, byte value) {
        f87089e.s(target, f87092h + index, value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void h0(Object target, long offset, byte value) {
        long j10 = (-4) & offset;
        int iK = f87089e.k(target, j10);
        int i10 = ((~((int) offset)) & 3) << 3;
        o0(target, j10, ((255 & value) << i10) | (iK & (~(255 << i10))));
    }

    static void i(Object obj, long j10, boolean z10) {
        h0(obj, j10, z10 ? (byte) 1 : (byte) 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void i0(Object target, long offset, byte value) {
        long j10 = (-4) & offset;
        int i10 = (((int) offset) & 3) << 3;
        o0(target, j10, ((255 & value) << i10) | (f87089e.k(target, j10) & (~(255 << i10))));
    }

    static void j(Object obj, long j10, boolean z10) {
        i0(obj, j10, z10 ? (byte) 1 : (byte) 0);
    }

    static void j0(Object target, long offset, double value) {
        f87089e.t(target, offset, value);
    }

    static long k(ByteBuffer buffer) {
        return f87089e.m(buffer, f87105u);
    }

    static void k0(double[] target, long index, double value) {
        f87089e.t(target, (index * f87102r) + f87101q, value);
    }

    static <T> T l(Class<T> cls) {
        try {
            return (T) f87085a.allocateInstance(cls);
        } catch (InstantiationException e10) {
            throw new IllegalStateException(e10);
        }
    }

    static void l0(Object target, long offset, float value) {
        f87089e.u(target, offset, value);
    }

    private static int m(Class<?> clazz) {
        if (f87091g) {
            return f87089e.a(clazz);
        }
        return -1;
    }

    static void m0(float[] target, long index, float value) {
        f87089e.u(target, (index * f87100p) + f87099o, value);
    }

    private static int n(Class<?> clazz) {
        if (f87091g) {
            return f87089e.b(clazz);
        }
        return -1;
    }

    static void n0(long address, int value) {
        f87089e.v(address, value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Field o() {
        Field fieldT;
        if (com.google.crypto.tink.shaded.protobuf.e.c() && (fieldT = t(Buffer.class, "effectiveDirectAddress")) != null) {
            return fieldT;
        }
        Field fieldT2 = t(Buffer.class, "address");
        if (fieldT2 == null || fieldT2.getType() != Long.TYPE) {
            return null;
        }
        return fieldT2;
    }

    static void o0(Object target, long offset, int value) {
        f87089e.w(target, offset, value);
    }

    static void p(long srcOffset, byte[] target, long targetIndex, long length) {
        f87089e.c(srcOffset, target, targetIndex, length);
    }

    static void p0(int[] target, long index, int value) {
        f87089e.w(target, (index * f87096l) + f87095k, value);
    }

    static void q(byte[] src, long srcIndex, long targetOffset, long length) {
        f87089e.d(src, srcIndex, targetOffset, length);
    }

    static void q0(long address, long value) {
        f87089e.x(address, value);
    }

    static void r(byte[] src, long srcIndex, byte[] target, long targetIndex, long length) {
        System.arraycopy(src, (int) srcIndex, target, (int) targetIndex, (int) length);
    }

    static void r0(Object target, long offset, long value) {
        f87089e.y(target, offset, value);
    }

    static boolean s(Class<?> addressClass) {
        if (!com.google.crypto.tink.shaded.protobuf.e.c()) {
            return false;
        }
        try {
            Class<?> cls = f87086b;
            Class cls2 = Boolean.TYPE;
            cls.getMethod("peekLong", addressClass, cls2);
            cls.getMethod("pokeLong", addressClass, Long.TYPE, cls2);
            Class cls3 = Integer.TYPE;
            cls.getMethod("pokeInt", addressClass, cls3, cls2);
            cls.getMethod("peekInt", addressClass, cls2);
            cls.getMethod("pokeByte", addressClass, Byte.TYPE);
            cls.getMethod("peekByte", addressClass);
            cls.getMethod("pokeByteArray", addressClass, byte[].class, cls3, cls3);
            cls.getMethod("peekByteArray", addressClass, byte[].class, cls3, cls3);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    static void s0(long[] target, long index, long value) {
        f87089e.y(target, (index * f87098n) + f87097m, value);
    }

    private static Field t(Class<?> clazz, String fieldName) {
        try {
            return clazz.getDeclaredField(fieldName);
        } catch (Throwable unused) {
            return null;
        }
    }

    static void t0(Object target, long offset, Object value) {
        f87089e.z(target, offset, value);
    }

    private static long u(Field field) {
        e eVar;
        if (field == null || (eVar = f87089e) == null) {
            return -1L;
        }
        return eVar.p(field);
    }

    static void u0(Object[] target, long index, Object value) {
        f87089e.z(target, (index * f87104t) + f87103s, value);
    }

    private static int v(long left, long right) {
        return (f87109y ? Long.numberOfLeadingZeros(left ^ right) : Long.numberOfTrailingZeros(left ^ right)) >> 3;
    }

    private static boolean v0() {
        e eVar = f87089e;
        if (eVar == null) {
            return false;
        }
        return eVar.A();
    }

    static boolean w(Object target, long offset) {
        return f87089e.e(target, offset);
    }

    private static boolean w0() {
        e eVar = f87089e;
        if (eVar == null) {
            return false;
        }
        return eVar.B();
    }

    static boolean x(boolean[] target, long index) {
        return f87089e.e(target, (index * f87094j) + f87093i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean y(Object target, long offset) {
        return D(target, offset) != 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean z(Object target, long offset) {
        return E(target, offset) != 0;
    }
}