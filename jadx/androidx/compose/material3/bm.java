package androidx.compose.material3;

import androidx.compose.foundation.layout.t;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: WideNavigationRail.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b%\b\u0001\u0018\u00002\u00020\u0001B\u0081\u0001\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0013\u0010\u0010\u001a\u000f\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r¢\u0006\u0002\b\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\u0011\u0010\u0019\u001a\r\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0002\b\u000f¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b \u0010*R\u0017\u0010\n\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b+\u0010)\u001a\u0004\b,\u0010*R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b$\u0010/R$\u0010\u0010\u001a\u000f\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r¢\u0006\u0002\b\u000f8\u0006¢\u0006\f\n\u0004\b,\u00100\u001a\u0004\b1\u00102R\u0017\u0010\u0012\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b1\u00103\u001a\u0004\b+\u00104R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u001e\u00105\u001a\u0004\b6\u00107R\u0017\u0010\u0016\u001a\u00020\u00158\u0006¢\u0006\f\n\u0004\b&\u00108\u001a\u0004\b\u001c\u00109R\u0017\u0010\u0018\u001a\u00020\u00178\u0006¢\u0006\f\n\u0004\b\"\u0010:\u001a\u0004\b-\u0010;R\"\u0010\u0019\u001a\r\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0002\b\u000f8\u0006¢\u0006\f\n\u0004\b6\u00100\u001a\u0004\b(\u00102¨\u0006<"}, d2 = {"Landroidx/compose/material3/bm;", "", "Landroidx/compose/ui/g0;", "modifier", "Landroidx/compose/material3/rb0;", "state", "", "shouldHideOnCollapse", "Landroidx/compose/ui/graphics/j5;", "collapsedShape", "expandedShape", "Landroidx/compose/material3/ra0;", "colors", "Lkotlin/Function0;", "", "Landroidx/compose/runtime/q;", "header", "Landroidx/compose/ui/unit/i;", "expandedHeaderTopPadding", "Landroidx/compose/foundation/layout/qa;", "windowInsets", "Landroidx/compose/foundation/layout/t$n;", "arrangement", "Landroidx/compose/material3/cm;", "expandedProperties", "content", "<init>", "(Landroidx/compose/ui/g0;Landroidx/compose/material3/rb0;ZLandroidx/compose/ui/graphics/j5;Landroidx/compose/ui/graphics/j5;Landroidx/compose/material3/ra0;Lkotlin/jvm/functions/Function2;FLandroidx/compose/foundation/layout/qa;Landroidx/compose/foundation/layout/t$n;Landroidx/compose/material3/cm;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "a", "Landroidx/compose/ui/g0;", "i", "()Landroidx/compose/ui/g0;", "b", "Landroidx/compose/material3/rb0;", "k", "()Landroidx/compose/material3/rb0;", "c", "Z", "j", "()Z", "d", "Landroidx/compose/ui/graphics/j5;", "()Landroidx/compose/ui/graphics/j5;", "e", "g", "f", "Landroidx/compose/material3/ra0;", "()Landroidx/compose/material3/ra0;", "Lkotlin/jvm/functions/Function2;", "h", "()Lkotlin/jvm/functions/Function2;", "F", "()F", "Landroidx/compose/foundation/layout/qa;", "l", "()Landroidx/compose/foundation/layout/qa;", "Landroidx/compose/foundation/layout/t$n;", "()Landroidx/compose/foundation/layout/t$n;", "Landroidx/compose/material3/cm;", "()Landroidx/compose/material3/cm;", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
public final class bm {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int f20598m = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.g0 f20599a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final rb0 f20600b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f20601c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.graphics.j5 f20602d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.graphics.j5 f20603e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final ra0 f20604f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.m
    private final Function2<androidx.compose.runtime.h0, Integer, Unit> f20605g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final float f20606h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private final androidx.compose.foundation.layout.qa f20607i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.l
    private final t.n f20608j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.l
    private final cm f20609k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.l
    private final Function2<androidx.compose.runtime.h0, Integer, Unit> f20610l;

    public /* synthetic */ bm(androidx.compose.ui.g0 g0Var, rb0 rb0Var, boolean z10, androidx.compose.ui.graphics.j5 j5Var, androidx.compose.ui.graphics.j5 j5Var2, ra0 ra0Var, Function2 function2, float f10, androidx.compose.foundation.layout.qa qaVar, t.n nVar, cm cmVar, Function2 function22, DefaultConstructorMarker defaultConstructorMarker) {
        this(g0Var, rb0Var, z10, j5Var, j5Var2, ra0Var, function2, f10, qaVar, nVar, cmVar, function22);
    }

    @qd.l
    public final t.n a() {
        return this.f20608j;
    }

    @qd.l
    public final androidx.compose.ui.graphics.j5 b() {
        return this.f20602d;
    }

    @qd.l
    public final ra0 c() {
        return this.f20604f;
    }

    @qd.l
    public final Function2<androidx.compose.runtime.h0, Integer, Unit> d() {
        return this.f20610l;
    }

    public final float e() {
        return this.f20606h;
    }

    @qd.l
    public final cm f() {
        return this.f20609k;
    }

    @qd.l
    public final androidx.compose.ui.graphics.j5 g() {
        return this.f20603e;
    }

    @qd.m
    public final Function2<androidx.compose.runtime.h0, Integer, Unit> h() {
        return this.f20605g;
    }

    @qd.l
    public final androidx.compose.ui.g0 i() {
        return this.f20599a;
    }

    public final boolean j() {
        return this.f20601c;
    }

    @qd.l
    public final rb0 k() {
        return this.f20600b;
    }

    @qd.l
    public final androidx.compose.foundation.layout.qa l() {
        return this.f20607i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private bm(androidx.compose.ui.g0 g0Var, rb0 rb0Var, boolean z10, androidx.compose.ui.graphics.j5 j5Var, androidx.compose.ui.graphics.j5 j5Var2, ra0 ra0Var, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, float f10, androidx.compose.foundation.layout.qa qaVar, t.n nVar, cm cmVar, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22) {
        this.f20599a = g0Var;
        this.f20600b = rb0Var;
        this.f20601c = z10;
        this.f20602d = j5Var;
        this.f20603e = j5Var2;
        this.f20604f = ra0Var;
        this.f20605g = function2;
        this.f20606h = f10;
        this.f20607i = qaVar;
        this.f20608j = nVar;
        this.f20609k = cmVar;
        this.f20610l = function22;
    }
}