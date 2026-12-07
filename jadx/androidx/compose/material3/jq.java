package androidx.compose.material3;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: NavigationRail.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0001\u0018\u00002\u00020\u0001Bi\b\u0000\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u001e\u0010\f\u001a\u001a\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007¢\u0006\u0002\b\n¢\u0006\u0002\b\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u001c\u0010\u000f\u001a\u0018\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0002\b\n¢\u0006\u0002\b\u000b¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0012\u0010\u0018R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0017\u001a\u0004\b\u0019\u0010\u0018R/\u0010\f\u001a\u001a\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007¢\u0006\u0002\b\n¢\u0006\u0002\b\u000b8\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u001cR\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR-\u0010\u000f\u001a\u0018\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0002\b\n¢\u0006\u0002\b\u000b8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001b\u001a\u0004\b\u0016\u0010\u001c¨\u0006 "}, d2 = {"Landroidx/compose/material3/jq;", "", "Landroidx/compose/ui/g0;", "modifier", "Landroidx/compose/ui/graphics/h2;", "containerColor", "contentColor", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/s0;", "", "Landroidx/compose/runtime/q;", "Lkotlin/ExtensionFunctionType;", "header", "Landroidx/compose/foundation/layout/qa;", "windowInsets", "content", "<init>", "(Landroidx/compose/ui/g0;JJLkotlin/jvm/functions/Function3;Landroidx/compose/foundation/layout/qa;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "a", "Landroidx/compose/ui/g0;", "e", "()Landroidx/compose/ui/g0;", "b", "J", "()J", "c", "d", "Lkotlin/jvm/functions/Function3;", "()Lkotlin/jvm/functions/Function3;", "Landroidx/compose/foundation/layout/qa;", "f", "()Landroidx/compose/foundation/layout/qa;", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
public final class jq {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f23894g = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.g0 f23895a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f23896b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f23897c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.m
    private final Function3<androidx.compose.foundation.layout.s0, androidx.compose.runtime.h0, Integer, Unit> f23898d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final androidx.compose.foundation.layout.qa f23899e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final Function3<androidx.compose.foundation.layout.s0, androidx.compose.runtime.h0, Integer, Unit> f23900f;

    public /* synthetic */ jq(androidx.compose.ui.g0 g0Var, long j10, long j11, Function3 function3, androidx.compose.foundation.layout.qa qaVar, Function3 function32, DefaultConstructorMarker defaultConstructorMarker) {
        this(g0Var, j10, j11, function3, qaVar, function32);
    }

    public final long a() {
        return this.f23896b;
    }

    @qd.l
    public final Function3<androidx.compose.foundation.layout.s0, androidx.compose.runtime.h0, Integer, Unit> b() {
        return this.f23900f;
    }

    public final long c() {
        return this.f23897c;
    }

    @qd.m
    public final Function3<androidx.compose.foundation.layout.s0, androidx.compose.runtime.h0, Integer, Unit> d() {
        return this.f23898d;
    }

    @qd.l
    public final androidx.compose.ui.g0 e() {
        return this.f23895a;
    }

    @qd.l
    public final androidx.compose.foundation.layout.qa f() {
        return this.f23899e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private jq(androidx.compose.ui.g0 g0Var, long j10, long j11, Function3<? super androidx.compose.foundation.layout.s0, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, androidx.compose.foundation.layout.qa qaVar, Function3<? super androidx.compose.foundation.layout.s0, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function32) {
        this.f23895a = g0Var;
        this.f23896b = j10;
        this.f23897c = j11;
        this.f23898d = function3;
        this.f23899e = qaVar;
        this.f23900f = function32;
    }

    public /* synthetic */ jq(androidx.compose.ui.g0 g0Var, long j10, long j11, Function3 function3, androidx.compose.foundation.layout.qa qaVar, Function3 function32, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? androidx.compose.ui.g0.O : g0Var, j10, j11, function3, qaVar, function32);
    }
}