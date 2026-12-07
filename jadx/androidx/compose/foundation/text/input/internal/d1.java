package androidx.compose.foundation.text.input.internal;

import java.util.concurrent.atomic.AtomicReference;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.m2;

/* JADX INFO: compiled from: CursorAnimationState.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\b\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR*\u0010\u0014\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u000fj\n\u0012\u0006\u0012\u0004\u0018\u00010\u0010`\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R+\u0010\u001c\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00158F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\t\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Landroidx/compose/foundation/text/input/internal/d1;", "", "", "animate", "<init>", "(Z)V", "", "g", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "c", "()V", "a", "Z", "d", "()Z", "Ljava/util/concurrent/atomic/AtomicReference;", "Lkotlinx/coroutines/m2;", "Landroidx/compose/foundation/AtomicReference;", "b", "Ljava/util/concurrent/atomic/AtomicReference;", "animationJob", "", "<set-?>", "Landroidx/compose/runtime/b5;", "e", "()F", "f", "(F)V", "cursorAlpha", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nCursorAnimationState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CursorAnimationState.kt\nandroidx/compose/foundation/text/input/internal/CursorAnimationState\n+ 2 SnapshotFloatState.kt\nandroidx/compose/runtime/PrimitiveSnapshotStateKt__SnapshotFloatStateKt\n*L\n1#1,99:1\n80#2:100\n113#2,2:101\n*S KotlinDebug\n*F\n+ 1 CursorAnimationState.kt\nandroidx/compose/foundation/text/input/internal/CursorAnimationState\n*L\n44#1:100\n44#1:101,2\n*E\n"})
public final class d1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f13837d = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f13838a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private AtomicReference<kotlinx.coroutines.m2> f13839b = new AtomicReference<>(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.b5 f13840c = androidx.compose.runtime.a6.b(0.0f);

    /* JADX INFO: compiled from: CursorAnimationState.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)Z"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.text.input.internal.CursorAnimationState$snapToVisibleAndAnimate$2", f = "CursorAnimationState.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Boolean>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f13841a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f13842b;

        /* JADX INFO: renamed from: androidx.compose.foundation.text.input.internal.d1$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: CursorAnimationState.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "androidx.compose.foundation.text.input.internal.CursorAnimationState$snapToVisibleAndAnimate$2$1", f = "CursorAnimationState.kt", i = {}, l = {72, 77, org.objectweb.asm.w.f117724r1, org.objectweb.asm.w.f117734t1}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class C0112a extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f13844a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ kotlinx.coroutines.m2 f13845b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ d1 f13846c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0112a(kotlinx.coroutines.m2 m2Var, d1 d1Var, Continuation<? super C0112a> continuation) {
                super(2, continuation);
                this.f13845b = m2Var;
                this.f13846c = d1Var;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0112a(this.f13845b, this.f13846c, continuation);
            }

            /* JADX WARN: Code restructure failed: missing block: B:34:0x0071, code lost:
            
                if (kotlinx.coroutines.c1.b(500, r10) != r0) goto L36;
             */
            /* JADX WARN: Removed duplicated region for block: B:32:0x0065  */
            /* JADX WARN: Removed duplicated region for block: B:33:0x0066 A[Catch: all -> 0x001b, TryCatch #0 {all -> 0x001b, blocks: (B:8:0x0017, B:36:0x0074, B:30:0x005d, B:33:0x0066, B:14:0x0025, B:15:0x0029, B:28:0x0057, B:29:0x005c, B:23:0x0041, B:25:0x004e), top: B:40:0x000d }] */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x0071 -> B:36:0x0074). Please report as a decompilation issue!!! */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.f13844a;
                try {
                    if (i10 == 0) {
                        ResultKt.n(obj);
                        kotlinx.coroutines.m2 m2Var = this.f13845b;
                        if (m2Var != null) {
                            this.f13844a = 1;
                            if (kotlinx.coroutines.o2.l(m2Var, this) != coroutineSingletons) {
                            }
                            return coroutineSingletons;
                        }
                        this.f13844a = 3;
                        if (kotlinx.coroutines.c1.b(500L, this) != coroutineSingletons) {
                        }
                        return coroutineSingletons;
                    }
                    if (i10 == 1) {
                        ResultKt.n(obj);
                    } else {
                        if (i10 == 2) {
                            ResultKt.n(obj);
                            throw new KotlinNothingValueException();
                        }
                        if (i10 != 3) {
                            if (i10 != 4) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.n(obj);
                            this.f13846c.f(1.0f);
                            this.f13844a = 3;
                            if (kotlinx.coroutines.c1.b(500L, this) != coroutineSingletons) {
                                this.f13846c.f(0.0f);
                                this.f13844a = 4;
                            }
                            return coroutineSingletons;
                        }
                        ResultKt.n(obj);
                        this.f13846c.f(0.0f);
                        this.f13844a = 4;
                    }
                    this.f13846c.f(1.0f);
                    if (!this.f13846c.d()) {
                        this.f13844a = 2;
                        if (kotlinx.coroutines.c1.a(this) == coroutineSingletons) {
                        }
                        throw new KotlinNothingValueException();
                    }
                    this.f13844a = 3;
                    if (kotlinx.coroutines.c1.b(500L, this) != coroutineSingletons) {
                    }
                    return coroutineSingletons;
                } catch (Throwable th) {
                    this.f13846c.f(0.0f);
                    throw th;
                }
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
                return ((C0112a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = d1.this.new a(continuation);
            aVar.f13842b = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.f13841a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(obj);
            return Boolean.valueOf(androidx.compose.animation.core.a2.a(d1.this.f13839b, null, kotlinx.coroutines.k.f((kotlinx.coroutines.r0) this.f13842b, null, null, new C0112a((kotlinx.coroutines.m2) d1.this.f13839b.getAndSet(null), d1.this, null), 3, null)));
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Boolean> continuation) {
            return ((a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    public d1(boolean z10) {
        this.f13838a = z10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void f(float f10) {
        this.f13840c.A(f10);
    }

    public final void c() {
        kotlinx.coroutines.m2 andSet = this.f13839b.getAndSet(null);
        if (andSet != null) {
            m2.a.b(andSet, null, 1, null);
        }
    }

    public final boolean d() {
        return this.f13838a;
    }

    public final float e() {
        return this.f13840c.d();
    }

    @qd.m
    public final Object g(@qd.l Continuation<? super Unit> continuation) {
        Object objG = kotlinx.coroutines.s0.g(new a(null), continuation);
        return objG == CoroutineSingletons.COROUTINE_SUSPENDED ? objG : Unit.f107790a;
    }
}