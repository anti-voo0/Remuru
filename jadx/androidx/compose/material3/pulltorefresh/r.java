package androidx.compose.material3.pulltorefresh;

import androidx.compose.runtime.a6;
import androidx.compose.runtime.b5;
import androidx.compose.runtime.internal.y0;
import androidx.compose.ui.unit.d0;
import androidx.compose.ui.unit.e0;
import androidx.media3.exoplayer.i5;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.r0;

/* JADX INFO: compiled from: PullToRefresh.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\b\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B5\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0018\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0013H\u0082@¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0006H\u0082@¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0006H\u0082@¢\u0006\u0004\b\u001b\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010 \u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b \u0010!J'\u0010#\u001a\u00020\u000f2\u0006\u0010\"\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b#\u0010$J\u0018\u0010&\u001a\u00020%2\u0006\u0010\u0010\u001a\u00020%H\u0096@¢\u0006\u0004\b&\u0010'J\r\u0010(\u001a\u00020\u0006¢\u0006\u0004\b(\u0010\u001dR\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R(\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\"\u0010\b\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b5\u0010*\u001a\u0004\b6\u0010,\"\u0004\b7\u0010.R\"\u0010\n\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\"\u0010\f\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b@\u0010\u0018\"\u0004\bA\u0010BR\u0016\u0010F\u001a\u00020C8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010ER+\u0010L\u001a\u00020\u00132\u0006\u0010G\u001a\u00020\u00138B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010\u0018\"\u0004\bK\u0010BR+\u0010P\u001a\u00020\u00132\u0006\u0010G\u001a\u00020\u00138B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\bM\u0010I\u001a\u0004\bN\u0010\u0018\"\u0004\bO\u0010BR\u0014\u0010R\u001a\u00020\u00138BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bQ\u0010\u0018R\u0014\u0010V\u001a\u00020S8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bT\u0010UR\u0014\u0010X\u001a\u00020\u00138BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bW\u0010\u0018R\u0014\u0010Z\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bY\u0010,¨\u0006["}, d2 = {"Landroidx/compose/material3/pulltorefresh/r;", "Landroidx/compose/ui/node/m;", "Landroidx/compose/ui/input/nestedscroll/a;", "", "isRefreshing", "Lkotlin/Function0;", "", "onRefresh", "enabled", "Landroidx/compose/material3/pulltorefresh/s;", "state", "Landroidx/compose/ui/unit/i;", "threshold", "<init>", "(ZLkotlin/jvm/functions/Function0;ZLandroidx/compose/material3/pulltorefresh/s;FLkotlin/jvm/internal/DefaultConstructorMarker;)V", "Lo0/g;", "available", "zc", "(J)J", "", "velocity", "Kc", "(FLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "yc", "()F", "xc", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "wc", "Pb", "()V", "Landroidx/compose/ui/input/nestedscroll/g;", "source", "ja", "(JI)J", "consumed", "L2", "(JJI)J", "Landroidx/compose/ui/unit/d0;", "k5", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Sc", "s", "Z", "Jc", "()Z", "Oc", "(Z)V", "t", "Lkotlin/jvm/functions/Function0;", "Dc", "()Lkotlin/jvm/functions/Function0;", "Nc", "(Lkotlin/jvm/functions/Function0;)V", "u", "Cc", "Mc", "v", "Landroidx/compose/material3/pulltorefresh/s;", "Fc", "()Landroidx/compose/material3/pulltorefresh/s;", "Pc", "(Landroidx/compose/material3/pulltorefresh/s;)V", "w", "F", "Gc", "Qc", "(F)V", "Landroidx/compose/ui/node/j;", "x", "Landroidx/compose/ui/node/j;", "nestedScrollNode", "<set-?>", "y", "Landroidx/compose/runtime/b5;", "Ic", "Rc", "verticalOffset", "z", "Bc", "Lc", "distancePulled", "Ac", "adjustedDistancePulled", "", "Hc", "()I", "thresholdPx", "Ec", "progress", "Ib", "shouldAutoInvalidate", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@y0(parameters = 0)
@SourceDebugExtension({"SMAP\nPullToRefresh.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PullToRefresh.kt\nandroidx/compose/material3/pulltorefresh/PullToRefreshModifierNode\n+ 2 SnapshotFloatState.kt\nandroidx/compose/runtime/PrimitiveSnapshotStateKt__SnapshotFloatStateKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 6 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 7 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n*L\n1#1,755:1\n81#2:756\n114#2,2:757\n81#2:759\n114#2,2:760\n1#3:762\n69#4:763\n69#4:766\n70#5:764\n70#5:767\n53#5,3:770\n22#6:765\n22#6:768\n30#7:769\n*S KotlinDebug\n*F\n+ 1 PullToRefresh.kt\nandroidx/compose/material3/pulltorefresh/PullToRefreshModifierNode\n*L\n246#1:756\n246#1:757,2\n247#1:759\n247#1:760,2\n269#1:763\n316#1:766\n269#1:764\n316#1:767\n322#1:770,3\n269#1:765\n316#1:768\n322#1:769\n*E\n"})
public final class r extends androidx.compose.ui.node.m implements androidx.compose.ui.input.nestedscroll.a {
    public static final int A = 8;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f26203s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @qd.l
    private Function0<Unit> f26204t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f26205u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @qd.l
    private s f26206v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private float f26207w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @qd.l
    private androidx.compose.ui.node.j f26208x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @qd.l
    private final b5 f26209y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @qd.l
    private final b5 f26210z;

    /* JADX INFO: compiled from: PullToRefresh.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.material3.pulltorefresh.PullToRefreshModifierNode", f = "PullToRefresh.kt", i = {}, l = {i5.R0}, m = "animateToHidden", n = {}, s = {})
    static final class a extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f26211a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f26213c;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f26211a = obj;
            this.f26213c |= Integer.MIN_VALUE;
            return r.this.wc(this);
        }
    }

    /* JADX INFO: compiled from: PullToRefresh.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.material3.pulltorefresh.PullToRefreshModifierNode", f = "PullToRefresh.kt", i = {}, l = {371}, m = "animateToThreshold", n = {}, s = {})
    static final class b extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f26214a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f26216c;

        b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f26214a = obj;
            this.f26216c |= Integer.MIN_VALUE;
            return r.this.xc(this);
        }
    }

    /* JADX INFO: compiled from: PullToRefresh.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.pulltorefresh.PullToRefreshModifierNode$onAttach$1", f = "PullToRefresh.kt", i = {}, l = {260}, m = "invokeSuspend", n = {}, s = {})
    static final class c extends SuspendLambda implements Function2<r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f26217a;

        c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return r.this.new c(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f26217a;
            if (i10 == 0) {
                ResultKt.n(obj);
                s sVarFc = r.this.Fc();
                float f10 = r.this.Jc() ? 1.0f : 0.0f;
                this.f26217a = 1;
                if (sVarFc.d(f10, this) == coroutineSingletons) {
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
        public final Object invoke(r0 r0Var, Continuation<? super Unit> continuation) {
            return ((c) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: PullToRefresh.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.pulltorefresh.PullToRefreshModifierNode$onPostScroll$1", f = "PullToRefresh.kt", i = {}, l = {288}, m = "invokeSuspend", n = {}, s = {})
    static final class d extends SuspendLambda implements Function2<r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f26219a;

        d(Continuation<? super d> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return r.this.new d(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f26219a;
            if (i10 == 0) {
                ResultKt.n(obj);
                if (!r.this.Fc().b()) {
                    s sVarFc = r.this.Fc();
                    float fUc = r.uc(r.this) / r.this.Hc();
                    this.f26219a = 1;
                    if (sVarFc.d(fUc, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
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
        public final Object invoke(r0 r0Var, Continuation<? super Unit> continuation) {
            return ((d) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: PullToRefresh.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.material3.pulltorefresh.PullToRefreshModifierNode", f = "PullToRefresh.kt", i = {}, l = {298}, m = "onPreFling-QWom1Mo", n = {}, s = {})
    static final class e extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        float f26221a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f26222b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f26224d;

        e(Continuation<? super e> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f26222b = obj;
            this.f26224d |= Integer.MIN_VALUE;
            return r.this.k5(0L, this);
        }
    }

    /* JADX INFO: compiled from: PullToRefresh.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.material3.pulltorefresh.PullToRefreshModifierNode", f = "PullToRefresh.kt", i = {0}, l = {345}, m = "onRelease", n = {"consumed"}, s = {"F$0"})
    static final class f extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        float f26225a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f26226b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f26228d;

        f(Continuation<? super f> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f26226b = obj;
            this.f26228d |= Integer.MIN_VALUE;
            return r.this.Kc(0.0f, this);
        }
    }

    /* JADX INFO: compiled from: PullToRefresh.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.pulltorefresh.PullToRefreshModifierNode$update$1", f = "PullToRefresh.kt", i = {}, l = {304, 306}, m = "invokeSuspend", n = {}, s = {})
    static final class g extends SuspendLambda implements Function2<r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f26229a;

        g(Continuation<? super g> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return r.this.new g(continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x002c, code lost:
        
            if (r5.wc(r4) == r0) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x0037, code lost:
        
            if (r5.xc(r4) == r0) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x0039, code lost:
        
            return r0;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f26229a;
            if (i10 == 0) {
                ResultKt.n(obj);
                if (r.this.Jc()) {
                    r rVar = r.this;
                    this.f26229a = 2;
                } else {
                    r rVar2 = r.this;
                    this.f26229a = 1;
                }
            } else {
                if (i10 != 1 && i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
            }
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(r0 r0Var, Continuation<? super Unit> continuation) {
            return ((g) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    public /* synthetic */ r(boolean z10, Function0 function0, boolean z11, s sVar, float f10, DefaultConstructorMarker defaultConstructorMarker) {
        this(z10, function0, z11, sVar, f10);
    }

    private final float Ac() {
        return this.f26210z.d() * 0.5f;
    }

    private final float Bc() {
        return this.f26210z.d();
    }

    private final float Ec() {
        return Ac() / Hc();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int Hc() {
        return androidx.compose.ui.node.k.z(this).a().f8(this.f26207w);
    }

    private final float Ic() {
        return this.f26209y.d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object Kc(float f10, Continuation<? super Float> continuation) {
        f fVar;
        if (continuation instanceof f) {
            fVar = (f) continuation;
            int i10 = fVar.f26228d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                fVar.f26228d = i10 - Integer.MIN_VALUE;
            } else {
                fVar = new f(continuation);
            }
        }
        Object obj = fVar.f26226b;
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = fVar.f26228d;
        if (i11 == 0) {
            ResultKt.n(obj);
            if (this.f26203s) {
                return new Float(0.0f);
            }
            if (Ac() > Hc()) {
                this.f26204t.invoke();
            }
            if (this.f26210z.d() == 0.0f || f10 < 0.0f) {
                f10 = 0.0f;
            }
            fVar.f26225a = f10;
            fVar.f26228d = 1;
            if (wc(fVar) == obj2) {
                return obj2;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f10 = fVar.f26225a;
            ResultKt.n(obj);
        }
        Lc(0.0f);
        return new Float(f10);
    }

    private final void Lc(float f10) {
        this.f26210z.A(f10);
    }

    private final void Rc(float f10) {
        this.f26209y.A(f10);
    }

    public static final float uc(r rVar) {
        return rVar.f26209y.d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object wc(Continuation<? super Unit> continuation) {
        a aVar;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i10 = aVar.f26213c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f26213c = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        }
        Object obj = aVar.f26211a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = aVar.f26213c;
        try {
            if (i11 == 0) {
                ResultKt.n(obj);
                s sVar = this.f26206v;
                aVar.f26213c = 1;
                if (sVar.c(aVar) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
            }
            Lc(0.0f);
            Rc(0.0f);
            return Unit.f107790a;
        } catch (Throwable th) {
            Lc(0.0f);
            Rc(0.0f);
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object xc(Continuation<? super Unit> continuation) {
        b bVar;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i10 = bVar.f26216c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                bVar.f26216c = i10 - Integer.MIN_VALUE;
            } else {
                bVar = new b(continuation);
            }
        }
        Object obj = bVar.f26214a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = bVar.f26216c;
        try {
            if (i11 == 0) {
                ResultKt.n(obj);
                s sVar = this.f26206v;
                bVar.f26216c = 1;
                if (sVar.e(bVar) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
            }
            if (Lb()) {
                Lc(Hc());
                Rc(Hc());
            }
            return Unit.f107790a;
        } finally {
            if (Lb()) {
                Lc(Hc());
                Rc(Hc());
            }
        }
    }

    private final float yc() {
        if (Ac() <= Hc()) {
            return Ac();
        }
        float fH = RangesKt.H(Math.abs(Ec()) - 1.0f, 0.0f, 2.0f);
        return Hc() + (Hc() * (fH - (((float) Math.pow(fH, 2)) / 4)));
    }

    private final long zc(long j10) {
        float fD;
        if (this.f26203s) {
            fD = 0.0f;
        } else {
            float fIntBitsToFloat = Float.intBitsToFloat((int) (j10 & 4294967295L)) + this.f26210z.d();
            if (fIntBitsToFloat < 0.0f) {
                fIntBitsToFloat = 0.0f;
            }
            fD = fIntBitsToFloat - this.f26210z.d();
            Lc(fIntBitsToFloat);
            Rc(yc());
        }
        return (((long) Float.floatToRawIntBits(fD)) & 4294967295L) | (Float.floatToRawIntBits(0.0f) << 32);
    }

    public final boolean Cc() {
        return this.f26205u;
    }

    @qd.l
    public final Function0<Unit> Dc() {
        return this.f26204t;
    }

    @qd.l
    public final s Fc() {
        return this.f26206v;
    }

    public final float Gc() {
        return this.f26207w;
    }

    @Override // androidx.compose.ui.g0.d
    public boolean Ib() {
        return false;
    }

    public final boolean Jc() {
        return this.f26203s;
    }

    @Override // androidx.compose.ui.input.nestedscroll.a
    public long L2(long j10, long j11, int i10) {
        if (this.f26206v.b()) {
            o0.g.f114490b.getClass();
            return o0.g.f114491c;
        }
        if (!this.f26205u) {
            o0.g.f114490b.getClass();
            return o0.g.f114491c;
        }
        androidx.compose.ui.input.nestedscroll.g.f33759b.getClass();
        if (i10 != androidx.compose.ui.input.nestedscroll.g.f33760c) {
            o0.g.f114490b.getClass();
            return o0.g.f114491c;
        }
        long jZc = zc(j11);
        kotlinx.coroutines.k.f(Bb(), null, null, new d(null), 3, null);
        return jZc;
    }

    public final void Mc(boolean z10) {
        this.f26205u = z10;
    }

    public final void Nc(@qd.l Function0<Unit> function0) {
        this.f26204t = function0;
    }

    public final void Oc(boolean z10) {
        this.f26203s = z10;
    }

    @Override // androidx.compose.ui.g0.d
    public void Pb() {
        gc(this.f26208x);
        kotlinx.coroutines.k.f(Bb(), null, null, new c(null), 3, null);
        Rc(this.f26203s ? Hc() : 0.0f);
    }

    public final void Pc(@qd.l s sVar) {
        this.f26206v = sVar;
    }

    public final void Qc(float f10) {
        this.f26207w = f10;
    }

    public final void Sc() {
        kotlinx.coroutines.k.f(Bb(), null, null, new g(null), 3, null);
    }

    @Override // androidx.compose.ui.input.nestedscroll.a
    public long ja(long j10, int i10) {
        if (this.f26206v.b()) {
            o0.g.f114490b.getClass();
            return o0.g.f114491c;
        }
        if (!this.f26205u) {
            o0.g.f114490b.getClass();
            return o0.g.f114491c;
        }
        androidx.compose.ui.input.nestedscroll.g.f33759b.getClass();
        if (i10 == androidx.compose.ui.input.nestedscroll.g.f33760c && Float.intBitsToFloat((int) (4294967295L & j10)) < 0.0f) {
            return zc(j10);
        }
        o0.g.f114490b.getClass();
        return o0.g.f114491c;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // androidx.compose.ui.input.nestedscroll.a
    @qd.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object k5(long j10, @qd.l Continuation<? super d0> continuation) {
        e eVar;
        float f10;
        if (continuation instanceof e) {
            eVar = (e) continuation;
            int i10 = eVar.f26224d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                eVar.f26224d = i10 - Integer.MIN_VALUE;
            } else {
                eVar = new e(continuation);
            }
        }
        Object objKc = eVar.f26222b;
        Object obj = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = eVar.f26224d;
        if (i11 == 0) {
            ResultKt.n(objKc);
            float fN = d0.n(j10);
            eVar.f26221a = 0.0f;
            eVar.f26224d = 1;
            objKc = Kc(fN, eVar);
            if (objKc == obj) {
                return obj;
            }
            f10 = 0.0f;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f10 = eVar.f26221a;
            ResultKt.n(objKc);
        }
        return d0.b(e0.a(f10, ((Number) objKc).floatValue()));
    }

    private r(boolean z10, Function0<Unit> function0, boolean z11, s sVar, float f10) {
        this.f26203s = z10;
        this.f26204t = function0;
        this.f26205u = z11;
        this.f26206v = sVar;
        this.f26207w = f10;
        this.f26208x = new androidx.compose.ui.input.nestedscroll.e(this, null);
        this.f26209y = a6.b(0.0f);
        this.f26210z = a6.b(0.0f);
    }
}