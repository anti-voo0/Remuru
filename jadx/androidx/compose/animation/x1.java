package androidx.compose.animation;

import androidx.compose.animation.b2;
import androidx.compose.runtime.a6;
import androidx.compose.runtime.b5;
import androidx.compose.runtime.e5;
import androidx.compose.runtime.f7;
import androidx.compose.runtime.y8;
import androidx.compose.ui.graphics.d4;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: SharedElementEntry.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b.\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002BG\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\t\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001f\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001aH\u0016¢\u0006\u0004\b \u0010\u001eR+\u0010(\u001a\u00020\t2\u0006\u0010!\u001a\u00020\t8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R+\u0010\u0011\u001a\u00020\u00102\u0006\u0010!\u001a\u00020\u00108V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b\u001b\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R+\u0010\r\u001a\u00020\t2\u0006\u0010!\u001a\u00020\t8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0016\u0010#\u001a\u0004\b.\u0010%\"\u0004\b/\u0010'R+\u0010\u0004\u001a\u00020\u00032\u0006\u0010!\u001a\u00020\u00038F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b0\u0010#\u001a\u0004\b1\u00102\"\u0004\b3\u00104R+\u0010\u0006\u001a\u00020\u00052\u0006\u0010!\u001a\u00020\u00058F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b5\u0010#\u001a\u0004\b0\u00106\"\u0004\b7\u00108R+\u0010\b\u001a\u00020\u00072\u0006\u0010!\u001a\u00020\u00078F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b9\u0010#\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R+\u0010\n\u001a\u00020\t2\u0006\u0010!\u001a\u00020\t8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b>\u0010#\u001a\u0004\b?\u0010%\"\u0004\b@\u0010'R+\u0010\f\u001a\u00020\u000b2\u0006\u0010!\u001a\u00020\u000b8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bA\u0010#\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR+\u0010\u000f\u001a\u00020\u000e2\u0006\u0010!\u001a\u00020\u000e8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b:\u0010#\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR$\u0010N\u001a\u0004\u0018\u00010I8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010J\u001a\u0004\b9\u0010K\"\u0004\bL\u0010MR$\u0010S\u001a\u0004\u0018\u00010\u00008\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b.\u0010O\u001a\u0004\b\"\u0010P\"\u0004\bQ\u0010RR$\u0010Y\u001a\u0004\u0018\u00010T8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b?\u0010U\u001a\u0004\b5\u0010V\"\u0004\bW\u0010XR/\u0010^\u001a\u0004\u0018\u00010Z2\b\u0010!\u001a\u0004\u0018\u00010Z8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b1\u0010#\u001a\u0004\b>\u0010[\"\u0004\b\\\u0010]R\u0014\u0010`\u001a\u00020\t8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b_\u0010%R\u0011\u0010b\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\ba\u0010%R\u0011\u0010d\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\bc\u0010%R\u0014\u0010f\u001a\u00020\t8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\be\u0010%R\u0011\u0010h\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\bg\u0010%¨\u0006i"}, d2 = {"Landroidx/compose/animation/x1;", "Landroidx/compose/animation/a1;", "Landroidx/compose/runtime/f7;", "Landroidx/compose/animation/w1;", "sharedElement", "Landroidx/compose/animation/t;", "boundsAnimation", "Landroidx/compose/animation/b2$b;", "placeholderSize", "", "renderOnlyWhenVisible", "Landroidx/compose/animation/b2$a;", "overlayClip", "renderInOverlayDuringTransition", "Landroidx/compose/animation/b2$e;", "userState", "", "zIndex", "<init>", "(Landroidx/compose/animation/w1;Landroidx/compose/animation/t;Landroidx/compose/animation/b2$b;ZLandroidx/compose/animation/b2$a;ZLandroidx/compose/animation/b2$e;F)V", "Lo0/j;", "previousTargetBoundsBeforeLosingTarget", "c", "(Lo0/j;)Lo0/j;", "Landroidx/compose/ui/graphics/drawscope/f;", "drawScope", "", "b", "(Landroidx/compose/ui/graphics/drawscope/f;)V", "j", "()V", "w", "q", "<set-?>", "a", "Landroidx/compose/runtime/e5;", "t", "()Z", "v", "(Z)V", "isAttached", "Landroidx/compose/runtime/b5;", "getZIndex", "()F", "I", "(F)V", "k", "E", "d", "m", "()Landroidx/compose/animation/w1;", "G", "(Landroidx/compose/animation/w1;)V", "e", "()Landroidx/compose/animation/t;", "x", "(Landroidx/compose/animation/t;)V", "f", "i", "()Landroidx/compose/animation/b2$b;", "D", "(Landroidx/compose/animation/b2$b;)V", "g", "l", "F", "h", "()Landroidx/compose/animation/b2$a;", "B", "(Landroidx/compose/animation/b2$a;)V", "s", "()Landroidx/compose/animation/b2$e;", "H", "(Landroidx/compose/animation/b2$e;)V", "Landroidx/compose/ui/graphics/d4;", "Landroidx/compose/ui/graphics/d4;", "()Landroidx/compose/ui/graphics/d4;", "z", "(Landroidx/compose/ui/graphics/d4;)V", "clipPathInOverlay", "Landroidx/compose/animation/x1;", "()Landroidx/compose/animation/x1;", "C", "(Landroidx/compose/animation/x1;)V", "parentState", "Landroidx/compose/animation/x;", "Landroidx/compose/animation/x;", "()Landroidx/compose/animation/x;", "y", "(Landroidx/compose/animation/x;)V", "boundsProvider", "Landroidx/compose/ui/graphics/layer/c;", "()Landroidx/compose/ui/graphics/layer/c;", "A", "(Landroidx/compose/ui/graphics/layer/c;)V", "layer", "n", "shouldRenderAtAll", "u", "isEnabled", "r", "target", "o", "shouldRenderInOverlay", "p", "shouldRenderInPlace", "animation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nSharedElementEntry.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SharedElementEntry.kt\nandroidx/compose/animation/SharedElementEntry\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 SnapshotFloatState.kt\nandroidx/compose/runtime/PrimitiveSnapshotStateKt__SnapshotFloatStateKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 6 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 7 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 8 SharedTransitionStateMachine.kt\nandroidx/compose/animation/SharedTransitionStateMachineKt\n+ 9 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n*L\n1#1,145:1\n85#2:146\n117#2,2:147\n85#2:152\n117#2,2:153\n85#2:155\n117#2,2:156\n85#2:158\n117#2,2:159\n85#2:161\n117#2,2:162\n85#2:164\n117#2,2:165\n85#2:167\n117#2,2:168\n85#2:170\n117#2,2:171\n85#2:217\n117#2,2:218\n80#3:149\n113#3,2:150\n1#4:173\n71#5:174\n65#5:175\n73#5:178\n69#5:179\n60#6:176\n70#6:180\n22#7:177\n33#8,4:181\n221#9,5:185\n249#9,9:190\n120#9,7:199\n259#9,4:206\n120#9,7:210\n*S KotlinDebug\n*F\n+ 1 SharedElementEntry.kt\nandroidx/compose/animation/SharedElementEntry\n*L\n44#1:146\n44#1:147,2\n47#1:152\n47#1:153,2\n48#1:155\n48#1:156,2\n49#1:158\n49#1:159,2\n50#1:161\n50#1:162,2\n51#1:164\n51#1:165,2\n52#1:167\n52#1:168,2\n53#1:170\n53#1:171,2\n101#1:217\n101#1:218,2\n45#1:149\n45#1:150,2\n80#1:174\n80#1:175\n80#1:178\n80#1:179\n80#1:176\n80#1:180\n80#1:177\n81#1:181,4\n86#1:185,5\n86#1:190,9\n86#1:199,7\n86#1:206,4\n87#1:210,7\n*E\n"})
public final class x1 implements a1, f7 {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int f7683n = 8;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final b5 f7685b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final e5 f7686c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final e5 f7687d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final e5 f7688e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final e5 f7689f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private final e5 f7690g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private final e5 f7691h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private final e5 f7692i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.m
    private d4 f7693j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.m
    private x1 f7694k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.m
    private x f7695l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final e5 f7684a = y8.g(Boolean.FALSE, null, 2, null);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @qd.l
    private final e5 f7696m = y8.g(null, null, 2, null);

    public x1(@qd.l w1 w1Var, @qd.l t tVar, @qd.l b2.b bVar, boolean z10, @qd.l b2.a aVar, boolean z11, @qd.l b2.e eVar, float f10) {
        this.f7685b = a6.b(f10);
        this.f7686c = y8.g(Boolean.valueOf(z11), null, 2, null);
        this.f7687d = y8.g(w1Var, null, 2, null);
        this.f7688e = y8.g(tVar, null, 2, null);
        this.f7689f = y8.g(bVar, null, 2, null);
        this.f7690g = y8.g(Boolean.valueOf(z10), null, 2, null);
        this.f7691h = y8.g(aVar, null, 2, null);
        this.f7692i = y8.g(eVar, null, 2, null);
    }

    private final boolean n() {
        if (d().h()) {
            return true;
        }
        return (m().m().d() && !m().m().b()) || !l();
    }

    public final void A(@qd.m androidx.compose.ui.graphics.layer.c cVar) {
        this.f7696m.setValue(cVar);
    }

    public final void B(@qd.l b2.a aVar) {
        this.f7691h.setValue(aVar);
    }

    public void C(@qd.m x1 x1Var) {
        this.f7694k = x1Var;
    }

    public final void D(@qd.l b2.b bVar) {
        this.f7689f.setValue(bVar);
    }

    public final void E(boolean z10) {
        this.f7686c.setValue(Boolean.valueOf(z10));
    }

    public final void F(boolean z10) {
        this.f7690g.setValue(Boolean.valueOf(z10));
    }

    public final void G(@qd.l w1 w1Var) {
        this.f7687d.setValue(w1Var);
    }

    public final void H(@qd.l b2.e eVar) {
        this.f7692i.setValue(eVar);
    }

    public void I(float f10) {
        this.f7685b.A(f10);
    }

    @Override // androidx.compose.animation.a1
    @qd.m
    public x1 a() {
        return this.f7694k;
    }

    @Override // androidx.compose.animation.a1
    public void b(@qd.l androidx.compose.ui.graphics.drawscope.f fVar) {
        o0.j jVarC;
        androidx.compose.ui.graphics.layer.c cVarG = g();
        if (cVarG == null || (jVarC = m().m().c()) == null || !o()) {
            return;
        }
        long jE = jVarC.E();
        float fIntBitsToFloat = Float.intBitsToFloat((int) (jE >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jE & 4294967295L));
        d4 d4Var = this.f7693j;
        if (d4Var == null) {
            fVar.j5().j().c(fIntBitsToFloat, fIntBitsToFloat2);
            try {
                androidx.compose.ui.graphics.layer.e.a(fVar, cVarG);
                return;
            } finally {
            }
        }
        androidx.compose.ui.graphics.g2.f32486b.getClass();
        int i10 = androidx.compose.ui.graphics.g2.f32488d;
        androidx.compose.ui.graphics.drawscope.d dVarJ5 = fVar.j5();
        long jE2 = dVarJ5.e();
        dVarJ5.g().I();
        try {
            dVarJ5.j().d(d4Var, i10);
            fVar.j5().j().c(fIntBitsToFloat, fIntBitsToFloat2);
            try {
                androidx.compose.ui.graphics.layer.e.a(fVar, cVarG);
            } finally {
            }
        } finally {
            f1.a(dVarJ5, jE2);
        }
    }

    @qd.m
    public final o0.j c(@qd.l o0.j jVar) {
        b2.d dVarB = s().b();
        s();
        androidx.compose.ui.unit.w.h(m().l().k().b());
        dVarB.getClass();
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @qd.l
    public final t d() {
        return (t) this.f7688e.getValue();
    }

    @qd.m
    public final x e() {
        return this.f7695l;
    }

    @qd.m
    public final d4 f() {
        return this.f7693j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @qd.m
    public final androidx.compose.ui.graphics.layer.c g() {
        return (androidx.compose.ui.graphics.layer.c) this.f7696m.getValue();
    }

    @Override // androidx.compose.animation.a1
    public float getZIndex() {
        return this.f7685b.d();
    }

    @qd.l
    public final b2.a h() {
        return (b2.a) this.f7691h.getValue();
    }

    @qd.l
    public final b2.b i() {
        return (b2.b) this.f7689f.getValue();
    }

    @Override // androidx.compose.runtime.f7
    public void j() {
        m().l().s(this);
        m().p();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean k() {
        return ((Boolean) this.f7686c.getValue()).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean l() {
        return ((Boolean) this.f7690g.getValue()).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @qd.l
    public final w1 m() {
        return (w1) this.f7687d.getValue();
    }

    public final boolean o() {
        return n() && m().f() && u() && k() && m().l().o();
    }

    public final boolean p() {
        if (m().f()) {
            return !o() && n();
        }
        return true;
    }

    @Override // androidx.compose.runtime.f7
    public void q() {
    }

    public final boolean r() {
        return d().h();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @qd.l
    public final b2.e s() {
        return (b2.e) this.f7692i.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean t() {
        return ((Boolean) this.f7684a.getValue()).booleanValue();
    }

    public final boolean u() {
        b2.e eVarS = s();
        if (!t()) {
            return false;
        }
        eVarS.h();
        return true;
    }

    public final void v(boolean z10) {
        this.f7684a.setValue(Boolean.valueOf(z10));
    }

    @Override // androidx.compose.runtime.f7
    public void w() {
        m().l().t(this);
        m().p();
    }

    public final void x(@qd.l t tVar) {
        this.f7688e.setValue(tVar);
    }

    public final void y(@qd.m x xVar) {
        this.f7695l = xVar;
    }

    public final void z(@qd.m d4 d4Var) {
        this.f7693j = d4Var;
    }
}