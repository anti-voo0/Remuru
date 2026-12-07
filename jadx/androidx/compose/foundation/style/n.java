package androidx.compose.foundation.style;

import androidx.compose.runtime.internal.y0;
import androidx.compose.ui.node.g1;
import androidx.compose.ui.platform.n2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StyleModifier.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\b\b\u0081\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0019\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0013\u0010\u0010\u001a\u00020\f*\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0096\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ&\u0010\u001e\u001a\u00020\u00002\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010!\u001a\u00020 HÖ\u0001¢\u0006\u0004\b!\u0010\"R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0010\u0010#\u001a\u0004\b$\u0010\u001bR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010\u001d¨\u0006("}, d2 = {"Landroidx/compose/foundation/style/n;", "Landroidx/compose/ui/node/g1;", "Landroidx/compose/foundation/style/z;", "Landroidx/compose/foundation/style/c0;", "styleState", "Landroidx/compose/foundation/style/k;", "style", "<init>", "(Landroidx/compose/foundation/style/c0;Landroidx/compose/foundation/style/k;)V", "j", "()Landroidx/compose/foundation/style/z;", "node", "", "m", "(Landroidx/compose/foundation/style/z;)V", "Landroidx/compose/ui/platform/n2;", "c", "(Landroidx/compose/ui/platform/n2;)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "e", "()Landroidx/compose/foundation/style/c0;", "f", "()Landroidx/compose/foundation/style/k;", "g", "(Landroidx/compose/foundation/style/c0;Landroidx/compose/foundation/style/k;)Landroidx/compose/foundation/style/n;", "", "toString", "()Ljava/lang/String;", "Landroidx/compose/foundation/style/c0;", "l", "d", "Landroidx/compose/foundation/style/k;", "k", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 1)
public final class n extends g1<z> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f12989e = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.m
    private final c0 f12990c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final k f12991d;

    public n(@qd.m c0 c0Var, @qd.l k kVar) {
        this.f12990c = c0Var;
        this.f12991d = kVar;
    }

    public static n h(n nVar, c0 c0Var, k kVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            c0Var = nVar.f12990c;
        }
        if ((i10 & 2) != 0) {
            kVar = nVar.f12991d;
        }
        nVar.getClass();
        return new n(c0Var, kVar);
    }

    @Override // androidx.compose.ui.node.g1
    public void c(@qd.l n2 n2Var) {
        n2Var.d("style");
        n2Var.b().c("style", this.f12991d);
        n2Var.b().c("styleState", this.f12990c);
    }

    @qd.m
    public final c0 e() {
        return this.f12990c;
    }

    @Override // androidx.compose.ui.node.g1
    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return Intrinsics.g(nVar.f12991d, this.f12991d) && Intrinsics.g(nVar.f12990c, this.f12990c);
    }

    @qd.l
    public final k f() {
        return this.f12991d;
    }

    @qd.l
    public final n g(@qd.m c0 c0Var, @qd.l k kVar) {
        return new n(c0Var, kVar);
    }

    @Override // androidx.compose.ui.node.g1
    public int hashCode() {
        return this.f12991d.hashCode();
    }

    @Override // androidx.compose.ui.node.g1
    @qd.l
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public z a() {
        return new z(this.f12990c, this.f12991d);
    }

    @qd.l
    public final k k() {
        return this.f12991d;
    }

    @qd.m
    public final c0 l() {
        return this.f12990c;
    }

    @Override // androidx.compose.ui.node.g1
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public void d(@qd.l z zVar) throws Throwable {
        zVar.od(this.f12991d);
        c0 eVar = this.f12990c;
        if (eVar == null) {
            eVar = new e(null);
        }
        zVar.nd(eVar);
    }

    @qd.l
    public String toString() {
        return "StyleElement(styleState=" + this.f12990c + ", style=" + this.f12991d + ')';
    }
}