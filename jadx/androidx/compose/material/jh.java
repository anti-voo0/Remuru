package androidx.compose.material;

import androidx.compose.ui.graphics.h2;
import androidx.compose.ui.unit.i;
import kotlin.Metadata;
import kotlin.ULong;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Ripple.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a-\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a+\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\t2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\n\u0010\u000b\"\u001f\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\f8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0014\u0010\u0016\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015\"\u0014\u0010\u0018\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0015\"\u0014\u0010\u001c\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b\"\u0014\u0010\u001e\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001b\"\u0014\u0010\u001f\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u001b¨\u0006 "}, d2 = {"", "bounded", "Landroidx/compose/ui/unit/i;", "radius", "Landroidx/compose/ui/graphics/h2;", "color", "Landroidx/compose/foundation/e4;", "g", "(ZFJ)Landroidx/compose/foundation/e4;", "Landroidx/compose/ui/graphics/o2;", "i", "(Landroidx/compose/ui/graphics/o2;ZF)Landroidx/compose/foundation/e4;", "Landroidx/compose/runtime/g6;", "Landroidx/compose/material/gh;", "a", "Landroidx/compose/runtime/g6;", "f", "()Landroidx/compose/runtime/g6;", "LocalRippleConfiguration", "Landroidx/compose/material/kh;", "b", "Landroidx/compose/material/kh;", "DefaultBoundedRipple", "c", "DefaultUnboundedRipple", "Landroidx/compose/material/ripple/l;", "d", "Landroidx/compose/material/ripple/l;", "LightThemeHighContrastRippleAlpha", "e", "LightThemeLowContrastRippleAlpha", "DarkThemeRippleAlpha", "material"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class jh {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.runtime.g6<gh> f17845a = androidx.compose.runtime.y0.l(null, new ih(), 1, null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private static final kh f17846b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private static final kh f17847c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.material.ripple.l f17848d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.material.ripple.l f17849e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.material.ripple.l f17850f;

    static {
        i.a aVar = androidx.compose.ui.unit.i.f37235b;
        aVar.getClass();
        float f10 = androidx.compose.ui.unit.i.f37238e;
        h2.a aVar2 = androidx.compose.ui.graphics.h2.f32494b;
        aVar2.getClass();
        f17846b = new kh(true, f10, androidx.compose.ui.graphics.h2.f32507o, (DefaultConstructorMarker) null);
        aVar.getClass();
        float f11 = androidx.compose.ui.unit.i.f37238e;
        aVar2.getClass();
        f17847c = new kh(false, f11, androidx.compose.ui.graphics.h2.f32507o, (DefaultConstructorMarker) null);
        f17848d = new androidx.compose.material.ripple.l(0.16f, 0.24f, 0.08f, 0.24f);
        f17849e = new androidx.compose.material.ripple.l(0.08f, 0.12f, 0.04f, 0.12f);
        f17850f = new androidx.compose.material.ripple.l(0.08f, 0.12f, 0.04f, 0.1f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final gh b() {
        return new gh(0L, null, 3, null);
    }

    @qd.l
    public static final androidx.compose.runtime.g6<gh> f() {
        return f17845a;
    }

    @androidx.compose.runtime.a9
    @qd.l
    public static final androidx.compose.foundation.e4 g(boolean z10, float f10, long j10) {
        androidx.compose.ui.unit.i.f37235b.getClass();
        if (androidx.compose.ui.unit.i.l(f10, androidx.compose.ui.unit.i.f37238e)) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            if (ULong.o(j10, androidx.compose.ui.graphics.h2.f32507o)) {
                return z10 ? f17846b : f17847c;
            }
        }
        return new kh(z10, f10, j10, (DefaultConstructorMarker) null);
    }

    public static androidx.compose.foundation.e4 h(boolean z10, float f10, long j10, int i10, Object obj) {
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
        return g(z10, f10, j10);
    }

    @androidx.compose.runtime.a9
    @qd.l
    public static final androidx.compose.foundation.e4 i(@qd.l androidx.compose.ui.graphics.o2 o2Var, boolean z10, float f10) {
        return new kh(z10, f10, o2Var, (DefaultConstructorMarker) null);
    }

    public static androidx.compose.foundation.e4 j(androidx.compose.ui.graphics.o2 o2Var, boolean z10, float f10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = true;
        }
        if ((i10 & 4) != 0) {
            androidx.compose.ui.unit.i.f37235b.getClass();
            f10 = androidx.compose.ui.unit.i.f37238e;
        }
        return i(o2Var, z10, f10);
    }
}