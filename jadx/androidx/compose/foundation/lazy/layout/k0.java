package androidx.compose.foundation.lazy.layout;

import androidx.compose.foundation.lazy.layout.j1;
import androidx.compose.foundation.lazy.layout.k0;
import androidx.compose.ui.g0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: LazyLayoutItemAnimator.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\u0005\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003:\u0003947B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u0005J3\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00028\u00002\u0006\u0010\r\u001a\u00020\f2\u0012\b\u0002\u0010\u000f\u001a\f0\u000eR\b\u0012\u0004\u0012\u00028\u00000\u0000H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00028\u00002\b\b\u0002\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u001b\u0010\u0017\u001a\u00020\f*\u00020\u00162\u0006\u0010\u000b\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0089\u0001\u0010,\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\f2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00000\u001c2\u0006\u0010\u001f\u001a\u00020\u001e2\f\u0010!\u001a\b\u0012\u0004\u0012\u00028\u00000 2\u0006\u0010\"\u001a\u00020\u00122\u0006\u0010#\u001a\u00020\u00122\u0006\u0010$\u001a\u00020\f2\u0006\u0010%\u001a\u00020\u00122\u0006\u0010&\u001a\u00020\f2\u0006\u0010'\u001a\u00020\f2\u0006\u0010)\u001a\u00020(2\u0006\u0010+\u001a\u00020*¢\u0006\u0004\b,\u0010-J\r\u0010.\u001a\u00020\u0007¢\u0006\u0004\b.\u0010\u0005J\u001f\u00101\u001a\u0004\u0018\u0001002\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010/\u001a\u00020\f¢\u0006\u0004\b1\u00102R*\u00106\u001a\u0018\u0012\u0004\u0012\u00020\u0003\u0012\u000e\u0012\f0\u000eR\b\u0012\u0004\u0012\u00028\u00000\u0000038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u0016\u0010;\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u001a\u0010?\u001a\b\u0012\u0004\u0012\u00020\u00030<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R\u001a\u0010A\u001a\b\u0012\u0004\u0012\u00028\u00000\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010@R\u001a\u0010C\u001a\b\u0012\u0004\u0012\u00028\u00000\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010@R\u001a\u0010E\u001a\b\u0012\u0004\u0012\u00028\u00000\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010@R\u001a\u0010G\u001a\b\u0012\u0004\u0012\u00028\u00000\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010@R\u001a\u0010I\u001a\b\u0012\u0004\u0012\u0002000\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010@R\u0018\u0010M\u001a\u0004\u0018\u00010J8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010LR\u0017\u0010Q\u001a\u00020N8\u0006¢\u0006\f\n\u0004\b\u0010\u0010O\u001a\u0004\bK\u0010PR\u0018\u0010S\u001a\u00020\u0012*\u00028\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bD\u0010RR\u0018\u0010\r\u001a\u00020\f*\u00020\u00018BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bF\u0010TR\u0018\u0010U\u001a\u00020\f*\u00020\u00018BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bB\u0010TR\u0011\u0010X\u001a\u00020V8F¢\u0006\u0006\u001a\u0004\bH\u0010W¨\u0006Y"}, d2 = {"Landroidx/compose/foundation/lazy/layout/k0;", "Landroidx/compose/foundation/lazy/layout/j1;", "T", "", "<init>", "()V", "key", "", "o", "(Ljava/lang/Object;)V", "n", "item", "", "mainAxisOffset", "Landroidx/compose/foundation/lazy/layout/k0$c;", "itemInfo", "k", "(Landroidx/compose/foundation/lazy/layout/j1;ILandroidx/compose/foundation/lazy/layout/k0$c;)V", "", "isMovingAway", "q", "(Landroidx/compose/foundation/lazy/layout/j1;Z)V", "", "s", "([ILandroidx/compose/foundation/lazy/layout/j1;)I", "consumedScroll", "layoutWidth", "layoutHeight", "", "positionedItems", "Landroidx/compose/foundation/lazy/layout/w0;", "keyIndexMap", "Landroidx/compose/foundation/lazy/layout/m1;", "itemProvider", "isVertical", "isLookingAhead", "laneCount", "hasLookaheadOccurred", "layoutMinOffset", "layoutMaxOffset", "Lkotlinx/coroutines/r0;", "coroutineScope", "Landroidx/compose/ui/graphics/f3;", "graphicsContext", "m", "(IIILjava/util/List;Landroidx/compose/foundation/lazy/layout/w0;Landroidx/compose/foundation/lazy/layout/m1;ZZIZIILkotlinx/coroutines/r0;Landroidx/compose/ui/graphics/f3;)V", "p", "placeableIndex", "Landroidx/compose/foundation/lazy/layout/f0;", "e", "(Ljava/lang/Object;I)Landroidx/compose/foundation/lazy/layout/f0;", "Landroidx/collection/r2;", "a", "Landroidx/collection/r2;", "keyToItemInfoMap", "b", "Landroidx/compose/foundation/lazy/layout/w0;", "c", "I", "firstVisibleIndex", "Landroidx/collection/s2;", "d", "Landroidx/collection/s2;", "movingAwayKeys", "Ljava/util/List;", "movingInFromStartBound", "f", "movingInFromEndBound", "g", "movingAwayToStartBound", "h", "movingAwayToEndBound", "i", "disappearingItems", "Landroidx/compose/ui/node/t;", "j", "Landroidx/compose/ui/node/t;", "displayingNode", "Landroidx/compose/ui/g0;", "Landroidx/compose/ui/g0;", "()Landroidx/compose/ui/g0;", "modifier", "(Landroidx/compose/foundation/lazy/layout/j1;)Z", "hasAnimations", "(Landroidx/compose/foundation/lazy/layout/j1;)I", "crossAxisOffset", "Landroidx/compose/ui/unit/v;", "()J", "minSizeToFitDisappearingItems", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nLazyLayoutItemAnimator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyLayoutItemAnimator.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 ScatterMap.kt\nandroidx/collection/ScatterMap\n+ 6 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n+ 7 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 8 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 9 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 10 ScatterSet.kt\nandroidx/collection/ScatterSet\n+ 11 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 12 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n*L\n1#1,580:1\n103#2:581\n35#2,5:582\n104#2:587\n35#2,3:616\n39#2:626\n35#2,5:629\n35#2,5:636\n35#2,5:672\n35#2,5:679\n35#2,3:717\n39#2:726\n32#3:588\n32#3:590\n80#4:589\n80#4:591\n85#4:721\n90#4:723\n80#4:725\n365#5,3:592\n329#5,6:595\n339#5,3:602\n342#5,9:606\n368#5:615\n372#5,3:686\n329#5,6:689\n339#5,3:696\n342#5,2:700\n345#5,6:704\n375#5:710\n1399#6:601\n1270#6:605\n1399#6:651\n1270#6:655\n1399#6:695\n1270#6:699\n1#7:619\n13472#8,2:620\n13472#8,2:622\n13472#8,2:624\n13537#8,3:658\n12637#8,2:661\n13472#8,2:684\n13472#8,2:702\n13537#8,3:711\n13537#8,3:714\n1021#9,2:627\n1011#9,2:634\n1021#9,2:670\n1011#9,2:677\n231#10,3:641\n200#10,7:644\n211#10,3:652\n214#10,2:656\n217#10,6:663\n234#10:669\n54#11:720\n59#11:722\n30#12:724\n*S KotlinDebug\n*F\n+ 1 LazyLayoutItemAnimator.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator\n*L\n89#1:581\n89#1:582,5\n89#1:587\n113#1:616,3\n113#1:626\n189#1:629,5\n199#1:636,5\n289#1:672,5\n314#1:679,5\n426#1:717,3\n426#1:726\n102#1:588\n104#1:590\n102#1:589\n104#1:591\n431#1:721\n432#1:723\n430#1:725\n111#1:592,3\n111#1:595,6\n111#1:602,3\n111#1:606,9\n111#1:615\n361#1:686,3\n361#1:689,6\n361#1:696,3\n361#1:700,2\n361#1:704,6\n361#1:710\n111#1:601\n111#1:605\n210#1:651\n210#1:655\n361#1:695\n361#1:699\n145#1:620,2\n157#1:622,2\n166#1:624,2\n226#1:658,3\n264#1:661,2\n346#1:684,2\n362#1:702,2\n383#1:711,3\n394#1:714,3\n188#1:627,2\n198#1:634,2\n288#1:670,2\n313#1:677,2\n210#1:641,3\n210#1:644,7\n210#1:652,3\n210#1:656,2\n210#1:663,6\n210#1:669\n431#1:720\n432#1:722\n430#1:724\n*E\n"})
public final class k0<T extends j1> {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f11517l = 8;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private w0 f11519b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f11520c;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.m
    private androidx.compose.ui.node.t f11527j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final androidx.collection.r2<Object, k0<T>.c> f11518a = androidx.collection.i3.u();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final androidx.collection.s2<Object> f11521d = androidx.collection.k3.b();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final List<T> f11522e = new ArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final List<T> f11523f = new ArrayList();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private final List<T> f11524g = new ArrayList();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private final List<T> f11525h = new ArrayList();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private final List<f0> f11526i = new ArrayList();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.g0 f11528k = new a(this);

    /* JADX INFO: compiled from: LazyLayoutItemAnimator.kt */
    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0013\u0012\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0014\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u0003HÂ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0013\u0010\u0010\u001a\u00020\f*\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001e\u0010\u0012\u001a\u00020\u00002\f\b\u0002\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0003HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aHÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\u0018\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u001f¨\u0006 "}, d2 = {"Landroidx/compose/foundation/lazy/layout/k0$a;", "Landroidx/compose/ui/node/g1;", "Landroidx/compose/foundation/lazy/layout/k0$b;", "Landroidx/compose/foundation/lazy/layout/k0;", "animator", "<init>", "(Landroidx/compose/foundation/lazy/layout/k0;)V", "e", "()Landroidx/compose/foundation/lazy/layout/k0;", "h", "()Landroidx/compose/foundation/lazy/layout/k0$b;", "node", "", "j", "(Landroidx/compose/foundation/lazy/layout/k0$b;)V", "Landroidx/compose/ui/platform/n2;", "c", "(Landroidx/compose/ui/platform/n2;)V", "f", "(Landroidx/compose/foundation/lazy/layout/k0;)Landroidx/compose/foundation/lazy/layout/k0$a;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Landroidx/compose/foundation/lazy/layout/k0;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class a extends androidx.compose.ui.node.g1<b> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @qd.l
        private final k0<?> f11529c;

        public a(@qd.l k0<?> k0Var) {
            this.f11529c = k0Var;
        }

        private final k0<?> e() {
            return this.f11529c;
        }

        public static a g(a aVar, k0 k0Var, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                k0Var = aVar.f11529c;
            }
            aVar.getClass();
            return new a(k0Var);
        }

        @Override // androidx.compose.ui.node.g1
        public void c(@qd.l androidx.compose.ui.platform.n2 n2Var) {
            n2Var.d("DisplayingDisappearingItemsElement");
        }

        @Override // androidx.compose.ui.node.g1
        public boolean equals(@qd.m Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && Intrinsics.g(this.f11529c, ((a) obj).f11529c);
        }

        @qd.l
        public final a f(@qd.l k0<?> k0Var) {
            return new a(k0Var);
        }

        @Override // androidx.compose.ui.node.g1
        @qd.l
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public b a() {
            return new b(this.f11529c);
        }

        @Override // androidx.compose.ui.node.g1
        public int hashCode() {
            return this.f11529c.hashCode();
        }

        @Override // androidx.compose.ui.node.g1
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public void d(@qd.l b bVar) {
            bVar.jc(this.f11529c);
        }

        @qd.l
        public String toString() {
            return "DisplayingDisappearingItemsElement(animator=" + this.f11529c + ')';
        }
    }

    /* JADX INFO: compiled from: LazyLayoutItemAnimator.kt */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0082\b\u0018\u00002\u00020\u00012\u00020\u0002B\u0013\u0012\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0014\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u0003HÂ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0013\u0010\u000b\u001a\u00020\n*\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u0019\u0010\u0010\u001a\u00020\n2\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0003¢\u0006\u0004\b\u0010\u0010\u0006J\u001e\u0010\u0011\u001a\u00020\u00002\f\b\u0002\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0003HÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u001a\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Landroidx/compose/foundation/lazy/layout/k0$b;", "Landroidx/compose/ui/g0$d;", "Landroidx/compose/ui/node/t;", "Landroidx/compose/foundation/lazy/layout/k0;", "animator", "<init>", "(Landroidx/compose/foundation/lazy/layout/k0;)V", "gc", "()Landroidx/compose/foundation/lazy/layout/k0;", "Landroidx/compose/ui/graphics/drawscope/c;", "", "S", "(Landroidx/compose/ui/graphics/drawscope/c;)V", "Pb", "()V", "Qb", "jc", "hc", "(Landroidx/compose/foundation/lazy/layout/k0;)Landroidx/compose/foundation/lazy/layout/k0$b;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "p", "Landroidx/compose/foundation/lazy/layout/k0;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nLazyLayoutItemAnimator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyLayoutItemAnimator.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator$DisplayingDisappearingItemsNode\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n*L\n1#1,580:1\n35#2,3:581\n39#2:591\n120#3,7:584\n*S KotlinDebug\n*F\n+ 1 LazyLayoutItemAnimator.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator$DisplayingDisappearingItemsNode\n*L\n545#1:581,3\n545#1:591\n549#1:584,7\n*E\n"})
    private static final class b extends g0.d implements androidx.compose.ui.node.t {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        @qd.l
        private k0<?> f11530p;

        public b(@qd.l k0<?> k0Var) {
            this.f11530p = k0Var;
        }

        private final k0<?> gc() {
            return this.f11530p;
        }

        public static b ic(b bVar, k0 k0Var, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                k0Var = bVar.f11530p;
            }
            bVar.getClass();
            return new b(k0Var);
        }

        @Override // androidx.compose.ui.g0.d
        public void Pb() {
            ((k0) this.f11530p).f11527j = this;
        }

        @Override // androidx.compose.ui.g0.d
        public void Qb() {
            this.f11530p.p();
        }

        @Override // androidx.compose.ui.node.t
        public void S(@qd.l androidx.compose.ui.graphics.drawscope.c cVar) {
            List list = ((k0) this.f11530p).f11526i;
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                f0 f0Var = (f0) list.get(i10);
                androidx.compose.ui.graphics.layer.c cVarT = f0Var.t();
                if (cVarT != null) {
                    float fS = (int) (f0Var.s() >> 32);
                    float fH = fS - ((int) (cVarT.H() >> 32));
                    float fS2 = ((int) (f0Var.s() & 4294967295L)) - ((int) (cVarT.H() & 4294967295L));
                    cVar.j5().j().c(fH, fS2);
                    try {
                        androidx.compose.ui.graphics.layer.e.a(cVar, cVarT);
                    } finally {
                        cVar.j5().j().c(-fH, -fS2);
                    }
                }
            }
            cVar.d6();
        }

        public boolean equals(@qd.m Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof b) && Intrinsics.g(this.f11530p, ((b) obj).f11530p);
        }

        public int hashCode() {
            return this.f11530p.hashCode();
        }

        @qd.l
        public final b hc(@qd.l k0<?> k0Var) {
            return new b(k0Var);
        }

        public final void jc(@qd.l k0<?> k0Var) {
            if (Intrinsics.g(this.f11530p, k0Var) || !z().Lb()) {
                return;
            }
            this.f11530p.p();
            ((k0) k0Var).f11527j = this;
            this.f11530p = k0Var;
        }

        @qd.l
        public String toString() {
            return "DisplayingDisappearingItemsNode(animator=" + this.f11530p + ')';
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: LazyLayoutItemAnimator.kt */
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J?\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00028\u00002\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\t¢\u0006\u0004\b\u000e\u0010\u000fR4\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u00102\u000e\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u00108\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R$\u0010\u001e\u001a\u0004\u0018\u00010\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\"\u0010\f\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\"\u0010&\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010\u001f\u001a\u0004\b$\u0010!\"\u0004\b%\u0010#R\"\u0010)\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010\u001f\u001a\u0004\b'\u0010!\"\u0004\b(\u0010#R$\u0010\n\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\t8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b*\u0010\u001f\u001a\u0004\b+\u0010!R$\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\t8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b+\u0010\u001f\u001a\u0004\b*\u0010!R\u0014\u0010/\u001a\u00020,8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b-\u0010.¨\u00060"}, d2 = {"Landroidx/compose/foundation/lazy/layout/k0$c;", "", "<init>", "(Landroidx/compose/foundation/lazy/layout/k0;)V", "positionedItem", "Lkotlinx/coroutines/r0;", "coroutineScope", "Landroidx/compose/ui/graphics/f3;", "graphicsContext", "", "layoutMinOffset", "layoutMaxOffset", "crossAxisOffset", "", "n", "(Landroidx/compose/foundation/lazy/layout/j1;Lkotlinx/coroutines/r0;Landroidx/compose/ui/graphics/f3;III)V", "", "Landroidx/compose/foundation/lazy/layout/f0;", "value", "a", "[Landroidx/compose/foundation/lazy/layout/f0;", "b", "()[Landroidx/compose/foundation/lazy/layout/f0;", "animations", "Landroidx/compose/ui/unit/c;", "Landroidx/compose/ui/unit/c;", "c", "()Landroidx/compose/ui/unit/c;", "j", "(Landroidx/compose/ui/unit/c;)V", "constraints", "I", "d", "()I", "k", "(I)V", "e", "l", "lane", "h", "m", "span", "f", "g", "", "i", "()Z", "isRunningPlacement", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nLazyLayoutItemAnimator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyLayoutItemAnimator.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator$ItemInfo\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,580:1\n12637#2,2:581\n1#3:583\n*S KotlinDebug\n*F\n+ 1 LazyLayoutItemAnimator.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator$ItemInfo\n*L\n472#1:581,2\n*E\n"})
    final class c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.m
        private androidx.compose.ui.unit.c f11532b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f11533c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f11534d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f11536f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f11537g;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private f0[] f11531a = m0.f11560a;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f11535e = 1;

        public c() {
        }

        private final boolean i() {
            for (f0 f0Var : this.f11531a) {
                if (f0Var != null && f0Var.C()) {
                    return true;
                }
            }
            return false;
        }

        public static /* synthetic */ void o(c cVar, j1 j1Var, kotlinx.coroutines.r0 r0Var, androidx.compose.ui.graphics.f3 f3Var, int i10, int i11, int i12, int i13, Object obj) {
            if ((i13 & 32) != 0) {
                i12 = k0.this.f(j1Var);
            }
            cVar.n(j1Var, r0Var, f3Var, i10, i11, i12);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit p(k0 k0Var) {
            androidx.compose.ui.node.t tVar = k0Var.f11527j;
            if (tVar != null) {
                androidx.compose.ui.node.u.b(tVar);
            }
            return Unit.f107790a;
        }

        @qd.l
        public final f0[] b() {
            return this.f11531a;
        }

        @qd.m
        public final androidx.compose.ui.unit.c c() {
            return this.f11532b;
        }

        public final int d() {
            return this.f11533c;
        }

        public final int e() {
            return this.f11534d;
        }

        public final int f() {
            return this.f11537g;
        }

        public final int g() {
            return this.f11536f;
        }

        public final int h() {
            return this.f11535e;
        }

        public final void j(@qd.m androidx.compose.ui.unit.c cVar) {
            this.f11532b = cVar;
        }

        public final void k(int i10) {
            this.f11533c = i10;
        }

        public final void l(int i10) {
            this.f11534d = i10;
        }

        public final void m(int i10) {
            this.f11535e = i10;
        }

        public final void n(@qd.l T t10, @qd.l kotlinx.coroutines.r0 r0Var, @qd.l androidx.compose.ui.graphics.f3 f3Var, int i10, int i11, int i12) {
            if (!i()) {
                this.f11536f = i10;
                this.f11537g = i11;
            }
            int length = this.f11531a.length;
            for (int iA = t10.a(); iA < length; iA++) {
                f0 f0Var = this.f11531a[iA];
                if (f0Var != null) {
                    f0Var.D();
                }
            }
            if (this.f11531a.length != t10.a()) {
                Object[] objArrCopyOf = Arrays.copyOf(this.f11531a, t10.a());
                Intrinsics.o(objArrCopyOf, "copyOf(...)");
                this.f11531a = (f0[]) objArrCopyOf;
            }
            this.f11532b = androidx.compose.ui.unit.c.a(t10.j());
            this.f11533c = i12;
            this.f11534d = t10.e();
            this.f11535e = t10.d();
            int iA2 = t10.a();
            final k0<T> k0Var = k0.this;
            for (int i13 = 0; i13 < iA2; i13++) {
                t tVarC = m0.c(t10.o(i13));
                if (tVarC == null) {
                    f0 f0Var2 = this.f11531a[i13];
                    if (f0Var2 != null) {
                        f0Var2.D();
                    }
                    this.f11531a[i13] = null;
                } else {
                    f0 f0Var3 = this.f11531a[i13];
                    if (f0Var3 == null) {
                        f0Var3 = new f0(r0Var, f3Var, new Function0() { // from class: androidx.compose.foundation.lazy.layout.l0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return k0.c.p(k0Var);
                            }
                        });
                        this.f11531a[i13] = f0Var3;
                    }
                    f0Var3.H(tVarC.gc());
                    f0Var3.N(tVarC.ic());
                    f0Var3.I(tVarC.hc());
                }
            }
        }
    }

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 LazyLayoutItemAnimator.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator\n*L\n1#1,102:1\n198#2:103\n*E\n"})
    public static final class d<T> implements Comparator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ w0 f11539a;

        public d(w0 w0Var) {
            this.f11539a = w0Var;
        }

        @Override // java.util.Comparator
        public final int compare(T t10, T t11) {
            return ComparisonsKt.l(Integer.valueOf(this.f11539a.h0(((j1) t10).getKey())), Integer.valueOf(this.f11539a.h0(((j1) t11).getKey())));
        }
    }

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 LazyLayoutItemAnimator.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator\n*L\n1#1,102:1\n313#2:103\n*E\n"})
    public static final class e<T> implements Comparator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ w0 f11540a;

        public e(w0 w0Var) {
            this.f11540a = w0Var;
        }

        @Override // java.util.Comparator
        public final int compare(T t10, T t11) {
            return ComparisonsKt.l(Integer.valueOf(this.f11540a.h0(((j1) t10).getKey())), Integer.valueOf(this.f11540a.h0(((j1) t11).getKey())));
        }
    }

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareByDescending$1\n+ 2 LazyLayoutItemAnimator.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator\n*L\n1#1,121:1\n188#2:122\n*E\n"})
    public static final class f<T> implements Comparator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ w0 f11541a;

        public f(w0 w0Var) {
            this.f11541a = w0Var;
        }

        @Override // java.util.Comparator
        public final int compare(T t10, T t11) {
            return ComparisonsKt.l(Integer.valueOf(this.f11541a.h0(((j1) t11).getKey())), Integer.valueOf(this.f11541a.h0(((j1) t10).getKey())));
        }
    }

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareByDescending$1\n+ 2 LazyLayoutItemAnimator.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator\n*L\n1#1,121:1\n288#2:122\n*E\n"})
    public static final class g<T> implements Comparator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ w0 f11542a;

        public g(w0 w0Var) {
            this.f11542a = w0Var;
        }

        @Override // java.util.Comparator
        public final int compare(T t10, T t11) {
            return ComparisonsKt.l(Integer.valueOf(this.f11542a.h0(((j1) t11).getKey())), Integer.valueOf(this.f11542a.h0(((j1) t10).getKey())));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int f(j1 j1Var) {
        long jP = j1Var.p(0);
        return (int) (!j1Var.h() ? jP & 4294967295L : jP >> 32);
    }

    private final boolean g(T t10) {
        int iA = t10.a();
        for (int i10 = 0; i10 < iA; i10++) {
            if (m0.c(t10.o(i10)) != null) {
                return true;
            }
        }
        return false;
    }

    private final int h(j1 j1Var) {
        long jP = j1Var.p(0);
        return (int) (j1Var.h() ? jP & 4294967295L : jP >> 32);
    }

    private final void k(T t10, int i10, k0<T>.c cVar) {
        int i11 = 0;
        long jP = t10.p(0);
        long jH = t10.h() ? androidx.compose.ui.unit.r.h(jP, 0, i10, 1, null) : androidx.compose.ui.unit.r.h(jP, i10, 0, 2, null);
        f0[] f0VarArrB = cVar.b();
        int length = f0VarArrB.length;
        int i12 = 0;
        while (i11 < length) {
            f0 f0Var = f0VarArrB[i11];
            int i13 = i12 + 1;
            if (f0Var != null) {
                f0Var.O(androidx.compose.ui.unit.r.s(jH, androidx.compose.ui.unit.r.r(t10.p(i12), jP)));
            }
            i11++;
            i12 = i13;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void l(k0 k0Var, j1 j1Var, int i10, c cVar, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            Object objP = k0Var.f11518a.p(j1Var.getKey());
            Intrinsics.m(objP);
            cVar = (c) objP;
        }
        k0Var.k(j1Var, i10, cVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0059  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void n() {
        if (this.f11518a.y()) {
            androidx.collection.r2<Object, k0<T>.c> r2Var = this.f11518a;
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
                                for (f0 f0Var : ((c) objArr[(i10 << 3) + i12]).b()) {
                                    if (f0Var != null) {
                                        f0Var.D();
                                    }
                                }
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
            this.f11518a.K();
        }
    }

    private final void o(Object obj) {
        f0[] f0VarArrB;
        c cVar = (c) this.f11518a.l0(obj);
        if (cVar == null || (f0VarArrB = cVar.b()) == null) {
            return;
        }
        for (f0 f0Var : f0VarArrB) {
            if (f0Var != null) {
                f0Var.D();
            }
        }
    }

    private final void q(T t10, boolean z10) {
        Object objP = this.f11518a.p(t10.getKey());
        Intrinsics.m(objP);
        f0[] f0VarArrB = ((c) objP).b();
        int length = f0VarArrB.length;
        int i10 = 0;
        int i11 = 0;
        while (i10 < length) {
            f0 f0Var = f0VarArrB[i10];
            int i12 = i11 + 1;
            if (f0Var != null) {
                long jP = t10.p(i11);
                long jX = f0Var.x();
                f0.f11419s.getClass();
                if (!androidx.compose.ui.unit.r.k(jX, f0.f11421u) && !androidx.compose.ui.unit.r.k(jX, jP)) {
                    f0Var.o(androidx.compose.ui.unit.r.r(jP, jX), z10);
                }
                f0Var.O(jP);
            }
            i10++;
            i11 = i12;
        }
    }

    static /* synthetic */ void r(k0 k0Var, j1 j1Var, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        k0Var.q(j1Var, z10);
    }

    private final int s(int[] iArr, T t10) {
        int iE = t10.e();
        int iD = t10.d() + iE;
        int iMax = 0;
        while (iE < iD) {
            int iN = t10.n() + iArr[iE];
            iArr[iE] = iN;
            iMax = Math.max(iMax, iN);
            iE++;
        }
        return iMax;
    }

    @qd.m
    public final f0 e(@qd.l Object obj, int i10) {
        f0[] f0VarArrB;
        c cVar = (c) this.f11518a.p(obj);
        if (cVar == null || (f0VarArrB = cVar.b()) == null) {
            return null;
        }
        return f0VarArrB[i10];
    }

    public final long i() {
        androidx.compose.ui.unit.v.f37266b.getClass();
        long jMax = androidx.compose.ui.unit.v.f37267c;
        List<f0> list = this.f11526i;
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            f0 f0Var = list.get(i10);
            androidx.compose.ui.graphics.layer.c cVarT = f0Var.t();
            if (cVarT != null) {
                int iMax = Math.max((int) (jMax >> 32), ((int) (f0Var.x() >> 32)) + ((int) (cVarT.F() >> 32)));
                jMax = (((long) Math.max((int) (jMax & 4294967295L), ((int) (f0Var.x() & 4294967295L)) + ((int) (cVarT.F() & 4294967295L)))) & 4294967295L) | (((long) iMax) << 32);
            }
        }
        return jMax;
    }

    @qd.l
    public final androidx.compose.ui.g0 j() {
        return this.f11528k;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v28, types: [androidx.compose.foundation.lazy.layout.k0$c] */
    /* JADX WARN: Type inference failed for: r2v38 */
    /* JADX WARN: Type inference failed for: r2v41 */
    /* JADX WARN: Type inference failed for: r2v66 */
    /* JADX WARN: Type inference failed for: r35v1, types: [androidx.compose.foundation.lazy.layout.k0$c] */
    public final void m(int i10, int i11, int i12, @qd.l List<T> list, @qd.l w0 w0Var, @qd.l m1<T> m1Var, boolean z10, boolean z11, int i13, boolean z12, int i14, int i15, @qd.l kotlinx.coroutines.r0 r0Var, @qd.l androidx.compose.ui.graphics.f3 f3Var) {
        long j10;
        long j11;
        int[] iArr;
        int i16;
        int i17;
        int i18;
        Object[] objArr;
        int i19;
        Object[] objArr2;
        long j12;
        int i20;
        f0[] f0VarArr;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        long[] jArr;
        long[] jArr2;
        int i26;
        w0 w0Var2 = this.f11519b;
        this.f11519b = w0Var;
        int size = list.size();
        int i27 = 0;
        while (true) {
            if (i27 >= size) {
                if (this.f11518a.x()) {
                    n();
                    return;
                }
            } else if (g(list.get(i27))) {
                break;
            } else {
                i27++;
            }
        }
        int i28 = this.f11520c;
        j1 j1Var = (j1) CollectionsKt.L2(list);
        this.f11520c = j1Var != null ? j1Var.getIndex() : 0;
        if (z10) {
            j10 = 4294967295L;
            j11 = (((long) i10) & 4294967295L) | (((long) 0) << 32);
        } else {
            j10 = 4294967295L;
            j11 = (((long) i10) << 32) | (((long) 0) & 4294967295L);
        }
        boolean z13 = z11 || !z12;
        androidx.collection.r2<Object, k0<T>.c> r2Var = this.f11518a;
        Object[] objArr3 = r2Var.f6001b;
        long[] jArr3 = r2Var.f6000a;
        long j13 = j10;
        int length = jArr3.length - 2;
        if (length >= 0) {
            int i29 = 0;
            while (true) {
                long j14 = jArr3[i29];
                if ((((~j14) << 7) & j14 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i30 = 8 - ((~(i29 - length)) >>> 31);
                    int i31 = 0;
                    while (i31 < i30) {
                        if ((j14 & 255) < 128) {
                            jArr2 = jArr3;
                            i26 = i31;
                            this.f11521d.C(objArr3[(i29 << 3) + i31]);
                        } else {
                            jArr2 = jArr3;
                            i26 = i31;
                        }
                        j14 >>= 8;
                        i31 = i26 + 1;
                        jArr3 = jArr2;
                    }
                    jArr = jArr3;
                    if (i30 != 8) {
                        break;
                    }
                } else {
                    jArr = jArr3;
                }
                int i32 = i29;
                if (i32 == length) {
                    break;
                }
                i29 = i32 + 1;
                jArr3 = jArr;
            }
        }
        int size2 = list.size();
        int i33 = 0;
        while (i33 < size2) {
            T t10 = list.get(i33);
            this.f11521d.g0(t10.getKey());
            if (g(t10)) {
                c cVar = (c) this.f11518a.p(t10.getKey());
                int iH0 = w0Var2 != null ? w0Var2.h0(t10.getKey()) : -1;
                boolean z14 = iH0 == -1 && w0Var2 != null;
                if (cVar == null) {
                    k0<T>.c cVar2 = new c();
                    c.o(cVar2, t10, r0Var, f3Var, i14, i15, 0, 32, null);
                    i22 = size2;
                    i23 = i33;
                    this.f11518a.q0(t10.getKey(), cVar2);
                    if (t10.getIndex() == iH0 || iH0 == -1) {
                        long jP = t10.p(0);
                        k(t10, (int) (t10.h() ? jP & j13 : jP >> 32), cVar2);
                        if (z14) {
                            for (f0 f0Var : cVar2.b()) {
                                if (f0Var != null) {
                                    f0Var.m();
                                    Unit unit = Unit.f107790a;
                                }
                            }
                        }
                        Unit unit2 = Unit.f107790a;
                    } else if (iH0 < i28) {
                        this.f11522e.add(t10);
                    } else {
                        this.f11523f.add(t10);
                    }
                    i21 = i28;
                } else {
                    i22 = size2;
                    i23 = i33;
                    if (z13) {
                        c.o(cVar, t10, r0Var, f3Var, i14, i15, 0, 32, null);
                        f0[] f0VarArrB = cVar.b();
                        int length2 = f0VarArrB.length;
                        int i34 = 0;
                        while (i34 < length2) {
                            f0 f0Var2 = f0VarArrB[i34];
                            f0[] f0VarArr2 = f0VarArrB;
                            int i35 = i28;
                            if (f0Var2 != null) {
                                long jX = f0Var2.x();
                                f0.f11419s.getClass();
                                i24 = length2;
                                i25 = i34;
                                if (!androidx.compose.ui.unit.r.k(jX, f0.f11421u)) {
                                    f0Var2.O(androidx.compose.ui.unit.r.s(f0Var2.x(), j11));
                                }
                            } else {
                                i24 = length2;
                                i25 = i34;
                            }
                            i34 = i25 + 1;
                            f0VarArrB = f0VarArr2;
                            i28 = i35;
                            length2 = i24;
                        }
                        i21 = i28;
                        if (z14) {
                            for (f0 f0Var3 : cVar.b()) {
                                if (f0Var3 != null) {
                                    if (f0Var3.A()) {
                                        this.f11526i.remove(f0Var3);
                                        androidx.compose.ui.node.t tVar = this.f11527j;
                                        if (tVar != null) {
                                            androidx.compose.ui.node.u.b(tVar);
                                            Unit unit3 = Unit.f107790a;
                                        }
                                    }
                                    f0Var3.m();
                                }
                            }
                        }
                        q(t10, false);
                    } else {
                        i21 = i28;
                    }
                    Unit unit4 = Unit.f107790a;
                }
            } else {
                i21 = i28;
                i22 = size2;
                i23 = i33;
                o(t10.getKey());
                Unit unit5 = Unit.f107790a;
            }
            i33 = i23 + 1;
            i28 = i21;
            size2 = i22;
        }
        int[] iArr2 = new int[i13];
        if (!z13 || w0Var2 == null) {
            iArr = iArr2;
            i16 = 8;
        } else {
            if (this.f11522e.isEmpty()) {
                iArr = iArr2;
                i16 = 8;
            } else {
                List<T> list2 = this.f11522e;
                if (list2.size() > 1) {
                    CollectionsKt.r0(list2, new f(w0Var2));
                }
                List<T> list3 = this.f11522e;
                int size3 = list3.size();
                int i36 = 0;
                while (i36 < size3) {
                    T t11 = list3.get(i36);
                    l(this, t11, i14 - s(iArr2, t11), null, 4, null);
                    q(t11, false);
                    i36++;
                    iArr2 = iArr2;
                }
                int[] iArr3 = iArr2;
                i16 = 8;
                ArraysKt.T1(iArr3, 0, 0, 0, 6, null);
                iArr = iArr3;
            }
            if (!this.f11523f.isEmpty()) {
                List<T> list4 = this.f11523f;
                if (list4.size() > 1) {
                    CollectionsKt.r0(list4, new d(w0Var2));
                }
                List<T> list5 = this.f11523f;
                int size4 = list5.size();
                for (int i37 = 0; i37 < size4; i37++) {
                    T t12 = list5.get(i37);
                    l(this, t12, (i15 + s(iArr, t12)) - t12.n(), null, 4, null);
                    q(t12, false);
                }
                ArraysKt.T1(iArr, 0, 0, 0, 6, null);
            }
        }
        androidx.collection.s2<Object> s2Var = this.f11521d;
        Object[] objArr4 = s2Var.f6033b;
        long[] jArr4 = s2Var.f6032a;
        int length3 = jArr4.length - 2;
        if (length3 >= 0) {
            int i38 = 0;
            while (true) {
                int i39 = i16;
                long j15 = jArr4[i38];
                long[] jArr5 = jArr4;
                Object[] objArr5 = objArr4;
                if ((((~j15) << 7) & j15 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i40 = 8 - ((~(i38 - length3)) >>> 31);
                    int i41 = 0;
                    while (i41 < i40) {
                        if ((j15 & 255) < 128) {
                            Object obj = objArr5[(i38 << 3) + i41];
                            i19 = i41;
                            ?? r22 = (c) this.f11518a.p(obj);
                            if (r22 != 0) {
                                objArr2 = objArr5;
                                int iH02 = w0Var.h0(obj);
                                j12 = j15;
                                r22.m(Math.min(i13, r22.h()));
                                r22.l(Math.min(i13 - r22.h(), r22.e()));
                                if (iH02 == -1) {
                                    f0[] f0VarArrB2 = r22.b();
                                    int length4 = f0VarArrB2.length;
                                    int i42 = 0;
                                    boolean z15 = false;
                                    int i43 = 0;
                                    ?? r23 = r22;
                                    while (i42 < length4) {
                                        ?? r35 = r23;
                                        f0 f0Var4 = f0VarArrB2[i42];
                                        int i44 = i43 + 1;
                                        if (f0Var4 == null) {
                                            f0VarArr = f0VarArrB2;
                                        } else if (f0Var4.A()) {
                                            Unit unit6 = Unit.f107790a;
                                            f0VarArr = f0VarArrB2;
                                            z15 = true;
                                        } else if (f0Var4.z()) {
                                            f0Var4.D();
                                            r35.b()[i43] = null;
                                            f0VarArr = f0VarArrB2;
                                            this.f11526i.remove(f0Var4);
                                            androidx.compose.ui.node.t tVar2 = this.f11527j;
                                            if (tVar2 != null) {
                                                androidx.compose.ui.node.u.b(tVar2);
                                                Unit unit7 = Unit.f107790a;
                                            }
                                        } else {
                                            f0VarArr = f0VarArrB2;
                                            if (f0Var4.t() != null) {
                                                f0Var4.n();
                                            }
                                            if (f0Var4.A()) {
                                                this.f11526i.add(f0Var4);
                                                androidx.compose.ui.node.t tVar3 = this.f11527j;
                                                if (tVar3 != null) {
                                                    androidx.compose.ui.node.u.b(tVar3);
                                                    Unit unit8 = Unit.f107790a;
                                                }
                                                z15 = true;
                                            } else {
                                                f0Var4.D();
                                                r35.b()[i43] = null;
                                            }
                                            Unit unit9 = Unit.f107790a;
                                        }
                                        i42++;
                                        i43 = i44;
                                        f0VarArrB2 = f0VarArr;
                                        r23 = r35;
                                    }
                                    if (!z15) {
                                        o(obj);
                                    }
                                    Unit unit10 = Unit.f107790a;
                                } else {
                                    androidx.compose.ui.unit.c cVarC = r22.c();
                                    Intrinsics.m(cVarC);
                                    j1 j1VarA = m1Var.a(iH02, r22.e(), r22.h(), cVarC.x());
                                    j1VarA.f(true);
                                    f0[] f0VarArrB3 = r22.b();
                                    int length5 = f0VarArrB3.length;
                                    int i45 = 0;
                                    while (true) {
                                        if (i45 < length5) {
                                            f0 f0Var5 = f0VarArrB3[i45];
                                            int i46 = i45;
                                            if (f0Var5 != null) {
                                                boolean zB = f0Var5.B();
                                                i20 = length5;
                                                if (zB) {
                                                    break;
                                                }
                                            } else {
                                                i20 = length5;
                                            }
                                            i45 = i46 + 1;
                                            length5 = i20;
                                        } else {
                                            if (w0Var2 == null || iH02 != w0Var2.h0(obj)) {
                                                break;
                                            }
                                            o(obj);
                                            Unit unit11 = Unit.f107790a;
                                        }
                                    }
                                    r22.n(j1VarA, r0Var, f3Var, i14, i15, r22.d());
                                    if (iH02 < this.f11520c) {
                                        this.f11524g.add((T) j1VarA);
                                    } else {
                                        this.f11525h.add((T) j1VarA);
                                    }
                                }
                            }
                            j15 = j12 >> i39;
                            i41 = i19 + 1;
                            objArr5 = objArr2;
                        } else {
                            i19 = i41;
                        }
                        objArr2 = objArr5;
                        j12 = j15;
                        j15 = j12 >> i39;
                        i41 = i19 + 1;
                        objArr5 = objArr2;
                    }
                    objArr = objArr5;
                    i16 = i39;
                    if (i40 != i16) {
                        break;
                    }
                } else {
                    objArr = objArr5;
                    i16 = i39;
                }
                if (i38 == length3) {
                    break;
                }
                i38++;
                objArr4 = objArr;
                jArr4 = jArr5;
            }
        }
        if (this.f11524g.isEmpty()) {
            i17 = i11;
            i18 = i12;
        } else {
            List<T> list6 = this.f11524g;
            if (list6.size() > 1) {
                CollectionsKt.r0(list6, new g(w0Var));
            }
            List<T> list7 = this.f11524g;
            int size5 = list7.size();
            for (int i47 = 0; i47 < size5; i47++) {
                T t13 = list7.get(i47);
                Object objP = this.f11518a.p(t13.getKey());
                Intrinsics.m(objP);
                c cVar3 = (c) objP;
                t13.k((z11 ? h((j1) CollectionsKt.G2(list)) : cVar3.g()) - s(iArr, t13), cVar3.d(), i11, i12);
                if (z13) {
                    q(t13, true);
                }
            }
            i17 = i11;
            i18 = i12;
            ArraysKt.T1(iArr, 0, 0, 0, 6, null);
        }
        if (!this.f11525h.isEmpty()) {
            List<T> list8 = this.f11525h;
            if (list8.size() > 1) {
                CollectionsKt.r0(list8, new e(w0Var));
            }
            List<T> list9 = this.f11525h;
            int size6 = list9.size();
            for (int i48 = 0; i48 < size6; i48++) {
                T t14 = list9.get(i48);
                Object objP2 = this.f11518a.p(t14.getKey());
                Intrinsics.m(objP2);
                c cVar4 = (c) objP2;
                t14.k((cVar4.f() - t14.n()) + s(iArr, t14), cVar4.d(), i17, i18);
                if (z13) {
                    q(t14, true);
                }
            }
        }
        List<T> list10 = this.f11524g;
        CollectionsKt.t1(list10);
        Unit unit12 = Unit.f107790a;
        list.addAll(0, list10);
        list.addAll(this.f11525h);
        this.f11522e.clear();
        this.f11523f.clear();
        this.f11524g.clear();
        this.f11525h.clear();
        this.f11521d.L();
    }

    public final void p() {
        n();
        this.f11519b = null;
        this.f11520c = -1;
    }
}