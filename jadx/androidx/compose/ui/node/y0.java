package androidx.compose.ui.node;

import android.os.Trace;
import androidx.compose.ui.node.i2;
import androidx.compose.ui.node.l0;
import androidx.compose.ui.node.z1;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: MeasureAndLayoutDelegate.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0014\b\u0001\u0018\u00002\u00020\u0001:\u0001;B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\f\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\f\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000e\u0010\u0005J\u0017\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000f\u0010\u0005J&\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\t2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\r0\u0011H\u0082\b¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J!\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0017\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J+\u0010\u001b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0017\u001a\u00020\t2\b\b\u0002\u0010\u001a\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001d\u0010\u0016J\u001f\u0010\u001e\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010!\u001a\u00020\r2\u0006\u0010 \u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\tH\u0002¢\u0006\u0004\b!\u0010\u001fJ\u001f\u0010\"\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\tH\u0002¢\u0006\u0004\b\"\u0010\u001fJ\u001b\u0010#\u001a\u00020\t*\u00020\u00022\u0006\u0010\u0017\u001a\u00020\tH\u0002¢\u0006\u0004\b#\u0010\u0019J\u0015\u0010$\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b$\u0010%J\u001f\u0010'\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010&\u001a\u00020\t¢\u0006\u0004\b'\u0010\u0019J\u001f\u0010(\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010&\u001a\u00020\t¢\u0006\u0004\b(\u0010\u0019J\u001f\u0010)\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010&\u001a\u00020\t¢\u0006\u0004\b)\u0010\u0019J\u001f\u0010*\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010&\u001a\u00020\t¢\u0006\u0004\b*\u0010\u0019J\u0015\u0010+\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b+\u0010\u0005J\u001f\u0010-\u001a\u00020\t2\u0010\b\u0002\u0010,\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u0011¢\u0006\u0004\b-\u0010.J\r\u0010/\u001a\u00020\r¢\u0006\u0004\b/\u0010\u0016J\u001d\u00100\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b0\u00101J\u0015\u00104\u001a\u00020\r2\u0006\u00103\u001a\u000202¢\u0006\u0004\b4\u00105J\u001d\u00106\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\t¢\u0006\u0004\b6\u0010\u001fJ\u0017\u00108\u001a\u00020\r2\b\b\u0002\u00107\u001a\u00020\t¢\u0006\u0004\b8\u00109J\u0015\u0010:\u001a\u00020\r2\u0006\u0010 \u001a\u00020\u0002¢\u0006\u0004\b:\u0010\u0005R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\u0014\u0010@\u001a\u00020=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?R\"\u0010F\u001a\u00020\t8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bA\u0010B\u001a\u0004\bC\u0010D\"\u0004\bE\u00109R\u0016\u0010H\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010BR\u0014\u0010K\u001a\u00020I8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010JR\u001a\u0010N\u001a\b\u0012\u0004\u0012\u0002020L8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u0010MR$\u0010T\u001a\u00020O2\u0006\u0010P\u001a\u00020O8F@BX\u0086\u000e¢\u0006\f\n\u0004\bQ\u0010\u001b\u001a\u0004\bR\u0010SR\u001a\u0010V\u001a\b\u0012\u0004\u0012\u00020U0L8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010MR\u0018\u0010X\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010WR$\u0010_\u001a\u0004\u0018\u00010Y8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010Z\u001a\u0004\b[\u0010\\\"\u0004\b]\u0010^R\u0016\u0010b\u001a\u0004\u0018\u00010`8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010aR\u0018\u0010e\u001a\u00020\t*\u00020\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bc\u0010dR\u0018\u0010g\u001a\u00020\t*\u00020\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bf\u0010dR\u0018\u0010i\u001a\u00020\t*\u00020\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bh\u0010dR\u0018\u0010k\u001a\u00020\t*\u00020\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bj\u0010dR\u0018\u0010m\u001a\u00020\t*\u00020\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bl\u0010dR\u0018\u0010o\u001a\u00020\t*\u00020\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bn\u0010dR\u0011\u0010q\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\bp\u0010DR\u0011\u0010s\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\br\u0010D¨\u0006t"}, d2 = {"Landroidx/compose/ui/node/y0;", "", "Landroidx/compose/ui/node/l0;", "root", "<init>", "(Landroidx/compose/ui/node/l0;)V", "layoutNode", "Landroidx/compose/ui/unit/c;", "constraints", "", "h", "(Landroidx/compose/ui/node/l0;Landroidx/compose/ui/unit/c;)Z", "i", "", "L", "k", "fullPass", "Lkotlin/Function0;", "block", "F", "(ZLkotlin/jvm/functions/Function0;)V", "e", "()V", "affectsLookahead", "H", "(Landroidx/compose/ui/node/l0;Z)Z", "shouldTraceMeasure", "J", "(Landroidx/compose/ui/node/l0;ZZ)Z", "j", "M", "(Landroidx/compose/ui/node/l0;Z)V", "node", "E", "m", "C", "Y", "(J)V", "forced", "P", "U", "N", "S", "R", "onLayout", "y", "(Lkotlin/jvm/functions/Function0;)Z", "B", "A", "(Landroidx/compose/ui/node/l0;J)V", "Landroidx/compose/ui/node/z1$b;", "listener", "G", "(Landroidx/compose/ui/node/z1$b;)V", "l", "forceDispatch", "f", "(Z)V", "D", "a", "Landroidx/compose/ui/node/l0;", "Landroidx/compose/ui/node/p;", "b", "Landroidx/compose/ui/node/p;", "relayoutNodes", "c", "Z", "p", "()Z", "W", "duringMeasureLayout", "d", "duringFullMeasureLayoutPass", "Landroidx/compose/ui/node/v1;", "Landroidx/compose/ui/node/v1;", "onPositionedDispatcher", "Landroidx/compose/runtime/collection/d;", "Landroidx/compose/runtime/collection/d;", "onLayoutCompletedListeners", "", "value", "g", "t", "()J", "measureIteration", "Landroidx/compose/ui/node/y0$a;", "postponedMeasureRequests", "Landroidx/compose/ui/unit/c;", "rootConstraints", "Landroidx/compose/ui/node/i2$a;", "Landroidx/compose/ui/node/i2$a;", "w", "()Landroidx/compose/ui/node/i2$a;", "X", "(Landroidx/compose/ui/node/i2$a;)V", "uncaughtExceptionHandler", "Landroidx/compose/ui/node/s0;", "Landroidx/compose/ui/node/s0;", "consistencyChecker", "x", "(Landroidx/compose/ui/node/l0;)Z", "isUsedInMeasureOrLayout", "v", "remeasureCanAffectParentSize", "u", "measuredByPlacedParent", "o", "canAffectPlacedParent", "n", "canAffectParentInLookahead", "s", "lookaheadRemeasureCanAffectParentSize", "q", "hasPendingMeasureOrLayout", "r", "hasPendingOnPositionedCallbacks", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nMeasureAndLayoutDelegate.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MeasureAndLayoutDelegate.kt\nandroidx/compose/ui/node/MeasureAndLayoutDelegate\n+ 2 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n+ 4 DepthSortedSet.kt\nandroidx/compose/ui/node/DepthSortedSetsForDifferentPasses\n+ 5 DepthSortedSet.kt\nandroidx/compose/ui/node/DepthSortedSet\n+ 6 MeasureAndLayoutDelegate.kt\nandroidx/compose/ui/node/MeasureAndLayoutDelegateKt\n+ 7 AndroidTrace.android.kt\nandroidx/compose/ui/util/AndroidTrace_androidKt\n+ 8 LayoutNode.kt\nandroidx/compose/ui/node/LayoutNode\n+ 9 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n*L\n1#1,891:1\n529#1:910\n530#1:913\n532#1,10:915\n545#1,3:950\n542#1,9:953\n529#1:962\n530#1:965\n532#1,10:967\n545#1,3:995\n542#1,9:998\n529#1:1020\n530#1:1023\n532#1:1025\n533#1,18:1030\n1107#2:892\n1085#2,2:893\n1107#2:895\n1085#2,2:896\n103#3,4:898\n103#3,4:902\n57#3,4:906\n103#3,2:911\n106#3:914\n103#3,2:963\n106#3:966\n103#3,4:1016\n103#3,2:1021\n106#3:1024\n103#3,4:1026\n103#3,4:1057\n103#3,4:1061\n103#3,4:1065\n57#3,4:1142\n103#3,4:1146\n222#4,5:925\n227#4,19:931\n107#5:930\n871#6,2:977\n874#6,2:984\n871#6,2:986\n874#6,2:993\n871#6,2:1079\n874#6,2:1086\n871#6,2:1088\n874#6,2:1095\n871#6,2:1097\n874#6,2:1104\n871#6,2:1106\n874#6,2:1113\n879#6,2:1115\n882#6,2:1122\n879#6,2:1124\n882#6,2:1131\n27#7,5:979\n27#7,5:988\n27#7,5:1081\n27#7,5:1090\n27#7,5:1099\n27#7,5:1108\n27#7,5:1117\n27#7,5:1126\n27#7,5:1159\n213#8:1007\n213#8:1048\n213#8:1150\n424#9,8:1008\n424#9,8:1049\n643#9,2:1069\n424#9,8:1071\n519#9:1133\n424#9,8:1134\n424#9,8:1151\n*S KotlinDebug\n*F\n+ 1 MeasureAndLayoutDelegate.kt\nandroidx/compose/ui/node/MeasureAndLayoutDelegate\n*L\n401#1:910\n401#1:913\n401#1:915,10\n401#1:950,3\n401#1:953,9\n443#1:962\n443#1:965\n443#1:967,10\n443#1:995,3\n443#1:998,9\n488#1:1020\n488#1:1023\n488#1:1025\n488#1:1030,18\n70#1:892\n70#1:893,2\n91#1:895\n91#1:896,2\n78#1:898,4\n100#1:902,4\n141#1:906,4\n401#1:911,2\n401#1:914\n443#1:963,2\n443#1:966\n487#1:1016,4\n488#1:1021,2\n488#1:1024\n488#1:1026,4\n529#1:1057,4\n532#1:1061,4\n533#1:1065,4\n736#1:1142,4\n741#1:1146,4\n403#1:925,5\n403#1:931,19\n403#1:930\n444#1:977,2\n444#1:984,2\n459#1:986,2\n459#1:993,2\n591#1:1079,2\n591#1:1086,2\n599#1:1088,2\n599#1:1095,2\n604#1:1097,2\n604#1:1104,2\n613#1:1106,2\n613#1:1113,2\n664#1:1115,2\n664#1:1122,2\n671#1:1124,2\n671#1:1131,2\n444#1:979,5\n459#1:988,5\n591#1:1081,5\n599#1:1090,5\n604#1:1099,5\n613#1:1108,5\n664#1:1117,5\n671#1:1126,5\n811#1:1159,5\n467#1:1007\n517#1:1048\n759#1:1150\n467#1:1008,8\n517#1:1049,8\n553#1:1069,2\n557#1:1071,8\n691#1:1133\n692#1:1134,8\n759#1:1151,8\n*E\n"})
public final class y0 {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f34896l = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final l0 f34897a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final p f34898b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f34899c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f34900d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final v1 f34901e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.collection.d<z1.b> f34902f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f34903g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.collection.d<a> f34904h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.m
    private androidx.compose.ui.unit.c f34905i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.m
    private i2.a f34906j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.m
    private final s0 f34907k;

    /* JADX INFO: compiled from: MeasureAndLayoutDelegate.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\t\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000e\u0010\r\u001a\u0004\b\f\u0010\u000f¨\u0006\u0010"}, d2 = {"Landroidx/compose/ui/node/y0$a;", "", "Landroidx/compose/ui/node/l0;", "node", "", "isLookahead", "isForced", "<init>", "(Landroidx/compose/ui/node/l0;ZZ)V", "a", "Landroidx/compose/ui/node/l0;", "()Landroidx/compose/ui/node/l0;", "b", "Z", "c", "()Z", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @androidx.compose.runtime.internal.y0(parameters = 0)
    public static final class a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final int f34908d = 8;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final l0 f34909a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f34910b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f34911c;

        public a(@qd.l l0 l0Var, boolean z10, boolean z11) {
            this.f34909a = l0Var;
            this.f34910b = z10;
            this.f34911c = z11;
        }

        @qd.l
        public final l0 a() {
            return this.f34909a;
        }

        public final boolean b() {
            return this.f34911c;
        }

        public final boolean c() {
            return this.f34910b;
        }
    }

    /* JADX INFO: compiled from: MeasureAndLayoutDelegate.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f34912a;

        static {
            int[] iArr = new int[l0.e.values().length];
            try {
                iArr[l0.e.LookaheadMeasuring.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[l0.e.Measuring.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[l0.e.LookaheadLayingOut.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[l0.e.LayingOut.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[l0.e.Idle.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f34912a = iArr;
        }
    }

    public y0(@qd.l l0 l0Var) {
        this.f34897a = l0Var;
        z1.a aVar = z1.T;
        p pVar = new p(aVar.a());
        this.f34898b = pVar;
        this.f34901e = new v1();
        this.f34902f = new androidx.compose.runtime.collection.d<>(new z1.b[16], 0);
        this.f34903g = 1L;
        androidx.compose.runtime.collection.d<a> dVar = new androidx.compose.runtime.collection.d<>(new a[16], 0);
        this.f34904h = dVar;
        this.f34907k = aVar.a() ? new s0(l0Var, pVar, dVar.i()) : null;
    }

    private final boolean C(l0 l0Var, boolean z10) {
        return z10 ? l0Var.r0() : l0Var.w0();
    }

    private final void E(l0 l0Var, boolean z10) {
        if (C(l0Var, z10)) {
            K(this, l0Var, z10, false, 4, null);
        }
    }

    private final void F(boolean z10, Function0<Unit> function0) {
        if (!this.f34897a.z()) {
            u0.a.g("performMeasureAndLayout called with unattached root");
        }
        if (!this.f34897a.b0()) {
            u0.a.g("performMeasureAndLayout called with unplaced root");
        }
        if (this.f34899c) {
            u0.a.g("performMeasureAndLayout called during measure layout");
        }
        if (this.f34905i != null) {
            this.f34899c = true;
            this.f34900d = z10;
            try {
                function0.invoke();
            } catch (Throwable th) {
                try {
                    i2.a aVar = this.f34906j;
                    if (aVar == null) {
                        throw th;
                    }
                    aVar.a(th);
                } finally {
                    this.f34899c = false;
                    this.f34900d = false;
                }
            }
            s0 s0Var = this.f34907k;
            if (s0Var != null) {
                s0Var.a();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean H(l0 l0Var, boolean z10) {
        androidx.compose.ui.unit.c cVar;
        boolean zI;
        l0 l0VarL0;
        boolean zH;
        boolean z11 = false;
        if (l0Var.c0()) {
            return false;
        }
        if (x(l0Var)) {
            if (l0Var == this.f34897a) {
                cVar = this.f34905i;
                Intrinsics.m(cVar);
            } else {
                cVar = null;
            }
            if (z10) {
                if (l0Var.r0()) {
                    if (androidx.compose.runtime.tooling.h.f31399b) {
                        Trace.beginSection("Compose:lookaheadMeasure");
                        try {
                            zH = h(l0Var, cVar);
                            Trace.endSection();
                        } finally {
                        }
                    } else {
                        zH = h(l0Var, cVar);
                    }
                    z11 = zH;
                }
                if ((z11 || l0Var.q0()) && Intrinsics.g(l0Var.n1(), Boolean.TRUE)) {
                    if (androidx.compose.runtime.tooling.h.f31399b) {
                        Trace.beginSection("Compose:lookaheadLayout");
                        try {
                            l0Var.s1();
                            Unit unit = Unit.f107790a;
                        } finally {
                        }
                    } else {
                        l0Var.s1();
                    }
                }
            } else {
                if (!l0Var.w0()) {
                    zI = false;
                } else if (androidx.compose.runtime.tooling.h.f31399b) {
                    Trace.beginSection("Compose:measure");
                    try {
                        zI = i(l0Var, cVar);
                        Trace.endSection();
                    } finally {
                    }
                } else {
                    zI = i(l0Var, cVar);
                }
                if (l0Var.o0() && (l0Var == this.f34897a || ((l0VarL0 = l0Var.L0()) != null && l0VarL0.b0() && l0Var.m1()))) {
                    if (androidx.compose.runtime.tooling.h.f31399b) {
                        Trace.beginSection("Compose:layout");
                        try {
                            if (l0Var == this.f34897a) {
                                l0Var.K1(0, 0);
                            } else {
                                l0Var.Q1();
                            }
                            Unit unit2 = Unit.f107790a;
                            Trace.endSection();
                        } catch (Throwable th) {
                            throw th;
                        }
                    } else if (l0Var == this.f34897a) {
                        l0Var.K1(0, 0);
                    } else {
                        l0Var.Q1();
                    }
                    this.f34901e.d(l0Var);
                    s0 s0Var = this.f34907k;
                    if (s0Var != null) {
                        s0Var.a();
                    }
                }
                z11 = zI;
            }
            j();
        }
        return z11;
    }

    static /* synthetic */ boolean I(y0 y0Var, l0 l0Var, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = true;
        }
        return y0Var.H(l0Var, z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean J(l0 l0Var, boolean z10, boolean z11) {
        androidx.compose.ui.unit.c cVar;
        boolean zI;
        boolean z12 = false;
        if (l0Var.c0()) {
            return false;
        }
        if (x(l0Var)) {
            if (l0Var == this.f34897a) {
                cVar = this.f34905i;
                Intrinsics.m(cVar);
            } else {
                cVar = null;
            }
            if (z10) {
                if (l0Var.r0()) {
                    if (androidx.compose.runtime.tooling.h.f31399b && z11) {
                        Trace.beginSection("Compose:lookaheadMeasure");
                        try {
                            zI = h(l0Var, cVar);
                        } finally {
                        }
                    } else {
                        zI = h(l0Var, cVar);
                    }
                    z12 = zI;
                }
                j();
            } else {
                if (l0Var.w0()) {
                    if (androidx.compose.runtime.tooling.h.f31399b && z11) {
                        Trace.beginSection("Compose:measure");
                        try {
                            zI = i(l0Var, cVar);
                            Trace.endSection();
                        } finally {
                        }
                    } else {
                        zI = i(l0Var, cVar);
                    }
                    z12 = zI;
                }
                j();
            }
        }
        return z12;
    }

    static /* synthetic */ boolean K(y0 y0Var, l0 l0Var, boolean z10, boolean z11, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = true;
        }
        if ((i10 & 4) != 0) {
            z11 = false;
        }
        return y0Var.J(l0Var, z10, z11);
    }

    private final void L(l0 l0Var) {
        androidx.compose.runtime.collection.d<l0> dVarT0 = l0Var.T0();
        Object[] objArr = dVarT0.f29587a;
        int iJ = dVarT0.J();
        for (int i10 = 0; i10 < iJ; i10++) {
            l0 l0Var2 = (l0) objArr[i10];
            if (v(l0Var2)) {
                if (r0.a(l0Var2)) {
                    M(l0Var2, true);
                } else {
                    L(l0Var2);
                }
            }
        }
    }

    private final void M(l0 l0Var, boolean z10) {
        androidx.compose.ui.unit.c cVar;
        if (l0Var.c0()) {
            return;
        }
        if (l0Var == this.f34897a) {
            cVar = this.f34905i;
            Intrinsics.m(cVar);
        } else {
            cVar = null;
        }
        if (z10) {
            h(l0Var, cVar);
        } else {
            i(l0Var, cVar);
        }
    }

    public static /* synthetic */ boolean O(y0 y0Var, l0 l0Var, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return y0Var.N(l0Var, z10);
    }

    public static /* synthetic */ boolean Q(y0 y0Var, l0 l0Var, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return y0Var.P(l0Var, z10);
    }

    public static /* synthetic */ boolean T(y0 y0Var, l0 l0Var, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return y0Var.S(l0Var, z10);
    }

    public static /* synthetic */ boolean V(y0 y0Var, l0 l0Var, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return y0Var.U(l0Var, z10);
    }

    private final void e() {
        androidx.compose.runtime.collection.d<z1.b> dVar = this.f34902f;
        Object[] objArr = dVar.f29587a;
        int iJ = dVar.J();
        for (int i10 = 0; i10 < iJ; i10++) {
            ((z1.b) objArr[i10]).r();
        }
        this.f34902f.clear();
    }

    public static /* synthetic */ void g(y0 y0Var, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        y0Var.f(z10);
    }

    private final boolean h(l0 l0Var, androidx.compose.ui.unit.c cVar) {
        if (l0Var.t0() == null) {
            return false;
        }
        boolean zQ1 = cVar != null ? l0Var.q1(cVar) : l0.r1(l0Var, null, 1, null);
        l0 l0VarL0 = l0Var.L0();
        if (zQ1 && l0VarL0 != null) {
            if (l0VarL0.t0() == null) {
                l0.Z1(l0VarL0, false, false, false, 3, null);
                return zQ1;
            }
            if (l0Var.B0() == l0.g.InMeasureBlock) {
                l0.V1(l0VarL0, false, false, false, 3, null);
                return zQ1;
            }
            if (l0Var.B0() == l0.g.InLayoutBlock) {
                l0.T1(l0VarL0, false, 1, null);
            }
        }
        return zQ1;
    }

    private final boolean i(l0 l0Var, androidx.compose.ui.unit.c cVar) {
        boolean zM1 = cVar != null ? l0Var.M1(cVar) : l0.N1(l0Var, null, 1, null);
        l0 l0VarL0 = l0Var.L0();
        if (zM1 && l0VarL0 != null) {
            if (l0Var.A0() == l0.g.InMeasureBlock) {
                l0.Z1(l0VarL0, false, false, false, 3, null);
                return zM1;
            }
            if (l0Var.A0() == l0.g.InLayoutBlock) {
                l0.X1(l0VarL0, false, 1, null);
            }
        }
        return zM1;
    }

    private final void j() {
        if (this.f34904h.J() != 0) {
            androidx.compose.runtime.collection.d<a> dVar = this.f34904h;
            Object[] objArr = dVar.f29587a;
            int iJ = dVar.J();
            for (int i10 = 0; i10 < iJ; i10++) {
                a aVar = (a) objArr[i10];
                if (aVar.a().z()) {
                    if (aVar.c()) {
                        l0.V1(aVar.a(), aVar.b(), false, false, 2, null);
                    } else {
                        l0.Z1(aVar.a(), aVar.b(), false, false, 2, null);
                    }
                }
            }
            this.f34904h.clear();
        }
    }

    private final void k(l0 l0Var) {
        androidx.compose.runtime.collection.d<l0> dVarT0 = l0Var.T0();
        Object[] objArr = dVarT0.f29587a;
        int iJ = dVarT0.J();
        for (int i10 = 0; i10 < iJ; i10++) {
            l0 l0Var2 = (l0) objArr[i10];
            if (Intrinsics.g(l0Var2.n1(), Boolean.TRUE) && !l0Var2.c0()) {
                if (this.f34898b.f(l0Var2, true)) {
                    l0Var2.s1();
                }
                k(l0Var2);
            }
        }
    }

    private final void m(l0 l0Var, boolean z10) {
        androidx.compose.runtime.collection.d<l0> dVarT0 = l0Var.T0();
        Object[] objArr = dVarT0.f29587a;
        int iJ = dVarT0.J();
        for (int i10 = 0; i10 < iJ; i10++) {
            l0 l0Var2 = (l0) objArr[i10];
            if ((!z10 && v(l0Var2)) || (z10 && s(l0Var2))) {
                if (r0.a(l0Var2) && !z10) {
                    if (l0Var2.r0() && this.f34898b.f(l0Var2, true)) {
                        K(this, l0Var2, true, false, 4, null);
                    } else {
                        l(l0Var2, true);
                    }
                }
                E(l0Var2, z10);
                if (!(z10 ? l0Var2.r0() : l0Var2.w0())) {
                    m(l0Var2, z10);
                }
            }
        }
        E(l0Var, z10);
    }

    private final boolean n(l0 l0Var) {
        androidx.compose.ui.node.b bVarO;
        androidx.compose.ui.node.a aVarW;
        if (l0Var.r0()) {
            return (l0Var.B0() == l0.g.NotUsed && ((bVarO = l0Var.n0().o()) == null || (aVarW = ((x0) bVarO).w()) == null || !aVarW.l())) ? false : true;
        }
        return false;
    }

    private final boolean o(l0 l0Var) {
        return l0Var.w0() && u(l0Var);
    }

    private final boolean s(l0 l0Var) {
        androidx.compose.ui.node.b bVarO;
        androidx.compose.ui.node.a aVarW;
        return l0Var.B0() == l0.g.InMeasureBlock || !((bVarO = l0Var.n0().o()) == null || (aVarW = ((x0) bVarO).w()) == null || !aVarW.l());
    }

    private final boolean u(l0 l0Var) {
        do {
            if (l0Var.A0() == l0.g.NotUsed && !((b1) l0Var.n0().b()).w().l()) {
                l0 l0VarL0 = l0Var.L0();
                if ((l0VarL0 != null ? l0VarL0.p0() : null) != l0.e.Measuring) {
                    return false;
                }
            }
            l0Var = l0Var.L0();
            if (l0Var == null) {
                return false;
            }
        } while (!l0Var.b0());
        return true;
    }

    private final boolean v(l0 l0Var) {
        return l0Var.A0() == l0.g.InMeasureBlock || ((b1) l0Var.n0().b()).w().l();
    }

    private final boolean x(l0 l0Var) {
        return l0Var.b0() || l0Var.m1() || o(l0Var) || Intrinsics.g(l0Var.n1(), Boolean.TRUE) || n(l0Var) || l0Var.Q();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ boolean z(y0 y0Var, Function0 function0, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            function0 = null;
        }
        return y0Var.y(function0);
    }

    public final void A(@qd.l l0 l0Var, long j10) {
        if (l0Var.c0()) {
            return;
        }
        if (l0Var.equals(this.f34897a)) {
            u0.a.g("measureAndLayout called on root");
        }
        if (!this.f34897a.z()) {
            u0.a.g("performMeasureAndLayout called with unattached root");
        }
        if (!this.f34897a.b0()) {
            u0.a.g("performMeasureAndLayout called with unplaced root");
        }
        if (this.f34899c) {
            u0.a.g("performMeasureAndLayout called during measure layout");
        }
        if (this.f34905i != null) {
            this.f34899c = true;
            this.f34900d = false;
            try {
                this.f34898b.k(l0Var);
                if (h(l0Var, androidx.compose.ui.unit.c.a(j10)) || l0Var.q0()) {
                    if (Intrinsics.g(l0Var.n1(), Boolean.TRUE)) {
                        l0Var.s1();
                    }
                }
                k(l0Var);
                i(l0Var, androidx.compose.ui.unit.c.a(j10));
                if (l0Var.o0() && l0Var.b0()) {
                    l0Var.Q1();
                    this.f34901e.d(l0Var);
                }
                j();
            } catch (Throwable th) {
                try {
                    i2.a aVar = this.f34906j;
                    if (aVar == null) {
                        throw th;
                    }
                    aVar.a(th);
                } finally {
                    this.f34899c = false;
                    this.f34900d = false;
                }
            }
            s0 s0Var = this.f34907k;
            if (s0Var != null) {
                s0Var.a();
            }
        }
        e();
    }

    public final void B() {
        if (this.f34898b.i()) {
            if (!this.f34897a.z()) {
                u0.a.g("performMeasureAndLayout called with unattached root");
            }
            if (!this.f34897a.b0()) {
                u0.a.g("performMeasureAndLayout called with unplaced root");
            }
            if (this.f34899c) {
                u0.a.g("performMeasureAndLayout called during measure layout");
            }
            if (this.f34905i != null) {
                this.f34899c = true;
                this.f34900d = false;
                try {
                    if (androidx.compose.runtime.tooling.h.f31399b) {
                        Trace.beginSection("Compose:lookaheadRemeasure");
                        try {
                            if (this.f34898b.g()) {
                                if (this.f34897a.t0() != null) {
                                    M(this.f34897a, true);
                                } else {
                                    L(this.f34897a);
                                }
                            }
                            Unit unit = Unit.f107790a;
                            Trace.endSection();
                        } catch (Throwable th) {
                            throw th;
                        }
                    } else if (this.f34898b.g()) {
                        if (this.f34897a.t0() != null) {
                            M(this.f34897a, true);
                        } else {
                            L(this.f34897a);
                        }
                    }
                    if (androidx.compose.runtime.tooling.h.f31399b) {
                        Trace.beginSection("Compose:remeasure");
                        try {
                            M(this.f34897a, false);
                            Unit unit2 = Unit.f107790a;
                            Trace.endSection();
                        } finally {
                            Trace.endSection();
                        }
                    } else {
                        M(this.f34897a, false);
                    }
                } catch (Throwable th2) {
                    try {
                        i2.a aVar = this.f34906j;
                        if (aVar == null) {
                            throw th2;
                        }
                        aVar.a(th2);
                    } finally {
                        this.f34899c = false;
                        this.f34900d = false;
                    }
                }
                s0 s0Var = this.f34907k;
                if (s0Var != null) {
                    s0Var.a();
                }
            }
        }
    }

    public final void D(@qd.l l0 l0Var) {
        this.f34898b.k(l0Var);
        this.f34901e.f(l0Var);
    }

    public final void G(@qd.l z1.b bVar) {
        this.f34902f.add(bVar);
    }

    public final boolean N(@qd.l l0 l0Var, boolean z10) {
        int i10 = b.f34912a[l0Var.p0().ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 3) {
                    if (i10 != 4 && i10 != 5) {
                        throw new NoWhenBranchMatchedException();
                    }
                }
            }
            if ((l0Var.r0() || l0Var.q0()) && !z10) {
                s0 s0Var = this.f34907k;
                if (s0Var != null) {
                    s0Var.a();
                }
                return false;
            }
            l0Var.u1();
            l0Var.t1();
            if (l0Var.c0()) {
                return false;
            }
            l0 l0VarL0 = l0Var.L0();
            if (Intrinsics.g(l0Var.n1(), Boolean.TRUE) && ((l0VarL0 == null || !l0VarL0.r0()) && (l0VarL0 == null || !l0VarL0.q0()))) {
                this.f34898b.d(l0Var, d0.LookaheadPlacement);
            } else if (l0Var.b0() && ((l0VarL0 == null || !l0VarL0.o0()) && (l0VarL0 == null || !l0VarL0.w0()))) {
                this.f34898b.d(l0Var, d0.Placement);
            }
            return !this.f34900d;
        }
        s0 s0Var2 = this.f34907k;
        if (s0Var2 != null) {
            s0Var2.a();
        }
        return false;
    }

    public final boolean P(@qd.l l0 l0Var, boolean z10) {
        l0 l0VarL0;
        l0 l0VarL02;
        if (!(l0Var.t0() != null)) {
            u0.a.i("Error: requestLookaheadRemeasure cannot be called on a node outside LookaheadScope");
        }
        int i10 = b.f34912a[l0Var.p0().ordinal()];
        if (i10 != 1) {
            if (i10 != 2 && i10 != 3 && i10 != 4) {
                if (i10 != 5) {
                    throw new NoWhenBranchMatchedException();
                }
                if (l0Var.r0() && !z10) {
                    return false;
                }
                l0Var.v1();
                l0Var.w1();
                if (l0Var.c0()) {
                    return false;
                }
                if ((Intrinsics.g(l0Var.n1(), Boolean.TRUE) || n(l0Var)) && ((l0VarL0 = l0Var.L0()) == null || !l0VarL0.r0())) {
                    this.f34898b.d(l0Var, d0.LookaheadMeasurement);
                } else if ((l0Var.b0() || o(l0Var)) && ((l0VarL02 = l0Var.L0()) == null || !l0VarL02.w0())) {
                    this.f34898b.d(l0Var, d0.Measurement);
                }
                return !this.f34900d;
            }
            this.f34904h.add(new a(l0Var, true, z10));
            s0 s0Var = this.f34907k;
            if (s0Var != null) {
                s0Var.a();
            }
        }
        return false;
    }

    public final void R(@qd.l l0 l0Var) {
        this.f34901e.d(l0Var);
    }

    public final boolean S(@qd.l l0 l0Var, boolean z10) {
        int i10 = b.f34912a[l0Var.p0().ordinal()];
        if (i10 == 1 || i10 == 2 || i10 == 3 || i10 == 4) {
            s0 s0Var = this.f34907k;
            if (s0Var != null) {
                s0Var.a();
            }
            return false;
        }
        if (i10 != 5) {
            throw new NoWhenBranchMatchedException();
        }
        l0 l0VarL0 = l0Var.L0();
        boolean z11 = l0VarL0 == null || l0VarL0.b0();
        if (!z10 && (l0Var.w0() || (l0Var.o0() && l0Var.b0() == z11 && l0Var.b0() == l0Var.m1()))) {
            s0 s0Var2 = this.f34907k;
            if (s0Var2 != null) {
                s0Var2.a();
            }
            return false;
        }
        l0Var.t1();
        if (!l0Var.c0() && l0Var.m1() && z11) {
            if ((l0VarL0 == null || !l0VarL0.o0()) && (l0VarL0 == null || !l0VarL0.w0())) {
                this.f34898b.d(l0Var, d0.Placement);
            }
            if (!this.f34900d) {
                return true;
            }
        }
        return false;
    }

    public final boolean U(@qd.l l0 l0Var, boolean z10) {
        int i10 = b.f34912a[l0Var.p0().ordinal()];
        if (i10 != 1 && i10 != 2) {
            if (i10 != 3 && i10 != 4) {
                if (i10 != 5) {
                    throw new NoWhenBranchMatchedException();
                }
                if (l0Var.w0() && !z10) {
                    return false;
                }
                l0Var.w1();
                if (l0Var.c0()) {
                    return false;
                }
                if (!l0Var.b0() && !o(l0Var)) {
                    return false;
                }
                l0 l0VarL0 = l0Var.L0();
                if (l0VarL0 == null || !l0VarL0.w0()) {
                    this.f34898b.d(l0Var, d0.Measurement);
                }
                return !this.f34900d;
            }
            this.f34904h.add(new a(l0Var, false, z10));
            s0 s0Var = this.f34907k;
            if (s0Var != null) {
                s0Var.a();
            }
        }
        return false;
    }

    public final void W(boolean z10) {
        this.f34899c = z10;
    }

    public final void X(@qd.m i2.a aVar) {
        this.f34906j = aVar;
    }

    public final void Y(long j10) {
        androidx.compose.ui.unit.c cVar = this.f34905i;
        if (cVar == null ? false : androidx.compose.ui.unit.c.g(cVar.x(), j10)) {
            return;
        }
        if (this.f34899c) {
            u0.a.g("updateRootConstraints called while measuring");
        }
        this.f34905i = androidx.compose.ui.unit.c.a(j10);
        if (this.f34897a.t0() != null) {
            this.f34897a.v1();
        }
        this.f34897a.w1();
        p pVar = this.f34898b;
        l0 l0Var = this.f34897a;
        pVar.d(l0Var, l0Var.t0() != null ? d0.LookaheadMeasurement : d0.Measurement);
    }

    public final void f(boolean z10) {
        if (z10) {
            this.f34901e.e(this.f34897a);
        }
        if (this.f34901e.c()) {
            Trace.beginSection("Compose:onPositionedCallbacks");
            try {
                this.f34901e.a();
                Unit unit = Unit.f107790a;
            } finally {
                Trace.endSection();
            }
        }
    }

    public final void l(@qd.l l0 l0Var, boolean z10) {
        if (!this.f34899c) {
            u0.a.i("forceMeasureTheSubtree should be executed during the measureAndLayout pass");
        }
        if (C(l0Var, z10)) {
            u0.a.g("node not yet measured");
        }
        m(l0Var, z10);
    }

    public final boolean p() {
        return this.f34899c;
    }

    public final boolean q() {
        return this.f34898b.i();
    }

    public final boolean r() {
        return this.f34901e.c();
    }

    public final long t() {
        if (!this.f34899c) {
            u0.a.g("measureIteration should be only used during the measure/layout pass");
        }
        return this.f34903g;
    }

    @qd.m
    public final i2.a w() {
        return this.f34906j;
    }

    public final boolean y(@qd.m Function0<Unit> function0) {
        boolean z10;
        l0 l0VarE;
        boolean z11;
        boolean z12;
        boolean zJ;
        if (!this.f34897a.z()) {
            u0.a.g("performMeasureAndLayout called with unattached root");
        }
        if (!this.f34897a.b0()) {
            u0.a.g("performMeasureAndLayout called with unplaced root");
        }
        if (this.f34899c) {
            u0.a.g("performMeasureAndLayout called during measure layout");
        }
        boolean z13 = false;
        if (this.f34905i != null) {
            this.f34899c = true;
            this.f34900d = true;
            try {
                if (this.f34898b.i()) {
                    p pVar = this.f34898b;
                    z10 = false;
                    while (true) {
                        try {
                            if (!pVar.f34743a.c()) {
                                l0VarE = pVar.f34743a.e();
                                z12 = l0VarE.t0() != null;
                                z11 = false;
                            } else if (!pVar.f34744b.c()) {
                                l0VarE = pVar.f34744b.e();
                                z12 = l0VarE.t0() != null;
                                z11 = true;
                            } else {
                                if (pVar.f34745c.c()) {
                                    break;
                                }
                                l0VarE = pVar.f34745c.e();
                                z11 = true;
                                z12 = false;
                            }
                            if (z11) {
                                zJ = H(l0VarE, z12);
                            } else {
                                zJ = J(l0VarE, z12, true);
                                if (l0VarE.q0()) {
                                    this.f34898b.d(l0VarE, d0.LookaheadPlacement);
                                }
                                if (l0VarE.o0()) {
                                    this.f34898b.d(l0VarE, d0.Placement);
                                }
                            }
                            if (l0VarE == this.f34897a && zJ) {
                                z10 = true;
                            }
                        } catch (Throwable th) {
                            th = th;
                            try {
                                i2.a aVar = this.f34906j;
                                if (aVar == null) {
                                    throw th;
                                }
                                aVar.a(th);
                            } catch (Throwable th2) {
                                this.f34899c = false;
                                this.f34900d = false;
                                throw th2;
                            }
                        }
                    }
                    if (function0 != null) {
                        function0.invoke();
                    }
                } else {
                    z10 = false;
                }
            } catch (Throwable th3) {
                th = th3;
                z10 = false;
            }
            this.f34899c = false;
            this.f34900d = false;
            z13 = z10;
            s0 s0Var = this.f34907k;
            if (s0Var != null) {
                s0Var.a();
            }
        }
        e();
        return z13;
    }
}