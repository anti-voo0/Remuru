package androidx.compose.animation;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RenderInTransitionOverlayNodeElement.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B%\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00062\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0096\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0013\u0010\u001a\u001a\u00020\u000f*\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R(\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\f\u0010'\u001a\u0004\b(\u0010)¨\u0006*"}, d2 = {"Landroidx/compose/animation/o1;", "Landroidx/compose/ui/node/g1;", "Landroidx/compose/animation/n1;", "Landroidx/compose/animation/c2;", "sharedTransitionScope", "Lkotlin/Function0;", "", "renderInOverlay", "", "zIndexInOverlay", "<init>", "(Landroidx/compose/animation/c2;Lkotlin/jvm/functions/Function0;F)V", "e", "()Landroidx/compose/animation/n1;", "node", "", "l", "(Landroidx/compose/animation/n1;)V", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Landroidx/compose/ui/platform/n2;", "c", "(Landroidx/compose/ui/platform/n2;)V", "Landroidx/compose/animation/c2;", "g", "()Landroidx/compose/animation/c2;", "k", "(Landroidx/compose/animation/c2;)V", "d", "Lkotlin/jvm/functions/Function0;", "f", "()Lkotlin/jvm/functions/Function0;", "j", "(Lkotlin/jvm/functions/Function0;)V", "F", "h", "()F", "animation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
public final class o1 extends androidx.compose.ui.node.g1<n1> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f7442f = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private c2 f7443c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private Function0<Boolean> f7444d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final float f7445e;

    public o1(@qd.l c2 c2Var, @qd.l Function0<Boolean> function0, float f10) {
        this.f7443c = c2Var;
        this.f7444d = function0;
        this.f7445e = f10;
    }

    @Override // androidx.compose.ui.node.g1
    public void c(@qd.l androidx.compose.ui.platform.n2 n2Var) {
        n2Var.d("renderInSharedTransitionOverlay");
        n2Var.b().c("sharedTransitionScope", this.f7443c);
        n2Var.b().c("renderInOverlay", this.f7444d);
        n2Var.b().c("zIndexInOverlay", Float.valueOf(this.f7445e));
    }

    @Override // androidx.compose.ui.node.g1
    @qd.l
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public n1 a() {
        return new n1(this.f7443c, this.f7444d, this.f7445e);
    }

    @Override // androidx.compose.ui.node.g1
    public boolean equals(@qd.m Object obj) {
        if (obj instanceof o1) {
            o1 o1Var = (o1) obj;
            if (Intrinsics.g(this.f7443c, o1Var.f7443c) && this.f7444d == o1Var.f7444d && this.f7445e == o1Var.f7445e) {
                return true;
            }
        }
        return false;
    }

    @qd.l
    public final Function0<Boolean> f() {
        return this.f7444d;
    }

    @qd.l
    public final c2 g() {
        return this.f7443c;
    }

    public final float h() {
        return this.f7445e;
    }

    @Override // androidx.compose.ui.node.g1
    public int hashCode() {
        return Float.hashCode(this.f7445e) + ((this.f7444d.hashCode() + (this.f7443c.hashCode() * 31)) * 31);
    }

    public final void j(@qd.l Function0<Boolean> function0) {
        this.f7444d = function0;
    }

    public final void k(@qd.l c2 c2Var) {
        this.f7443c = c2Var;
    }

    @Override // androidx.compose.ui.node.g1
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public void d(@qd.l n1 n1Var) {
        n1Var.sc(this.f7443c);
        n1Var.rc(this.f7444d);
        n1Var.tc(this.f7445e);
    }
}