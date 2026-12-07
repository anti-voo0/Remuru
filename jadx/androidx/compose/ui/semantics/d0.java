package androidx.compose.ui.semantics;

import androidx.collection.n2;
import androidx.collection.q0;
import androidx.compose.runtime.internal.y0;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: SemanticsOwner.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B'\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000b\u001a\u00020\nH\u0080\u0002¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0000¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R \u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u0016\u0010\u001eR\u0011\u0010\"\u001a\u00020 8F¢\u0006\u0006\u001a\u0004\b\u001c\u0010!R\u0011\u0010$\u001a\u00020 8F¢\u0006\u0006\u001a\u0004\b#\u0010!R\u0014\u0010&\u001a\u00020\f8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010%¨\u0006'"}, d2 = {"Landroidx/compose/ui/semantics/d0;", "", "Landroidx/compose/ui/node/l0;", "rootNode", "Landroidx/compose/ui/semantics/i;", "outerSemanticsNode", "Landroidx/collection/q0;", "nodes", "<init>", "(Landroidx/compose/ui/node/l0;Landroidx/compose/ui/semantics/i;Landroidx/collection/q0;)V", "", "semanticsId", "Landroidx/compose/ui/semantics/u;", "a", "(I)Landroidx/compose/ui/semantics/u;", "semanticsInfo", "Landroidx/compose/ui/semantics/s;", "previousSemanticsConfiguration", "", "f", "(Landroidx/compose/ui/semantics/u;Landroidx/compose/ui/semantics/s;)V", "Landroidx/compose/ui/node/l0;", "b", "Landroidx/compose/ui/semantics/i;", "c", "Landroidx/collection/q0;", "Landroidx/collection/n2;", "Landroidx/compose/ui/semantics/w;", "d", "Landroidx/collection/n2;", "()Landroidx/collection/n2;", "listeners", "Landroidx/compose/ui/semantics/z;", "()Landroidx/compose/ui/semantics/z;", "rootSemanticsNode", "e", "unmergedRootSemanticsNode", "()Landroidx/compose/ui/semantics/u;", "rootInfo", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
@SourceDebugExtension({"SMAP\nSemanticsOwner.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SemanticsOwner.kt\nandroidx/compose/ui/semantics/SemanticsOwner\n+ 2 ObjectList.kt\nandroidx/collection/ObjectList\n*L\n1#1,370:1\n287#2,6:371\n*S KotlinDebug\n*F\n+ 1 SemanticsOwner.kt\nandroidx/compose/ui/semantics/SemanticsOwner\n*L\n79#1:371,6\n*E\n"})
public final class d0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f35896e = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.node.l0 f35897a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final i f35898b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final q0<androidx.compose.ui.node.l0> f35899c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final n2<w> f35900d = new n2<>(2, null);

    public d0(@qd.l androidx.compose.ui.node.l0 l0Var, @qd.l i iVar, @qd.l q0<androidx.compose.ui.node.l0> q0Var) {
        this.f35897a = l0Var;
        this.f35898b = iVar;
        this.f35899c = q0Var;
    }

    @qd.m
    public final u a(int i10) {
        return (u) this.f35899c.n(i10);
    }

    @qd.l
    public final n2<w> b() {
        return this.f35900d;
    }

    @qd.l
    public final u c() {
        return this.f35897a;
    }

    @qd.l
    public final z d() {
        return a0.a(this.f35897a, true);
    }

    @qd.l
    public final z e() {
        return new z(this.f35898b, false, this.f35897a, new s());
    }

    public final void f(@qd.l u uVar, @qd.m s sVar) {
        n2<w> n2Var = this.f35900d;
        Object[] objArr = n2Var.f6297a;
        int i10 = n2Var.f6298b;
        for (int i11 = 0; i11 < i10; i11++) {
            ((w) objArr[i11]).a(uVar, sVar);
        }
    }
}