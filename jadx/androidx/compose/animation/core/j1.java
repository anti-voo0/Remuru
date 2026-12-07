package androidx.compose.animation.core;

import androidx.compose.animation.core.j1;
import androidx.compose.runtime.d9;
import androidx.compose.runtime.h0;
import androidx.compose.runtime.m6;
import androidx.compose.runtime.n6;
import androidx.compose.runtime.o7;
import androidx.compose.runtime.t8;
import androidx.compose.runtime.y8;
import java.util.List;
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
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: InfiniteTransition.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010 \n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0012B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ#\u0010\r\u001a\u00020\b2\u0012\u0010\f\u001a\u000e\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u000bR\u00020\u0000H\u0000¢\u0006\u0004\b\r\u0010\u000eJ#\u0010\u000f\u001a\u00020\b2\u0012\u0010\f\u001a\u000e\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u000bR\u00020\u0000H\u0000¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\bH\u0001¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R&\u0010\u0019\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u000bR\u00020\u00000\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R+\u0010\"\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001a8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u0016\u0010%\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R+\u0010)\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001a8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b&\u0010\u001d\u001a\u0004\b'\u0010\u001f\"\u0004\b(\u0010!R#\u0010-\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u000bR\u00020\u00000*8F¢\u0006\u0006\u001a\u0004\b+\u0010,¨\u0006."}, d2 = {"Landroidx/compose/animation/core/j1;", "", "", "label", "<init>", "(Ljava/lang/String;)V", "", "playTimeNanos", "", "l", "(J)V", "Landroidx/compose/animation/core/j1$a;", "animation", "g", "(Landroidx/compose/animation/core/j1$a;)V", "m", "n", "(Landroidx/compose/runtime/h0;I)V", "a", "Ljava/lang/String;", "i", "()Ljava/lang/String;", "Landroidx/compose/runtime/collection/d;", "b", "Landroidx/compose/runtime/collection/d;", "_animations", "", "<set-?>", "c", "Landroidx/compose/runtime/e5;", "j", "()Z", "p", "(Z)V", "refreshChildNeeded", "d", "J", "startTimeNanos", "e", "k", "q", "isRunning", "", "h", "()Ljava/util/List;", "animations", "animation-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nInfiniteTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InfiniteTransition.kt\nandroidx/compose/animation/core/InfiniteTransition\n+ 2 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 3 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n*L\n1#1,345:1\n1107#2:346\n1085#2,2:347\n85#3:349\n117#3,2:350\n85#3:352\n117#3,2:353\n1047#4,6:355\n1047#4,6:361\n424#5,8:367\n*S KotlinDebug\n*F\n+ 1 InfiniteTransition.kt\nandroidx/compose/animation/core/InfiniteTransition\n*L\n145#1:346\n145#1:347,2\n146#1:349\n146#1:350,2\n148#1:352\n148#1:353,2\n166#1:355,6\n168#1:361,6\n203#1:367,8\n*E\n"})
public final class j1 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f6673f = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final String f6674a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.collection.d<a<?, ?>> f6675b = new androidx.compose.runtime.collection.d<>(new a[16], 0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.e5 f6676c = y8.g(Boolean.FALSE, null, 2, null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f6677d = Long.MIN_VALUE;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.e5 f6678e = y8.g(Boolean.TRUE, null, 2, null);

    /* JADX INFO: compiled from: InfiniteTransition.kt */
    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b!\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\u0004\u0018\u0000*\u0004\b\u0000\u0010\u0001*\b\b\u0001\u0010\u0003*\u00020\u00022\b\u0012\u0004\u0012\u00028\u00000\u0004BC\b\u0000\u0012\u0006\u0010\u0005\u001a\u00028\u0000\u0012\u0006\u0010\u0006\u001a\u00028\u0000\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0007\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ-\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00028\u00002\u0006\u0010\u0006\u001a\u00028\u00002\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\tH\u0000¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0000¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u000fH\u0000¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u000fH\u0000¢\u0006\u0004\b\u0018\u0010\u0017R\"\u0010\u0005\u001a\u00028\u00008\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\"\u0010\u0006\u001a\u00028\u00008\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\u001a\u001a\u0004\b \u0010\u001c\"\u0004\b!\u0010\u001eR#\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00078\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R+\u0010/\u001a\u00028\u00002\u0006\u0010*\u001a\u00028\u00008V@PX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010\u001c\"\u0004\b.\u0010\u001eR0\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\t2\f\u0010/\u001a\b\u0012\u0004\u0012\u00028\u00000\t8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103RB\u0010:\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001042\u0012\u0010/\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001048\u0006@@X\u0086\u000e¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b\"\u00107\"\u0004\b8\u00109R\"\u0010A\u001a\u00020;8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b<\u0010\u0014\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\u0016\u0010C\u001a\u00020;8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010\u0014R\u0016\u0010F\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010E¨\u0006G"}, d2 = {"Landroidx/compose/animation/core/j1$a;", "T", "Landroidx/compose/animation/core/v;", "V", "Landroidx/compose/runtime/d9;", "initialValue", "targetValue", "Landroidx/compose/animation/core/b4;", "typeConverter", "Landroidx/compose/animation/core/n;", "animationSpec", "", "label", "<init>", "(Landroidx/compose/animation/core/j1;Ljava/lang/Object;Ljava/lang/Object;Landroidx/compose/animation/core/b4;Landroidx/compose/animation/core/n;Ljava/lang/String;)V", "", "h0", "(Ljava/lang/Object;Ljava/lang/Object;Landroidx/compose/animation/core/n;)V", "", "playTimeNanos", "Z", "(J)V", "g0", "()V", "a0", "a", "Ljava/lang/Object;", "z", "()Ljava/lang/Object;", "d0", "(Ljava/lang/Object;)V", "b", "Q", "e0", "c", "Landroidx/compose/animation/core/b4;", "X", "()Landroidx/compose/animation/core/b4;", "d", "Ljava/lang/String;", "M", "()Ljava/lang/String;", "<set-?>", "e", "Landroidx/compose/runtime/e5;", "getValue", "f0", "value", "f", "Landroidx/compose/animation/core/n;", "w", "()Landroidx/compose/animation/core/n;", "Landroidx/compose/animation/core/i3;", "g", "Landroidx/compose/animation/core/i3;", "()Landroidx/compose/animation/core/i3;", "b0", "(Landroidx/compose/animation/core/i3;)V", "animation", "", "h", "Y", "()Z", "c0", "(Z)V", "isFinished", "i", "startOnTheNextFrame", "j", "J", "playTimeNanosOffset", "animation-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nInfiniteTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InfiniteTransition.kt\nandroidx/compose/animation/core/InfiniteTransition$TransitionAnimationState\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,345:1\n85#2:346\n117#2,2:347\n*S KotlinDebug\n*F\n+ 1 InfiniteTransition.kt\nandroidx/compose/animation/core/InfiniteTransition$TransitionAnimationState\n*L\n79#1:346\n79#1:347,2\n*E\n"})
    public final class a<T, V extends v> implements d9<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private T f6679a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private T f6680b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @qd.l
        private final b4<T, V> f6681c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @qd.l
        private final String f6682d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @qd.l
        private final androidx.compose.runtime.e5 f6683e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @qd.l
        private n<T> f6684f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @qd.l
        private i3<T, V> f6685g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f6686h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private boolean f6687i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private long f6688j;

        public a(T t10, T t11, @qd.l b4<T, V> b4Var, @qd.l n<T> nVar, @qd.l String str) {
            this.f6679a = t10;
            this.f6680b = t11;
            this.f6681c = b4Var;
            this.f6682d = str;
            this.f6683e = y8.g(t10, null, 2, null);
            this.f6684f = nVar;
            this.f6685g = new i3<>(nVar, b4Var, this.f6679a, this.f6680b, (v) null, 16, (DefaultConstructorMarker) null);
        }

        @qd.l
        public final String M() {
            return this.f6682d;
        }

        public final T Q() {
            return this.f6680b;
        }

        @qd.l
        public final b4<T, V> X() {
            return this.f6681c;
        }

        public final boolean Y() {
            return this.f6686h;
        }

        public final void Z(long j10) {
            j1.this.p(false);
            if (this.f6687i) {
                this.f6687i = false;
                this.f6688j = j10;
            }
            long j11 = j10 - this.f6688j;
            f0(this.f6685g.g(j11));
            this.f6686h = this.f6685g.d(j11);
        }

        public final void a0() {
            this.f6687i = true;
        }

        public final void b0(@qd.l i3<T, V> i3Var) {
            this.f6685g = i3Var;
        }

        @qd.l
        public final i3<T, V> c() {
            return this.f6685g;
        }

        public final void c0(boolean z10) {
            this.f6686h = z10;
        }

        public final void d0(T t10) {
            this.f6679a = t10;
        }

        public final void e0(T t10) {
            this.f6680b = t10;
        }

        public void f0(T t10) {
            this.f6683e.setValue(t10);
        }

        public final void g0() {
            f0(this.f6685g.c());
            this.f6687i = true;
        }

        @Override // androidx.compose.runtime.d9
        public T getValue() {
            return this.f6683e.getValue();
        }

        public final void h0(T t10, T t11, @qd.l n<T> nVar) {
            this.f6679a = t10;
            this.f6680b = t11;
            this.f6684f = nVar;
            this.f6685g = new i3<>(nVar, this.f6681c, t10, t11, (v) null, 16, (DefaultConstructorMarker) null);
            j1.this.p(true);
            this.f6686h = false;
            this.f6687i = true;
        }

        @qd.l
        public final n<T> w() {
            return this.f6684f;
        }

        public final T z() {
            return this.f6679a;
        }
    }

    /* JADX INFO: compiled from: InfiniteTransition.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.animation.core.InfiniteTransition$run$1$1", f = "InfiniteTransition.kt", i = {0, 0, 1, 1}, l = {172, org.objectweb.asm.w.B3}, m = "invokeSuspend", n = {"$this$LaunchedEffect", "durationScale", "$this$LaunchedEffect", "durationScale"}, s = {"L$0", "L$1", "L$0", "L$1"}, v = 1)
    @SourceDebugExtension({"SMAP\nInfiniteTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InfiniteTransition.kt\nandroidx/compose/animation/core/InfiniteTransition$run$1$1\n+ 2 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n*L\n1#1,345:1\n424#2,8:346\n424#2,8:354\n*S KotlinDebug\n*F\n+ 1 InfiniteTransition.kt\nandroidx/compose/animation/core/InfiniteTransition$run$1$1\n*L\n179#1:346,8\n184#1:354,8\n*E\n"})
    static final class b extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f6690a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f6691b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private /* synthetic */ Object f6692c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ androidx.compose.runtime.e5<d9<Long>> f6693d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ j1 f6694e;

        /* JADX INFO: compiled from: InfiniteTransition.kt */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "androidx.compose.animation.core.InfiniteTransition$run$1$1$3", f = "InfiniteTransition.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class a extends SuspendLambda implements Function2<Float, Continuation<? super Boolean>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f6695a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ float f6696b;

            a(Continuation<? super a> continuation) {
                super(2, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(2, continuation);
                aVar.f6696b = ((Number) obj).floatValue();
                return aVar;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Float f10, Continuation<? super Boolean> continuation) {
                return j(f10.floatValue(), continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (this.f6695a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
                return Boolean.valueOf(this.f6696b > 0.0f);
            }

            public final Object j(float f10, Continuation<? super Boolean> continuation) {
                return ((a) create(Float.valueOf(f10), continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(androidx.compose.runtime.e5<d9<Long>> e5Var, j1 j1Var, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f6693d = e5Var;
            this.f6694e = j1Var;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit q(androidx.compose.runtime.e5 e5Var, j1 j1Var, Ref.FloatRef floatRef, kotlinx.coroutines.r0 r0Var, long j10) {
            d9 d9Var = (d9) e5Var.getValue();
            long jLongValue = d9Var != null ? ((Number) d9Var.getValue()).longValue() : j10;
            if (j1Var.f6677d == Long.MIN_VALUE || floatRef.f108333a != h3.J(r0Var.getCoroutineContext())) {
                j1Var.f6677d = j10;
                androidx.compose.runtime.collection.d dVar = j1Var.f6675b;
                Object[] objArr = dVar.f29587a;
                int iJ = dVar.J();
                for (int i10 = 0; i10 < iJ; i10++) {
                    ((a) objArr[i10]).a0();
                }
                floatRef.f108333a = h3.J(r0Var.getCoroutineContext());
            }
            if (floatRef.f108333a == 0.0f) {
                androidx.compose.runtime.collection.d dVar2 = j1Var.f6675b;
                Object[] objArr2 = dVar2.f29587a;
                int iJ2 = dVar2.J();
                for (int i11 = 0; i11 < iJ2; i11++) {
                    ((a) objArr2[i11]).g0();
                }
            } else {
                j1Var.l((long) ((jLongValue - j1Var.f6677d) / floatRef.f108333a));
            }
            return Unit.f107790a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final float z(kotlinx.coroutines.r0 r0Var) {
            return h3.J(r0Var.getCoroutineContext());
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.f6693d, this.f6694e, continuation);
            bVar.f6692c = obj;
            return bVar;
        }

        /* JADX WARN: Path cross not found for [B:11:0x003e, B:16:0x005b], limit reached: 18 */
        /* JADX WARN: Path cross not found for [B:16:0x005b, B:11:0x003e], limit reached: 18 */
        /* JADX WARN: Removed duplicated region for block: B:14:0x0054 A[PHI: r1 r8
          0x0054: PHI (r1v2 kotlin.jvm.internal.Ref$FloatRef) = (r1v3 kotlin.jvm.internal.Ref$FloatRef), (r1v5 kotlin.jvm.internal.Ref$FloatRef) binds: [B:12:0x0051, B:9:0x0021] A[DONT_GENERATE, DONT_INLINE]
          0x0054: PHI (r8v3 kotlinx.coroutines.r0) = (r8v4 kotlinx.coroutines.r0), (r8v5 kotlinx.coroutines.r0) binds: [B:12:0x0051, B:9:0x0021] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:16:0x005b  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0059 -> B:11:0x003e). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0074 -> B:11:0x003e). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            final kotlinx.coroutines.r0 r0Var;
            final Ref.FloatRef floatRef;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f6691b;
            if (i10 == 0) {
                ResultKt.n(obj);
                r0Var = (kotlinx.coroutines.r0) this.f6692c;
                floatRef = new Ref.FloatRef();
                floatRef.f108333a = 1.0f;
            } else if (i10 == 1) {
                floatRef = (Ref.FloatRef) this.f6690a;
                kotlinx.coroutines.r0 r0Var2 = (kotlinx.coroutines.r0) this.f6692c;
                ResultKt.n(obj);
                r0Var = r0Var2;
                if (floatRef.f108333a == 0.0f) {
                    kotlinx.coroutines.flow.i iVarZ = t8.z(new Function0() { // from class: androidx.compose.animation.core.l1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Float.valueOf(j1.b.z(r0Var));
                        }
                    });
                    a aVar = new a(2, null);
                    this.f6692c = r0Var;
                    this.f6690a = floatRef;
                    this.f6691b = 2;
                    if (kotlinx.coroutines.flow.k.v0(iVarZ, aVar, this) != coroutineSingletons) {
                    }
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                floatRef = (Ref.FloatRef) this.f6690a;
                kotlinx.coroutines.r0 r0Var3 = (kotlinx.coroutines.r0) this.f6692c;
                ResultKt.n(obj);
                r0Var = r0Var3;
            }
            final androidx.compose.runtime.e5<d9<Long>> e5Var = this.f6693d;
            final j1 j1Var = this.f6694e;
            Function1 function1 = new Function1() { // from class: androidx.compose.animation.core.k1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return j1.b.q(e5Var, j1Var, floatRef, r0Var, ((Long) obj2).longValue());
                }
            };
            this.f6692c = r0Var;
            this.f6690a = floatRef;
            this.f6691b = 1;
            if (g1.c(function1, this) != coroutineSingletons) {
                if (floatRef.f108333a == 0.0f) {
                }
                final androidx.compose.runtime.e5 e5Var2 = this.f6693d;
                final j1 j1Var2 = this.f6694e;
                Function1 function12 = new Function1() { // from class: androidx.compose.animation.core.k1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return j1.b.q(e5Var2, j1Var2, floatRef, r0Var, ((Long) obj2).longValue());
                    }
                };
                this.f6692c = r0Var;
                this.f6690a = floatRef;
                this.f6691b = 1;
                if (g1.c(function12, this) != coroutineSingletons) {
                }
            }
            return coroutineSingletons;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((b) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    public j1(@qd.l String str) {
        this.f6674a = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final boolean j() {
        return ((Boolean) this.f6676c.getValue()).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final boolean k() {
        return ((Boolean) this.f6678e.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void l(long j10) {
        androidx.compose.runtime.collection.d<a<?, ?>> dVar = this.f6675b;
        a<?, ?>[] aVarArr = dVar.f29587a;
        int iJ = dVar.J();
        boolean z10 = true;
        for (int i10 = 0; i10 < iJ; i10++) {
            a<?, ?> aVar = aVarArr[i10];
            if (!aVar.Y()) {
                aVar.Z(j10);
            }
            if (!aVar.Y()) {
                z10 = false;
            }
        }
        q(!z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit o(j1 j1Var, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
        j1Var.n(h0Var, n6.a(i10 | 1));
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void p(boolean z10) {
        this.f6676c.setValue(Boolean.valueOf(z10));
    }

    private final void q(boolean z10) {
        this.f6678e.setValue(Boolean.valueOf(z10));
    }

    public final void g(@qd.l a<?, ?> aVar) {
        this.f6675b.add(aVar);
        p(true);
    }

    @qd.l
    public final List<a<?, ?>> h() {
        return this.f6675b.i();
    }

    @qd.l
    public final String i() {
        return this.f6674a;
    }

    public final void m(@qd.l a<?, ?> aVar) {
        this.f6675b.remove(aVar);
    }

    @androidx.compose.runtime.internal.k0(endOffset = 8537, key = -318043801, startOffset = 6953)
    @androidx.compose.runtime.q
    public final void n(@qd.m androidx.compose.runtime.h0 h0Var, final int i10) {
        int i11;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-318043801);
        if ((i10 & 6) == 0) {
            i11 = (h0VarA0.t0(this) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if (h0VarA0.r((i11 & 3) != 2, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-318043801, i11, -1, "androidx.compose.animation.core.InfiniteTransition.run (InfiniteTransition.kt:164)");
            }
            Object objR0 = h0VarA0.r0();
            h0.a aVar = androidx.compose.runtime.h0.f30440a;
            if (objR0 == aVar.a()) {
                objR0 = y8.g(null, null, 2, null);
                h0VarA0.h0(objR0);
            }
            androidx.compose.runtime.e5 e5Var = (androidx.compose.runtime.e5) objR0;
            if (k() || j()) {
                h0VarA0.N(-144841960);
                boolean zT0 = h0VarA0.t0(this);
                Object objR02 = h0VarA0.r0();
                if (zT0 || objR02 == aVar.a()) {
                    objR02 = new b(e5Var, this, null);
                    h0VarA0.h0(objR02);
                }
                androidx.compose.runtime.y1.i(this, (Function2) objR02, h0VarA0, i11 & 14);
                h0VarA0.J();
            } else {
                h0VarA0.N(-143455237);
                h0VarA0.J();
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0VarA0.E();
        }
        o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((m6) o7VarC0).a(new Function2() { // from class: androidx.compose.animation.core.i1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return j1.o(this.f6648a, i10, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}