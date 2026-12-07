package androidx.compose.ui.node;

import androidx.compose.ui.layout.d3;
import androidx.compose.ui.layout.f3;
import androidx.compose.ui.layout.t2;
import androidx.compose.ui.layout.t3;
import androidx.compose.ui.layout.u3;
import androidx.compose.ui.node.l0;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: LookaheadDelegate.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000¸\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\b!\u0018\u0000 \u008a\u00012\u00020\u00012\u00020\u00022\u00020\u0003:\u0004\u008b\u0001\u008c\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001b\u0010\u0011\u001a\u00020\u0010*\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J+\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ#\u0010 \u001a\u00020\n2\u0012\u0010\u001f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u001e0\u001dH\u0002¢\u0006\u0004\b \u0010!J\u0017\u0010#\u001a\u00020\n2\u0006\u0010\"\u001a\u00020\u0010H\u0016¢\u0006\u0004\b#\u0010$J\u0018\u0010(\u001a\u00020'2\u0006\u0010&\u001a\u00020%H\u0086\u0002¢\u0006\u0004\b(\u0010)J\u0017\u0010*\u001a\u00020'2\u0006\u0010&\u001a\u00020%H&¢\u0006\u0004\b*\u0010)J\u000f\u0010+\u001a\u00020\nH ¢\u0006\u0004\b+\u0010\u0005J\u0013\u0010-\u001a\u00020\n*\u00020,H\u0004¢\u0006\u0004\b-\u0010.J\u001d\u00101\u001a\u00020/2\u0006\u0010\t\u001a\u00020\b2\u0006\u00100\u001a\u00020/¢\u0006\u0004\b1\u00102J\u0017\u00103\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0000¢\u0006\u0004\b3\u00104Jg\u0010@\u001a\u00020?2\u0006\u00105\u001a\u00020'2\u0006\u00106\u001a\u00020'2\u0012\u00108\u001a\u000e\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020'072\u0019\u0010<\u001a\u0015\u0012\u0004\u0012\u00020:\u0012\u0004\u0012\u00020\n\u0018\u000109¢\u0006\u0002\b;2\u0017\u0010>\u001a\u0013\u0012\u0004\u0012\u00020=\u0012\u0004\u0012\u00020\n09¢\u0006\u0002\b;H\u0016¢\u0006\u0004\b@\u0010AJ\u0019\u0010C\u001a\u00020\n2\b\u0010B\u001a\u0004\u0018\u00010?H\u0000¢\u0006\u0004\bC\u0010DJ\u001d\u0010F\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010E\u001a\u00020/¢\u0006\u0004\bF\u0010GJ\u001d\u0010H\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010E\u001a\u00020/¢\u0006\u0004\bH\u0010GR\u001c\u0010L\u001a\b\u0018\u00010IR\u00020\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010KR)\u0010O\u001a\u0015\u0012\u0004\u0012\u00020:\u0012\u0004\u0012\u00020\n\u0018\u000109¢\u0006\u0002\b;8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010NR\u0018\u0010R\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010QR\"\u0010X\u001a\u00020\u00108\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bS\u0010T\u001a\u0004\bU\u0010V\"\u0004\bW\u0010$R\"\u0010\\\u001a\u00020\u00108\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bY\u0010T\u001a\u0004\bZ\u0010V\"\u0004\b[\u0010$R\"\u0010`\u001a\u00020\u00108\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b]\u0010T\u001a\u0004\b^\u0010V\"\u0004\b_\u0010$R\u0017\u0010e\u001a\u00020=8\u0006¢\u0006\f\n\u0004\ba\u0010b\u001a\u0004\bc\u0010dR\u0018\u0010i\u001a\u0004\u0018\u00010f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bg\u0010hR0\u0010m\u001a\u001c\u0012\u0004\u0012\u00020\b\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u001e0\u001d\u0018\u00010j8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bk\u0010lR\u0018\u0010p\u001a\u00060IR\u00020\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bn\u0010oR\u0014\u0010s\u001a\u00020\u00158&X¦\u0004¢\u0006\u0006\u001a\u0004\bq\u0010rR\u0016\u0010v\u001a\u0004\u0018\u00010\u00008&X¦\u0004¢\u0006\u0006\u001a\u0004\bt\u0010uR\u0016\u0010x\u001a\u0004\u0018\u00010\u00008&X¦\u0004¢\u0006\u0006\u001a\u0004\bw\u0010uR\u0014\u0010z\u001a\u00020\u00108&X¦\u0004¢\u0006\u0006\u001a\u0004\by\u0010VR\u0014\u0010\u0007\u001a\u00020\u00068&X¦\u0004¢\u0006\u0006\u001a\u0004\b{\u0010|R\u0015\u0010\u0080\u0001\u001a\u00020}8&X¦\u0004¢\u0006\u0006\u001a\u0004\b~\u0010\u007fR\u0017\u0010\u0083\u0001\u001a\u00020?8 X \u0004¢\u0006\b\u001a\u0006\b\u0081\u0001\u0010\u0082\u0001R\u0018\u0010\u0087\u0001\u001a\u00030\u0084\u00018&X¦\u0004¢\u0006\b\u001a\u0006\b\u0085\u0001\u0010\u0086\u0001R\u0016\u0010\u0089\u0001\u001a\u00020\u00108VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u0088\u0001\u0010V¨\u0006\u008d\u0001"}, d2 = {"Landroidx/compose/ui/node/u0;", "Landroidx/compose/ui/layout/t2;", "Landroidx/compose/ui/node/c1;", "Landroidx/compose/ui/node/h1;", "<init>", "()V", "Landroidx/compose/ui/node/l0;", "layoutNode", "Landroidx/compose/ui/layout/d3;", "ruler", "", "P1", "(Landroidx/compose/ui/node/l0;Landroidx/compose/ui/layout/d3;)V", "j2", "(Landroidx/compose/ui/layout/d3;)Landroidx/compose/ui/node/u0;", "ancestor", "", "m3", "(Landroidx/compose/ui/node/l0;Landroidx/compose/ui/node/l0;)Z", "Landroidx/compose/ui/node/e2;", "placeableResult", "Landroidx/compose/ui/unit/r;", "positionOnScreen", "Landroidx/compose/ui/unit/v;", "size", "S1", "(Landroidx/compose/ui/node/e2;JJ)V", "c2", "(Landroidx/compose/ui/node/e2;)V", "Landroidx/collection/s2;", "Landroidx/compose/ui/node/x2;", "layoutNodes", "u3", "(Landroidx/collection/s2;)V", "newMFR", "Y", "(Z)V", "Landroidx/compose/ui/layout/a;", "alignmentLine", "", "L", "(Landroidx/compose/ui/layout/a;)I", "R1", "C3", "Landroidx/compose/ui/node/m1;", "g3", "(Landroidx/compose/ui/node/m1;)V", "", "defaultValue", "k2", "(Landroidx/compose/ui/layout/d3;F)F", "k3", "(Landroidx/compose/ui/layout/d3;)V", "width", "height", "", "alignmentLines", "Lkotlin/Function1;", "Landroidx/compose/ui/layout/f3;", "Lkotlin/ExtensionFunctionType;", "rulers", "Landroidx/compose/ui/layout/t2$a;", "placementBlock", "Landroidx/compose/ui/layout/g1;", "Ma", "(IILjava/util/Map;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/layout/g1;", "result", "g2", "(Landroidx/compose/ui/layout/g1;)V", "value", "w3", "(Landroidx/compose/ui/layout/d3;F)V", "v3", "Landroidx/compose/ui/node/u0$c;", "g", "Landroidx/compose/ui/node/u0$c;", "_rulerScope", "h", "Lkotlin/jvm/functions/Function1;", "rulersLambda", "i", "Landroidx/compose/ui/node/e2;", "cachedRulerPlaceableResult", "j", "Z", "M0", "()Z", "H3", "isPlacedUnderMotionFrameOfReference", "k", "p3", "W3", "isShallowPlacing", "l", "n3", "L3", "isPlacingForAlignment", "m", "Landroidx/compose/ui/layout/t2$a;", "F2", "()Landroidx/compose/ui/layout/t2$a;", "placementScope", "Landroidx/compose/ui/node/j2;", "n", "Landroidx/compose/ui/node/j2;", "rulerValues", "Landroidx/collection/r2;", "o", "Landroidx/collection/r2;", "rulerReaders", "b3", "()Landroidx/compose/ui/node/u0$c;", "rulerScope", "L2", "()J", "position", "q2", "()Landroidx/compose/ui/node/u0;", "child", "A2", "parent", "y2", "hasMeasureResult", "C5", "()Landroidx/compose/ui/node/l0;", "Landroidx/compose/ui/layout/j0;", "X", "()Landroidx/compose/ui/layout/j0;", "coordinates", "z2", "()Landroidx/compose/ui/layout/g1;", "measureResult", "Landroidx/compose/ui/node/b;", "l2", "()Landroidx/compose/ui/node/b;", "alignmentLinesOwner", "M7", "isLookingAhead", "p", "c", "b", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
@SourceDebugExtension({"SMAP\nLookaheadDelegate.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LookaheadDelegate.kt\nandroidx/compose/ui/node/LookaheadCapablePlaceable\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 ScatterMap.kt\nandroidx/collection/ScatterMap\n+ 4 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n+ 5 ScatterSet.kt\nandroidx/collection/MutableScatterSet\n+ 6 ScatterSet.kt\nandroidx/collection/ScatterSet\n+ 7 ScatterMap.kt\nandroidx/collection/MutableScatterMap\n+ 8 LookaheadDelegate.kt\nandroidx/compose/ui/node/LookaheadDelegateKt\n+ 9 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n+ 10 OwnerSnapshotObserver.kt\nandroidx/compose/ui/node/OwnerSnapshotObserver\n*L\n1#1,686:1\n1#2:687\n1#2:766\n372#3,3:688\n329#3,6:691\n339#3,3:698\n342#3,2:702\n345#3,6:733\n375#3:739\n329#3,6:741\n339#3,3:748\n342#3,2:752\n345#3,6:758\n372#3,3:774\n329#3,6:777\n339#3,3:784\n342#3,9:788\n375#3:797\n372#3,3:798\n329#3,6:801\n339#3,3:808\n342#3,9:812\n375#3:821\n372#3,3:824\n329#3,6:827\n339#3,3:834\n342#3,9:838\n375#3:847\n1399#4:697\n1270#4:701\n1399#4:747\n1270#4:751\n1399#4:783\n1270#4:787\n1399#4:807\n1270#4:811\n1399#4:833\n1270#4:837\n1399#4:858\n1270#4:862\n809#5,2:704\n812#5,4:722\n816#5:732\n200#6,16:706\n217#6,6:726\n231#6,3:848\n200#6,7:851\n211#6,3:859\n214#6,9:863\n234#6:872\n842#7:740\n844#7,4:754\n848#7:764\n683#7:765\n394#8:767\n395#8,2:770\n398#8:773\n57#9,2:768\n60#9:772\n138#10,2:822\n*S KotlinDebug\n*F\n+ 1 LookaheadDelegate.kt\nandroidx/compose/ui/node/LookaheadCapablePlaceable\n*L\n177#1:766\n170#1:688,3\n170#1:691,6\n170#1:698,3\n170#1:702,2\n170#1:733,6\n170#1:739\n171#1:741,6\n171#1:748,3\n171#1:752,2\n171#1:758,6\n245#1:774,3\n245#1:777,6\n245#1:784,3\n245#1:788,9\n245#1:797\n271#1:798,3\n271#1:801,6\n271#1:808,3\n271#1:812,9\n271#1:821\n304#1:824,3\n304#1:827,6\n304#1:834,3\n304#1:838,9\n304#1:847\n170#1:697\n170#1:701\n171#1:747\n171#1:751\n245#1:783\n245#1:787\n271#1:807\n271#1:811\n304#1:833\n304#1:837\n314#1:858\n314#1:862\n170#1:704,2\n170#1:722,4\n170#1:732\n170#1:706,16\n170#1:726,6\n314#1:848,3\n314#1:851,7\n314#1:859,3\n314#1:863,9\n314#1:872\n171#1:740\n171#1:754,4\n171#1:764\n177#1:765\n215#1:767\n215#1:770,2\n215#1:773\n215#1:768,2\n215#1:772\n285#1:822,2\n*E\n"})
public abstract class u0 extends androidx.compose.ui.layout.t2 implements c1, h1 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int f34802q = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.m
    private c f34804g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.m
    private Function1<? super f3, Unit> f34805h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.m
    private e2 f34806i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f34807j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f34808k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f34809l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @qd.l
    private final t2.a f34810m = androidx.compose.ui.layout.u2.a(this);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @qd.m
    private j2 f34811n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @qd.m
    private androidx.collection.r2<d3, androidx.collection.s2<x2<l0>>> f34812o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @qd.l
    public static final b f34801p = new b();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @qd.l
    private static final Function1<e2, Unit> f34803r = a.f34813b;

    /* JADX INFO: compiled from: LookaheadDelegate.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/node/e2;", "result", "", "d", "(Landroidx/compose/ui/node/e2;)V"}, k = 3, mv = {2, 1, 0})
    static final class a extends Lambda implements Function1<e2, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f34813b = new a(1);

        a() {
            super(1);
        }

        public final void d(e2 e2Var) {
            if (e2Var.E3()) {
                e2Var.a().c2(e2Var);
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(e2 e2Var) {
            d(e2Var);
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: LookaheadDelegate.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/compose/ui/node/u0$b;", "", "<init>", "()V", "Lkotlin/Function1;", "Landroidx/compose/ui/node/e2;", "", "onCommitAffectingRuler", "Lkotlin/jvm/functions/Function1;", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b {
        private b() {
        }

        public b(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: compiled from: LookaheadDelegate.kt */
    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\b\u001a\u00020\u0007*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0005H\u0096\u0004¢\u0006\u0004\b\b\u0010\tJ\u001c\u0010\u000b\u001a\u00020\u0007*\u00020\n2\u0006\u0010\u0006\u001a\u00020\u0005H\u0096\u0004¢\u0006\u0004\b\u000b\u0010\fR\"\u0010\u0014\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\"\u0010\u001c\u001a\u00020\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\"\u0010 \u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u0017\u001a\u0004\b\u0016\u0010\u0019\"\u0004\b\u001f\u0010\u001bR\u0014\u0010$\u001a\u00020!8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010#R\u0014\u0010&\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010%R\u0014\u0010(\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b'\u0010%¨\u0006)"}, d2 = {"Landroidx/compose/ui/node/u0$c;", "Landroidx/compose/ui/layout/f3;", "<init>", "(Landroidx/compose/ui/node/u0;)V", "Landroidx/compose/ui/layout/d3;", "", "value", "", "Q2", "(Landroidx/compose/ui/layout/d3;F)V", "Landroidx/compose/ui/layout/u3;", "C6", "(Landroidx/compose/ui/layout/u3;F)V", "", "a", "Z", "i", "()Z", "w", "(Z)V", "coordinatesAccessed", "Landroidx/compose/ui/unit/r;", "b", "J", "o", "()J", "z", "(J)V", "positionOnScreen", "Landroidx/compose/ui/unit/v;", "c", "G", "size", "Landroidx/compose/ui/layout/j0;", "X", "()Landroidx/compose/ui/layout/j0;", "coordinates", "()F", "density", "s0", "fontScale", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private final class c implements f3 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f34814a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f34815b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f34816c;

        public c() {
            androidx.compose.ui.unit.r.f37255b.getClass();
            this.f34815b = androidx.compose.ui.unit.r.f37257d;
            androidx.compose.ui.unit.v.f37266b.getClass();
            this.f34816c = androidx.compose.ui.unit.v.f37267c;
        }

        @Override // androidx.compose.ui.layout.f3
        public void C6(@qd.l u3 u3Var, float f10) {
            u0.this.v3(u3Var, f10);
        }

        public final void G(long j10) {
            this.f34816c = j10;
        }

        @Override // androidx.compose.ui.layout.f3
        public void Q2(@qd.l d3 d3Var, float f10) {
            u0.this.w3(d3Var, f10);
        }

        @Override // androidx.compose.ui.layout.f3
        @qd.l
        public androidx.compose.ui.layout.j0 X() {
            this.f34814a = true;
            androidx.compose.ui.layout.j0 j0VarX = u0.this.X();
            long j10 = this.f34815b;
            androidx.compose.ui.unit.r.f37255b.getClass();
            if (androidx.compose.ui.unit.r.k(j10, androidx.compose.ui.unit.r.f37257d)) {
                this.f34815b = androidx.compose.ui.unit.s.g(androidx.compose.ui.layout.k0.j(j0VarX));
                this.f34816c = j0VarX.b();
            }
            u0.this.C5().n0().H();
            return j0VarX;
        }

        @Override // androidx.compose.ui.unit.e
        public float a() {
            return u0.this.a();
        }

        public final long b() {
            return this.f34816c;
        }

        public final boolean i() {
            return this.f34814a;
        }

        public final long o() {
            return this.f34815b;
        }

        @Override // androidx.compose.ui.unit.o
        public float s0() {
            return u0.this.s0();
        }

        public final void w(boolean z10) {
            this.f34814a = z10;
        }

        public final void z(long j10) {
            this.f34815b = j10;
        }
    }

    /* JADX INFO: compiled from: LookaheadDelegate.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "d", "()V"}, k = 3, mv = {2, 1, 0})
    static final class d extends Lambda implements Function0<Unit> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ long f34819c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ long f34820d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ e2 f34821e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(long j10, long j11, e2 e2Var) {
            super(0);
            this.f34819c = j10;
            this.f34820d = j11;
            this.f34821e = e2Var;
        }

        public final void d() {
            u0.this.b3().w(false);
            u0.this.b3().z(this.f34819c);
            u0.this.b3().G(this.f34820d);
            Function1<f3, Unit> function1X = this.f34821e.b().x();
            if (function1X != null) {
                function1X.invoke(u0.this.b3());
            }
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            d();
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: LookaheadDelegate.kt */
    @Metadata(d1 = {"\u00005\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007R \u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00050\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR'\u0010\u0015\u001a\u0015\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0010¢\u0006\u0002\b\u00128VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"androidx/compose/ui/node/u0$e", "Landroidx/compose/ui/layout/g1;", "", "y", "()V", "", "getWidth", "()I", "width", "getHeight", "height", "", "Landroidx/compose/ui/layout/a;", "w", "()Ljava/util/Map;", "alignmentLines", "Lkotlin/Function1;", "Landroidx/compose/ui/layout/f3;", "Lkotlin/ExtensionFunctionType;", "x", "()Lkotlin/jvm/functions/Function1;", "rulers", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class e implements androidx.compose.ui.layout.g1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f34822a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f34823b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Map<androidx.compose.ui.layout.a, Integer> f34824c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Function1<f3, Unit> f34825d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Function1<t2.a, Unit> f34826e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ u0 f34827f;

        /* JADX WARN: Multi-variable type inference failed */
        e(int i10, int i11, Map<androidx.compose.ui.layout.a, Integer> map, Function1<? super f3, Unit> function1, Function1<? super t2.a, Unit> function12, u0 u0Var) {
            this.f34822a = i10;
            this.f34823b = i11;
            this.f34824c = map;
            this.f34825d = function1;
            this.f34826e = function12;
            this.f34827f = u0Var;
        }

        @Override // androidx.compose.ui.layout.g1
        public int getHeight() {
            return this.f34823b;
        }

        @Override // androidx.compose.ui.layout.g1
        public int getWidth() {
            return this.f34822a;
        }

        @Override // androidx.compose.ui.layout.g1
        public Map<androidx.compose.ui.layout.a, Integer> w() {
            return this.f34824c;
        }

        @Override // androidx.compose.ui.layout.g1
        public Function1<f3, Unit> x() {
            return this.f34825d;
        }

        @Override // androidx.compose.ui.layout.g1
        public void y() {
            this.f34826e.invoke(this.f34827f.F2());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x009f A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void P1(l0 l0Var, d3 d3Var) {
        char c10;
        long j10;
        long j11;
        long j12;
        int i10;
        int i11;
        long[] jArr;
        long[] jArr2;
        long j13;
        int i12;
        char c11;
        long j14;
        int i13;
        int i14;
        int i15;
        boolean z10;
        androidx.collection.r2<d3, androidx.collection.s2<x2<l0>>> r2Var = this.f34812o;
        char c12 = 7;
        long j15 = -9187201950435737472L;
        int i16 = 8;
        if (r2Var != null) {
            Object[] objArr = r2Var.f6002c;
            long[] jArr3 = r2Var.f6000a;
            int length = jArr3.length - 2;
            if (length >= 0) {
                int i17 = 0;
                j11 = 128;
                while (true) {
                    long j16 = jArr3[i17];
                    j12 = 255;
                    if ((((~j16) << c12) & j16 & j15) != j15) {
                        int i18 = 8 - ((~(i17 - length)) >>> 31);
                        int i19 = 0;
                        while (i19 < i18) {
                            if ((j16 & 255) < 128) {
                                c11 = c12;
                                androidx.collection.s2 s2Var = (androidx.collection.s2) objArr[(i17 << 3) + i19];
                                j14 = j15;
                                Object[] objArr2 = s2Var.f6033b;
                                long[] jArr4 = s2Var.f6032a;
                                int length2 = jArr4.length - 2;
                                if (length2 >= 0) {
                                    int i20 = i16;
                                    int i21 = 0;
                                    while (true) {
                                        int i22 = length2;
                                        long j17 = jArr4[i21];
                                        jArr2 = jArr3;
                                        j13 = j16;
                                        if ((((~j17) << c11) & j17 & j14) != j14) {
                                            int i23 = 8 - ((~(i21 - i22)) >>> 31);
                                            int i24 = 0;
                                            while (i24 < i23) {
                                                if ((j17 & 255) < 128) {
                                                    int i25 = (i21 << 3) + i24;
                                                    l0 l0Var2 = (l0) ((x2) objArr2[i25]).get();
                                                    i14 = i24;
                                                    if (l0Var2 != null) {
                                                        boolean z11 = l0Var2.z();
                                                        i15 = i19;
                                                        z10 = z11;
                                                        if (z10) {
                                                            s2Var.n0(i25);
                                                        }
                                                    } else {
                                                        i15 = i19;
                                                    }
                                                    if (z10) {
                                                    }
                                                } else {
                                                    i14 = i24;
                                                    i15 = i19;
                                                }
                                                j17 >>= i20;
                                                i24 = i14 + 1;
                                                i19 = i15;
                                            }
                                            i12 = i19;
                                            if (i23 != i20) {
                                                break;
                                            }
                                        } else {
                                            i12 = i19;
                                        }
                                        length2 = i22;
                                        if (i21 == length2) {
                                            break;
                                        }
                                        i21++;
                                        jArr3 = jArr2;
                                        j16 = j13;
                                        i19 = i12;
                                        i20 = 8;
                                    }
                                } else {
                                    jArr2 = jArr3;
                                    j13 = j16;
                                    i12 = i19;
                                }
                                i13 = 8;
                            } else {
                                jArr2 = jArr3;
                                j13 = j16;
                                i12 = i19;
                                c11 = c12;
                                j14 = j15;
                                i13 = i16;
                            }
                            i16 = i13;
                            j16 = j13 >> i13;
                            c12 = c11;
                            j15 = j14;
                            i19 = i12 + 1;
                            jArr3 = jArr2;
                        }
                        jArr = jArr3;
                        c10 = c12;
                        j10 = j15;
                        if (i18 != i16) {
                            break;
                        }
                    } else {
                        jArr = jArr3;
                        c10 = c12;
                        j10 = j15;
                    }
                    if (i17 == length) {
                        break;
                    }
                    i17++;
                    c12 = c10;
                    j15 = j10;
                    jArr3 = jArr;
                    i16 = 8;
                }
            } else {
                c10 = 7;
                j10 = -9187201950435737472L;
                j11 = 128;
                j12 = 255;
            }
        }
        androidx.collection.r2<d3, androidx.collection.s2<x2<l0>>> r2Var2 = this.f34812o;
        if (r2Var2 != null) {
            long[] jArr5 = r2Var2.f6000a;
            int length3 = jArr5.length - 2;
            if (length3 >= 0) {
                int i26 = 0;
                while (true) {
                    long j18 = jArr5[i26];
                    if ((((~j18) << c10) & j18 & j10) != j10) {
                        int i27 = 8 - ((~(i26 - length3)) >>> 31);
                        for (int i28 = 0; i28 < i27; i28++) {
                            if ((j18 & j12) < j11) {
                                int i29 = (i26 << 3) + i28;
                                if (((androidx.collection.s2) r2Var2.f6002c[i29]).r()) {
                                    r2Var2.o0(i29);
                                }
                            }
                            j18 >>= 8;
                        }
                        if (i27 != 8) {
                            break;
                        }
                    }
                    if (i26 == length3) {
                        break;
                    } else {
                        i26++;
                    }
                }
            }
        }
        androidx.collection.r2<d3, androidx.collection.s2<x2<l0>>> r2Var3 = this.f34812o;
        if (r2Var3 == null) {
            i10 = 0;
            i11 = 1;
            r2Var3 = new androidx.collection.r2<>(0, 1, null);
            this.f34812o = r2Var3;
        } else {
            i10 = 0;
            i11 = 1;
        }
        Object objP = r2Var3.p(d3Var);
        if (objP == null) {
            objP = new androidx.collection.s2(i10, i11, null);
            r2Var3.q0(d3Var, objP);
        }
        ((androidx.collection.s2) objP).d0(new x2(l0Var));
    }

    private final void S1(e2 e2Var, long j10, long j11) {
        b2 b2VarB;
        androidx.collection.r2<d3, androidx.collection.s2<x2<l0>>> r2Var = this.f34812o;
        j2 j2Var = this.f34811n;
        if (j2Var == null) {
            j2Var = new j2();
            this.f34811n = j2Var;
        }
        z1 z1VarK0 = C5().K0();
        if (z1VarK0 != null && (b2VarB = z1VarK0.B()) != null) {
            b2VarB.f34526a.m(e2Var, f34803r, new d(j10, j11, e2Var));
        }
        j2Var.d(M7(), this, r2Var);
    }

    static void V1(u0 u0Var, e2 e2Var, long j10, long j11, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: captureRulers-OSxE8f4");
        }
        if ((i10 & 2) != 0) {
            androidx.compose.ui.unit.r.f37255b.getClass();
            j10 = androidx.compose.ui.unit.r.f37257d;
        }
        long j12 = j10;
        if ((i10 & 4) != 0) {
            androidx.compose.ui.unit.v.f37266b.getClass();
            j11 = androidx.compose.ui.unit.v.f37267c;
        }
        u0Var.S1(e2Var, j12, j11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final c b3() {
        c cVar = this.f34804g;
        if (cVar != null) {
            return cVar;
        }
        c cVar2 = new c();
        this.f34804g = cVar2;
        return cVar2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c2(e2 e2Var) {
        if (this.f34809l) {
            return;
        }
        Function1<f3, Unit> function1X = e2Var.b().x();
        androidx.collection.r2<d3, androidx.collection.s2<x2<l0>>> r2Var = this.f34812o;
        if (function1X != null) {
            V1(this, e2Var, 0L, 0L, 6, null);
            this.f34805h = function1X;
            return;
        }
        if (r2Var != null) {
            Object[] objArr = r2Var.f6002c;
            long[] jArr = r2Var.f6000a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i10 = 0;
                while (true) {
                    long j10 = jArr[i10];
                    if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i11 = 8 - ((~(i10 - length)) >>> 31);
                        for (int i12 = 0; i12 < i11; i12++) {
                            if ((255 & j10) < 128) {
                                u3((androidx.collection.s2) objArr[(i10 << 3) + i12]);
                            }
                            j10 >>= 8;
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
            }
            r2Var.K();
        }
    }

    private final u0 j2(d3 d3Var) {
        u0 u0VarA2;
        u0 u0Var = this;
        while (true) {
            j2 j2Var = u0Var.f34811n;
            if ((j2Var != null && j2Var.b(d3Var)) || (u0VarA2 = u0Var.A2()) == null) {
                break;
            }
            u0Var = u0VarA2;
        }
        return u0Var;
    }

    private final boolean m3(l0 l0Var, l0 l0Var2) {
        if (l0Var == l0Var2) {
            return true;
        }
        l0 l0VarL0 = l0Var.L0();
        if (l0VarL0 != null) {
            return m3(l0VarL0, l0Var2);
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void u3(androidx.collection.s2<x2<l0>> s2Var) {
        l0 l0Var;
        Object[] objArr = s2Var.f6033b;
        long[] jArr = s2Var.f6032a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i10 = 0;
        while (true) {
            long j10 = jArr[i10];
            if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i11 = 8 - ((~(i10 - length)) >>> 31);
                for (int i12 = 0; i12 < i11; i12++) {
                    if ((255 & j10) < 128 && (l0Var = (l0) ((x2) objArr[(i10 << 3) + i12]).get()) != null) {
                        if (M7()) {
                            l0Var.S1(false);
                        } else {
                            l0Var.W1(false);
                        }
                    }
                    j10 >>= 8;
                }
                if (i11 != 8) {
                    return;
                }
            }
            if (i10 == length) {
                return;
            } else {
                i10++;
            }
        }
    }

    @qd.m
    public abstract u0 A2();

    public abstract void C3();

    @qd.l
    public abstract l0 C5();

    @qd.l
    public final t2.a F2() {
        return this.f34810m;
    }

    public void H3(boolean z10) {
        this.f34807j = z10;
    }

    @Override // androidx.compose.ui.layout.j1
    public final int L(@qd.l androidx.compose.ui.layout.a aVar) {
        int iR1;
        if (y2() && (iR1 = R1(aVar)) != Integer.MIN_VALUE) {
            return iR1 + ((int) (aVar instanceof t3 ? q1() >> 32 : q1() & 4294967295L));
        }
        return Integer.MIN_VALUE;
    }

    public abstract long L2();

    public final void L3(boolean z10) {
        this.f34809l = z10;
    }

    @Override // androidx.compose.ui.node.h1
    public boolean M0() {
        return this.f34807j;
    }

    @Override // androidx.compose.ui.layout.b0
    public boolean M7() {
        return false;
    }

    @Override // androidx.compose.ui.layout.h1
    @qd.l
    public androidx.compose.ui.layout.g1 Ma(int i10, int i11, @qd.l Map<androidx.compose.ui.layout.a, Integer> map, @qd.m Function1<? super f3, Unit> function1, @qd.l Function1<? super t2.a, Unit> function12) {
        if (!((i10 & (-16777216)) == 0 && ((-16777216) & i11) == 0)) {
            u0.a.i("Size(" + i10 + " x " + i11 + ") is out of range. Each dimension must be between 0 and 16777215.");
        }
        return new e(i10, i11, map, function1, function12, this);
    }

    public abstract int R1(@qd.l androidx.compose.ui.layout.a aVar);

    public final void W3(boolean z10) {
        this.f34808k = z10;
    }

    @qd.l
    public abstract androidx.compose.ui.layout.j0 X();

    @Override // androidx.compose.ui.node.h1
    public void Y(boolean z10) {
        u0 u0VarA2 = A2();
        l0 l0VarC5 = u0VarA2 != null ? u0VarA2.C5() : null;
        if (Intrinsics.g(l0VarC5, C5())) {
            H3(z10);
            return;
        }
        if ((l0VarC5 != null ? l0VarC5.p0() : null) != l0.e.LayingOut) {
            if ((l0VarC5 != null ? l0VarC5.p0() : null) != l0.e.LookaheadLayingOut) {
                return;
            }
        }
        H3(z10);
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x011f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g2(@qd.m androidx.compose.ui.layout.g1 g1Var) {
        char c10;
        char c11;
        androidx.collection.r2<d3, androidx.collection.s2<x2<l0>>> r2Var = this.f34812o;
        char c12 = 7;
        if (g1Var == null) {
            if (r2Var != null) {
                Object[] objArr = r2Var.f6002c;
                long[] jArr = r2Var.f6000a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i10 = 0;
                    while (true) {
                        long j10 = jArr[i10];
                        if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i11 = 8 - ((~(i10 - length)) >>> 31);
                            for (int i12 = 0; i12 < i11; i12++) {
                                if ((j10 & 255) < 128) {
                                    u3((androidx.collection.s2) objArr[(i10 << 3) + i12]);
                                }
                                j10 >>= 8;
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
                }
            }
            if (r2Var != null) {
                r2Var.K();
            }
            j2 j2Var = this.f34811n;
            if (j2Var != null) {
                j2Var.a();
                return;
            }
            return;
        }
        if (this.f34809l) {
            return;
        }
        Function1<f3, Unit> function1X = g1Var.x();
        if (function1X != null) {
            boolean z10 = this.f34805h != function1X;
            androidx.compose.ui.unit.r.f37255b.getClass();
            long jG = androidx.compose.ui.unit.r.f37257d;
            androidx.compose.ui.unit.v.f37266b.getClass();
            long jB = androidx.compose.ui.unit.v.f37267c;
            if (!z10 && b3().i()) {
                androidx.compose.ui.layout.j0 j0VarX = X();
                jG = androidx.compose.ui.unit.s.g(androidx.compose.ui.layout.k0.j(j0VarX));
                jB = j0VarX.b();
                z10 = (androidx.compose.ui.unit.r.k(jG, b3().o()) && androidx.compose.ui.unit.v.h(jB, b3().b())) ? false : true;
            }
            long j11 = jG;
            long j12 = jB;
            if (z10) {
                e2 e2Var = this.f34806i;
                if (e2Var != null) {
                    e2Var.c(g1Var);
                } else {
                    e2Var = new e2(g1Var, this);
                    this.f34806i = e2Var;
                }
                S1(e2Var, j11, j12);
                this.f34805h = g1Var.x();
                return;
            }
            return;
        }
        if (r2Var != null) {
            Object[] objArr2 = r2Var.f6002c;
            long[] jArr2 = r2Var.f6000a;
            int length2 = jArr2.length - 2;
            if (length2 >= 0) {
                int i13 = 0;
                while (true) {
                    long j13 = jArr2[i13];
                    if ((((~j13) << c12) & j13 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i14 = 8 - ((~(i13 - length2)) >>> 31);
                        int i15 = 0;
                        while (i15 < i14) {
                            if ((j13 & 255) < 128) {
                                c11 = c12;
                                u3((androidx.collection.s2) objArr2[(i13 << 3) + i15]);
                            } else {
                                c11 = c12;
                            }
                            j13 >>= 8;
                            i15++;
                            c12 = c11;
                        }
                        c10 = c12;
                        if (i14 != 8) {
                            break;
                        }
                    } else {
                        c10 = c12;
                    }
                    if (i13 == length2) {
                        break;
                    }
                    i13++;
                    c12 = c10;
                }
            }
            r2Var.K();
        }
    }

    protected final void g3(@qd.l m1 m1Var) {
        androidx.compose.ui.node.a aVarW;
        m1 m1VarV6 = m1Var.v6();
        if (!Intrinsics.g(m1VarV6 != null ? m1VarV6.C5() : null, m1Var.C5())) {
            ((b1) m1Var.l2()).w().q();
            return;
        }
        androidx.compose.ui.node.b bVarY0 = ((b1) m1Var.l2()).y0();
        if (bVarY0 == null || (aVarW = bVarY0.w()) == null) {
            return;
        }
        aVarW.q();
    }

    public final float k2(@qd.l d3 d3Var, float f10) {
        if (this.f34809l) {
            return f10;
        }
        u0 u0Var = this;
        while (true) {
            j2 j2Var = u0Var.f34811n;
            float fC = j2Var != null ? j2Var.c(d3Var, Float.NaN) : Float.NaN;
            if (!Float.isNaN(fC)) {
                u0Var.P1(C5(), d3Var);
                return d3Var.a(fC, u0Var.X(), X());
            }
            u0 u0VarA2 = u0Var.A2();
            if (u0VarA2 == null) {
                u0Var.P1(C5(), d3Var);
                return f10;
            }
            u0Var = u0VarA2;
        }
    }

    public final void k3(@qd.l d3 d3Var) {
        androidx.collection.r2<d3, androidx.collection.s2<x2<l0>>> r2Var = j2(d3Var).f34812o;
        androidx.collection.s2<x2<l0>> s2Var = r2Var != null ? (androidx.collection.s2) r2Var.l0(d3Var) : null;
        if (s2Var != null) {
            u3(s2Var);
        }
    }

    @qd.l
    public abstract androidx.compose.ui.node.b l2();

    public final boolean n3() {
        return this.f34809l;
    }

    public final boolean p3() {
        return this.f34808k;
    }

    @qd.m
    public abstract u0 q2();

    public final void v3(@qd.l d3 d3Var, float f10) {
        j2 j2Var = this.f34811n;
        if (j2Var == null) {
            j2Var = new j2();
            this.f34811n = j2Var;
        }
        if (getLayoutDirection() != androidx.compose.ui.unit.x.Ltr) {
            f10 = w1() - f10;
        }
        j2Var.e(d3Var, f10);
    }

    public final void w3(@qd.l d3 d3Var, float f10) {
        j2 j2Var = this.f34811n;
        if (j2Var == null) {
            j2Var = new j2();
            this.f34811n = j2Var;
        }
        j2Var.e(d3Var, f10);
    }

    public abstract boolean y2();

    @qd.l
    public abstract androidx.compose.ui.layout.g1 z2();
}