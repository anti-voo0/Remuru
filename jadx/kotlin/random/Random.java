package kotlin.random;

import androidx.camera.camera2.internal.i1;
import androidx.collection.j0;
import androidx.compose.runtime.collection.e;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.internal.PlatformImplementationsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.apache.commons.io.j;
import qd.l;

/* JADX INFO: compiled from: Random.kt */
/* JADX INFO: loaded from: classes7.dex */
@SinceKotlin(version = "1.3")
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\r\b'\u0018\u0000 .2\u00020\u0001:\u0001/B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\u0007J\u001f\u0010\r\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\u00192\u0006\u0010\n\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010\u001e\u001a\u00020\u00192\u0006\u0010\f\u001a\u00020\u00192\u0006\u0010\n\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b!\u0010\"J+\u0010'\u001a\u00020#2\u0006\u0010$\u001a\u00020#2\b\b\u0002\u0010%\u001a\u00020\u00042\b\b\u0002\u0010&\u001a\u00020\u0004H\u0016¢\u0006\u0004\b'\u0010(J\u0017\u0010)\u001a\u00020#2\u0006\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b)\u0010*J\u0017\u0010,\u001a\u00020#2\u0006\u0010+\u001a\u00020\u0004H\u0016¢\u0006\u0004\b,\u0010-¨\u00060"}, d2 = {"Lkotlin/random/Random;", "", "<init>", "()V", "", "bitCount", "b", "(I)I", "l", "()I", "until", "m", "from", "n", "(II)I", "", "o", "()J", "p", "(J)J", "q", "(JJ)J", "", "c", "()Z", "", "h", "()D", "i", "(D)D", "j", "(DD)D", "", "k", "()F", "", "array", "fromIndex", "toIndex", "f", "([BII)[B", "e", "([B)[B", "size", "d", "(I)[B", "a", "Default", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRandom.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Random.kt\nkotlin/random/Random\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,387:1\n1#2:388\n*E\n"})
public abstract class Random {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    public static final Default f108403a = new Default(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @l
    private static final Random f108404b = PlatformImplementationsKt.f108073a.b();

    /* JADX INFO: compiled from: Random.kt */
    @Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u000e\b\u0086\u0003\u0018\u00002\u00020\u00012\u00060\u0002j\u0002`\u0003:\u0001;B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\r\u001a\u00020\f2\n\u0010\u000b\u001a\u00060\tj\u0002`\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0016\u0010\u0012J\u001f\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u0015\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010\u001f\u001a\u00020\u001a2\u0006\u0010\u0017\u001a\u00020\u001a2\u0006\u0010\u0015\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b\"\u0010#J\u000f\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b%\u0010&J\u0017\u0010'\u001a\u00020$2\u0006\u0010\u0015\u001a\u00020$H\u0016¢\u0006\u0004\b'\u0010(J\u001f\u0010)\u001a\u00020$2\u0006\u0010\u0017\u001a\u00020$2\u0006\u0010\u0015\u001a\u00020$H\u0016¢\u0006\u0004\b)\u0010*J\u000f\u0010,\u001a\u00020+H\u0016¢\u0006\u0004\b,\u0010-J\u0017\u00100\u001a\u00020.2\u0006\u0010/\u001a\u00020.H\u0016¢\u0006\u0004\b0\u00101J\u0017\u00103\u001a\u00020.2\u0006\u00102\u001a\u00020\u000fH\u0016¢\u0006\u0004\b3\u00104J'\u00107\u001a\u00020.2\u0006\u0010/\u001a\u00020.2\u0006\u00105\u001a\u00020\u000f2\u0006\u00106\u001a\u00020\u000fH\u0016¢\u0006\u0004\b7\u00108R\u0014\u00109\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:¨\u0006<"}, d2 = {"Lkotlin/random/Random$Default;", "Lkotlin/random/Random;", "Ljava/io/Serializable;", "Lkotlin/io/Serializable;", "<init>", "()V", "", "s", "()Ljava/lang/Object;", "Ljava/io/ObjectInputStream;", "Lkotlin/internal/ReadObjectParameterType;", "input", "", "r", "(Ljava/io/ObjectInputStream;)V", "", "bitCount", "b", "(I)I", "l", "()I", "until", "m", "from", "n", "(II)I", "", "o", "()J", "p", "(J)J", "q", "(JJ)J", "", "c", "()Z", "", "h", "()D", "i", "(D)D", "j", "(DD)D", "", "k", "()F", "", "array", "e", "([B)[B", "size", "d", "(I)[B", "fromIndex", "toIndex", "f", "([BII)[B", "defaultRandom", "Lkotlin/random/Random;", "a", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Default extends Random implements Serializable {

        /* JADX INFO: compiled from: Random.kt */
        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\bÂ\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u000b\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"Lkotlin/random/Random$Default$a;", "Ljava/io/Serializable;", "Lkotlin/io/Serializable;", "<init>", "()V", "", "a", "()Ljava/lang/Object;", "", "b", "J", "serialVersionUID", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
        private static final class a implements Serializable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            @l
            public static final a f108405a = new a();

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private static final long f108406b = 0;

            private a() {
            }

            private final Object a() {
                return Random.f108403a;
            }
        }

        public /* synthetic */ Default(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final void r(ObjectInputStream objectInputStream) throws InvalidObjectException {
            throw new InvalidObjectException("Deserialization is supported via proxy only");
        }

        private final Object s() {
            return a.f108405a;
        }

        @Override // kotlin.random.Random
        public int b(int i10) {
            return Random.f108404b.b(i10);
        }

        @Override // kotlin.random.Random
        public boolean c() {
            return Random.f108404b.c();
        }

        @Override // kotlin.random.Random
        @l
        public byte[] d(int i10) {
            return Random.f108404b.d(i10);
        }

        @Override // kotlin.random.Random
        @l
        public byte[] e(@l byte[] array) {
            Intrinsics.p(array, "array");
            return Random.f108404b.e(array);
        }

        @Override // kotlin.random.Random
        @l
        public byte[] f(@l byte[] array, int i10, int i11) {
            Intrinsics.p(array, "array");
            return Random.f108404b.f(array, i10, i11);
        }

        @Override // kotlin.random.Random
        public double h() {
            return Random.f108404b.h();
        }

        @Override // kotlin.random.Random
        public double i(double d10) {
            return Random.f108404b.i(d10);
        }

        @Override // kotlin.random.Random
        public double j(double d10, double d11) {
            return Random.f108404b.j(d10, d11);
        }

        @Override // kotlin.random.Random
        public float k() {
            return Random.f108404b.k();
        }

        @Override // kotlin.random.Random
        public int l() {
            return Random.f108404b.l();
        }

        @Override // kotlin.random.Random
        public int m(int i10) {
            return Random.f108404b.m(i10);
        }

        @Override // kotlin.random.Random
        public int n(int i10, int i11) {
            return Random.f108404b.n(i10, i11);
        }

        @Override // kotlin.random.Random
        public long o() {
            return Random.f108404b.o();
        }

        @Override // kotlin.random.Random
        public long p(long j10) {
            return Random.f108404b.p(j10);
        }

        @Override // kotlin.random.Random
        public long q(long j10, long j11) {
            return Random.f108404b.q(j10, j11);
        }

        private Default() {
        }
    }

    public static /* synthetic */ byte[] g(Random random, byte[] bArr, int i10, int i11, int i12, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: nextBytes");
        }
        if ((i12 & 2) != 0) {
            i10 = 0;
        }
        if ((i12 & 4) != 0) {
            i11 = bArr.length;
        }
        return random.f(bArr, i10, i11);
    }

    public abstract int b(int i10);

    public boolean c() {
        return b(1) != 0;
    }

    @l
    public byte[] d(int i10) {
        return e(new byte[i10]);
    }

    @l
    public byte[] e(@l byte[] array) {
        Intrinsics.p(array, "array");
        return f(array, 0, array.length);
    }

    @l
    public byte[] f(@l byte[] array, int i10, int i11) {
        Intrinsics.p(array, "array");
        if (i10 < 0 || i10 > array.length || i11 < 0 || i11 > array.length) {
            throw new IllegalArgumentException(j0.a(i1.a("fromIndex (", i10, ") or toIndex (", i11, ") are out of range: 0.."), array.length, j.f116242a).toString());
        }
        if (i10 > i11) {
            throw new IllegalArgumentException(e.a("fromIndex (", i10, ") must be not greater than toIndex (", i11, ").").toString());
        }
        int i12 = (i11 - i10) / 4;
        for (int i13 = 0; i13 < i12; i13++) {
            int iL = l();
            array[i10] = (byte) iL;
            array[i10 + 1] = (byte) (iL >>> 8);
            array[i10 + 2] = (byte) (iL >>> 16);
            array[i10 + 3] = (byte) (iL >>> 24);
            i10 += 4;
        }
        int i14 = i11 - i10;
        int iB = b(i14 * 8);
        for (int i15 = 0; i15 < i14; i15++) {
            array[i10 + i15] = (byte) (iB >>> (i15 * 8));
        }
        return array;
    }

    public double h() {
        return PlatformRandomKt.d(b(26), b(27));
    }

    public double i(double d10) {
        return j(0.0d, d10);
    }

    public double j(double d10, double d11) {
        double dH;
        RandomKt.d(d10, d11);
        double d12 = d11 - d10;
        if (!Double.isInfinite(d12) || Math.abs(d10) > Double.MAX_VALUE || Math.abs(d11) > Double.MAX_VALUE) {
            dH = d10 + (h() * d12);
        } else {
            double d13 = 2;
            double dH2 = ((d11 / d13) - (d10 / d13)) * h();
            dH = d10 + dH2 + dH2;
        }
        return dH >= d11 ? Math.nextAfter(d11, Double.NEGATIVE_INFINITY) : dH;
    }

    public float k() {
        return b(24) / 1.6777216E7f;
    }

    public int l() {
        return b(32);
    }

    public int m(int i10) {
        return n(0, i10);
    }

    public int n(int i10, int i11) {
        int iL;
        int i12;
        int iB;
        RandomKt.e(i10, i11);
        int i13 = i11 - i10;
        if (i13 > 0 || i13 == Integer.MIN_VALUE) {
            if (((-i13) & i13) == i13) {
                iB = b(RandomKt.g(i13));
            } else {
                do {
                    iL = l() >>> 1;
                    i12 = iL % i13;
                } while ((i13 - 1) + (iL - i12) < 0);
                iB = i12;
            }
            return i10 + iB;
        }
        while (true) {
            int iL2 = l();
            if (i10 <= iL2 && iL2 < i11) {
                return iL2;
            }
        }
    }

    public long o() {
        return (((long) l()) << 32) + ((long) l());
    }

    public long p(long j10) {
        return q(0L, j10);
    }

    public long q(long j10, long j11) {
        long jO;
        long j12;
        long jB;
        int iL;
        RandomKt.f(j10, j11);
        long j13 = j11 - j10;
        if (j13 > 0) {
            if (((-j13) & j13) == j13) {
                int i10 = (int) j13;
                int i11 = (int) (j13 >>> 32);
                if (i10 != 0) {
                    iL = b(RandomKt.g(i10));
                } else if (i11 == 1) {
                    iL = l();
                } else {
                    jB = (((long) b(RandomKt.g(i11))) << 32) + (((long) l()) & 4294967295L);
                }
                jB = ((long) iL) & 4294967295L;
            } else {
                do {
                    jO = o() >>> 1;
                    j12 = jO % j13;
                } while ((j13 - 1) + (jO - j12) < 0);
                jB = j12;
            }
            return j10 + jB;
        }
        while (true) {
            long jO2 = o();
            if (j10 <= jO2 && jO2 < j11) {
                return jO2;
            }
        }
    }
}