package androidx.compose.material3;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: ShortNavigationBar.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\b\u0001\u0018\u00002\u00020\u0001BD\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0011\u0010\u000e\u001a\r\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0002\b\r¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u0019\u0010\u0017R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u001d\u001a\u0004\b\u0011\u0010\u001eR\"\u0010\u000e\u001a\r\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0002\b\r8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001f\u001a\u0004\b\u0018\u0010 ¨\u0006!"}, d2 = {"Landroidx/compose/material3/ey;", "", "Landroidx/compose/ui/g0;", "modifier", "Landroidx/compose/ui/graphics/h2;", "containerColor", "contentColor", "Landroidx/compose/foundation/layout/qa;", "windowInsets", "Landroidx/compose/material3/vx;", "arrangement", "Lkotlin/Function0;", "", "Landroidx/compose/runtime/q;", "content", "<init>", "(Landroidx/compose/ui/g0;JJLandroidx/compose/foundation/layout/qa;ILkotlin/jvm/functions/Function2;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "a", "Landroidx/compose/ui/g0;", "e", "()Landroidx/compose/ui/g0;", "b", "J", "()J", "c", "d", "Landroidx/compose/foundation/layout/qa;", "f", "()Landroidx/compose/foundation/layout/qa;", "I", "()I", "Lkotlin/jvm/functions/Function2;", "()Lkotlin/jvm/functions/Function2;", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
public final class ey {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f21829g = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.g0 f21830a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f21831b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f21832c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final androidx.compose.foundation.layout.qa f21833d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f21834e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final Function2<androidx.compose.runtime.h0, Integer, Unit> f21835f;

    public /* synthetic */ ey(androidx.compose.ui.g0 g0Var, long j10, long j11, androidx.compose.foundation.layout.qa qaVar, int i10, Function2 function2, DefaultConstructorMarker defaultConstructorMarker) {
        this(g0Var, j10, j11, qaVar, i10, function2);
    }

    public final int a() {
        return this.f21834e;
    }

    public final long b() {
        return this.f21831b;
    }

    @qd.l
    public final Function2<androidx.compose.runtime.h0, Integer, Unit> c() {
        return this.f21835f;
    }

    public final long d() {
        return this.f21832c;
    }

    @qd.l
    public final androidx.compose.ui.g0 e() {
        return this.f21830a;
    }

    @qd.l
    public final androidx.compose.foundation.layout.qa f() {
        return this.f21833d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private ey(androidx.compose.ui.g0 g0Var, long j10, long j11, androidx.compose.foundation.layout.qa qaVar, int i10, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2) {
        this.f21830a = g0Var;
        this.f21831b = j10;
        this.f21832c = j11;
        this.f21833d = qaVar;
        this.f21834e = i10;
        this.f21835f = function2;
    }
}