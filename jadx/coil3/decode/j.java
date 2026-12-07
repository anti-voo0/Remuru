package coil3.decode;

import coil3.size.a;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: DecodeUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J7\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000b\u0010\fJ7\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ7\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00102\u0006\u0010\u0006\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\u00102\u0006\u0010\b\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u0011\u0010\u0012J7\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u0013\u0010\u0014J7\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u0015H\u0007¢\u0006\u0004\b\u0019\u0010\u001aJ\u001b\u0010\u001c\u001a\u00020\u0004*\u00020\u001b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lcoil3/decode/j;", "", "<init>", "()V", "", "srcWidth", "srcHeight", "dstWidth", "dstHeight", "Lcoil3/size/f;", "scale", "a", "(IIIILcoil3/size/f;)I", "", "d", "(IIIILcoil3/size/f;)D", "", "e", "(FFFFLcoil3/size/f;)F", "c", "(DDDDLcoil3/size/f;)D", "Lcoil3/size/i;", "targetSize", "maxSize", "Lcoil3/util/t;", "b", "(IILcoil3/size/i;Lcoil3/size/f;Lcoil3/size/i;)J", "Lcoil3/size/a;", "f", "(Lcoil3/size/a;Lcoil3/size/f;)I", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDecodeUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DecodeUtils.kt\ncoil3/decode/DecodeUtils\n+ 2 Dimension.kt\ncoil3/size/DimensionKt\n*L\n1#1,129:1\n43#2:130\n*S KotlinDebug\n*F\n+ 1 DecodeUtils.kt\ncoil3/decode/DecodeUtils\n*L\n122#1:130\n*E\n"})
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final j f68918a = new j();

    /* JADX INFO: compiled from: DecodeUtils.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f68919a;

        static {
            int[] iArr = new int[coil3.size.f.values().length];
            try {
                iArr[coil3.size.f.FILL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[coil3.size.f.FIT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f68919a = iArr;
        }
    }

    private j() {
    }

    @JvmStatic
    public static final int a(int i10, int i11, int i12, int i13, @qd.l coil3.size.f fVar) {
        int iMin;
        int iHighestOneBit = Integer.highestOneBit(i10 / i12);
        int iHighestOneBit2 = Integer.highestOneBit(i11 / i13);
        int i14 = a.f68919a[fVar.ordinal()];
        if (i14 == 1) {
            iMin = Math.min(iHighestOneBit, iHighestOneBit2);
        } else {
            if (i14 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            iMin = Math.max(iHighestOneBit, iHighestOneBit2);
        }
        if (iMin < 1) {
            return 1;
        }
        return iMin;
    }

    @j4.b
    @JvmStatic
    public static final long b(int i10, int i11, @qd.l coil3.size.i iVar, @qd.l coil3.size.f fVar, @qd.l coil3.size.i iVar2) {
        int iH;
        int iH2;
        if (!Intrinsics.g(iVar, coil3.size.i.f69563d)) {
            j jVar = f68918a;
            int iF = jVar.f(iVar.f(), fVar);
            i11 = jVar.f(iVar.e(), fVar);
            i10 = iF;
        }
        if ((iVar2.f() instanceof a.C0700a) && !coil3.util.j0.o(i10) && i10 > (iH2 = ((a.C0700a) iVar2.f()).h())) {
            i10 = iH2;
        }
        if ((iVar2.e() instanceof a.C0700a) && !coil3.util.j0.o(i11) && i11 > (iH = ((a.C0700a) iVar2.e()).h())) {
            i11 = iH;
        }
        return coil3.util.t.b(i10, i11);
    }

    @JvmStatic
    public static final double c(double d10, double d11, double d12, double d13, @qd.l coil3.size.f fVar) {
        double d14 = d12 / d10;
        double d15 = d13 / d11;
        int i10 = a.f68919a[fVar.ordinal()];
        if (i10 == 1) {
            return Math.max(d14, d15);
        }
        if (i10 == 2) {
            return Math.min(d14, d15);
        }
        throw new NoWhenBranchMatchedException();
    }

    @JvmStatic
    public static final double d(int i10, int i11, int i12, int i13, @qd.l coil3.size.f fVar) {
        double d10 = ((double) i12) / ((double) i10);
        double d11 = ((double) i13) / ((double) i11);
        int i14 = a.f68919a[fVar.ordinal()];
        if (i14 == 1) {
            return Math.max(d10, d11);
        }
        if (i14 == 2) {
            return Math.min(d10, d11);
        }
        throw new NoWhenBranchMatchedException();
    }

    @JvmStatic
    public static final float e(float f10, float f11, float f12, float f13, @qd.l coil3.size.f fVar) {
        float f14 = f12 / f10;
        float f15 = f13 / f11;
        int i10 = a.f68919a[fVar.ordinal()];
        if (i10 == 1) {
            return Math.max(f14, f15);
        }
        if (i10 == 2) {
            return Math.min(f14, f15);
        }
        throw new NoWhenBranchMatchedException();
    }

    private final int f(coil3.size.a aVar, coil3.size.f fVar) {
        if (aVar instanceof a.C0700a) {
            return ((a.C0700a) aVar).h();
        }
        int i10 = a.f68919a[fVar.ordinal()];
        if (i10 == 1) {
            return Integer.MIN_VALUE;
        }
        if (i10 == 2) {
            return Integer.MAX_VALUE;
        }
        throw new NoWhenBranchMatchedException();
    }
}