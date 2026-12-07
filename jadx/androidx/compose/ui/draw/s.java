package androidx.compose.ui.draw;

import androidx.compose.ui.node.g1;
import androidx.compose.ui.platform.n2;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: DrawModifier.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B \u0012\u0017\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0013\u0010\u0011\u001a\u00020\r*\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0096\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR(\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u00068\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Landroidx/compose/ui/draw/s;", "Landroidx/compose/ui/node/g1;", "Landroidx/compose/ui/draw/j;", "Lkotlin/Function1;", "Landroidx/compose/ui/draw/k;", "Landroidx/compose/ui/draw/r;", "Lkotlin/ExtensionFunctionType;", "onBuildDrawCache", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "e", "()Landroidx/compose/ui/draw/j;", "node", "", "g", "(Landroidx/compose/ui/draw/j;)V", "Landroidx/compose/ui/platform/n2;", "c", "(Landroidx/compose/ui/platform/n2;)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "Lkotlin/jvm/functions/Function1;", "f", "()Lkotlin/jvm/functions/Function1;", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class s extends g1<j> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final Function1<k, r> f31977c;

    /* JADX WARN: Multi-variable type inference failed */
    public s(@qd.l Function1<? super k, r> function1) {
        this.f31977c = function1;
    }

    @Override // androidx.compose.ui.node.g1
    public void c(@qd.l n2 n2Var) {
        n2Var.d("drawWithCache");
        n2Var.b().c("onBuildDrawCache", this.f31977c);
    }

    @Override // androidx.compose.ui.node.g1
    @qd.l
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public j a() {
        return new j(new k(), this.f31977c);
    }

    @Override // androidx.compose.ui.node.g1
    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof s) && this.f31977c == ((s) obj).f31977c;
    }

    @qd.l
    public final Function1<k, r> f() {
        return this.f31977c;
    }

    @Override // androidx.compose.ui.node.g1
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public void d(@qd.l j jVar) {
        jVar.jc(this.f31977c);
    }

    @Override // androidx.compose.ui.node.g1
    public int hashCode() {
        return this.f31977c.hashCode();
    }
}