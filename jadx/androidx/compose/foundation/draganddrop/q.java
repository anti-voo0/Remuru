package androidx.compose.foundation.draganddrop;

import androidx.compose.runtime.a9;
import androidx.compose.runtime.internal.y0;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.a1;
import androidx.compose.ui.input.pointer.c1;
import androidx.compose.ui.input.pointer.n0;
import androidx.compose.ui.layout.j0;
import androidx.compose.ui.node.f0;
import androidx.compose.ui.node.f2;
import androidx.compose.ui.platform.l5;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: DragAndDropSource.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002Bc\u0012\u0017\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006\u0012+\u0010\r\u001a'\b\u0001\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\bj\u0002`\f¢\u0006\u0002\b\u0006\u0012\u0014\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0015\u0010\u0014J\u0017\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dR3\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#RG\u0010\r\u001a'\b\u0001\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\bj\u0002`\f¢\u0006\u0002\b\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R0\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010\u001f\u001a\u0004\b+\u0010!\"\u0004\b,\u0010#R\u0016\u0010\u001b\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u00101\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u00100R\u0018\u00105\u001a\u0004\u0018\u0001028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104¨\u00066"}, d2 = {"Landroidx/compose/foundation/draganddrop/q;", "Landroidx/compose/ui/node/m;", "Landroidx/compose/ui/node/f0;", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/drawscope/f;", "", "Lkotlin/ExtensionFunctionType;", "drawDragDecoration", "Lkotlin/Function2;", "Landroidx/compose/foundation/draganddrop/t;", "Lkotlin/coroutines/Continuation;", "", "Landroidx/compose/foundation/draganddrop/DragAndDropStartDetector;", "detectDragStart", "Lo0/g;", "Landroidx/compose/ui/draganddrop/l;", "transferData", "<init>", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;)V", "Pb", "()V", "Qb", "Landroidx/compose/ui/layout/j0;", "coordinates", "G", "(Landroidx/compose/ui/layout/j0;)V", "Landroidx/compose/ui/unit/v;", "size", "w", "(J)V", "s", "Lkotlin/jvm/functions/Function1;", "vc", "()Lkotlin/jvm/functions/Function1;", "yc", "(Lkotlin/jvm/functions/Function1;)V", "t", "Lkotlin/jvm/functions/Function2;", "uc", "()Lkotlin/jvm/functions/Function2;", "xc", "(Lkotlin/jvm/functions/Function2;)V", "u", "wc", "zc", "v", "J", "Landroidx/compose/ui/draganddrop/h;", "Landroidx/compose/ui/draganddrop/h;", "dragAndDropModifierNode", "Landroidx/compose/ui/node/f2;", "x", "Landroidx/compose/ui/node/f2;", "inputModifierNode", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
@SourceDebugExtension({"SMAP\nDragAndDropSource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DragAndDropSource.kt\nandroidx/compose/foundation/draganddrop/DragAndDropSourceNode\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,289:1\n1#2:290\n*E\n"})
public final class q extends androidx.compose.ui.node.m implements f0 {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final int f8118y = 8;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @qd.l
    private Function1<? super androidx.compose.ui.graphics.drawscope.f, Unit> f8119s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @qd.l
    private Function2<? super t, ? super Continuation<? super Unit>, ? extends Object> f8120t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @qd.l
    private Function1<? super o0.g, androidx.compose.ui.draganddrop.l> f8121u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private long f8122v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.draganddrop.h f8123w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @qd.m
    private f2 f8124x;

    /* JADX INFO: compiled from: DragAndDropSource.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class a implements PointerInputEventHandler {

        /* JADX INFO: renamed from: androidx.compose.foundation.draganddrop.q$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: DragAndDropSource.kt */
        @Metadata(d1 = {"\u0000\u0081\u0001\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J\u0017\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0006\u0010\u0007JE\u0010\u000f\u001a\u00028\u0000\"\n\b\u0000\u0010\t*\u0004\u0018\u00010\b2'\u0010\u000e\u001a#\b\u0001\u0012\u0004\u0012\u00020\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\f\u0012\u0006\u0012\u0004\u0018\u00010\b0\n¢\u0006\u0002\b\rH\u0096A¢\u0006\u0004\b\u000f\u0010\u0010J\u0014\u0010\u0013\u001a\u00020\u0012*\u00020\u0011H\u0097\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0014\u0010\u0016\u001a\u00020\u0012*\u00020\u0015H\u0097\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0014\u0010\u0019\u001a\u00020\u0018*\u00020\u0011H\u0097\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0014\u0010\u001b\u001a\u00020\u0018*\u00020\u0015H\u0097\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0014\u0010\u001d\u001a\u00020\u0011*\u00020\u0018H\u0097\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0014\u0010\u001f\u001a\u00020\u0011*\u00020\u0012H\u0097\u0001¢\u0006\u0004\b\u001f\u0010\u0014J\u0014\u0010 \u001a\u00020\u0011*\u00020\u0015H\u0097\u0001¢\u0006\u0004\b \u0010\u0017J\u0014\u0010!\u001a\u00020\u0015*\u00020\u0018H\u0097\u0001¢\u0006\u0004\b!\u0010\"J\u0014\u0010#\u001a\u00020\u0015*\u00020\u0012H\u0097\u0001¢\u0006\u0004\b#\u0010$J\u0014\u0010%\u001a\u00020\u0015*\u00020\u0011H\u0097\u0001¢\u0006\u0004\b%\u0010$J\u0014\u0010(\u001a\u00020'*\u00020&H\u0097\u0001¢\u0006\u0004\b(\u0010)J\u0014\u0010,\u001a\u00020+*\u00020*H\u0097\u0001¢\u0006\u0004\b,\u0010-J\u0014\u0010.\u001a\u00020**\u00020+H\u0097\u0001¢\u0006\u0004\b.\u0010-R\u0014\u00102\u001a\u00020/8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b0\u00101R\u0014\u00104\u001a\u00020+8VX\u0096\u0005¢\u0006\u0006\u001a\u0004\b3\u00101R\u0014\u00108\u001a\u0002058\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b6\u00107R$\u0010?\u001a\u0002092\u0006\u0010:\u001a\u0002098V@VX\u0096\u000f¢\u0006\f\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R\u0014\u0010B\u001a\u00020\u00128\u0016X\u0097\u0005¢\u0006\u0006\u001a\u0004\b@\u0010AR\u0014\u0010D\u001a\u00020\u00128\u0016X\u0097\u0005¢\u0006\u0006\u001a\u0004\bC\u0010A¨\u0006E"}, d2 = {"androidx/compose/foundation/draganddrop/q$a$a", "Landroidx/compose/foundation/draganddrop/t;", "Landroidx/compose/ui/input/pointer/n0;", "Lo0/g;", "offset", "", "J", "(J)V", "", "R", "Lkotlin/Function2;", "Landroidx/compose/ui/input/pointer/c;", "Lkotlin/coroutines/Continuation;", "Lkotlin/ExtensionFunctionType;", "block", "T6", "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/ui/unit/i;", "", "va", "(F)F", "Landroidx/compose/ui/unit/a0;", "s8", "(J)F", "", "f8", "(F)I", "Ha", "(J)I", "I4", "(I)F", "K4", "H", "F1", "(I)J", "I1", "(F)J", "i0", "Landroidx/compose/ui/unit/l;", "Lo0/j;", "U4", "(Landroidx/compose/ui/unit/l;)Lo0/j;", "Landroidx/compose/ui/unit/m;", "Lo0/n;", "E5", "(J)J", "O0", "Landroidx/compose/ui/unit/v;", "b", "()J", "size", "n0", "extendedTouchPadding", "Landroidx/compose/ui/platform/l5;", "c", "()Landroidx/compose/ui/platform/l5;", "viewConfiguration", "", "_", "xa", "()Z", "D8", "(Z)V", "interceptOutOfBoundsChildEvents", "a", "()F", "density", "s0", "fontScale", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class C0054a implements t, n0 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final /* synthetic */ n0 f8126a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ q f8127b;

            C0054a(n0 n0Var, q qVar) {
                this.f8127b = qVar;
                this.f8126a = n0Var;
            }

            @Override // androidx.compose.ui.input.pointer.n0
            public void D8(boolean z10) {
                this.f8126a.D8(z10);
            }

            @Override // androidx.compose.ui.unit.e
            @a9
            public long E5(long j10) {
                return this.f8126a.E5(j10);
            }

            @Override // androidx.compose.ui.unit.e
            @a9
            public long F1(int i10) {
                return this.f8126a.F1(i10);
            }

            @Override // androidx.compose.ui.unit.o
            @a9
            public float H(long j10) {
                return this.f8126a.H(j10);
            }

            @Override // androidx.compose.ui.unit.e
            @a9
            public int Ha(long j10) {
                return this.f8126a.Ha(j10);
            }

            @Override // androidx.compose.ui.unit.e
            @a9
            public long I1(float f10) {
                return this.f8126a.I1(f10);
            }

            @Override // androidx.compose.ui.unit.e
            @a9
            public float I4(int i10) {
                return this.f8126a.I4(i10);
            }

            @Override // androidx.compose.foundation.draganddrop.t
            public void J(long j10) {
                this.f8127b.f8123w.J(j10);
            }

            @Override // androidx.compose.ui.unit.e
            @a9
            public float K4(float f10) {
                return this.f8126a.K4(f10);
            }

            @Override // androidx.compose.ui.unit.e
            @a9
            public long O0(long j10) {
                return this.f8126a.O0(j10);
            }

            @Override // androidx.compose.ui.input.pointer.n0
            public <R> Object T6(Function2<? super androidx.compose.ui.input.pointer.c, ? super Continuation<? super R>, ? extends Object> function2, Continuation<? super R> continuation) {
                return this.f8126a.T6(function2, continuation);
            }

            @Override // androidx.compose.ui.unit.e
            @a9
            public o0.j U4(androidx.compose.ui.unit.l lVar) {
                return this.f8126a.U4(lVar);
            }

            @Override // androidx.compose.ui.unit.e
            public float a() {
                return this.f8126a.a();
            }

            @Override // androidx.compose.ui.input.pointer.n0
            public long b() {
                return this.f8126a.b();
            }

            @Override // androidx.compose.ui.input.pointer.n0
            public l5 c() {
                return this.f8126a.c();
            }

            @Override // androidx.compose.ui.unit.e
            @a9
            public int f8(float f10) {
                return this.f8126a.f8(f10);
            }

            @Override // androidx.compose.ui.unit.o
            @a9
            public long i0(float f10) {
                return this.f8126a.i0(f10);
            }

            @Override // androidx.compose.ui.input.pointer.n0
            public long n0() {
                return this.f8126a.n0();
            }

            @Override // androidx.compose.ui.unit.o
            public float s0() {
                return this.f8126a.s0();
            }

            @Override // androidx.compose.ui.unit.e
            @a9
            public float s8(long j10) {
                return this.f8126a.s8(j10);
            }

            @Override // androidx.compose.ui.unit.e
            @a9
            public float va(float f10) {
                return this.f8126a.va(f10);
            }

            @Override // androidx.compose.ui.input.pointer.n0
            public boolean xa() {
                return this.f8126a.xa();
            }
        }

        a() {
        }

        @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
        public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
            Object objInvoke = q.this.uc().invoke(new C0054a(n0Var, q.this), continuation);
            return objInvoke == CoroutineSingletons.COROUTINE_SUSPENDED ? objInvoke : Unit.f107790a;
        }
    }

    public q(@qd.l Function1<? super androidx.compose.ui.graphics.drawscope.f, Unit> function1, @qd.l Function2<? super t, ? super Continuation<? super Unit>, ? extends Object> function2, @qd.l Function1<? super o0.g, androidx.compose.ui.draganddrop.l> function12) {
        this.f8119s = function1;
        this.f8120t = function2;
        this.f8121u = function12;
        androidx.compose.ui.unit.v.f37266b.getClass();
        this.f8122v = androidx.compose.ui.unit.v.f37267c;
        androidx.compose.ui.draganddrop.h hVarC = androidx.compose.ui.draganddrop.g.c(new Function2() { // from class: androidx.compose.foundation.draganddrop.p
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return q.tc(this.f8117a, (androidx.compose.ui.draganddrop.i) obj, (o0.g) obj2);
            }
        });
        gc(hVarC);
        this.f8123w = hVarC;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit tc(q qVar, androidx.compose.ui.draganddrop.i iVar, o0.g gVar) {
        androidx.compose.ui.draganddrop.l lVarInvoke = qVar.f8121u.invoke(gVar);
        if (lVarInvoke != null) {
            iVar.a(lVarInvoke, androidx.compose.ui.unit.w.h(qVar.f8122v), qVar.f8119s);
        }
        return Unit.f107790a;
    }

    @Override // androidx.compose.ui.node.f0
    public void G(@qd.l j0 j0Var) {
        this.f8123w.G(j0Var);
    }

    @Override // androidx.compose.ui.g0.d
    public void Pb() {
        if (this.f8123w.l0()) {
            c1 c1VarA = a1.a(new a());
            gc(c1VarA);
            this.f8124x = c1VarA;
        }
    }

    @Override // androidx.compose.ui.g0.d
    public void Qb() {
        f2 f2Var = this.f8124x;
        if (f2Var != null) {
            nc(f2Var);
        }
    }

    @qd.l
    public final Function2<t, Continuation<? super Unit>, Object> uc() {
        return this.f8120t;
    }

    @qd.l
    public final Function1<androidx.compose.ui.graphics.drawscope.f, Unit> vc() {
        return this.f8119s;
    }

    @Override // androidx.compose.ui.node.f0, androidx.compose.ui.node.e1
    public void w(long j10) {
        this.f8122v = j10;
        this.f8123w.w(j10);
    }

    @qd.l
    public final Function1<o0.g, androidx.compose.ui.draganddrop.l> wc() {
        return this.f8121u;
    }

    public final void xc(@qd.l Function2<? super t, ? super Continuation<? super Unit>, ? extends Object> function2) {
        this.f8120t = function2;
    }

    public final void yc(@qd.l Function1<? super androidx.compose.ui.graphics.drawscope.f, Unit> function1) {
        this.f8119s = function1;
    }

    public final void zc(@qd.l Function1<? super o0.g, androidx.compose.ui.draganddrop.l> function1) {
        this.f8121u = function1;
    }
}