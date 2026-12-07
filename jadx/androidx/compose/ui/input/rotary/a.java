package androidx.compose.ui.input.rotary;

import androidx.compose.ui.node.g1;
import androidx.compose.ui.platform.n2;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: RotaryInputModifier.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B3\u0012\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003\u0012\u0014\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0013\u0010\u0011\u001a\u00020\r*\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00052\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0096\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R%\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR%\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001a\u001a\u0004\b\u001e\u0010\u001c¨\u0006\u001f"}, d2 = {"Landroidx/compose/ui/input/rotary/a;", "Landroidx/compose/ui/node/g1;", "Landroidx/compose/ui/input/rotary/d;", "Lkotlin/Function1;", "Landroidx/compose/ui/input/rotary/e;", "", "onRotaryScrollEvent", "onPreRotaryScrollEvent", "<init>", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "e", "()Landroidx/compose/ui/input/rotary/d;", "node", "", "h", "(Landroidx/compose/ui/input/rotary/d;)V", "Landroidx/compose/ui/platform/n2;", "c", "(Landroidx/compose/ui/platform/n2;)V", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "Lkotlin/jvm/functions/Function1;", "g", "()Lkotlin/jvm/functions/Function1;", "d", "f", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class a extends g1<d> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @m
    private final Function1<e, Boolean> f34005c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @m
    private final Function1<e, Boolean> f34006d;

    /* JADX WARN: Multi-variable type inference failed */
    public a(@m Function1<? super e, Boolean> function1, @m Function1<? super e, Boolean> function12) {
        this.f34005c = function1;
        this.f34006d = function12;
    }

    @Override // androidx.compose.ui.node.g1
    public void c(@l n2 n2Var) {
        Function1<e, Boolean> function1 = this.f34005c;
        if (function1 != null) {
            n2Var.d("onRotaryScrollEvent");
            n2Var.b().c("onRotaryScrollEvent", function1);
        }
        Function1<e, Boolean> function12 = this.f34006d;
        if (function12 != null) {
            n2Var.d("onPreRotaryScrollEvent");
            n2Var.b().c("onPreRotaryScrollEvent", function12);
        }
    }

    @Override // androidx.compose.ui.node.g1
    @l
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public d a() {
        return new d(this.f34005c, this.f34006d);
    }

    @Override // androidx.compose.ui.node.g1
    public boolean equals(@m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f34005c == aVar.f34005c && this.f34006d == aVar.f34006d;
    }

    @m
    public final Function1<e, Boolean> f() {
        return this.f34006d;
    }

    @m
    public final Function1<e, Boolean> g() {
        return this.f34005c;
    }

    @Override // androidx.compose.ui.node.g1
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public void d(@l d dVar) {
        dVar.ic(this.f34005c);
        dVar.jc(this.f34006d);
    }

    @Override // androidx.compose.ui.node.g1
    public int hashCode() {
        Function1<e, Boolean> function1 = this.f34005c;
        int iHashCode = (function1 != null ? function1.hashCode() : 0) * 31;
        Function1<e, Boolean> function12 = this.f34006d;
        return iHashCode + (function12 != null ? function12.hashCode() : 0);
    }
}