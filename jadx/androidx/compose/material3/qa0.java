package androidx.compose.material3;

import androidx.compose.ui.layout.t2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: TimePicker.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B(\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0017\u0010\t\u001a\u0013\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0002\b\b¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u0012\u001a\u00020\u0011*\u00020\f2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\u00032\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0096\u0002¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Landroidx/compose/material3/qa0;", "Landroidx/compose/ui/layout/t0;", "Landroidx/compose/ui/platform/o2;", "", "visible", "Lkotlin/Function1;", "Landroidx/compose/ui/platform/n2;", "", "Lkotlin/ExtensionFunctionType;", "inspectorInfo", "<init>", "(ZLkotlin/jvm/functions/Function1;)V", "Landroidx/compose/ui/layout/h1;", "Landroidx/compose/ui/layout/e1;", "measurable", "Landroidx/compose/ui/unit/c;", "constraints", "Landroidx/compose/ui/layout/g1;", "i", "(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;J)Landroidx/compose/ui/layout/g1;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "d", "Z", "f", "()Z", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class qa0 extends androidx.compose.ui.platform.o2 implements androidx.compose.ui.layout.t0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f26409d;

    public qa0(boolean z10, @qd.l Function1<? super androidx.compose.ui.platform.n2, Unit> function1) {
        super(function1);
        this.f26409d = z10;
    }

    public static Unit d(t2.a aVar) {
        return Unit.f107790a;
    }

    private static final Unit g(t2.a aVar) {
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(androidx.compose.ui.layout.t2 t2Var, t2.a aVar) {
        t2.a.P(aVar, t2Var, 0, 0, 0.0f, 4, null);
        return Unit.f107790a;
    }

    public boolean equals(@qd.m Object obj) {
        qa0 qa0Var = obj instanceof qa0 ? (qa0) obj : null;
        return qa0Var != null && this.f26409d == qa0Var.f26409d;
    }

    public final boolean f() {
        return this.f26409d;
    }

    public int hashCode() {
        return Boolean.hashCode(this.f26409d);
    }

    @Override // androidx.compose.ui.layout.t0
    @qd.l
    public androidx.compose.ui.layout.g1 i(@qd.l androidx.compose.ui.layout.h1 h1Var, @qd.l androidx.compose.ui.layout.e1 e1Var, long j10) {
        final androidx.compose.ui.layout.t2 t2VarZ0 = e1Var.Z0(j10);
        return !this.f26409d ? androidx.compose.ui.layout.h1.h8(h1Var, 0, 0, null, new oa0(), 4, null) : androidx.compose.ui.layout.h1.h8(h1Var, t2VarZ0.w1(), t2VarZ0.t1(), null, new Function1() { // from class: androidx.compose.material3.pa0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return qa0.h(t2VarZ0, (t2.a) obj);
            }
        }, 4, null);
    }
}