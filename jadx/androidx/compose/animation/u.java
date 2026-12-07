package androidx.compose.animation;

import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AnimateBoundsModifier.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0011\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001BW\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u00126\u0010\u000e\u001a2\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0013\u0012\u00110\f¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\f0\u0007\u0012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0013\u0010\u001a\u001a\u00020\u0016*\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010!\u001a\u00020\u000f2\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0096\u0002¢\u0006\u0004\b!\u0010\"R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u001a\u0010#\u001a\u0004\b$\u0010%R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)RG\u0010\u000e\u001a2\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0013\u0012\u00110\f¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\f0\u00078\u0006¢\u0006\f\n\u0004\b\u0013\u0010*\u001a\u0004\b+\u0010,R\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b-\u0010/¨\u00060"}, d2 = {"Landroidx/compose/animation/u;", "Landroidx/compose/ui/node/g1;", "Landroidx/compose/animation/w;", "Landroidx/compose/ui/layout/b1;", "lookaheadScope", "Landroidx/compose/animation/y;", "boundsTransform", "Lkotlin/Function2;", "Landroidx/compose/ui/unit/v;", "Lkotlin/ParameterName;", "name", "animatedSize", "Landroidx/compose/ui/unit/c;", "constraints", "resolveMeasureConstraints", "", "animateMotionFrameOfReference", "<init>", "(Landroidx/compose/ui/layout/b1;Landroidx/compose/animation/y;Lkotlin/jvm/functions/Function2;Z)V", "e", "()Landroidx/compose/animation/w;", "node", "", "k", "(Landroidx/compose/animation/w;)V", "Landroidx/compose/ui/platform/n2;", "c", "(Landroidx/compose/ui/platform/n2;)V", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Landroidx/compose/ui/layout/b1;", "h", "()Landroidx/compose/ui/layout/b1;", "d", "Landroidx/compose/animation/y;", "g", "()Landroidx/compose/animation/y;", "Lkotlin/jvm/functions/Function2;", "j", "()Lkotlin/jvm/functions/Function2;", "f", "Z", "()Z", "animation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
public final class u extends androidx.compose.ui.node.g1<w> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f7625g = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.layout.b1 f7626c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final y f7627d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final Function2<androidx.compose.ui.unit.v, androidx.compose.ui.unit.c, androidx.compose.ui.unit.c> f7628e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f7629f;

    /* JADX WARN: Multi-variable type inference failed */
    public u(@qd.l androidx.compose.ui.layout.b1 b1Var, @qd.l y yVar, @qd.l Function2<? super androidx.compose.ui.unit.v, ? super androidx.compose.ui.unit.c, androidx.compose.ui.unit.c> function2, boolean z10) {
        this.f7626c = b1Var;
        this.f7627d = yVar;
        this.f7628e = function2;
        this.f7629f = z10;
    }

    @Override // androidx.compose.ui.node.g1
    public void c(@qd.l androidx.compose.ui.platform.n2 n2Var) {
        n2Var.d("boundsAnimation");
        n2Var.b().c("lookaheadScope", this.f7626c);
        n2Var.b().c("boundsTransform", this.f7627d);
        n2Var.b().c("onChooseMeasureConstraints", this.f7628e);
        n2Var.b().c("animateMotionFrameOfReference", Boolean.valueOf(this.f7629f));
    }

    @Override // androidx.compose.ui.node.g1
    @qd.l
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public w a() {
        return new w(this.f7626c, this.f7627d, this.f7628e, this.f7629f);
    }

    @Override // androidx.compose.ui.node.g1
    public boolean equals(@qd.m Object obj) {
        if (!(obj instanceof u)) {
            return false;
        }
        u uVar = (u) obj;
        return Intrinsics.g(uVar.f7626c, this.f7626c) && Intrinsics.g(uVar.f7627d, this.f7627d) && uVar.f7628e == this.f7628e && uVar.f7629f == this.f7629f;
    }

    public final boolean f() {
        return this.f7629f;
    }

    @qd.l
    public final y g() {
        return this.f7627d;
    }

    @qd.l
    public final androidx.compose.ui.layout.b1 h() {
        return this.f7626c;
    }

    @Override // androidx.compose.ui.node.g1
    public int hashCode() {
        return Boolean.hashCode(this.f7629f) + ((this.f7628e.hashCode() + ((this.f7627d.hashCode() + (this.f7626c.hashCode() * 31)) * 31)) * 31);
    }

    @qd.l
    public final Function2<androidx.compose.ui.unit.v, androidx.compose.ui.unit.c, androidx.compose.ui.unit.c> j() {
        return this.f7628e;
    }

    @Override // androidx.compose.ui.node.g1
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public void d(@qd.l w wVar) {
        wVar.tc(this.f7626c);
        wVar.pc(this.f7627d);
        wVar.uc(this.f7628e);
        wVar.oc(this.f7629f);
    }
}