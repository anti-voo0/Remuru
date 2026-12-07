package v;

import androidx.compose.runtime.internal.y0;
import androidx.compose.ui.node.g1;
import androidx.compose.ui.platform.n2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: ReceiveContent.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0081\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0013\u0010\u000e\u001a\u00020\n*\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aHÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u001f\u001a\u0004\b \u0010\u0011¨\u0006!"}, d2 = {"Lv/c;", "Landroidx/compose/ui/node/g1;", "Lv/g;", "Lv/e;", "receiveContentListener", "<init>", "(Lv/e;)V", "h", "()Lv/g;", "node", "", "k", "(Lv/g;)V", "Landroidx/compose/ui/platform/n2;", "c", "(Landroidx/compose/ui/platform/n2;)V", "e", "()Lv/e;", "f", "(Lv/e;)Lv/c;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lv/e;", "j", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 1)
public final class c extends g1<g> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f119178d = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @l
    private final e f119179c;

    public c(@l e eVar) {
        this.f119179c = eVar;
    }

    public static c g(c cVar, e eVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            eVar = cVar.f119179c;
        }
        cVar.getClass();
        return new c(eVar);
    }

    @Override // androidx.compose.ui.node.g1
    public void c(@l n2 n2Var) {
        n2Var.d("receiveContent");
    }

    @l
    public final e e() {
        return this.f119179c;
    }

    @Override // androidx.compose.ui.node.g1
    public boolean equals(@m Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && Intrinsics.g(this.f119179c, ((c) obj).f119179c);
    }

    @l
    public final c f(@l e eVar) {
        return new c(eVar);
    }

    @Override // androidx.compose.ui.node.g1
    @l
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public g a() {
        return new g(this.f119179c);
    }

    @Override // androidx.compose.ui.node.g1
    public int hashCode() {
        return this.f119179c.hashCode();
    }

    @l
    public final e j() {
        return this.f119179c;
    }

    @Override // androidx.compose.ui.node.g1
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public void d(@l g gVar) {
        gVar.vc(this.f119179c);
    }

    @l
    public String toString() {
        return "ReceiveContentElement(receiveContentListener=" + this.f119179c + ')';
    }
}