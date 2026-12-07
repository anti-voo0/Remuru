package androidx.compose.ui;

import androidx.compose.runtime.internal.y0;
import androidx.compose.ui.g0;
import androidx.compose.ui.layout.e1;
import androidx.compose.ui.layout.g1;
import androidx.compose.ui.layout.h1;
import androidx.compose.ui.layout.t2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: ZIndexModifier.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J#\u0010\r\u001a\u00020\f*\u00020\u00072\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0006¨\u0006\u0017"}, d2 = {"Landroidx/compose/ui/r0;", "Landroidx/compose/ui/node/g0;", "Landroidx/compose/ui/g0$d;", "", "zIndex", "<init>", "(F)V", "Landroidx/compose/ui/layout/h1;", "Landroidx/compose/ui/layout/e1;", "measurable", "Landroidx/compose/ui/unit/c;", "constraints", "Landroidx/compose/ui/layout/g1;", "i", "(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;J)Landroidx/compose/ui/layout/g1;", "", "toString", "()Ljava/lang/String;", "p", "F", "gc", "()F", "hc", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
public final class r0 extends g0.d implements androidx.compose.ui.node.g0 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int f35828q = 8;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private float f35829p;

    /* JADX INFO: compiled from: ZIndexModifier.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/layout/t2$a;", "", "d", "(Landroidx/compose/ui/layout/t2$a;)V"}, k = 3, mv = {2, 1, 0})
    static final class a extends Lambda implements Function1<t2.a, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ t2 f35830b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ r0 f35831c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(t2 t2Var, r0 r0Var) {
            super(1);
            this.f35830b = t2Var;
            this.f35831c = r0Var;
        }

        public final void d(t2.a aVar) {
            aVar.O(this.f35830b, 0, 0, this.f35831c.gc());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(t2.a aVar) {
            d(aVar);
            return Unit.f107790a;
        }
    }

    public r0(float f10) {
        this.f35829p = f10;
    }

    public final float gc() {
        return this.f35829p;
    }

    public final void hc(float f10) {
        this.f35829p = f10;
    }

    @Override // androidx.compose.ui.node.g0
    @qd.l
    public g1 i(@qd.l h1 h1Var, @qd.l e1 e1Var, long j10) {
        t2 t2VarZ0 = e1Var.Z0(j10);
        return h1.h8(h1Var, t2VarZ0.w1(), t2VarZ0.t1(), null, new a(t2VarZ0, this), 4, null);
    }

    @qd.l
    public String toString() {
        return androidx.compose.animation.e.a(new StringBuilder("ZIndexModifier(zIndex="), this.f35829p, ')');
    }
}