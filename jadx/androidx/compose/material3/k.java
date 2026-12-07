package androidx.compose.material3;

import androidx.compose.runtime.snapshots.m;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: TimePicker.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0001\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0013\u0010\u0011\u001a\u00020\n*\u00020\nH\u0002¢\u0006\u0004\b\u0011\u0010\rJ\u0013\u0010\u0013\u001a\u00020\u0012*\u00020\nH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0013\u0010\u0015\u001a\u00020\u0012*\u00020\nH\u0002¢\u0006\u0004\b\u0015\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0017\u0010\rJ\u001e\u0010\u001a\u001a\u00020\u000e2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\n0\u0018H\u0086@¢\u0006\u0004\b\u001a\u0010\u001bJ\u001e\u0010\u001c\u001a\u00020\u000e2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\n0\u0018H\u0086@¢\u0006\u0004\b\u001c\u0010\u001bJ0\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\n2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\n0\u00182\b\b\u0002\u0010\u001d\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0002\u001a\u00020\u00018\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R+\u00100\u001a\u00020(2\u0006\u0010)\u001a\u00020(8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u0016\u00102\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u0010\u0013R\u0016\u00104\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u0010\u0013R\"\u00109\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u000206058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u0014\u0010=\u001a\u00020:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\u0011\u0010?\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b>\u0010-R\u0011\u0010C\u001a\u00020@8F¢\u0006\u0006\u001a\u0004\bA\u0010BR$\u0010G\u001a\u00020\u00122\u0006\u0010D\u001a\u00020\u00128V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b*\u0010E\"\u0004\b;\u0010FR$\u0010H\u001a\u00020\u00122\u0006\u0010D\u001a\u00020\u00128V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b$\u0010E\"\u0004\b7\u0010FR\u001c\u0010L\u001a\u00020\u00048\u0016@\u0016X\u0096\u000f¢\u0006\f\u001a\u0004\bI\u0010\t\"\u0004\bJ\u0010KR\u001c\u0010N\u001a\u00020M8\u0016@\u0016X\u0096\u000f¢\u0006\f\u001a\u0004\b3\u0010E\"\u0004\b1\u0010F¨\u0006O"}, d2 = {"Landroidx/compose/material3/k;", "Landroidx/compose/material3/i80;", "state", "Landroidx/compose/ui/node/h2;", "", "userOverride", "<init>", "(Landroidx/compose/material3/i80;Landroidx/compose/ui/node/h2;)V", "y", "()Z", "", "new", "s", "(F)F", "", "H", "()V", "z", "", "F", "(F)I", "G", "angle", "A", "Landroidx/compose/animation/core/n;", "animationSpec", "r", "(Landroidx/compose/animation/core/n;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "B", "animate", "C", "(FLandroidx/compose/animation/core/n;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Landroidx/compose/material3/i80;", "w", "()Landroidx/compose/material3/i80;", "b", "Landroidx/compose/ui/node/h2;", "x", "()Landroidx/compose/ui/node/h2;", "Landroidx/compose/ui/unit/i;", "<set-?>", "c", "Landroidx/compose/runtime/e5;", "v", "()F", "E", "(F)V", "currentDiameter", "d", "hourAngle", "e", "minuteAngle", "Landroidx/compose/animation/core/c;", "Landroidx/compose/animation/core/r;", "f", "Landroidx/compose/animation/core/c;", "anim", "Landroidx/compose/foundation/a5;", "g", "Landroidx/compose/foundation/a5;", "mutex", "u", "currentAngle", "Landroidx/collection/m0;", "t", "()Landroidx/collection/m0;", "clockFaceValues", "value", "()I", "(I)V", "minute", "hour", "h", "i", "(Z)V", "is24hour", "Landroidx/compose/material3/h80;", "selection", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nTimePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimePicker.kt\nandroidx/compose/material3/AnalogTimePickerState\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 4 Snapshot.kt\nandroidx/compose/runtime/snapshots/Snapshot$Companion\n*L\n1#1,2144:1\n113#2:2145\n85#3:2146\n117#3,2:2147\n604#4,7:2149\n*S KotlinDebug\n*F\n+ 1 TimePicker.kt\nandroidx/compose/material3/AnalogTimePickerState\n*L\n735#1:2145\n735#1:2146\n735#1:2147,2\n842#1:2149,7\n*E\n"})
public final class k implements i80 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f24027h = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final i80 f24028a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.node.h2<Boolean> f24029b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.e5 f24030c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f24031d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f24032e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private androidx.compose.animation.core.c<Float, androidx.compose.animation.core.r> f24033f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private final androidx.compose.foundation.a5 f24034g;

    /* JADX INFO: compiled from: TimePicker.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/animation/core/l;", "", "Landroidx/compose/animation/core/r;", "<anonymous>", "()Landroidx/compose/animation/core/l;"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.AnalogTimePickerState$animateToCurrent$2", f = "TimePicker.kt", i = {}, l = {754}, m = "invokeSuspend", n = {}, s = {})
    static final class a extends SuspendLambda implements Function1<Continuation<? super androidx.compose.animation.core.l<Float, androidx.compose.animation.core.r>>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f24035a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ float f24037c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ androidx.compose.animation.core.n<Float> f24038d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(float f10, androidx.compose.animation.core.n<Float> nVar, Continuation<? super a> continuation) {
            super(1, continuation);
            this.f24037c = f10;
            this.f24038d = nVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return k.this.new a(this.f24037c, this.f24038d, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f24035a;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
                return obj;
            }
            ResultKt.n(obj);
            androidx.compose.animation.core.c cVar = k.this.f24033f;
            Float f10 = new Float(this.f24037c);
            androidx.compose.animation.core.n<Float> nVar = this.f24038d;
            this.f24035a = 1;
            Object objI = androidx.compose.animation.core.c.i(cVar, f10, nVar, null, null, this, 12, null);
            return objI == coroutineSingletons ? coroutineSingletons : objI;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Continuation<? super androidx.compose.animation.core.l<Float, androidx.compose.animation.core.r>> continuation) {
            return ((a) create(continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: TimePicker.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/animation/core/l;", "", "Landroidx/compose/animation/core/r;", "<anonymous>", "()Landroidx/compose/animation/core/l;"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.AnalogTimePickerState$onGestureEnd$2", f = "TimePicker.kt", i = {}, l = {804}, m = "invokeSuspend", n = {}, s = {})
    static final class b extends SuspendLambda implements Function1<Continuation<? super androidx.compose.animation.core.l<Float, androidx.compose.animation.core.r>>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f24039a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ float f24041c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ androidx.compose.animation.core.n<Float> f24042d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(float f10, androidx.compose.animation.core.n<Float> nVar, Continuation<? super b> continuation) {
            super(1, continuation);
            this.f24041c = f10;
            this.f24042d = nVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return k.this.new b(this.f24041c, this.f24042d, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f24039a;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
                return obj;
            }
            ResultKt.n(obj);
            androidx.compose.animation.core.c cVar = k.this.f24033f;
            Float f10 = new Float(this.f24041c);
            androidx.compose.animation.core.n<Float> nVar = this.f24042d;
            this.f24039a = 1;
            Object objI = androidx.compose.animation.core.c.i(cVar, f10, nVar, null, null, this, 12, null);
            return objI == coroutineSingletons ? coroutineSingletons : objI;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Continuation<? super androidx.compose.animation.core.l<Float, androidx.compose.animation.core.r>> continuation) {
            return ((b) create(continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: TimePicker.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0000\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.material3.AnalogTimePickerState$rotateTo$2", f = "TimePicker.kt", i = {}, l = {823, 826}, m = "invokeSuspend", n = {}, s = {})
    static final class c extends SuspendLambda implements Function1<Continuation<? super Object>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f24043a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ float f24045c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ boolean f24046d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ androidx.compose.animation.core.n<Float> f24047e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(float f10, boolean z10, androidx.compose.animation.core.n<Float> nVar, Continuation<? super c> continuation) {
            super(1, continuation);
            this.f24045c = f10;
            this.f24046d = z10;
            this.f24047e = nVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return k.this.new c(this.f24045c, this.f24046d, this.f24047e, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:22:0x00a4, code lost:
        
            if (r12.C(r2, r11) == r0) goto L28;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f24043a;
            if (i10 == 0) {
                ResultKt.n(obj);
                int iE = k.this.e();
                h80.f22464b.getClass();
                if (iE == h80.f22465c) {
                    k.this.f24031d = (r12.F(this.f24045c) % 12) * 0.5235988f;
                    i80 i80VarW = k.this.w();
                    k kVar = k.this;
                    i80VarW.f((kVar.F(kVar.f24031d) % 12) + (t70.N1(k.this) ? 12 : 0));
                } else {
                    k.this.f24032e = r12.G(this.f24045c) * 0.10471976f;
                    i80 i80VarW2 = k.this.w();
                    k kVar2 = k.this;
                    i80VarW2.g(kVar2.G(kVar2.f24032e));
                }
                if (this.f24046d) {
                    k kVar3 = k.this;
                    float fS = kVar3.s(kVar3.A(this.f24045c));
                    androidx.compose.animation.core.c cVar = k.this.f24033f;
                    Float f10 = new Float(fS);
                    androidx.compose.animation.core.n<Float> nVar = this.f24047e;
                    this.f24043a = 2;
                    Object objI = androidx.compose.animation.core.c.i(cVar, f10, nVar, null, null, this, 12, null);
                    if (objI != coroutineSingletons) {
                        return objI;
                    }
                } else {
                    androidx.compose.animation.core.c cVar2 = k.this.f24033f;
                    Float f11 = new Float(k.this.A(this.f24045c));
                    this.f24043a = 1;
                }
                return coroutineSingletons;
            }
            if (i10 != 1) {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
                return obj;
            }
            ResultKt.n(obj);
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Continuation<Object> continuation) {
            return ((c) create(continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    public k(@qd.l i80 i80Var, @qd.l androidx.compose.ui.node.h2<Boolean> h2Var) {
        this.f24028a = i80Var;
        this.f24029b = h2Var;
        this.f24030c = androidx.compose.runtime.y8.g(androidx.compose.ui.unit.i.d(0), null, 2, null);
        this.f24031d = ((i80Var.b() % 12) * 0.5235988f) - 1.5707964f;
        this.f24032e = (i80Var.c() * 0.10471976f) - 1.5707964f;
        this.f24033f = androidx.compose.animation.core.d.b(this.f24031d, 0.0f, 2, null);
        this.f24034g = new androidx.compose.foundation.a5();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final float A(float f10) {
        float f11 = f10 + 1.5707964f;
        return f11 < 0.0f ? f11 + 6.2831855f : f11;
    }

    public static /* synthetic */ Object D(k kVar, float f10, androidx.compose.animation.core.n nVar, boolean z10, Continuation continuation, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        return kVar.C(f10, nVar, z10, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int F(float f10) {
        return ((int) ((((double) f10) + (((double) 0.2617994f) + 1.5707963267948966d)) / ((double) 0.5235988f))) % 12;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int G(float f10) {
        return ((int) ((((double) f10) + (((double) 0.05235988f) + 1.5707963267948966d)) / ((double) 0.10471976f))) % 60;
    }

    private final void H() {
        m.a aVar = androidx.compose.runtime.snapshots.m.f31262e;
        androidx.compose.runtime.snapshots.m mVarG = aVar.g();
        Function1<Object, Unit> function1L = mVarG != null ? mVarG.l() : null;
        androidx.compose.runtime.snapshots.m mVarM = aVar.m(mVarG);
        try {
            i80 i80Var = this.f24028a;
            i80Var.g(i80Var.c());
            Unit unit = Unit.f107790a;
        } finally {
            aVar.z(mVarG, mVarM, function1L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final float s(float f10) {
        float fFloatValue = ((Number) this.f24033f.v()).floatValue() - f10;
        while (fFloatValue > 3.1415927f) {
            fFloatValue -= 6.2831855f;
        }
        while (fFloatValue <= -3.1415927f) {
            fFloatValue += 6.2831855f;
        }
        return ((Number) this.f24033f.v()).floatValue() - fFloatValue;
    }

    private final boolean y() {
        int iE = this.f24028a.e();
        h80.f22464b.getClass();
        if (iE == h80.f22465c && z(((Number) this.f24033f.s()).floatValue()) == z(this.f24031d)) {
            return false;
        }
        return (this.f24028a.e() == h80.f22466d && z(((Number) this.f24033f.s()).floatValue()) == z(this.f24032e)) ? false : true;
    }

    private final float z(float f10) {
        double d10 = ((double) f10) % 6.283185307179586d;
        if (d10 < 0.0d) {
            d10 += 6.283185307179586d;
        }
        return (float) d10;
    }

    @qd.m
    public final Object B(@qd.l androidx.compose.animation.core.n<Float> nVar, @qd.l Continuation<? super Unit> continuation) {
        int iE = this.f24028a.e();
        h80.f22464b.getClass();
        Object objD = this.f24034g.d(androidx.compose.foundation.z4.PreventUserInput, new b(s(iE == h80.f22465c ? this.f24031d : this.f24032e), nVar, null), continuation);
        return objD == CoroutineSingletons.COROUTINE_SUSPENDED ? objD : Unit.f107790a;
    }

    @qd.m
    public final Object C(float f10, @qd.l androidx.compose.animation.core.n<Float> nVar, boolean z10, @qd.l Continuation<? super Unit> continuation) {
        this.f24029b.b(Boolean.FALSE);
        Object objD = this.f24034g.d(androidx.compose.foundation.z4.UserInput, new c(f10, z10, nVar, null), continuation);
        return objD == CoroutineSingletons.COROUTINE_SUSPENDED ? objD : Unit.f107790a;
    }

    public final void E(float f10) {
        this.f24030c.setValue(androidx.compose.ui.unit.i.d(f10));
    }

    @Override // androidx.compose.material3.i80
    public int b() {
        return this.f24028a.b();
    }

    @Override // androidx.compose.material3.i80
    public int c() {
        return this.f24028a.c();
    }

    @Override // androidx.compose.material3.i80
    public void d(int i10) {
        this.f24028a.d(i10);
    }

    @Override // androidx.compose.material3.i80
    public int e() {
        return this.f24028a.e();
    }

    @Override // androidx.compose.material3.i80
    public void f(int i10) {
        this.f24031d = ((i10 % 12) * 0.5235988f) - 1.5707964f;
        this.f24028a.f(i10);
        int iE = this.f24028a.e();
        h80.f22464b.getClass();
        if (iE == h80.f22465c) {
            this.f24033f = androidx.compose.animation.core.d.b(this.f24031d, 0.0f, 2, null);
        }
    }

    @Override // androidx.compose.material3.i80
    public void g(int i10) {
        this.f24032e = (i10 * 0.10471976f) - 1.5707964f;
        this.f24028a.g(i10);
        int iE = this.f24028a.e();
        h80.f22464b.getClass();
        if (iE == h80.f22466d) {
            this.f24033f = androidx.compose.animation.core.d.b(this.f24032e, 0.0f, 2, null);
        }
        H();
    }

    @Override // androidx.compose.material3.i80
    public boolean h() {
        return this.f24028a.h();
    }

    @Override // androidx.compose.material3.i80
    public void i(boolean z10) {
        this.f24028a.i(z10);
    }

    @qd.m
    public final Object r(@qd.l androidx.compose.animation.core.n<Float> nVar, @qd.l Continuation<? super Unit> continuation) {
        if (!y()) {
            return Unit.f107790a;
        }
        int iE = this.f24028a.e();
        h80.f22464b.getClass();
        Object objD = this.f24034g.d(androidx.compose.foundation.z4.PreventUserInput, new a(iE == h80.f22465c ? s(this.f24031d) : s(this.f24032e), nVar, null), continuation);
        return objD == CoroutineSingletons.COROUTINE_SUSPENDED ? objD : Unit.f107790a;
    }

    @qd.l
    public final androidx.collection.m0 t() {
        int iE = this.f24028a.e();
        h80.f22464b.getClass();
        return iE == h80.f22466d ? t70.f27482p : t70.f27483q;
    }

    public final float u() {
        return ((Number) this.f24033f.v()).floatValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final float v() {
        return ((androidx.compose.ui.unit.i) this.f24030c.getValue()).u();
    }

    @qd.l
    public final i80 w() {
        return this.f24028a;
    }

    @qd.l
    public final androidx.compose.ui.node.h2<Boolean> x() {
        return this.f24029b;
    }

    public /* synthetic */ k(i80 i80Var, androidx.compose.ui.node.h2 h2Var, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(i80Var, (i10 & 2) != 0 ? new androidx.compose.ui.node.h2() : h2Var);
    }
}