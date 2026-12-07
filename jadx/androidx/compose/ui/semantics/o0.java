package androidx.compose.ui.semantics;

import androidx.collection.a2;
import androidx.collection.q0;
import androidx.collection.r0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: SemanticsSort.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u001aO\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00000\u0005*\u00020\u00002\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u00012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u00012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00000\u0005H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001ag\u0010\u000f\u001a\u00020\u000e*\u00020\u00002\u0016\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\u00000\tj\b\u0012\u0004\u0012\u00020\u0000`\n2\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u00012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u00012\u0012\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00000\u00050\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010\u001aS\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00000\u0005*\u00020\u00002\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00000\u00052\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u00012\u0014\b\u0002\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00000\u00050\u0012H\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u001aS\u0010\u001b\u001a\u00020\u00022:\u0010\u0019\u001a6\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0017\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00000\u00180\u00160\tj\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0017\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00000\u00180\u0016`\n2\u0006\u0010\u001a\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u001b\u0010\u001c\"*\u0010\"\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00000\u001ej\b\u0012\u0004\u0012\u00020\u0000`\u001f0\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!\"&\u0010&\u001a\u0014\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020$0#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010%¨\u0006'"}, d2 = {"Landroidx/compose/ui/semantics/z;", "Lkotlin/Function1;", "", "isVisible", "isFocusableContainer", "", "listToSort", "g", "(Landroidx/compose/ui/semantics/z;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Ljava/util/List;)Ljava/util/List;", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "geometryList", "Landroidx/collection/a2;", "containerMapToChildren", "", "b", "(Landroidx/compose/ui/semantics/z;Ljava/util/ArrayList;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/collection/a2;)V", "parentListToSort", "Landroidx/collection/q0;", "containerChildrenMapping", "d", "(Landroidx/compose/ui/semantics/z;Ljava/util/List;Lkotlin/jvm/functions/Function1;Landroidx/collection/q0;)Ljava/util/List;", "Lkotlin/Pair;", "Lo0/j;", "", "rowGroupings", "node", "c", "(Ljava/util/ArrayList;Landroidx/compose/ui/semantics/z;)Z", "", "Ljava/util/Comparator;", "Lkotlin/Comparator;", "a", "[Ljava/util/Comparator;", "semanticComparators", "Lkotlin/Function2;", "", "Lkotlin/jvm/functions/Function2;", "UnmergedConfigComparator", "ui"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSemanticsSort.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SemanticsSort.kt\nandroidx/compose/ui/semantics/SemanticsSortKt\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,270:1\n35#2,5:271\n35#2,5:276\n35#2,5:281\n*S KotlinDebug\n*F\n+ 1 SemanticsSort.kt\nandroidx/compose/ui/semantics/SemanticsSortKt\n*L\n47#1:271,5\n78#1:276,5\n125#1:281,5\n*E\n"})
public final class o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final Comparator<z>[] f36001a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private static final Function2<z, z, Integer> f36002b;

    /* JADX INFO: compiled from: SemanticsSort.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/ui/semantics/z;", "a", "b", "", "d", "(Landroidx/compose/ui/semantics/z;Landroidx/compose/ui/semantics/z;)Ljava/lang/Integer;"}, k = 3, mv = {2, 1, 0})
    static final class a extends Lambda implements Function2<z, z, Integer> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f36003b = new a(2);

        /* JADX INFO: renamed from: androidx.compose.ui.semantics.o0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: SemanticsSort.kt */
        @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0007\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "d", "()Ljava/lang/Float;"}, k = 3, mv = {2, 1, 0})
        static final class C0277a extends Lambda implements Function0<Float> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public static final C0277a f36004b = new C0277a(0);

            C0277a() {
                super(0);
            }

            public final Float d() {
                return Float.valueOf(0.0f);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Float invoke() {
                return Float.valueOf(0.0f);
            }
        }

        /* JADX INFO: compiled from: SemanticsSort.kt */
        @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0007\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "d", "()Ljava/lang/Float;"}, k = 3, mv = {2, 1, 0})
        static final class b extends Lambda implements Function0<Float> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public static final b f36005b = new b(0);

            b() {
                super(0);
            }

            public final Float d() {
                return Float.valueOf(0.0f);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Float invoke() {
                return Float.valueOf(0.0f);
            }
        }

        a() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final Integer invoke(z zVar, z zVar2) {
            s sVarG = zVar.G();
            f0 f0Var = f0.f35911a;
            return Integer.valueOf(Float.compare(((Number) sVarG.n(f0Var.T(), C0277a.f36004b)).floatValue(), ((Number) zVar2.G().n(f0Var.T(), b.f36005b)).floatValue()));
        }
    }

    /* JADX INFO: compiled from: SemanticsSort.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "d", "()Ljava/lang/Boolean;"}, k = 3, mv = {2, 1, 0})
    static final class b extends Lambda implements Function0<Boolean> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b f36006b = new b(0);

        b() {
            super(0);
        }

        public final Boolean d() {
            return Boolean.FALSE;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            return Boolean.FALSE;
        }
    }

    /* JADX INFO: compiled from: SemanticsSort.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/semantics/z;", "it", "", "d", "(Landroidx/compose/ui/semantics/z;)Ljava/lang/Boolean;"}, k = 3, mv = {2, 1, 0})
    static final class c extends Lambda implements Function1<z, Boolean> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final c f36007b = new c(1);

        c() {
            super(1);
        }

        public final Boolean d(z zVar) {
            return Boolean.FALSE;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Boolean invoke(z zVar) {
            return Boolean.FALSE;
        }
    }

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$thenBy$2\n+ 2 SemanticsSort.kt\nandroidx/compose/ui/semantics/SemanticsSortKt\n*L\n1#1,158:1\n206#2:159\n*E\n"})
    public static final class d<T> implements Comparator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Comparator f36008a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Comparator f36009b;

        public d(Comparator comparator, Comparator comparator2) {
            this.f36008a = comparator;
            this.f36009b = comparator2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t10, T t11) {
            int iCompare = this.f36008a.compare(t10, t11);
            return iCompare != 0 ? iCompare : this.f36009b.compare(((z) t10).u(), ((z) t11).u());
        }
    }

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$thenBy$1\n+ 2 SemanticsSort.kt\nandroidx/compose/ui/semantics/SemanticsSortKt\n*L\n1#1,145:1\n208#2:146\n*E\n"})
    public static final class e<T> implements Comparator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Comparator f36010a;

        public e(Comparator comparator) {
            this.f36010a = comparator;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t10, T t11) {
            int iCompare = this.f36010a.compare(t10, t11);
            return iCompare != 0 ? iCompare : ComparisonsKt.l(Integer.valueOf(((z) t10).s()), Integer.valueOf(((z) t11).s()));
        }
    }

    static {
        Comparator<z>[] comparatorArr = new Comparator[2];
        int i10 = 0;
        while (i10 < 2) {
            Comparator comparator = i10 == 0 ? o.f36000a : l.f35981a;
            androidx.compose.ui.node.l0.f34638w2.getClass();
            comparatorArr[i10] = new e(new d(comparator, androidx.compose.ui.node.l0.x()));
            i10++;
        }
        f36001a = comparatorArr;
        f36002b = a.f36003b;
    }

    private static final void b(z zVar, ArrayList<z> arrayList, Function1<? super z, Boolean> function1, Function1<? super z, Boolean> function12, a2<List<z>> a2Var) {
        boolean zBooleanValue = ((Boolean) zVar.G().n(f0.f35911a.A(), b.f36006b)).booleanValue();
        if ((zBooleanValue || function12.invoke(zVar).booleanValue()) && function1.invoke(zVar).booleanValue()) {
            arrayList.add(zVar);
        }
        if (zBooleanValue) {
            a2Var.j0(zVar.s(), g(zVar, function1, function12, zVar.o()));
            return;
        }
        List<z> listO = zVar.o();
        int size = listO.size();
        for (int i10 = 0; i10 < size; i10++) {
            b(listO.get(i10), arrayList, function1, function12, a2Var);
        }
    }

    private static final boolean c(ArrayList<Pair<o0.j, List<z>>> arrayList, z zVar) {
        float fB = zVar.n().B();
        float fJ = zVar.n().j();
        boolean z10 = fB >= fJ;
        int iL = CollectionsKt.L(arrayList);
        if (iL >= 0) {
            int i10 = 0;
            while (true) {
                o0.j jVarE = arrayList.get(i10).e();
                boolean z11 = jVarE.B() >= jVarE.j();
                if (!z10 && !z11 && Math.max(fB, jVarE.B()) < Math.min(fJ, jVarE.j())) {
                    arrayList.set(i10, new Pair<>(jVarE.J(0.0f, fB, Float.POSITIVE_INFINITY, fJ), arrayList.get(i10).f()));
                    arrayList.get(i10).f().add(zVar);
                    return true;
                }
                if (i10 == iL) {
                    break;
                }
                i10++;
            }
        }
        return false;
    }

    @qd.l
    public static final List<z> d(@qd.l z zVar, @qd.l List<z> list, @qd.l Function1<? super z, Boolean> function1, @qd.l q0<List<z>> q0Var) {
        int size = 0;
        char c10 = ((androidx.compose.ui.node.l0) zVar.t()).getLayoutDirection() == androidx.compose.ui.unit.x.Rtl ? (char) 1 : (char) 0;
        ArrayList arrayList = new ArrayList(list.size() / 2);
        int iL = CollectionsKt.L(list);
        if (iL >= 0) {
            int i10 = 0;
            while (true) {
                z zVar2 = list.get(i10);
                if (i10 == 0 || !c(arrayList, zVar2)) {
                    arrayList.add(new Pair(zVar2.n(), CollectionsKt.U(zVar2)));
                }
                if (i10 == iL) {
                    break;
                }
                i10++;
            }
        }
        CollectionsKt.r0(arrayList, p0.f36015a);
        ArrayList arrayList2 = new ArrayList();
        Comparator<z> comparator = f36001a[c10 ^ 1];
        int size2 = arrayList.size();
        for (int i11 = 0; i11 < size2; i11++) {
            Pair pair = (Pair) arrayList.get(i11);
            CollectionsKt.r0((List) pair.f(), comparator);
            arrayList2.addAll((Collection) pair.f());
        }
        final Function2<z, z, Integer> function2 = f36002b;
        CollectionsKt.r0(arrayList2, new Comparator() { // from class: androidx.compose.ui.semantics.n0
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return o0.f(function2, obj, obj2);
            }
        });
        while (size <= CollectionsKt.L(arrayList2)) {
            List list2 = (List) q0Var.n(((z) arrayList2.get(size)).s());
            if (list2 != null) {
                if (function1.invoke(arrayList2.get(size)).booleanValue()) {
                    size++;
                } else {
                    arrayList2.remove(size);
                }
                arrayList2.addAll(size, list2);
                size += list2.size();
            } else {
                size++;
            }
        }
        return arrayList2;
    }

    public static /* synthetic */ List e(z zVar, List list, Function1 function1, q0 q0Var, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            function1 = c.f36007b;
        }
        if ((i10 & 4) != 0) {
            q0Var = r0.d();
        }
        return d(zVar, list, function1, q0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int f(Function2 function2, Object obj, Object obj2) {
        return ((Number) function2.invoke(obj, obj2)).intValue();
    }

    @qd.l
    public static final List<z> g(@qd.l z zVar, @qd.l Function1<? super z, Boolean> function1, @qd.l Function1<? super z, Boolean> function12, @qd.l List<z> list) {
        a2 a2VarJ = r0.j();
        ArrayList arrayList = new ArrayList();
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            b(list.get(i10), arrayList, function1, function12, a2VarJ);
        }
        return d(zVar, arrayList, function12, a2VarJ);
    }
}