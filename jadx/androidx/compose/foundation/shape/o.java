package androidx.compose.foundation.shape;

import androidx.annotation.g0;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: RoundedCornerShape.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0014\u001a'\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a'\u0010\b\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u0015\u0010\u000b\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a\u0015\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0015\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u0003¢\u0006\u0004\b\u0001\u0010\u0010\u001a\u0015\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014\u001a5\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0015\u001a\u00020\r2\b\b\u0002\u0010\u0016\u001a\u00020\r2\b\b\u0002\u0010\u0017\u001a\u00020\r2\b\b\u0002\u0010\u0018\u001a\u00020\r¢\u0006\u0004\b\u0019\u0010\u001a\u001a5\u0010\u0002\u001a\u00020\u00002\b\b\u0002\u0010\u0015\u001a\u00020\u00032\b\b\u0002\u0010\u0016\u001a\u00020\u00032\b\b\u0002\u0010\u0017\u001a\u00020\u00032\b\b\u0002\u0010\u0018\u001a\u00020\u0003¢\u0006\u0004\b\u0002\u0010\u001a\u001a5\u0010\u001f\u001a\u00020\u00002\b\b\u0003\u0010\u001b\u001a\u00020\u00112\b\b\u0003\u0010\u001c\u001a\u00020\u00112\b\b\u0003\u0010\u001d\u001a\u00020\u00112\b\b\u0003\u0010\u001e\u001a\u00020\u0011¢\u0006\u0004\b\u001f\u0010 \"\u0017\u0010$\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\u0001\u0010!\u001a\u0004\b\"\u0010#¨\u0006%"}, d2 = {"Landroidx/compose/foundation/shape/n;", "a", "b", "", "t", "m", "(Landroidx/compose/foundation/shape/n;Landroidx/compose/foundation/shape/n;F)Landroidx/compose/foundation/shape/n;", "Landroidx/compose/foundation/shape/f;", "l", "(Landroidx/compose/foundation/shape/f;Landroidx/compose/foundation/shape/f;F)Landroidx/compose/foundation/shape/f;", "corner", "e", "(Landroidx/compose/foundation/shape/f;)Landroidx/compose/foundation/shape/n;", "Landroidx/compose/ui/unit/i;", "size", "h", "(F)Landroidx/compose/foundation/shape/n;", "", "percent", "c", "(I)Landroidx/compose/foundation/shape/n;", "topStart", "topEnd", "bottomEnd", "bottomStart", "i", "(FFFF)Landroidx/compose/foundation/shape/n;", "topStartPercent", "topEndPercent", "bottomEndPercent", "bottomStartPercent", "d", "(IIII)Landroidx/compose/foundation/shape/n;", "Landroidx/compose/foundation/shape/n;", "k", "()Landroidx/compose/foundation/shape/n;", "CircleShape", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRoundedCornerShape.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RoundedCornerShape.kt\nandroidx/compose/foundation/shape/RoundedCornerShapeKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,233:1\n118#2:234\n118#2:235\n118#2:236\n118#2:237\n*S KotlinDebug\n*F\n+ 1 RoundedCornerShape.kt\nandroidx/compose/foundation/shape/RoundedCornerShapeKt\n*L\n183#1:234\n184#1:235\n185#1:236\n186#1:237\n*E\n"})
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final n f12864a = c(50);

    /* JADX INFO: compiled from: RoundedCornerShape.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"androidx/compose/foundation/shape/o$a", "Landroidx/compose/foundation/shape/f;", "Lo0/n;", "shapeSize", "Landroidx/compose/ui/unit/e;", "density", "", "a", "(JLandroidx/compose/ui/unit/e;)F", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a implements f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ f f12865a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ f f12866b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ float f12867c;

        a(f fVar, f fVar2, float f10) {
            this.f12865a = fVar;
            this.f12866b = fVar2;
            this.f12867c = f10;
        }

        @Override // androidx.compose.foundation.shape.f
        public float a(long j10, androidx.compose.ui.unit.e eVar) {
            return androidx.compose.ui.util.f.r(this.f12865a.a(j10, eVar), this.f12866b.a(j10, eVar), this.f12867c);
        }
    }

    @qd.l
    public static final n a(float f10) {
        m mVar = new m(f10);
        return new n(mVar, mVar, mVar, mVar);
    }

    @qd.l
    public static final n b(float f10, float f11, float f12, float f13) {
        return new n(new m(f10), new m(f11), new m(f12), new m(f13));
    }

    @qd.l
    public static final n c(int i10) {
        f fVarB = g.b(i10);
        return new n(fVarB, fVarB, fVarB, fVarB);
    }

    @qd.l
    public static final n d(@g0(from = 0, to = 100) int i10, @g0(from = 0, to = 100) int i11, @g0(from = 0, to = 100) int i12, @g0(from = 0, to = 100) int i13) {
        return new n(g.b(i10), g.b(i11), g.b(i12), g.b(i13));
    }

    @qd.l
    public static final n e(@qd.l f fVar) {
        return new n(fVar, fVar, fVar, fVar);
    }

    public static /* synthetic */ n f(float f10, float f11, float f12, float f13, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = 0.0f;
        }
        if ((i10 & 2) != 0) {
            f11 = 0.0f;
        }
        if ((i10 & 4) != 0) {
            f12 = 0.0f;
        }
        if ((i10 & 8) != 0) {
            f13 = 0.0f;
        }
        return b(f10, f11, f12, f13);
    }

    public static /* synthetic */ n g(int i10, int i11, int i12, int i13, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            i10 = 0;
        }
        if ((i14 & 2) != 0) {
            i11 = 0;
        }
        if ((i14 & 4) != 0) {
            i12 = 0;
        }
        if ((i14 & 8) != 0) {
            i13 = 0;
        }
        return d(i10, i11, i12, i13);
    }

    @qd.l
    public static final n h(float f10) {
        f fVarC = g.c(f10);
        return new n(fVarC, fVarC, fVarC, fVarC);
    }

    @qd.l
    public static final n i(float f10, float f11, float f12, float f13) {
        return new n(g.c(f10), g.c(f11), g.c(f12), g.c(f13));
    }

    public static n j(float f10, float f11, float f12, float f13, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = 0;
        }
        if ((i10 & 2) != 0) {
            f11 = 0;
        }
        if ((i10 & 4) != 0) {
            f12 = 0;
        }
        if ((i10 & 8) != 0) {
            f13 = 0;
        }
        return i(f10, f11, f12, f13);
    }

    @qd.l
    public static final n k() {
        return f12864a;
    }

    @qd.l
    public static final f l(@qd.l f fVar, @qd.l f fVar2, float f10) {
        return new a(fVar, fVar2, f10);
    }

    @qd.l
    public static final n m(@qd.l n nVar, @qd.l n nVar2, float f10) {
        return new n(new a(nVar.j(), nVar2.j(), f10), new a(nVar.i(), nVar2.i(), f10), new a(nVar.g(), nVar2.g(), f10), new a(nVar.h(), nVar2.h(), f10));
    }
}