package androidx.compose.animation;

import androidx.compose.animation.core.n3;
import androidx.compose.ui.g0;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: EnterExitTransition.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u001b\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002BC\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u001c\u0010\t\u001a\u0018\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006R\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0013\u0010\u0012\u001a\u00020\u0011*\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R(\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R8\u0010\t\u001a\u0018\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006R\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\"\u0010\u000b\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\"\u0010\r\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+¨\u0006,"}, d2 = {"Landroidx/compose/animation/f3;", "Landroidx/compose/ui/g0$d;", "Landroidx/compose/ui/node/t;", "Landroidx/compose/animation/core/n3;", "Landroidx/compose/animation/i0;", "transition", "Landroidx/compose/animation/core/n3$a;", "Landroidx/compose/ui/graphics/h2;", "Landroidx/compose/animation/core/u;", "veilAnimation", "Landroidx/compose/animation/n0;", "enter", "Landroidx/compose/animation/p0;", "exit", "<init>", "(Landroidx/compose/animation/core/n3;Landroidx/compose/animation/core/n3$a;Landroidx/compose/animation/n0;Landroidx/compose/animation/p0;)V", "Landroidx/compose/ui/graphics/drawscope/c;", "", "S", "(Landroidx/compose/ui/graphics/drawscope/c;)V", "p", "Landroidx/compose/animation/core/n3;", "ic", "()Landroidx/compose/animation/core/n3;", "mc", "(Landroidx/compose/animation/core/n3;)V", "q", "Landroidx/compose/animation/core/n3$a;", "jc", "()Landroidx/compose/animation/core/n3$a;", "nc", "(Landroidx/compose/animation/core/n3$a;)V", "r", "Landroidx/compose/animation/n0;", "gc", "()Landroidx/compose/animation/n0;", "kc", "(Landroidx/compose/animation/n0;)V", "s", "Landroidx/compose/animation/p0;", "hc", "()Landroidx/compose/animation/p0;", "lc", "(Landroidx/compose/animation/p0;)V", "animation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nEnterExitTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EnterExitTransition.kt\nandroidx/compose/animation/VeilModifierNode\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n+ 5 Offset.kt\nandroidx/compose/ui/geometry/Offset\n*L\n1#1,1464:1\n54#2:1465\n59#2:1467\n85#3:1466\n90#3:1468\n53#3,3:1470\n33#4:1469\n150#5:1473\n*S KotlinDebug\n*F\n+ 1 EnterExitTransition.kt\nandroidx/compose/animation/VeilModifierNode\n*L\n1453#1:1465\n1453#1:1467\n1453#1:1466\n1453#1:1468\n1453#1:1470,3\n1453#1:1469\n1457#1:1473\n*E\n"})
final class f3 extends g0.d implements androidx.compose.ui.node.t {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @qd.l
    private n3<i0> f7123p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @qd.l
    private n3<i0>.a<androidx.compose.ui.graphics.h2, androidx.compose.animation.core.u> f7124q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @qd.l
    private n0 f7125r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @qd.l
    private p0 f7126s;

    /* JADX INFO: compiled from: EnterExitTransition.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/animation/core/n3$b;", "Landroidx/compose/animation/i0;", "Landroidx/compose/animation/core/z0;", "Landroidx/compose/ui/graphics/h2;", "d", "(Landroidx/compose/animation/core/n3$b;)Landroidx/compose/animation/core/z0;"}, k = 3, mv = {2, 1, 0})
    static final class a extends Lambda implements Function1<n3.b<i0>, androidx.compose.animation.core.z0<androidx.compose.ui.graphics.h2>> {
        a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final androidx.compose.animation.core.z0<androidx.compose.ui.graphics.h2> invoke(n3.b<i0> bVar) {
            androidx.compose.animation.core.z0<androidx.compose.ui.graphics.h2> z0VarG;
            androidx.compose.animation.core.z0<androidx.compose.ui.graphics.h2> z0VarG2;
            i0 i0Var = i0.PreEnter;
            i0 i0Var2 = i0.Visible;
            if (bVar.f(i0Var, i0Var2)) {
                d3 d3VarP = f3.this.gc().b().p();
                return (d3VarP == null || (z0VarG2 = d3VarP.g()) == null) ? l0.f7297c : z0VarG2;
            }
            if (!bVar.f(i0Var2, i0.PostExit)) {
                return l0.f7297c;
            }
            d3 d3VarP2 = f3.this.hc().c().p();
            return (d3VarP2 == null || (z0VarG = d3VarP2.g()) == null) ? l0.f7297c : z0VarG;
        }
    }

    /* JADX INFO: compiled from: EnterExitTransition.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/animation/i0;", "it", "Landroidx/compose/ui/graphics/h2;", "d", "(Landroidx/compose/animation/i0;)J"}, k = 3, mv = {2, 1, 0})
    static final class b extends Lambda implements Function1<i0, androidx.compose.ui.graphics.h2> {

        /* JADX INFO: compiled from: EnterExitTransition.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final /* synthetic */ class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f7129a;

            static {
                int[] iArr = new int[i0.values().length];
                try {
                    iArr[i0.Visible.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[i0.PreEnter.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[i0.PostExit.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f7129a = iArr;
            }
        }

        b() {
            super(1);
        }

        public final long d(i0 i0Var) {
            int i10 = a.f7129a[i0Var.ordinal()];
            if (i10 == 1) {
                d3 d3VarP = f3.this.gc().b().p();
                if (d3VarP != null) {
                    return d3VarP.j();
                }
                d3 d3VarP2 = f3.this.hc().c().p();
                if (d3VarP2 != null) {
                    return d3VarP2.h();
                }
                androidx.compose.ui.graphics.h2.f32494b.getClass();
                return androidx.compose.ui.graphics.h2.f32506n;
            }
            if (i10 == 2) {
                d3 d3VarP3 = f3.this.gc().b().p();
                if (d3VarP3 != null) {
                    return d3VarP3.h();
                }
                androidx.compose.ui.graphics.h2.f32494b.getClass();
                return androidx.compose.ui.graphics.h2.f32506n;
            }
            if (i10 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            d3 d3VarP4 = f3.this.hc().c().p();
            if (d3VarP4 != null) {
                return d3VarP4.j();
            }
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            return androidx.compose.ui.graphics.h2.f32506n;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ androidx.compose.ui.graphics.h2 invoke(i0 i0Var) {
            return androidx.compose.ui.graphics.h2.n(d(i0Var));
        }
    }

    public f3(@qd.l n3<i0> n3Var, @qd.l n3<i0>.a<androidx.compose.ui.graphics.h2, androidx.compose.animation.core.u> aVar, @qd.l n0 n0Var, @qd.l p0 p0Var) {
        this.f7123p = n3Var;
        this.f7124q = aVar;
        this.f7125r = n0Var;
        this.f7126s = p0Var;
    }

    @Override // androidx.compose.ui.node.t
    public void S(@qd.l androidx.compose.ui.graphics.drawscope.c cVar) {
        long jFloatToRawIntBits;
        cVar.d6();
        n3.a.C0038a c0038a = (n3.a.C0038a) this.f7124q.a(new a(), new b());
        if (androidx.compose.ui.graphics.h2.A(((androidx.compose.ui.graphics.h2) c0038a.getValue()).M()) == 0.0f) {
            return;
        }
        d3 d3VarP = this.f7125r.b().p();
        if (d3VarP == null) {
            d3VarP = this.f7126s.c().p();
        }
        if (d3VarP == null || !d3VarP.i()) {
            androidx.compose.ui.graphics.drawscope.f.e5(cVar, ((androidx.compose.ui.graphics.h2) c0038a.getValue()).M(), 0L, 0L, 0.0f, null, null, 0, 126, null);
            return;
        }
        androidx.compose.ui.layout.j0 j0VarX = androidx.compose.ui.node.k.x(this);
        androidx.compose.ui.layout.j0 j0VarH0 = j0VarX.h0();
        if (j0VarH0 != null) {
            long jB = j0VarH0.b();
            jFloatToRawIntBits = (((long) Float.floatToRawIntBits((int) (jB & 4294967295L))) & 4294967295L) | (Float.floatToRawIntBits((int) (jB >> 32)) << 32);
        } else {
            o0.n.f114514b.getClass();
            jFloatToRawIntBits = o0.n.f114515c;
        }
        androidx.compose.ui.graphics.drawscope.f.e5(cVar, ((androidx.compose.ui.graphics.h2) c0038a.getValue()).M(), androidx.compose.ui.layout.k0.g(j0VarX) ^ (-9223372034707292160L), jFloatToRawIntBits, 0.0f, null, null, 0, 120, null);
    }

    @qd.l
    public final n0 gc() {
        return this.f7125r;
    }

    @qd.l
    public final p0 hc() {
        return this.f7126s;
    }

    @qd.l
    public final n3<i0> ic() {
        return this.f7123p;
    }

    @qd.l
    public final n3<i0>.a<androidx.compose.ui.graphics.h2, androidx.compose.animation.core.u> jc() {
        return this.f7124q;
    }

    public final void kc(@qd.l n0 n0Var) {
        this.f7125r = n0Var;
    }

    public final void lc(@qd.l p0 p0Var) {
        this.f7126s = p0Var;
    }

    public final void mc(@qd.l n3<i0> n3Var) {
        this.f7123p = n3Var;
    }

    public final void nc(@qd.l n3<i0>.a<androidx.compose.ui.graphics.h2, androidx.compose.animation.core.u> aVar) {
        this.f7124q = aVar;
    }
}