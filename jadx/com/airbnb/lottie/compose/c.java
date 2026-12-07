package com.airbnb.lottie.compose;

import androidx.compose.animation.core.g1;
import androidx.compose.foundation.a5;
import androidx.compose.runtime.a9;
import androidx.compose.runtime.b4;
import androidx.compose.runtime.d9;
import androidx.compose.runtime.e5;
import androidx.compose.runtime.t8;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.m2;
import kotlinx.coroutines.o2;
import kotlinx.coroutines.r0;
import kotlinx.coroutines.y2;

/* JADX INFO: compiled from: LottieAnimatable.kt */
/* JADX INFO: loaded from: classes3.dex */
@a9
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b<\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0082@ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u0010\u001a\u00020\r*\u00020\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J5\u0010\u0018\u001a\u00020\u00132\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0006H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0019Jo\u0010$\u001a\u00020\u00132\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\r2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001e\u001a\u00020\r2\u0006\u0010\u001f\u001a\u00020\u00062\u0006\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\u0006H\u0096@ø\u0001\u0000¢\u0006\u0004\b$\u0010%R+\u0010-\u001a\u00020\u00062\u0006\u0010&\u001a\u00020\u00068V@RX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R+\u0010\u0016\u001a\u00020\u00042\u0006\u0010&\u001a\u00020\u00048V@RX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b.\u0010(\u001a\u0004\b/\u00100\"\u0004\b1\u00102R+\u0010\u0005\u001a\u00020\u00042\u0006\u0010&\u001a\u00020\u00048V@RX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b3\u0010(\u001a\u0004\b4\u00100\"\u0004\b5\u00102R+\u0010\u001a\u001a\u00020\u00062\u0006\u0010&\u001a\u00020\u00068V@RX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b6\u0010(\u001a\u0004\b7\u0010*\"\u0004\b8\u0010,R/\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\b\u0010&\u001a\u0004\u0018\u00010\u001c8V@RX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b9\u0010(\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R+\u0010\u001b\u001a\u00020\r2\u0006\u0010&\u001a\u00020\r8V@RX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b>\u0010(\u001a\u0004\b?\u0010@\"\u0004\bA\u0010\u0015R+\u0010#\u001a\u00020\u00062\u0006\u0010&\u001a\u00020\u00068V@RX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\bB\u0010(\u001a\u0004\bC\u0010*\"\u0004\bD\u0010,R\u001b\u0010H\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bE\u0010F\u001a\u0004\bG\u0010@R/\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010&\u001a\u0004\u0018\u00010\u000e8V@RX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\bI\u0010(\u001a\u0004\bI\u0010J\"\u0004\bK\u0010LR+\u0010P\u001a\u00020\r2\u0006\u0010&\u001a\u00020\r8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\bM\u0010(\u001a\u0004\bN\u0010@\"\u0004\bO\u0010\u0015R+\u0010\u0012\u001a\u00020\r2\u0006\u0010&\u001a\u00020\r8V@RX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\bC\u0010(\u001a\u0004\b9\u0010@\"\u0004\bQ\u0010\u0015R+\u0010V\u001a\u00020\t2\u0006\u0010&\u001a\u00020\t8V@RX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b)\u0010(\u001a\u0004\bR\u0010S\"\u0004\bT\u0010UR\u001b\u0010Y\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bW\u0010F\u001a\u0004\bX\u0010@R\u001b\u0010\\\u001a\u00020\u00068VX\u0096\u0084\u0002¢\u0006\f\n\u0004\bZ\u0010F\u001a\u0004\b[\u0010*R\u0014\u0010`\u001a\u00020]8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b^\u0010_R\u0014\u0010c\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\ba\u0010b\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006d"}, d2 = {"Lcom/airbnb/lottie/compose/c;", "Lcom/airbnb/lottie/compose/b;", "<init>", "()V", "", "iterations", "", "f0", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "frameNanos", "j0", "(IJ)Z", "", "Lcom/airbnb/lottie/k;", "composition", "k0", "(FLcom/airbnb/lottie/k;)F", "progress", "", "z0", "(F)V", "iteration", "resetLastFrameNanos", "S", "(Lcom/airbnb/lottie/k;FIZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "reverseOnRepeat", "speed", "Lcom/airbnb/lottie/compose/h;", "clipSpec", "initialProgress", "continueFromPreviousAnimate", "Lcom/airbnb/lottie/compose/g;", "cancellationBehavior", "ignoreSystemAnimationsDisabled", "useCompositionFrameRate", "G", "(Lcom/airbnb/lottie/k;IIZFLcom/airbnb/lottie/compose/h;FZLcom/airbnb/lottie/compose/g;ZZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "<set-?>", "a", "Landroidx/compose/runtime/e5;", "l", "()Z", "t0", "(Z)V", "isPlaying", "b", "R", "()I", "n0", "(I)V", "c", "x", "o0", "d", "N", "w0", "e", "T", "()Lcom/airbnb/lottie/compose/h;", "l0", "(Lcom/airbnb/lottie/compose/h;)V", "f", "y", "()F", "x0", "g", "k", "y0", "h", "Landroidx/compose/runtime/d9;", "h0", "frameSpeed", "i", "()Lcom/airbnb/lottie/k;", "m0", "(Lcom/airbnb/lottie/k;)V", "j", "i0", "v0", "progressRaw", "u0", "r", "()J", "s0", "(J)V", "lastFrameNanos", "m", "g0", "endProgress", "n", "p", "isAtEnd", "Landroidx/compose/foundation/a5;", "o", "Landroidx/compose/foundation/a5;", "mutex", "getValue", "()Ljava/lang/Float;", "value", "lottie-compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLottieAnimatable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LottieAnimatable.kt\ncom/airbnb/lottie/compose/LottieAnimatableImpl\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,359:1\n76#2:360\n102#2,2:361\n76#2:363\n102#2,2:364\n76#2:366\n102#2,2:367\n76#2:369\n102#2,2:370\n76#2:372\n102#2,2:373\n76#2:375\n102#2,2:376\n76#2:378\n102#2,2:379\n76#2:381\n76#2:382\n102#2,2:383\n76#2:385\n102#2,2:386\n76#2:388\n102#2,2:389\n76#2:391\n102#2,2:392\n76#2:394\n76#2:395\n*S KotlinDebug\n*F\n+ 1 LottieAnimatable.kt\ncom/airbnb/lottie/compose/LottieAnimatableImpl\n*L\n157#1:360\n157#1:361,2\n163#1:363\n163#1:364,2\n166#1:366\n166#1:367,2\n169#1:369\n169#1:370,2\n172#1:372\n172#1:373,2\n175#1:375\n175#1:376,2\n178#1:378\n178#1:379,2\n184#1:381\n188#1:382\n188#1:383,2\n191#1:385\n191#1:386,2\n193#1:388\n193#1:389,2\n196#1:391\n196#1:392,2\n199#1:394\n208#1:395\n*E\n"})
final class c implements com.airbnb.lottie.compose.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final e5 f70009a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final e5 f70010b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final e5 f70011c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final e5 f70012d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final e5 f70013e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final e5 f70014f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private final e5 f70015g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private final d9 f70016h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private final e5 f70017i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.l
    private final e5 f70018j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.l
    private final e5 f70019k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.l
    private final e5 f70020l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @qd.l
    private final d9 f70021m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @qd.l
    private final d9 f70022n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @qd.l
    private final a5 f70023o;

    /* JADX INFO: compiled from: LottieAnimatable.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.airbnb.lottie.compose.LottieAnimatableImpl$animate$2", f = "LottieAnimatable.kt", i = {}, l = {269}, m = "invokeSuspend", n = {}, s = {})
    static final class a extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f70024a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f70026c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f70027d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ boolean f70028e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ float f70029f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ h f70030g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ com.airbnb.lottie.k f70031h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ float f70032i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ boolean f70033j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ boolean f70034k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ com.airbnb.lottie.compose.g f70035l;

        /* JADX INFO: renamed from: com.airbnb.lottie.compose.c$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: LottieAnimatable.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {1, 8, 0})
        @DebugMetadata(c = "com.airbnb.lottie.compose.LottieAnimatableImpl$animate$2$1", f = "LottieAnimatable.kt", i = {}, l = {277}, m = "invokeSuspend", n = {}, s = {})
        static final class C0707a extends SuspendLambda implements Function2<r0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f70036a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ com.airbnb.lottie.compose.g f70037b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ m2 f70038c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ int f70039d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ int f70040e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ c f70041f;

            /* JADX INFO: renamed from: com.airbnb.lottie.compose.c$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: LottieAnimatable.kt */
            @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
            public /* synthetic */ class C0708a {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public static final /* synthetic */ int[] f70042a;

                static {
                    int[] iArr = new int[com.airbnb.lottie.compose.g.values().length];
                    try {
                        iArr[com.airbnb.lottie.compose.g.OnIterationFinish.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    f70042a = iArr;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0707a(com.airbnb.lottie.compose.g gVar, m2 m2Var, int i10, int i11, c cVar, Continuation<? super C0707a> continuation) {
                super(2, continuation);
                this.f70037b = gVar;
                this.f70038c = m2Var;
                this.f70039d = i10;
                this.f70040e = i11;
                this.f70041f = cVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @qd.l
            public final Continuation<Unit> create(@qd.m Object obj, @qd.l Continuation<?> continuation) {
                return new C0707a(this.f70037b, this.f70038c, this.f70039d, this.f70040e, this.f70041f, continuation);
            }

            /* JADX WARN: Removed duplicated region for block: B:11:0x0024  */
            /* JADX WARN: Removed duplicated region for block: B:15:0x0032 A[ADDED_TO_REGION, REMOVE] */
            /* JADX WARN: Removed duplicated region for block: B:18:0x003e A[RETURN] */
            /* JADX WARN: Removed duplicated region for block: B:21:0x0047  */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x003c -> B:19:0x003f). Please report as a decompilation issue!!! */
            /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
                	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @qd.m
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final java.lang.Object invokeSuspend(@qd.l java.lang.Object r4) {
                /*
                    r3 = this;
                    kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                    int r1 = r3.f70036a
                    r2 = 1
                    if (r1 == 0) goto L15
                    if (r1 != r2) goto Ld
                    kotlin.ResultKt.n(r4)
                    goto L3f
                Ld:
                    java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r4.<init>(r0)
                    throw r4
                L15:
                    kotlin.ResultKt.n(r4)
                L18:
                    com.airbnb.lottie.compose.g r4 = r3.f70037b
                    int[] r1 = com.airbnb.lottie.compose.c.a.C0707a.C0708a.f70042a
                    int r4 = r4.ordinal()
                    r4 = r1[r4]
                    if (r4 != r2) goto L32
                    kotlinx.coroutines.m2 r4 = r3.f70038c
                    boolean r4 = r4.isActive()
                    if (r4 == 0) goto L2f
                    int r4 = r3.f70039d
                    goto L34
                L2f:
                    int r4 = r3.f70040e
                    goto L34
                L32:
                    int r4 = r3.f70039d
                L34:
                    com.airbnb.lottie.compose.c r1 = r3.f70041f
                    r3.f70036a = r2
                    java.lang.Object r4 = com.airbnb.lottie.compose.c.c(r1, r4, r3)
                    if (r4 != r0) goto L3f
                    return r0
                L3f:
                    java.lang.Boolean r4 = (java.lang.Boolean) r4
                    boolean r4 = r4.booleanValue()
                    if (r4 != 0) goto L18
                    kotlin.Unit r4 = kotlin.Unit.f107790a
                    return r4
                */
                throw new UnsupportedOperationException("Method not decompiled: com.airbnb.lottie.compose.c.a.C0707a.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            @Override // kotlin.jvm.functions.Function2
            @qd.m
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(@qd.l r0 r0Var, @qd.m Continuation<? super Unit> continuation) {
                return ((C0707a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        /* JADX INFO: compiled from: LottieAnimatable.kt */
        @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
        public /* synthetic */ class b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f70043a;

            static {
                int[] iArr = new int[com.airbnb.lottie.compose.g.values().length];
                try {
                    iArr[com.airbnb.lottie.compose.g.OnIterationFinish.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[com.airbnb.lottie.compose.g.Immediately.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f70043a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(int i10, int i11, boolean z10, float f10, h hVar, com.airbnb.lottie.k kVar, float f11, boolean z11, boolean z12, com.airbnb.lottie.compose.g gVar, Continuation<? super a> continuation) {
            super(1, continuation);
            this.f70026c = i10;
            this.f70027d = i11;
            this.f70028e = z10;
            this.f70029f = f10;
            this.f70030g = hVar;
            this.f70031h = kVar;
            this.f70032i = f11;
            this.f70033j = z11;
            this.f70034k = z12;
            this.f70035l = gVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.l
        public final Continuation<Unit> create(@qd.l Continuation<?> continuation) {
            return c.this.new a(this.f70026c, this.f70027d, this.f70028e, this.f70029f, this.f70030g, this.f70031h, this.f70032i, this.f70033j, this.f70034k, this.f70035l, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            CoroutineContext coroutineContext;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f70024a;
            try {
                if (i10 == 0) {
                    ResultKt.n(obj);
                    c.this.n0(this.f70026c);
                    c.this.o0(this.f70027d);
                    c.this.w0(this.f70028e);
                    c.this.x0(this.f70029f);
                    c.this.l0(this.f70030g);
                    c.this.m0(this.f70031h);
                    c.this.z0(this.f70032i);
                    c.this.y0(this.f70033j);
                    if (!this.f70034k) {
                        c.this.s0(Long.MIN_VALUE);
                    }
                    if (this.f70031h == null) {
                        c.this.t0(false);
                        return Unit.f107790a;
                    }
                    if (Float.isInfinite(this.f70029f)) {
                        c cVar = c.this;
                        cVar.z0(cVar.g0());
                        c.this.t0(false);
                        c.this.n0(this.f70027d);
                        return Unit.f107790a;
                    }
                    c.this.t0(true);
                    int i11 = b.f70043a[this.f70035l.ordinal()];
                    if (i11 == 1) {
                        coroutineContext = y2.f110855b;
                    } else {
                        if (i11 != 2) {
                            throw new NoWhenBranchMatchedException();
                        }
                        coroutineContext = EmptyCoroutineContext.f108033a;
                    }
                    C0707a c0707a = new C0707a(this.f70035l, o2.A(getContext()), this.f70027d, this.f70026c, c.this, null);
                    this.f70024a = 1;
                    if (kotlinx.coroutines.i.h(coroutineContext, c0707a, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.n(obj);
                }
                o2.y(getContext());
                c.this.t0(false);
                return Unit.f107790a;
            } catch (Throwable th) {
                c.this.t0(false);
                throw th;
            }
        }

        @Override // kotlin.jvm.functions.Function1
        @qd.m
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(@qd.m Continuation<? super Unit> continuation) {
            return ((a) create(continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: LottieAnimatable.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "frameNanos", "", "d", "(J)Ljava/lang/Boolean;"}, k = 3, mv = {1, 8, 0})
    static final class b extends Lambda implements Function1<Long, Boolean> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f70045c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(int i10) {
            super(1);
            this.f70045c = i10;
        }

        @qd.l
        public final Boolean d(long j10) {
            return Boolean.valueOf(c.this.j0(this.f70045c, j10));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Boolean invoke(Long l10) {
            return d(l10.longValue());
        }
    }

    /* JADX INFO: renamed from: com.airbnb.lottie.compose.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: LottieAnimatable.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "frameNanos", "", "d", "(J)Ljava/lang/Boolean;"}, k = 3, mv = {1, 8, 0})
    static final class C0709c extends Lambda implements Function1<Long, Boolean> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f70047c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0709c(int i10) {
            super(1);
            this.f70047c = i10;
        }

        @qd.l
        public final Boolean d(long j10) {
            return Boolean.valueOf(c.this.j0(this.f70047c, j10));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Boolean invoke(Long l10) {
            return d(l10.longValue());
        }
    }

    /* JADX INFO: compiled from: LottieAnimatable.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0007\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "d", "()Ljava/lang/Float;"}, k = 3, mv = {1, 8, 0})
    static final class d extends Lambda implements Function0<Float> {
        d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @qd.l
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final Float invoke() {
            com.airbnb.lottie.k kVarI = c.this.i();
            float fA = 0.0f;
            if (kVarI != null) {
                if (c.this.y() < 0.0f) {
                    h hVarT = c.this.T();
                    if (hVarT != null) {
                        fA = hVarT.b(kVarI);
                    }
                } else {
                    h hVarT2 = c.this.T();
                    fA = hVarT2 != null ? hVarT2.a(kVarI) : 1.0f;
                }
            }
            return Float.valueOf(fA);
        }
    }

    /* JADX INFO: compiled from: LottieAnimatable.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0007\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "d", "()Ljava/lang/Float;"}, k = 3, mv = {1, 8, 0})
    static final class e extends Lambda implements Function0<Float> {
        e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @qd.l
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final Float invoke() {
            return Float.valueOf((c.this.N() && c.this.R() % 2 == 0) ? -c.this.y() : c.this.y());
        }
    }

    /* JADX INFO: compiled from: LottieAnimatable.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "d", "()Ljava/lang/Boolean;"}, k = 3, mv = {1, 8, 0})
    static final class f extends Lambda implements Function0<Boolean> {
        f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @qd.l
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke() {
            return Boolean.valueOf(c.this.R() == c.this.x() && c.this.e() == c.this.g0());
        }
    }

    /* JADX INFO: compiled from: LottieAnimatable.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.airbnb.lottie.compose.LottieAnimatableImpl$snapTo$2", f = "LottieAnimatable.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class g extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f70051a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ com.airbnb.lottie.k f70053c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ float f70054d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ int f70055e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ boolean f70056f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(com.airbnb.lottie.k kVar, float f10, int i10, boolean z10, Continuation<? super g> continuation) {
            super(1, continuation);
            this.f70053c = kVar;
            this.f70054d = f10;
            this.f70055e = i10;
            this.f70056f = z10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.l
        public final Continuation<Unit> create(@qd.l Continuation<?> continuation) {
            return c.this.new g(this.f70053c, this.f70054d, this.f70055e, this.f70056f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.f70051a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(obj);
            c.this.m0(this.f70053c);
            c.this.z0(this.f70054d);
            c.this.n0(this.f70055e);
            c.this.t0(false);
            if (this.f70056f) {
                c.this.s0(Long.MIN_VALUE);
            }
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function1
        @qd.m
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(@qd.m Continuation<? super Unit> continuation) {
            return ((g) create(continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    public c() {
        Boolean bool = Boolean.FALSE;
        this.f70009a = t8.l(bool, null, 2, null);
        this.f70010b = t8.l(1, null, 2, null);
        this.f70011c = t8.l(1, null, 2, null);
        this.f70012d = t8.l(bool, null, 2, null);
        this.f70013e = t8.l(null, null, 2, null);
        this.f70014f = t8.l(Float.valueOf(1.0f), null, 2, null);
        this.f70015g = t8.l(bool, null, 2, null);
        this.f70016h = t8.e(new e());
        this.f70017i = t8.l(null, null, 2, null);
        Float fValueOf = Float.valueOf(0.0f);
        this.f70018j = t8.l(fValueOf, null, 2, null);
        this.f70019k = t8.l(fValueOf, null, 2, null);
        this.f70020l = t8.l(Long.MIN_VALUE, null, 2, null);
        this.f70021m = t8.e(new d());
        this.f70022n = t8.e(new f());
        this.f70023o = new a5();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object f0(int i10, Continuation<? super Boolean> continuation) {
        return i10 == Integer.MAX_VALUE ? g1.c(new b(i10), continuation) : b4.f(new C0709c(i10), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final float g0() {
        return ((Number) this.f70021m.getValue()).floatValue();
    }

    private final float h0() {
        return ((Number) this.f70016h.getValue()).floatValue();
    }

    private final float i0() {
        return ((Number) this.f70018j.getValue()).floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean j0(int i10, long j10) {
        com.airbnb.lottie.k kVarI = i();
        if (kVarI == null) {
            return true;
        }
        long jR = r() == Long.MIN_VALUE ? 0L : j10 - r();
        s0(j10);
        h hVarT = T();
        float fB = hVarT != null ? hVarT.b(kVarI) : 0.0f;
        h hVarT2 = T();
        float fA = hVarT2 != null ? hVarT2.a(kVarI) : 1.0f;
        float fD = ((jR / ((long) 1000000)) / kVarI.d()) * h0();
        float fI0 = h0() < 0.0f ? fB - (i0() + fD) : (i0() + fD) - fA;
        if (fI0 < 0.0f) {
            z0(RangesKt.H(i0(), fB, fA) + fD);
            return true;
        }
        float f10 = fA - fB;
        int i11 = (int) (fI0 / f10);
        int i12 = i11 + 1;
        if (R() + i12 > i10) {
            z0(g0());
            n0(i10);
            return false;
        }
        n0(R() + i12);
        float f11 = fI0 - (i11 * f10);
        z0(h0() < 0.0f ? fA - f11 : fB + f11);
        return true;
    }

    private final float k0(float f10, com.airbnb.lottie.k kVar) {
        if (kVar == null) {
            return f10;
        }
        return f10 - (f10 % (1 / kVar.i()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l0(h hVar) {
        this.f70013e.setValue(hVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m0(com.airbnb.lottie.k kVar) {
        this.f70017i.setValue(kVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n0(int i10) {
        this.f70010b.setValue(Integer.valueOf(i10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o0(int i10) {
        this.f70011c.setValue(Integer.valueOf(i10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void s0(long j10) {
        this.f70020l.setValue(Long.valueOf(j10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void t0(boolean z10) {
        this.f70009a.setValue(Boolean.valueOf(z10));
    }

    private void u0(float f10) {
        this.f70019k.setValue(Float.valueOf(f10));
    }

    private final void v0(float f10) {
        this.f70018j.setValue(Float.valueOf(f10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void w0(boolean z10) {
        this.f70012d.setValue(Boolean.valueOf(z10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void x0(float f10) {
        this.f70014f.setValue(Float.valueOf(f10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void y0(boolean z10) {
        this.f70015g.setValue(Boolean.valueOf(z10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void z0(float f10) {
        v0(f10);
        if (k()) {
            f10 = k0(f10, i());
        }
        u0(f10);
    }

    @Override // com.airbnb.lottie.compose.b
    @qd.m
    public Object G(@qd.m com.airbnb.lottie.k kVar, int i10, int i11, boolean z10, float f10, @qd.m h hVar, float f11, boolean z11, @qd.l com.airbnb.lottie.compose.g gVar, boolean z12, boolean z13, @qd.l Continuation<? super Unit> continuation) {
        Object objE = a5.e(this.f70023o, null, new a(i10, i11, z10, f10, hVar, kVar, f11, z13, z11, gVar, null), continuation, 1, null);
        return objE == CoroutineSingletons.COROUTINE_SUSPENDED ? objE : Unit.f107790a;
    }

    @Override // com.airbnb.lottie.compose.f
    public boolean N() {
        return ((Boolean) this.f70012d.getValue()).booleanValue();
    }

    @Override // com.airbnb.lottie.compose.f
    public int R() {
        return ((Number) this.f70010b.getValue()).intValue();
    }

    @Override // com.airbnb.lottie.compose.b
    @qd.m
    public Object S(@qd.m com.airbnb.lottie.k kVar, float f10, int i10, boolean z10, @qd.l Continuation<? super Unit> continuation) {
        Object objE = a5.e(this.f70023o, null, new g(kVar, f10, i10, z10, null), continuation, 1, null);
        return objE == CoroutineSingletons.COROUTINE_SUSPENDED ? objE : Unit.f107790a;
    }

    @Override // com.airbnb.lottie.compose.f
    @qd.m
    public h T() {
        return (h) this.f70013e.getValue();
    }

    @Override // com.airbnb.lottie.compose.f
    public float e() {
        return ((Number) this.f70019k.getValue()).floatValue();
    }

    @Override // com.airbnb.lottie.compose.f
    @qd.m
    public com.airbnb.lottie.k i() {
        return (com.airbnb.lottie.k) this.f70017i.getValue();
    }

    @Override // com.airbnb.lottie.compose.f
    public boolean k() {
        return ((Boolean) this.f70015g.getValue()).booleanValue();
    }

    @Override // com.airbnb.lottie.compose.f
    public boolean l() {
        return ((Boolean) this.f70009a.getValue()).booleanValue();
    }

    @Override // com.airbnb.lottie.compose.f
    public boolean p() {
        return ((Boolean) this.f70022n.getValue()).booleanValue();
    }

    @Override // com.airbnb.lottie.compose.f
    public long r() {
        return ((Number) this.f70020l.getValue()).longValue();
    }

    @Override // com.airbnb.lottie.compose.f
    public int x() {
        return ((Number) this.f70011c.getValue()).intValue();
    }

    @Override // com.airbnb.lottie.compose.f
    public float y() {
        return ((Number) this.f70014f.getValue()).floatValue();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // androidx.compose.runtime.d9
    @qd.l
    public Float getValue() {
        return Float.valueOf(e());
    }
}