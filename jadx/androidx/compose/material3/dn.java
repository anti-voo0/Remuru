package androidx.compose.material3;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: NavigationBar.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\b\u0001\u0018\u00002\u00020\u0001BQ\b\u0000\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u001c\u0010\u0010\u001a\u0018\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b¢\u0006\u0002\b\u000e¢\u0006\u0002\b\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0013\u0010\u0019R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0018\u001a\u0004\b\u001a\u0010\u0019R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001e\u001a\u0004\b\u001f\u0010 R-\u0010\u0010\u001a\u0018\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b¢\u0006\u0002\b\u000e¢\u0006\u0002\b\u000f8\u0006¢\u0006\f\n\u0004\b\u001f\u0010!\u001a\u0004\b\u0017\u0010\"¨\u0006#"}, d2 = {"Landroidx/compose/material3/dn;", "", "Landroidx/compose/ui/g0;", "modifier", "Landroidx/compose/ui/graphics/h2;", "containerColor", "contentColor", "Landroidx/compose/ui/unit/i;", "tonalElevation", "Landroidx/compose/foundation/layout/qa;", "windowInsets", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/f9;", "", "Landroidx/compose/runtime/q;", "Lkotlin/ExtensionFunctionType;", "content", "<init>", "(Landroidx/compose/ui/g0;JJFLandroidx/compose/foundation/layout/qa;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "a", "Landroidx/compose/ui/g0;", "d", "()Landroidx/compose/ui/g0;", "b", "J", "()J", "c", "F", "e", "()F", "Landroidx/compose/foundation/layout/qa;", "f", "()Landroidx/compose/foundation/layout/qa;", "Lkotlin/jvm/functions/Function3;", "()Lkotlin/jvm/functions/Function3;", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
public final class dn {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f21442g = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.g0 f21443a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f21444b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f21445c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f21446d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final androidx.compose.foundation.layout.qa f21447e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final Function3<androidx.compose.foundation.layout.f9, androidx.compose.runtime.h0, Integer, Unit> f21448f;

    public /* synthetic */ dn(androidx.compose.ui.g0 g0Var, long j10, long j11, float f10, androidx.compose.foundation.layout.qa qaVar, Function3 function3, DefaultConstructorMarker defaultConstructorMarker) {
        this(g0Var, j10, j11, f10, qaVar, function3);
    }

    public final long a() {
        return this.f21444b;
    }

    @qd.l
    public final Function3<androidx.compose.foundation.layout.f9, androidx.compose.runtime.h0, Integer, Unit> b() {
        return this.f21448f;
    }

    public final long c() {
        return this.f21445c;
    }

    @qd.l
    public final androidx.compose.ui.g0 d() {
        return this.f21443a;
    }

    public final float e() {
        return this.f21446d;
    }

    @qd.l
    public final androidx.compose.foundation.layout.qa f() {
        return this.f21447e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private dn(androidx.compose.ui.g0 g0Var, long j10, long j11, float f10, androidx.compose.foundation.layout.qa qaVar, Function3<? super androidx.compose.foundation.layout.f9, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3) {
        this.f21443a = g0Var;
        this.f21444b = j10;
        this.f21445c = j11;
        this.f21446d = f10;
        this.f21447e = qaVar;
        this.f21448f = function3;
    }

    public /* synthetic */ dn(androidx.compose.ui.g0 g0Var, long j10, long j11, float f10, androidx.compose.foundation.layout.qa qaVar, Function3 function3, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? androidx.compose.ui.g0.O : g0Var, j10, j11, f10, qaVar, function3);
    }
}