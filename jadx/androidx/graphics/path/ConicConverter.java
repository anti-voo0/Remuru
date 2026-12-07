package androidx.graphics.path;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import qd.l;

/* JADX INFO: compiled from: ConicConverter.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u000f\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J8\u0010\f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0082 ¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\u0011J/\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0013\u0010\u0014R$\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00068\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0013\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\"\u0010\u001e\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u0016\u001a\u0004\b\u001b\u0010\u0018\"\u0004\b\u001c\u0010\u001dR\u0016\u0010 \u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001f¨\u0006!"}, d2 = {"Landroidx/graphics/path/ConicConverter;", "", "<init>", "()V", "", "conicPoints", "", "offset", "quadraticPoints", "", "weight", "tolerance", "internalConicToQuadratics", "([FI[FFF)I", "points", "", "e", "([FI)Z", "", "a", "([FFFI)V", "<set-?>", "I", "d", "()I", "quadraticCount", "b", "c", "g", "(I)V", "currentQuadratic", "[F", "quadraticData", "graphics-path_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ConicConverter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f46462a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f46463b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @l
    private float[] f46464c = new float[130];

    public static /* synthetic */ void b(ConicConverter conicConverter, float[] fArr, float f10, float f11, int i10, int i11, Object obj) {
        if ((i11 & 8) != 0) {
            i10 = 0;
        }
        conicConverter.a(fArr, f10, f11, i10);
    }

    public static /* synthetic */ boolean f(ConicConverter conicConverter, float[] fArr, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        return conicConverter.e(fArr, i10);
    }

    private final native int internalConicToQuadratics(float[] fArr, int i10, float[] fArr2, float f10, float f11);

    public final void a(@l float[] points, float f10, float f11, int i10) {
        Intrinsics.p(points, "points");
        int iInternalConicToQuadratics = internalConicToQuadratics(points, i10, this.f46464c, f10, f11);
        this.f46462a = iInternalConicToQuadratics;
        int i11 = (iInternalConicToQuadratics * 4) + 2;
        if (i11 > this.f46464c.length) {
            float[] fArr = new float[i11];
            this.f46464c = fArr;
            this.f46462a = internalConicToQuadratics(points, i10, fArr, f10, f11);
        }
        this.f46463b = 0;
    }

    public final int c() {
        return this.f46463b;
    }

    public final int d() {
        return this.f46462a;
    }

    public final boolean e(@l float[] points, int i10) {
        Intrinsics.p(points, "points");
        int i11 = this.f46463b;
        if (i11 >= this.f46462a) {
            return false;
        }
        int i12 = i11 * 4;
        float[] fArr = this.f46464c;
        points[i10] = fArr[i12];
        points[i10 + 1] = fArr[i12 + 1];
        points[i10 + 2] = fArr[i12 + 2];
        points[i10 + 3] = fArr[i12 + 3];
        points[i10 + 4] = fArr[i12 + 4];
        points[i10 + 5] = fArr[i12 + 5];
        this.f46463b = i11 + 1;
        return true;
    }

    public final void g(int i10) {
        this.f46463b = i10;
    }
}