package androidx.compose.animation;

import androidx.compose.runtime.a6;
import androidx.compose.runtime.b5;
import androidx.compose.ui.g0;
import androidx.compose.ui.layout.t2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: RenderInTransitionOverlayNodeElement.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0001HB%\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ#\u0010\u0014\u001a\u00020\u0013*\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0013\u0010\u0018\u001a\u00020\u0017*\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001c\u0010\u001bR\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R(\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R+\u0010\u000b\u001a\u00020\n2\u0006\u0010)\u001a\u00020\n8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R$\u00105\u001a\u00020\b2\u0006\u00100\u001a\u00020\b8\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\b1\u00102\"\u0004\b3\u00104R$\u0010;\u001a\u0002062\u0006\u00100\u001a\u0002068\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\b7\u00108\"\u0004\b9\u0010:R\u001c\u0010?\u001a\b\u0018\u00010<R\u00020\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u0013\u0010C\u001a\u0004\u0018\u00010@8F¢\u0006\u0006\u001a\u0004\bA\u0010BR\u0013\u0010G\u001a\u0004\u0018\u00010D8F¢\u0006\u0006\u001a\u0004\bE\u0010F¨\u0006I"}, d2 = {"Landroidx/compose/animation/n1;", "Landroidx/compose/ui/g0$d;", "Landroidx/compose/ui/node/g0;", "Landroidx/compose/ui/node/t;", "Landroidx/compose/ui/modifier/j;", "Landroidx/compose/animation/c2;", "sharedScope", "Lkotlin/Function0;", "", "renderInOverlay", "", "zIndexInOverlay", "<init>", "(Landroidx/compose/animation/c2;Lkotlin/jvm/functions/Function0;F)V", "Landroidx/compose/ui/layout/h1;", "Landroidx/compose/ui/layout/e1;", "measurable", "Landroidx/compose/ui/unit/c;", "constraints", "Landroidx/compose/ui/layout/g1;", "i", "(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;J)Landroidx/compose/ui/layout/g1;", "Landroidx/compose/ui/graphics/drawscope/c;", "", "S", "(Landroidx/compose/ui/graphics/drawscope/c;)V", "Pb", "()V", "Qb", "p", "Landroidx/compose/animation/c2;", "nc", "()Landroidx/compose/animation/c2;", "sc", "(Landroidx/compose/animation/c2;)V", "q", "Lkotlin/jvm/functions/Function0;", "mc", "()Lkotlin/jvm/functions/Function0;", "rc", "(Lkotlin/jvm/functions/Function0;)V", "<set-?>", "r", "Landroidx/compose/runtime/b5;", "oc", "()F", "tc", "(F)V", "value", "s", "Z", "pc", "(Z)V", "enabled", "Lo0/g;", "t", "J", "qc", "(J)V", "positionInOverlay", "Landroidx/compose/animation/n1$a;", "u", "Landroidx/compose/animation/n1$a;", "layerWithRenderer", "Landroidx/compose/animation/x1;", "lc", "()Landroidx/compose/animation/x1;", "parentState", "Landroidx/compose/ui/graphics/layer/c;", "kc", "()Landroidx/compose/ui/graphics/layer/c;", "layer", "a", "animation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nRenderInTransitionOverlayNodeElement.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RenderInTransitionOverlayNodeElement.kt\nandroidx/compose/animation/RenderInTransitionOverlayNode\n+ 2 SnapshotFloatState.kt\nandroidx/compose/runtime/PrimitiveSnapshotStateKt__SnapshotFloatStateKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,192:1\n80#2:193\n113#2,2:194\n1#3:196\n*S KotlinDebug\n*F\n+ 1 RenderInTransitionOverlayNodeElement.kt\nandroidx/compose/animation/RenderInTransitionOverlayNode\n*L\n87#1:193\n87#1:194,2\n*E\n"})
public final class n1 extends g0.d implements androidx.compose.ui.node.g0, androidx.compose.ui.node.t, androidx.compose.ui.modifier.j {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final int f7422v = 8;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @qd.l
    private c2 f7423p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @qd.l
    private Function0<Boolean> f7424q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @qd.l
    private final b5 f7425r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f7426s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private long f7427t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @qd.m
    private a f7428u;

    /* JADX INFO: compiled from: RenderInTransitionOverlayNodeElement.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\u0011\u001a\u0004\u0018\u00010\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0010R\u0014\u0010\u0015\u001a\u00020\u00128VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Landroidx/compose/animation/n1$a;", "Landroidx/compose/animation/a1;", "Landroidx/compose/ui/graphics/layer/c;", "layer", "<init>", "(Landroidx/compose/animation/n1;Landroidx/compose/ui/graphics/layer/c;)V", "Landroidx/compose/ui/graphics/drawscope/f;", "drawScope", "", "b", "(Landroidx/compose/ui/graphics/drawscope/f;)V", "a", "Landroidx/compose/ui/graphics/layer/c;", "c", "()Landroidx/compose/ui/graphics/layer/c;", "Landroidx/compose/animation/x1;", "()Landroidx/compose/animation/x1;", "parentState", "", "getZIndex", "()F", "zIndex", "animation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nRenderInTransitionOverlayNodeElement.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RenderInTransitionOverlayNodeElement.kt\nandroidx/compose/animation/RenderInTransitionOverlayNode$LayerWithRenderer\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 5 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n*L\n1#1,192:1\n65#2:193\n69#2:196\n60#3:194\n70#3:197\n22#4:195\n120#5,7:198\n*S KotlinDebug\n*F\n+ 1 RenderInTransitionOverlayNodeElement.kt\nandroidx/compose/animation/RenderInTransitionOverlayNode$LayerWithRenderer\n*L\n129#1:193\n129#1:196\n129#1:194\n129#1:197\n129#1:195\n129#1:198,7\n*E\n"})
    private final class a implements a1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final androidx.compose.ui.graphics.layer.c f7429a;

        public a(@qd.l androidx.compose.ui.graphics.layer.c cVar) {
            this.f7429a = cVar;
        }

        @Override // androidx.compose.animation.a1
        @qd.m
        public x1 a() {
            return n1.this.lc();
        }

        @Override // androidx.compose.animation.a1
        public void b(@qd.l androidx.compose.ui.graphics.drawscope.f fVar) {
            if (n1.this.f7426s) {
                n1 n1Var = n1.this;
                float fIntBitsToFloat = Float.intBitsToFloat((int) (n1Var.f7427t >> 32));
                float fIntBitsToFloat2 = Float.intBitsToFloat((int) (n1Var.f7427t & 4294967295L));
                fVar.j5().j().c(fIntBitsToFloat, fIntBitsToFloat2);
                try {
                    androidx.compose.ui.graphics.layer.e.a(fVar, this.f7429a);
                } finally {
                    fVar.j5().j().c(-fIntBitsToFloat, -fIntBitsToFloat2);
                }
            }
        }

        @qd.l
        public final androidx.compose.ui.graphics.layer.c c() {
            return this.f7429a;
        }

        @Override // androidx.compose.animation.a1
        public float getZIndex() {
            return n1.this.oc();
        }
    }

    /* JADX INFO: compiled from: RenderInTransitionOverlayNodeElement.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/graphics/drawscope/f;", "", "d", "(Landroidx/compose/ui/graphics/drawscope/f;)V"}, k = 3, mv = {2, 1, 0})
    static final class b extends Lambda implements Function1<androidx.compose.ui.graphics.drawscope.f, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.graphics.drawscope.c f7431b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(androidx.compose.ui.graphics.drawscope.c cVar) {
            super(1);
            this.f7431b = cVar;
        }

        public final void d(androidx.compose.ui.graphics.drawscope.f fVar) {
            this.f7431b.d6();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.ui.graphics.drawscope.f fVar) {
            d(fVar);
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: RenderInTransitionOverlayNodeElement.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/layout/t2$a;", "", "d", "(Landroidx/compose/ui/layout/t2$a;)V"}, k = 3, mv = {2, 1, 0})
    static final class c extends Lambda implements Function1<t2.a, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.layout.h1 f7432b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ n1 f7433c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.layout.t2 f7434d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(androidx.compose.ui.layout.h1 h1Var, n1 n1Var, androidx.compose.ui.layout.t2 t2Var) {
            super(1);
            this.f7432b = h1Var;
            this.f7433c = n1Var;
            this.f7434d = t2Var;
        }

        public final void d(t2.a aVar) {
            if (!this.f7432b.M7()) {
                if (!this.f7433c.mc().invoke().booleanValue()) {
                    this.f7433c.pc(false);
                } else if (aVar.X() != null) {
                    n1 n1Var = this.f7433c;
                    n1Var.pc(true);
                    androidx.compose.ui.layout.j0 j0VarN = n1Var.nc().n();
                    androidx.compose.ui.layout.j0 j0VarX = androidx.compose.ui.node.k.x(n1Var);
                    o0.g.f114490b.getClass();
                    n1Var.qc(j0VarN.w0(j0VarX, o0.g.f114491c));
                }
            }
            t2.a.P(aVar, this.f7434d, 0, 0, 0.0f, 4, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(t2.a aVar) {
            d(aVar);
            return Unit.f107790a;
        }
    }

    public n1(@qd.l c2 c2Var, @qd.l Function0<Boolean> function0, float f10) {
        this.f7423p = c2Var;
        this.f7424q = function0;
        this.f7425r = a6.b(f10);
        o0.g.f114490b.getClass();
        this.f7427t = o0.g.f114491c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void pc(boolean z10) {
        if (z10 != this.f7426s) {
            Function0 function0H = this.f7423p.h();
            if (function0H != null) {
                function0H.invoke();
            }
            androidx.compose.ui.node.u.b(this);
            this.f7426s = z10;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void qc(long j10) {
        if (o0.g.l(j10, this.f7427t)) {
            return;
        }
        Function0 function0H = this.f7423p.h();
        if (function0H != null) {
            function0H.invoke();
        }
        androidx.compose.ui.node.u.b(this);
        this.f7427t = j10;
    }

    @Override // androidx.compose.ui.g0.d
    public void Pb() {
        a aVar = new a(androidx.compose.ui.node.k.A(this).q0().b());
        this.f7423p.u(aVar);
        this.f7428u = aVar;
    }

    @Override // androidx.compose.ui.g0.d
    public void Qb() {
        a aVar = this.f7428u;
        if (aVar != null) {
            this.f7423p.v(aVar);
            androidx.compose.ui.node.k.A(this).q0().c(aVar.c());
        }
    }

    @Override // androidx.compose.ui.node.t
    public void S(@qd.l androidx.compose.ui.graphics.drawscope.c cVar) {
        androidx.compose.ui.graphics.layer.c cVarKc = kc();
        if (cVarKc == null) {
            throw new IllegalArgumentException("Error: layer never initialized");
        }
        androidx.compose.ui.graphics.drawscope.f.G5(cVar, cVarKc, 0L, new b(cVar), 1, null);
        if (this.f7426s) {
            return;
        }
        androidx.compose.ui.graphics.layer.e.a(cVar, cVarKc);
    }

    @Override // androidx.compose.ui.node.g0
    @qd.l
    public androidx.compose.ui.layout.g1 i(@qd.l androidx.compose.ui.layout.h1 h1Var, @qd.l androidx.compose.ui.layout.e1 e1Var, long j10) {
        androidx.compose.ui.layout.t2 t2VarZ0 = e1Var.Z0(j10);
        return androidx.compose.ui.layout.h1.h8(h1Var, t2VarZ0.w1(), t2VarZ0.t1(), null, new c(h1Var, this, t2VarZ0), 4, null);
    }

    @qd.m
    public final androidx.compose.ui.graphics.layer.c kc() {
        a aVar = this.f7428u;
        if (aVar != null) {
            return aVar.c();
        }
        return null;
    }

    @qd.m
    public final x1 lc() {
        return (x1) L(v1.a());
    }

    @qd.l
    public final Function0<Boolean> mc() {
        return this.f7424q;
    }

    @qd.l
    public final c2 nc() {
        return this.f7423p;
    }

    public final float oc() {
        return this.f7425r.d();
    }

    public final void rc(@qd.l Function0<Boolean> function0) {
        this.f7424q = function0;
    }

    public final void sc(@qd.l c2 c2Var) {
        this.f7423p = c2Var;
    }

    public final void tc(float f10) {
        this.f7425r.A(f10);
    }
}