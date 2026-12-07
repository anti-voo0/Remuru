package androidx.compose.animation;

import androidx.compose.animation.core.a4;
import androidx.compose.animation.core.i3;
import androidx.compose.animation.core.v4;
import androidx.compose.ui.graphics.c4;
import androidx.compose.ui.graphics.d4;
import androidx.compose.ui.graphics.e4;
import androidx.compose.ui.graphics.h2;
import androidx.compose.ui.graphics.h5;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.text.m4;
import androidx.compose.ui.text.o4;
import androidx.compose.ui.text.s4;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.ULong;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import o0.g;

/* JADX INFO: compiled from: LookaheadAnimationVisualDebugHelper.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0007\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0000¢\u0006\u0004\b\u0011\u0010\u0010J\u001f\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0013H\u0000¢\u0006\u0004\b\u0015\u0010\u0016J\u0013\u0010\u0018\u001a\u00020\n*\u00020\u0017H\u0000¢\u0006\u0004\b\u0018\u0010\u0019J\u001b\u0010\u001c\u001a\u00020\n*\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u001aH\u0000¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u001f\u0010 J?\u0010'\u001a\u00020\n*\u00020\u00172\u0006\u0010!\u001a\u00020\u001a2\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u00012\n\b\u0002\u0010&\u001a\u0004\u0018\u00010%H\u0000¢\u0006\u0004\b'\u0010(J_\u0010/\u001a\u00020\n*\u00020\u00172\u0006\u0010!\u001a\u00020\u001a2\u0006\u0010)\u001a\u00020\u00062\u0006\u0010+\u001a\u00020*2\u0006\u0010-\u001a\u00020,2\u0006\u0010.\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u00012\n\b\u0002\u0010&\u001a\u0004\u0018\u00010%H\u0000¢\u0006\u0004\b/\u00100JC\u00104\u001a\u00020\n*\u00020\u00172\u0006\u00101\u001a\u00020\u001a2\u0006\u0010#\u001a\u00020\"2\u0006\u0010\u001e\u001a\u00020\u00012\u0006\u00103\u001a\u0002022\u0006\u0010&\u001a\u00020%2\u0006\u0010$\u001a\u00020\u0004H\u0000¢\u0006\u0004\b4\u00105J;\u00107\u001a\u00020\n*\u00020\u00172\u0006\u00106\u001a\u00020\u001a2\u0006\u0010#\u001a\u00020\"2\u0006\u0010\u001e\u001a\u00020\u00012\u0006\u0010&\u001a\u00020%2\u0006\u0010$\u001a\u00020\u0004H\u0000¢\u0006\u0004\b7\u00108J7\u0010>\u001a\u00020\n2\f\u0010:\u001a\b\u0012\u0004\u0012\u00020,092\u0006\u0010;\u001a\u00020,2\u0006\u0010<\u001a\u00020,2\b\b\u0002\u0010=\u001a\u00020,H\u0000¢\u0006\u0004\b>\u0010?R \u0010D\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020A0@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010CR \u0010F\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020A0@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010CR\u0016\u0010H\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010GR\"\u0010O\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bI\u0010J\u001a\u0004\bK\u0010L\"\u0004\bM\u0010NR\"\u0010R\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010J\u001a\u0004\bP\u0010L\"\u0004\bQ\u0010NR\"\u0010U\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010J\u001a\u0004\bS\u0010L\"\u0004\bT\u0010NR\u0017\u0010Z\u001a\u00020V8\u0006¢\u0006\f\n\u0004\b\u0018\u0010W\u001a\u0004\bX\u0010YR\u0017\u0010\\\u001a\u00020V8\u0006¢\u0006\f\n\u0004\b'\u0010W\u001a\u0004\b[\u0010YR#\u0010c\u001a\b\u0012\u0004\u0012\u00020\u001a0]8\u0006¢\u0006\u0012\n\u0004\b^\u0010_\u0012\u0004\bb\u0010\u0003\u001a\u0004\b`\u0010a¨\u0006d"}, d2 = {"Landroidx/compose/animation/g1;", "", "<init>", "()V", "", "distanceTraveled", "Lo0/g;", "o", "(F)J", "diamondWidth", "", "e", "(F)V", "Lkotlinx/coroutines/r0;", "coroutineScope", "w", "(Lkotlinx/coroutines/r0;)V", "x", "offsetInSharedTransitionScope", "Landroidx/compose/ui/unit/v;", "sizeOfSharedTransitionScope", "B", "(JJ)V", "Landroidx/compose/ui/graphics/drawscope/c;", "g", "(Landroidx/compose/ui/graphics/drawscope/c;)V", "Landroidx/compose/ui/graphics/h2;", "overlayColor", "m", "(Landroidx/compose/ui/graphics/drawscope/c;J)V", "key", "f", "(Ljava/lang/Object;)J", "animationColor", "", "isShowKeyLabelEnabled", "strokeWidth", "Landroidx/compose/ui/text/o4;", "textMeasurer", "h", "(Landroidx/compose/ui/graphics/drawscope/c;JZFLjava/lang/Object;Landroidx/compose/ui/text/o4;)V", "targetOffset", "Lo0/n;", "targetSize", "Lo0/j;", "currentRect", "center", "j", "(Landroidx/compose/ui/graphics/drawscope/c;JJJLo0/j;JZFLjava/lang/Object;Landroidx/compose/ui/text/o4;)V", "multipleMatchesColor", "", "numMatches", "l", "(Landroidx/compose/ui/graphics/drawscope/c;JZLjava/lang/Object;ILandroidx/compose/ui/text/o4;F)V", "unmatchedColor", "n", "(Landroidx/compose/ui/graphics/drawscope/c;JZLjava/lang/Object;Landroidx/compose/ui/text/o4;F)V", "Landroidx/compose/animation/core/z0;", "spec", "current", "target", "initialVelocity", "c", "(Landroidx/compose/animation/core/z0;Lo0/j;Lo0/j;Lo0/j;)V", "Landroidx/compose/animation/core/c;", "Landroidx/compose/animation/core/r;", "a", "Landroidx/compose/animation/core/c;", "reverseProgress", "b", "restartProgress", "Z", "isProgressAnimationRunning", "d", "J", "u", "()J", "z", "(J)V", "sharedTransitionScopeOffset", "v", "A", "sharedTransitionScopeSize", "s", "y", "debugOffset", "Landroidx/compose/ui/graphics/d4;", "Landroidx/compose/ui/graphics/d4;", "t", "()Landroidx/compose/ui/graphics/d4;", "debugPath", "p", "centerPath", "", "i", "Ljava/util/List;", "q", "()Ljava/util/List;", "r", "colors", "animation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nLookaheadAnimationVisualDebugHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LookaheadAnimationVisualDebugHelper.kt\nandroidx/compose/animation/LookaheadAnimationVisualDebugHelper\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n+ 5 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 6 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 7 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 8 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 9 Size.kt\nandroidx/compose/ui/geometry/Size\n*L\n1#1,598:1\n54#2:599\n59#2:601\n54#2:610\n59#2:612\n54#2:784\n59#2:786\n85#3:600\n90#3:602\n60#3:606\n70#3:609\n85#3:611\n90#3:613\n53#3,3:615\n60#3:619\n70#3:622\n60#3:632\n70#3:635\n60#3:641\n70#3:644\n60#3:656\n70#3:659\n60#3:668\n70#3:671\n60#3:681\n70#3:684\n60#3:690\n70#3:693\n60#3:705\n70#3:708\n53#3,3:717\n60#3:721\n70#3:724\n53#3,3:730\n53#3,3:737\n60#3:745\n70#3:749\n60#3:763\n70#3:766\n53#3,3:769\n53#3,3:773\n53#3,3:781\n85#3:785\n90#3:787\n53#3,3:789\n53#3,3:793\n53#3,3:797\n53#3,3:801\n60#3:805\n70#3:808\n60#3:810\n70#3:813\n60#3:816\n70#3:819\n60#3:821\n70#3:824\n53#3,3:827\n233#4:603\n120#4,7:624\n120#4,3:637\n120#4,7:645\n124#4,3:652\n120#4,7:660\n120#4,7:673\n120#4,3:686\n120#4,7:694\n124#4,3:701\n120#4,7:709\n120#4,3:726\n124#4,3:733\n202#4,4:740\n206#4:747\n207#4,3:750\n249#4,9:753\n259#4,4:776\n122#5:604\n65#6:605\n69#6:608\n65#6:618\n69#6:621\n65#6:631\n69#6:634\n65#6:655\n69#6:658\n65#6:667\n69#6:670\n65#6:680\n69#6:683\n65#6:704\n69#6:707\n65#6:720\n69#6:723\n65#6:804\n69#6:807\n65#6:809\n69#6:812\n150#6:814\n65#6:815\n69#6:818\n65#6:820\n69#6:823\n150#6:825\n22#7:607\n22#7:620\n22#7:623\n22#7:633\n22#7:636\n22#7:642\n22#7:657\n22#7:669\n22#7:672\n22#7:682\n22#7:685\n22#7:691\n22#7:706\n22#7:722\n22#7:725\n22#7:746\n22#7:764\n22#7:767\n22#7:806\n22#7:811\n22#7:817\n22#7:822\n30#8:614\n30#8:716\n30#8:729\n30#8:736\n30#8:768\n30#8:772\n30#8:780\n30#8:788\n30#8:792\n30#8:796\n30#8:800\n30#8:826\n57#9:640\n61#9:643\n57#9:689\n61#9:692\n57#9:744\n61#9:748\n57#9:762\n61#9:765\n*S KotlinDebug\n*F\n+ 1 LookaheadAnimationVisualDebugHelper.kt\nandroidx/compose/animation/LookaheadAnimationVisualDebugHelper\n*L\n152#1:599\n152#1:601\n177#1:610\n178#1:612\n451#1:784\n452#1:786\n152#1:600\n152#1:602\n173#1:606\n173#1:609\n177#1:611\n178#1:613\n241#1:615,3\n272#1:619\n273#1:622\n284#1:632\n285#1:635\n287#1:641\n287#1:644\n302#1:656\n302#1:659\n312#1:668\n313#1:671\n320#1:681\n321#1:684\n323#1:690\n323#1:693\n338#1:705\n338#1:708\n354#1:717,3\n357#1:721\n358#1:724\n360#1:730,3\n403#1:737,3\n417#1:745\n417#1:749\n418#1:763\n419#1:766\n425#1:769,3\n426#1:773,3\n446#1:781,3\n451#1:785\n452#1:787\n454#1:789,3\n457#1:793,3\n460#1:797,3\n462#1:801,3\n492#1:805\n492#1:808\n493#1:810\n493#1:813\n519#1:816\n519#1:819\n521#1:821\n521#1:824\n482#1:827,3\n167#1:603\n271#1:624,7\n283#1:637,3\n287#1:645,7\n283#1:652,3\n302#1:660,7\n311#1:673,7\n319#1:686,3\n323#1:694,7\n319#1:701,3\n338#1:709,7\n356#1:726,3\n356#1:733,3\n417#1:740,4\n417#1:747\n417#1:750,3\n417#1:753,9\n417#1:776,4\n171#1:604\n173#1:605\n173#1:608\n272#1:618\n273#1:621\n284#1:631\n285#1:634\n302#1:655\n302#1:658\n312#1:667\n313#1:670\n320#1:680\n321#1:683\n338#1:704\n338#1:707\n357#1:720\n358#1:723\n492#1:804\n492#1:807\n493#1:809\n493#1:812\n494#1:814\n519#1:815\n519#1:818\n521#1:820\n521#1:823\n524#1:825\n173#1:607\n272#1:620\n273#1:623\n284#1:633\n285#1:636\n287#1:642\n302#1:657\n312#1:669\n313#1:672\n320#1:682\n321#1:685\n323#1:691\n338#1:706\n357#1:722\n358#1:725\n417#1:746\n418#1:764\n419#1:767\n492#1:806\n493#1:811\n519#1:817\n521#1:822\n241#1:614\n354#1:716\n360#1:729\n403#1:736\n425#1:768\n426#1:772\n446#1:780\n454#1:788\n457#1:792\n460#1:796\n462#1:800\n482#1:826\n287#1:640\n287#1:643\n323#1:689\n323#1:692\n417#1:744\n417#1:748\n418#1:762\n419#1:765\n*E\n"})
public final class g1 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f7160j = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final androidx.compose.animation.core.c<Float, androidx.compose.animation.core.r> f7161a = androidx.compose.animation.core.d.b(0.0f, 0.0f, 2, null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final androidx.compose.animation.core.c<Float, androidx.compose.animation.core.r> f7162b = androidx.compose.animation.core.d.b(0.0f, 0.0f, 2, null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f7163c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f7164d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f7165e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f7166f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private final d4 f7167g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private final d4 f7168h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private final List<androidx.compose.ui.graphics.h2> f7169i;

    /* JADX INFO: compiled from: LookaheadAnimationVisualDebugHelper.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.animation.LookaheadAnimationVisualDebugHelper$onAttach$1", f = "LookaheadAnimationVisualDebugHelper.kt", i = {}, l = {101, 102}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f7170a;

        a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return g1.this.new a(continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0063, code lost:
        
            if (androidx.compose.animation.core.c.i(r4, r5, r6, null, null, r13, 12, null) == r0) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f7170a;
            if (i10 == 0) {
                ResultKt.n(obj);
                androidx.compose.animation.core.c cVar = g1.this.f7161a;
                Float f10 = new Float(0.0f);
                this.f7170a = 1;
                if (cVar.C(f10, this) != coroutineSingletons) {
                }
                return coroutineSingletons;
            }
            if (i10 != 1) {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
                return Unit.f107790a;
            }
            ResultKt.n(obj);
            androidx.compose.animation.core.c cVar2 = g1.this.f7161a;
            Float f11 = new Float(1.0f);
            androidx.compose.animation.core.h1 h1VarG = androidx.compose.animation.core.o.g(androidx.compose.animation.core.o.t(500, 0, androidx.compose.animation.core.v0.e(), 2, null), androidx.compose.animation.core.g2.Reverse, 0L, 4, null);
            this.f7170a = 2;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: LookaheadAnimationVisualDebugHelper.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.animation.LookaheadAnimationVisualDebugHelper$onAttach$2", f = "LookaheadAnimationVisualDebugHelper.kt", i = {}, l = {org.objectweb.asm.w.f117640a2, org.objectweb.asm.w.f117645b2}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class b extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f7172a;

        b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return g1.this.new b(continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0063, code lost:
        
            if (androidx.compose.animation.core.c.i(r4, r5, r6, null, null, r13, 12, null) == r0) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f7172a;
            if (i10 == 0) {
                ResultKt.n(obj);
                androidx.compose.animation.core.c cVar = g1.this.f7162b;
                Float f10 = new Float(0.0f);
                this.f7172a = 1;
                if (cVar.C(f10, this) != coroutineSingletons) {
                }
                return coroutineSingletons;
            }
            if (i10 != 1) {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
                return Unit.f107790a;
            }
            ResultKt.n(obj);
            androidx.compose.animation.core.c cVar2 = g1.this.f7162b;
            Float f11 = new Float(1.0f);
            androidx.compose.animation.core.h1 h1VarG = androidx.compose.animation.core.o.g(androidx.compose.animation.core.o.t(1000, 0, androidx.compose.animation.core.v0.e(), 2, null), androidx.compose.animation.core.g2.Restart, 0L, 4, null);
            this.f7172a = 2;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((b) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: LookaheadAnimationVisualDebugHelper.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.animation.LookaheadAnimationVisualDebugHelper$onDetach$1", f = "LookaheadAnimationVisualDebugHelper.kt", i = {}, l = {132, 135}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class c extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f7174a;

        c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return g1.this.new c(continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x003a, code lost:
        
            if (r5.D(r4) == r0) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f7174a;
            if (i10 == 0) {
                ResultKt.n(obj);
                androidx.compose.animation.core.c cVar = g1.this.f7161a;
                this.f7174a = 1;
                if (cVar.D(this) != coroutineSingletons) {
                }
                return coroutineSingletons;
            }
            if (i10 != 1) {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
                return Unit.f107790a;
            }
            ResultKt.n(obj);
            androidx.compose.animation.core.c cVar2 = g1.this.f7162b;
            this.f7174a = 2;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((c) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    public g1() {
        g.a aVar = o0.g.f114490b;
        aVar.getClass();
        this.f7164d = o0.g.f114491c;
        androidx.compose.ui.unit.v.f37266b.getClass();
        this.f7165e = androidx.compose.ui.unit.v.f37267c;
        aVar.getClass();
        this.f7166f = o0.g.f114491c;
        this.f7167g = androidx.compose.ui.graphics.c1.a();
        this.f7168h = androidx.compose.ui.graphics.c1.a();
        this.f7169i = CollectionsKt.Q(androidx.compose.ui.graphics.h2.n(androidx.compose.ui.graphics.j2.d(4293542709L)), androidx.compose.ui.graphics.h2.n(androidx.compose.ui.graphics.j2.d(4294086695L)), androidx.compose.ui.graphics.h2.n(androidx.compose.ui.graphics.j2.d(4291905755L)), androidx.compose.ui.graphics.h2.n(androidx.compose.ui.graphics.j2.d(4282549748L)), androidx.compose.ui.graphics.h2.n(androidx.compose.ui.graphics.j2.d(4282038458L)));
    }

    public static void d(g1 g1Var, androidx.compose.animation.core.z0 z0Var, o0.j jVar, o0.j jVar2, o0.j jVar3, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            jVar3 = o0.k.b((((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L), 0.0f);
        }
        g1Var.c(z0Var, jVar, jVar2, jVar3);
    }

    private final void e(float f10) {
        this.f7168h.rewind();
        d4 d4Var = this.f7168h;
        float f11 = -f10;
        d4Var.E(0.0f, f11);
        d4Var.I(f10, 0.0f);
        d4Var.I(0.0f, f10);
        d4Var.I(f11, 0.0f);
        d4Var.close();
    }

    private final long o(float f10) {
        long j10 = this.f7165e;
        float f11 = (int) (j10 >> 32);
        float f12 = (int) (j10 & 4294967295L);
        if (f10 <= f11) {
            return (((long) Float.floatToRawIntBits(f10)) << 32) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L);
        }
        if (f10 <= f11 + f12) {
            return (((long) Float.floatToRawIntBits(f11)) << 32) | (((long) Float.floatToRawIntBits(f10 - f11)) & 4294967295L);
        }
        float f13 = 2;
        float f14 = f11 * f13;
        float f15 = f14 + f12;
        if (f10 <= f15) {
            return (((long) Float.floatToRawIntBits(f12)) & 4294967295L) | (Float.floatToRawIntBits(f15 - f10) << 32);
        }
        return (((long) Float.floatToRawIntBits(((f12 * f13) + f14) - f10)) & 4294967295L) | (Float.floatToRawIntBits(0.0f) << 32);
    }

    public static /* synthetic */ void r() {
    }

    public final void A(long j10) {
        this.f7165e = j10;
    }

    public final void B(long j10, long j11) {
        this.f7164d = j10;
        this.f7165e = j11;
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x002c, code lost:
    
        if (r2 == androidx.compose.animation.core.a0.f6399e) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(@qd.l androidx.compose.animation.core.z0<o0.j> z0Var, @qd.l o0.j jVar, @qd.l o0.j jVar2, @qd.l o0.j jVar3) {
        long j10;
        long j11;
        this.f7167g.rewind();
        long j12 = 4294967295L;
        if (!(z0Var instanceof a4) && !(z0Var instanceof androidx.compose.animation.core.m2)) {
            if (z0Var instanceof androidx.compose.animation.core.y) {
                int iK = ((androidx.compose.animation.core.y) z0Var).k();
                androidx.compose.animation.core.a0.f6396b.getClass();
            }
            i3 i3VarE = androidx.compose.animation.core.k.e(z0Var, v4.S(o0.j.f114495e), jVar, jVar2, jVar3);
            long jE = i3VarE.e();
            o0.j jVar4 = (o0.j) i3VarE.g(0L);
            int i10 = 0;
            while (true) {
                long jO = ((o0.j) i3VarE.g(jE - ((long) ((i10 / 399) * jE)))).o();
                if (i10 == 0) {
                    j10 = -9223372034707292160L;
                    this.f7167g.E(Float.intBitsToFloat((int) (jO >> 32)), Float.intBitsToFloat((int) (jO & j12)));
                    j11 = j12;
                } else {
                    j10 = -9223372034707292160L;
                    j11 = j12;
                    this.f7167g.I(Float.intBitsToFloat((int) (jO >> 32)), Float.intBitsToFloat((int) (jO & j11)));
                }
                if (i10 == 400) {
                    this.f7167g.m(jVar4.o() ^ j10);
                    this.f7166f = o0.g.v(jVar2.o(), jVar4.o());
                    return;
                } else {
                    i10++;
                    j12 = j11;
                }
            }
        }
        this.f7167g.E(Float.intBitsToFloat((int) (jVar.o() >> 32)), Float.intBitsToFloat((int) (jVar.o() & 4294967295L)));
        this.f7167g.I(Float.intBitsToFloat((int) (jVar2.o() >> 32)), Float.intBitsToFloat((int) (jVar2.o() & 4294967295L)));
        this.f7167g.m(jVar.o() ^ (-9223372034707292160L));
        this.f7166f = o0.g.v(jVar2.o(), jVar.o());
    }

    public final long f(@qd.l Object obj) {
        if (h1.f7191b.f(obj)) {
            Object objP = h1.f7191b.p(obj);
            Intrinsics.m(objP);
            return ((androidx.compose.ui.graphics.h2) objP).M();
        }
        if (h1.f7190a >= this.f7169i.size()) {
            h1.f7190a = 0;
        }
        long jM = this.f7169i.get(h1.f7190a).M();
        h1.f7190a++;
        h1.f7191b.q0(obj, androidx.compose.ui.graphics.h2.n(jM));
        return jM;
    }

    public final void g(@qd.l androidx.compose.ui.graphics.drawscope.c cVar) {
        long j10 = this.f7165e;
        androidx.compose.ui.graphics.x1 x1VarL = x1.a.l(androidx.compose.ui.graphics.x1.f33459c, CollectionsKt.Q(androidx.compose.ui.graphics.h2.n(androidx.compose.ui.graphics.j2.d(4293542709L)), androidx.compose.ui.graphics.h2.n(androidx.compose.ui.graphics.j2.d(4282549748L)), androidx.compose.ui.graphics.h2.n(androidx.compose.ui.graphics.j2.d(4281641043L)), androidx.compose.ui.graphics.h2.n(androidx.compose.ui.graphics.j2.d(4294687748L)), androidx.compose.ui.graphics.h2.n(androidx.compose.ui.graphics.j2.d(4293542709L))), o(this.f7162b.v().floatValue() * ((((int) (j10 & 4294967295L)) * 2) + (((int) (j10 >> 32)) * 2))), 2000.0f, 0, 8, null);
        androidx.compose.ui.graphics.z1 z1VarG = cVar.j5().g();
        androidx.compose.ui.graphics.t0 t0Var = new androidx.compose.ui.graphics.t0();
        x1VarL.a(cVar.e(), t0Var, 1.0f);
        c4.f32229b.getClass();
        t0Var.q(c4.f32231d);
        t0Var.setStrokeWidth(cVar.va(4) + (this.f7161a.v().floatValue() * cVar.va(8)));
        z1VarG.I();
        z1VarG.c(-Float.intBitsToFloat((int) (this.f7164d >> 32)), -Float.intBitsToFloat((int) (this.f7164d & 4294967295L)));
        long j11 = this.f7165e;
        z1VarG.t(0.0f, 0.0f, (int) (j11 >> 32), (int) (j11 & 4294967295L), t0Var);
        z1VarG.x();
    }

    public final void h(@qd.l androidx.compose.ui.graphics.drawscope.c cVar, long j10, boolean z10, float f10, @qd.l Object obj, @qd.m o4 o4Var) {
        long jD;
        float f11 = f10 * 2.0f;
        h2.a aVar = androidx.compose.ui.graphics.h2.f32494b;
        aVar.getClass();
        if (ULong.o(j10, androidx.compose.ui.graphics.h2.f32507o)) {
            aVar.getClass();
            androidx.compose.ui.graphics.drawscope.f.e5(cVar, androidx.compose.ui.graphics.h2.f32499g, 0L, 0L, 0.0f, new androidx.compose.ui.graphics.drawscope.n(f11, 0.0f, 0, 0, null, 30, null), null, 0, org.objectweb.asm.w.W1, null);
            jD = androidx.compose.ui.graphics.j2.d(4288323750L);
        } else {
            jD = j10;
        }
        androidx.compose.ui.graphics.drawscope.f.e5(cVar, jD, 0L, 0L, 0.0f, new androidx.compose.ui.graphics.drawscope.n(f10, 0.0f, 0, 0, null, 30, null), null, 0, org.objectweb.asm.w.W1, null);
        if (!z10 || o4Var == null) {
            return;
        }
        String string = obj.toString();
        long jM = androidx.compose.ui.unit.b0.m(18);
        aVar.getClass();
        s4.i(cVar, o4.b(o4Var, string, new androidx.compose.ui.text.v4(jD, jM, (androidx.compose.ui.text.font.v0) null, (androidx.compose.ui.text.font.q0) null, (androidx.compose.ui.text.font.r0) null, (androidx.compose.ui.text.font.y) null, (String) null, 0L, (androidx.compose.ui.text.style.a) null, (androidx.compose.ui.text.style.u) null, (a1.e) null, androidx.compose.ui.graphics.h2.w(androidx.compose.ui.graphics.h2.f32499g, 0.6f, 0.0f, 0.0f, 0.0f, 14, null), (androidx.compose.ui.text.style.n) null, (h5) null, (androidx.compose.ui.graphics.drawscope.i) null, 0, 0, 0L, (androidx.compose.ui.text.style.w) null, (androidx.compose.ui.text.b1) null, (androidx.compose.ui.text.style.j) null, 0, 0, (androidx.compose.ui.text.style.y) null, 16775164, (DefaultConstructorMarker) null), 0, false, 0, 0L, null, null, null, false, 1020, null), 0L, (((long) Float.floatToRawIntBits(10.0f)) << 32) | (((long) Float.floatToRawIntBits(10.0f)) & 4294967295L), 0.0f, null, null, null, 0, 250, null);
    }

    public final void j(@qd.l androidx.compose.ui.graphics.drawscope.c cVar, long j10, long j11, long j12, @qd.l o0.j jVar, long j13, boolean z10, float f10, @qd.l Object obj, @qd.m o4 o4Var) throws Throwable {
        float f11;
        float f12;
        float fIntBitsToFloat;
        float fIntBitsToFloat2;
        Object obj2;
        long jF;
        androidx.compose.ui.graphics.h2.f32494b.getClass();
        if (ULong.o(j10, androidx.compose.ui.graphics.h2.f32506n)) {
            return;
        }
        float f13 = f10 * 2.0f;
        if (ULong.o(j10, androidx.compose.ui.graphics.h2.f32507o)) {
            androidx.compose.ui.graphics.drawscope.f.e5(cVar, androidx.compose.ui.graphics.h2.f32499g, 0L, 0L, 0.0f, new androidx.compose.ui.graphics.drawscope.n(f13, 0.0f, 0, 0, null, 30, null), null, 0, org.objectweb.asm.w.W1, null);
            int i10 = (int) (j11 >> 32);
            float fIntBitsToFloat3 = Float.intBitsToFloat(i10) - Float.intBitsToFloat((int) (jVar.E() >> 32));
            int i11 = (int) (j11 & 4294967295L);
            float fIntBitsToFloat4 = Float.intBitsToFloat(i11) - Float.intBitsToFloat((int) (jVar.E() & 4294967295L));
            cVar.j5().j().c(fIntBitsToFloat3, fIntBitsToFloat4);
            try {
                f11 = fIntBitsToFloat4;
                f12 = 0.5f;
                try {
                    androidx.compose.ui.graphics.drawscope.f.e5(cVar, androidx.compose.ui.graphics.h2.f32499g, 0L, j12, 0.0f, new androidx.compose.ui.graphics.drawscope.n(f13, 0.0f, 0, 0, null, 30, null), null, 0, org.objectweb.asm.w.S1, null);
                    cVar.j5().j().c(-fIntBitsToFloat3, -f11);
                    fIntBitsToFloat = (Float.intBitsToFloat(i10) - Float.intBitsToFloat((int) (jVar.E() >> 32))) - Float.intBitsToFloat((int) (this.f7166f >> 32));
                    fIntBitsToFloat2 = (Float.intBitsToFloat(i11) - Float.intBitsToFloat((int) (jVar.E() & 4294967295L))) - Float.intBitsToFloat((int) (this.f7166f & 4294967295L));
                    cVar.j5().j().c(fIntBitsToFloat, fIntBitsToFloat2);
                    try {
                        cVar.j5().j().c(Float.intBitsToFloat((int) (j12 >> 32)) * 0.5f, Float.intBitsToFloat((int) (j12 & 4294967295L)) * 0.5f);
                        try {
                            androidx.compose.ui.graphics.drawscope.f.m2(cVar, this.f7167g, androidx.compose.ui.graphics.h2.f32499g, 0.0f, new androidx.compose.ui.graphics.drawscope.n(f13, 0.0f, 0, 0, e4.a.d(e4.f32445a, new float[]{20.0f, 10.0f}, 0.0f, 2, null), 14, null), null, 0, 52, null);
                            cVar.j5().j().c(-fIntBitsToFloat, -fIntBitsToFloat2);
                            e(3.5f * f10);
                            float fIntBitsToFloat5 = Float.intBitsToFloat((int) (j13 >> 32));
                            float fIntBitsToFloat6 = Float.intBitsToFloat((int) (j13 & 4294967295L));
                            cVar.j5().j().c(fIntBitsToFloat5, fIntBitsToFloat6);
                            try {
                                androidx.compose.ui.graphics.drawscope.f.m2(cVar, this.f7168h, androidx.compose.ui.graphics.h2.f32499g, 0.0f, null, null, 0, 60, null);
                                cVar.j5().j().c(-fIntBitsToFloat5, -fIntBitsToFloat6);
                                obj2 = obj;
                                jF = f(obj2);
                            } finally {
                            }
                        } finally {
                        }
                    } finally {
                    }
                } catch (Throwable th) {
                    th = th;
                    cVar.j5().j().c(-fIntBitsToFloat3, -f11);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                f11 = fIntBitsToFloat4;
            }
        } else {
            jF = j10;
            f12 = 0.5f;
            obj2 = obj;
        }
        androidx.compose.ui.graphics.drawscope.f.e5(cVar, jF, 0L, 0L, 0.0f, new androidx.compose.ui.graphics.drawscope.n(f10, 0.0f, 0, 0, null, 30, null), null, 0, org.objectweb.asm.w.W1, null);
        int i12 = (int) (j11 >> 32);
        fIntBitsToFloat = Float.intBitsToFloat(i12) - Float.intBitsToFloat((int) (jVar.E() >> 32));
        int i13 = (int) (j11 & 4294967295L);
        fIntBitsToFloat2 = Float.intBitsToFloat(i13) - Float.intBitsToFloat((int) (jVar.E() & 4294967295L));
        cVar.j5().j().c(fIntBitsToFloat, fIntBitsToFloat2);
        try {
            androidx.compose.ui.graphics.drawscope.f.e5(cVar, jF, 0L, j12, 0.0f, new androidx.compose.ui.graphics.drawscope.n(f10, 0.0f, 0, 0, null, 30, null), null, 0, org.objectweb.asm.w.S1, null);
            cVar.j5().j().c(-fIntBitsToFloat, -fIntBitsToFloat2);
            fIntBitsToFloat = (Float.intBitsToFloat(i12) - Float.intBitsToFloat((int) (jVar.E() >> 32))) - Float.intBitsToFloat((int) (this.f7166f >> 32));
            fIntBitsToFloat2 = (Float.intBitsToFloat(i13) - Float.intBitsToFloat((int) (jVar.E() & 4294967295L))) - Float.intBitsToFloat((int) (this.f7166f & 4294967295L));
            cVar.j5().j().c(fIntBitsToFloat, fIntBitsToFloat2);
            try {
                cVar.j5().j().c(Float.intBitsToFloat((int) (j12 >> 32)) * f12, Float.intBitsToFloat((int) (j12 & 4294967295L)) * f12);
                try {
                    long j14 = jF;
                    androidx.compose.ui.graphics.drawscope.f.m2(cVar, this.f7167g, j14, 0.0f, new androidx.compose.ui.graphics.drawscope.n(f10, 0.0f, 0, 0, e4.a.d(e4.f32445a, new float[]{20.0f, 10.0f}, 0.0f, 2, null), 14, null), null, 0, 52, null);
                    cVar.j5().j().c(-fIntBitsToFloat, -fIntBitsToFloat2);
                    e(3 * f10);
                    cVar.j5().j().c(Float.intBitsToFloat((int) (j13 >> 32)), Float.intBitsToFloat((int) (j13 & 4294967295L)));
                    try {
                        androidx.compose.ui.graphics.drawscope.f.m2(cVar, this.f7168h, j14, 0.0f, null, null, 0, 60, null);
                        if (!z10 || o4Var == null) {
                            return;
                        }
                        m4 m4VarB = o4.b(o4Var, obj2.toString(), new androidx.compose.ui.text.v4(j14, androidx.compose.ui.unit.b0.m(18), (androidx.compose.ui.text.font.v0) null, (androidx.compose.ui.text.font.q0) null, (androidx.compose.ui.text.font.r0) null, (androidx.compose.ui.text.font.y) null, (String) null, 0L, (androidx.compose.ui.text.style.a) null, (androidx.compose.ui.text.style.u) null, (a1.e) null, androidx.compose.ui.graphics.h2.w(androidx.compose.ui.graphics.h2.f32499g, 0.6f, 0.0f, 0.0f, 0.0f, 14, null), (androidx.compose.ui.text.style.n) null, (h5) null, (androidx.compose.ui.graphics.drawscope.i) null, 0, 0, 0L, (androidx.compose.ui.text.style.w) null, (androidx.compose.ui.text.b1) null, (androidx.compose.ui.text.style.j) null, 0, 0, (androidx.compose.ui.text.style.y) null, 16775164, (DefaultConstructorMarker) null), 0, false, 0, 0L, null, null, null, false, 1020, null);
                        s4.i(cVar, m4VarB, 0L, (((long) Float.floatToRawIntBits(10.0f)) << 32) | (((long) Float.floatToRawIntBits(10.0f)) & 4294967295L), 0.0f, null, null, null, 0, 250, null);
                        cVar.j5().j().c(Float.intBitsToFloat(i12) - Float.intBitsToFloat((int) (jVar.E() >> 32)), Float.intBitsToFloat(i13) - Float.intBitsToFloat((int) (jVar.E() & 4294967295L)));
                        try {
                            s4.i(cVar, m4VarB, 0L, (((long) Float.floatToRawIntBits(10.0f)) << 32) | (((long) Float.floatToRawIntBits(10.0f)) & 4294967295L), 0.0f, null, null, null, 0, 250, null);
                        } finally {
                        }
                    } finally {
                    }
                } finally {
                }
            } finally {
            }
        } finally {
        }
    }

    public final void l(@qd.l androidx.compose.ui.graphics.drawscope.c cVar, long j10, boolean z10, @qd.l Object obj, int i10, @qd.l o4 o4Var, float f10) {
        String str;
        h2.a aVar = androidx.compose.ui.graphics.h2.f32494b;
        aVar.getClass();
        androidx.compose.ui.graphics.drawscope.f.e5(cVar, androidx.compose.ui.graphics.h2.f32499g, 0L, 0L, 0.0f, new androidx.compose.ui.graphics.drawscope.n(f10 * 2.0f, 0.0f, 0, 0, null, 30, null), null, 0, org.objectweb.asm.w.W1, null);
        androidx.compose.ui.graphics.drawscope.f.e5(cVar, j10, 0L, 0L, 0.0f, new androidx.compose.ui.graphics.drawscope.n(f10, 0.0f, 0, 0, null, 30, null), null, 0, org.objectweb.asm.w.W1, null);
        if (z10) {
            switch (i10) {
                case 2:
                    str = "2️⃣";
                    break;
                case 3:
                    str = "3️⃣";
                    break;
                case 4:
                    str = "4️⃣";
                    break;
                case 5:
                    str = "5️⃣";
                    break;
                case 6:
                    str = "6️⃣";
                    break;
                case 7:
                    str = "7️⃣";
                    break;
                case 8:
                    str = "8️⃣";
                    break;
                case 9:
                    str = "9️⃣";
                    break;
                default:
                    str = "> 9️⃣";
                    break;
            }
            aVar.getClass();
            long j11 = androidx.compose.ui.graphics.h2.f32499g;
            long jM = androidx.compose.ui.unit.b0.m(22);
            long jW = androidx.compose.ui.graphics.h2.w(j10, 0.8f, 0.0f, 0.0f, 0.0f, 14, null);
            androidx.compose.ui.text.font.v0.f36556b.getClass();
            s4.i(cVar, o4.b(o4Var, obj + ": " + str + " matches", new androidx.compose.ui.text.v4(j11, jM, androidx.compose.ui.text.font.v0.f36573s, (androidx.compose.ui.text.font.q0) null, (androidx.compose.ui.text.font.r0) null, (androidx.compose.ui.text.font.y) null, (String) null, 0L, (androidx.compose.ui.text.style.a) null, (androidx.compose.ui.text.style.u) null, (a1.e) null, jW, (androidx.compose.ui.text.style.n) null, (h5) null, (androidx.compose.ui.graphics.drawscope.i) null, 0, 0, 0L, (androidx.compose.ui.text.style.w) null, (androidx.compose.ui.text.b1) null, (androidx.compose.ui.text.style.j) null, 0, 0, (androidx.compose.ui.text.style.y) null, 16775160, (DefaultConstructorMarker) null), 0, false, 0, 0L, null, null, null, false, 1020, null), 0L, (((long) Float.floatToRawIntBits(10.0f)) << 32) | (((long) Float.floatToRawIntBits(10.0f)) & 4294967295L), 0.0f, null, null, null, 0, 250, null);
        }
    }

    public final void m(@qd.l androidx.compose.ui.graphics.drawscope.c cVar, long j10) {
        androidx.compose.ui.graphics.drawscope.f.e5(cVar, j10, 0L, 0L, 0.0f, null, null, 0, 126, null);
    }

    public final void n(@qd.l androidx.compose.ui.graphics.drawscope.c cVar, long j10, boolean z10, @qd.l Object obj, @qd.l o4 o4Var, float f10) {
        androidx.compose.ui.graphics.h2.f32494b.getClass();
        androidx.compose.ui.graphics.drawscope.f.e5(cVar, androidx.compose.ui.graphics.h2.f32499g, 0L, 0L, 0.0f, new androidx.compose.ui.graphics.drawscope.n(f10 * 2.0f, 0.0f, 0, 0, null, 30, null), null, 0, org.objectweb.asm.w.W1, null);
        androidx.compose.ui.graphics.drawscope.f.e5(cVar, j10, 0L, 0L, 0.0f, new androidx.compose.ui.graphics.drawscope.n(f10, 0.0f, 0, 0, null, 30, null), null, 0, org.objectweb.asm.w.W1, null);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (cVar.e() >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (cVar.e() & 4294967295L));
        androidx.compose.ui.graphics.g2.f32486b.getClass();
        int i10 = androidx.compose.ui.graphics.g2.f32488d;
        androidx.compose.ui.graphics.drawscope.d dVarJ5 = cVar.j5();
        long jE = dVarJ5.e();
        dVarJ5.g().I();
        try {
            dVarJ5.j().b(0.0f, 0.0f, fIntBitsToFloat, fIntBitsToFloat2, i10);
            float fIntBitsToFloat3 = Float.intBitsToFloat((int) (cVar.e() >> 32));
            float fIntBitsToFloat4 = Float.intBitsToFloat((int) (cVar.e() & 4294967295L));
            float f11 = -fIntBitsToFloat4;
            while (f11 < fIntBitsToFloat3) {
                androidx.compose.ui.graphics.drawscope.f.Y2(cVar, androidx.compose.ui.graphics.h2.w(j10, 0.3f, 0.0f, 0.0f, 0.0f, 14, null), (((long) Float.floatToRawIntBits(f11)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat4)) & 4294967295L), (((long) Float.floatToRawIntBits(f11 + fIntBitsToFloat4)) << 32) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L), f10, 0, null, 0.0f, null, 0, 496, null);
                f11 = (4 * f10) + f11;
            }
            if (z10) {
                androidx.compose.ui.graphics.h2.f32494b.getClass();
                long j11 = androidx.compose.ui.graphics.h2.f32499g;
                long jM = androidx.compose.ui.unit.b0.m(22);
                long jW = androidx.compose.ui.graphics.h2.w(j10, 0.8f, 0.0f, 0.0f, 0.0f, 14, null);
                androidx.compose.ui.text.font.v0.f36556b.getClass();
                s4.i(cVar, o4.b(o4Var, obj + ": 0️⃣ matches", new androidx.compose.ui.text.v4(j11, jM, androidx.compose.ui.text.font.v0.f36573s, (androidx.compose.ui.text.font.q0) null, (androidx.compose.ui.text.font.r0) null, (androidx.compose.ui.text.font.y) null, (String) null, 0L, (androidx.compose.ui.text.style.a) null, (androidx.compose.ui.text.style.u) null, (a1.e) null, jW, (androidx.compose.ui.text.style.n) null, (h5) null, (androidx.compose.ui.graphics.drawscope.i) null, 0, 0, 0L, (androidx.compose.ui.text.style.w) null, (androidx.compose.ui.text.b1) null, (androidx.compose.ui.text.style.j) null, 0, 0, (androidx.compose.ui.text.style.y) null, 16775160, (DefaultConstructorMarker) null), 0, false, 0, 0L, null, null, null, false, 1020, null), 0L, (((long) Float.floatToRawIntBits(10.0f)) << 32) | (((long) Float.floatToRawIntBits(10.0f)) & 4294967295L), 0.0f, null, null, null, 0, 250, null);
            }
        } finally {
            f1.a(dVarJ5, jE);
        }
    }

    @qd.l
    public final d4 p() {
        return this.f7168h;
    }

    @qd.l
    public final List<androidx.compose.ui.graphics.h2> q() {
        return this.f7169i;
    }

    public final long s() {
        return this.f7166f;
    }

    @qd.l
    public final d4 t() {
        return this.f7167g;
    }

    public final long u() {
        return this.f7164d;
    }

    public final long v() {
        return this.f7165e;
    }

    public final void w(@qd.l kotlinx.coroutines.r0 r0Var) {
        if (this.f7163c) {
            return;
        }
        this.f7163c = true;
        kotlinx.coroutines.k.f(r0Var, null, null, new a(null), 3, null);
        kotlinx.coroutines.k.f(r0Var, null, null, new b(null), 3, null);
    }

    public final void x(@qd.l kotlinx.coroutines.r0 r0Var) {
        if (this.f7163c) {
            this.f7163c = false;
            kotlinx.coroutines.k.f(r0Var, null, null, new c(null), 3, null);
        }
    }

    public final void y(long j10) {
        this.f7166f = j10;
    }

    public final void z(long j10) {
        this.f7164d = j10;
    }
}