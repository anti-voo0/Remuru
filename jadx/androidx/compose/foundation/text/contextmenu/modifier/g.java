package androidx.compose.foundation.text.contextmenu.modifier;

import androidx.compose.ui.g0;
import androidx.compose.ui.node.r2;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: TextContextMenuModifier.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u001b\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0007\u0010\bR.\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\bR\u0014\u0010\u0011\u001a\u00020\u000e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Landroidx/compose/foundation/text/contextmenu/modifier/g;", "Landroidx/compose/ui/g0$d;", "Landroidx/compose/ui/node/r2;", "Lkotlin/Function1;", "La0/b;", "", "filter", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "p", "Lkotlin/jvm/functions/Function1;", "gc", "()Lkotlin/jvm/functions/Function1;", "hc", "", "v6", "()Ljava/lang/Object;", "traverseKey", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class g extends g0.d implements r2 {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @qd.l
    private Function1<? super a0.b, Boolean> f13370p;

    public g(@qd.l Function1<? super a0.b, Boolean> function1) {
        this.f13370p = function1;
    }

    @qd.l
    public final Function1<a0.b, Boolean> gc() {
        return this.f13370p;
    }

    public final void hc(@qd.l Function1<? super a0.b, Boolean> function1) {
        this.f13370p = function1;
    }

    @Override // androidx.compose.ui.node.r2
    @qd.l
    public Object v6() {
        return h.f13371a;
    }
}