package androidx.compose.foundation.lazy.layout;

import androidx.compose.animation.core.v4;
import androidx.compose.foundation.lazy.layout.f0;
import androidx.compose.runtime.e5;
import androidx.compose.runtime.y8;
import androidx.compose.ui.unit.r;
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
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: LazyLayoutItemAnimation.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b1\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0001\u0018\u0000 M2\u00020\u0001:\u0001\u0016B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\u0007¢\u0006\u0004\b\u0013\u0010\fJ\r\u0010\u0014\u001a\u00020\u0007¢\u0006\u0004\b\u0014\u0010\fJ\r\u0010\u0015\u001a\u00020\u0007¢\u0006\u0004\b\u0015\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR*\u0010$\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R*\u0010(\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010\u001f\u001a\u0004\b&\u0010!\"\u0004\b'\u0010#R*\u0010,\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010\u001f\u001a\u0004\b*\u0010!\"\u0004\b+\u0010#R$\u00102\u001a\u00020\u000f2\u0006\u0010-\u001a\u00020\u000f8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R+\u00109\u001a\u00020\u000f2\u0006\u00103\u001a\u00020\u000f8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00101\"\u0004\b7\u00108R+\u0010=\u001a\u00020\u000f2\u0006\u00103\u001a\u00020\u000f8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b:\u00105\u001a\u0004\b;\u00101\"\u0004\b<\u00108R+\u0010A\u001a\u00020\u000f2\u0006\u00103\u001a\u00020\u000f8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b>\u00105\u001a\u0004\b?\u00101\"\u0004\b@\u00108R+\u0010E\u001a\u00020\u000f2\u0006\u00103\u001a\u00020\u000f8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bB\u00105\u001a\u0004\bC\u00101\"\u0004\bD\u00108R\"\u0010L\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bF\u0010G\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR\"\u0010N\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010G\u001a\u0004\bM\u0010I\"\u0004\bG\u0010KR(\u0010S\u001a\u0004\u0018\u00010O2\b\u0010-\u001a\u0004\u0018\u00010O8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0014\u0010P\u001a\u0004\bQ\u0010RR \u0010W\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020U0T8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010VR \u0010Y\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020X0T8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010VR+\u0010\\\u001a\u00020\r2\u0006\u00103\u001a\u00020\r8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b \u00105\u001a\u0004\bZ\u0010I\"\u0004\b[\u0010KR\"\u0010_\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010G\u001a\u0004\b]\u0010I\"\u0004\b^\u0010K¨\u0006`"}, d2 = {"Landroidx/compose/foundation/lazy/layout/f0;", "", "Lkotlinx/coroutines/r0;", "coroutineScope", "Landroidx/compose/ui/graphics/f3;", "graphicsContext", "Lkotlin/Function0;", "", "onLayerPropertyChanged", "<init>", "(Lkotlinx/coroutines/r0;Landroidx/compose/ui/graphics/f3;Lkotlin/jvm/functions/Function0;)V", "p", "()V", "Landroidx/compose/ui/unit/r;", "delta", "", "isMovingAway", "o", "(JZ)V", "m", "n", "D", "a", "Lkotlinx/coroutines/r0;", "b", "Landroidx/compose/ui/graphics/f3;", "c", "Lkotlin/jvm/functions/Function0;", "Landroidx/compose/animation/core/z0;", "", "d", "Landroidx/compose/animation/core/z0;", "q", "()Landroidx/compose/animation/core/z0;", "H", "(Landroidx/compose/animation/core/z0;)V", "fadeInSpec", "e", "w", "N", "placementSpec", "f", "r", "I", "fadeOutSpec", "value", "g", "Z", "C", "()Z", "isRunningMovingAwayAnimation", "<set-?>", "h", "Landroidx/compose/runtime/e5;", "B", "L", "(Z)V", "isPlacementAnimationInProgress", "i", "y", "E", "isAppearanceAnimationInProgress", "j", "A", "G", "isDisappearanceAnimationInProgress", "k", "z", "F", "isDisappearanceAnimationFinished", "l", "J", "x", "()J", "O", "(J)V", "rawOffset", "s", "finalOffset", "Landroidx/compose/ui/graphics/layer/c;", "Landroidx/compose/ui/graphics/layer/c;", "t", "()Landroidx/compose/ui/graphics/layer/c;", "layer", "Landroidx/compose/animation/core/c;", "Landroidx/compose/animation/core/s;", "Landroidx/compose/animation/core/c;", "placementDeltaAnimation", "Landroidx/compose/animation/core/r;", "visibilityAnimation", "v", "M", "placementDelta", "u", "K", "lookaheadOffset", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nLazyLayoutItemAnimation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyLayoutItemAnimation.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimation\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,281:1\n85#2:282\n117#2,2:283\n85#2:285\n117#2,2:286\n85#2:288\n117#2,2:289\n85#2:291\n117#2,2:292\n85#2:294\n117#2,2:295\n1#3:297\n32#4:298\n80#5:299\n*S KotlinDebug\n*F\n+ 1 LazyLayoutItemAnimation.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimation\n*L\n57#1:282\n57#1:283,2\n61#1:285\n61#1:286,2\n65#1:288\n65#1:289,2\n69#1:291\n69#1:292,2\n99#1:294\n99#1:295,2\n239#1:298\n239#1:299\n*E\n"})
public final class f0 {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @qd.l
    public static final a f11419s = new a();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final int f11420t = 8;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final long f11421u;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final kotlinx.coroutines.r0 f11422a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private final androidx.compose.ui.graphics.f3 f11423b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final Function0<Unit> f11424c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.m
    private androidx.compose.animation.core.z0<Float> f11425d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.m
    private androidx.compose.animation.core.z0<androidx.compose.ui.unit.r> f11426e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.m
    private androidx.compose.animation.core.z0<Float> f11427f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f11428g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private final e5 f11429h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private final e5 f11430i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.l
    private final e5 f11431j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.l
    private final e5 f11432k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f11433l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f11434m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @qd.m
    private androidx.compose.ui.graphics.layer.c f11435n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @qd.l
    private final androidx.compose.animation.core.c<androidx.compose.ui.unit.r, androidx.compose.animation.core.s> f11436o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @qd.l
    private final androidx.compose.animation.core.c<Float, androidx.compose.animation.core.r> f11437p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @qd.l
    private final e5 f11438q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private long f11439r;

    /* JADX INFO: compiled from: LazyLayoutItemAnimation.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/compose/foundation/lazy/layout/f0$a;", "", "<init>", "()V", "Landroidx/compose/ui/unit/r;", "NotInitialized", "J", "a", "()J", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public final long a() {
            return f0.f11421u;
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: compiled from: LazyLayoutItemAnimation.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation$animateAppearance$1", f = "LazyLayoutItemAnimation.kt", i = {}, l = {org.objectweb.asm.w.f117666f3}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class b extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f11440a;

        b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return f0.this.new b(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f11440a;
            if (i10 == 0) {
                ResultKt.n(obj);
                androidx.compose.animation.core.c cVar = f0.this.f11437p;
                Float f10 = new Float(1.0f);
                this.f11440a = 1;
                if (cVar.C(f10, this) == coroutineSingletons) {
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
            return ((b) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: LazyLayoutItemAnimation.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation$animateAppearance$2", f = "LazyLayoutItemAnimation.kt", i = {}, l = {org.objectweb.asm.w.f117726r3, org.objectweb.asm.w.f117736t3}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class c extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f11442a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f11443b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ f0 f11444c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ androidx.compose.animation.core.z0<Float> f11445d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.graphics.layer.c f11446e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(boolean z10, f0 f0Var, androidx.compose.animation.core.z0<Float> z0Var, androidx.compose.ui.graphics.layer.c cVar, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f11443b = z10;
            this.f11444c = f0Var;
            this.f11445d = z0Var;
            this.f11446e = cVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit n(androidx.compose.ui.graphics.layer.c cVar, f0 f0Var, androidx.compose.animation.core.c cVar2) {
            cVar.V(((Number) cVar2.v()).floatValue());
            f0Var.f11424c.invoke();
            return Unit.f107790a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f11443b, this.f11444c, this.f11445d, this.f11446e, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:23:0x0061, code lost:
        
            if (r13 == r0) goto L24;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            Throwable th;
            c cVar;
            androidx.compose.animation.core.c cVar2;
            Float f10;
            androidx.compose.animation.core.z0<Float> z0Var;
            Function1 function1;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f11442a;
            try {
            } catch (Throwable th2) {
                th = th2;
                cVar = this;
            }
            try {
                if (i10 == 0) {
                    ResultKt.n(obj);
                    try {
                        if (this.f11443b) {
                            androidx.compose.animation.core.c cVar3 = this.f11444c.f11437p;
                            Float f11 = new Float(0.0f);
                            this.f11442a = 1;
                            if (cVar3.C(f11, this) == coroutineSingletons) {
                            }
                            return coroutineSingletons;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        cVar = this;
                        th = th;
                        cVar.f11444c.E(false);
                        throw th;
                    }
                } else {
                    if (i10 != 1) {
                        if (i10 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.n(obj);
                        cVar = this;
                        cVar.f11444c.E(false);
                        return Unit.f107790a;
                    }
                    ResultKt.n(obj);
                }
                obj = androidx.compose.animation.core.c.i(cVar2, f10, z0Var, null, function1, cVar, 4, null);
            } catch (Throwable th4) {
                th = th4;
                th = th;
                cVar.f11444c.E(false);
                throw th;
            }
            cVar2 = this.f11444c.f11437p;
            f10 = new Float(1.0f);
            z0Var = this.f11445d;
            final androidx.compose.ui.graphics.layer.c cVar4 = this.f11446e;
            final f0 f0Var = this.f11444c;
            function1 = new Function1() { // from class: androidx.compose.foundation.lazy.layout.g0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return f0.c.n(cVar4, f0Var, (androidx.compose.animation.core.c) obj2);
                }
            };
            this.f11442a = 2;
            cVar = this;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((c) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: LazyLayoutItemAnimation.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation$animateDisappearance$1", f = "LazyLayoutItemAnimation.kt", i = {}, l = {204}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class d extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f11447a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ androidx.compose.animation.core.z0<Float> f11449c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.graphics.layer.c f11450d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(androidx.compose.animation.core.z0<Float> z0Var, androidx.compose.ui.graphics.layer.c cVar, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f11449c = z0Var;
            this.f11450d = cVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit n(androidx.compose.ui.graphics.layer.c cVar, f0 f0Var, androidx.compose.animation.core.c cVar2) {
            cVar.V(((Number) cVar2.v()).floatValue());
            f0Var.f11424c.invoke();
            return Unit.f107790a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return f0.this.new d(this.f11449c, this.f11450d, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            d dVar;
            androidx.compose.animation.core.c cVar;
            Float f10;
            androidx.compose.animation.core.z0<Float> z0Var;
            Function1 function1;
            Throwable th;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f11447a;
            if (i10 == 0) {
                ResultKt.n(obj);
                try {
                    cVar = f0.this.f11437p;
                    f10 = new Float(0.0f);
                    z0Var = this.f11449c;
                    final androidx.compose.ui.graphics.layer.c cVar2 = this.f11450d;
                    final f0 f0Var = f0.this;
                    function1 = new Function1() { // from class: androidx.compose.foundation.lazy.layout.h0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return f0.d.n(cVar2, f0Var, (androidx.compose.animation.core.c) obj2);
                        }
                    };
                    this.f11447a = 1;
                    dVar = this;
                } catch (Throwable th2) {
                    th = th2;
                    dVar = this;
                    th = th;
                    f0.this.G(false);
                    throw th;
                }
                try {
                    if (androidx.compose.animation.core.c.i(cVar, f10, z0Var, null, function1, dVar, 4, null) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    th = th;
                    f0.this.G(false);
                    throw th;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                try {
                    ResultKt.n(obj);
                    dVar = this;
                } catch (Throwable th4) {
                    th = th4;
                    dVar = this;
                    f0.this.G(false);
                    throw th;
                }
            }
            f0.this.F(true);
            f0.this.G(false);
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((d) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: LazyLayoutItemAnimation.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation$animatePlacementDelta$1", f = "LazyLayoutItemAnimation.kt", i = {0}, l = {org.objectweb.asm.w.B2, org.objectweb.asm.w.I2}, m = "invokeSuspend", n = {"finalSpec"}, s = {"L$0"}, v = 1)
    static final class e extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f11451a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f11452b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ androidx.compose.animation.core.z0<androidx.compose.ui.unit.r> f11454d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ long f11455e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(androidx.compose.animation.core.z0<androidx.compose.ui.unit.r> z0Var, long j10, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f11454d = z0Var;
            this.f11455e = j10;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit n(f0 f0Var, long j10, androidx.compose.animation.core.c cVar) {
            f0Var.M(androidx.compose.ui.unit.r.r(((androidx.compose.ui.unit.r) cVar.v()).x(), j10));
            f0Var.f11424c.invoke();
            return Unit.f107790a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return f0.this.new e(this.f11454d, this.f11455e, continuation);
        }

        /* JADX WARN: Can't wrap try/catch for region: R(9:0|2|38|(1:(1:(5:6|7|34|35|36)(2:9|10))(2:11|12))(7:14|15|(2:17|(1:19)(1:20))(1:22)|21|23|(2:25|(1:27))(4:29|30|39|31)|33)|28|29|30|39|31) */
        /* JADX WARN: Code restructure failed: missing block: B:32:0x00ab, code lost:
        
            if (androidx.compose.animation.core.c.i(r12, r4, r5, null, r7, r8, 4, null) != r0) goto L34;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            androidx.compose.animation.core.z0 z0Var;
            androidx.compose.animation.core.z0 z0Var2;
            e eVar;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f11452b;
            if (i10 == 0) {
                ResultKt.n(obj);
                if (f0.this.f11436o.y()) {
                    androidx.compose.animation.core.z0<androidx.compose.ui.unit.r> z0Var3 = this.f11454d;
                    z0Var = z0Var3 instanceof androidx.compose.animation.core.s2 ? (androidx.compose.animation.core.s2) z0Var3 : j0.f11505a;
                } else {
                    z0Var = this.f11454d;
                }
                z0Var2 = z0Var;
                if (f0.this.f11436o.y()) {
                    androidx.compose.animation.core.z0 z0Var4 = z0Var2;
                    final long jR = androidx.compose.ui.unit.r.r(((androidx.compose.ui.unit.r) f0.this.f11436o.v()).x(), this.f11455e);
                    androidx.compose.animation.core.c cVar = f0.this.f11436o;
                    androidx.compose.ui.unit.r rVarC = androidx.compose.ui.unit.r.c(jR);
                    final f0 f0Var = f0.this;
                    Function1 function1 = new Function1() { // from class: androidx.compose.foundation.lazy.layout.i0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return f0.e.n(f0Var, jR, (androidx.compose.animation.core.c) obj2);
                        }
                    };
                    this.f11451a = null;
                    this.f11452b = 2;
                    eVar = this;
                } else {
                    androidx.compose.animation.core.c cVar2 = f0.this.f11436o;
                    androidx.compose.ui.unit.r rVarC2 = androidx.compose.ui.unit.r.c(this.f11455e);
                    this.f11451a = z0Var2;
                    this.f11452b = 1;
                    if (cVar2.C(rVarC2, this) == coroutineSingletons) {
                    }
                }
                return coroutineSingletons;
            }
            if (i10 != 1) {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
                eVar = this;
                f0.this.L(false);
                f0.this.f11428g = false;
                return Unit.f107790a;
            }
            z0Var2 = (androidx.compose.animation.core.z0) this.f11451a;
            ResultKt.n(obj);
            f0.this.f11424c.invoke();
            androidx.compose.animation.core.z0 z0Var42 = z0Var2;
            final long jR2 = androidx.compose.ui.unit.r.r(((androidx.compose.ui.unit.r) f0.this.f11436o.v()).x(), this.f11455e);
            androidx.compose.animation.core.c cVar3 = f0.this.f11436o;
            androidx.compose.ui.unit.r rVarC3 = androidx.compose.ui.unit.r.c(jR2);
            final f0 f0Var2 = f0.this;
            Function1 function12 = new Function1() { // from class: androidx.compose.foundation.lazy.layout.i0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return f0.e.n(f0Var2, jR2, (androidx.compose.animation.core.c) obj2);
                }
            };
            this.f11451a = null;
            this.f11452b = 2;
            eVar = this;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((e) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: LazyLayoutItemAnimation.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation$cancelPlacementAnimation$1", f = "LazyLayoutItemAnimation.kt", i = {}, l = {org.objectweb.asm.w.S1}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class f extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f11456a;

        f(Continuation<? super f> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return f0.this.new f(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f11456a;
            if (i10 == 0) {
                ResultKt.n(obj);
                androidx.compose.animation.core.c cVar = f0.this.f11436o;
                androidx.compose.ui.unit.r.f37255b.getClass();
                androidx.compose.ui.unit.r rVarC = androidx.compose.ui.unit.r.c(androidx.compose.ui.unit.r.f37256c);
                this.f11456a = 1;
                if (cVar.C(rVarC, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
            }
            f0 f0Var = f0.this;
            androidx.compose.ui.unit.r.f37255b.getClass();
            f0Var.M(androidx.compose.ui.unit.r.f37256c);
            f0.this.L(false);
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((f) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: LazyLayoutItemAnimation.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation$release$1", f = "LazyLayoutItemAnimation.kt", i = {}, l = {218}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class g extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f11458a;

        g(Continuation<? super g> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return f0.this.new g(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f11458a;
            if (i10 == 0) {
                ResultKt.n(obj);
                androidx.compose.animation.core.c cVar = f0.this.f11436o;
                this.f11458a = 1;
                if (cVar.D(this) == coroutineSingletons) {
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
            return ((g) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: LazyLayoutItemAnimation.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation$release$2", f = "LazyLayoutItemAnimation.kt", i = {}, l = {222}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class h extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f11460a;

        h(Continuation<? super h> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return f0.this.new h(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f11460a;
            if (i10 == 0) {
                ResultKt.n(obj);
                androidx.compose.animation.core.c cVar = f0.this.f11437p;
                this.f11460a = 1;
                if (cVar.D(this) == coroutineSingletons) {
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
            return ((h) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: LazyLayoutItemAnimation.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation$release$3", f = "LazyLayoutItemAnimation.kt", i = {}, l = {226}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class i extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f11462a;

        i(Continuation<? super i> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return f0.this.new i(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f11462a;
            if (i10 == 0) {
                ResultKt.n(obj);
                androidx.compose.animation.core.c cVar = f0.this.f11437p;
                this.f11462a = 1;
                if (cVar.D(this) == coroutineSingletons) {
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
            return ((i) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    static {
        long j10 = Integer.MAX_VALUE;
        f11421u = (j10 & 4294967295L) | (j10 << 32);
    }

    public f0(@qd.l kotlinx.coroutines.r0 r0Var, @qd.m androidx.compose.ui.graphics.f3 f3Var, @qd.l Function0<Unit> function0) {
        this.f11422a = r0Var;
        this.f11423b = f3Var;
        this.f11424c = function0;
        Boolean bool = Boolean.FALSE;
        this.f11429h = y8.g(bool, null, 2, null);
        this.f11430i = y8.g(bool, null, 2, null);
        this.f11431j = y8.g(bool, null, 2, null);
        this.f11432k = y8.g(bool, null, 2, null);
        long j10 = f11421u;
        this.f11433l = j10;
        r.a aVar = androidx.compose.ui.unit.r.f37255b;
        aVar.getClass();
        this.f11434m = androidx.compose.ui.unit.r.f37256c;
        this.f11435n = f3Var != null ? f3Var.b() : null;
        aVar.getClass();
        this.f11436o = new androidx.compose.animation.core.c<>(androidx.compose.ui.unit.r.c(androidx.compose.ui.unit.r.f37256c), v4.N(aVar), null, null, 12, null);
        this.f11437p = new androidx.compose.animation.core.c<>(Float.valueOf(1.0f), v4.P(FloatCompanionObject.f108300a), null, null, 12, null);
        aVar.getClass();
        this.f11438q = y8.g(androidx.compose.ui.unit.r.c(androidx.compose.ui.unit.r.f37256c), null, 2, null);
        this.f11439r = j10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void E(boolean z10) {
        this.f11430i.setValue(Boolean.valueOf(z10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void F(boolean z10) {
        this.f11432k.setValue(Boolean.valueOf(z10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void G(boolean z10) {
        this.f11431j.setValue(Boolean.valueOf(z10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void L(boolean z10) {
        this.f11429h.setValue(Boolean.valueOf(z10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void M(long j10) {
        this.f11438q.setValue(androidx.compose.ui.unit.r.c(j10));
    }

    public static Unit a() {
        return Unit.f107790a;
    }

    private static final Unit b() {
        return Unit.f107790a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean A() {
        return ((Boolean) this.f11431j.getValue()).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean B() {
        return ((Boolean) this.f11429h.getValue()).booleanValue();
    }

    public final boolean C() {
        return this.f11428g;
    }

    public final void D() {
        androidx.compose.ui.graphics.f3 f3Var;
        if (B()) {
            L(false);
            kotlinx.coroutines.k.f(this.f11422a, null, null, new g(null), 3, null);
        }
        if (y()) {
            E(false);
            kotlinx.coroutines.k.f(this.f11422a, null, null, new h(null), 3, null);
        }
        if (A()) {
            G(false);
            kotlinx.coroutines.k.f(this.f11422a, null, null, new i(null), 3, null);
        }
        this.f11428g = false;
        androidx.compose.ui.unit.r.f37255b.getClass();
        M(androidx.compose.ui.unit.r.f37256c);
        this.f11433l = f11421u;
        androidx.compose.ui.graphics.layer.c cVar = this.f11435n;
        if (cVar != null && (f3Var = this.f11423b) != null) {
            f3Var.c(cVar);
        }
        this.f11435n = null;
        this.f11425d = null;
        this.f11427f = null;
        this.f11426e = null;
    }

    public final void H(@qd.m androidx.compose.animation.core.z0<Float> z0Var) {
        this.f11425d = z0Var;
    }

    public final void I(@qd.m androidx.compose.animation.core.z0<Float> z0Var) {
        this.f11427f = z0Var;
    }

    public final void J(long j10) {
        this.f11434m = j10;
    }

    public final void K(long j10) {
        this.f11439r = j10;
    }

    public final void N(@qd.m androidx.compose.animation.core.z0<androidx.compose.ui.unit.r> z0Var) {
        this.f11426e = z0Var;
    }

    public final void O(long j10) {
        this.f11433l = j10;
    }

    public final void m() {
        androidx.compose.ui.graphics.layer.c cVar = this.f11435n;
        androidx.compose.animation.core.z0<Float> z0Var = this.f11425d;
        if (y() || z0Var == null || cVar == null) {
            if (A()) {
                if (cVar != null) {
                    cVar.V(1.0f);
                }
                kotlinx.coroutines.k.f(this.f11422a, null, null, new b(null), 3, null);
                return;
            }
            return;
        }
        E(true);
        boolean zA = A();
        boolean z10 = !zA;
        if (!zA) {
            cVar.V(0.0f);
        }
        kotlinx.coroutines.k.f(this.f11422a, null, null, new c(z10, this, z0Var, cVar, null), 3, null);
    }

    public final void n() {
        androidx.compose.ui.graphics.layer.c cVar = this.f11435n;
        androidx.compose.animation.core.z0<Float> z0Var = this.f11427f;
        if (cVar == null || A() || z0Var == null) {
            return;
        }
        G(true);
        kotlinx.coroutines.k.f(this.f11422a, null, null, new d(z0Var, cVar, null), 3, null);
    }

    public final void o(long j10, boolean z10) {
        androidx.compose.animation.core.z0<androidx.compose.ui.unit.r> z0Var = this.f11426e;
        if (z0Var == null) {
            return;
        }
        long jR = androidx.compose.ui.unit.r.r(v(), j10);
        M(jR);
        L(true);
        this.f11428g = z10;
        kotlinx.coroutines.k.f(this.f11422a, null, null, new e(z0Var, jR, null), 3, null);
    }

    public final void p() {
        if (B()) {
            kotlinx.coroutines.k.f(this.f11422a, null, null, new f(null), 3, null);
        }
    }

    @qd.m
    public final androidx.compose.animation.core.z0<Float> q() {
        return this.f11425d;
    }

    @qd.m
    public final androidx.compose.animation.core.z0<Float> r() {
        return this.f11427f;
    }

    public final long s() {
        return this.f11434m;
    }

    @qd.m
    public final androidx.compose.ui.graphics.layer.c t() {
        return this.f11435n;
    }

    public final long u() {
        return this.f11439r;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final long v() {
        return ((androidx.compose.ui.unit.r) this.f11438q.getValue()).x();
    }

    @qd.m
    public final androidx.compose.animation.core.z0<androidx.compose.ui.unit.r> w() {
        return this.f11426e;
    }

    public final long x() {
        return this.f11433l;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean y() {
        return ((Boolean) this.f11430i.getValue()).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean z() {
        return ((Boolean) this.f11432k.getValue()).booleanValue();
    }

    public /* synthetic */ f0(kotlinx.coroutines.r0 r0Var, androidx.compose.ui.graphics.f3 f3Var, Function0 function0, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(r0Var, (i10 & 2) != 0 ? null : f3Var, (i10 & 4) != 0 ? new e0() : function0);
    }
}