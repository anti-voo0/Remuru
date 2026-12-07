package androidx.compose.foundation.text.input.internal.selection;

import androidx.compose.animation.core.s2;
import androidx.compose.foundation.n4;
import androidx.compose.foundation.o4;
import androidx.compose.foundation.text.input.internal.d7;
import androidx.compose.foundation.text.input.internal.n7;
import androidx.compose.foundation.text.input.internal.selection.a0;
import androidx.compose.foundation.text.input.internal.selection.m;
import androidx.compose.foundation.text.selection.o2;
import androidx.compose.runtime.e5;
import androidx.compose.runtime.internal.y0;
import androidx.compose.runtime.t8;
import androidx.compose.runtime.y8;
import androidx.compose.ui.platform.o1;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.m2;

/* JADX INFO: compiled from: AndroidTextFieldMagnifier.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B'\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u000fJ/\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0011\u0010\fJ\u0013\u0010\u0013\u001a\u00020\r*\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0013\u0010\u001a\u001a\u00020\r*\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0016\u0010\u0004\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010\u0006\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0016\u0010\b\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0016\u0010\n\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R+\u0010,\u001a\u00020$2\u0006\u0010%\u001a\u00020$8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R \u00102\u001a\u000e\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020/0-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0014\u00106\u001a\u0002038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u0018\u0010:\u001a\u0004\u0018\u0001078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109¨\u0006;"}, d2 = {"Landroidx/compose/foundation/text/input/internal/selection/m;", "Landroidx/compose/foundation/text/input/internal/selection/i;", "Landroidx/compose/ui/node/h;", "Landroidx/compose/foundation/text/input/internal/n7;", "textFieldState", "Landroidx/compose/foundation/text/input/internal/selection/a0;", "textFieldSelectionState", "Landroidx/compose/foundation/text/input/internal/d7;", "textLayoutState", "", "visible", "<init>", "(Landroidx/compose/foundation/text/input/internal/n7;Landroidx/compose/foundation/text/input/internal/selection/a0;Landroidx/compose/foundation/text/input/internal/d7;Z)V", "", "Dc", "()V", "Pb", "rc", "Landroidx/compose/ui/graphics/drawscope/c;", "S", "(Landroidx/compose/ui/graphics/drawscope/c;)V", "Landroidx/compose/ui/layout/j0;", "coordinates", "t0", "(Landroidx/compose/ui/layout/j0;)V", "Landroidx/compose/ui/semantics/k0;", "w0", "(Landroidx/compose/ui/semantics/k0;)V", "t", "Landroidx/compose/foundation/text/input/internal/n7;", "u", "Landroidx/compose/foundation/text/input/internal/selection/a0;", "v", "Landroidx/compose/foundation/text/input/internal/d7;", "w", "Z", "Landroidx/compose/ui/unit/v;", "<set-?>", "x", "Landroidx/compose/runtime/e5;", "Ac", "()J", "Ec", "(J)V", "magnifierSize", "Landroidx/compose/animation/core/c;", "Lo0/g;", "Landroidx/compose/animation/core/s;", "y", "Landroidx/compose/animation/core/c;", "animatable", "Landroidx/compose/foundation/n4;", "z", "Landroidx/compose/foundation/n4;", "magnifierNode", "Lkotlinx/coroutines/m2;", "A", "Lkotlinx/coroutines/m2;", "animationJob", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 1)
@SourceDebugExtension({"SMAP\nAndroidTextFieldMagnifier.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidTextFieldMagnifier.android.kt\nandroidx/compose/foundation/text/input/internal/selection/TextFieldMagnifierNodeImpl28\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,215:1\n85#2:216\n117#2,2:217\n1#3:219\n30#4:220\n80#5:221\n*S KotlinDebug\n*F\n+ 1 AndroidTextFieldMagnifier.android.kt\nandroidx/compose/foundation/text/input/internal/selection/TextFieldMagnifierNodeImpl28\n*L\n52#1:216\n52#1:217,2\n75#1:220\n75#1:221\n*E\n"})
public final class m extends i implements androidx.compose.ui.node.h {
    public static final int B = 0;

    @qd.m
    private m2 A;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @qd.l
    private n7 f14392t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @qd.l
    private a0 f14393u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @qd.l
    private d7 f14394v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f14395w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @qd.l
    private final e5 f14396x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @qd.l
    private final androidx.compose.animation.core.c<o0.g, androidx.compose.animation.core.s> f14397y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @qd.l
    private final n4 f14398z;

    /* JADX INFO: compiled from: AndroidTextFieldMagnifier.android.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.text.input.internal.selection.TextFieldMagnifierNodeImpl28$restartAnimationJob$1", f = "AndroidTextFieldMagnifier.android.kt", i = {}, l = {144}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f14399a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f14400b;

        /* JADX INFO: renamed from: androidx.compose.foundation.text.input.internal.selection.m$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: AndroidTextFieldMagnifier.android.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nAndroidTextFieldMagnifier.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidTextFieldMagnifier.android.kt\nandroidx/compose/foundation/text/input/internal/selection/TextFieldMagnifierNodeImpl28$restartAnimationJob$1$2\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 3 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,215:1\n273#2:216\n273#2:217\n69#3:218\n70#4:219\n23#5:220\n*S KotlinDebug\n*F\n+ 1 AndroidTextFieldMagnifier.android.kt\nandroidx/compose/foundation/text/input/internal/selection/TextFieldMagnifierNodeImpl28$restartAnimationJob$1$2\n*L\n150#1:216\n151#1:217\n152#1:218\n152#1:219\n152#1:220\n*E\n"})
        static final class C0121a<T> implements kotlinx.coroutines.flow.j {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ m f14402a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ kotlinx.coroutines.r0 f14403b;

            /* JADX INFO: renamed from: androidx.compose.foundation.text.input.internal.selection.m$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: AndroidTextFieldMagnifier.android.kt */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
            @DebugMetadata(c = "androidx.compose.foundation.text.input.internal.selection.TextFieldMagnifierNodeImpl28$restartAnimationJob$1$2$1", f = "AndroidTextFieldMagnifier.android.kt", i = {}, l = {160}, m = "invokeSuspend", n = {}, s = {}, v = 1)
            static final class C0122a extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                int f14404a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ m f14405b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final /* synthetic */ long f14406c;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0122a(m mVar, long j10, Continuation<? super C0122a> continuation) {
                    super(2, continuation);
                    this.f14405b = mVar;
                    this.f14406c = j10;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C0122a(this.f14405b, this.f14406c, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i10 = this.f14404a;
                    if (i10 == 0) {
                        ResultKt.n(obj);
                        androidx.compose.animation.core.c cVar = this.f14405b.f14397y;
                        o0.g gVarD = o0.g.d(this.f14406c);
                        s2<o0.g> s2VarL = o2.l();
                        this.f14404a = 1;
                        if (androidx.compose.animation.core.c.i(cVar, gVarD, s2VarL, null, null, this, 12, null) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    } else {
                        if (i10 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.n(obj);
                    }
                    return Unit.f107790a;
                }

                @Override // kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
                public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
                    return ((C0122a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
                }
            }

            C0121a(m mVar, kotlinx.coroutines.r0 r0Var) {
                this.f14402a = mVar;
                this.f14403b = r0Var;
            }

            public final Object a(long j10, Continuation<? super Unit> continuation) {
                if ((((o0.g) this.f14402a.f14397y.v()).B() & 9223372034707292159L) == o0.d.f114479d || (j10 & 9223372034707292159L) == o0.d.f114479d || Float.intBitsToFloat((int) (((o0.g) this.f14402a.f14397y.v()).B() & 4294967295L)) == Float.intBitsToFloat((int) (j10 & 4294967295L))) {
                    Object objC = this.f14402a.f14397y.C(o0.g.d(j10), continuation);
                    return objC == CoroutineSingletons.COROUTINE_SUSPENDED ? objC : Unit.f107790a;
                }
                kotlinx.coroutines.k.f(this.f14403b, null, null, new C0122a(this.f14402a, j10, null), 3, null);
                return Unit.f107790a;
            }

            @Override // kotlinx.coroutines.flow.j
            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return a(((o0.g) obj).B(), continuation);
            }
        }

        a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final o0.g n(m mVar) {
            if (mVar.f14395w || mVar.f14393u.l0() == a0.a.Touch) {
                return o0.g.d(h.a(mVar.f14392t, mVar.f14393u, mVar.f14394v, mVar.Ac()));
            }
            o0.g.f114490b.getClass();
            return o0.g.d(o0.g.f114493e);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = m.this.new a(continuation);
            aVar.f14400b = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f14399a;
            if (i10 == 0) {
                ResultKt.n(obj);
                kotlinx.coroutines.r0 r0Var = (kotlinx.coroutines.r0) this.f14400b;
                final m mVar = m.this;
                kotlinx.coroutines.flow.i iVarZ = t8.z(new Function0() { // from class: androidx.compose.foundation.text.input.internal.selection.l
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return m.a.n(mVar);
                    }
                });
                C0121a c0121a = new C0121a(m.this, r0Var);
                this.f14399a = 1;
                if (((kotlinx.coroutines.flow.a) iVarZ).collect(c0121a, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
            }
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    public m(@qd.l n7 n7Var, @qd.l a0 a0Var, @qd.l d7 d7Var, boolean z10) {
        this.f14392t = n7Var;
        this.f14393u = a0Var;
        this.f14394v = d7Var;
        this.f14395w = z10;
        androidx.compose.ui.unit.v.f37266b.getClass();
        this.f14396x = y8.g(androidx.compose.ui.unit.v.b(androidx.compose.ui.unit.v.f37267c), null, 2, null);
        this.f14397y = new androidx.compose.animation.core.c<>(o0.g.d(h.a(this.f14392t, this.f14393u, this.f14394v, Ac())), o2.n(), o0.g.d(o2.m()), null, 8, null);
        n4 n4Var = new n4(new Function1() { // from class: androidx.compose.foundation.text.input.internal.selection.j
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return m.Bc(this.f14384a, (androidx.compose.ui.unit.e) obj);
            }
        }, null, new Function1() { // from class: androidx.compose.foundation.text.input.internal.selection.k
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return m.Cc(this.f14386a, (androidx.compose.ui.unit.m) obj);
            }
        }, 0.0f, true, 0L, 0.0f, 0.0f, false, null, 1002, null);
        gc(n4Var);
        this.f14398z = n4Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final long Ac() {
        return ((androidx.compose.ui.unit.v) this.f14396x.getValue()).q();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final o0.g Bc(m mVar, androidx.compose.ui.unit.e eVar) {
        return (o0.g) mVar.f14397y.v();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Cc(m mVar, androidx.compose.ui.unit.m mVar2) {
        androidx.compose.ui.unit.e eVar = (androidx.compose.ui.unit.e) androidx.compose.ui.node.i.a(mVar, o1.m());
        mVar.Ec((((long) eVar.f8(androidx.compose.ui.unit.m.p(mVar2.x()))) << 32) | (((long) eVar.f8(androidx.compose.ui.unit.m.m(mVar2.x()))) & 4294967295L));
        return Unit.f107790a;
    }

    private final void Dc() {
        m2 m2Var = this.A;
        if (m2Var != null) {
            m2.a.b(m2Var, null, 1, null);
        }
        this.A = null;
        if (o4.d(0, 1, null)) {
            this.A = kotlinx.coroutines.k.f(Bb(), null, null, new a(null), 3, null);
        }
    }

    private final void Ec(long j10) {
        this.f14396x.setValue(androidx.compose.ui.unit.v.b(j10));
    }

    @Override // androidx.compose.ui.g0.d
    public void Pb() {
        Dc();
    }

    @Override // androidx.compose.foundation.text.input.internal.selection.i, androidx.compose.ui.node.t
    public void S(@qd.l androidx.compose.ui.graphics.drawscope.c cVar) {
        cVar.d6();
        this.f14398z.S(cVar);
    }

    @Override // androidx.compose.foundation.text.input.internal.selection.i
    public void rc(@qd.l n7 n7Var, @qd.l a0 a0Var, @qd.l d7 d7Var, boolean z10) {
        n7 n7Var2 = this.f14392t;
        a0 a0Var2 = this.f14393u;
        d7 d7Var2 = this.f14394v;
        boolean z11 = this.f14395w;
        this.f14392t = n7Var;
        this.f14393u = a0Var;
        this.f14394v = d7Var;
        this.f14395w = z10;
        if (Intrinsics.g(n7Var, n7Var2) && Intrinsics.g(a0Var, a0Var2) && Intrinsics.g(d7Var, d7Var2) && z10 == z11) {
            return;
        }
        Dc();
    }

    @Override // androidx.compose.foundation.text.input.internal.selection.i, androidx.compose.ui.layout.w1
    public void t0(@qd.l androidx.compose.ui.layout.j0 j0Var) {
        this.f14398z.t0(j0Var);
    }

    @Override // androidx.compose.foundation.text.input.internal.selection.i, androidx.compose.ui.node.k2
    public void w0(@qd.l androidx.compose.ui.semantics.k0 k0Var) {
        this.f14398z.w0(k0Var);
    }
}