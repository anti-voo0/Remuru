package androidx.compose.foundation.gestures;

import androidx.compose.foundation.gestures.n0;
import androidx.compose.ui.g0;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.CharsKt;

/* JADX INFO: compiled from: ContentInViewNode.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0001TB9\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u000e\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\r¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001a\u001a\u00020\u00192\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0011\u0010\u001c\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001f\u0010 J'\u0010$\u001a\u00020\t*\u00020\u000e2\b\b\u0002\u0010\"\u001a\u00020!2\b\b\u0002\u0010#\u001a\u00020\u0014H\u0002¢\u0006\u0004\b$\u0010%J'\u0010(\u001a\u00020'2\u0006\u0010\u001e\u001a\u00020\u000e2\u0006\u0010&\u001a\u00020!2\u0006\u0010#\u001a\u00020\u0014H\u0002¢\u0006\u0004\b(\u0010)J\u001c\u0010,\u001a\u00020+*\u00020!2\u0006\u0010*\u001a\u00020!H\u0082\u0002¢\u0006\u0004\b,\u0010-J\u001c\u0010/\u001a\u00020+*\u00020.2\u0006\u0010*\u001a\u00020.H\u0082\u0002¢\u0006\u0004\b/\u0010-J\u0017\u00101\u001a\u00020\u000e2\u0006\u00100\u001a\u00020\u000eH\u0016¢\u0006\u0004\b1\u0010 J \u00102\u001a\u00020\u00162\u000e\u00100\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\rH\u0096@¢\u0006\u0004\b2\u00103J\u0017\u00104\u001a\u00020\u00162\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b4\u0010\u0018J'\u00105\u001a\u00020\u00162\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b5\u00106R\u0016\u0010\u0006\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\u0016\u0010\n\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u0018\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u001e\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\u001a\u0010D\u001a\u00020\t8\u0016X\u0096D¢\u0006\f\n\u0004\bA\u0010<\u001a\u0004\bB\u0010CR\u0014\u0010H\u001a\u00020E8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010GR\u0016\u0010I\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u0010<R$\u0010O\u001a\u00020!2\u0006\u0010J\u001a\u00020!8\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\bK\u0010L\u001a\u0004\bM\u0010NR\u0016\u0010Q\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010<R\u0014\u0010S\u001a\u00020!8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bR\u0010N¨\u0006U"}, d2 = {"Landroidx/compose/foundation/gestures/n0;", "Landroidx/compose/ui/g0$d;", "Landroidx/compose/foundation/relocation/i;", "Landroidx/compose/ui/node/h;", "Landroidx/compose/ui/node/e1;", "Landroidx/compose/foundation/gestures/u3;", "orientation", "Landroidx/compose/foundation/gestures/g5;", "scrollingLogic", "", "reverseDirection", "Landroidx/compose/foundation/gestures/k0;", "bringIntoViewSpec", "Lkotlin/Function0;", "Lo0/j;", "getFocusedRect", "<init>", "(Landroidx/compose/foundation/gestures/u3;Landroidx/compose/foundation/gestures/g5;ZLandroidx/compose/foundation/gestures/k0;Lkotlin/jvm/functions/Function0;)V", "Bc", "()Landroidx/compose/foundation/gestures/k0;", "Landroidx/compose/ui/unit/r;", "viewportAdjustmentForReverseScroll", "", "yc", "(J)V", "", "pc", "(Landroidx/compose/foundation/gestures/k0;J)F", "tc", "()Lo0/j;", "childBounds", "sc", "(Lo0/j;)Lo0/j;", "Landroidx/compose/ui/unit/v;", "size", "containerOffset", "wc", "(Lo0/j;JJ)Z", "containerSize", "Lo0/g;", "Ac", "(Lo0/j;JJ)J", "other", "", "qc", "(JJ)I", "Lo0/n;", "rc", "localRect", "B8", "wa", "(Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "w", "Cc", "(Landroidx/compose/foundation/gestures/u3;ZLandroidx/compose/foundation/gestures/k0;)V", "p", "Landroidx/compose/foundation/gestures/u3;", "q", "Landroidx/compose/foundation/gestures/g5;", "r", "Z", "s", "Landroidx/compose/foundation/gestures/k0;", "t", "Lkotlin/jvm/functions/Function0;", "u", "Ib", "()Z", "shouldAutoInvalidate", "Landroidx/compose/foundation/gestures/j0;", "v", "Landroidx/compose/foundation/gestures/j0;", "bringIntoViewRequests", "trackingFocusedChild", "value", "x", "J", "uc", "()J", "viewportSize", "y", "isAnimationRunning", "vc", "viewportSizeOrZero", "a", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nContentInViewNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ContentInViewNode.kt\nandroidx/compose/foundation/gestures/ContentInViewNode\n+ 2 ContentInViewNode.kt\nandroidx/compose/foundation/gestures/ContentInViewNodeKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n+ 4 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n+ 5 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 6 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 7 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n+ 8 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 9 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 10 BringIntoViewRequestPriorityQueue.kt\nandroidx/compose/foundation/gestures/BringIntoViewRequestPriorityQueue\n+ 11 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n+ 12 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 13 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n*L\n1#1,499:1\n498#2:500\n51#3,4:501\n51#3,4:524\n351#4,11:505\n59#5:516\n54#5:520\n54#5:565\n59#5:567\n90#6:517\n80#6:519\n85#6:521\n80#6:523\n70#6:529\n60#6:532\n60#6:546\n70#6:549\n70#6:552\n53#6,3:555\n60#6:559\n53#6,3:562\n85#6:566\n90#6:568\n60#6:570\n70#6:573\n32#7:518\n32#7:522\n61#8:528\n57#8:531\n61#8:551\n57#8:558\n57#8:569\n61#8:572\n23#9:530\n23#9:533\n23#9:547\n23#9:550\n23#9:553\n23#9:560\n23#9:571\n23#9:574\n108#10:534\n109#10:543\n448#11,8:535\n150#12:544\n65#12:545\n69#12:548\n30#13:554\n30#13:561\n*S KotlinDebug\n*F\n+ 1 ContentInViewNode.kt\nandroidx/compose/foundation/gestures/ContentInViewNode\n*L\n111#1:500\n116#1:501,4\n200#1:524,4\n132#1:505,11\n159#1:516\n161#1:520\n452#1:565\n453#1:567\n159#1:517\n159#1:519\n161#1:521\n161#1:523\n345#1:529\n351#1:532\n405#1:546\n406#1:549\n433#1:552\n426#1:555,3\n443#1:559\n437#1:562,3\n452#1:566\n453#1:568\n458#1:570\n459#1:573\n159#1:518\n161#1:522\n345#1:528\n351#1:531\n433#1:551\n443#1:558\n458#1:569\n459#1:572\n345#1:530\n351#1:533\n405#1:547\n406#1:550\n433#1:553\n443#1:560\n458#1:571\n459#1:574\n359#1:534\n359#1:543\n359#1:535,8\n387#1:544\n405#1:545\n406#1:548\n426#1:554\n437#1:561\n*E\n"})
public final class n0 extends g0.d implements androidx.compose.foundation.relocation.i, androidx.compose.ui.node.h, androidx.compose.ui.node.e1 {

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final int f8875z = 8;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @qd.l
    private u3 f8876p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @qd.l
    private final g5 f8877q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f8878r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @qd.m
    private k0 f8879s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @qd.l
    private Function0<o0.j> f8880t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final boolean f8881u;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f8883w;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f8885y;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @qd.l
    private final j0 f8882v = new j0();

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private long f8884x = q0.f8979d;

    /* JADX INFO: compiled from: ContentInViewNode.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\b\u0001\u0018\u00002\u00020\u0001B%\u0012\u000e\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u001f\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0011\u001a\u0004\b\r\u0010\u0012¨\u0006\u0013"}, d2 = {"Landroidx/compose/foundation/gestures/n0$a;", "", "Lkotlin/Function0;", "Lo0/j;", "currentBounds", "Lkotlinx/coroutines/n;", "", "continuation", "<init>", "(Lkotlin/jvm/functions/Function0;Lkotlinx/coroutines/n;)V", "", "toString", "()Ljava/lang/String;", "a", "Lkotlin/jvm/functions/Function0;", "b", "()Lkotlin/jvm/functions/Function0;", "Lkotlinx/coroutines/n;", "()Lkotlinx/coroutines/n;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @androidx.compose.runtime.internal.y0(parameters = 0)
    @SourceDebugExtension({"SMAP\nContentInViewNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ContentInViewNode.kt\nandroidx/compose/foundation/gestures/ContentInViewNode$Request\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,499:1\n1#2:500\n*E\n"})
    public static final class a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final int f8886c = 8;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final Function0<o0.j> f8887a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        private final kotlinx.coroutines.n<Unit> f8888b;

        /* JADX WARN: Multi-variable type inference failed */
        public a(@qd.l Function0<o0.j> function0, @qd.l kotlinx.coroutines.n<? super Unit> nVar) {
            this.f8887a = function0;
            this.f8888b = nVar;
        }

        @qd.l
        public final kotlinx.coroutines.n<Unit> a() {
            return this.f8888b;
        }

        @qd.l
        public final Function0<o0.j> b() {
            return this.f8887a;
        }

        @qd.l
        public String toString() {
            String strA;
            kotlinx.coroutines.q0 q0Var = (kotlinx.coroutines.q0) this.f8888b.getContext().e(kotlinx.coroutines.q0.f110559c);
            String strK0 = q0Var != null ? q0Var.K0() : null;
            StringBuilder sb2 = new StringBuilder("Request@");
            int iHashCode = hashCode();
            CharsKt.a(16);
            String string = Integer.toString(iHashCode, 16);
            Intrinsics.o(string, "toString(...)");
            sb2.append(string);
            if (strK0 == null || (strA = android.support.v4.media.d.a("[", strK0, "](")) == null) {
                strA = "(";
            }
            sb2.append(strA);
            sb2.append("currentBounds()=");
            sb2.append(this.f8887a.invoke());
            sb2.append(", continuation=");
            sb2.append(this.f8888b);
            sb2.append(')');
            return sb2.toString();
        }
    }

    /* JADX INFO: compiled from: ContentInViewNode.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f8889a;

        static {
            int[] iArr = new int[u3.values().length];
            try {
                iArr[u3.Vertical.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[u3.Horizontal.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f8889a = iArr;
        }
    }

    /* JADX INFO: compiled from: ContentInViewNode.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.gestures.ContentInViewNode$launchAnimation$2", f = "ContentInViewNode.kt", i = {}, l = {212}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class c extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f8890a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f8891b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ m6 f8893d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ k0 f8894e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ long f8895f;

        /* JADX INFO: compiled from: ContentInViewNode.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/foundation/gestures/m3;", "", "<anonymous>", "(Landroidx/compose/foundation/gestures/m3;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "androidx.compose.foundation.gestures.ContentInViewNode$launchAnimation$2$1", f = "ContentInViewNode.kt", i = {}, l = {219}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        @SourceDebugExtension({"SMAP\nContentInViewNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ContentInViewNode.kt\nandroidx/compose/foundation/gestures/ContentInViewNode$launchAnimation$2$1\n+ 2 BringIntoViewRequestPriorityQueue.kt\nandroidx/compose/foundation/gestures/BringIntoViewRequestPriorityQueue\n+ 3 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n*L\n1#1,499:1\n120#2:500\n121#2,2:502\n124#2,4:505\n519#3:501\n44#3:504\n*S KotlinDebug\n*F\n+ 1 ContentInViewNode.kt\nandroidx/compose/foundation/gestures/ContentInViewNode$launchAnimation$2$1\n*L\n268#1:500\n268#1:502,2\n268#1:505,4\n268#1:501\n268#1:504\n*E\n"})
        static final class a extends SuspendLambda implements Function2<m3, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f8896a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private /* synthetic */ Object f8897b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ m6 f8898c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ n0 f8899d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ k0 f8900e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ long f8901f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            final /* synthetic */ kotlinx.coroutines.m2 f8902g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(m6 m6Var, n0 n0Var, k0 k0Var, long j10, kotlinx.coroutines.m2 m2Var, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f8898c = m6Var;
                this.f8899d = n0Var;
                this.f8900e = k0Var;
                this.f8901f = j10;
                this.f8902g = m2Var;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit q(n0 n0Var, m6 m6Var, kotlinx.coroutines.m2 m2Var, m3 m3Var, float f10) {
                float f11 = n0Var.f8878r ? 1.0f : -1.0f;
                g5 g5Var = n0Var.f8877q;
                long jA = g5Var.A(g5Var.J(f11 * f10));
                androidx.compose.ui.input.nestedscroll.g.f33759b.getClass();
                float fI = g5Var.I(g5Var.A(m3Var.b(jA, androidx.compose.ui.input.nestedscroll.g.f33760c))) * f11;
                if (Math.abs(fI) < Math.abs(f10)) {
                    kotlinx.coroutines.q2.j(m2Var, "Scroll animation cancelled because scroll was not consumed (" + fI + " < " + f10 + ')', null, 2, null);
                }
                return Unit.f107790a;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit z(n0 n0Var, m6 m6Var, k0 k0Var) {
                n0 n0Var2;
                boolean zXc;
                j0 j0Var = n0Var.f8882v;
                while (true) {
                    if (j0Var.f8601a.J() == 0) {
                        n0Var2 = n0Var;
                        break;
                    }
                    o0.j jVarInvoke = ((a) j0Var.f8601a.Q()).b().invoke();
                    if (jVarInvoke == null) {
                        n0Var2 = n0Var;
                        zXc = true;
                    } else {
                        n0Var2 = n0Var;
                        zXc = n0.xc(n0Var2, jVarInvoke, 0L, 0L, 3, null);
                    }
                    if (!zXc) {
                        break;
                    }
                    kotlinx.coroutines.n<Unit> nVarA = ((a) j0Var.f8601a.g0(j0Var.f8601a.J() - 1)).a();
                    Unit unit = Unit.f107790a;
                    Result.Companion companion = Result.f107742b;
                    nVarA.resumeWith(unit);
                    n0Var = n0Var2;
                }
                if (n0Var2.f8883w) {
                    o0.j jVar = (o0.j) n0Var2.f8880t.invoke();
                    if (jVar != null && n0.xc(n0Var2, jVar, 0L, 0L, 3, null)) {
                        n0Var2.f8883w = false;
                    }
                }
                androidx.compose.ui.unit.r.f37255b.getClass();
                m6Var.h(n0Var2.pc(k0Var, androidx.compose.ui.unit.r.f37256c));
                return Unit.f107790a;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f8898c, this.f8899d, this.f8900e, this.f8901f, this.f8902g, continuation);
                aVar.f8897b = obj;
                return aVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.f8896a;
                if (i10 == 0) {
                    ResultKt.n(obj);
                    final m3 m3Var = (m3) this.f8897b;
                    this.f8898c.h(this.f8899d.pc(this.f8900e, this.f8901f));
                    final m6 m6Var = this.f8898c;
                    final n0 n0Var = this.f8899d;
                    final kotlinx.coroutines.m2 m2Var = this.f8902g;
                    Function1<? super Float, Unit> function1 = new Function1() { // from class: androidx.compose.foundation.gestures.o0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return n0.c.a.q(n0Var, m6Var, m2Var, m3Var, ((Float) obj2).floatValue());
                        }
                    };
                    final k0 k0Var = this.f8900e;
                    Function0<Unit> function0 = new Function0() { // from class: androidx.compose.foundation.gestures.p0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return n0.c.a.z(n0Var, m6Var, k0Var);
                        }
                    };
                    this.f8896a = 1;
                    if (m6Var.d(function1, function0, this) == coroutineSingletons) {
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
            /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
            public final Object invoke(m3 m3Var, Continuation<? super Unit> continuation) {
                return ((a) create(m3Var, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(m6 m6Var, k0 k0Var, long j10, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f8893d = m6Var;
            this.f8894e = k0Var;
            this.f8895f = j10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            c cVar = n0.this.new c(this.f8893d, this.f8894e, this.f8895f, continuation);
            cVar.f8891b = obj;
            return cVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f8890a;
            CancellationException cancellationException = null;
            try {
                try {
                    if (i10 == 0) {
                        ResultKt.n(obj);
                        kotlinx.coroutines.m2 m2VarA = kotlinx.coroutines.o2.A(((kotlinx.coroutines.r0) this.f8891b).getCoroutineContext());
                        n0.this.f8885y = true;
                        g5 g5Var = n0.this.f8877q;
                        androidx.compose.foundation.z4 z4Var = androidx.compose.foundation.z4.Default;
                        a aVar = new a(this.f8893d, n0.this, this.f8894e, this.f8895f, m2VarA, null);
                        this.f8890a = 1;
                        if (g5Var.B(z4Var, aVar, this) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    } else {
                        if (i10 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.n(obj);
                    }
                    n0.this.f8882v.i();
                    n0.this.f8885y = false;
                    n0.this.f8882v.c(null);
                    n0.this.f8883w = false;
                    return Unit.f107790a;
                } catch (CancellationException e10) {
                    cancellationException = e10;
                    throw cancellationException;
                }
            } catch (Throwable th) {
                n0.this.f8885y = false;
                n0.this.f8882v.c(cancellationException);
                n0.this.f8883w = false;
                throw th;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((c) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    public n0(@qd.l u3 u3Var, @qd.l g5 g5Var, boolean z10, @qd.m k0 k0Var, @qd.l Function0<o0.j> function0) {
        this.f8876p = u3Var;
        this.f8877q = g5Var;
        this.f8878r = z10;
        this.f8879s = k0Var;
        this.f8880t = function0;
    }

    private final long Ac(o0.j jVar, long j10, long j11) {
        long jFloatToRawIntBits;
        long jFloatToRawIntBits2;
        long jH = androidx.compose.ui.unit.w.h(j10);
        int i10 = b.f8889a[this.f8876p.ordinal()];
        if (i10 == 1) {
            float fB = Bc().b(jVar.B() - ((int) (j11 & 4294967295L)), jVar.j() - jVar.B(), Float.intBitsToFloat((int) (jH & 4294967295L)));
            long jFloatToRawIntBits3 = Float.floatToRawIntBits(0.0f);
            long jFloatToRawIntBits4 = Float.floatToRawIntBits(fB);
            jFloatToRawIntBits = jFloatToRawIntBits3 << 32;
            jFloatToRawIntBits2 = jFloatToRawIntBits4 & 4294967295L;
        } else {
            if (i10 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            jFloatToRawIntBits = ((long) Float.floatToRawIntBits(Bc().b(jVar.t() - ((int) (j11 >> 32)), jVar.x() - jVar.t(), Float.intBitsToFloat((int) (jH >> 32))))) << 32;
            jFloatToRawIntBits2 = ((long) Float.floatToRawIntBits(0.0f)) & 4294967295L;
        }
        return jFloatToRawIntBits | jFloatToRawIntBits2;
    }

    private final k0 Bc() {
        k0 k0Var = this.f8879s;
        return k0Var == null ? (k0) androidx.compose.ui.node.i.a(this, m0.c()) : k0Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final float pc(k0 k0Var, long j10) {
        long j11 = this.f8884x;
        o0.j jVarTc = tc();
        if (jVarTc == null) {
            jVarTc = this.f8883w ? this.f8880t.invoke() : null;
            if (jVarTc == null) {
                return 0.0f;
            }
        }
        long jH = androidx.compose.ui.unit.w.h(j11);
        int i10 = b.f8889a[this.f8876p.ordinal()];
        if (i10 == 1) {
            return k0Var.b(jVarTc.B() - ((int) (j10 & 4294967295L)), jVarTc.j() - jVarTc.B(), Float.intBitsToFloat((int) (jH & 4294967295L)));
        }
        if (i10 == 2) {
            return k0Var.b(jVarTc.t() - ((int) (j10 >> 32)), jVarTc.x() - jVarTc.t(), Float.intBitsToFloat((int) (jH >> 32)));
        }
        throw new NoWhenBranchMatchedException();
    }

    private final int qc(long j10, long j11) {
        int i10 = b.f8889a[this.f8876p.ordinal()];
        if (i10 == 1) {
            return Intrinsics.t((int) (j10 & 4294967295L), (int) (j11 & 4294967295L));
        }
        if (i10 == 2) {
            return Intrinsics.t((int) (j10 >> 32), (int) (j11 >> 32));
        }
        throw new NoWhenBranchMatchedException();
    }

    private final int rc(long j10, long j11) {
        int i10 = b.f8889a[this.f8876p.ordinal()];
        if (i10 == 1) {
            return Float.compare(Float.intBitsToFloat((int) (j10 & 4294967295L)), Float.intBitsToFloat((int) (j11 & 4294967295L)));
        }
        if (i10 == 2) {
            return Float.compare(Float.intBitsToFloat((int) (j10 >> 32)), Float.intBitsToFloat((int) (j11 >> 32)));
        }
        throw new NoWhenBranchMatchedException();
    }

    private final o0.j sc(o0.j jVar) {
        long jVc = vc();
        androidx.compose.ui.unit.r.f37255b.getClass();
        return jVar.T(Ac(jVar, jVc, androidx.compose.ui.unit.r.f37256c) ^ (-9223372034707292160L));
    }

    private final o0.j tc() {
        androidx.compose.runtime.collection.d dVar = this.f8882v.f8601a;
        int iJ = dVar.J() - 1;
        Object[] objArr = dVar.f29587a;
        o0.j jVar = null;
        if (iJ < objArr.length) {
            while (iJ >= 0) {
                o0.j jVarInvoke = ((a) objArr[iJ]).b().invoke();
                if (jVarInvoke != null) {
                    if (rc(jVarInvoke.z(), androidx.compose.ui.unit.w.h(vc())) > 0) {
                        return jVar == null ? jVarInvoke : jVar;
                    }
                    jVar = jVarInvoke;
                }
                iJ--;
            }
        }
        return jVar;
    }

    private final boolean wc(o0.j jVar, long j10, long j11) {
        long jAc = Ac(jVar, j10, j11);
        return Math.abs(Float.intBitsToFloat((int) (jAc >> 32))) <= 0.5f && Math.abs(Float.intBitsToFloat((int) (jAc & 4294967295L))) <= 0.5f;
    }

    static boolean xc(n0 n0Var, o0.j jVar, long j10, long j11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = n0Var.vc();
        }
        long j12 = j10;
        if ((i10 & 2) != 0) {
            androidx.compose.ui.unit.r.f37255b.getClass();
            j11 = androidx.compose.ui.unit.r.f37256c;
        }
        return n0Var.wc(jVar, j12, j11);
    }

    private final void yc(long j10) {
        k0 k0VarBc = Bc();
        if (this.f8885y) {
            androidx.compose.foundation.internal.g.i("launchAnimation called when previous animation was running");
        }
        kotlinx.coroutines.k.f(Bb(), null, kotlinx.coroutines.t0.UNDISPATCHED, new c(new m6(Bc().a()), k0VarBc, j10, null), 1, null);
    }

    static void zc(n0 n0Var, long j10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            androidx.compose.ui.unit.r.f37255b.getClass();
            j10 = androidx.compose.ui.unit.r.f37256c;
        }
        n0Var.yc(j10);
    }

    @Override // androidx.compose.foundation.relocation.i
    @qd.l
    public o0.j B8(@qd.l o0.j jVar) {
        if (androidx.compose.ui.unit.v.h(this.f8884x, q0.f8979d)) {
            androidx.compose.foundation.internal.g.i("Expected BringIntoViewRequester to not be used before parents are placed.");
        }
        return sc(jVar);
    }

    public final void Cc(@qd.l u3 u3Var, boolean z10, @qd.m k0 k0Var) {
        this.f8876p = u3Var;
        this.f8878r = z10;
        this.f8879s = k0Var;
    }

    @Override // androidx.compose.ui.g0.d
    public boolean Ib() {
        return this.f8881u;
    }

    public final long uc() {
        return this.f8884x;
    }

    public final long vc() {
        long j10 = this.f8884x;
        if (!androidx.compose.ui.unit.v.h(j10, q0.f8979d)) {
            return j10;
        }
        androidx.compose.ui.unit.v.f37266b.getClass();
        return androidx.compose.ui.unit.v.f37267c;
    }

    @Override // androidx.compose.ui.node.e1
    public void w(long j10) {
        long j11;
        long j12;
        long j13;
        long jVc = vc();
        this.f8884x = j10;
        if (qc(j10, jVc) < 0) {
            if (this.f8878r) {
                androidx.compose.ui.unit.r.f37255b.getClass();
                j11 = androidx.compose.ui.unit.r.f37256c;
            } else {
                if (this.f8876p == u3.Vertical) {
                    int i10 = ((int) (jVc & 4294967295L)) - ((int) (j10 & 4294967295L));
                    j12 = ((long) 0) << 32;
                    j13 = i10;
                } else {
                    j12 = ((long) (((int) (jVc >> 32)) - ((int) (j10 >> 32)))) << 32;
                    j13 = 0;
                }
                j11 = j12 | (j13 & 4294967295L);
            }
            long j14 = j11;
            o0.j jVarInvoke = this.f8880t.invoke();
            if (jVarInvoke != null && !this.f8885y && !this.f8883w && xc(this, jVarInvoke, jVc, 0L, 2, null)) {
                if (xc(this, jVarInvoke, 0L, j14, 1, null)) {
                    return;
                }
                this.f8883w = true;
                yc(j14);
            }
        }
    }

    @Override // androidx.compose.foundation.relocation.i
    @qd.m
    public Object wa(@qd.l Function0<o0.j> function0, @qd.l Continuation<? super Unit> continuation) {
        o0.j jVarInvoke = function0.invoke();
        if (jVarInvoke != null && !xc(this, jVarInvoke, 0L, 0L, 3, null)) {
            kotlinx.coroutines.p pVar = new kotlinx.coroutines.p(IntrinsicsKt.e(continuation), 1);
            pVar.j0();
            if (this.f8882v.d(new a(function0, pVar)) && !this.f8885y) {
                zc(this, 0L, 1, null);
            }
            Object objX = pVar.x();
            return objX == CoroutineSingletons.COROUTINE_SUSPENDED ? objX : Unit.f107790a;
        }
        return Unit.f107790a;
    }
}