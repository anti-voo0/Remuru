package androidx.compose.foundation.shape;

import androidx.annotation.g0;
import androidx.compose.foundation.shape.o;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: AbsoluteCutCornerShape.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0010\u001a'\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0015\u0010\t\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\n\u001a\u0015\u0010\r\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000e\u001a\u0015\u0010\u0001\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u0003¢\u0006\u0004\b\u0001\u0010\u000e\u001a\u0015\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012\u001a5\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0013\u001a\u00020\u000b2\b\b\u0002\u0010\u0014\u001a\u00020\u000b2\b\b\u0002\u0010\u0015\u001a\u00020\u000b2\b\b\u0002\u0010\u0016\u001a\u00020\u000b¢\u0006\u0004\b\u0017\u0010\u0018\u001a5\u0010\u0002\u001a\u00020\u00002\b\b\u0002\u0010\u0013\u001a\u00020\u00032\b\b\u0002\u0010\u0014\u001a\u00020\u00032\b\b\u0002\u0010\u0015\u001a\u00020\u00032\b\b\u0002\u0010\u0016\u001a\u00020\u0003¢\u0006\u0004\b\u0002\u0010\u0018\u001a5\u0010\u001d\u001a\u00020\u00002\b\b\u0003\u0010\u0019\u001a\u00020\u000f2\b\b\u0003\u0010\u001a\u001a\u00020\u000f2\b\b\u0003\u0010\u001b\u001a\u00020\u000f2\b\b\u0003\u0010\u001c\u001a\u00020\u000f¢\u0006\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Landroidx/compose/foundation/shape/a;", "a", "b", "", "t", "k", "(Landroidx/compose/foundation/shape/a;Landroidx/compose/foundation/shape/a;F)Landroidx/compose/foundation/shape/a;", "Landroidx/compose/foundation/shape/f;", "corner", "e", "(Landroidx/compose/foundation/shape/f;)Landroidx/compose/foundation/shape/a;", "Landroidx/compose/ui/unit/i;", "size", "h", "(F)Landroidx/compose/foundation/shape/a;", "", "percent", "c", "(I)Landroidx/compose/foundation/shape/a;", "topLeft", "topRight", "bottomRight", "bottomLeft", "i", "(FFFF)Landroidx/compose/foundation/shape/a;", "topLeftPercent", "topRightPercent", "bottomRightPercent", "bottomLeftPercent", "d", "(IIII)Landroidx/compose/foundation/shape/a;", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAbsoluteCutCornerShape.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AbsoluteCutCornerShape.kt\nandroidx/compose/foundation/shape/AbsoluteCutCornerShapeKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,227:1\n118#2:228\n118#2:229\n118#2:230\n118#2:231\n*S KotlinDebug\n*F\n+ 1 AbsoluteCutCornerShape.kt\nandroidx/compose/foundation/shape/AbsoluteCutCornerShapeKt\n*L\n177#1:228\n178#1:229\n179#1:230\n180#1:231\n*E\n"})
public final class b {
    @qd.l
    public static final a a(float f10) {
        m mVar = new m(f10);
        return new a(mVar, mVar, mVar, mVar);
    }

    @qd.l
    public static final a b(float f10, float f11, float f12, float f13) {
        return new a(new m(f10), new m(f11), new m(f12), new m(f13));
    }

    @qd.l
    public static final a c(int i10) {
        f fVarB = g.b(i10);
        return new a(fVarB, fVarB, fVarB, fVarB);
    }

    @qd.l
    public static final a d(@g0(from = 0, to = 100) int i10, @g0(from = 0, to = 100) int i11, @g0(from = 0, to = 100) int i12, @g0(from = 0, to = 100) int i13) {
        return new a(g.b(i10), g.b(i11), g.b(i12), g.b(i13));
    }

    @qd.l
    public static final a e(@qd.l f fVar) {
        return new a(fVar, fVar, fVar, fVar);
    }

    public static /* synthetic */ a f(float f10, float f11, float f12, float f13, int i10, Object obj) {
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

    public static /* synthetic */ a g(int i10, int i11, int i12, int i13, int i14, Object obj) {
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
    public static final a h(float f10) {
        f fVarC = g.c(f10);
        return new a(fVarC, fVarC, fVarC, fVarC);
    }

    @qd.l
    public static final a i(float f10, float f11, float f12, float f13) {
        return new a(g.c(f10), g.c(f11), g.c(f12), g.c(f13));
    }

    public static a j(float f10, float f11, float f12, float f13, int i10, Object obj) {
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
    public static final a k(@qd.l a aVar, @qd.l a aVar2, float f10) {
        return new a(o.l(aVar.j(), aVar2.j(), f10), new o.a(aVar.i(), aVar2.i(), f10), new o.a(aVar.g(), aVar2.g(), f10), new o.a(aVar.h(), aVar2.h(), f10));
    }
}