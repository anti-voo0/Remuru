package com.google.common.hash;

import com.google.common.hash.p;
import java.security.Key;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.zip.Adler32;
import java.util.zip.CRC32;
import java.util.zip.Checksum;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: Hashing.java */
/* JADX INFO: loaded from: classes4.dex */
@k
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final int f84133a = (int) System.currentTimeMillis();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: Hashing.java */
    @y5.j
    static abstract class b implements w<Checksum> {
        private static final /* synthetic */ b[] $VALUES = c();
        public static final b ADLER_32;
        public static final b CRC_32;
        public final q hashFunction;

        /* JADX INFO: compiled from: Hashing.java */
        enum a extends b {
            a(String $enum$name, int $enum$ordinal, String toString) {
                super($enum$name, $enum$ordinal, toString);
            }

            public Checksum d() {
                return new CRC32();
            }

            @Override // com.google.common.base.s0
            public Object get() {
                return new CRC32();
            }
        }

        /* JADX INFO: renamed from: com.google.common.hash.s$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Hashing.java */
        enum C0891b extends b {
            C0891b(String $enum$name, int $enum$ordinal, String toString) {
                super($enum$name, $enum$ordinal, toString);
            }

            public Checksum d() {
                return new Adler32();
            }

            @Override // com.google.common.base.s0
            public Object get() {
                return new Adler32();
            }
        }

        static {
            CRC_32 = new a("CRC_32", 0, "Hashing.crc32()");
            ADLER_32 = new C0891b("ADLER_32", 1, "Hashing.adler32()");
        }

        private static /* synthetic */ b[] c() {
            return new b[]{CRC_32, ADLER_32};
        }

        public static b valueOf(String name) {
            return (b) Enum.valueOf(b.class, name);
        }

        public static b[] values() {
            return (b[]) $VALUES.clone();
        }

        private b(String $enum$name, int $enum$ordinal, String toString) {
            this.hashFunction = new com.google.common.hash.i(this, 32, toString);
        }
    }

    /* JADX INFO: compiled from: Hashing.java */
    private static final class c extends com.google.common.hash.b {
        public boolean equals(@tb.a Object object) {
            if (object instanceof c) {
                return Arrays.equals(this.f83990a, ((c) object).f83990a);
            }
            return false;
        }

        @Override // com.google.common.hash.q
        public int h() {
            int iH = 0;
            for (q qVar : this.f83990a) {
                iH += qVar.h();
            }
            return iH;
        }

        public int hashCode() {
            return Arrays.hashCode(this.f83990a);
        }

        @Override // com.google.common.hash.b
        p m(r[] hashers) {
            byte[] bArr = new byte[h() / 8];
            int iN = 0;
            for (r rVar : hashers) {
                p pVarN = rVar.n();
                iN += pVarN.n(bArr, iN, pVarN.d() / 8);
            }
            return p.h(bArr);
        }

        private c(q... functions) {
            super(functions);
            for (q qVar : functions) {
                com.google.common.base.j0.o(qVar.h() % 8 == 0, "the number of bits (%s) in hashFunction (%s) must be divisible by 8", qVar.h(), qVar);
            }
        }
    }

    /* JADX INFO: compiled from: Hashing.java */
    private static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f84134a;

        public d(long seed) {
            this.f84134a = seed;
        }

        public double a() {
            long j10 = (this.f84134a * 2862933555777941757L) + 1;
            this.f84134a = j10;
            return ((double) (((int) (j10 >>> 33)) + 1)) / 2.147483648E9d;
        }
    }

    /* JADX INFO: compiled from: Hashing.java */
    private static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final q f84135a = new e0("MD5", "Hashing.md5()");

        private e() {
        }
    }

    /* JADX INFO: compiled from: Hashing.java */
    private static class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final q f84136a = new e0("SHA-1", "Hashing.sha1()");

        private f() {
        }
    }

    /* JADX INFO: compiled from: Hashing.java */
    private static class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final q f84137a = new e0("SHA-256", "Hashing.sha256()");

        private g() {
        }
    }

    /* JADX INFO: compiled from: Hashing.java */
    private static class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final q f84138a = new e0("SHA-384", "Hashing.sha384()");

        private h() {
        }
    }

    /* JADX INFO: compiled from: Hashing.java */
    private static class i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final q f84139a = new e0("SHA-512", "Hashing.sha512()");

        private i() {
        }
    }

    private s() {
    }

    @Deprecated
    public static q A(int seed) {
        return new g0(seed, false);
    }

    public static q B() {
        return g0.f84039d;
    }

    public static q C(int seed) {
        return new g0(seed, true);
    }

    @Deprecated
    public static q D() {
        return f.f84136a;
    }

    public static q E() {
        return g.f84137a;
    }

    public static q F() {
        return h.f84138a;
    }

    public static q G() {
        return i.f84139a;
    }

    public static q H() {
        return j0.f84071e;
    }

    public static q I(long k02, long k12) {
        return new j0(2, 4, k02, k12);
    }

    public static q a() {
        return b.ADLER_32.hashFunction;
    }

    static int b(int bits) {
        com.google.common.base.j0.e(bits > 0, "Number of bits must be positive");
        return (bits + 31) & (-32);
    }

    public static p c(Iterable<p> hashCodes) {
        Iterator<p> it = hashCodes.iterator();
        com.google.common.base.j0.e(it.hasNext(), "Must be at least 1 hash code to combine.");
        int iD = it.next().d() / 8;
        byte[] bArr = new byte[iD];
        Iterator<p> it2 = hashCodes.iterator();
        while (it2.hasNext()) {
            byte[] bArrA = it2.next().a();
            com.google.common.base.j0.e(bArrA.length == iD, "All hashcodes must have the same bit length.");
            for (int i10 = 0; i10 < bArrA.length; i10++) {
                bArr[i10] = (byte) ((bArr[i10] * 37) ^ bArrA[i10]);
            }
        }
        return new p.a(bArr);
    }

    public static p d(Iterable<p> hashCodes) {
        Iterator<p> it = hashCodes.iterator();
        com.google.common.base.j0.e(it.hasNext(), "Must be at least 1 hash code to combine.");
        int iD = it.next().d() / 8;
        byte[] bArr = new byte[iD];
        Iterator<p> it2 = hashCodes.iterator();
        while (it2.hasNext()) {
            byte[] bArrA = it2.next().a();
            com.google.common.base.j0.e(bArrA.length == iD, "All hashcodes must have the same bit length.");
            for (int i10 = 0; i10 < bArrA.length; i10++) {
                bArr[i10] = (byte) (bArr[i10] + bArrA[i10]);
            }
        }
        return new p.a(bArr);
    }

    public static q e(q first, q second, q... rest) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(first);
        arrayList.add(second);
        Collections.addAll(arrayList, rest);
        return new c((q[]) arrayList.toArray(new q[0]));
    }

    public static q f(Iterable<q> hashFunctions) {
        hashFunctions.getClass();
        ArrayList arrayList = new ArrayList();
        Iterator<q> it = hashFunctions.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        com.google.common.base.j0.k(!arrayList.isEmpty(), "number of hash functions (%s) must be > 0", arrayList.size());
        return new c((q[]) arrayList.toArray(new q[0]));
    }

    public static int g(long input, int buckets) {
        int i10 = 0;
        com.google.common.base.j0.k(buckets > 0, "buckets must be positive: %s", buckets);
        d dVar = new d(input);
        while (true) {
            int iA = (int) (((double) (i10 + 1)) / dVar.a());
            if (iA < 0 || iA >= buckets) {
                break;
            }
            i10 = iA;
        }
        return i10;
    }

    public static int h(p hashCode, int buckets) {
        return g(hashCode.m(), buckets);
    }

    public static q i() {
        return b.CRC_32.hashFunction;
    }

    public static q j() {
        return j.f84061a;
    }

    public static q k() {
        return l.f84112a;
    }

    public static q l() {
        return m.f84116a;
    }

    public static q m(int minimumBits) {
        int iB = b(minimumBits);
        if (iB == 32) {
            return g0.f84040e;
        }
        if (iB <= 128) {
            return f0.f84019c;
        }
        int i10 = (iB + 127) / 128;
        q[] qVarArr = new q[i10];
        qVarArr[0] = f0.f84019c;
        int i11 = f84133a;
        for (int i12 = 1; i12 < i10; i12++) {
            i11 += 1500450271;
            qVarArr[i12] = new f0(i11);
        }
        return new c(qVarArr);
    }

    public static q n(Key key) {
        return new d0("HmacMD5", key, v("hmacMd5", key));
    }

    public static q o(byte[] key) {
        key.getClass();
        return n(new SecretKeySpec(key, "HmacMD5"));
    }

    public static q p(Key key) {
        return new d0("HmacSHA1", key, v("hmacSha1", key));
    }

    public static q q(byte[] key) {
        key.getClass();
        return p(new SecretKeySpec(key, "HmacSHA1"));
    }

    public static q r(Key key) {
        return new d0("HmacSHA256", key, v("hmacSha256", key));
    }

    public static q s(byte[] key) {
        key.getClass();
        return r(new SecretKeySpec(key, "HmacSHA256"));
    }

    public static q t(Key key) {
        return new d0("HmacSHA512", key, v("hmacSha512", key));
    }

    public static q u(byte[] key) {
        key.getClass();
        return t(new SecretKeySpec(key, "HmacSHA512"));
    }

    private static String v(String methodName, Key key) {
        StringBuilder sbA = androidx.appcompat.view.g.a("Hashing.", methodName, "(Key[algorithm=");
        sbA.append(key.getAlgorithm());
        sbA.append(", format=");
        sbA.append(key.getFormat());
        sbA.append("])");
        return sbA.toString();
    }

    @Deprecated
    public static q w() {
        return e.f84135a;
    }

    public static q x() {
        return f0.f84018b;
    }

    public static q y(int seed) {
        return new f0(seed);
    }

    @Deprecated
    public static q z() {
        return g0.f84038c;
    }
}