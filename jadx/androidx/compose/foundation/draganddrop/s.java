package androidx.compose.foundation.draganddrop;

import androidx.compose.ui.node.g1;
import androidx.compose.ui.platform.n2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: DragAndDropSource.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000e\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001BJ\u0012+\u0010\n\u001a'\b\u0001\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0003j\u0002`\b¢\u0006\u0002\b\t\u0012\u0014\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\r0\u000b¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0013\u0010\u0017\u001a\u00020\u0006*\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0007H\u0096\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fRG\u0010\n\u001a'\b\u0001\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0003j\u0002`\b¢\u0006\u0002\b\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R0\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\r0\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*¨\u0006+"}, d2 = {"Landroidx/compose/foundation/draganddrop/s;", "Landroidx/compose/ui/node/g1;", "Landroidx/compose/foundation/draganddrop/y;", "Lkotlin/Function2;", "Landroidx/compose/foundation/draganddrop/t;", "Lkotlin/coroutines/Continuation;", "", "", "Landroidx/compose/foundation/draganddrop/DragAndDropStartDetector;", "Lkotlin/ExtensionFunctionType;", "detectDragStart", "Lkotlin/Function1;", "Lo0/g;", "Landroidx/compose/ui/draganddrop/l;", "transferData", "<init>", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;)V", "e", "()Landroidx/compose/foundation/draganddrop/y;", "node", "k", "(Landroidx/compose/foundation/draganddrop/y;)V", "Landroidx/compose/ui/platform/n2;", "c", "(Landroidx/compose/ui/platform/n2;)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "Lkotlin/jvm/functions/Function2;", "f", "()Lkotlin/jvm/functions/Function2;", "h", "(Lkotlin/jvm/functions/Function2;)V", "d", "Lkotlin/jvm/functions/Function1;", "g", "()Lkotlin/jvm/functions/Function1;", "j", "(Lkotlin/jvm/functions/Function1;)V", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class s extends g1<y> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private Function2<? super t, ? super Continuation<? super Unit>, ? extends Object> f8128c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private Function1<? super o0.g, androidx.compose.ui.draganddrop.l> f8129d;

    public s(@qd.l Function2<? super t, ? super Continuation<? super Unit>, ? extends Object> function2, @qd.l Function1<? super o0.g, androidx.compose.ui.draganddrop.l> function1) {
        this.f8128c = function2;
        this.f8129d = function1;
    }

    @Override // androidx.compose.ui.node.g1
    public void c(@qd.l n2 n2Var) {
        n2Var.d("dragSourceWithDefaultPainter");
        n2Var.b().c("detectDragStart", this.f8128c);
        n2Var.b().c("transferData", this.f8129d);
    }

    @Override // androidx.compose.ui.node.g1
    @qd.l
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public y a() {
        return new y(this.f8128c, this.f8129d);
    }

    @Override // androidx.compose.ui.node.g1
    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return this.f8128c == sVar.f8128c && this.f8129d == sVar.f8129d;
    }

    @qd.l
    public final Function2<t, Continuation<? super Unit>, Object> f() {
        return this.f8128c;
    }

    @qd.l
    public final Function1<o0.g, androidx.compose.ui.draganddrop.l> g() {
        return this.f8129d;
    }

    public final void h(@qd.l Function2<? super t, ? super Continuation<? super Unit>, ? extends Object> function2) {
        this.f8128c = function2;
    }

    @Override // androidx.compose.ui.node.g1
    public int hashCode() {
        return this.f8129d.hashCode() + (this.f8128c.hashCode() * 31);
    }

    public final void j(@qd.l Function1<? super o0.g, androidx.compose.ui.draganddrop.l> function1) {
        this.f8129d = function1;
    }

    @Override // androidx.compose.ui.node.g1
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public void d(@qd.l y yVar) {
        yVar.xc(this.f8128c);
        yVar.yc(this.f8129d);
    }
}