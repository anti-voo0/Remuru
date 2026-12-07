package androidx.compose.material3;

import androidx.compose.ui.graphics.y3;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Tooltip.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0011¨\u0006\u0012"}, d2 = {"Landroidx/compose/material3/qc;", "Landroidx/compose/ui/graphics/j5;", "Landroidx/compose/ui/unit/m;", "caretSize", "<init>", "(JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "Lo0/n;", "size", "Landroidx/compose/ui/unit/x;", "layoutDirection", "Landroidx/compose/ui/unit/e;", "density", "Landroidx/compose/ui/graphics/y3;", "a", "(JLandroidx/compose/ui/unit/x;Landroidx/compose/ui/unit/e;)Landroidx/compose/ui/graphics/y3;", "b", "J", "()J", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@af
@androidx.compose.runtime.internal.y0(parameters = 1)
public final class qc implements androidx.compose.ui.graphics.j5 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f26422c = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f26423b;

    public /* synthetic */ qc(long j10, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10);
    }

    @Override // androidx.compose.ui.graphics.j5
    @qd.l
    public androidx.compose.ui.graphics.y3 a(long j10, @qd.l androidx.compose.ui.unit.x xVar, @qd.l androidx.compose.ui.unit.e eVar) {
        androidx.compose.ui.graphics.d4 d4VarA = androidx.compose.ui.graphics.c1.a();
        float fVa = eVar.va(androidx.compose.ui.unit.m.p(this.f26423b));
        float fVa2 = eVar.va(androidx.compose.ui.unit.m.m(this.f26423b));
        androidx.compose.ui.graphics.v0 v0Var = (androidx.compose.ui.graphics.v0) d4VarA;
        v0Var.E(0.0f, 0.0f);
        float f10 = 2;
        v0Var.I(fVa / f10, 0.0f);
        v0Var.I(0.0f, fVa2);
        v0Var.I((-fVa) / f10, 0.0f);
        v0Var.close();
        return new y3.a(d4VarA);
    }

    public final long b() {
        return this.f26423b;
    }

    private qc(long j10) {
        this.f26423b = j10;
    }

    public /* synthetic */ qc(long j10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? v80.f28161a.d() : j10);
    }
}