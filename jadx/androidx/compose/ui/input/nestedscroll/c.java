package androidx.compose.ui.input.nestedscroll;

import androidx.compose.ui.node.g1;
import androidx.compose.ui.platform.n2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: NestedScrollModifier.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0019\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0096\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0013\u0010\u0018\u001a\u00020\f*\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 ¨\u0006!"}, d2 = {"Landroidx/compose/ui/input/nestedscroll/c;", "Landroidx/compose/ui/node/g1;", "Landroidx/compose/ui/input/nestedscroll/e;", "Landroidx/compose/ui/input/nestedscroll/a;", "connection", "Landroidx/compose/ui/input/nestedscroll/b;", "dispatcher", "<init>", "(Landroidx/compose/ui/input/nestedscroll/a;Landroidx/compose/ui/input/nestedscroll/b;)V", "e", "()Landroidx/compose/ui/input/nestedscroll/e;", "node", "", "h", "(Landroidx/compose/ui/input/nestedscroll/e;)V", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Landroidx/compose/ui/platform/n2;", "c", "(Landroidx/compose/ui/platform/n2;)V", "Landroidx/compose/ui/input/nestedscroll/a;", "f", "()Landroidx/compose/ui/input/nestedscroll/a;", "d", "Landroidx/compose/ui/input/nestedscroll/b;", "g", "()Landroidx/compose/ui/input/nestedscroll/b;", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class c extends g1<e> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @l
    private final a f33741c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @m
    private final b f33742d;

    public c(@l a aVar, @m b bVar) {
        this.f33741c = aVar;
        this.f33742d = bVar;
    }

    @Override // androidx.compose.ui.node.g1
    public void c(@l n2 n2Var) {
        n2Var.d("nestedScroll");
        n2Var.b().c("connection", this.f33741c);
        n2Var.b().c("dispatcher", this.f33742d);
    }

    @Override // androidx.compose.ui.node.g1
    @l
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public e a() {
        return new e(this.f33741c, this.f33742d);
    }

    @Override // androidx.compose.ui.node.g1
    public boolean equals(@m Object obj) {
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.g(cVar.f33741c, this.f33741c) && Intrinsics.g(cVar.f33742d, this.f33742d);
    }

    @l
    public final a f() {
        return this.f33741c;
    }

    @m
    public final b g() {
        return this.f33742d;
    }

    @Override // androidx.compose.ui.node.g1
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public void d(@l e eVar) {
        eVar.sc(this.f33741c, this.f33742d);
    }

    @Override // androidx.compose.ui.node.g1
    public int hashCode() {
        int iHashCode = this.f33741c.hashCode() * 31;
        b bVar = this.f33742d;
        return iHashCode + (bVar != null ? bVar.hashCode() : 0);
    }
}