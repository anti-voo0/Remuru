package androidx.compose.ui.draw;

import androidx.compose.ui.g0;
import androidx.compose.ui.graphics.f3;
import androidx.compose.ui.node.s1;
import androidx.compose.ui.node.t1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: DrawModifier.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B(\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0017\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0002\b\t¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0015\u0010\u0013J\u000f\u0010\u0016\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0016\u0010\u0013J\u000f\u0010\u0017\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0017\u0010\u0013J\u000f\u0010\u0018\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0018\u0010\u0013J\u000f\u0010\u0019\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0019\u0010\u0013J\u0013\u0010\u001a\u001a\u00020\u0011*\u00020\rH\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010!\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0018\u0010%\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$RL\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0002\b\t2\u0017\u0010&\u001a\u0013\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0002\b\t8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u0014\u00100\u001a\u00020-8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b.\u0010/R\u0014\u00104\u001a\u0002018VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b2\u00103R\u0014\u00108\u001a\u0002058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b6\u00107R\u0011\u0010<\u001a\u0002098F¢\u0006\u0006\u001a\u0004\b:\u0010;¨\u0006="}, d2 = {"Landroidx/compose/ui/draw/j;", "Landroidx/compose/ui/g0$d;", "Landroidx/compose/ui/draw/i;", "Landroidx/compose/ui/node/s1;", "Landroidx/compose/ui/draw/h;", "Landroidx/compose/ui/draw/k;", "cacheDrawScope", "Lkotlin/Function1;", "Landroidx/compose/ui/draw/r;", "Lkotlin/ExtensionFunctionType;", "block", "<init>", "(Landroidx/compose/ui/draw/k;Lkotlin/jvm/functions/Function1;)V", "Landroidx/compose/ui/graphics/drawscope/c;", "contentDrawScope", "ic", "(Landroidx/compose/ui/graphics/drawscope/c;)Landroidx/compose/ui/draw/r;", "", "Qb", "()V", "Rb", "C4", "X7", "d9", "r0", "u7", "S", "(Landroidx/compose/ui/graphics/drawscope/c;)V", "p", "Landroidx/compose/ui/draw/k;", "", "q", "Z", "isCacheValid", "Landroidx/compose/ui/draw/d0;", "r", "Landroidx/compose/ui/draw/d0;", "cachedGraphicsContext", "value", "s", "Lkotlin/jvm/functions/Function1;", "gc", "()Lkotlin/jvm/functions/Function1;", "jc", "(Lkotlin/jvm/functions/Function1;)V", "Landroidx/compose/ui/unit/e;", "a", "()Landroidx/compose/ui/unit/e;", "density", "Landroidx/compose/ui/unit/x;", "getLayoutDirection", "()Landroidx/compose/ui/unit/x;", "layoutDirection", "Lo0/n;", "e", "()J", "size", "Landroidx/compose/ui/graphics/f3;", "hc", "()Landroidx/compose/ui/graphics/f3;", "graphicsContext", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDrawModifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DrawModifier.kt\nandroidx/compose/ui/draw/CacheDrawModifierNodeImpl\n+ 2 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n*L\n1#1,475:1\n87#2:476\n1#3:477\n78#4,5:478\n*S KotlinDebug\n*F\n+ 1 DrawModifier.kt\nandroidx/compose/ui/draw/CacheDrawModifierNodeImpl\n*L\n266#1:476\n322#1:478,5\n*E\n"})
final class j extends g0.d implements i, s1, h {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @qd.l
    private final k f31946p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f31947q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @qd.m
    private d0 f31948r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @qd.l
    private Function1<? super k, r> f31949s;

    /* JADX INFO: compiled from: DrawModifier.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/compose/ui/graphics/f3;", "d", "()Landroidx/compose/ui/graphics/f3;"}, k = 3, mv = {2, 1, 0})
    static final class a extends Lambda implements Function0<f3> {
        a() {
            super(0);
        }

        public final f3 d() {
            return j.this.hc();
        }

        @Override // kotlin.jvm.functions.Function0
        public f3 invoke() {
            return j.this.hc();
        }
    }

    /* JADX INFO: compiled from: DrawModifier.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "d", "()V"}, k = 3, mv = {2, 1, 0})
    static final class b extends Lambda implements Function0<Unit> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ k f31952c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(k kVar) {
            super(0);
            this.f31952c = kVar;
        }

        public final void d() {
            j.this.gc().invoke(this.f31952c);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            d();
            return Unit.f107790a;
        }
    }

    public j(@qd.l k kVar, @qd.l Function1<? super k, r> function1) {
        this.f31946p = kVar;
        this.f31949s = function1;
        kVar.T(this);
        kVar.Z(new a());
    }

    private final r ic(androidx.compose.ui.graphics.drawscope.c cVar) {
        if (!this.f31947q) {
            k kVar = this.f31946p;
            kVar.Y(null);
            kVar.W(cVar);
            t1.a(this, new b(kVar));
            if (kVar.w() == null) {
                throw androidx.compose.ui.autofill.a.a("DrawResult not defined, did you forget to call onDraw?");
            }
            this.f31947q = true;
        }
        r rVarW = this.f31946p.w();
        Intrinsics.m(rVarW);
        return rVarW;
    }

    @Override // androidx.compose.ui.node.t
    public void C4() {
        d9();
    }

    @Override // androidx.compose.ui.g0.d
    public void Qb() {
        d0 d0Var = this.f31948r;
        if (d0Var != null) {
            d0Var.e();
        }
    }

    @Override // androidx.compose.ui.g0.d
    public void Rb() {
        d9();
    }

    @Override // androidx.compose.ui.node.t
    public void S(@qd.l androidx.compose.ui.graphics.drawscope.c cVar) {
        ic(cVar).a().invoke(cVar);
    }

    @Override // androidx.compose.ui.node.s1
    public void X7() {
        d9();
    }

    @Override // androidx.compose.ui.draw.h
    @qd.l
    public androidx.compose.ui.unit.e a() {
        return androidx.compose.ui.node.k.z(this).a();
    }

    @Override // androidx.compose.ui.draw.i
    public void d9() {
        d0 d0Var = this.f31948r;
        if (d0Var != null) {
            d0Var.e();
        }
        this.f31947q = false;
        this.f31946p.Y(null);
        androidx.compose.ui.node.u.b(this);
    }

    @Override // androidx.compose.ui.draw.h
    public long e() {
        return androidx.compose.ui.unit.w.h(androidx.compose.ui.node.k.u(this, 4).b());
    }

    @qd.l
    public final Function1<k, r> gc() {
        return this.f31949s;
    }

    @Override // androidx.compose.ui.draw.h
    @qd.l
    public androidx.compose.ui.unit.x getLayoutDirection() {
        return androidx.compose.ui.node.k.z(this).getLayoutDirection();
    }

    @qd.l
    public final f3 hc() {
        d0 d0Var = this.f31948r;
        if (d0Var == null) {
            d0Var = new d0();
            this.f31948r = d0Var;
        }
        if (d0Var.d() == null) {
            d0Var.f(androidx.compose.ui.node.k.A(this).q0());
        }
        return d0Var;
    }

    public final void jc(@qd.l Function1<? super k, r> function1) {
        this.f31949s = function1;
        d9();
    }

    @Override // androidx.compose.ui.node.j, androidx.compose.ui.node.f2
    public void r0() {
        d9();
    }

    @Override // androidx.compose.ui.node.j
    public void u7() {
        d9();
    }
}