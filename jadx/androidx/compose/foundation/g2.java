package androidx.compose.foundation;

import android.view.KeyEvent;
import androidx.compose.foundation.g2;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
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
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.m2;

/* JADX INFO: compiled from: Clickable.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b'\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002:\u0002\u0084\u0001B\u007f\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\u0006\u0010\u0010\u001a\u00020\n\u0012\u0006\u0010\u0011\u001a\u00020\n\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010!\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u0017H\u0002¢\u0006\u0004\b!\u0010\"J\u001f\u0010#\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u001bH\u0002¢\u0006\u0004\b#\u0010$J\u001f\u0010)\u001a\u00020\u00042\u0006\u0010&\u001a\u00020%2\u0006\u0010(\u001a\u00020'H\u0002¢\u0006\u0004\b)\u0010*J\u0017\u0010-\u001a\u00020\u00042\u0006\u0010,\u001a\u00020+H\u0002¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\u0004H\u0002¢\u0006\u0004\b/\u00100J\u0017\u00101\u001a\u00020\u00042\u0006\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\b1\u00102J\u0017\u00103\u001a\u00020\u00042\u0006\u0010,\u001a\u00020+H\u0002¢\u0006\u0004\b3\u0010.J\u0017\u00105\u001a\u00020\u00042\u0006\u00104\u001a\u00020\nH\u0002¢\u0006\u0004\b5\u00106J\u000f\u00107\u001a\u00020\u0004H\u0002¢\u0006\u0004\b7\u00100J\u0011\u00109\u001a\u0004\u0018\u000108H\u0016¢\u0006\u0004\b9\u0010:J'\u0010=\u001a\u00020\u00042\u0006\u0010&\u001a\u00020%2\u0006\u0010<\u001a\u00020;2\u0006\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b=\u0010>J\u001f\u0010@\u001a\u00020\u00042\u0006\u0010?\u001a\u00020+2\u0006\u0010<\u001a\u00020;H\u0016¢\u0006\u0004\b@\u0010AJ\u000f\u0010B\u001a\u00020\u0004H\u0016¢\u0006\u0004\bB\u00100J\u000f\u0010C\u001a\u00020\u0004H\u0016¢\u0006\u0004\bC\u00100J}\u0010D\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\n2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00062\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\bD\u0010EJ\u0013\u0010G\u001a\u00020\u0004*\u00020FH\u0016¢\u0006\u0004\bG\u0010HJ\u0017\u0010J\u001a\u00020\n2\u0006\u0010?\u001a\u00020IH\u0014¢\u0006\u0004\bJ\u0010KJ\u0017\u0010L\u001a\u00020\n2\u0006\u0010?\u001a\u00020IH\u0014¢\u0006\u0004\bL\u0010KJ\u000f\u0010M\u001a\u00020\u0004H\u0014¢\u0006\u0004\bM\u00100J\u000f\u0010N\u001a\u00020\u0004H\u0016¢\u0006\u0004\bN\u00100R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010PR\u001e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010RR\u001e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010RR\"\u0010\u000b\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bT\u0010U\u001a\u0004\bV\u0010W\"\u0004\bX\u00106R\u001a\u0010]\u001a\b\u0012\u0004\u0012\u00020Z0Y8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010\\R\u001a\u0010`\u001a\b\u0012\u0004\u0012\u00020^0Y8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b_\u0010\\R\u001a\u0010c\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\f\n\u0004\ba\u0010U\u0012\u0004\bb\u00100R\u0018\u0010f\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u0010eR\u0018\u0010i\u001a\u0004\u0018\u00010Z8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bg\u0010hR\u0018\u0010k\u001a\u0004\u0018\u00010Z8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bj\u0010hR\u0016\u0010m\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bl\u0010UR\u0016\u0010o\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bn\u0010UR\u0016\u0010r\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bp\u0010qR\u0016\u0010t\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bs\u0010UR\u0018\u0010w\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bu\u0010vR\u0018\u0010y\u001a\u0004\u0018\u00010Z8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bx\u0010hR\u0018\u0010{\u001a\u0004\u0018\u00010Z8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bz\u0010hR\u0016\u0010}\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b|\u0010UR\u0016\u0010\u007f\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b~\u0010UR\u0018\u0010\u0081\u0001\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0080\u0001\u0010qR\u0018\u0010\u0083\u0001\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0082\u0001\u0010U¨\u0006\u0085\u0001"}, d2 = {"Landroidx/compose/foundation/g2;", "Landroidx/compose/ui/node/h;", "Landroidx/compose/foundation/d;", "Lkotlin/Function0;", "", "onClick", "", "onLongClickLabel", "onLongClick", "onDoubleClick", "", "hapticFeedbackEnabled", "Landroidx/compose/foundation/interaction/j;", "interactionSource", "Landroidx/compose/foundation/e4;", "indicationNodeFactory", "useLocalIndication", "enabled", "onClickLabel", "Landroidx/compose/ui/semantics/n;", "role", "<init>", "(Lkotlin/jvm/functions/Function0;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;ZLandroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/e4;ZZLjava/lang/String;Landroidx/compose/ui/semantics/n;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/ui/input/pointer/f0;", "down", "zd", "(Landroidx/compose/ui/input/pointer/f0;)V", "Ls0/f;", "Ad", "(Ls0/f;)V", "", "uptimeMillis", "downChange", "Dd", "(JLandroidx/compose/ui/input/pointer/f0;)V", "Ed", "(JLs0/f;)V", "Landroidx/compose/ui/input/pointer/s;", "pointerEvent", "Landroidx/compose/ui/unit/v;", "bounds", "Cd", "(Landroidx/compose/ui/input/pointer/s;J)V", "Ls0/c;", "indirectPointerEvent", "Bd", "(Ls0/c;)V", "yd", "()V", "vd", "(Landroidx/compose/ui/input/pointer/s;)V", "wd", "indirectPointer", "ud", "(Z)V", "Gd", "Landroidx/compose/ui/input/pointer/c1;", "Fc", "()Landroidx/compose/ui/input/pointer/c1;", "Landroidx/compose/ui/input/pointer/u;", "pass", "f7", "(Landroidx/compose/ui/input/pointer/s;Landroidx/compose/ui/input/pointer/u;J)V", "event", "v8", "(Ls0/c;Landroidx/compose/ui/input/pointer/u;)V", "s4", "Ba", "Id", "(Lkotlin/jvm/functions/Function0;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/e4;ZZLjava/lang/String;Landroidx/compose/ui/semantics/n;)V", "Landroidx/compose/ui/semantics/k0;", "Dc", "(Landroidx/compose/ui/semantics/k0;)V", "Landroidx/compose/ui/input/key/c;", "Zc", "(Landroid/view/KeyEvent;)Z", "ad", "Yc", "Rb", "Q1", "Ljava/lang/String;", "p2", "Lkotlin/jvm/functions/Function0;", "w2", "x2", "Z", "xd", "()Z", "Hd", "Landroidx/collection/h2;", "Lkotlinx/coroutines/m2;", "y2", "Landroidx/collection/h2;", "longKeyPressJobs", "Landroidx/compose/foundation/g2$a;", "z2", "doubleKeyClickStates", "A2", "Fd", "isSuspendingPointerInputEnabled", "B2", "Landroidx/compose/ui/input/pointer/f0;", "downEvent", "C2", "Lkotlinx/coroutines/m2;", "longPressJob", "D2", "tapJob", "E2", "isSecondTap", "F2", "longPressTriggered", "G2", "J", "firstTapUpTime", "H2", "ignoreNextUp", "I2", "Ls0/f;", "indirectDownEvent", "J2", "indirectLongPressJob", "K2", "indirectTapJob", "L2", "indirectIsSecondTap", "M2", "indirectLongPressTriggered", "N2", "indirectFirstTapUpTime", "O2", "indirectIgnoreNextUp", "a", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nClickable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Clickable.kt\nandroidx/compose/foundation/CombinedClickableNode\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 LongObjectMap.kt\nandroidx/collection/LongObjectMap\n+ 4 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n*L\n1#1,2354:1\n88#2:2355\n35#2,5:2356\n89#2:2361\n35#2,5:2362\n88#2:2367\n35#2,5:2368\n89#2:2373\n103#2:2374\n35#2,5:2375\n104#2:2380\n88#2:2381\n35#2,5:2382\n89#2:2387\n35#2,5:2388\n88#2:2393\n35#2,5:2394\n89#2:2399\n103#2:2400\n35#2,5:2401\n104#2:2406\n103#2:2407\n35#2,5:2408\n104#2:2413\n103#2:2414\n35#2,5:2415\n104#2:2420\n103#2:2421\n35#2,5:2422\n104#2:2427\n397#3,3:2428\n354#3,6:2431\n364#3,3:2438\n367#3,9:2442\n400#3:2451\n397#3,3:2452\n354#3,6:2455\n364#3,3:2462\n367#3,9:2466\n400#3:2475\n1399#4:2437\n1270#4:2441\n1399#4:2461\n1270#4:2465\n*S KotlinDebug\n*F\n+ 1 Clickable.kt\nandroidx/compose/foundation/CombinedClickableNode\n*L\n1168#1:2355\n1168#1:2356,5\n1168#1:2361\n1178#1:2362,5\n1183#1:2367\n1183#1:2368,5\n1183#1:2373\n1203#1:2374\n1203#1:2375,5\n1203#1:2380\n1210#1:2381\n1210#1:2382,5\n1210#1:2387\n1223#1:2388,5\n1228#1:2393\n1228#1:2394,5\n1228#1:2399\n1394#1:2400\n1394#1:2401,5\n1394#1:2406\n1405#1:2407\n1405#1:2408,5\n1405#1:2413\n1434#1:2414\n1434#1:2415,5\n1434#1:2420\n1447#1:2421\n1447#1:2422,5\n1447#1:2427\n1668#1:2428,3\n1668#1:2431,6\n1668#1:2438,3\n1668#1:2442,9\n1668#1:2451\n1672#1:2452,3\n1672#1:2455,6\n1672#1:2462,3\n1672#1:2466,9\n1672#1:2475\n1668#1:2437\n1668#1:2441\n1672#1:2461\n1672#1:2465\n*E\n"})
final class g2 extends androidx.compose.foundation.d implements androidx.compose.ui.node.h {
    private final boolean A2;

    @qd.m
    private androidx.compose.ui.input.pointer.f0 B2;

    @qd.m
    private kotlinx.coroutines.m2 C2;

    @qd.m
    private kotlinx.coroutines.m2 D2;
    private boolean E2;
    private boolean F2;
    private long G2;
    private boolean H2;

    @qd.m
    private s0.f I2;

    @qd.m
    private kotlinx.coroutines.m2 J2;

    @qd.m
    private kotlinx.coroutines.m2 K2;
    private boolean L2;
    private boolean M2;
    private long N2;
    private boolean O2;

    @qd.m
    private String Q1;

    /* JADX INFO: renamed from: p2, reason: collision with root package name */
    @qd.m
    private Function0<Unit> f8214p2;

    /* JADX INFO: renamed from: w2, reason: collision with root package name */
    @qd.m
    private Function0<Unit> f8215w2;

    /* JADX INFO: renamed from: x2, reason: collision with root package name */
    private boolean f8216x2;

    /* JADX INFO: renamed from: y2, reason: collision with root package name */
    @qd.l
    private final androidx.collection.h2<kotlinx.coroutines.m2> f8217y2;

    /* JADX INFO: renamed from: z2, reason: collision with root package name */
    @qd.l
    private final androidx.collection.h2<a> f8218z2;

    /* JADX INFO: compiled from: Clickable.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\"\u0010\u000f\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\u000b\u001a\u0004\b\u0006\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Landroidx/compose/foundation/g2$a;", "", "Lkotlinx/coroutines/m2;", "job", "<init>", "(Lkotlinx/coroutines/m2;)V", "a", "Lkotlinx/coroutines/m2;", "b", "()Lkotlinx/coroutines/m2;", "", "Z", "()Z", "c", "(Z)V", "doubleTapMinTimeMillisElapsed", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @androidx.compose.runtime.internal.y0(parameters = 0)
    public static final class a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final int f8219c = 8;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final kotlinx.coroutines.m2 f8220a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f8221b;

        public a(@qd.l kotlinx.coroutines.m2 m2Var) {
            this.f8220a = m2Var;
        }

        public final boolean a() {
            return this.f8221b;
        }

        @qd.l
        public final kotlinx.coroutines.m2 b() {
            return this.f8220a;
        }

        public final void c(boolean z10) {
            this.f8221b = z10;
        }
    }

    /* JADX INFO: compiled from: Clickable.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class b implements PointerInputEventHandler {

        /* JADX INFO: compiled from: Clickable.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/foundation/gestures/v3;", "Lo0/g;", "offset", "", "<anonymous>", "(Landroidx/compose/foundation/gestures/v3;Lo0/g;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "androidx.compose.foundation.CombinedClickableNode$createPointerInputNodeIfNeeded$1$3", f = "Clickable.kt", i = {}, l = {1132}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class a extends SuspendLambda implements Function3<androidx.compose.foundation.gestures.v3, o0.g, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f8223a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private /* synthetic */ Object f8224b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            /* synthetic */ long f8225c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ g2 f8226d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(g2 g2Var, Continuation<? super a> continuation) {
                super(3, continuation);
                this.f8226d = g2Var;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.f8223a;
                if (i10 == 0) {
                    ResultKt.n(obj);
                    androidx.compose.foundation.gestures.v3 v3Var = (androidx.compose.foundation.gestures.v3) this.f8224b;
                    long j10 = this.f8225c;
                    if (this.f8226d.Mc()) {
                        g2 g2Var = this.f8226d;
                        this.f8223a = 1;
                        if (g2Var.Pc(v3Var, j10, this) == coroutineSingletons) {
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

            public final Object j(androidx.compose.foundation.gestures.v3 v3Var, long j10, Continuation<? super Unit> continuation) {
                a aVar = new a(this.f8226d, continuation);
                aVar.f8224b = v3Var;
                aVar.f8225c = j10;
                return aVar.invokeSuspend(Unit.f107790a);
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object r(androidx.compose.foundation.gestures.v3 v3Var, o0.g gVar, Continuation<? super Unit> continuation) {
                return j(v3Var, gVar.B(), continuation);
            }
        }

        b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit d(g2 g2Var, o0.g gVar) {
            Function0 function0 = g2Var.f8215w2;
            if (function0 != null) {
                function0.invoke();
            }
            return Unit.f107790a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit e(g2 g2Var, o0.g gVar) {
            Function0 function0 = g2Var.f8214p2;
            if (function0 != null) {
                function0.invoke();
            }
            if (g2Var.xd()) {
                q0.a aVar = (q0.a) androidx.compose.ui.node.i.a(g2Var, androidx.compose.ui.platform.o1.s());
                q0.b.f118198b.getClass();
                aVar.a(q0.d.f118202a.f());
            }
            return Unit.f107790a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit f(g2 g2Var, o0.g gVar) {
            if (g2Var.Mc()) {
                g2Var.Oc().invoke();
            }
            return Unit.f107790a;
        }

        @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
        public final Object invoke(androidx.compose.ui.input.pointer.n0 n0Var, Continuation<? super Unit> continuation) {
            Function1 function1;
            Function1 function12;
            if (!g2.this.Mc() || g2.this.f8215w2 == null) {
                function1 = null;
            } else {
                final g2 g2Var = g2.this;
                function1 = new Function1() { // from class: androidx.compose.foundation.h2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return g2.b.d(g2Var, (o0.g) obj);
                    }
                };
            }
            if (!g2.this.Mc() || g2.this.f8214p2 == null) {
                function12 = null;
            } else {
                final g2 g2Var2 = g2.this;
                function12 = new Function1() { // from class: androidx.compose.foundation.i2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return g2.b.e(g2Var2, (o0.g) obj);
                    }
                };
            }
            a aVar = new a(g2.this, null);
            final g2 g2Var3 = g2.this;
            Object objN = androidx.compose.foundation.gestures.j5.n(n0Var, function1, function12, aVar, new Function1() { // from class: androidx.compose.foundation.j2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return g2.b.f(g2Var3, (o0.g) obj);
                }
            }, continuation);
            return objN == CoroutineSingletons.COROUTINE_SUSPENDED ? objN : Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: Clickable.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.CombinedClickableNode$handleDownEvent$1", f = "Clickable.kt", i = {}, l = {1273}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class c extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f8227a;

        c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return g2.this.new c(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f8227a;
            if (i10 == 0) {
                ResultKt.n(obj);
                long j10 = ((androidx.compose.ui.platform.l5) androidx.compose.ui.node.i.a(g2.this, androidx.compose.ui.platform.o1.G())).j();
                this.f8227a = 1;
                if (kotlinx.coroutines.c1.b(j10, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
            }
            Function0 function0 = g2.this.f8214p2;
            if (function0 != null) {
                function0.invoke();
            }
            if (g2.this.xd()) {
                q0.a aVar = (q0.a) androidx.compose.ui.node.i.a(g2.this, androidx.compose.ui.platform.o1.s());
                q0.b.f118198b.getClass();
                aVar.a(q0.d.f118202a.f());
            }
            g2.this.F2 = true;
            kotlinx.coroutines.m2 m2Var = g2.this.D2;
            if (m2Var != null) {
                m2.a.b(m2Var, null, 1, null);
            }
            g2.this.D2 = null;
            g2.this.C2 = null;
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((c) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: Clickable.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.CombinedClickableNode$handleDownEvent$2", f = "Clickable.kt", i = {}, l = {1318}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class d extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f8229a;

        d(Continuation<? super d> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return g2.this.new d(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f8229a;
            if (i10 == 0) {
                ResultKt.n(obj);
                long j10 = ((androidx.compose.ui.platform.l5) androidx.compose.ui.node.i.a(g2.this, androidx.compose.ui.platform.o1.G())).j();
                this.f8229a = 1;
                if (kotlinx.coroutines.c1.b(j10, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
            }
            Function0 function0 = g2.this.f8214p2;
            if (function0 != null) {
                function0.invoke();
            }
            if (g2.this.xd()) {
                q0.a aVar = (q0.a) androidx.compose.ui.node.i.a(g2.this, androidx.compose.ui.platform.o1.s());
                q0.b.f118198b.getClass();
                aVar.a(q0.d.f118202a.f());
            }
            g2.this.M2 = true;
            kotlinx.coroutines.m2 m2Var = g2.this.K2;
            if (m2Var != null) {
                m2.a.b(m2Var, null, 1, null);
            }
            g2.this.K2 = null;
            g2.this.J2 = null;
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((d) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: Clickable.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.CombinedClickableNode$handleUpEvent$1", f = "Clickable.kt", i = {}, l = {1344}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class e extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f8231a;

        e(Continuation<? super e> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return g2.this.new e(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f8231a;
            if (i10 == 0) {
                ResultKt.n(obj);
                long jI = ((androidx.compose.ui.platform.l5) androidx.compose.ui.node.i.a(g2.this, androidx.compose.ui.platform.o1.G())).i();
                this.f8231a = 1;
                if (kotlinx.coroutines.c1.b(jI, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
            }
            g2.this.Oc().invoke();
            g2.this.D2 = null;
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((e) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: Clickable.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.CombinedClickableNode$handleUpEvent$2", f = "Clickable.kt", i = {}, l = {1373}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class f extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f8233a;

        f(Continuation<? super f> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return g2.this.new f(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f8233a;
            if (i10 == 0) {
                ResultKt.n(obj);
                long jI = ((androidx.compose.ui.platform.l5) androidx.compose.ui.node.i.a(g2.this, androidx.compose.ui.platform.o1.G())).i();
                this.f8233a = 1;
                if (kotlinx.coroutines.c1.b(jI, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
            }
            g2.this.Oc().invoke();
            g2.this.K2 = null;
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((f) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: Clickable.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.CombinedClickableNode$onClickKeyDownEvent$1", f = "Clickable.kt", i = {}, l = {1572}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class g extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f8235a;

        g(Continuation<? super g> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return g2.this.new g(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f8235a;
            if (i10 == 0) {
                ResultKt.n(obj);
                long j10 = ((androidx.compose.ui.platform.l5) androidx.compose.ui.node.i.a(g2.this, androidx.compose.ui.platform.o1.G())).j();
                this.f8235a = 1;
                if (kotlinx.coroutines.c1.b(j10, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
            }
            Function0 function0 = g2.this.f8214p2;
            if (function0 != null) {
                function0.invoke();
            }
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((g) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: Clickable.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.CombinedClickableNode$onClickKeyUpEvent$2", f = "Clickable.kt", i = {0, 0}, l = {1628, 1632}, m = "invokeSuspend", n = {"minTime", "timeout"}, s = {"J$0", "J$1"}, v = 1)
    static final class h extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        long f8237a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        long f8238b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f8239c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ long f8241e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(long j10, Continuation<? super h> continuation) {
            super(2, continuation);
            this.f8241e = j10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return g2.this.new h(this.f8241e, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:17:0x005f, code lost:
        
            if (kotlinx.coroutines.c1.b(r4 - r6, r10) == r0) goto L18;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            long jI;
            long j10;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f8239c;
            if (i10 == 0) {
                ResultKt.n(obj);
                androidx.compose.ui.platform.l5 l5Var = (androidx.compose.ui.platform.l5) androidx.compose.ui.node.i.a(g2.this, androidx.compose.ui.platform.o1.G());
                l5Var.getClass();
                jI = l5Var.i();
                j10 = 40;
                this.f8237a = 40L;
                this.f8238b = jI;
                this.f8239c = 1;
                if (kotlinx.coroutines.c1.b(40L, this) != coroutineSingletons) {
                }
                return coroutineSingletons;
            }
            if (i10 != 1) {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
                g2.this.Oc().invoke();
                return Unit.f107790a;
            }
            jI = this.f8238b;
            j10 = this.f8237a;
            ResultKt.n(obj);
            a aVar = (a) g2.this.f8218z2.n(this.f8241e);
            if (aVar != null) {
                aVar.c(true);
            }
            this.f8239c = 2;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((h) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    public /* synthetic */ g2(Function0 function0, String str, Function0 function02, Function0 function03, boolean z10, androidx.compose.foundation.interaction.j jVar, e4 e4Var, boolean z11, boolean z12, String str2, androidx.compose.ui.semantics.n nVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(function0, str, function02, function03, z10, jVar, e4Var, z11, z12, str2, nVar);
    }

    private final void Ad(s0.f fVar) {
        fVar.a();
        this.I2 = fVar;
        if (Mc()) {
            kotlinx.coroutines.m2 m2Var = this.K2;
            if (m2Var != null && m2Var.isActive()) {
                ((androidx.compose.ui.platform.l5) androidx.compose.ui.node.i.a(this, androidx.compose.ui.platform.o1.G())).getClass();
                if (fVar.i() - this.N2 < 40) {
                    this.O2 = true;
                    return;
                }
                this.L2 = true;
                kotlinx.coroutines.m2 m2Var2 = this.K2;
                if (m2Var2 != null) {
                    m2.a.b(m2Var2, null, 1, null);
                }
                this.K2 = null;
            }
            this.M2 = false;
            if (k2.f9698j) {
                Uc(fVar);
            } else {
                Vc(fVar.c(), true);
            }
            if (this.f8214p2 != null) {
                this.J2 = kotlinx.coroutines.k.f(Bb(), null, null, new d(null), 3, null);
            }
        }
    }

    private final void Bd(s0.c cVar) {
        float fG = ((androidx.compose.ui.platform.l5) androidx.compose.ui.node.i.a(this, androidx.compose.ui.platform.o1.G())).g();
        List<s0.f> listC = cVar.c();
        int size = listC.size();
        for (int i10 = 0; i10 < size; i10++) {
            s0.f fVar = listC.get(i10);
            long jC = fVar.c();
            s0.f fVar2 = this.I2;
            Intrinsics.m(fVar2);
            boolean z10 = Math.abs(o0.g.m(o0.g.v(jC, fVar2.c()))) > fG;
            if (fVar.j() || z10) {
                ud(true);
                return;
            }
        }
    }

    private final void Cd(androidx.compose.ui.input.pointer.s sVar, long j10) {
        long jNc = Nc(j10);
        List<androidx.compose.ui.input.pointer.f0> listE = sVar.e();
        int size = listE.size();
        for (int i10 = 0; i10 < size; i10++) {
            androidx.compose.ui.input.pointer.f0 f0Var = listE.get(i10);
            if (f0Var.J() || androidx.compose.ui.input.pointer.t.j(f0Var, j10, jNc)) {
                ud(false);
                return;
            }
        }
    }

    private final void Dd(long j10, androidx.compose.ui.input.pointer.f0 f0Var) {
        if (Mc() && !this.H2) {
            Sc(f0Var.x(), false);
            this.G2 = j10;
            if (!this.F2) {
                if (this.E2) {
                    Function0<Unit> function0 = this.f8215w2;
                    if (function0 != null) {
                        function0.invoke();
                    }
                } else if (this.f8215w2 != null) {
                    this.D2 = kotlinx.coroutines.k.f(Bb(), null, null, new e(null), 3, null);
                } else {
                    Oc().invoke();
                }
            }
        }
        this.B2 = null;
        this.H2 = false;
        this.E2 = false;
        kotlinx.coroutines.m2 m2Var = this.C2;
        if (m2Var != null) {
            m2.a.b(m2Var, null, 1, null);
        }
        this.C2 = null;
        this.F2 = false;
    }

    private final void Ed(long j10, s0.f fVar) {
        if (Mc() && !this.O2) {
            Sc(fVar.c(), true);
            this.N2 = j10;
            if (!this.M2) {
                if (this.L2) {
                    Function0<Unit> function0 = this.f8215w2;
                    if (function0 != null) {
                        function0.invoke();
                    }
                } else if (this.f8215w2 != null) {
                    this.K2 = kotlinx.coroutines.k.f(Bb(), null, null, new f(null), 3, null);
                } else {
                    Oc().invoke();
                }
            }
        }
        this.I2 = null;
        this.O2 = false;
        this.L2 = false;
        kotlinx.coroutines.m2 m2Var = this.J2;
        if (m2Var != null) {
            m2.a.b(m2Var, null, 1, null);
        }
        this.J2 = null;
        this.M2 = false;
    }

    private static /* synthetic */ void Fd() {
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0094  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void Gd() {
        long j10;
        long j11;
        long j12;
        androidx.collection.h2<kotlinx.coroutines.m2> h2Var = this.f8217y2;
        Object[] objArr = h2Var.f5959c;
        long[] jArr = h2Var.f5957a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i10 = 0;
            j10 = 128;
            j11 = 255;
            while (true) {
                long j13 = jArr[i10];
                j12 = -9187201950435737472L;
                if ((((~j13) << 7) & j13 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i11 = 8 - ((~(i10 - length)) >>> 31);
                    for (int i12 = 0; i12 < i11; i12++) {
                        if ((j13 & 255) < 128) {
                            m2.a.b((kotlinx.coroutines.m2) objArr[(i10 << 3) + i12], null, 1, null);
                        }
                        j13 >>= 8;
                    }
                    if (i11 != 8) {
                        break;
                    } else if (i10 == length) {
                        break;
                    } else {
                        i10++;
                    }
                }
            }
        } else {
            j10 = 128;
            j11 = 255;
            j12 = -9187201950435737472L;
        }
        h2Var.P();
        androidx.collection.h2<a> h2Var2 = this.f8218z2;
        Object[] objArr2 = h2Var2.f5959c;
        long[] jArr2 = h2Var2.f5957a;
        int length2 = jArr2.length - 2;
        if (length2 >= 0) {
            int i13 = 0;
            while (true) {
                long j14 = jArr2[i13];
                if ((((~j14) << 7) & j14 & j12) != j12) {
                    int i14 = 8 - ((~(i13 - length2)) >>> 31);
                    for (int i15 = 0; i15 < i14; i15++) {
                        if ((j14 & j11) < j10) {
                            m2.a.b(((a) objArr2[(i13 << 3) + i15]).b(), null, 1, null);
                        }
                        j14 >>= 8;
                    }
                    if (i14 != 8) {
                        break;
                    } else if (i13 == length2) {
                        break;
                    } else {
                        i13++;
                    }
                }
            }
        }
        h2Var2.P();
    }

    public static /* synthetic */ boolean hd(g2 g2Var) {
        td(g2Var);
        return true;
    }

    private static final boolean td(g2 g2Var) {
        Function0<Unit> function0 = g2Var.f8214p2;
        if (function0 == null) {
            return true;
        }
        function0.invoke();
        return true;
    }

    private final void ud(boolean z10) {
        if (z10) {
            this.I2 = null;
            kotlinx.coroutines.m2 m2Var = this.J2;
            if (m2Var != null) {
                m2.a.b(m2Var, null, 1, null);
            }
            this.J2 = null;
            kotlinx.coroutines.m2 m2Var2 = this.K2;
            if (m2Var2 != null) {
                m2.a.b(m2Var2, null, 1, null);
            }
            this.K2 = null;
            this.L2 = false;
            this.M2 = false;
            this.N2 = -1L;
            this.O2 = false;
        } else {
            this.B2 = null;
            kotlinx.coroutines.m2 m2Var3 = this.C2;
            if (m2Var3 != null) {
                m2.a.b(m2Var3, null, 1, null);
            }
            this.C2 = null;
            kotlinx.coroutines.m2 m2Var4 = this.D2;
            if (m2Var4 != null) {
                m2.a.b(m2Var4, null, 1, null);
            }
            this.D2 = null;
            this.E2 = false;
            this.F2 = false;
            this.G2 = -1L;
            this.H2 = false;
        }
        Qc(z10);
    }

    private final void vd(androidx.compose.ui.input.pointer.s sVar) {
        if (this.B2 == null || this.F2) {
            return;
        }
        List<androidx.compose.ui.input.pointer.f0> listE = sVar.e();
        int size = listE.size();
        for (int i10 = 0; i10 < size; i10++) {
            androidx.compose.ui.input.pointer.f0 f0Var = listE.get(i10);
            if (f0Var.J() && !f0Var.equals(this.B2)) {
                ud(false);
                return;
            }
        }
    }

    private final void wd(s0.c cVar) {
        if (this.I2 == null || this.M2) {
            return;
        }
        List<s0.f> listC = cVar.c();
        int size = listC.size();
        for (int i10 = 0; i10 < size; i10++) {
            s0.f fVar = listC.get(i10);
            if (fVar.j() && !fVar.equals(this.I2)) {
                ud(true);
                return;
            }
        }
    }

    private final void yd() {
        if (this.F2 || !Mc() || this.f8214p2 == null) {
            return;
        }
        kotlinx.coroutines.m2 m2Var = this.C2;
        if (m2Var != null) {
            m2.a.b(m2Var, null, 1, null);
        }
        this.C2 = null;
        Function0<Unit> function0 = this.f8214p2;
        if (function0 != null) {
            function0.invoke();
        }
        if (this.f8216x2) {
            q0.a aVar = (q0.a) androidx.compose.ui.node.i.a(this, androidx.compose.ui.platform.o1.s());
            q0.b.f118198b.getClass();
            aVar.a(q0.d.f118202a.f());
        }
        this.F2 = true;
    }

    private final void zd(androidx.compose.ui.input.pointer.f0 f0Var) {
        f0Var.a();
        this.B2 = f0Var;
        if (Mc()) {
            kotlinx.coroutines.m2 m2Var = this.D2;
            if (m2Var != null && m2Var.isActive()) {
                ((androidx.compose.ui.platform.l5) androidx.compose.ui.node.i.a(this, androidx.compose.ui.platform.o1.G())).getClass();
                if (f0Var.H() - this.G2 < 40) {
                    this.H2 = true;
                    return;
                }
                this.E2 = true;
                kotlinx.coroutines.m2 m2Var2 = this.D2;
                if (m2Var2 != null) {
                    m2.a.b(m2Var2, null, 1, null);
                }
                this.D2 = null;
            }
            this.F2 = false;
            if (k2.f9698j) {
                Tc(f0Var);
            } else {
                Vc(f0Var.x(), false);
            }
            if (this.f8214p2 != null) {
                this.C2 = kotlinx.coroutines.k.f(Bb(), null, null, new c(null), 3, null);
            }
        }
    }

    @Override // s0.g
    public void Ba() {
        ud(true);
    }

    @Override // androidx.compose.foundation.d
    public void Dc(@qd.l androidx.compose.ui.semantics.k0 k0Var) {
        if (this.f8214p2 != null) {
            androidx.compose.ui.semantics.h0.b1(k0Var, this.Q1, new Function0() { // from class: androidx.compose.foundation.f2
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    g2.hd(this.f8195a);
                    return Boolean.TRUE;
                }
            });
        }
    }

    @Override // androidx.compose.foundation.d
    @qd.m
    public androidx.compose.ui.input.pointer.c1 Fc() {
        if (this.A2) {
            return androidx.compose.ui.input.pointer.a1.a(new b());
        }
        return null;
    }

    public final void Hd(boolean z10) {
        this.f8216x2 = z10;
    }

    public final void Id(@qd.l Function0<Unit> function0, @qd.m String str, @qd.m Function0<Unit> function02, @qd.m Function0<Unit> function03, @qd.m androidx.compose.foundation.interaction.j jVar, @qd.m e4 e4Var, boolean z10, boolean z11, @qd.m String str2, @qd.m androidx.compose.ui.semantics.n nVar) {
        boolean z12;
        if (!Intrinsics.g(this.Q1, str)) {
            this.Q1 = str;
            androidx.compose.ui.node.k.z(this).i1();
        }
        if ((this.f8214p2 == null) != (function02 == null)) {
            Jc();
            androidx.compose.ui.node.k.z(this).i1();
            z12 = true;
        } else {
            z12 = false;
        }
        this.f8214p2 = function02;
        if ((this.f8215w2 == null) != (function03 == null)) {
            z12 = true;
        }
        this.f8215w2 = function03;
        if (Mc() != z11) {
            z12 = true;
        }
        gd(jVar, e4Var, z10, z11, str2, nVar, function0);
        if (z12) {
            ed();
            ud(false);
            ud(true);
        }
    }

    @Override // androidx.compose.ui.g0.d
    public void Rb() {
        Gd();
    }

    @Override // androidx.compose.foundation.d
    protected void Yc() {
        Gd();
    }

    @Override // androidx.compose.foundation.d
    protected boolean Zc(@qd.l KeyEvent keyEvent) {
        boolean z10;
        long jA = androidx.compose.ui.input.key.e.a(keyEvent);
        if (this.f8214p2 == null || this.f8217y2.n(jA) != null) {
            z10 = false;
        } else {
            this.f8217y2.j0(jA, kotlinx.coroutines.k.f(Bb(), null, null, new g(null), 3, null));
            z10 = true;
        }
        a aVar = (a) this.f8218z2.n(jA);
        if (aVar != null) {
            if (aVar.b().isActive()) {
                m2.a.b(aVar.b(), null, 1, null);
                if (!aVar.a()) {
                    Oc().invoke();
                    this.f8218z2.e0(jA);
                    return z10;
                }
            } else {
                this.f8218z2.e0(jA);
            }
        }
        return z10;
    }

    @Override // androidx.compose.foundation.d
    protected boolean ad(@qd.l KeyEvent keyEvent) {
        Function0<Unit> function0;
        long jA = androidx.compose.ui.input.key.e.a(keyEvent);
        boolean z10 = false;
        if (this.f8217y2.n(jA) != null) {
            kotlinx.coroutines.m2 m2Var = (kotlinx.coroutines.m2) this.f8217y2.n(jA);
            if (m2Var != null) {
                if (m2Var.isActive()) {
                    m2.a.b(m2Var, null, 1, null);
                } else {
                    z10 = true;
                }
            }
            this.f8217y2.e0(jA);
        }
        if (this.f8215w2 != null) {
            if (this.f8218z2.n(jA) != null) {
                if (!z10 && (function0 = this.f8215w2) != null) {
                    function0.invoke();
                }
                this.f8218z2.e0(jA);
            } else if (!z10) {
                this.f8218z2.j0(jA, new a(kotlinx.coroutines.k.f(Bb(), null, null, new h(jA, null), 3, null)));
            }
        } else if (!z10) {
            Oc().invoke();
        }
        return true;
    }

    @Override // androidx.compose.foundation.d, androidx.compose.ui.node.f2
    public void f7(@qd.l androidx.compose.ui.input.pointer.s sVar, @qd.l androidx.compose.ui.input.pointer.u uVar, long j10) {
        super.f7(sVar, uVar, j10);
        if (this.A2) {
            return;
        }
        if (uVar != androidx.compose.ui.input.pointer.u.Main) {
            if (uVar == androidx.compose.ui.input.pointer.u.Final) {
                vd(sVar);
                return;
            }
            return;
        }
        if (this.B2 == null) {
            if (androidx.compose.foundation.gestures.j5.q(sVar, true, false, 2, null)) {
                zd(sVar.e().get(0));
                return;
            }
            return;
        }
        if (androidx.compose.foundation.gestures.k5.b(sVar)) {
            yd();
        }
        if (!this.F2) {
            List<androidx.compose.ui.input.pointer.f0> listE = sVar.e();
            int size = listE.size();
            for (int i10 = 0; i10 < size; i10++) {
                if (!androidx.compose.ui.input.pointer.t.d(listE.get(i10))) {
                    Cd(sVar, j10);
                    return;
                }
            }
            androidx.compose.ui.input.pointer.f0 f0Var = sVar.e().get(0);
            f0Var.a();
            long jH = f0Var.H();
            androidx.compose.ui.input.pointer.f0 f0Var2 = this.B2;
            Intrinsics.m(f0Var2);
            Dd(jH, f0Var2);
            return;
        }
        List<androidx.compose.ui.input.pointer.f0> listE2 = sVar.e();
        int size2 = listE2.size();
        for (int i11 = 0; i11 < size2; i11++) {
            if (!androidx.compose.ui.input.pointer.t.e(listE2.get(i11))) {
                List<androidx.compose.ui.input.pointer.f0> listE3 = sVar.e();
                int size3 = listE3.size();
                for (int i12 = 0; i12 < size3; i12++) {
                    listE3.get(i12).a();
                }
                return;
            }
        }
        androidx.compose.ui.input.pointer.f0 f0Var3 = sVar.e().get(0);
        f0Var3.a();
        long jH2 = f0Var3.H();
        androidx.compose.ui.input.pointer.f0 f0Var4 = this.B2;
        Intrinsics.m(f0Var4);
        Dd(jH2, f0Var4);
    }

    @Override // androidx.compose.foundation.d, androidx.compose.ui.node.f2
    public void s4() {
        super.s4();
        ud(false);
    }

    @Override // androidx.compose.foundation.d, s0.g
    public void v8(@qd.l s0.c cVar, @qd.l androidx.compose.ui.input.pointer.u uVar) {
        super.v8(cVar, uVar);
        if (uVar != androidx.compose.ui.input.pointer.u.Main) {
            if (uVar == androidx.compose.ui.input.pointer.u.Final) {
                wd(cVar);
                return;
            }
            return;
        }
        if (this.I2 == null) {
            List<s0.f> listC = cVar.c();
            int size = listC.size();
            for (int i10 = 0; i10 < size; i10++) {
                if (androidx.compose.foundation.gestures.b3.h(listC.get(i10))) {
                    Ad(cVar.c().get(0));
                    return;
                }
            }
            return;
        }
        if (!this.M2) {
            List<s0.f> listC2 = cVar.c();
            int size2 = listC2.size();
            for (int i11 = 0; i11 < size2; i11++) {
                if (!a2.g(listC2.get(i11))) {
                    Bd(cVar);
                    return;
                }
            }
            s0.f fVar = cVar.c().get(0);
            fVar.a();
            long jI = fVar.i();
            s0.f fVar2 = this.I2;
            Intrinsics.m(fVar2);
            Ed(jI, fVar2);
            return;
        }
        List<s0.f> listC3 = cVar.c();
        int size3 = listC3.size();
        for (int i12 = 0; i12 < size3; i12++) {
            if (!a2.h(listC3.get(i12))) {
                List<s0.f> listC4 = cVar.c();
                int size4 = listC4.size();
                for (int i13 = 0; i13 < size4; i13++) {
                    listC4.get(i13).a();
                }
                return;
            }
        }
        s0.f fVar3 = cVar.c().get(0);
        fVar3.a();
        long jI2 = fVar3.i();
        s0.f fVar4 = this.I2;
        Intrinsics.m(fVar4);
        Ed(jI2, fVar4);
    }

    public final boolean xd() {
        return this.f8216x2;
    }

    private g2(Function0<Unit> function0, String str, Function0<Unit> function02, Function0<Unit> function03, boolean z10, androidx.compose.foundation.interaction.j jVar, e4 e4Var, boolean z11, boolean z12, String str2, androidx.compose.ui.semantics.n nVar) {
        super(jVar, e4Var, z11, z12, str2, nVar, function0, null);
        this.Q1 = str;
        this.f8214p2 = function02;
        this.f8215w2 = function03;
        this.f8216x2 = z10;
        this.f8217y2 = androidx.collection.f1.j();
        this.f8218z2 = androidx.collection.f1.j();
        this.A2 = !k2.f9701m;
        this.G2 = -1L;
        this.N2 = -1L;
    }
}