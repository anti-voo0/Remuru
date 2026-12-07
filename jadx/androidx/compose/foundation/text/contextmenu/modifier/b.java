package androidx.compose.foundation.text.contextmenu.modifier;

import androidx.compose.runtime.internal.y0;
import androidx.compose.ui.g0;
import androidx.compose.ui.node.r2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: TextContextMenuModifier.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B \u0012\u0017\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006¢\u0006\u0004\b\b\u0010\tR3\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\tR\u0014\u0010\u0012\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Landroidx/compose/foundation/text/contextmenu/modifier/b;", "Landroidx/compose/ui/g0$d;", "Landroidx/compose/ui/node/r2;", "Lkotlin/Function1;", "Lz/a;", "", "Lkotlin/ExtensionFunctionType;", "builder", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "p", "Lkotlin/jvm/functions/Function1;", "gc", "()Lkotlin/jvm/functions/Function1;", "hc", "", "v6", "()Ljava/lang/Object;", "traverseKey", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
public final class b extends g0.d implements r2 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int f13364q = 8;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @qd.l
    private Function1<? super z.a, Unit> f13365p;

    public b(@qd.l Function1<? super z.a, Unit> function1) {
        this.f13365p = function1;
    }

    @qd.l
    public final Function1<z.a, Unit> gc() {
        return this.f13365p;
    }

    public final void hc(@qd.l Function1<? super z.a, Unit> function1) {
        this.f13365p = function1;
    }

    @Override // androidx.compose.ui.node.r2
    @qd.l
    public Object v6() {
        return h.f13371a;
    }
}