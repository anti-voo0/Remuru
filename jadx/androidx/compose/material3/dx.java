package androidx.compose.material3;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.JvmName;

/* JADX INFO: compiled from: Shapes.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u001a\u001d\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001d\u0010\u0006\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0006\u0010\u0004\u001a\u001d\u0010\b\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\u0007\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\b\u0010\u0004\u001a\u001d\u0010\n\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\t\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\n\u0010\u0004\u001a\u001b\u0010\u000f\u001a\u00020\u000e*\u00020\u000b2\u0006\u0010\r\u001a\u00020\fH\u0000¢\u0006\u0004\b\u000f\u0010\u0010\" \u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00118\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0018\u0010\r\u001a\u00020\u000e*\u00020\f8AX\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Landroidx/compose/foundation/shape/e;", "Landroidx/compose/foundation/shape/f;", "bottomSize", "l", "(Landroidx/compose/foundation/shape/e;Landroidx/compose/foundation/shape/f;)Landroidx/compose/foundation/shape/e;", "topSize", "c", "endSize", "j", "startSize", "e", "Landroidx/compose/material3/bx;", "Lc0/j2;", "value", "Landroidx/compose/ui/graphics/j5;", "g", "(Landroidx/compose/material3/bx;Lc0/j2;)Landroidx/compose/ui/graphics/j5;", "Landroidx/compose/runtime/g6;", "a", "Landroidx/compose/runtime/g6;", "h", "()Landroidx/compose/runtime/g6;", "LocalShapes", "i", "(Lc0/j2;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/graphics/j5;", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class dx {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.runtime.g6<bx> f21520a = new androidx.compose.runtime.e9(new cx(), null);

    /* JADX INFO: compiled from: Shapes.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f21521a;

        static {
            int[] iArr = new int[c0.j2.values().length];
            try {
                iArr[c0.j2.CornerExtraLarge.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[c0.j2.CornerExtraLargeIncreased.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[c0.j2.CornerExtraExtraLarge.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[c0.j2.CornerExtraLargeTop.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[c0.j2.CornerExtraSmall.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[c0.j2.CornerExtraSmallTop.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[c0.j2.CornerFull.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[c0.j2.CornerLarge.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[c0.j2.CornerLargeIncreased.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[c0.j2.CornerLargeEnd.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[c0.j2.CornerLargeTop.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[c0.j2.CornerMedium.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[c0.j2.CornerNone.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[c0.j2.CornerSmall.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[c0.j2.CornerLargeStart.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            f21521a = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final bx b() {
        return new bx(null, null, null, null, null, 31, null);
    }

    @qd.l
    public static final androidx.compose.foundation.shape.e c(@qd.l androidx.compose.foundation.shape.e eVar, @qd.l androidx.compose.foundation.shape.f fVar) {
        return androidx.compose.foundation.shape.e.e(eVar, fVar, fVar, null, null, 12, null);
    }

    public static /* synthetic */ androidx.compose.foundation.shape.e d(androidx.compose.foundation.shape.e eVar, androidx.compose.foundation.shape.f fVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            fVar = zw.f29499a.i();
        }
        return c(eVar, fVar);
    }

    @qd.l
    public static final androidx.compose.foundation.shape.e e(@qd.l androidx.compose.foundation.shape.e eVar, @qd.l androidx.compose.foundation.shape.f fVar) {
        return androidx.compose.foundation.shape.e.e(eVar, fVar, null, null, fVar, 6, null);
    }

    public static /* synthetic */ androidx.compose.foundation.shape.e f(androidx.compose.foundation.shape.e eVar, androidx.compose.foundation.shape.f fVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            fVar = zw.f29499a.i();
        }
        return e(eVar, fVar);
    }

    @qd.l
    public static final androidx.compose.ui.graphics.j5 g(@qd.l bx bxVar, @qd.l c0.j2 j2Var) {
        switch (a.f21521a[j2Var.ordinal()]) {
            case 1:
                return bxVar.g();
            case 2:
                return bxVar.h();
            case 3:
                return bxVar.f();
            case 4:
                return m(bxVar.g(), null, 1, null);
            case 5:
                return bxVar.i();
            case 6:
                return m(bxVar.i(), null, 1, null);
            case 7:
                return androidx.compose.foundation.shape.o.k();
            case 8:
                return bxVar.j();
            case 9:
                return bxVar.k();
            case 10:
                return f(bxVar.j(), null, 1, null);
            case 11:
                return m(bxVar.j(), null, 1, null);
            case 12:
                return bxVar.l();
            case 13:
                return androidx.compose.ui.graphics.w4.a();
            case 14:
                return bxVar.m();
            case 15:
                return k(bxVar.j(), null, 1, null);
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    @qd.l
    public static final androidx.compose.runtime.g6<bx> h() {
        return f21520a;
    }

    @qd.l
    @JvmName(name = "getValue")
    @androidx.compose.runtime.j6
    @androidx.compose.runtime.q
    public static final androidx.compose.ui.graphics.j5 i(@qd.l c0.j2 j2Var, @qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(1629172543, i10, -1, "androidx.compose.material3.<get-value> (Shapes.kt:358)");
        }
        androidx.compose.ui.graphics.j5 j5VarG = g(qj.f26453a.d(h0Var, 6), j2Var);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return j5VarG;
    }

    @qd.l
    public static final androidx.compose.foundation.shape.e j(@qd.l androidx.compose.foundation.shape.e eVar, @qd.l androidx.compose.foundation.shape.f fVar) {
        return androidx.compose.foundation.shape.e.e(eVar, null, fVar, fVar, null, 9, null);
    }

    public static /* synthetic */ androidx.compose.foundation.shape.e k(androidx.compose.foundation.shape.e eVar, androidx.compose.foundation.shape.f fVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            fVar = zw.f29499a.i();
        }
        return j(eVar, fVar);
    }

    @qd.l
    public static final androidx.compose.foundation.shape.e l(@qd.l androidx.compose.foundation.shape.e eVar, @qd.l androidx.compose.foundation.shape.f fVar) {
        return androidx.compose.foundation.shape.e.e(eVar, null, null, fVar, fVar, 3, null);
    }

    public static /* synthetic */ androidx.compose.foundation.shape.e m(androidx.compose.foundation.shape.e eVar, androidx.compose.foundation.shape.f fVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            fVar = zw.f29499a.i();
        }
        return l(eVar, fVar);
    }
}