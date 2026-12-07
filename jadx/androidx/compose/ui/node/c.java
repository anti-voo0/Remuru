package androidx.compose.ui.node;

import androidx.compose.ui.g0;
import androidx.compose.ui.layout.b3;
import androidx.compose.ui.node.z1;
import java.util.HashSet;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: BackwardsCompatNode.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0088\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u00072\u00020\b2\u00020\t2\u00020\n2\u00020\u000b2\u00020\f2\u00020\r2\u00020\u000e2\u00020\u000fB\u000f\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001b\u0010\u0016J\u001b\u0010\u001d\u001a\u00020\u00142\n\u0010\u0011\u001a\u0006\u0012\u0002\b\u00030\u001cH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u001f\u0010\u0016J\u000f\u0010 \u001a\u00020\u0014H\u0016¢\u0006\u0004\b \u0010\u0016J\u000f\u0010!\u001a\u00020\u0014H\u0016¢\u0006\u0004\b!\u0010\u0016J\u000f\u0010\"\u001a\u00020\u0014H\u0000¢\u0006\u0004\b\"\u0010\u0016J\r\u0010#\u001a\u00020\u0014¢\u0006\u0004\b#\u0010\u0016J#\u0010*\u001a\u00020)*\u00020$2\u0006\u0010&\u001a\u00020%2\u0006\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b*\u0010+J#\u00100\u001a\u00020.*\u00020,2\u0006\u0010&\u001a\u00020-2\u0006\u0010/\u001a\u00020.H\u0016¢\u0006\u0004\b0\u00101J#\u00103\u001a\u00020.*\u00020,2\u0006\u0010&\u001a\u00020-2\u0006\u00102\u001a\u00020.H\u0016¢\u0006\u0004\b3\u00101J#\u00104\u001a\u00020.*\u00020,2\u0006\u0010&\u001a\u00020-2\u0006\u0010/\u001a\u00020.H\u0016¢\u0006\u0004\b4\u00101J#\u00105\u001a\u00020.*\u00020,2\u0006\u0010&\u001a\u00020-2\u0006\u00102\u001a\u00020.H\u0016¢\u0006\u0004\b5\u00101J\u0013\u00107\u001a\u00020\u0014*\u000206H\u0016¢\u0006\u0004\b7\u00108J\u0013\u0010:\u001a\u00020\u0014*\u000209H\u0016¢\u0006\u0004\b:\u0010;J'\u0010B\u001a\u00020\u00142\u0006\u0010=\u001a\u00020<2\u0006\u0010?\u001a\u00020>2\u0006\u0010A\u001a\u00020@H\u0016¢\u0006\u0004\bB\u0010CJ\u000f\u0010D\u001a\u00020\u0014H\u0016¢\u0006\u0004\bD\u0010\u0016J\u000f\u0010E\u001a\u00020\u0014H\u0016¢\u0006\u0004\bE\u0010\u0016J\u000f\u0010F\u001a\u00020\u0017H\u0016¢\u0006\u0004\bF\u0010GJ\u000f\u0010H\u001a\u00020\u0017H\u0016¢\u0006\u0004\bH\u0010GJ\u001f\u0010L\u001a\u0004\u0018\u00010J*\u00020I2\b\u0010K\u001a\u0004\u0018\u00010JH\u0016¢\u0006\u0004\bL\u0010MJ\u0017\u0010P\u001a\u00020\u00142\u0006\u0010O\u001a\u00020NH\u0016¢\u0006\u0004\bP\u0010QJ\u0017\u0010S\u001a\u00020\u00142\u0006\u0010R\u001a\u00020@H\u0016¢\u0006\u0004\bS\u0010TJ\u0017\u0010U\u001a\u00020\u00142\u0006\u0010O\u001a\u00020NH\u0016¢\u0006\u0004\bU\u0010QJ\u0017\u0010X\u001a\u00020\u00142\u0006\u0010W\u001a\u00020VH\u0016¢\u0006\u0004\bX\u0010YJ\u0017\u0010\\\u001a\u00020\u00142\u0006\u0010[\u001a\u00020ZH\u0016¢\u0006\u0004\b\\\u0010]J\u000f\u0010_\u001a\u00020^H\u0016¢\u0006\u0004\b_\u0010`R*\u0010\u0011\u001a\u00020\u00102\u0006\u0010a\u001a\u00020\u00108\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bb\u0010c\u001a\u0004\bd\u0010e\"\u0004\bf\u0010\u0013R\u0016\u0010h\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bg\u0010LR\u0018\u0010l\u001a\u0004\u0018\u00010i8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bj\u0010kR:\u0010v\u001a\u001a\u0012\b\u0012\u0006\u0012\u0002\b\u00030n0mj\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030n`o8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bp\u0010q\u001a\u0004\br\u0010s\"\u0004\bt\u0010uR\u0018\u0010y\u001a\u0004\u0018\u00010N8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bw\u0010xR\u0014\u0010|\u001a\u00020I8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bz\u0010{R\u0015\u0010\u0080\u0001\u001a\u00020}8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b~\u0010\u007fR\u0017\u0010R\u001a\u00030\u0081\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u0082\u0001\u0010\u0083\u0001R\u0018\u0010\u0087\u0001\u001a\u00030\u0084\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u0085\u0001\u0010\u0086\u0001R(\u0010\u008b\u0001\u001a\u00028\u0000\"\u0005\b\u0000\u0010\u0088\u0001*\b\u0012\u0004\u0012\u00028\u00000n8VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u0089\u0001\u0010\u008a\u0001R\u0016\u0010\u008d\u0001\u001a\u00020\u00178VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u008c\u0001\u0010G¨\u0006\u008e\u0001"}, d2 = {"Landroidx/compose/ui/node/c;", "Landroidx/compose/ui/node/g0;", "Landroidx/compose/ui/node/t;", "Landroidx/compose/ui/node/k2;", "Landroidx/compose/ui/node/f2;", "Landroidx/compose/ui/modifier/j;", "Landroidx/compose/ui/modifier/n;", "Landroidx/compose/ui/node/c2;", "Landroidx/compose/ui/node/f0;", "Landroidx/compose/ui/node/v;", "Landroidx/compose/ui/focus/m;", "Landroidx/compose/ui/focus/g0;", "Landroidx/compose/ui/focus/p0;", "Landroidx/compose/ui/node/a2;", "Landroidx/compose/ui/draw/h;", "Landroidx/compose/ui/g0$d;", "Landroidx/compose/ui/g0$c;", "element", "<init>", "(Landroidx/compose/ui/g0$c;)V", "", "nc", "()V", "", "duringAttach", "jc", "(Z)V", "oc", "Landroidx/compose/ui/modifier/l;", "qc", "(Landroidx/compose/ui/modifier/l;)V", "Pb", "Qb", "C4", "kc", "pc", "Landroidx/compose/ui/layout/h1;", "Landroidx/compose/ui/layout/e1;", "measurable", "Landroidx/compose/ui/unit/c;", "constraints", "Landroidx/compose/ui/layout/g1;", "i", "(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;J)Landroidx/compose/ui/layout/g1;", "Landroidx/compose/ui/layout/b0;", "Landroidx/compose/ui/layout/a0;", "", "height", "Y", "(Landroidx/compose/ui/layout/b0;Landroidx/compose/ui/layout/a0;I)I", "width", "q0", "b0", "j0", "Landroidx/compose/ui/graphics/drawscope/c;", "S", "(Landroidx/compose/ui/graphics/drawscope/c;)V", "Landroidx/compose/ui/semantics/k0;", "w0", "(Landroidx/compose/ui/semantics/k0;)V", "Landroidx/compose/ui/input/pointer/s;", "pointerEvent", "Landroidx/compose/ui/input/pointer/u;", "pass", "Landroidx/compose/ui/unit/v;", "bounds", "f7", "(Landroidx/compose/ui/input/pointer/s;Landroidx/compose/ui/input/pointer/u;J)V", "r0", "s4", "Ra", "()Z", "L1", "Landroidx/compose/ui/unit/e;", "", "parentData", "Z", "(Landroidx/compose/ui/unit/e;Ljava/lang/Object;)Ljava/lang/Object;", "Landroidx/compose/ui/layout/j0;", "coordinates", "t0", "(Landroidx/compose/ui/layout/j0;)V", "size", "w", "(J)V", "G", "Landroidx/compose/ui/focus/v0;", "focusState", "e0", "(Landroidx/compose/ui/focus/v0;)V", "Landroidx/compose/ui/focus/c0;", "focusProperties", "u9", "(Landroidx/compose/ui/focus/c0;)V", "", "toString", "()Ljava/lang/String;", "value", "p", "Landroidx/compose/ui/g0$c;", "hc", "()Landroidx/compose/ui/g0$c;", "lc", "q", "invalidateCache", "Landroidx/compose/ui/modifier/a;", "r", "Landroidx/compose/ui/modifier/a;", "_providedValues", "Ljava/util/HashSet;", "Landroidx/compose/ui/modifier/c;", "Lkotlin/collections/HashSet;", "s", "Ljava/util/HashSet;", "ic", "()Ljava/util/HashSet;", "mc", "(Ljava/util/HashSet;)V", "readValues", "t", "Landroidx/compose/ui/layout/j0;", "lastOnPlacedCoordinates", "a", "()Landroidx/compose/ui/unit/e;", "density", "Landroidx/compose/ui/unit/x;", "getLayoutDirection", "()Landroidx/compose/ui/unit/x;", "layoutDirection", "Lo0/n;", "e", "()J", "Landroidx/compose/ui/modifier/i;", "V1", "()Landroidx/compose/ui/modifier/i;", "providedValues", "T", "L", "(Landroidx/compose/ui/modifier/c;)Ljava/lang/Object;", "current", "E3", "isValidOwnerScope", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nBackwardsCompatNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BackwardsCompatNode.kt\nandroidx/compose/ui/node/BackwardsCompatNode\n+ 2 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n+ 3 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n+ 4 Modifier.kt\nandroidx/compose/ui/Modifier$Node\n+ 5 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n+ 6 OwnerSnapshotObserver.kt\nandroidx/compose/ui/node/OwnerSnapshotObserver\n+ 7 DelegatableNode.kt\nandroidx/compose/ui/node/DelegatableNodeKt\n+ 8 DelegatingNode.kt\nandroidx/compose/ui/node/DelegatingNode\n+ 9 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 10 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,434:1\n57#2,4:435\n57#2,4:445\n57#2,4:478\n57#2,4:549\n57#2,4:553\n99#3:439\n91#3:441\n99#3:449\n87#3:451\n83#3:453\n107#3:455\n163#3:457\n111#3:459\n95#3:463\n91#3:465\n107#3:467\n99#3:470\n247#4:440\n247#4:442\n247#4:450\n247#4:452\n247#4:454\n247#4:456\n247#4:458\n247#4:460\n247#4:464\n247#4:466\n247#4:502\n648#5,2:443\n643#5,2:461\n138#6,2:468\n138#6,2:546\n269#7,6:471\n101#7:477\n102#7,8:482\n586#7,12:490\n602#7,2:503\n604#7,8:508\n612#7,9:519\n621#7,8:531\n111#7,7:539\n240#8,3:505\n243#8,3:528\n1107#9:516\n1085#9,2:517\n1#10:548\n*S KotlinDebug\n*F\n+ 1 BackwardsCompatNode.kt\nandroidx/compose/ui/node/BackwardsCompatNode\n*L\n113#1:435,4\n132#1:445,4\n257#1:478,4\n400#1:549,4\n408#1:553,4\n115#1:439\n123#1:441\n134#1:449\n142#1:451\n150#1:453\n166#1:455\n174#1:457\n190#1:459\n203#1:463\n208#1:465\n222#1:467\n257#1:470\n115#1:440\n123#1:442\n134#1:450\n142#1:452\n150#1:454\n166#1:456\n174#1:458\n190#1:460\n203#1:464\n208#1:466\n257#1:502\n127#1:443,2\n201#1:461,2\n236#1:468,2\n269#1:546,2\n257#1:471,6\n257#1:477\n257#1:482,8\n257#1:490,12\n257#1:503,2\n257#1:508,8\n257#1:519,9\n257#1:531,8\n257#1:539,7\n257#1:505,3\n257#1:528,3\n257#1:516\n257#1:517,2\n*E\n"})
public final class c extends g0.d implements g0, t, k2, f2, androidx.compose.ui.modifier.j, androidx.compose.ui.modifier.n, c2, f0, v, androidx.compose.ui.focus.m, androidx.compose.ui.focus.g0, androidx.compose.ui.focus.p0, a2, androidx.compose.ui.draw.h {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final int f34542u = 8;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @qd.l
    private g0.c f34543p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f34544q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @qd.m
    private androidx.compose.ui.modifier.a f34545r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @qd.l
    private HashSet<androidx.compose.ui.modifier.c<?>> f34546s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @qd.m
    private androidx.compose.ui.layout.j0 f34547t;

    /* JADX INFO: compiled from: BackwardsCompatNode.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "d", "()V"}, k = 3, mv = {2, 1, 0})
    static final class a extends Lambda implements Function0<Unit> {
        a() {
            super(0);
        }

        public final void d() {
            c.this.pc();
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            d();
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: BackwardsCompatNode.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"androidx/compose/ui/node/c$b", "Landroidx/compose/ui/node/z1$b;", "", "r", "()V", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nBackwardsCompatNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BackwardsCompatNode.kt\nandroidx/compose/ui/node/BackwardsCompatNode$initializeModifier$3\n+ 2 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n*L\n1#1,434:1\n163#2:435\n*S KotlinDebug\n*F\n+ 1 BackwardsCompatNode.kt\nandroidx/compose/ui/node/BackwardsCompatNode$initializeModifier$3\n*L\n183#1:435\n*E\n"})
    public static final class b implements z1.b {
        b() {
        }

        @Override // androidx.compose.ui.node.z1.b
        public void r() {
            if (c.this.f34547t == null) {
                c cVar = c.this;
                cVar.G(k.u(cVar, 4194304));
            }
        }
    }

    /* JADX INFO: renamed from: androidx.compose.ui.node.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BackwardsCompatNode.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "d", "()V"}, k = 3, mv = {2, 1, 0})
    static final class C0255c extends Lambda implements Function0<Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ g0.c f34550b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ c f34551c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0255c(g0.c cVar, c cVar2) {
            super(0);
            this.f34550b = cVar;
            this.f34551c = cVar2;
        }

        public final void d() {
            ((androidx.compose.ui.draw.o) this.f34550b).l4(this.f34551c);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            d();
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: BackwardsCompatNode.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "d", "()V"}, k = 3, mv = {2, 1, 0})
    static final class d extends Lambda implements Function0<Unit> {
        d() {
            super(0);
        }

        public final void d() {
            g0.c cVarHc = c.this.hc();
            Intrinsics.n(cVarHc, "null cannot be cast to non-null type androidx.compose.ui.modifier.ModifierLocalConsumer");
            ((androidx.compose.ui.modifier.d) cVarHc).x9(c.this);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            d();
            return Unit.f107790a;
        }
    }

    public c(@qd.l g0.c cVar) {
        ac(p1.f(cVar));
        this.f34543p = cVar;
        this.f34544q = true;
        this.f34546s = new HashSet<>();
    }

    private final void jc(boolean z10) {
        if (!Lb()) {
            u0.a.i("initializeModifier called on unattached node");
        }
        g0.c cVar = this.f34543p;
        if ((Eb() & 32) != 0) {
            if (cVar instanceof androidx.compose.ui.modifier.d) {
                ec(new a());
            }
            if (cVar instanceof androidx.compose.ui.modifier.l) {
                qc((androidx.compose.ui.modifier.l) cVar);
            }
        }
        if ((Eb() & 4) != 0) {
            if (cVar instanceof androidx.compose.ui.draw.o) {
                this.f34544q = true;
            }
            if (!z10) {
                k.u(this, 2).f7();
            }
        }
        if ((Eb() & 2) != 0) {
            if (androidx.compose.ui.node.d.e(this)) {
                m1 m1VarAb = Ab();
                Intrinsics.m(m1VarAb);
                ((h0) m1VarAb).za(this);
                m1VarAb.t7();
            }
            if (!z10) {
                k.u(this, 2).f7();
                k.z(this).f1();
            }
        }
        if (cVar instanceof b3) {
            ((b3) cVar).t8(k.z(this));
        }
        if ((Eb() & 128) != 0 && (cVar instanceof androidx.compose.ui.layout.g2) && androidx.compose.ui.node.d.e(this)) {
            k.z(this).f1();
        }
        if ((Eb() & 4194304) != 0 && (cVar instanceof androidx.compose.ui.layout.d2)) {
            this.f34547t = null;
            if (androidx.compose.ui.node.d.e(this)) {
                k.A(this).v(new b());
            }
        }
        if ((Eb() & 256) != 0 && (cVar instanceof androidx.compose.ui.layout.w1) && androidx.compose.ui.node.d.e(this)) {
            k.z(this).f1();
        }
        if (cVar instanceof androidx.compose.ui.focus.n0) {
            ((androidx.compose.ui.focus.n0) cVar).J1().g().add(this);
        }
        if ((Eb() & 16) != 0 && (cVar instanceof androidx.compose.ui.input.pointer.m0)) {
            ((androidx.compose.ui.input.pointer.m0) cVar).ca().i(Ab());
        }
        if ((Eb() & 8) != 0) {
            k.A(this).M0();
        }
    }

    private final void nc() {
        if (!Lb()) {
            u0.a.i("unInitializeModifier called on unattached node");
        }
        g0.c cVar = this.f34543p;
        if ((Eb() & 32) != 0) {
            if (cVar instanceof androidx.compose.ui.modifier.l) {
                k.A(this).D().e(this, ((androidx.compose.ui.modifier.l) cVar).getKey());
            }
            if (cVar instanceof androidx.compose.ui.modifier.d) {
                ((androidx.compose.ui.modifier.d) cVar).x9(androidx.compose.ui.node.d.f34556a);
            }
        }
        if ((Eb() & 8) != 0) {
            k.A(this).M0();
        }
        if (cVar instanceof androidx.compose.ui.focus.n0) {
            ((androidx.compose.ui.focus.n0) cVar).J1().g().remove(this);
        }
    }

    private final void oc() {
        g0.c cVar = this.f34543p;
        if (cVar instanceof androidx.compose.ui.draw.o) {
            b2 b2VarB = k.A(this).B();
            b2VarB.f34526a.m(this, androidx.compose.ui.node.d.f34557b, new C0255c(cVar, this));
        }
        this.f34544q = false;
    }

    private final void qc(androidx.compose.ui.modifier.l<?> lVar) {
        androidx.compose.ui.modifier.a aVar = this.f34545r;
        if (aVar != null && aVar.a(lVar.getKey())) {
            aVar.e(lVar);
            k.A(this).D().g(this, lVar.getKey());
        } else {
            this.f34545r = new androidx.compose.ui.modifier.a(lVar);
            if (androidx.compose.ui.node.d.e(this)) {
                k.A(this).D().b(this, lVar.getKey());
            }
        }
    }

    @Override // androidx.compose.ui.node.t
    public void C4() {
        this.f34544q = true;
        u.b(this);
    }

    @Override // androidx.compose.ui.node.a2
    public boolean E3() {
        return Lb();
    }

    @Override // androidx.compose.ui.node.f0
    public void G(@qd.l androidx.compose.ui.layout.j0 j0Var) {
        this.f34547t = j0Var;
        g0.c cVar = this.f34543p;
        if (cVar instanceof androidx.compose.ui.layout.d2) {
            ((androidx.compose.ui.layout.d2) cVar).G(j0Var);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5, types: [androidx.compose.ui.g0$d] */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8, types: [androidx.compose.ui.g0$d] */
    /* JADX WARN: Type inference failed for: r2v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [androidx.compose.runtime.collection.d] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [androidx.compose.runtime.collection.d] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v6 */
    @Override // androidx.compose.ui.modifier.j, androidx.compose.ui.modifier.n
    public <T> T L(@qd.l androidx.compose.ui.modifier.c<T> cVar) {
        k1 k1VarD0;
        this.f34546s.add(cVar);
        if (!z().Lb()) {
            u0.a.i("visitAncestors called on an unattached node");
        }
        g0.d dVarHb = z().Hb();
        l0 l0VarZ = k.z(this);
        while (l0VarZ != null) {
            if ((androidx.compose.ui.focus.a.a(l0VarZ) & 32) != 0) {
                while (dVarHb != null) {
                    if ((dVarHb.Eb() & 32) != 0) {
                        ?? S = dVarHb;
                        ?? dVar = 0;
                        while (S != 0) {
                            if (S instanceof androidx.compose.ui.modifier.j) {
                                androidx.compose.ui.modifier.j jVar = (androidx.compose.ui.modifier.j) S;
                                if (jVar.V1().a(cVar)) {
                                    return (T) jVar.V1().b(cVar);
                                }
                            } else if ((S.Eb() & 32) != 0 && (S instanceof m)) {
                                g0.d dVarJc = ((m) S).jc();
                                int i10 = 0;
                                S = S;
                                dVar = dVar;
                                while (dVarJc != null) {
                                    if ((dVarJc.Eb() & 32) != 0) {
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
                            S = k.s(dVar);
                        }
                    }
                    dVarHb = dVarHb.Hb();
                }
            }
            l0VarZ = l0VarZ.L0();
            dVarHb = (l0VarZ == null || (k1VarD0 = l0VarZ.D0()) == null) ? null : k1VarD0.q();
        }
        return (T) cVar.a().invoke();
    }

    @Override // androidx.compose.ui.node.f2
    public boolean L1() {
        g0.c cVar = this.f34543p;
        Intrinsics.n(cVar, "null cannot be cast to non-null type androidx.compose.ui.input.pointer.PointerInputModifier");
        ((androidx.compose.ui.input.pointer.m0) cVar).ca().getClass();
        return false;
    }

    @Override // androidx.compose.ui.g0.d
    public void Pb() {
        jc(true);
    }

    @Override // androidx.compose.ui.g0.d
    public void Qb() {
        nc();
    }

    @Override // androidx.compose.ui.node.f2
    public boolean Ra() {
        g0.c cVar = this.f34543p;
        Intrinsics.n(cVar, "null cannot be cast to non-null type androidx.compose.ui.input.pointer.PointerInputModifier");
        return ((androidx.compose.ui.input.pointer.m0) cVar).ca().c();
    }

    @Override // androidx.compose.ui.node.t
    public void S(@qd.l androidx.compose.ui.graphics.drawscope.c cVar) {
        g0.c cVar2 = this.f34543p;
        Intrinsics.n(cVar2, "null cannot be cast to non-null type androidx.compose.ui.draw.DrawModifier");
        androidx.compose.ui.draw.p pVar = (androidx.compose.ui.draw.p) cVar2;
        if (this.f34544q && (cVar2 instanceof androidx.compose.ui.draw.o)) {
            oc();
        }
        pVar.S(cVar);
    }

    @Override // androidx.compose.ui.modifier.j
    @qd.l
    public androidx.compose.ui.modifier.i V1() {
        androidx.compose.ui.modifier.a aVar = this.f34545r;
        return aVar != null ? aVar : androidx.compose.ui.modifier.b.f34458b;
    }

    @Override // androidx.compose.ui.node.g0
    public int Y(@qd.l androidx.compose.ui.layout.b0 b0Var, @qd.l androidx.compose.ui.layout.a0 a0Var, int i10) {
        g0.c cVar = this.f34543p;
        Intrinsics.n(cVar, "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier");
        return ((androidx.compose.ui.layout.t0) cVar).Y(b0Var, a0Var, i10);
    }

    @Override // androidx.compose.ui.node.c2
    @qd.m
    public Object Z(@qd.l androidx.compose.ui.unit.e eVar, @qd.m Object obj) {
        g0.c cVar = this.f34543p;
        Intrinsics.n(cVar, "null cannot be cast to non-null type androidx.compose.ui.layout.ParentDataModifier");
        return ((androidx.compose.ui.layout.p2) cVar).Z(eVar, obj);
    }

    @Override // androidx.compose.ui.draw.h
    @qd.l
    public androidx.compose.ui.unit.e a() {
        return k.z(this).a();
    }

    @Override // androidx.compose.ui.node.g0
    public int b0(@qd.l androidx.compose.ui.layout.b0 b0Var, @qd.l androidx.compose.ui.layout.a0 a0Var, int i10) {
        g0.c cVar = this.f34543p;
        Intrinsics.n(cVar, "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier");
        return ((androidx.compose.ui.layout.t0) cVar).b0(b0Var, a0Var, i10);
    }

    @Override // androidx.compose.ui.draw.h
    public long e() {
        return androidx.compose.ui.unit.w.h(k.u(this, 128).b());
    }

    @Override // androidx.compose.ui.focus.m
    public void e0(@qd.l androidx.compose.ui.focus.v0 v0Var) {
        g0.c cVar = this.f34543p;
        if (!(cVar instanceof androidx.compose.ui.focus.k)) {
            u0.a.i("onFocusEvent called on wrong node");
        }
        ((androidx.compose.ui.focus.k) cVar).e0(v0Var);
    }

    @Override // androidx.compose.ui.node.f2
    public void f7(@qd.l androidx.compose.ui.input.pointer.s sVar, @qd.l androidx.compose.ui.input.pointer.u uVar, long j10) {
        g0.c cVar = this.f34543p;
        Intrinsics.n(cVar, "null cannot be cast to non-null type androidx.compose.ui.input.pointer.PointerInputModifier");
        ((androidx.compose.ui.input.pointer.m0) cVar).ca().g(sVar, uVar, j10);
    }

    @Override // androidx.compose.ui.draw.h
    @qd.l
    public androidx.compose.ui.unit.x getLayoutDirection() {
        return k.z(this).getLayoutDirection();
    }

    @qd.l
    public final g0.c hc() {
        return this.f34543p;
    }

    @Override // androidx.compose.ui.node.g0
    @qd.l
    public androidx.compose.ui.layout.g1 i(@qd.l androidx.compose.ui.layout.h1 h1Var, @qd.l androidx.compose.ui.layout.e1 e1Var, long j10) {
        g0.c cVar = this.f34543p;
        Intrinsics.n(cVar, "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier");
        return ((androidx.compose.ui.layout.t0) cVar).i(h1Var, e1Var, j10);
    }

    @qd.l
    public final HashSet<androidx.compose.ui.modifier.c<?>> ic() {
        return this.f34546s;
    }

    @Override // androidx.compose.ui.node.g0
    public int j0(@qd.l androidx.compose.ui.layout.b0 b0Var, @qd.l androidx.compose.ui.layout.a0 a0Var, int i10) {
        g0.c cVar = this.f34543p;
        Intrinsics.n(cVar, "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier");
        return ((androidx.compose.ui.layout.t0) cVar).j0(b0Var, a0Var, i10);
    }

    public final void kc() {
        this.f34544q = true;
        u.b(this);
    }

    public final void lc(@qd.l g0.c cVar) {
        if (Lb()) {
            nc();
        }
        this.f34543p = cVar;
        ac(p1.f(cVar));
        if (Lb()) {
            jc(false);
        }
    }

    public final void mc(@qd.l HashSet<androidx.compose.ui.modifier.c<?>> hashSet) {
        this.f34546s = hashSet;
    }

    public final void pc() {
        if (Lb()) {
            this.f34546s.clear();
            b2 b2VarB = k.A(this).B();
            b2VarB.f34526a.m(this, androidx.compose.ui.node.d.f34558c, new d());
        }
    }

    @Override // androidx.compose.ui.node.g0
    public int q0(@qd.l androidx.compose.ui.layout.b0 b0Var, @qd.l androidx.compose.ui.layout.a0 a0Var, int i10) {
        g0.c cVar = this.f34543p;
        Intrinsics.n(cVar, "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier");
        return ((androidx.compose.ui.layout.t0) cVar).q0(b0Var, a0Var, i10);
    }

    @Override // androidx.compose.ui.node.j, androidx.compose.ui.node.f2
    public void r0() {
        if (this.f34543p instanceof androidx.compose.ui.input.pointer.m0) {
            s4();
        }
    }

    @Override // androidx.compose.ui.node.f2
    public void s4() {
        g0.c cVar = this.f34543p;
        Intrinsics.n(cVar, "null cannot be cast to non-null type androidx.compose.ui.input.pointer.PointerInputModifier");
        ((androidx.compose.ui.input.pointer.m0) cVar).ca().f();
    }

    @Override // androidx.compose.ui.node.v
    public void t0(@qd.l androidx.compose.ui.layout.j0 j0Var) {
        g0.c cVar = this.f34543p;
        Intrinsics.n(cVar, "null cannot be cast to non-null type androidx.compose.ui.layout.OnGloballyPositionedModifier");
        ((androidx.compose.ui.layout.w1) cVar).t0(j0Var);
    }

    @qd.l
    public String toString() {
        return this.f34543p.toString();
    }

    @Override // androidx.compose.ui.focus.g0
    public void u9(@qd.l androidx.compose.ui.focus.c0 c0Var) {
        g0.c cVar = this.f34543p;
        if (!(cVar instanceof androidx.compose.ui.focus.v)) {
            u0.a.i("applyFocusProperties called on wrong node");
        }
        ((androidx.compose.ui.focus.v) cVar).E4(new androidx.compose.ui.focus.u(c0Var));
    }

    @Override // androidx.compose.ui.node.f0, androidx.compose.ui.node.e1
    public void w(long j10) {
        g0.c cVar = this.f34543p;
        if (cVar instanceof androidx.compose.ui.layout.g2) {
            ((androidx.compose.ui.layout.g2) cVar).w(j10);
        }
    }

    @Override // androidx.compose.ui.node.k2
    public void w0(@qd.l androidx.compose.ui.semantics.k0 k0Var) {
        g0.c cVar = this.f34543p;
        Intrinsics.n(cVar, "null cannot be cast to non-null type androidx.compose.ui.semantics.SemanticsModifier");
        androidx.compose.ui.semantics.s sVarX0 = ((androidx.compose.ui.semantics.x) cVar).x0();
        Intrinsics.n(k0Var, "null cannot be cast to non-null type androidx.compose.ui.semantics.SemanticsConfiguration");
        ((androidx.compose.ui.semantics.s) k0Var).c(sVarX0);
    }
}