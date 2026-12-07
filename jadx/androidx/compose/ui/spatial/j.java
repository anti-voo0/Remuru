package androidx.compose.ui.spatial;

import android.os.Trace;
import androidx.collection.n2;
import androidx.collection.q0;
import androidx.collection.r0;
import androidx.compose.runtime.internal.y0;
import androidx.compose.ui.focus.x0;
import androidx.compose.ui.focus.z0;
import androidx.compose.ui.g0;
import androidx.compose.ui.graphics.v3;
import androidx.compose.ui.graphics.w3;
import androidx.compose.ui.layout.j0;
import androidx.compose.ui.node.b1;
import androidx.compose.ui.node.j;
import androidx.compose.ui.node.k1;
import androidx.compose.ui.node.l0;
import androidx.compose.ui.node.m1;
import androidx.compose.ui.node.p0;
import androidx.compose.ui.node.y1;
import androidx.compose.ui.unit.r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;

/* JADX INFO: compiled from: RectManager.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0001\u0018\u00002\u00020\u0001B!\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0013\u0010\n\u001a\u00020\t*\u00020\u0003H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\r\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u000e\u0010\u000bJ\u001b\u0010\u0012\u001a\u00020\t*\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0013\u0010\u0015\u001a\u00020\u0014*\u00020\u000fH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0013\u0010\u0018\u001a\u00020\u0017*\u00020\u0003H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\t¢\u0006\u0004\b\u001a\u0010\u001bJ5\u0010#\u001a\u00020\t2\u0006\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u001d\u001a\u00020\u00172\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020 ¢\u0006\u0004\b#\u0010$J\r\u0010%\u001a\u00020\t¢\u0006\u0004\b%\u0010\u001bJ\r\u0010&\u001a\u00020\t¢\u0006\u0004\b&\u0010\u001bJ\u0015\u0010(\u001a\u00020\t2\u0006\u0010'\u001a\u00020\u0014¢\u0006\u0004\b(\u0010)J\r\u0010*\u001a\u00020\t¢\u0006\u0004\b*\u0010\u001bJ\u001d\u0010-\u001a\u0004\u0018\u00010\u00012\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\t0+¢\u0006\u0004\b-\u0010.JA\u00108\u001a\u0002072\u0006\u0010/\u001a\u00020 2\u0006\u00101\u001a\u0002002\u0006\u00102\u001a\u0002002\u0006\u00104\u001a\u0002032\u0012\u0010,\u001a\u000e\u0012\u0004\u0012\u000206\u0012\u0004\u0012\u00020\t05¢\u0006\u0004\b8\u00109JA\u0010:\u001a\u0002072\u0006\u0010/\u001a\u00020 2\u0006\u00101\u001a\u0002002\u0006\u00102\u001a\u0002002\u0006\u00104\u001a\u0002032\u0012\u0010,\u001a\u000e\u0012\u0004\u0012\u000206\u0012\u0004\u0012\u00020\t05¢\u0006\u0004\b:\u00109J\u0017\u0010<\u001a\u00020\t2\b\u0010;\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b<\u0010=J\u0015\u0010>\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u0003¢\u0006\u0004\b>\u0010\u000bJ%\u0010A\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u00032\u0006\u0010?\u001a\u00020\u00142\u0006\u0010@\u001a\u00020\u0014¢\u0006\u0004\bA\u0010BJ\u0015\u0010C\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u0003¢\u0006\u0004\bC\u0010\u000bJ\u0015\u0010D\u001a\u00020\u00172\u0006\u0010\f\u001a\u00020\u0003¢\u0006\u0004\bD\u0010\u0019J\u0015\u0010E\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u0003¢\u0006\u0004\bE\u0010\u000bJ\u001f\u0010H\u001a\u00020\u00142\u0006\u0010F\u001a\u00020 2\u0006\u0010G\u001a\u00020 H\u0000¢\u0006\u0004\bH\u0010IJ9\u0010P\u001a\u0004\u0018\u00010O2\u0006\u0010J\u001a\u00020 2\u0006\u0010K\u001a\u00020 2\u0006\u0010L\u001a\u00020 2\u0006\u0010M\u001a\u00020 2\u0006\u0010N\u001a\u00020 H\u0000¢\u0006\u0004\bP\u0010QJ3\u0010R\u001a\u00020\u0014*\u0002032\u0006\u0010J\u001a\u00020 2\u0006\u0010K\u001a\u00020 2\u0006\u0010L\u001a\u00020 2\u0006\u0010M\u001a\u00020 H\u0000¢\u0006\u0004\bR\u0010SJ\u001b\u0010U\u001a\u00020\u0014*\u00020\u00032\u0006\u0010T\u001a\u00020\u0003H\u0000¢\u0006\u0004\bU\u0010VJ\u0015\u0010W\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u0003¢\u0006\u0004\bW\u0010\u000bR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010YR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010ZR\u0017\u0010_\u001a\u00020[8\u0006¢\u0006\f\n\u0004\b&\u0010\\\u001a\u0004\b]\u0010^R \u0010e\u001a\u00020`8\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\bP\u0010a\u0012\u0004\bd\u0010\u001b\u001a\u0004\bb\u0010cR \u0010h\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0+0f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010gR\u0016\u0010j\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010iR\u0016\u0010k\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010iR\u0016\u0010l\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u0010iR\u0018\u0010n\u001a\u0004\u0018\u00010\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010mR\u0016\u0010p\u001a\u0002008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010oR\u001a\u0010r\u001a\b\u0012\u0004\u0012\u00020\t0+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010qR\u0014\u0010t\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010s¨\u0006u"}, d2 = {"Landroidx/compose/ui/spatial/j;", "", "Landroidx/collection/q0;", "Landroidx/compose/ui/node/l0;", "layoutNodes", "Landroidx/compose/ui/spatial/c;", "executeDelayed", "<init>", "(Landroidx/collection/q0;Landroidx/compose/ui/spatial/c;)V", "", "x", "(Landroidx/compose/ui/node/l0;)V", "layoutNode", "k", "j", "Landroidx/compose/ui/node/m1;", "Lo0/e;", "rect", "b", "(Landroidx/compose/ui/node/m1;Lo0/e;)V", "", "i", "(Landroidx/compose/ui/node/m1;)Z", "Landroidx/compose/ui/unit/r;", "q", "(Landroidx/compose/ui/node/l0;)J", "m", "()V", "screenOffset", "windowOffset", "Landroidx/compose/ui/graphics/v3;", "viewToWindowMatrix", "", "windowWidth", "windowHeight", "D", "(JJ[FII)V", "y", "c", "ensureSomethingScheduled", "z", "(Z)V", "w", "Lkotlin/Function0;", "callback", "s", "(Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "id", "", "throttleMillis", "debounceMillis", "Landroidx/compose/ui/node/j;", "node", "Lkotlin/Function1;", "Landroidx/compose/ui/spatial/l;", "Landroidx/compose/ui/node/j$a;", "u", "(IJJLandroidx/compose/ui/node/j;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/node/j$a;", "t", "token", "A", "(Ljava/lang/Object;)V", "n", "focusable", "gesturable", "C", "(Landroidx/compose/ui/node/l0;ZZ)V", "r", "e", "v", "targetId", "otherId", "p", "(II)Z", "left", "top", "right", "bottom", "containerId", "Landroidx/compose/ui/focus/x0;", "d", "(IIIII)Landroidx/compose/ui/focus/x0;", "l", "(Landroidx/compose/ui/node/j;IIII)Z", "container", "o", "(Landroidx/compose/ui/node/l0;Landroidx/compose/ui/node/l0;)Z", "B", "a", "Landroidx/collection/q0;", "Landroidx/compose/ui/spatial/c;", "Landroidx/compose/ui/spatial/e;", "Landroidx/compose/ui/spatial/e;", "f", "()Landroidx/compose/ui/spatial/e;", "rects", "Landroidx/compose/ui/spatial/m;", "Landroidx/compose/ui/spatial/m;", "g", "()Landroidx/compose/ui/spatial/m;", "h", "throttledCallbacks", "Landroidx/collection/n2;", "Landroidx/collection/n2;", "callbacks", "Z", "isDirty", "isScreenOrWindowDirty", "isFragmented", "Ljava/lang/Object;", "dispatchToken", "J", "scheduledDispatchDeadline", "Lkotlin/jvm/functions/Function0;", "dispatchLambda", "Lo0/e;", "cachedRect", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
@SourceDebugExtension({"SMAP\nRectManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RectManager.kt\nandroidx/compose/ui/spatial/RectManager\n+ 2 ObjectList.kt\nandroidx/collection/ObjectListKt\n+ 3 RectManager.kt\nandroidx/compose/ui/spatial/RectManagerKt\n+ 4 ObjectList.kt\nandroidx/collection/ObjectList\n+ 5 RectList.kt\nandroidx/compose/ui/spatial/RectList\n+ 6 RectList.kt\nandroidx/compose/ui/spatial/RectListKt\n+ 7 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 8 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n+ 9 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n+ 10 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 11 LayoutNode.kt\nandroidx/compose/ui/node/LayoutNode\n+ 12 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n+ 13 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 14 NodeChain.kt\nandroidx/compose/ui/node/NodeChain\n+ 15 DelegatableNode.kt\nandroidx/compose/ui/node/DelegatableNodeKt\n+ 16 Modifier.kt\nandroidx/compose/ui/Modifier$Node\n+ 17 DelegatingNode.kt\nandroidx/compose/ui/node/DelegatingNode\n+ 18 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 19 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 20 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 21 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n*L\n1#1,730:1\n1516#2:731\n701#3:732\n287#4,6:733\n971#5,7:739\n978#5,3:747\n982#5,3:751\n712#5:792\n713#5,8:794\n721#5,4:803\n725#5:809\n728#5,3:887\n1117#6:746\n1072#6:750\n1137#6,3:757\n1051#6:793\n1111#6:802\n1160#6,2:807\n1072#6:810\n1#7:754\n119#8:755\n95#8:756\n119#8:780\n95#8:781\n119#8:811\n119#8:890\n32#9:760\n159#9:782\n159#9:787\n80#10:761\n53#10,3:784\n53#10,3:789\n60#10:892\n85#10:899\n70#10:901\n90#10:908\n213#11:762\n213#11:771\n424#12,8:763\n424#12,8:772\n30#13:783\n30#13:788\n698#14:812\n633#14,6:813\n654#14,3:819\n639#14,2:822\n699#14:831\n642#14,2:879\n657#14,3:881\n644#14:884\n634#14:885\n701#14:886\n573#15:824\n586#15,6:825\n594#15:832\n589#15,9:833\n602#15,2:843\n604#15,8:848\n612#15,9:859\n621#15,8:871\n247#16:842\n240#17,3:845\n243#17,3:868\n1107#18:856\n1085#18,2:857\n65#19:891\n69#19:900\n23#20,5:893\n23#20,5:902\n54#21:898\n59#21:907\n*S KotlinDebug\n*F\n+ 1 RectManager.kt\nandroidx/compose/ui/spatial/RectManager\n*L\n53#1:731\n80#1:732\n112#1:733,6\n113#1:739,7\n113#1:747,3\n113#1:751,3\n583#1:792\n583#1:794,8\n583#1:803,4\n583#1:809\n583#1:887,3\n113#1:746\n113#1:750\n353#1:757,3\n583#1:793\n583#1:802\n583#1:807,2\n583#1:810\n295#1:755\n296#1:756\n416#1:780\n417#1:781\n592#1:811\n615#1:890\n353#1:760\n435#1:782\n447#1:787\n353#1:761\n435#1:784,3\n447#1:789,3\n630#1:892\n631#1:899\n632#1:901\n633#1:908\n369#1:762\n376#1:771\n369#1:763,8\n376#1:772,8\n435#1:783\n447#1:788\n592#1:812\n592#1:813,6\n592#1:819,3\n592#1:822,2\n592#1:831\n592#1:879,2\n592#1:881,3\n592#1:884\n592#1:885\n592#1:886\n592#1:824\n592#1:825,6\n592#1:832\n592#1:833,9\n592#1:843,2\n592#1:848,8\n592#1:859,9\n592#1:871,8\n592#1:842\n592#1:845,3\n592#1:868,3\n592#1:856\n592#1:857,2\n630#1:891\n632#1:900\n630#1:893,5\n632#1:902,5\n631#1:898\n633#1:907\n*E\n"})
public final class j {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int f36097m = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final q0<l0> f36098a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final c f36099b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final e f36100c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final m f36101d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final n2<Function0<Unit>> f36102e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f36103f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f36104g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f36105h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.m
    private Object f36106i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f36107j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.l
    private final Function0<Unit> f36108k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.l
    private final o0.e f36109l;

    /* JADX INFO: compiled from: RectManager.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "d", "()V"}, k = 3, mv = {2, 1, 0})
    @SourceDebugExtension({"SMAP\nRectManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RectManager.kt\nandroidx/compose/ui/spatial/RectManager$dispatchLambda$1\n+ 2 AndroidTrace.android.kt\nandroidx/compose/ui/util/AndroidTrace_androidKt\n*L\n1#1,730:1\n27#2,5:731\n*S KotlinDebug\n*F\n+ 1 RectManager.kt\nandroidx/compose/ui/spatial/RectManager$dispatchLambda$1\n*L\n61#1:731,5\n*E\n"})
    static final class a extends Lambda implements Function0<Unit> {
        a() {
            super(0);
        }

        public final void d() {
            j.this.f36106i = null;
            j jVar = j.this;
            Trace.beginSection("OnPositionedDispatch");
            try {
                jVar.c();
                Unit unit = Unit.f107790a;
            } finally {
                Trace.endSection();
            }
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            d();
            return Unit.f107790a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public j() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    private final void b(m1 m1Var, o0.e eVar) {
        while (m1Var != null) {
            l0 l0VarC5 = m1Var.C5();
            if (m1Var == l0VarC5.H0() && !l0VarC5.h0()) {
                long jE = e(l0VarC5);
                r.f37255b.getClass();
                if (!r.k(jE, r.f37257d)) {
                    eVar.H((((long) Float.floatToRawIntBits((int) (jE & 4294967295L))) & 4294967295L) | (Float.floatToRawIntBits((int) (jE >> 32)) << 32));
                    return;
                }
            }
            y1 y1VarW5 = m1Var.W5();
            if (y1VarW5 != null) {
                float[] fArrB = y1VarW5.b();
                if (!w3.b(fArrB)) {
                    v3.l(fArrB, eVar);
                }
            }
            long jL2 = m1Var.L2();
            eVar.H((((long) Float.floatToRawIntBits((int) (jL2 & 4294967295L))) & 4294967295L) | (Float.floatToRawIntBits((int) (jL2 >> 32)) << 32));
            m1Var = m1Var.y6();
        }
    }

    @androidx.annotation.m1
    public static /* synthetic */ void h() {
    }

    private final boolean i(m1 m1Var) {
        y1 y1VarW5 = m1Var.W5();
        return (y1VarW5 == null || w3.b(y1VarW5.b())) ? false : true;
    }

    private final void j(l0 l0Var) {
        l0Var.i2(true);
        m1 m1VarH0 = l0Var.H0();
        b1 b1VarV0 = l0Var.v0();
        int iZ = b1VarV0.Z();
        int iT0 = b1VarV0.t0();
        o0.e eVar = this.f36109l;
        eVar.B(0.0f, 0.0f, iZ, iT0);
        b(m1VarH0, eVar);
        int iK = (int) eVar.k();
        int iP = (int) eVar.p();
        int iN = (int) eVar.n();
        int iC = (int) eVar.c();
        int iZ2 = l0Var.Z();
        boolean zP = l0Var.P();
        l0Var.e2(true);
        if (!zP || !this.f36100c.B(iZ2, iK, iP, iN, iC)) {
            l0 l0VarL0 = l0Var.L0();
            e.s(this.f36100c, iZ2, iK, iP, iN, iC, l0VarL0 != null ? l0VarL0.Z() : -1, l0Var.D0().s(1024), l0Var.D0().s(16), this.f36101d.m().e(iZ2), 0, 512, null);
        }
        l0Var.s2(false);
        this.f36103f = true;
    }

    private final void k(l0 l0Var) {
        j(l0Var);
        androidx.compose.runtime.collection.d<l0> dVarT0 = l0Var.T0();
        Object[] objArr = dVarT0.f29587a;
        int iJ = dVarT0.J();
        for (int i10 = 0; i10 < iJ; i10++) {
            l0 l0Var2 = (l0) objArr[i10];
            if (l0Var2.b0()) {
                k(l0Var2);
            }
        }
    }

    private final long q(l0 l0Var) {
        m1 m1VarH0 = l0Var.H0();
        r.f37255b.getClass();
        long jS = r.f37256c;
        for (m1 m1VarI0 = l0Var.i0(); m1VarI0 != null && m1VarI0 != m1VarH0; m1VarI0 = m1VarI0.y6()) {
            if (i(m1VarI0)) {
                r.f37255b.getClass();
                return r.f37257d;
            }
            jS = r.s(jS, m1VarI0.L2());
        }
        return jS;
    }

    private final void x(l0 l0Var) {
        if (!l0Var.h0() || i(l0Var.H0())) {
            return;
        }
        l0Var.i2(false);
        if (l0Var.J0()) {
            l0Var.q2(q(l0Var));
            l0Var.r2(false);
        }
        long jI0 = l0Var.I0();
        r.f37255b.getClass();
        if (r.k(jI0, r.f37257d)) {
            return;
        }
        androidx.compose.runtime.collection.d<l0> dVarT0 = l0Var.T0();
        Object[] objArr = dVarT0.f29587a;
        int iJ = dVarT0.J();
        for (int i10 = 0; i10 < iJ; i10++) {
            x((l0) objArr[i10]);
        }
    }

    public final void A(@qd.m Object obj) {
        if ((TypeIntrinsics.B(obj, 0) ? (Function0) obj : null) == null) {
            return;
        }
        this.f36102e.C0(obj);
    }

    public final void B(@qd.l l0 l0Var) {
        this.f36100c.D(l0Var.Z(), false);
    }

    public final void C(@qd.l l0 l0Var, boolean z10, boolean z11) {
        if (l0Var.z()) {
            this.f36100c.C(l0Var.Z(), z10, z11);
        }
    }

    public final void D(long j10, long j11, @qd.l float[] fArr, int i10, int i11) {
        int iC = k.c(fArr);
        m mVar = this.f36101d;
        if ((iC & 2) != 0) {
            fArr = null;
        }
        this.f36104g = mVar.H(j10, j11, fArr, i10, i11) || this.f36104g;
    }

    public final void c() {
        w();
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z10 = this.f36103f;
        boolean z11 = z10 || this.f36104g;
        if (z10) {
            this.f36103f = false;
            n2<Function0<Unit>> n2Var = this.f36102e;
            Object[] objArr = n2Var.f6297a;
            int i10 = n2Var.f6298b;
            for (int i11 = 0; i11 < i10; i11++) {
                ((Function0) objArr[i11]).invoke();
            }
            e eVar = this.f36100c;
            long[] jArr = eVar.f36066a;
            int i12 = eVar.f36068c;
            for (int i13 = 0; i13 < jArr.length - 2 && i13 < i12; i13 += 3) {
                long j10 = jArr[i13 + 2];
                if ((((int) (j10 >> 60)) & 1) != 0) {
                    this.f36101d.h(33554431 & ((int) j10), jArr[i13], jArr[i13 + 1], jCurrentTimeMillis);
                }
            }
            this.f36100c.b();
        }
        if (this.f36104g) {
            this.f36104g = false;
            this.f36101d.g(jCurrentTimeMillis);
        }
        if (z11) {
            this.f36101d.f(jCurrentTimeMillis);
        }
        if (this.f36105h) {
            this.f36105h = false;
            this.f36100c.e();
        }
        this.f36101d.G(jCurrentTimeMillis);
        if (this.f36101d.l() > 0) {
            z(true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01a3  */
    @qd.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final x0 d(int i10, int i11, int i12, int i13, int i14) {
        int i15;
        l0 l0Var;
        byte b10;
        g0.d dVarS;
        z0 z0Var;
        int i16;
        boolean z10;
        l0 l0Var2;
        int i17;
        l0 l0Var3;
        androidx.compose.runtime.collection.d dVar;
        l0 l0VarZ;
        j jVar = this;
        l0 l0Var4 = (l0) jVar.f36098a.n(i14);
        if (l0Var4 == null) {
            return null;
        }
        z0 z0VarM = p0.c(l0Var4).Y().m();
        int iZ = (z0VarM == null || (l0VarZ = androidx.compose.ui.node.k.z(z0VarM)) == null) ? -1 : l0VarZ.Z();
        e eVar = jVar.f36100c;
        int i18 = i11;
        long j10 = (((long) i18) & 4294967295L) | (((long) i10) << 32);
        long j11 = (((long) i13) & 4294967295L) | (((long) i12) << 32);
        long[] jArr = eVar.f36066a;
        int i19 = eVar.f36068c;
        int iD0 = Integer.MAX_VALUE;
        z0 z0Var2 = null;
        int i20 = 0;
        while (i20 < jArr.length - 2 && i20 < i19) {
            int i21 = i20;
            long j12 = jArr[i20 + 2];
            boolean z11 = true;
            if ((((int) (j12 >> 61)) & 1) != 0) {
                if (((((j11 - jArr[i21]) - o0.d.f114482g) | ((jArr[i21 + 1] - j10) - o0.d.f114482g)) & (-9223372034707292160L)) == 0) {
                    int i22 = ((int) j12) & 33554431;
                    l0 l0Var5 = (l0) jVar.f36098a.n(i22);
                    if (l0Var5 != null) {
                        if (iZ == i22) {
                            b10 = -1;
                            if (iZ != -1) {
                                return null;
                            }
                        } else {
                            b10 = -1;
                        }
                        if (l0Var5.d0() >= iD0 || !jVar.o(l0Var5, l0Var4)) {
                            i15 = iD0;
                            l0Var = l0Var4;
                        } else {
                            k1 k1VarD0 = l0Var5.D0();
                            if ((k1.c(k1VarD0) & 1024) != 0) {
                                g0.d dVarL = k1VarD0.l();
                                while (dVarL != null) {
                                    if ((dVarL.Eb() & 1024) != 0) {
                                        androidx.compose.runtime.collection.d dVar2 = null;
                                        dVarS = dVarL;
                                        while (dVarS != null) {
                                            if (dVarS instanceof z0) {
                                                i15 = iD0;
                                                l0Var = l0Var4;
                                                break;
                                            }
                                            if ((dVarS.Eb() & 1024) == 0 || !(dVarS instanceof androidx.compose.ui.node.m)) {
                                                i16 = iD0;
                                                z10 = z11;
                                                l0Var2 = l0Var4;
                                            } else {
                                                g0.d dVarJc = ((androidx.compose.ui.node.m) dVarS).jc();
                                                int i23 = 0;
                                                while (dVarJc != null) {
                                                    if ((dVarJc.Eb() & 1024) != 0) {
                                                        i23++;
                                                        if (i23 == 1) {
                                                            i17 = iD0;
                                                            dVarS = dVarJc;
                                                        } else {
                                                            if (dVar2 == null) {
                                                                i17 = iD0;
                                                                l0Var3 = l0Var4;
                                                                dVar = new androidx.compose.runtime.collection.d(new g0.d[16], 0);
                                                            } else {
                                                                i17 = iD0;
                                                                l0Var3 = l0Var4;
                                                                dVar = dVar2;
                                                            }
                                                            if (dVarS != null) {
                                                                dVar.add(dVarS);
                                                                dVarS = null;
                                                            }
                                                            dVar.add(dVarJc);
                                                            dVar2 = dVar;
                                                            dVarJc = dVarJc.zb();
                                                            iD0 = i17;
                                                            l0Var4 = l0Var3;
                                                        }
                                                    } else {
                                                        i17 = iD0;
                                                    }
                                                    l0Var3 = l0Var4;
                                                    dVarJc = dVarJc.zb();
                                                    iD0 = i17;
                                                    l0Var4 = l0Var3;
                                                }
                                                i16 = iD0;
                                                l0Var2 = l0Var4;
                                                z10 = true;
                                                if (i23 == 1) {
                                                }
                                                z11 = z10;
                                                iD0 = i16;
                                                l0Var4 = l0Var2;
                                            }
                                            dVarS = androidx.compose.ui.node.k.s(dVar2);
                                            z11 = z10;
                                            iD0 = i16;
                                            l0Var4 = l0Var2;
                                        }
                                    }
                                    i15 = iD0;
                                    boolean z12 = z11;
                                    l0Var = l0Var4;
                                    if ((dVarL.yb() & 1024) == 0) {
                                        break;
                                    }
                                    dVarL = dVarL.zb();
                                    z11 = z12;
                                    iD0 = i15;
                                    l0Var4 = l0Var;
                                }
                                i15 = iD0;
                                l0Var = l0Var4;
                                dVarS = null;
                                z0Var = (z0) dVarS;
                                if (z0Var == null) {
                                    if (l(z0Var, i10, i18, i12, i13)) {
                                        z0Var2 = z0Var;
                                        iD0 = l0Var5.d0();
                                    }
                                }
                            } else {
                                i15 = iD0;
                                l0Var = l0Var4;
                                dVarS = null;
                                z0Var = (z0) dVarS;
                                if (z0Var == null) {
                                }
                            }
                        }
                        iD0 = i15;
                    } else {
                        i15 = iD0;
                        l0Var = l0Var4;
                    }
                } else {
                    i15 = iD0;
                    l0Var = l0Var4;
                }
                iD0 = i15;
            }
            i20 = i21 + 3;
            jVar = this;
            i18 = i11;
            l0Var4 = l0Var;
        }
        return z0Var2;
    }

    public final long e(@qd.l l0 l0Var) {
        long jP = this.f36100c.p(l0Var.Z());
        if (jP == Long.MAX_VALUE) {
            r.f37255b.getClass();
            return r.f37257d;
        }
        return (((long) ((int) (jP >> 32))) << 32) | (((long) ((int) jP)) & 4294967295L);
    }

    @qd.l
    public final e f() {
        return this.f36100c;
    }

    @qd.l
    public final m g() {
        return this.f36101d;
    }

    public final boolean l(@qd.l androidx.compose.ui.node.j jVar, int i10, int i11, int i12, int i13) {
        m1 m1VarU = androidx.compose.ui.node.k.u(jVar, 1024);
        l0 l0VarC5 = m1VarU.C5();
        if (m1VarU.equals(l0VarC5.H0())) {
            return true;
        }
        long jJ0 = l0VarC5.H0().j0(j0.F0(l0VarC5.H0(), m1VarU, 0L, false, 6, null));
        long jB = m1VarU.b();
        int iRound = Math.round(Float.intBitsToFloat((int) (jJ0 >> 32)));
        int i14 = ((int) (jB >> 32)) + iRound;
        int iRound2 = Math.round(Float.intBitsToFloat((int) (jJ0 & 4294967295L)));
        return i10 < i14 && i12 > iRound && i11 < ((int) (jB & 4294967295L)) + iRound2 && i13 > iRound2;
    }

    public final void m() {
        this.f36103f = true;
    }

    public final void n(@qd.l l0 l0Var) {
        if (l0Var.P()) {
            this.f36103f = true;
            this.f36100c.u(l0Var.Z());
        }
        z(true);
    }

    public final boolean o(@qd.l l0 l0Var, @qd.l l0 l0Var2) {
        int iD0 = l0Var.d0() - l0Var2.d0();
        if (iD0 <= 0) {
            return false;
        }
        for (int i10 = 0; i10 < iD0; i10++) {
            l0Var = l0Var.L0();
            if (l0Var == null) {
                return false;
            }
        }
        return l0Var == l0Var2;
    }

    public final boolean p(int i10, int i11) {
        l0 l0VarL0;
        l0 l0VarL02;
        l0 l0VarL03 = (l0) this.f36098a.n(i10);
        if (l0VarL03 != null && (l0VarL0 = (l0) this.f36098a.n(i11)) != null && l0VarL03.d0() != 0 && l0VarL0.d0() != 0) {
            while (l0VarL03.d0() > l0VarL0.d0()) {
                l0VarL03 = l0VarL03.L0();
                if (l0VarL03 == null) {
                    return false;
                }
            }
            if (l0VarL03 == l0VarL0) {
                return false;
            }
            while (l0VarL0.d0() > l0VarL03.d0()) {
                l0VarL0 = l0VarL0.L0();
                if (l0VarL0 == null) {
                    return false;
                }
            }
            if (l0VarL03 == l0VarL0) {
                return false;
            }
            l0 l0Var = l0VarL0;
            l0 l0Var2 = l0Var;
            l0 l0Var3 = l0VarL03;
            while (l0VarL03 != l0Var) {
                l0 l0VarL04 = l0VarL03.L0();
                if (l0VarL04 == null || (l0VarL02 = l0Var.L0()) == null) {
                    return false;
                }
                l0Var3 = l0VarL03;
                l0VarL03 = l0VarL04;
                l0Var2 = l0Var;
                l0Var = l0VarL02;
            }
            if (l0Var3.v0().H3() == l0Var2.v0().H3()) {
                return l0Var3.M0() < l0Var2.M0();
            }
            if (l0Var3.v0().H3() < l0Var2.v0().H3()) {
                return true;
            }
        }
        return false;
    }

    public final void r(@qd.l l0 l0Var) {
        long jI0;
        if (l0Var.b0() && l0Var.N0()) {
            l0 l0VarL0 = l0Var.L0();
            if (l0VarL0 != null && !l0VarL0.h0()) {
                if (l0VarL0.J0()) {
                    l0VarL0.r2(false);
                    l0VarL0.q2(q(l0VarL0));
                }
                jI0 = l0VarL0.I0();
            } else if (l0VarL0 == null) {
                r.f37255b.getClass();
                jI0 = r.f37256c;
            } else {
                r.f37255b.getClass();
                jI0 = r.f37257d;
            }
            m1 m1VarH0 = l0Var.H0();
            if (!k.h(jI0) || i(m1VarH0)) {
                k(l0Var);
            } else if (l0Var.h0()) {
                k(l0Var);
                x(l0Var);
            } else {
                long jS = r.s(jI0, m1VarH0.L2());
                b1 b1VarV0 = l0Var.v0();
                int iZ = b1VarV0.Z();
                int iT0 = b1VarV0.t0();
                int iZ2 = l0Var.Z();
                if (!l0Var.P()) {
                    l0Var.e2(true);
                    boolean zS = l0Var.D0().s(1024);
                    boolean zS2 = l0Var.D0().s(16);
                    boolean zE = this.f36101d.m().e(iZ2);
                    if (l0VarL0 != null) {
                        this.f36100c.t(iZ2, l0VarL0.Z(), (int) (jS >> 32), (int) (jS & 4294967295L), iZ, iT0, zS, zS2, zE);
                    } else {
                        int i10 = (int) (jS >> 32);
                        int i11 = (int) (jS & 4294967295L);
                        e.s(this.f36100c, iZ2, i10, i11, i10 + iZ, i11 + iT0, 0, zS, zS2, zE, 0, 544, null);
                    }
                } else if (l0VarL0 != null) {
                    this.f36100c.x(iZ2, l0VarL0.Z(), (int) (jS >> 32), (int) (jS & 4294967295L), iZ, iT0);
                } else {
                    int i12 = (int) (jS >> 32);
                    int i13 = (int) (jS & 4294967295L);
                    this.f36100c.w(iZ2, i12, i13, i12 + iZ, i13 + iT0);
                }
            }
            l0Var.s2(false);
            this.f36103f = true;
            z(true);
        }
    }

    @qd.m
    public final Object s(@qd.l Function0<Unit> function0) {
        this.f36102e.a0(function0);
        return function0;
    }

    @qd.l
    public final j.a t(int i10, long j10, long j11, @qd.l androidx.compose.ui.node.j jVar, @qd.l Function1<? super l, Unit> function1) {
        return this.f36101d.v(i10, j10, j11, jVar, function1);
    }

    @qd.l
    public final j.a u(int i10, long j10, long j11, @qd.l androidx.compose.ui.node.j jVar, @qd.l Function1<? super l, Unit> function1) {
        j.a aVarW = this.f36101d.w(i10, j10, j11, jVar, function1);
        if (androidx.compose.ui.node.k.z(jVar.z()).P()) {
            this.f36100c.D(i10, true);
        }
        this.f36103f = true;
        z(true);
        return aVarW;
    }

    public final void v(@qd.l l0 l0Var) {
        if (l0Var.P()) {
            this.f36100c.z(l0Var.Z());
            l0Var.e2(false);
            l0Var.s2(true);
            this.f36103f = true;
            this.f36105h = true;
        }
    }

    public final void w() {
        Object obj = this.f36106i;
        if (obj != null) {
            this.f36099b.n(obj);
            this.f36106i = null;
        }
    }

    public final void y() {
        m mVar = this.f36101d;
        r.a aVar = r.f37255b;
        aVar.getClass();
        long j10 = r.f37256c;
        aVar.getClass();
        this.f36104g = mVar.H(j10, r.f37256c, null, 0, 0);
    }

    public final void z(boolean z10) {
        boolean z11 = (z10 && this.f36106i == null) ? false : true;
        long jL = this.f36101d.l();
        if (jL >= 0 || !z11) {
            if (this.f36107j == jL && z11) {
                return;
            }
            Object obj = this.f36106i;
            if (obj != null) {
                this.f36099b.n(obj);
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            long jMax = Math.max(jL, ((long) 16) + jCurrentTimeMillis);
            this.f36107j = jMax;
            this.f36106i = this.f36099b.N0(jMax - jCurrentTimeMillis, this.f36108k);
        }
    }

    public j(@qd.l q0<l0> q0Var, @qd.l c cVar) {
        this.f36098a = q0Var;
        this.f36099b = cVar;
        this.f36100c = new e();
        this.f36101d = new m();
        this.f36102e = new n2<>(0, 1, null);
        this.f36107j = -1L;
        this.f36108k = new a();
        this.f36109l = new o0.e(0.0f, 0.0f, 0.0f, 0.0f);
    }

    public /* synthetic */ j(q0 q0Var, c cVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? r0.d() : q0Var, (i10 & 2) != 0 ? b.f36064a : cVar);
    }
}