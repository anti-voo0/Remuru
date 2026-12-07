package androidx.compose.ui.draw;

import androidx.compose.ui.g0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: DrawModifier.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B \u0012\u0017\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006¢\u0006\u0004\b\b\u0010\tJ\u0013\u0010\n\u001a\u00020\u0005*\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000bR3\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\t¨\u0006\u0011"}, d2 = {"Landroidx/compose/ui/draw/u;", "Landroidx/compose/ui/g0$d;", "Landroidx/compose/ui/node/t;", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/drawscope/c;", "", "Lkotlin/ExtensionFunctionType;", "onDraw", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "S", "(Landroidx/compose/ui/graphics/drawscope/c;)V", "p", "Lkotlin/jvm/functions/Function1;", "gc", "()Lkotlin/jvm/functions/Function1;", "hc", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class u extends g0.d implements androidx.compose.ui.node.t {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @qd.l
    private Function1<? super androidx.compose.ui.graphics.drawscope.c, Unit> f31979p;

    public u(@qd.l Function1<? super androidx.compose.ui.graphics.drawscope.c, Unit> function1) {
        this.f31979p = function1;
    }

    @Override // androidx.compose.ui.node.t
    public void S(@qd.l androidx.compose.ui.graphics.drawscope.c cVar) {
        this.f31979p.invoke(cVar);
    }

    @qd.l
    public final Function1<androidx.compose.ui.graphics.drawscope.c, Unit> gc() {
        return this.f31979p;
    }

    public final void hc(@qd.l Function1<? super androidx.compose.ui.graphics.drawscope.c, Unit> function1) {
        this.f31979p = function1;
    }
}