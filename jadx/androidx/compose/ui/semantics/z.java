package androidx.compose.ui.semantics;

import androidx.compose.runtime.internal.y0;
import androidx.compose.ui.g0;
import androidx.compose.ui.layout.q0;
import androidx.compose.ui.node.i2;
import androidx.compose.ui.node.k1;
import androidx.compose.ui.node.k2;
import androidx.compose.ui.node.l2;
import androidx.compose.ui.node.m1;
import androidx.compose.ui.node.z1;
import androidx.compose.ui.semantics.t;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: SemanticsNode.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0018\b\u0007\u0018\u00002\u00020\u0001B)\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J%\u0010\u0015\u001a\u00020\u00142\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00000\u00112\u0006\u0010\u0013\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J)\u0010\u0019\u001a\u00020\u0014*\u00020\u00062\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00000\u00112\u0006\u0010\u0018\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ3\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00000\u001b2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00000\u00112\u000e\b\u0002\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00000\u0011H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ9\u0010 \u001a\u00020\u0014*\b\u0012\u0004\u0012\u00020\u00000\u00112\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00140\u001eH\u0082\b\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001¢\u0006\u0004\b \u0010!J\u0011\u0010#\u001a\u0004\u0018\u00010\"H\u0002¢\u0006\u0004\b#\u0010$J\u001d\u0010%\u001a\u00020\u00142\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00000\u0011H\u0002¢\u0006\u0004\b%\u0010&J2\u0010,\u001a\u00020\u00002\b\u0010(\u001a\u0004\u0018\u00010'2\u0017\u0010+\u001a\u0013\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020\u00140\u001e¢\u0006\u0002\b*H\u0002¢\u0006\u0004\b,\u0010-J\u0015\u00101\u001a\u0002002\u0006\u0010/\u001a\u00020.¢\u0006\u0004\b1\u00102J9\u00104\u001a\b\u0012\u0004\u0012\u00020\u00000\u001b2\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00000\u00112\b\b\u0002\u00103\u001a\u00020\u00042\b\b\u0002\u0010\u0018\u001a\u00020\u0004H\u0000¢\u0006\u0004\b4\u00105J3\u00107\u001a\b\u0012\u0004\u0012\u00020\u00000\u001b2\b\b\u0002\u00106\u001a\u00020\u00042\b\b\u0002\u00103\u001a\u00020\u00042\b\b\u0002\u0010\u0018\u001a\u00020\u0004H\u0000¢\u0006\u0004\b7\u00108J\u0011\u0010:\u001a\u0004\u0018\u000109H\u0000¢\u0006\u0004\b:\u0010;J\u000f\u0010<\u001a\u00020\u0000H\u0000¢\u0006\u0004\b<\u0010=R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000f\u0010>\u001a\u0004\b?\u0010@R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b<\u0010A\u001a\u0004\bB\u0010CR\u001a\u0010\u0007\u001a\u00020\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b%\u0010D\u001a\u0004\bE\u0010FR\u001a\u0010\t\u001a\u00020\b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b,\u0010G\u001a\u0004\bH\u0010IR\u0018\u0010K\u001a\u0004\u0018\u00010\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010JR\u0017\u0010O\u001a\u0002008\u0006¢\u0006\f\n\u0004\b:\u0010L\u001a\u0004\bM\u0010NR\u0014\u0010P\u001a\u00020\u00048BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bL\u0010CR\u0014\u0010R\u001a\u00020\u00048@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bQ\u0010CR\u0014\u0010T\u001a\u00020\u00048@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bS\u0010CR\u0011\u0010X\u001a\u00020U8F¢\u0006\u0006\u001a\u0004\bV\u0010WR\u0013\u0010\\\u001a\u0004\u0018\u00010Y8F¢\u0006\u0006\u001a\u0004\bZ\u0010[R\u0011\u0010_\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b]\u0010^R\u0014\u0010a\u001a\u00020\u000e8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b`\u0010^R\u0011\u0010e\u001a\u00020b8F¢\u0006\u0006\u001a\u0004\bc\u0010dR\u0011\u0010g\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\bf\u0010^R\u0011\u0010j\u001a\u00020h8F¢\u0006\u0006\u001a\u0004\bi\u0010dR\u0011\u0010l\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\bk\u0010^R\u0011\u0010n\u001a\u00020h8F¢\u0006\u0006\u001a\u0004\bm\u0010dR\u0011\u0010p\u001a\u00020h8F¢\u0006\u0006\u001a\u0004\bo\u0010dR\u0014\u0010r\u001a\u00020\u000e8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bq\u0010^R\u0014\u0010t\u001a\u00020\u00048@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bs\u0010CR\u0011\u0010v\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\bu\u0010IR\u0017\u0010y\u001a\b\u0012\u0004\u0012\u00020\u00000\u001b8F¢\u0006\u0006\u001a\u0004\bw\u0010xR\u001a\u0010{\u001a\b\u0012\u0004\u0012\u00020\u00000\u001b8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bz\u0010xR\u0011\u0010}\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b|\u0010CR\u0013\u0010\u007f\u001a\u0004\u0018\u00010\u00008F¢\u0006\u0006\u001a\u0004\b~\u0010=¨\u0006\u0080\u0001"}, d2 = {"Landroidx/compose/ui/semantics/z;", "", "Landroidx/compose/ui/g0$d;", "outerSemanticsNode", "", "mergingEnabled", "Landroidx/compose/ui/node/l0;", "layoutNode", "Landroidx/compose/ui/semantics/s;", "unmergedConfig", "<init>", "(Landroidx/compose/ui/g0$d;ZLandroidx/compose/ui/node/l0;Landroidx/compose/ui/semantics/s;)V", "Landroidx/compose/ui/layout/j0;", "nodeCoordinates", "Lo0/j;", "a", "(Landroidx/compose/ui/layout/j0;)Lo0/j;", "", "unmergedChildren", "mergedConfig", "", "M", "(Ljava/util/List;Landroidx/compose/ui/semantics/s;)V", "list", "includeDeactivatedNodes", "e", "(Landroidx/compose/ui/node/l0;Ljava/util/List;Z)V", "", "g", "(Ljava/util/List;Ljava/util/List;)Ljava/util/List;", "Lkotlin/Function1;", "block", "j", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;)V", "Landroidx/compose/ui/node/k2;", "i", "()Landroidx/compose/ui/node/k2;", "c", "(Ljava/util/List;)V", "Landroidx/compose/ui/semantics/n;", "role", "Landroidx/compose/ui/semantics/k0;", "Lkotlin/ExtensionFunctionType;", "properties", "d", "(Landroidx/compose/ui/semantics/n;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/semantics/z;", "Landroidx/compose/ui/layout/a;", "alignmentLine", "", "k", "(Landroidx/compose/ui/layout/a;)I", "includeFakeNodes", "N", "(Ljava/util/List;ZZ)Ljava/util/List;", "includeReplacedSemantics", "p", "(ZZZ)Ljava/util/List;", "Landroidx/compose/ui/node/m1;", "f", "()Landroidx/compose/ui/node/m1;", "b", "()Landroidx/compose/ui/semantics/z;", "Landroidx/compose/ui/g0$d;", "w", "()Landroidx/compose/ui/g0$d;", "Z", "v", "()Z", "Landroidx/compose/ui/node/l0;", "u", "()Landroidx/compose/ui/node/l0;", "Landroidx/compose/ui/semantics/s;", "G", "()Landroidx/compose/ui/semantics/s;", "Landroidx/compose/ui/semantics/z;", "fakeNodeParent", "I", "s", "()I", "id", "isMergingSemanticsOfDescendants", "H", "isFake", "L", "isUnmergedLeafNode", "Landroidx/compose/ui/layout/q0;", "t", "()Landroidx/compose/ui/layout/q0;", "layoutInfo", "Landroidx/compose/ui/node/i2;", "C", "()Landroidx/compose/ui/node/i2;", "root", "E", "()Lo0/j;", "touchBoundsInRoot", "F", "unclippedBoundsInRoot", "Landroidx/compose/ui/unit/v;", "D", "()J", "size", "m", "boundsInRoot", "Lo0/g;", "y", "positionInRoot", "n", "boundsInWindow", "z", "positionInWindow", "A", "positionOnScreen", "l", "boundsInParent", "K", "isTransparent", "r", "config", "o", "()Ljava/util/List;", "children", "B", "replacedChildren", "J", "isRoot", "x", "parent", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
@SourceDebugExtension({"SMAP\nSemanticsNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SemanticsNode.kt\nandroidx/compose/ui/semantics/SemanticsNode\n+ 2 SemanticsNode.kt\nandroidx/compose/ui/semantics/SemanticsNodeKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n+ 5 NodeChain.kt\nandroidx/compose/ui/node/NodeChain\n+ 6 DelegatableNode.kt\nandroidx/compose/ui/node/DelegatableNodeKt\n+ 7 Modifier.kt\nandroidx/compose/ui/Modifier$Node\n+ 8 DelegatingNode.kt\nandroidx/compose/ui/node/DelegatingNode\n+ 9 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 10 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n*L\n1#1,555:1\n424#1,7:641\n424#1,7:678\n537#2,10:556\n537#2,10:657\n537#2,3:667\n540#2,7:671\n1#3:566\n91#4:567\n91#4:640\n91#4:653\n91#4:670\n91#4:685\n91#4:686\n91#4:755\n628#5,11:568\n654#5,3:579\n639#5,2:582\n642#5,2:634\n657#5,3:636\n644#5:639\n633#5,6:687\n654#5,3:693\n639#5,2:696\n642#5,2:748\n657#5,3:750\n644#5:753\n634#5:754\n628#5,11:756\n654#5,3:767\n639#5,2:770\n642#5,2:822\n657#5,3:824\n644#5:827\n634#5:828\n629#5:829\n573#6:584\n586#6,12:585\n602#6,2:598\n604#6,8:603\n612#6,9:614\n621#6,8:626\n573#6:698\n586#6,12:699\n602#6,2:712\n604#6,8:717\n612#6,9:728\n621#6,8:740\n573#6:772\n586#6,12:773\n602#6,2:786\n604#6,8:791\n612#6,9:802\n621#6,8:814\n247#7:597\n247#7:711\n247#7:785\n240#8,3:600\n243#8,3:623\n240#8,3:714\n243#8,3:737\n240#8,3:788\n243#8,3:811\n1107#9:611\n1085#9,2:612\n1107#9:725\n1085#9,2:726\n1107#9:799\n1085#9,2:800\n424#10,5:648\n429#10,3:654\n*S KotlinDebug\n*F\n+ 1 SemanticsNode.kt\nandroidx/compose/ui/semantics/SemanticsNode\n*L\n270#1:641,7\n404#1:678,7\n104#1:556,10\n386#1:657,10\n392#1:667,3\n392#1:671,7\n217#1:567\n218#1:640\n312#1:653\n392#1:670\n441#1:685\n453#1:686\n461#1:755\n217#1:568,11\n217#1:579,3\n217#1:582,2\n217#1:634,2\n217#1:636,3\n217#1:639\n453#1:687,6\n453#1:693,3\n453#1:696,2\n453#1:748,2\n453#1:750,3\n453#1:753\n453#1:754\n461#1:756,11\n461#1:767,3\n461#1:770,2\n461#1:822,2\n461#1:824,3\n461#1:827\n461#1:828\n461#1:829\n217#1:584\n217#1:585,12\n217#1:598,2\n217#1:603,8\n217#1:614,9\n217#1:626,8\n453#1:698\n453#1:699,12\n453#1:712,2\n453#1:717,8\n453#1:728,9\n453#1:740,8\n461#1:772\n461#1:773,12\n461#1:786,2\n461#1:791,8\n461#1:802,9\n461#1:814,8\n217#1:597\n453#1:711\n461#1:785\n217#1:600,3\n217#1:623,3\n453#1:714,3\n453#1:737,3\n461#1:788,3\n461#1:811,3\n217#1:611\n217#1:612,2\n453#1:725\n453#1:726,2\n461#1:799\n461#1:800,2\n307#1:648,5\n307#1:654,3\n*E\n"})
public final class z {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f36052g = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final g0.d f36053a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f36054b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.node.l0 f36055c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final s f36056d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.m
    private z f36057e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f36058f;

    /* JADX INFO: compiled from: SemanticsNode.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/semantics/k0;", "", "d", "(Landroidx/compose/ui/semantics/k0;)V"}, k = 3, mv = {2, 1, 0})
    static final class a extends Lambda implements Function1<k0, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ n f36059b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(n nVar) {
            super(1);
            this.f36059b = nVar;
        }

        public final void d(k0 k0Var) {
            h0.U1(k0Var, this.f36059b.p());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(k0 k0Var) {
            d(k0Var);
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: SemanticsNode.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/semantics/k0;", "", "d", "(Landroidx/compose/ui/semantics/k0;)V"}, k = 3, mv = {2, 1, 0})
    static final class b extends Lambda implements Function1<k0, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f36060b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(String str) {
            super(1);
            this.f36060b = str;
        }

        public final void d(k0 k0Var) {
            h0.D1(k0Var, this.f36060b);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(k0 k0Var) {
            d(k0Var);
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: SemanticsNode.kt */
    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J\u0013\u0010\u0005\u001a\u00020\u0004*\u00020\u0003H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"androidx/compose/ui/semantics/z$c", "Landroidx/compose/ui/node/k2;", "Landroidx/compose/ui/g0$d;", "Landroidx/compose/ui/semantics/k0;", "", "w0", "(Landroidx/compose/ui/semantics/k0;)V", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class c extends g0.d implements k2 {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ Function1<k0, Unit> f36061p;

        /* JADX WARN: Multi-variable type inference failed */
        c(Function1<? super k0, Unit> function1) {
            this.f36061p = function1;
        }

        @Override // androidx.compose.ui.node.k2
        public void w0(k0 k0Var) {
            this.f36061p.invoke(k0Var);
        }
    }

    public z(@qd.l g0.d dVar, boolean z10, @qd.l androidx.compose.ui.node.l0 l0Var, @qd.l s sVar) {
        this.f36053a = dVar;
        this.f36054b = z10;
        this.f36055c = l0Var;
        this.f36056d = sVar;
        this.f36058f = l0Var.Z();
    }

    private final boolean I() {
        return this.f36054b && this.f36056d.t();
    }

    private final void M(List<z> list, s sVar) {
        if (this.f36056d.s()) {
            return;
        }
        O(this, list, false, false, 6, null);
        int size = list.size();
        for (int size2 = list.size(); size2 < size; size2++) {
            z zVar = list.get(size2);
            if (!zVar.I()) {
                sVar.w(zVar.f36056d);
                zVar.M(list, sVar);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ List O(z zVar, List list, boolean z10, boolean z11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = new ArrayList();
        }
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        if ((i10 & 4) != 0) {
            z11 = false;
        }
        return zVar.N(list, z10, z11);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10, types: [androidx.compose.ui.g0$d] */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12, types: [androidx.compose.ui.g0$d] */
    /* JADX WARN: Type inference failed for: r2v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [androidx.compose.runtime.collection.d] */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6, types: [androidx.compose.runtime.collection.d] */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v7 */
    private final o0.j a(androidx.compose.ui.layout.j0 j0Var) {
        ?? S;
        z zVarX = x();
        if (zVarX == null) {
            o0.j.f114495e.getClass();
            return o0.j.f114497g;
        }
        k1 k1VarD0 = zVarX.f36055c.D0();
        if ((k1.c(k1VarD0) & 8) != 0) {
            loop0: for (g0.d dVarL = k1VarD0.l(); dVarL != null; dVarL = dVarL.zb()) {
                if ((dVarL.Eb() & 8) != 0) {
                    S = dVarL;
                    ?? dVar = 0;
                    while (S != 0) {
                        if (S instanceof k2) {
                            if (((k2) S).q6()) {
                                break loop0;
                            }
                        } else if ((S.Eb() & 8) != 0 && (S instanceof androidx.compose.ui.node.m)) {
                            g0.d dVarJc = ((androidx.compose.ui.node.m) S).jc();
                            int i10 = 0;
                            S = S;
                            dVar = dVar;
                            while (dVarJc != null) {
                                if ((dVarJc.Eb() & 8) != 0) {
                                    i10++;
                                    dVar = dVar;
                                    if (i10 == 1) {
                                        S = dVarJc;
                                    } else {
                                        if (dVar == 0) {
                                            dVar = new androidx.compose.runtime.collection.d(new g0.d[16], 0);
                                        }
                                        if (S != 0) {
                                            dVar.add(S);
                                            S = 0;
                                        }
                                        dVar.add(dVarJc);
                                    }
                                }
                                dVarJc = dVarJc.zb();
                                S = S;
                                dVar = dVar;
                            }
                            if (i10 == 1) {
                            }
                        }
                        S = androidx.compose.ui.node.k.s(dVar);
                    }
                }
                if ((dVarL.yb() & 8) == 0) {
                    break;
                }
            }
            S = 0;
        } else {
            S = 0;
        }
        k2 k2Var = (k2) S;
        m1 m1VarU = k2Var != null ? androidx.compose.ui.node.k.u(k2Var, 8) : null;
        return m1VarU == null ? zVarX.a(j0Var) : androidx.compose.ui.layout.j0.T(m1VarU, j0Var, false, 2, null);
    }

    private final void c(List<z> list) {
        n nVarI = a0.i(this);
        if (nVarI != null && this.f36056d.t() && !list.isEmpty()) {
            list.add(d(nVarI, new a(nVarI)));
        }
        s sVar = this.f36056d;
        f0 f0Var = f0.f35911a;
        if (sVar.e(f0Var.d()) && !list.isEmpty() && this.f36056d.t()) {
            List list2 = (List) this.f36056d.o(f0Var.d(), t.a.f36050b);
            String str = list2 != null ? (String) CollectionsKt.L2(list2) : null;
            if (str != null) {
                list.add(0, d(null, new b(str)));
            }
        }
    }

    private final z d(n nVar, Function1<? super k0, Unit> function1) {
        s sVar = new s();
        sVar.z(false);
        sVar.x(false);
        function1.invoke(sVar);
        z zVar = new z(new c(function1), false, new androidx.compose.ui.node.l0(true, nVar != null ? a0.j(this) : a0.g(this)), sVar);
        zVar.f36057e = this;
        return zVar;
    }

    private final void e(androidx.compose.ui.node.l0 l0Var, List<z> list, boolean z10) {
        androidx.compose.runtime.collection.d<androidx.compose.ui.node.l0> dVarR0 = l0Var.R0();
        Object[] objArr = dVarR0.f29587a;
        int iJ = dVarR0.J();
        for (int i10 = 0; i10 < iJ; i10++) {
            androidx.compose.ui.node.l0 l0Var2 = (androidx.compose.ui.node.l0) objArr[i10];
            if (l0Var2.z() && (z10 || !l0Var2.c0())) {
                if (l0Var2.D0().s(8)) {
                    list.add(a0.a(l0Var2, this.f36054b));
                } else {
                    e(l0Var2, list, z10);
                }
            }
        }
    }

    private final List<z> g(List<z> list, List<z> list2) {
        O(this, list, false, false, 6, null);
        int size = list.size();
        for (int size2 = list.size(); size2 < size; size2++) {
            z zVar = list.get(size2);
            if (zVar.I()) {
                list2.add(zVar);
            } else if (!zVar.f36056d.s()) {
                zVar.g(list, list2);
            }
        }
        return list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ List h(z zVar, List list, List list2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            list2 = new ArrayList();
        }
        zVar.g(list, list2);
        return list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r5v10, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v19 */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v21 */
    /* JADX WARN: Type inference failed for: r5v22 */
    /* JADX WARN: Type inference failed for: r5v23 */
    /* JADX WARN: Type inference failed for: r5v24 */
    /* JADX WARN: Type inference failed for: r5v25 */
    /* JADX WARN: Type inference failed for: r5v26 */
    /* JADX WARN: Type inference failed for: r5v27 */
    /* JADX WARN: Type inference failed for: r5v28 */
    /* JADX WARN: Type inference failed for: r5v29 */
    /* JADX WARN: Type inference failed for: r5v30 */
    /* JADX WARN: Type inference failed for: r5v31 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7, types: [androidx.compose.ui.g0$d] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9, types: [androidx.compose.ui.g0$d] */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v21 */
    /* JADX WARN: Type inference failed for: r6v22 */
    /* JADX WARN: Type inference failed for: r6v23 */
    /* JADX WARN: Type inference failed for: r6v24 */
    /* JADX WARN: Type inference failed for: r6v3, types: [androidx.compose.runtime.collection.d] */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6, types: [androidx.compose.runtime.collection.d] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v7 */
    private final k2 i() {
        ?? S;
        boolean z10;
        ?? r42 = 0;
        r42 = 0;
        r42 = 0;
        r42 = 0;
        if (this.f36056d.t()) {
            k1 k1VarD0 = this.f36055c.D0();
            if ((k1.c(k1VarD0) & 8) != 0) {
                g0.d dVarL = k1VarD0.l();
                S = 0;
                while (dVarL != null) {
                    if ((dVarL.Eb() & 8) != 0) {
                        g0.d dVarS = dVarL;
                        androidx.compose.runtime.collection.d dVar = null;
                        while (dVarS != null) {
                            if (dVarS instanceof k2) {
                                k2 k2Var = (k2) dVarS;
                                ?? r52 = S;
                                if (k2Var.q6()) {
                                    r52 = S;
                                    if (k2Var.W5()) {
                                        return k2Var;
                                    }
                                    if (S == 0) {
                                        r52 = k2Var;
                                    }
                                }
                                z10 = false;
                                S = r52;
                            } else {
                                z10 = true;
                                S = S;
                            }
                            if (z10 && (dVarS.Eb() & 8) != 0 && (dVarS instanceof androidx.compose.ui.node.m)) {
                                int i10 = 0;
                                for (g0.d dVarJc = ((androidx.compose.ui.node.m) dVarS).jc(); dVarJc != null; dVarJc = dVarJc.zb()) {
                                    if ((dVarJc.Eb() & 8) != 0) {
                                        i10++;
                                        if (i10 == 1) {
                                            dVarS = dVarJc;
                                        } else {
                                            if (dVar == null) {
                                                dVar = new androidx.compose.runtime.collection.d(new g0.d[16], 0);
                                            }
                                            if (dVarS != null) {
                                                dVar.add(dVarS);
                                                dVarS = null;
                                            }
                                            dVar.add(dVarJc);
                                        }
                                    }
                                }
                                if (i10 == 1) {
                                }
                            }
                            dVarS = androidx.compose.ui.node.k.s(dVar);
                        }
                    }
                    if ((dVarL.yb() & 8) == 0) {
                        break;
                    }
                    dVarL = dVarL.zb();
                    S = S;
                }
                r42 = S;
            }
        } else {
            k1 k1VarD02 = this.f36055c.D0();
            if ((k1.c(k1VarD02) & 8) != 0) {
                loop3: for (g0.d dVarL2 = k1VarD02.l(); dVarL2 != null; dVarL2 = dVarL2.zb()) {
                    if ((dVarL2.Eb() & 8) != 0) {
                        S = dVarL2;
                        ?? dVar2 = 0;
                        while (S != 0) {
                            if (S instanceof k2) {
                                if (((k2) S).q6()) {
                                    r42 = S;
                                }
                            } else if ((S.Eb() & 8) != 0 && (S instanceof androidx.compose.ui.node.m)) {
                                g0.d dVarJc2 = ((androidx.compose.ui.node.m) S).jc();
                                int i11 = 0;
                                S = S;
                                dVar2 = dVar2;
                                while (dVarJc2 != null) {
                                    if ((dVarJc2.Eb() & 8) != 0) {
                                        i11++;
                                        dVar2 = dVar2;
                                        if (i11 == 1) {
                                            S = dVarJc2;
                                        } else {
                                            if (dVar2 == 0) {
                                                dVar2 = new androidx.compose.runtime.collection.d(new g0.d[16], 0);
                                            }
                                            if (S != 0) {
                                                dVar2.add(S);
                                                S = 0;
                                            }
                                            dVar2.add(dVarJc2);
                                        }
                                    }
                                    dVarJc2 = dVarJc2.zb();
                                    S = S;
                                    dVar2 = dVar2;
                                }
                                if (i11 == 1) {
                                }
                            }
                            S = androidx.compose.ui.node.k.s(dVar2);
                        }
                    }
                    if ((dVarL2.yb() & 8) == 0) {
                        break;
                    }
                }
            }
        }
        return (k2) r42;
    }

    private final void j(List<z> list, Function1<? super z, Unit> function1) {
        O(this, list, false, false, 6, null);
        int size = list.size();
        for (int size2 = list.size(); size2 < size; size2++) {
            function1.invoke(list.get(size2));
        }
    }

    public static /* synthetic */ List q(z zVar, boolean z10, boolean z11, boolean z12, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = !zVar.f36054b;
        }
        if ((i10 & 2) != 0) {
            z11 = false;
        }
        if ((i10 & 4) != 0) {
            z12 = false;
        }
        return zVar.p(z10, z11, z12);
    }

    public final long A() {
        m1 m1VarF = f();
        if (m1VarF != null) {
            if (!m1VarF.z()) {
                m1VarF = null;
            }
            if (m1VarF != null) {
                return androidx.compose.ui.layout.k0.j(m1VarF);
            }
        }
        o0.g.f114490b.getClass();
        return o0.g.f114491c;
    }

    @qd.l
    public final List<z> B() {
        return q(this, false, true, false, 4, null);
    }

    @qd.m
    public final i2 C() {
        z1 z1VarK0 = this.f36055c.K0();
        if (z1VarK0 != null) {
            return z1VarK0.F();
        }
        return null;
    }

    public final long D() {
        m1 m1VarF = f();
        if (m1VarF != null) {
            return m1VarF.b();
        }
        androidx.compose.ui.unit.v.f37266b.getClass();
        return androidx.compose.ui.unit.v.f37267c;
    }

    @qd.l
    public final o0.j E() {
        k2 k2VarI = i();
        return k2VarI == null ? this.f36055c.i0().u9() : l2.b(k2VarI.z(), l2.c(this.f36056d), true);
    }

    @qd.l
    public final o0.j F() {
        k2 k2VarI = i();
        return k2VarI == null ? l2.a(this.f36055c.i0(), false) : l2.b(k2VarI.z(), l2.c(this.f36056d), false);
    }

    @qd.l
    public final s G() {
        return this.f36056d;
    }

    public final boolean H() {
        return this.f36057e != null;
    }

    public final boolean J() {
        return x() == null;
    }

    public final boolean K() {
        m1 m1VarF = f();
        if (m1VarF != null) {
            return m1VarF.m7();
        }
        return false;
    }

    public final boolean L() {
        if (H() || !B().isEmpty()) {
            return false;
        }
        androidx.compose.ui.node.l0 l0VarL0 = this.f36055c.L0();
        while (true) {
            if (l0VarL0 == null) {
                l0VarL0 = null;
                break;
            }
            s sVarX0 = l0VarL0.x0();
            if (sVarX0 != null && sVarX0.t()) {
                break;
            }
            l0VarL0 = l0VarL0.L0();
        }
        return l0VarL0 == null;
    }

    @qd.l
    public final List<z> N(@qd.l List<z> list, boolean z10, boolean z11) {
        if (H()) {
            return EmptyList.f107855a;
        }
        e(this.f36055c, list, z11);
        if (z10) {
            c(list);
        }
        return list;
    }

    @qd.l
    public final z b() {
        return new z(this.f36053a, true, this.f36055c, this.f36056d);
    }

    @qd.m
    public final m1 f() {
        if (!H()) {
            k2 k2VarI = i();
            return k2VarI != null ? androidx.compose.ui.node.k.u(k2VarI, 8) : this.f36055c.i0();
        }
        z zVarX = x();
        if (zVarX != null) {
            return zVarX.f();
        }
        return null;
    }

    public final int k(@qd.l androidx.compose.ui.layout.a aVar) {
        m1 m1VarF = f();
        if (m1VarF != null) {
            return m1VarF.L(aVar);
        }
        return Integer.MIN_VALUE;
    }

    @qd.l
    public final o0.j l() {
        m1 m1VarF = f();
        if (m1VarF != null) {
            if (!m1VarF.z()) {
                m1VarF = null;
            }
            if (m1VarF != null) {
                return a(m1VarF.X());
            }
        }
        o0.j.f114495e.getClass();
        return o0.j.f114497g;
    }

    @qd.l
    public final o0.j m() {
        o0.j jVarT;
        m1 m1VarF = f();
        if (m1VarF != null) {
            if (!m1VarF.z()) {
                m1VarF = null;
            }
            if (m1VarF != null && (jVarT = androidx.compose.ui.layout.j0.T(androidx.compose.ui.layout.k0.f(m1VarF), m1VarF, false, 2, null)) != null) {
                return jVarT;
            }
        }
        o0.j.f114495e.getClass();
        return o0.j.f114497g;
    }

    @qd.l
    public final o0.j n() {
        o0.j jVarE;
        m1 m1VarF = f();
        if (m1VarF != null) {
            if (!m1VarF.z()) {
                m1VarF = null;
            }
            if (m1VarF != null && (jVarE = androidx.compose.ui.layout.k0.e(m1VarF, false, 1, null)) != null) {
                return jVarE;
            }
        }
        o0.j.f114495e.getClass();
        return o0.j.f114497g;
    }

    @qd.l
    public final List<z> o() {
        return q(this, false, false, false, 7, null);
    }

    @qd.l
    public final List<z> p(boolean z10, boolean z11, boolean z12) {
        if (!z10 && this.f36056d.s()) {
            return EmptyList.f107855a;
        }
        ArrayList arrayList = new ArrayList();
        return I() ? h(this, arrayList, null, 2, null) : N(arrayList, z11, z12);
    }

    @qd.l
    public final s r() {
        if (!I()) {
            return this.f36056d;
        }
        s sVarJ = this.f36056d.j();
        M(new ArrayList(), sVarJ);
        return sVarJ;
    }

    public final int s() {
        return this.f36058f;
    }

    @qd.l
    public final q0 t() {
        return this.f36055c;
    }

    @qd.l
    public final androidx.compose.ui.node.l0 u() {
        return this.f36055c;
    }

    public final boolean v() {
        return this.f36054b;
    }

    @qd.l
    public final g0.d w() {
        return this.f36053a;
    }

    @qd.m
    public final z x() {
        androidx.compose.ui.node.l0 l0VarL0;
        z zVar = this.f36057e;
        if (zVar != null) {
            return zVar;
        }
        if (this.f36054b) {
            l0VarL0 = this.f36055c.L0();
            while (l0VarL0 != null) {
                s sVarX0 = l0VarL0.x0();
                if (sVarX0 != null && sVarX0.t()) {
                    break;
                }
                l0VarL0 = l0VarL0.L0();
            }
            l0VarL0 = null;
        } else {
            l0VarL0 = null;
        }
        if (l0VarL0 == null) {
            l0VarL0 = this.f36055c.L0();
            while (true) {
                if (l0VarL0 == null) {
                    l0VarL0 = null;
                    break;
                }
                if (l0VarL0.D0().s(8)) {
                    break;
                }
                l0VarL0 = l0VarL0.L0();
            }
        }
        if (l0VarL0 == null) {
            return null;
        }
        return a0.a(l0VarL0, this.f36054b);
    }

    public final long y() {
        m1 m1VarF = f();
        if (m1VarF != null) {
            if (!m1VarF.z()) {
                m1VarF = null;
            }
            if (m1VarF != null) {
                return androidx.compose.ui.layout.k0.h(m1VarF);
            }
        }
        o0.g.f114490b.getClass();
        return o0.g.f114491c;
    }

    public final long z() {
        m1 m1VarF = f();
        if (m1VarF != null) {
            if (!m1VarF.z()) {
                m1VarF = null;
            }
            if (m1VarF != null) {
                return androidx.compose.ui.layout.k0.i(m1VarF);
            }
        }
        o0.g.f114490b.getClass();
        return o0.g.f114491c;
    }
}