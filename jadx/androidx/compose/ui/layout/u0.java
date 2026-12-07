package androidx.compose.ui.layout;

import androidx.compose.ui.g0;
import kotlin.Metadata;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: LayoutModifier.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\b\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B,\u0012#\u0010\t\u001a\u001f\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0003¢\u0006\u0002\b\b¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u000e\u001a\u00020\u0007*\u00020\u00042\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R?\u0010\t\u001a\u001f\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0003¢\u0006\u0002\b\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u000b¨\u0006\u0018"}, d2 = {"Landroidx/compose/ui/layout/u0;", "Landroidx/compose/ui/node/g0;", "Landroidx/compose/ui/g0$d;", "Lkotlin/Function3;", "Landroidx/compose/ui/layout/h1;", "Landroidx/compose/ui/layout/e1;", "Landroidx/compose/ui/unit/c;", "Landroidx/compose/ui/layout/g1;", "Lkotlin/ExtensionFunctionType;", "measureBlock", "<init>", "(Lkotlin/jvm/functions/Function3;)V", "measurable", "constraints", "i", "(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;J)Landroidx/compose/ui/layout/g1;", "", "toString", "()Ljava/lang/String;", "p", "Lkotlin/jvm/functions/Function3;", "gc", "()Lkotlin/jvm/functions/Function3;", "hc", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
public final class u0 extends g0.d implements androidx.compose.ui.node.g0 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int f34318q = 8;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @qd.l
    private Function3<? super h1, ? super e1, ? super androidx.compose.ui.unit.c, ? extends g1> f34319p;

    public u0(@qd.l Function3<? super h1, ? super e1, ? super androidx.compose.ui.unit.c, ? extends g1> function3) {
        this.f34319p = function3;
    }

    @qd.l
    public final Function3<h1, e1, androidx.compose.ui.unit.c, g1> gc() {
        return this.f34319p;
    }

    public final void hc(@qd.l Function3<? super h1, ? super e1, ? super androidx.compose.ui.unit.c, ? extends g1> function3) {
        this.f34319p = function3;
    }

    @Override // androidx.compose.ui.node.g0
    @qd.l
    public g1 i(@qd.l h1 h1Var, @qd.l e1 e1Var, long j10) {
        return this.f34319p.r(h1Var, e1Var, androidx.compose.ui.unit.c.a(j10));
    }

    @qd.l
    public String toString() {
        return "LayoutModifierImpl(measureBlock=" + this.f34319p + ')';
    }
}