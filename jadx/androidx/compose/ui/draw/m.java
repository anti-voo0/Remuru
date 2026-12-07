package androidx.compose.ui.draw;

import androidx.compose.runtime.internal.y0;
import androidx.compose.ui.g0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: DrawModifier.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B \u0012\u0017\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006¢\u0006\u0004\b\b\u0010\tJ\u0013\u0010\u000b\u001a\u00020\u0005*\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fR3\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\t¨\u0006\u0012"}, d2 = {"Landroidx/compose/ui/draw/m;", "Landroidx/compose/ui/g0$d;", "Landroidx/compose/ui/node/t;", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/drawscope/f;", "", "Lkotlin/ExtensionFunctionType;", "onDraw", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "Landroidx/compose/ui/graphics/drawscope/c;", "S", "(Landroidx/compose/ui/graphics/drawscope/c;)V", "p", "Lkotlin/jvm/functions/Function1;", "gc", "()Lkotlin/jvm/functions/Function1;", "hc", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
public final class m extends g0.d implements androidx.compose.ui.node.t {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int f31972q = 8;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @qd.l
    private Function1<? super androidx.compose.ui.graphics.drawscope.f, Unit> f31973p;

    public m(@qd.l Function1<? super androidx.compose.ui.graphics.drawscope.f, Unit> function1) {
        this.f31973p = function1;
    }

    @Override // androidx.compose.ui.node.t
    public void S(@qd.l androidx.compose.ui.graphics.drawscope.c cVar) {
        this.f31973p.invoke(cVar);
        cVar.d6();
    }

    @qd.l
    public final Function1<androidx.compose.ui.graphics.drawscope.f, Unit> gc() {
        return this.f31973p;
    }

    public final void hc(@qd.l Function1<? super androidx.compose.ui.graphics.drawscope.f, Unit> function1) {
        this.f31973p = function1;
    }
}