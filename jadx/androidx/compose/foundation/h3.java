package androidx.compose.foundation;

import androidx.compose.ui.g0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: FocusedBounds.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0002\b\b\b\u0001\u0018\u0000 \u00172\u00020\u00012\u00020\u0002:\u0001\u0018B\u001d\u0012\u0014\u0010\u0006\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\u00052\b\u0010\t\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\n\u0010\u000bR0\u0010\u0006\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u00050\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\bR\u001a\u0010\u0016\u001a\u00020\u00118\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0019"}, d2 = {"Landroidx/compose/foundation/h3;", "Landroidx/compose/ui/g0$d;", "Landroidx/compose/ui/node/r2;", "Lkotlin/Function1;", "Landroidx/compose/ui/layout/j0;", "", "onPositioned", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "focusedBounds", "hc", "(Landroidx/compose/ui/layout/j0;)V", "p", "Lkotlin/jvm/functions/Function1;", "gc", "()Lkotlin/jvm/functions/Function1;", "ic", "", "q", "Ljava/lang/Object;", "v6", "()Ljava/lang/Object;", "traverseKey", "r", "a", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
public final class h3 extends g0.d implements androidx.compose.ui.node.r2 {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @qd.l
    public static final a f9547r = new a();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final int f9548s = 8;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @qd.l
    private Function1<? super androidx.compose.ui.layout.j0, Unit> f9549p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @qd.l
    private final Object f9550q = f9547r;

    /* JADX INFO: compiled from: FocusedBounds.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/foundation/h3$a;", "", "<init>", "()V", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public h3(@qd.l Function1<? super androidx.compose.ui.layout.j0, Unit> function1) {
        this.f9549p = function1;
    }

    @qd.l
    public final Function1<androidx.compose.ui.layout.j0, Unit> gc() {
        return this.f9549p;
    }

    public final void hc(@qd.m androidx.compose.ui.layout.j0 j0Var) {
        this.f9549p.invoke(j0Var);
        h3 h3Var = (h3) androidx.compose.ui.node.s2.b(this);
        if (h3Var != null) {
            h3Var.hc(j0Var);
        }
    }

    public final void ic(@qd.l Function1<? super androidx.compose.ui.layout.j0, Unit> function1) {
        this.f9549p = function1;
    }

    @Override // androidx.compose.ui.node.r2
    @qd.l
    public Object v6() {
        return this.f9550q;
    }
}