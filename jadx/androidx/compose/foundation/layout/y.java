package androidx.compose.foundation.layout;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Box.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000e\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B0\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0017\u0010\u000b\u001a\u0013\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0002\b\n¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0013\u0010\u0013\u001a\u00020\t*\u00020\bH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001a\u001a\u00020\u00052\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0096\u0002¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R(\u0010\u000b\u001a\u0013\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0002\b\n8\u0006¢\u0006\f\n\u0004\b\u000e\u0010#\u001a\u0004\b$\u0010%¨\u0006&"}, d2 = {"Landroidx/compose/foundation/layout/y;", "Landroidx/compose/ui/node/g1;", "Landroidx/compose/foundation/layout/z;", "Landroidx/compose/ui/e;", "alignment", "", "matchParentSize", "Lkotlin/Function1;", "Landroidx/compose/ui/platform/n2;", "", "Lkotlin/ExtensionFunctionType;", "inspectorInfo", "<init>", "(Landroidx/compose/ui/e;ZLkotlin/jvm/functions/Function1;)V", "e", "()Landroidx/compose/foundation/layout/z;", "node", "j", "(Landroidx/compose/foundation/layout/z;)V", "c", "(Landroidx/compose/ui/platform/n2;)V", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Landroidx/compose/ui/e;", "f", "()Landroidx/compose/ui/e;", "d", "Z", "h", "()Z", "Lkotlin/jvm/functions/Function1;", "g", "()Lkotlin/jvm/functions/Function1;", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class y extends androidx.compose.ui.node.g1<z> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.e f10699c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f10700d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final Function1<androidx.compose.ui.platform.n2, Unit> f10701e;

    /* JADX WARN: Multi-variable type inference failed */
    public y(@qd.l androidx.compose.ui.e eVar, boolean z10, @qd.l Function1<? super androidx.compose.ui.platform.n2, Unit> function1) {
        this.f10699c = eVar;
        this.f10700d = z10;
        this.f10701e = function1;
    }

    @Override // androidx.compose.ui.node.g1
    public void c(@qd.l androidx.compose.ui.platform.n2 n2Var) {
        this.f10701e.invoke(n2Var);
    }

    @Override // androidx.compose.ui.node.g1
    @qd.l
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public z a() {
        return new z(this.f10699c, this.f10700d);
    }

    @Override // androidx.compose.ui.node.g1
    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        y yVar = obj instanceof y ? (y) obj : null;
        return yVar != null && Intrinsics.g(this.f10699c, yVar.f10699c) && this.f10700d == yVar.f10700d;
    }

    @qd.l
    public final androidx.compose.ui.e f() {
        return this.f10699c;
    }

    @qd.l
    public final Function1<androidx.compose.ui.platform.n2, Unit> g() {
        return this.f10701e;
    }

    public final boolean h() {
        return this.f10700d;
    }

    @Override // androidx.compose.ui.node.g1
    public int hashCode() {
        return Boolean.hashCode(this.f10700d) + (this.f10699c.hashCode() * 31);
    }

    @Override // androidx.compose.ui.node.g1
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public void d(@qd.l z zVar) {
        zVar.jc(this.f10699c);
        zVar.kc(this.f10700d);
    }
}