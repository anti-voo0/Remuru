package androidx.compose.foundation.gestures;

import androidx.compose.runtime.a9;
import androidx.constraintlayout.core.motion.utils.v;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlinx.coroutines.sync.a;

/* JADX INFO: compiled from: TapGestureDetector.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\bJ\u0010\u0010\n\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b\f\u0010\u000bJ\u0010\u0010\u000e\u001a\u00020\rH\u0096@¢\u0006\u0004\b\u000e\u0010\u000bJ\u0014\u0010\u0011\u001a\u00020\u0010*\u00020\u000fH\u0097\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0014\u0010\u0014\u001a\u00020\u0010*\u00020\u0013H\u0097\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0014\u0010\u0017\u001a\u00020\u0016*\u00020\u000fH\u0097\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0014\u0010\u0019\u001a\u00020\u0016*\u00020\u0013H\u0097\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0014\u0010\u001b\u001a\u00020\u000f*\u00020\u0016H\u0097\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0014\u0010\u001d\u001a\u00020\u000f*\u00020\u0010H\u0097\u0001¢\u0006\u0004\b\u001d\u0010\u0012J\u0014\u0010\u001e\u001a\u00020\u000f*\u00020\u0013H\u0097\u0001¢\u0006\u0004\b\u001e\u0010\u0015J\u0014\u0010\u001f\u001a\u00020\u0013*\u00020\u0016H\u0097\u0001¢\u0006\u0004\b\u001f\u0010 J\u0014\u0010!\u001a\u00020\u0013*\u00020\u0010H\u0097\u0001¢\u0006\u0004\b!\u0010\"J\u0014\u0010#\u001a\u00020\u0013*\u00020\u000fH\u0097\u0001¢\u0006\u0004\b#\u0010\"J\u0014\u0010&\u001a\u00020%*\u00020$H\u0097\u0001¢\u0006\u0004\b&\u0010'J\u0014\u0010*\u001a\u00020)*\u00020(H\u0097\u0001¢\u0006\u0004\b*\u0010+J\u0014\u0010,\u001a\u00020(*\u00020)H\u0097\u0001¢\u0006\u0004\b,\u0010+R\u0016\u0010/\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0016\u00101\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u0010.R\u0014\u00105\u001a\u0002028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u0014\u0010\u0003\u001a\u00020\u00108\u0016X\u0097\u0005¢\u0006\u0006\u001a\u0004\b6\u00107R\u0014\u00109\u001a\u00020\u00108\u0016X\u0097\u0005¢\u0006\u0006\u001a\u0004\b8\u00107¨\u0006:"}, d2 = {"Landroidx/compose/foundation/gestures/w3;", "Landroidx/compose/foundation/gestures/v3;", "Landroidx/compose/ui/unit/e;", "density", "<init>", "(Landroidx/compose/ui/unit/e;)V", "", "i", "()V", "o", "w", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "z9", "", "l8", "Landroidx/compose/ui/unit/i;", "", "va", "(F)F", "Landroidx/compose/ui/unit/a0;", "s8", "(J)F", "", "f8", "(F)I", "Ha", "(J)I", "I4", "(I)F", "K4", "H", "F1", "(I)J", "I1", "(F)J", "i0", "Landroidx/compose/ui/unit/l;", "Lo0/j;", "U4", "(Landroidx/compose/ui/unit/l;)Lo0/j;", "Landroidx/compose/ui/unit/m;", "Lo0/n;", "E5", "(J)J", "O0", "b", "Z", "isReleased", "c", "isCanceled", "Lkotlinx/coroutines/sync/a;", "d", "Lkotlinx/coroutines/sync/a;", "mutex", "a", "()F", "s0", "fontScale", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
public final class w3 implements v3, androidx.compose.ui.unit.e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f9224e = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final /* synthetic */ androidx.compose.ui.unit.e f9225a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f9226b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f9227c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final kotlinx.coroutines.sync.a f9228d = new kotlinx.coroutines.sync.f(false);

    /* JADX INFO: compiled from: TapGestureDetector.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.gestures.PressGestureScopeImpl", f = "TapGestureDetector.kt", i = {}, l = {v.g.f39486p}, m = "awaitRelease", n = {}, s = {}, v = 1)
    static final class a extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f9229a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f9231c;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f9229a = obj;
            this.f9231c |= Integer.MIN_VALUE;
            return w3.this.z9(this);
        }
    }

    /* JADX INFO: compiled from: TapGestureDetector.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.gestures.PressGestureScopeImpl", f = "TapGestureDetector.kt", i = {}, l = {502}, m = "reset", n = {}, s = {}, v = 1)
    static final class b extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f9232a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f9234c;

        b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f9232a = obj;
            this.f9234c |= Integer.MIN_VALUE;
            return w3.this.w(this);
        }
    }

    /* JADX INFO: compiled from: TapGestureDetector.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.gestures.PressGestureScopeImpl", f = "TapGestureDetector.kt", i = {}, l = {515}, m = "tryAwaitRelease", n = {}, s = {}, v = 1)
    static final class c extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f9235a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f9237c;

        c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f9235a = obj;
            this.f9237c |= Integer.MIN_VALUE;
            return w3.this.l8(this);
        }
    }

    public w3(@qd.l androidx.compose.ui.unit.e eVar) {
        this.f9225a = eVar;
    }

    @Override // androidx.compose.ui.unit.e
    @a9
    public long E5(long j10) {
        return this.f9225a.E5(j10);
    }

    @Override // androidx.compose.ui.unit.e
    @a9
    public long F1(int i10) {
        return this.f9225a.F1(i10);
    }

    @Override // androidx.compose.ui.unit.o
    @a9
    public float H(long j10) {
        return this.f9225a.H(j10);
    }

    @Override // androidx.compose.ui.unit.e
    @a9
    public int Ha(long j10) {
        return this.f9225a.Ha(j10);
    }

    @Override // androidx.compose.ui.unit.e
    @a9
    public long I1(float f10) {
        return this.f9225a.I1(f10);
    }

    @Override // androidx.compose.ui.unit.e
    @a9
    public float I4(int i10) {
        return this.f9225a.I4(i10);
    }

    @Override // androidx.compose.ui.unit.e
    @a9
    public float K4(float f10) {
        return this.f9225a.K4(f10);
    }

    @Override // androidx.compose.ui.unit.e
    @a9
    public long O0(long j10) {
        return this.f9225a.O0(j10);
    }

    @Override // androidx.compose.ui.unit.e
    @a9
    @qd.l
    public o0.j U4(@qd.l androidx.compose.ui.unit.l lVar) {
        return this.f9225a.U4(lVar);
    }

    @Override // androidx.compose.ui.unit.e
    public float a() {
        return this.f9225a.a();
    }

    @Override // androidx.compose.ui.unit.e
    @a9
    public int f8(float f10) {
        return this.f9225a.f8(f10);
    }

    public final void i() {
        this.f9227c = true;
        if (this.f9228d.c()) {
            a.C1204a.d(this.f9228d, null, 1, null);
        }
    }

    @Override // androidx.compose.ui.unit.o
    @a9
    public long i0(float f10) {
        return this.f9225a.i0(f10);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // androidx.compose.foundation.gestures.v3
    @qd.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object l8(@qd.l Continuation<? super Boolean> continuation) {
        c cVar;
        if (continuation instanceof c) {
            cVar = (c) continuation;
            int i10 = cVar.f9237c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                cVar.f9237c = i10 - Integer.MIN_VALUE;
            } else {
                cVar = new c(continuation);
            }
        }
        Object obj = cVar.f9235a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = cVar.f9237c;
        if (i11 == 0) {
            ResultKt.n(obj);
            if (!this.f9226b && !this.f9227c) {
                kotlinx.coroutines.sync.a aVar = this.f9228d;
                cVar.f9237c = 1;
                if (a.C1204a.b(aVar, null, cVar, 1, null) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
            return Boolean.valueOf(this.f9226b);
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.n(obj);
        a.C1204a.d(this.f9228d, null, 1, null);
        return Boolean.valueOf(this.f9226b);
    }

    public final void o() {
        this.f9226b = true;
        if (this.f9228d.c()) {
            a.C1204a.d(this.f9228d, null, 1, null);
        }
    }

    @Override // androidx.compose.ui.unit.o
    public float s0() {
        return this.f9225a.s0();
    }

    @Override // androidx.compose.ui.unit.e
    @a9
    public float s8(long j10) {
        return this.f9225a.s8(j10);
    }

    @Override // androidx.compose.ui.unit.e
    @a9
    public float va(float f10) {
        return this.f9225a.va(f10);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @qd.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object w(@qd.l Continuation<? super Unit> continuation) {
        b bVar;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i10 = bVar.f9234c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                bVar.f9234c = i10 - Integer.MIN_VALUE;
            } else {
                bVar = new b(continuation);
            }
        }
        Object obj = bVar.f9232a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = bVar.f9234c;
        if (i11 == 0) {
            ResultKt.n(obj);
            kotlinx.coroutines.sync.a aVar = this.f9228d;
            bVar.f9234c = 1;
            if (a.C1204a.b(aVar, null, bVar, 1, null) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(obj);
        }
        this.f9226b = false;
        this.f9227c = false;
        return Unit.f107790a;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // androidx.compose.foundation.gestures.v3
    @qd.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object z9(@qd.l Continuation<? super Unit> continuation) {
        a aVar;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i10 = aVar.f9231c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f9231c = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        }
        Object objL8 = aVar.f9229a;
        Object obj = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = aVar.f9231c;
        if (i11 == 0) {
            ResultKt.n(objL8);
            aVar.f9231c = 1;
            objL8 = l8(aVar);
            if (objL8 == obj) {
                return obj;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(objL8);
        }
        if (((Boolean) objL8).booleanValue()) {
            return Unit.f107790a;
        }
        throw new GestureCancellationException("The press gesture was canceled.");
    }
}