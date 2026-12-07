package androidx.compose.material3;

import androidx.compose.foundation.layout.t;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: WideNavigationRail.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001b\b\u0001\u0018\u00002\u00020\u0001Ba\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0013\u0010\r\u001a\u000f\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n¢\u0006\u0002\b\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0011\u0010\u0012\u001a\r\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0002\b\f¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b\u0019\u0010#R$\u0010\r\u001a\u000f\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n¢\u0006\u0002\b\f8\u0006¢\u0006\f\n\u0004\b\u0017\u0010$\u001a\u0004\b!\u0010%R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u001f\u0010&\u001a\u0004\b'\u0010(R\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u001b\u0010)\u001a\u0004\b\u0015\u0010*R\"\u0010\u0012\u001a\r\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0002\b\f8\u0006¢\u0006\f\n\u0004\b'\u0010$\u001a\u0004\b\u001d\u0010%¨\u0006+"}, d2 = {"Landroidx/compose/material3/qb0;", "", "Landroidx/compose/ui/g0;", "modifier", "Landroidx/compose/material3/rb0;", "state", "Landroidx/compose/ui/graphics/j5;", "shape", "Landroidx/compose/material3/ra0;", "colors", "Lkotlin/Function0;", "", "Landroidx/compose/runtime/q;", "header", "Landroidx/compose/foundation/layout/qa;", "windowInsets", "Landroidx/compose/foundation/layout/t$n;", "arrangement", "content", "<init>", "(Landroidx/compose/ui/g0;Landroidx/compose/material3/rb0;Landroidx/compose/ui/graphics/j5;Landroidx/compose/material3/ra0;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/layout/qa;Landroidx/compose/foundation/layout/t$n;Lkotlin/jvm/functions/Function2;)V", "a", "Landroidx/compose/ui/g0;", "e", "()Landroidx/compose/ui/g0;", "b", "Landroidx/compose/material3/rb0;", "g", "()Landroidx/compose/material3/rb0;", "c", "Landroidx/compose/ui/graphics/j5;", "f", "()Landroidx/compose/ui/graphics/j5;", "d", "Landroidx/compose/material3/ra0;", "()Landroidx/compose/material3/ra0;", "Lkotlin/jvm/functions/Function2;", "()Lkotlin/jvm/functions/Function2;", "Landroidx/compose/foundation/layout/qa;", "h", "()Landroidx/compose/foundation/layout/qa;", "Landroidx/compose/foundation/layout/t$n;", "()Landroidx/compose/foundation/layout/t$n;", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
public final class qb0 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f26413i = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.g0 f26414a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final rb0 f26415b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.graphics.j5 f26416c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final ra0 f26417d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.m
    private final Function2<androidx.compose.runtime.h0, Integer, Unit> f26418e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final androidx.compose.foundation.layout.qa f26419f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private final t.n f26420g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private final Function2<androidx.compose.runtime.h0, Integer, Unit> f26421h;

    /* JADX WARN: Multi-variable type inference failed */
    public qb0(@qd.l androidx.compose.ui.g0 g0Var, @qd.l rb0 rb0Var, @qd.l androidx.compose.ui.graphics.j5 j5Var, @qd.l ra0 ra0Var, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.l androidx.compose.foundation.layout.qa qaVar, @qd.l t.n nVar, @qd.l Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22) {
        this.f26414a = g0Var;
        this.f26415b = rb0Var;
        this.f26416c = j5Var;
        this.f26417d = ra0Var;
        this.f26418e = function2;
        this.f26419f = qaVar;
        this.f26420g = nVar;
        this.f26421h = function22;
    }

    @qd.l
    public final t.n a() {
        return this.f26420g;
    }

    @qd.l
    public final ra0 b() {
        return this.f26417d;
    }

    @qd.l
    public final Function2<androidx.compose.runtime.h0, Integer, Unit> c() {
        return this.f26421h;
    }

    @qd.m
    public final Function2<androidx.compose.runtime.h0, Integer, Unit> d() {
        return this.f26418e;
    }

    @qd.l
    public final androidx.compose.ui.g0 e() {
        return this.f26414a;
    }

    @qd.l
    public final androidx.compose.ui.graphics.j5 f() {
        return this.f26416c;
    }

    @qd.l
    public final rb0 g() {
        return this.f26415b;
    }

    @qd.l
    public final androidx.compose.foundation.layout.qa h() {
        return this.f26419f;
    }
}