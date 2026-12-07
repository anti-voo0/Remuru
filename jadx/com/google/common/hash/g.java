package com.google.common.hash;

import androidx.camera.camera2.internal.i1;
import com.google.common.hash.h;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.OutputStream;
import java.io.Serializable;
import java.math.RoundingMode;
import java.util.Arrays;

/* JADX INFO: compiled from: BloomFilter.java */
/* JADX INFO: loaded from: classes4.dex */
@k
@com.google.common.annotations.a
public final class g<T> implements com.google.common.base.k0<T>, Serializable {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final long f84028e = 912559;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h.c f84029a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f84030b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final n<? super T> f84031c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final c f84032d;

    /* JADX INFO: compiled from: BloomFilter.java */
    private static class b<T> implements Serializable {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final long f84033e = 1;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final long[] f84034a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f84035b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final n<? super T> f84036c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final c f84037d;

        b(g<T> bf) {
            this.f84034a = h.c.i(((g) bf).f84029a.f84053a);
            this.f84035b = ((g) bf).f84030b;
            this.f84036c = ((g) bf).f84031c;
            this.f84037d = ((g) bf).f84032d;
        }

        Object a() {
            return new g(new h.c(this.f84034a), this.f84035b, this.f84036c, this.f84037d);
        }
    }

    /* JADX INFO: compiled from: BloomFilter.java */
    interface c extends Serializable {
        <T> boolean O2(@h0 T object, n<? super T> funnel, int numHashFunctions, h.c bits);

        int ordinal();

        <T> boolean w0(@h0 T object, n<? super T> funnel, int numHashFunctions, h.c bits);
    }

    public static <T> g<T> h(n<? super T> funnel, int expectedInsertions) {
        return j(funnel, expectedInsertions);
    }

    public static <T> g<T> i(n<? super T> funnel, int expectedInsertions, double fpp) {
        return l(funnel, expectedInsertions, fpp, h.MURMUR128_MITZ_64);
    }

    public static <T> g<T> j(n<? super T> funnel, long expectedInsertions) {
        return l(funnel, expectedInsertions, 0.03d, h.MURMUR128_MITZ_64);
    }

    public static <T> g<T> k(n<? super T> funnel, long expectedInsertions, double fpp) {
        return l(funnel, expectedInsertions, fpp, h.MURMUR128_MITZ_64);
    }

    @com.google.common.annotations.e
    static <T> g<T> l(n<? super T> funnel, long expectedInsertions, double fpp, c strategy) {
        funnel.getClass();
        com.google.common.base.j0.p(expectedInsertions >= 0, "Expected insertions (%s) must be >= 0", expectedInsertions);
        com.google.common.base.j0.u(fpp > 0.0d, "False positive probability (%s) must be > 0.0", Double.valueOf(fpp));
        com.google.common.base.j0.u(fpp < 1.0d, "False positive probability (%s) must be < 1.0", Double.valueOf(fpp));
        strategy.getClass();
        if (expectedInsertions == 0) {
            expectedInsertions = 1;
        }
        long jP = p(expectedInsertions, fpp);
        try {
            return new g<>(new h.c(jP), q(expectedInsertions, jP), funnel, strategy);
        } catch (IllegalArgumentException e10) {
            throw new IllegalArgumentException(androidx.compose.ui.input.pointer.v.a("Could not create BloomFilter of ", jP, " bits"), e10);
        }
    }

    @com.google.common.annotations.e
    static long p(long n10, double p10) {
        if (p10 == 0.0d) {
            p10 = Double.MIN_VALUE;
        }
        return (long) ((Math.log(p10) * (-n10)) / (Math.log(2.0d) * Math.log(2.0d)));
    }

    @com.google.common.annotations.e
    static int q(long n10, long m10) {
        return Math.max(1, (int) Math.round(Math.log(2.0d) * (m10 / n10)));
    }

    public static <T> g<T> t(InputStream in, n<? super T> funnel) throws IOException {
        int i10;
        int i11;
        com.google.common.base.j0.F(in, "InputStream");
        com.google.common.base.j0.F(funnel, "Funnel");
        int i12 = -1;
        try {
            try {
                DataInputStream dataInputStream = new DataInputStream(in);
                byte b10 = dataInputStream.readByte();
                try {
                    i11 = dataInputStream.readByte() & 255;
                    try {
                        i12 = dataInputStream.readInt();
                        h hVar = h.values()[b10];
                        h.c cVar = new h.c(com.google.common.math.h.d(i12, 64L));
                        for (int i13 = 0; i13 < i12; i13++) {
                            cVar.g(i13, dataInputStream.readLong());
                        }
                        return new g<>(cVar, i11, funnel, hVar);
                    } catch (Exception e10) {
                        e = e10;
                        int i14 = i12;
                        i12 = b10;
                        i10 = i14;
                        StringBuilder sbA = i1.a("Unable to deserialize BloomFilter from InputStream. strategyOrdinal: ", i12, " numHashFunctions: ", i11, " dataLength: ");
                        sbA.append(i10);
                        throw new IOException(sbA.toString(), e);
                    }
                } catch (Exception e11) {
                    e = e11;
                    i11 = -1;
                    i12 = b10;
                    i10 = -1;
                }
            } catch (IOException e12) {
                throw e12;
            }
        } catch (Exception e13) {
            e = e13;
            i10 = -1;
            i11 = -1;
        }
    }

    private void u(ObjectInputStream stream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    private Object v() {
        return new b(this);
    }

    @Override // com.google.common.base.k0
    @Deprecated
    public boolean apply(@h0 T input) {
        return o(input);
    }

    public long e() {
        double dB = this.f84029a.b();
        return com.google.common.math.c.q(((-Math.log1p(-(this.f84029a.a() / dB))) * dB) / ((double) this.f84030b), RoundingMode.HALF_UP);
    }

    @Override // com.google.common.base.k0
    public boolean equals(@tb.a Object object) {
        if (object == this) {
            return true;
        }
        if (object instanceof g) {
            g gVar = (g) object;
            if (this.f84030b == gVar.f84030b && this.f84031c.equals(gVar.f84031c) && this.f84029a.equals(gVar.f84029a) && this.f84032d.equals(gVar.f84032d)) {
                return true;
            }
        }
        return false;
    }

    @com.google.common.annotations.e
    long f() {
        return this.f84029a.b();
    }

    public g<T> g() {
        return new g<>(this.f84029a.c(), this.f84030b, this.f84031c, this.f84032d);
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f84030b), this.f84031c, this.f84032d, this.f84029a});
    }

    public double m() {
        return Math.pow(this.f84029a.a() / this.f84029a.b(), this.f84030b);
    }

    public boolean n(g<T> that) {
        that.getClass();
        return this != that && this.f84030b == that.f84030b && this.f84029a.b() == that.f84029a.b() && this.f84032d.equals(that.f84032d) && this.f84031c.equals(that.f84031c);
    }

    public boolean o(@h0 T object) {
        return this.f84032d.w0(object, this.f84031c, this.f84030b, this.f84029a);
    }

    @y5.a
    public boolean r(@h0 T object) {
        return this.f84032d.O2(object, this.f84031c, this.f84030b, this.f84029a);
    }

    public void s(g<T> that) {
        that.getClass();
        com.google.common.base.j0.e(this != that, "Cannot combine a BloomFilter with itself.");
        int i10 = this.f84030b;
        int i11 = that.f84030b;
        com.google.common.base.j0.m(i10 == i11, "BloomFilters must have the same number of hash functions (%s != %s)", i10, i11);
        com.google.common.base.j0.s(this.f84029a.b() == that.f84029a.b(), "BloomFilters must have the same size underlying bit arrays (%s != %s)", this.f84029a.b(), that.f84029a.b());
        com.google.common.base.j0.y(this.f84032d.equals(that.f84032d), "BloomFilters must have equal strategies (%s != %s)", this.f84032d, that.f84032d);
        com.google.common.base.j0.y(this.f84031c.equals(that.f84031c), "BloomFilters must have equal funnels (%s != %s)", this.f84031c, that.f84031c);
        this.f84029a.f(that.f84029a);
    }

    public void w(OutputStream out) throws IOException {
        DataOutputStream dataOutputStream = new DataOutputStream(out);
        dataOutputStream.writeByte(com.google.common.primitives.t.a(this.f84032d.ordinal()));
        dataOutputStream.writeByte(com.google.common.primitives.u.a(this.f84030b));
        dataOutputStream.writeInt(this.f84029a.f84053a.length());
        for (int i10 = 0; i10 < this.f84029a.f84053a.length(); i10++) {
            dataOutputStream.writeLong(this.f84029a.f84053a.get(i10));
        }
    }

    private g(h.c bits, int numHashFunctions, n<? super T> funnel, c strategy) {
        com.google.common.base.j0.k(numHashFunctions > 0, "numHashFunctions (%s) must be > 0", numHashFunctions);
        com.google.common.base.j0.k(numHashFunctions <= 255, "numHashFunctions (%s) must be <= 255", numHashFunctions);
        bits.getClass();
        this.f84029a = bits;
        this.f84030b = numHashFunctions;
        funnel.getClass();
        this.f84031c = funnel;
        strategy.getClass();
        this.f84032d = strategy;
    }
}