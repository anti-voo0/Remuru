package androidx.compose.foundation;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: PreferKeepClear.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001d\u0012\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0096\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0013\u0010\u0018\u001a\u00020\f*\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R%\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Landroidx/compose/foundation/p5;", "Landroidx/compose/ui/node/g1;", "Landroidx/compose/foundation/s5;", "Lkotlin/Function1;", "Landroidx/compose/ui/layout/j0;", "Lo0/j;", "clearRect", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "e", "()Landroidx/compose/foundation/s5;", "node", "", "g", "(Landroidx/compose/foundation/s5;)V", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Landroidx/compose/ui/platform/n2;", "c", "(Landroidx/compose/ui/platform/n2;)V", "Lkotlin/jvm/functions/Function1;", "f", "()Lkotlin/jvm/functions/Function1;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.annotation.x0(33)
final class p5 extends androidx.compose.ui.node.g1<s5> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.m
    private final Function1<androidx.compose.ui.layout.j0, o0.j> f12324c;

    /* JADX WARN: Multi-variable type inference failed */
    public p5(@qd.m Function1<? super androidx.compose.ui.layout.j0, o0.j> function1) {
        this.f12324c = function1;
    }

    @Override // androidx.compose.ui.node.g1
    public void c(@qd.l androidx.compose.ui.platform.n2 n2Var) {
        n2Var.d("preferKeepClearBounds");
        if (this.f12324c != null) {
            n2Var.b().c("clearRect", this.f12324c);
        }
    }

    @Override // androidx.compose.ui.node.g1
    @qd.l
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public s5 a() {
        return new s5(this.f12324c);
    }

    @Override // androidx.compose.ui.node.g1
    public boolean equals(@qd.m Object obj) {
        return (obj instanceof s5) && this.f12324c == ((s5) obj).ic();
    }

    @qd.m
    public final Function1<androidx.compose.ui.layout.j0, o0.j> f() {
        return this.f12324c;
    }

    @Override // androidx.compose.ui.node.g1
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public void d(@qd.l s5 s5Var) {
        s5Var.lc(this.f12324c);
    }

    @Override // androidx.compose.ui.node.g1
    public int hashCode() {
        Function1<androidx.compose.ui.layout.j0, o0.j> function1 = this.f12324c;
        if (function1 != null) {
            return function1.hashCode();
        }
        return 0;
    }
}