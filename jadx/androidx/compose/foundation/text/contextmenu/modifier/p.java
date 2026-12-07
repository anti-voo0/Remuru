package androidx.compose.foundation.text.contextmenu.modifier;

import androidx.compose.ui.layout.j0;
import androidx.compose.ui.node.g1;
import androidx.compose.ui.platform.n2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: TextContextMenuToolbarHandlerModifier.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001Be\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u001e\u0010\t\u001a\u001a\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u0005\u0012\u001e\u0010\n\u001a\u001a\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u0005\u0012\u0014\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\f0\u0005¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0013\u0010\u0016\u001a\u00020\u0007*\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\bH\u0096\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u001fR,\u0010\t\u001a\u001a\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R,\u0010\n\u001a\u001a\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010!R\"\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\f0\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010!¨\u0006\""}, d2 = {"Landroidx/compose/foundation/text/contextmenu/modifier/p;", "Landroidx/compose/ui/node/g1;", "Landroidx/compose/foundation/text/contextmenu/modifier/s;", "Landroidx/compose/foundation/text/contextmenu/modifier/u;", "requester", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "", "onShow", "onHide", "Landroidx/compose/ui/layout/j0;", "Lo0/j;", "computeContentBounds", "<init>", "(Landroidx/compose/foundation/text/contextmenu/modifier/u;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "e", "()Landroidx/compose/foundation/text/contextmenu/modifier/s;", "node", "f", "(Landroidx/compose/foundation/text/contextmenu/modifier/s;)V", "Landroidx/compose/ui/platform/n2;", "c", "(Landroidx/compose/ui/platform/n2;)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "Landroidx/compose/foundation/text/contextmenu/modifier/u;", "d", "Lkotlin/jvm/functions/Function1;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class p extends g1<s> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final u f13390c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.m
    private final Function1<Continuation<? super Unit>, Object> f13391d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.m
    private final Function1<Continuation<? super Unit>, Object> f13392e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final Function1<j0, o0.j> f13393f;

    /* JADX WARN: Multi-variable type inference failed */
    public p(@qd.l u uVar, @qd.m Function1<? super Continuation<? super Unit>, ? extends Object> function1, @qd.m Function1<? super Continuation<? super Unit>, ? extends Object> function12, @qd.l Function1<? super j0, o0.j> function13) {
        this.f13390c = uVar;
        this.f13391d = function1;
        this.f13392e = function12;
        this.f13393f = function13;
    }

    @Override // androidx.compose.ui.node.g1
    public void c(@qd.l n2 n2Var) {
    }

    @Override // androidx.compose.ui.node.g1
    @qd.l
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public s a() {
        return new s(this.f13390c, this.f13391d, this.f13392e, this.f13393f);
    }

    @Override // androidx.compose.ui.node.g1
    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return this.f13390c == pVar.f13390c && this.f13391d == pVar.f13391d && this.f13392e == pVar.f13392e && this.f13393f == pVar.f13393f;
    }

    @Override // androidx.compose.ui.node.g1
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public void d(@qd.l s sVar) {
        sVar.Ec(this.f13390c);
        sVar.Bc(this.f13391d);
        sVar.Ac(this.f13392e);
        sVar.zc(this.f13393f);
    }

    @Override // androidx.compose.ui.node.g1
    public int hashCode() {
        int iHashCode = this.f13390c.hashCode() * 31;
        Function1<Continuation<? super Unit>, Object> function1 = this.f13391d;
        int iHashCode2 = (iHashCode + (function1 != null ? function1.hashCode() : 0)) * 31;
        Function1<Continuation<? super Unit>, Object> function12 = this.f13392e;
        return this.f13393f.hashCode() + ((iHashCode2 + (function12 != null ? function12.hashCode() : 0)) * 31);
    }
}