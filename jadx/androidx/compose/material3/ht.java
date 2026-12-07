package androidx.compose.material3;

import androidx.compose.ui.graphics.h2;
import androidx.compose.ui.unit.i;
import kotlin.Metadata;
import kotlin.ULong;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Ripple.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a-\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a+\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\t2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\n\u0010\u000b\"\u001f\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\f8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0014\u0010\u0016\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015\"\u0014\u0010\u0017\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0015¨\u0006\u0018"}, d2 = {"", "bounded", "Landroidx/compose/ui/unit/i;", "radius", "Landroidx/compose/ui/graphics/h2;", "color", "Landroidx/compose/foundation/e4;", "d", "(ZFJ)Landroidx/compose/foundation/e4;", "Landroidx/compose/ui/graphics/o2;", "f", "(Landroidx/compose/ui/graphics/o2;ZF)Landroidx/compose/foundation/e4;", "Landroidx/compose/runtime/g6;", "Landroidx/compose/material3/et;", "a", "Landroidx/compose/runtime/g6;", "c", "()Landroidx/compose/runtime/g6;", "LocalRippleConfiguration", "Landroidx/compose/material3/jt;", "b", "Landroidx/compose/material3/jt;", "DefaultBoundedRipple", "DefaultUnboundedRipple", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class ht {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.runtime.g6<et> f22583a = androidx.compose.runtime.y0.l(null, new gt(), 1, null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private static final jt f22584b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private static final jt f22585c;

    static {
        i.a aVar = androidx.compose.ui.unit.i.f37235b;
        aVar.getClass();
        float f10 = androidx.compose.ui.unit.i.f37238e;
        h2.a aVar2 = androidx.compose.ui.graphics.h2.f32494b;
        aVar2.getClass();
        f22584b = new jt(true, f10, androidx.compose.ui.graphics.h2.f32507o, (DefaultConstructorMarker) null);
        aVar.getClass();
        float f11 = androidx.compose.ui.unit.i.f37238e;
        aVar2.getClass();
        f22585c = new jt(false, f11, androidx.compose.ui.graphics.h2.f32507o, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final et b() {
        return new et(0L, null, 3, null);
    }

    @qd.l
    public static final androidx.compose.runtime.g6<et> c() {
        return f22583a;
    }

    @androidx.compose.runtime.a9
    @qd.l
    public static final androidx.compose.foundation.e4 d(boolean z10, float f10, long j10) {
        androidx.compose.ui.unit.i.f37235b.getClass();
        if (androidx.compose.ui.unit.i.l(f10, androidx.compose.ui.unit.i.f37238e)) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            if (ULong.o(j10, androidx.compose.ui.graphics.h2.f32507o)) {
                return z10 ? f22584b : f22585c;
            }
        }
        return new jt(z10, f10, j10, (DefaultConstructorMarker) null);
    }

    public static androidx.compose.foundation.e4 e(boolean z10, float f10, long j10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        if ((i10 & 2) != 0) {
            androidx.compose.ui.unit.i.f37235b.getClass();
            f10 = androidx.compose.ui.unit.i.f37238e;
        }
        if ((i10 & 4) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j10 = androidx.compose.ui.graphics.h2.f32507o;
        }
        return d(z10, f10, j10);
    }

    @androidx.compose.runtime.a9
    @qd.l
    public static final androidx.compose.foundation.e4 f(@qd.l androidx.compose.ui.graphics.o2 o2Var, boolean z10, float f10) {
        return new jt(z10, f10, o2Var, (DefaultConstructorMarker) null);
    }

    public static androidx.compose.foundation.e4 g(androidx.compose.ui.graphics.o2 o2Var, boolean z10, float f10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = true;
        }
        if ((i10 & 4) != 0) {
            androidx.compose.ui.unit.i.f37235b.getClass();
            f10 = androidx.compose.ui.unit.i.f37238e;
        }
        return f(o2Var, z10, f10);
    }
}