package okhttp3.internal.http2;

import java.io.IOException;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import okio.m;
import okio.n;
import okio.o;
import org.objectweb.asm.w;

/* JADX INFO: compiled from: Huffman.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\tB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000f\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u000b¢\u0006\u0004\b\u0012\u0010\u0013J%\u0010\u0017\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001b\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u001aR\u0014\u0010\u001e\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u001dR\u0014\u0010!\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010 ¨\u0006\""}, d2 = {"Lokhttp3/internal/http2/j;", "", "<init>", "()V", "", "symbol", "code", "codeBitCount", "", "a", "(III)V", "Lokio/o;", "source", "Lokio/m;", "sink", "c", "(Lokio/o;Lokio/m;)V", "bytes", "d", "(Lokio/o;)I", "Lokio/n;", "", "byteCount", "b", "(Lokio/n;JLokio/m;)V", "", "[I", "CODES", "", "[B", "CODE_BIT_COUNTS", "Lokhttp3/internal/http2/j$a;", "Lokhttp3/internal/http2/j$a;", "root", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final j f115348a = new j();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private static final int[] f115349b = {8184, 8388568, 268435426, 268435427, 268435428, 268435429, 268435430, 268435431, 268435432, 16777194, 1073741820, 268435433, 268435434, 1073741821, 268435435, 268435436, 268435437, 268435438, 268435439, 268435440, 268435441, 268435442, 1073741822, 268435443, 268435444, 268435445, 268435446, 268435447, 268435448, 268435449, 268435450, 268435451, 20, 1016, 1017, 4090, 8185, 21, 248, 2042, 1018, 1019, 249, 2043, 250, 22, 23, 24, 0, 1, 2, 25, 26, 27, 28, 29, 30, 31, 92, 251, 32764, 32, 4091, 1020, 8186, 33, 93, 94, 95, 96, 97, 98, 99, 100, 101, 102, w.P1, 104, 105, w.S1, w.T1, 108, 109, w.W1, w.X1, w.Y1, w.Z1, w.f117640a2, 252, w.f117645b2, 253, 8187, 524272, 8188, 16380, 34, 32765, 3, 35, 4, 36, 5, 37, 38, 39, 6, 116, w.f117655d2, 40, 41, 42, 7, 43, w.f117660e2, 44, 8, 9, 45, w.f117665f2, 120, w.f117675h2, 122, w.f117685j2, 32766, 2044, 16381, 8189, 268435452, 1048550, 4194258, 1048551, 1048552, 4194259, 4194260, 4194261, 8388569, 4194262, 8388570, 8388571, 8388572, 8388573, 8388574, 16777195, 8388575, 16777196, 16777197, 4194263, 8388576, 16777198, 8388577, 8388578, 8388579, 8388580, 2097116, 4194264, 8388581, 4194265, 8388582, 8388583, 16777199, 4194266, 2097117, 1048553, 4194267, 4194268, 8388584, 8388585, 2097118, 8388586, 4194269, 4194270, 16777200, 2097119, 4194271, 8388587, 8388588, 2097120, 2097121, 4194272, 2097122, 8388589, 4194273, 8388590, 8388591, 1048554, 4194274, 4194275, 4194276, 8388592, 4194277, 4194278, 8388593, 67108832, 67108833, 1048555, 524273, 4194279, 8388594, 4194280, 33554412, 67108834, 67108835, 67108836, 134217694, 134217695, 67108837, 16777201, 33554413, 524274, 2097123, 67108838, 134217696, 134217697, 67108839, 134217698, 16777202, 2097124, 2097125, 67108840, 67108841, 268435453, 134217699, 134217700, 134217701, 1048556, 16777203, 1048557, 2097126, 4194281, 2097127, 2097128, 8388595, 4194282, 4194283, 33554414, 33554415, 16777204, 16777205, 67108842, 8388596, 67108843, 134217702, 67108844, 67108845, 134217703, 134217704, 134217705, 134217706, 134217707, 268435454, 134217708, 134217709, 134217710, 134217711, 134217712, 67108846};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private static final byte[] f115350c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private static final a f115351d;

    static {
        byte[] bArr = {13, com.google.common.base.c.A, com.google.common.base.c.F, com.google.common.base.c.F, com.google.common.base.c.F, com.google.common.base.c.F, com.google.common.base.c.F, com.google.common.base.c.F, com.google.common.base.c.F, com.google.common.base.c.B, com.google.common.base.c.H, com.google.common.base.c.F, com.google.common.base.c.F, com.google.common.base.c.H, com.google.common.base.c.F, com.google.common.base.c.F, com.google.common.base.c.F, com.google.common.base.c.F, com.google.common.base.c.F, com.google.common.base.c.F, com.google.common.base.c.F, com.google.common.base.c.F, com.google.common.base.c.H, com.google.common.base.c.F, com.google.common.base.c.F, com.google.common.base.c.F, com.google.common.base.c.F, com.google.common.base.c.F, com.google.common.base.c.F, com.google.common.base.c.F, com.google.common.base.c.F, com.google.common.base.c.F, 6, 10, 10, com.google.common.base.c.f81823n, 13, 6, 8, com.google.common.base.c.f81822m, 10, 10, 8, com.google.common.base.c.f81822m, 8, 6, 6, 6, 5, 5, 5, 6, 6, 6, 6, 6, 6, 6, 7, 8, com.google.common.base.c.f81826q, 6, com.google.common.base.c.f81823n, 10, 13, 6, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 8, 7, 8, 13, 19, 13, com.google.common.base.c.f81825p, 6, com.google.common.base.c.f81826q, 5, 6, 5, 6, 5, 6, 6, 6, 5, 7, 7, 6, 6, 6, 5, 6, 7, 6, 5, 5, 6, 7, 7, 7, 7, 7, com.google.common.base.c.f81826q, com.google.common.base.c.f81822m, com.google.common.base.c.f81825p, 13, com.google.common.base.c.F, com.google.common.base.c.f81833x, com.google.common.base.c.f81835z, com.google.common.base.c.f81833x, com.google.common.base.c.f81833x, com.google.common.base.c.f81835z, com.google.common.base.c.f81835z, com.google.common.base.c.f81835z, com.google.common.base.c.A, com.google.common.base.c.f81835z, com.google.common.base.c.A, com.google.common.base.c.A, com.google.common.base.c.A, com.google.common.base.c.A, com.google.common.base.c.A, com.google.common.base.c.B, com.google.common.base.c.A, com.google.common.base.c.B, com.google.common.base.c.B, com.google.common.base.c.f81835z, com.google.common.base.c.A, com.google.common.base.c.B, com.google.common.base.c.A, com.google.common.base.c.A, com.google.common.base.c.A, com.google.common.base.c.A, com.google.common.base.c.f81834y, com.google.common.base.c.f81835z, com.google.common.base.c.A, com.google.common.base.c.f81835z, com.google.common.base.c.A, com.google.common.base.c.A, com.google.common.base.c.B, com.google.common.base.c.f81835z, com.google.common.base.c.f81834y, com.google.common.base.c.f81833x, com.google.common.base.c.f81835z, com.google.common.base.c.f81835z, com.google.common.base.c.A, com.google.common.base.c.A, com.google.common.base.c.f81834y, com.google.common.base.c.A, com.google.common.base.c.f81835z, com.google.common.base.c.f81835z, com.google.common.base.c.B, com.google.common.base.c.f81834y, com.google.common.base.c.f81835z, com.google.common.base.c.A, com.google.common.base.c.A, com.google.common.base.c.f81834y, com.google.common.base.c.f81834y, com.google.common.base.c.f81835z, com.google.common.base.c.f81834y, com.google.common.base.c.A, com.google.common.base.c.f81835z, com.google.common.base.c.A, com.google.common.base.c.A, com.google.common.base.c.f81833x, com.google.common.base.c.f81835z, com.google.common.base.c.f81835z, com.google.common.base.c.f81835z, com.google.common.base.c.A, com.google.common.base.c.f81835z, com.google.common.base.c.f81835z, com.google.common.base.c.A, 26, 26, com.google.common.base.c.f81833x, 19, com.google.common.base.c.f81835z, com.google.common.base.c.A, com.google.common.base.c.f81835z, com.google.common.base.c.C, 26, 26, 26, 27, 27, 26, com.google.common.base.c.B, com.google.common.base.c.C, 19, com.google.common.base.c.f81834y, 26, 27, 27, 26, 27, com.google.common.base.c.B, com.google.common.base.c.f81834y, com.google.common.base.c.f81834y, 26, 26, com.google.common.base.c.F, 27, 27, 27, com.google.common.base.c.f81833x, com.google.common.base.c.B, com.google.common.base.c.f81833x, com.google.common.base.c.f81834y, com.google.common.base.c.f81835z, com.google.common.base.c.f81834y, com.google.common.base.c.f81834y, com.google.common.base.c.A, com.google.common.base.c.f81835z, com.google.common.base.c.f81835z, com.google.common.base.c.C, com.google.common.base.c.C, com.google.common.base.c.B, com.google.common.base.c.B, 26, com.google.common.base.c.A, 26, 27, 26, 26, 27, 27, 27, 27, 27, com.google.common.base.c.F, 27, 27, 27, 27, 27, 26};
        f115350c = bArr;
        f115351d = new a();
        int length = bArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            f115348a.a(i10, f115349b[i10], f115350c[i10]);
        }
    }

    private j() {
    }

    private final void a(int i10, int i11, int i12) {
        a aVar = new a(i10, i12);
        a aVar2 = f115351d;
        while (i12 > 8) {
            i12 -= 8;
            int i13 = (i11 >>> i12) & 255;
            a[] aVarArrA = aVar2.a();
            Intrinsics.m(aVarArrA);
            a aVar3 = aVarArrA[i13];
            if (aVar3 == null) {
                aVar3 = new a();
                aVarArrA[i13] = aVar3;
            }
            aVar2 = aVar3;
        }
        int i14 = 8 - i12;
        int i15 = (i11 << i14) & 255;
        a[] aVarArrA2 = aVar2.a();
        Intrinsics.m(aVarArrA2);
        ArraysKt.M1(aVarArrA2, aVar, i15, (1 << i14) + i15);
    }

    public final void b(@qd.l n source, long j10, @qd.l m sink) throws IOException {
        Intrinsics.p(source, "source");
        Intrinsics.p(sink, "sink");
        a aVar = f115351d;
        int iD = 0;
        int iC = 0;
        for (long j11 = 0; j11 < j10; j11++) {
            iD = (iD << 8) | gc.f.d(source.readByte(), 255);
            iC += 8;
            while (iC >= 8) {
                a[] aVarArrA = aVar.a();
                Intrinsics.m(aVarArrA);
                aVar = aVarArrA[(iD >>> (iC - 8)) & 255];
                Intrinsics.m(aVar);
                if (aVar.a() == null) {
                    sink.writeByte(aVar.b());
                    iC -= aVar.c();
                    aVar = f115351d;
                } else {
                    iC -= 8;
                }
            }
        }
        while (iC > 0) {
            a[] aVarArrA2 = aVar.a();
            Intrinsics.m(aVarArrA2);
            a aVar2 = aVarArrA2[(iD << (8 - iC)) & 255];
            Intrinsics.m(aVar2);
            if (aVar2.a() != null || aVar2.c() > iC) {
                return;
            }
            sink.writeByte(aVar2.b());
            iC -= aVar2.c();
            aVar = f115351d;
        }
    }

    public final void c(@qd.l o source, @qd.l m sink) throws IOException {
        Intrinsics.p(source, "source");
        Intrinsics.p(sink, "sink");
        int iS = source.s();
        long j10 = 0;
        int i10 = 0;
        for (int i11 = 0; i11 < iS; i11++) {
            int iD = gc.f.d(source.G(i11), 255);
            int i12 = f115349b[iD];
            byte b10 = f115350c[iD];
            j10 = (j10 << b10) | ((long) i12);
            i10 += b10;
            while (i10 >= 8) {
                i10 -= 8;
                sink.writeByte((int) (j10 >> i10));
            }
        }
        if (i10 > 0) {
            sink.writeByte((int) ((j10 << (8 - i10)) | (255 >>> i10)));
        }
    }

    public final int d(@qd.l o bytes) {
        Intrinsics.p(bytes, "bytes");
        int iS = bytes.s();
        long j10 = 0;
        for (int i10 = 0; i10 < iS; i10++) {
            j10 += (long) f115350c[gc.f.d(bytes.G(i10), 255)];
        }
        return (int) ((j10 + ((long) 7)) >> 3);
    }

    /* JADX INFO: compiled from: Huffman.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\n\b\u0002\u0018\u00002\u00020\u0001B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003B\u0019\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0002\u0010\u0007R!\u0010\f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0000\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\t\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\r\u0010\u000fR\u0017\u0010\u0011\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u000e\u001a\u0004\b\u0010\u0010\u000f¨\u0006\u0012"}, d2 = {"Lokhttp3/internal/http2/j$a;", "", "<init>", "()V", "", "symbol", "bits", "(II)V", "", "a", "[Lokhttp3/internal/http2/j$a;", "()[Lokhttp3/internal/http2/j$a;", "children", "b", "I", "()I", "c", "terminalBitCount", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.m
        private final a[] f115352a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f115353b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f115354c;

        public a() {
            this.f115352a = new a[256];
            this.f115353b = 0;
            this.f115354c = 0;
        }

        @qd.m
        public final a[] a() {
            return this.f115352a;
        }

        public final int b() {
            return this.f115353b;
        }

        public final int c() {
            return this.f115354c;
        }

        public a(int i10, int i11) {
            this.f115352a = null;
            this.f115353b = i10;
            int i12 = i11 & 7;
            this.f115354c = i12 == 0 ? 8 : i12;
        }
    }
}