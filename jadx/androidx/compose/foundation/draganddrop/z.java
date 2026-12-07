package androidx.compose.foundation.draganddrop;

import androidx.compose.ui.node.g1;
import androidx.compose.ui.platform.n2;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DragAndDropTarget.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\n\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B2\u0012!\u0010\t\u001a\u001d\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b0\u0003\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0013\u0010\u0015\u001a\u00020\u0011*\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0096\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dR2\u0010\t\u001a\u001d\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b0\u00038\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$¨\u0006%"}, d2 = {"Landroidx/compose/foundation/draganddrop/z;", "Landroidx/compose/ui/node/g1;", "Landroidx/compose/foundation/draganddrop/w;", "Lkotlin/Function1;", "Landroidx/compose/ui/draganddrop/c;", "Lkotlin/ParameterName;", "name", "event", "", "shouldStartDragAndDrop", "Landroidx/compose/ui/draganddrop/j;", "target", "<init>", "(Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/draganddrop/j;)V", "e", "()Landroidx/compose/foundation/draganddrop/w;", "node", "", "h", "(Landroidx/compose/foundation/draganddrop/w;)V", "Landroidx/compose/ui/platform/n2;", "c", "(Landroidx/compose/ui/platform/n2;)V", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "Lkotlin/jvm/functions/Function1;", "f", "()Lkotlin/jvm/functions/Function1;", "d", "Landroidx/compose/ui/draganddrop/j;", "g", "()Landroidx/compose/ui/draganddrop/j;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class z extends g1<w> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final Function1<androidx.compose.ui.draganddrop.c, Boolean> f8137c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.draganddrop.j f8138d;

    /* JADX WARN: Multi-variable type inference failed */
    public z(@qd.l Function1<? super androidx.compose.ui.draganddrop.c, Boolean> function1, @qd.l androidx.compose.ui.draganddrop.j jVar) {
        this.f8137c = function1;
        this.f8138d = jVar;
    }

    @Override // androidx.compose.ui.node.g1
    public void c(@qd.l n2 n2Var) {
        n2Var.d("dropTarget");
        n2Var.b().c("target", this.f8138d);
        n2Var.b().c("shouldStartDragAndDrop", this.f8137c);
    }

    @Override // androidx.compose.ui.node.g1
    @qd.l
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public w a() {
        return new w(this.f8137c, this.f8138d);
    }

    @Override // androidx.compose.ui.node.g1
    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z)) {
            return false;
        }
        z zVar = (z) obj;
        return Intrinsics.g(this.f8138d, zVar.f8138d) && this.f8137c == zVar.f8137c;
    }

    @qd.l
    public final Function1<androidx.compose.ui.draganddrop.c, Boolean> f() {
        return this.f8137c;
    }

    @qd.l
    public final androidx.compose.ui.draganddrop.j g() {
        return this.f8138d;
    }

    @Override // androidx.compose.ui.node.g1
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public void d(@qd.l w wVar) {
        wVar.uc(this.f8137c, this.f8138d);
    }

    @Override // androidx.compose.ui.node.g1
    public int hashCode() {
        return this.f8137c.hashCode() + (this.f8138d.hashCode() * 31);
    }
}