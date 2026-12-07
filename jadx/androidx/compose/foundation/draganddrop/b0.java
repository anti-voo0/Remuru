package androidx.compose.foundation.draganddrop;

import androidx.compose.foundation.w2;
import androidx.compose.runtime.a9;
import androidx.compose.runtime.internal.y0;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.a1;
import androidx.compose.ui.input.pointer.n0;
import androidx.compose.ui.node.e1;
import androidx.compose.ui.platform.l5;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: LegacyDragAndDropSource.android.kt */
/* JADX INFO: loaded from: classes.dex */
@w2
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002BI\u0012\u0017\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006\u0012'\u0010\f\u001a#\b\u0001\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\b¢\u0006\u0002\b\u0006¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R3\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018RC\u0010\f\u001a#\b\u0001\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\b¢\u0006\u0002\b\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u0016\u0010\u0010\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006!"}, d2 = {"Landroidx/compose/foundation/draganddrop/b0;", "Landroidx/compose/ui/node/m;", "Landroidx/compose/ui/node/e1;", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/drawscope/f;", "", "Lkotlin/ExtensionFunctionType;", "drawDragDecoration", "Lkotlin/Function2;", "Landroidx/compose/foundation/draganddrop/r;", "Lkotlin/coroutines/Continuation;", "", "dragAndDropSourceHandler", "<init>", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;)V", "Landroidx/compose/ui/unit/v;", "size", "w", "(J)V", "s", "Lkotlin/jvm/functions/Function1;", "sc", "()Lkotlin/jvm/functions/Function1;", "uc", "(Lkotlin/jvm/functions/Function1;)V", "t", "Lkotlin/jvm/functions/Function2;", "rc", "()Lkotlin/jvm/functions/Function2;", "tc", "(Lkotlin/jvm/functions/Function2;)V", "u", "J", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
public final class b0 extends androidx.compose.ui.node.m implements e1 {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final int f8079v = 8;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @qd.l
    private Function1<? super androidx.compose.ui.graphics.drawscope.f, Unit> f8080s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @qd.l
    private Function2<? super r, ? super Continuation<? super Unit>, ? extends Object> f8081t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private long f8082u;

    /* JADX INFO: compiled from: LegacyDragAndDropSource.android.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class a implements PointerInputEventHandler {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.draganddrop.e f8084b;

        /* JADX INFO: renamed from: androidx.compose.foundation.draganddrop.b0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: LegacyDragAndDropSource.android.kt */
        @Metadata(d1 = {"\u0000\u0081\u0001\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J\u0017\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0006\u0010\u0007JE\u0010\u000f\u001a\u00028\u0000\"\n\b\u0000\u0010\t*\u0004\u0018\u00010\b2'\u0010\u000e\u001a#\b\u0001\u0012\u0004\u0012\u00020\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\f\u0012\u0006\u0012\u0004\u0018\u00010\b0\n¢\u0006\u0002\b\rH\u0096A¢\u0006\u0004\b\u000f\u0010\u0010J\u0014\u0010\u0013\u001a\u00020\u0012*\u00020\u0011H\u0097\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0014\u0010\u0016\u001a\u00020\u0012*\u00020\u0015H\u0097\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0014\u0010\u0019\u001a\u00020\u0018*\u00020\u0011H\u0097\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0014\u0010\u001b\u001a\u00020\u0018*\u00020\u0015H\u0097\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0014\u0010\u001d\u001a\u00020\u0011*\u00020\u0018H\u0097\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0014\u0010\u001f\u001a\u00020\u0011*\u00020\u0012H\u0097\u0001¢\u0006\u0004\b\u001f\u0010\u0014J\u0014\u0010 \u001a\u00020\u0011*\u00020\u0015H\u0097\u0001¢\u0006\u0004\b \u0010\u0017J\u0014\u0010!\u001a\u00020\u0015*\u00020\u0018H\u0097\u0001¢\u0006\u0004\b!\u0010\"J\u0014\u0010#\u001a\u00020\u0015*\u00020\u0012H\u0097\u0001¢\u0006\u0004\b#\u0010$J\u0014\u0010%\u001a\u00020\u0015*\u00020\u0011H\u0097\u0001¢\u0006\u0004\b%\u0010$J\u0014\u0010(\u001a\u00020'*\u00020&H\u0097\u0001¢\u0006\u0004\b(\u0010)J\u0014\u0010,\u001a\u00020+*\u00020*H\u0097\u0001¢\u0006\u0004\b,\u0010-J\u0014\u0010.\u001a\u00020**\u00020+H\u0097\u0001¢\u0006\u0004\b.\u0010-R\u0014\u00102\u001a\u00020/8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b0\u00101R\u0014\u00104\u001a\u00020+8VX\u0096\u0005¢\u0006\u0006\u001a\u0004\b3\u00101R\u0014\u00108\u001a\u0002058\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b6\u00107R$\u0010?\u001a\u0002092\u0006\u0010:\u001a\u0002098V@VX\u0096\u000f¢\u0006\f\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R\u0014\u0010B\u001a\u00020\u00128\u0016X\u0097\u0005¢\u0006\u0006\u001a\u0004\b@\u0010AR\u0014\u0010D\u001a\u00020\u00128\u0016X\u0097\u0005¢\u0006\u0006\u001a\u0004\bC\u0010A¨\u0006E"}, d2 = {"androidx/compose/foundation/draganddrop/b0$a$a", "Landroidx/compose/foundation/draganddrop/r;", "Landroidx/compose/ui/input/pointer/n0;", "Landroidx/compose/ui/draganddrop/l;", "transferData", "", "kb", "(Landroidx/compose/ui/draganddrop/l;)V", "", "R", "Lkotlin/Function2;", "Landroidx/compose/ui/input/pointer/c;", "Lkotlin/coroutines/Continuation;", "Lkotlin/ExtensionFunctionType;", "block", "T6", "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/ui/unit/i;", "", "va", "(F)F", "Landroidx/compose/ui/unit/a0;", "s8", "(J)F", "", "f8", "(F)I", "Ha", "(J)I", "I4", "(I)F", "K4", "H", "F1", "(I)J", "I1", "(F)J", "i0", "Landroidx/compose/ui/unit/l;", "Lo0/j;", "U4", "(Landroidx/compose/ui/unit/l;)Lo0/j;", "Landroidx/compose/ui/unit/m;", "Lo0/n;", "E5", "(J)J", "O0", "Landroidx/compose/ui/unit/v;", "b", "()J", "size", "n0", "extendedTouchPadding", "Landroidx/compose/ui/platform/l5;", "c", "()Landroidx/compose/ui/platform/l5;", "viewConfiguration", "", "_", "xa", "()Z", "D8", "(Z)V", "interceptOutOfBoundsChildEvents", "a", "()F", "density", "s0", "fontScale", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class C0050a implements r, n0 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final /* synthetic */ n0 f8085a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ androidx.compose.ui.draganddrop.e f8086b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ b0 f8087c;

            C0050a(n0 n0Var, androidx.compose.ui.draganddrop.e eVar, b0 b0Var) {
                this.f8086b = eVar;
                this.f8087c = b0Var;
                this.f8085a = n0Var;
            }

            @Override // androidx.compose.ui.input.pointer.n0
            public void D8(boolean z10) {
                this.f8085a.D8(z10);
            }

            @Override // androidx.compose.ui.unit.e
            @a9
            public long E5(long j10) {
                return this.f8085a.E5(j10);
            }

            @Override // androidx.compose.ui.unit.e
            @a9
            public long F1(int i10) {
                return this.f8085a.F1(i10);
            }

            @Override // androidx.compose.ui.unit.o
            @a9
            public float H(long j10) {
                return this.f8085a.H(j10);
            }

            @Override // androidx.compose.ui.unit.e
            @a9
            public int Ha(long j10) {
                return this.f8085a.Ha(j10);
            }

            @Override // androidx.compose.ui.unit.e
            @a9
            public long I1(float f10) {
                return this.f8085a.I1(f10);
            }

            @Override // androidx.compose.ui.unit.e
            @a9
            public float I4(int i10) {
                return this.f8085a.I4(i10);
            }

            @Override // androidx.compose.ui.unit.e
            @a9
            public float K4(float f10) {
                return this.f8085a.K4(f10);
            }

            @Override // androidx.compose.ui.unit.e
            @a9
            public long O0(long j10) {
                return this.f8085a.O0(j10);
            }

            @Override // androidx.compose.ui.input.pointer.n0
            public <R> Object T6(Function2<? super androidx.compose.ui.input.pointer.c, ? super Continuation<? super R>, ? extends Object> function2, Continuation<? super R> continuation) {
                return this.f8085a.T6(function2, continuation);
            }

            @Override // androidx.compose.ui.unit.e
            @a9
            public o0.j U4(androidx.compose.ui.unit.l lVar) {
                return this.f8085a.U4(lVar);
            }

            @Override // androidx.compose.ui.unit.e
            public float a() {
                return this.f8085a.a();
            }

            @Override // androidx.compose.ui.input.pointer.n0
            public long b() {
                return this.f8085a.b();
            }

            @Override // androidx.compose.ui.input.pointer.n0
            public l5 c() {
                return this.f8085a.c();
            }

            @Override // androidx.compose.ui.unit.e
            @a9
            public int f8(float f10) {
                return this.f8085a.f8(f10);
            }

            @Override // androidx.compose.ui.unit.o
            @a9
            public long i0(float f10) {
                return this.f8085a.i0(f10);
            }

            @Override // androidx.compose.foundation.draganddrop.r
            public void kb(androidx.compose.ui.draganddrop.l lVar) {
                this.f8086b.j9(lVar, androidx.compose.ui.unit.w.h(this.f8085a.b()), this.f8087c.sc());
            }

            @Override // androidx.compose.ui.input.pointer.n0
            public long n0() {
                return this.f8085a.n0();
            }

            @Override // androidx.compose.ui.unit.o
            public float s0() {
                return this.f8085a.s0();
            }

            @Override // androidx.compose.ui.unit.e
            @a9
            public float s8(long j10) {
                return this.f8085a.s8(j10);
            }

            @Override // androidx.compose.ui.unit.e
            @a9
            public float va(float f10) {
                return this.f8085a.va(f10);
            }

            @Override // androidx.compose.ui.input.pointer.n0
            public boolean xa() {
                return this.f8085a.xa();
            }
        }

        a(androidx.compose.ui.draganddrop.e eVar) {
            this.f8084b = eVar;
        }

        @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
        public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
            Object objInvoke = b0.this.rc().invoke(new C0050a(n0Var, this.f8084b, b0.this), continuation);
            return objInvoke == CoroutineSingletons.COROUTINE_SUSPENDED ? objInvoke : Unit.f107790a;
        }
    }

    public b0(@qd.l Function1<? super androidx.compose.ui.graphics.drawscope.f, Unit> function1, @qd.l Function2<? super r, ? super Continuation<? super Unit>, ? extends Object> function2) {
        this.f8080s = function1;
        this.f8081t = function2;
        androidx.compose.ui.unit.v.f37266b.getClass();
        this.f8082u = androidx.compose.ui.unit.v.f37267c;
        androidx.compose.ui.draganddrop.e eVarA = androidx.compose.ui.draganddrop.g.a();
        gc(eVarA);
        gc(a1.a(new a(eVarA)));
    }

    @qd.l
    public final Function2<r, Continuation<? super Unit>, Object> rc() {
        return this.f8081t;
    }

    @qd.l
    public final Function1<androidx.compose.ui.graphics.drawscope.f, Unit> sc() {
        return this.f8080s;
    }

    public final void tc(@qd.l Function2<? super r, ? super Continuation<? super Unit>, ? extends Object> function2) {
        this.f8081t = function2;
    }

    public final void uc(@qd.l Function1<? super androidx.compose.ui.graphics.drawscope.f, Unit> function1) {
        this.f8080s = function1;
    }

    @Override // androidx.compose.ui.node.e1
    public void w(long j10) {
        this.f8082u = j10;
    }
}