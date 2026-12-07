package androidx.compose.ui.platform.accessibility;

import androidx.compose.ui.semantics.d;
import androidx.compose.ui.semantics.f0;
import androidx.compose.ui.semantics.s;
import androidx.compose.ui.semantics.t;
import androidx.compose.ui.semantics.z;
import androidx.compose.ui.util.e;
import androidx.core.view.accessibility.b0;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import o0.g;
import qd.l;

/* JADX INFO: compiled from: CollectionInfo.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001f\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0007\u0010\u0006\u001a\u0013\u0010\t\u001a\u00020\b*\u00020\u0000H\u0000¢\u0006\u0004\b\t\u0010\n\u001a\u001d\u0010\r\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00000\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000e\u001a\u001b\u0010\u0012\u001a\n \u0011*\u0004\u0018\u00010\u00100\u0010*\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013\u001a#\u0010\u0017\u001a\n \u0011*\u0004\u0018\u00010\u00160\u0016*\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0017\u0010\u0018\"\u0018\u0010\u001b\u001a\u00020\b*\u00020\u000f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, d2 = {"Landroidx/compose/ui/semantics/z;", "node", "Landroidx/core/view/accessibility/b0;", "info", "", "d", "(Landroidx/compose/ui/semantics/z;Landroidx/core/view/accessibility/b0;)V", "e", "", "b", "(Landroidx/compose/ui/semantics/z;)Z", "", "items", "a", "(Ljava/util/List;)Z", "Landroidx/compose/ui/semantics/d;", "Landroidx/core/view/accessibility/b0$f;", "kotlin.jvm.PlatformType", "f", "(Landroidx/compose/ui/semantics/d;)Landroidx/core/view/accessibility/b0$f;", "Landroidx/compose/ui/semantics/e;", "itemNode", "Landroidx/core/view/accessibility/b0$g;", "g", "(Landroidx/compose/ui/semantics/e;Landroidx/compose/ui/semantics/z;)Landroidx/core/view/accessibility/b0$g;", "c", "(Landroidx/compose/ui/semantics/d;)Z", "isLazyCollection", "ui"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCollectionInfo.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CollectionInfo.android.kt\nandroidx/compose/ui/platform/accessibility/CollectionInfo_androidKt\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 6 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n*L\n1#1,158:1\n35#2,5:159\n35#2,5:164\n368#2,7:169\n375#2,3:186\n399#2,6:189\n65#3:176\n69#3:179\n71#3:195\n65#3:196\n73#3:199\n69#3:200\n60#4:177\n70#4:180\n53#4,3:183\n60#4:197\n70#4:201\n23#5:178\n23#5:181\n23#5:198\n30#6:182\n*S KotlinDebug\n*F\n+ 1 CollectionInfo.android.kt\nandroidx/compose/ui/platform/accessibility/CollectionInfo_androidKt\n*L\n43#1:159,5\n87#1:164,5\n124#1:169,7\n124#1:186,3\n133#1:189,6\n126#1:176\n127#1:179\n130#1:195\n130#1:196\n130#1:199\n130#1:200\n126#1:177\n127#1:180\n125#1:183,3\n130#1:197\n130#1:201\n126#1:178\n127#1:181\n130#1:198\n125#1:182\n*E\n"})
public final class a {

    /* JADX INFO: renamed from: androidx.compose.ui.platform.accessibility.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CollectionInfo.android.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "d", "()Ljava/lang/Boolean;"}, k = 3, mv = {2, 1, 0})
    static final class C0262a extends Lambda implements Function0<Boolean> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final C0262a f35117b = new C0262a(0);

        C0262a() {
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

    /* JADX INFO: compiled from: CollectionInfo.android.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "d", "()Ljava/lang/Boolean;"}, k = 3, mv = {2, 1, 0})
    static final class b extends Lambda implements Function0<Boolean> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b f35118b = new b(0);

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

    private static final boolean a(List<z> list) {
        List list2;
        long jB;
        if (list.size() < 2) {
            return true;
        }
        if (list.size() <= 1) {
            list2 = EmptyList.f107855a;
        } else {
            ArrayList arrayList = new ArrayList();
            z zVar = list.get(0);
            int iL = CollectionsKt.L(list);
            int i10 = 0;
            while (i10 < iL) {
                i10++;
                z zVar2 = list.get(i10);
                z zVar3 = zVar2;
                z zVar4 = zVar;
                arrayList.add(g.d((((long) Float.floatToRawIntBits(Math.abs(Float.intBitsToFloat((int) (zVar4.m().o() >> 32)) - Float.intBitsToFloat((int) (zVar3.m().o() >> 32))))) << 32) | (((long) Float.floatToRawIntBits(Math.abs(Float.intBitsToFloat((int) (zVar4.m().o() & 4294967295L)) - Float.intBitsToFloat((int) (zVar3.m().o() & 4294967295L))))) & 4294967295L)));
                zVar = zVar2;
            }
            list2 = arrayList;
        }
        if (list2.size() == 1) {
            jB = ((g) CollectionsKt.G2(list2)).B();
        } else {
            if (list2.isEmpty()) {
                e.H("Empty collection can't be reduced.");
            }
            Object objG2 = CollectionsKt.G2(list2);
            int iL2 = CollectionsKt.L(list2);
            if (1 <= iL2) {
                int i11 = 1;
                while (true) {
                    objG2 = g.d(g.w(((g) objG2).B(), ((g) list2.get(i11)).B()));
                    if (i11 == iL2) {
                        break;
                    }
                    i11++;
                }
            }
            jB = ((g) objG2).B();
        }
        return Float.intBitsToFloat((int) (4294967295L & jB)) < Float.intBitsToFloat((int) (jB >> 32));
    }

    public static final boolean b(@l z zVar) {
        s sVarR = zVar.r();
        f0 f0Var = f0.f35911a;
        return (t.a(sVarR, f0Var.a()) == null && t.a(zVar.r(), f0Var.I()) == null) ? false : true;
    }

    private static final boolean c(d dVar) {
        return dVar.b() < 0 || dVar.a() < 0;
    }

    public static final void d(@l z zVar, @l b0 b0Var) {
        s sVarR = zVar.r();
        f0 f0Var = f0.f35911a;
        d dVar = (d) t.a(sVarR, f0Var.a());
        if (dVar != null) {
            b0Var.m1(f(dVar));
            return;
        }
        ArrayList arrayList = new ArrayList();
        if (t.a(zVar.r(), f0Var.I()) != null) {
            List<z> listB = zVar.B();
            int size = listB.size();
            for (int i10 = 0; i10 < size; i10++) {
                z zVar2 = listB.get(i10);
                if (zVar2.r().e(f0.f35911a.J())) {
                    arrayList.add(zVar2);
                }
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        boolean zA = a(arrayList);
        b0Var.m1(b0.f.h(zA ? 1 : arrayList.size(), zA ? arrayList.size() : 1, false, 0));
    }

    public static final void e(@l z zVar, @l b0 b0Var) {
        s sVarR = zVar.r();
        f0 f0Var = f0.f35911a;
        androidx.compose.ui.semantics.e eVar = (androidx.compose.ui.semantics.e) t.a(sVarR, f0Var.b());
        if (eVar != null) {
            b0Var.n1(g(eVar, zVar));
        }
        z zVarX = zVar.x();
        if (zVarX == null || t.a(zVarX.r(), f0Var.I()) == null) {
            return;
        }
        d dVar = (d) t.a(zVarX.r(), f0Var.a());
        if ((dVar == null || !c(dVar)) && zVar.r().e(f0Var.J())) {
            ArrayList arrayList = new ArrayList();
            List<z> listB = zVarX.B();
            int size = listB.size();
            int i10 = 0;
            for (int i11 = 0; i11 < size; i11++) {
                z zVar2 = listB.get(i11);
                if (zVar2.r().e(f0.f35911a.J())) {
                    arrayList.add(zVar2);
                    if (zVar2.u().M0() < zVar.u().M0()) {
                        i10++;
                    }
                }
            }
            if (arrayList.isEmpty()) {
                return;
            }
            boolean zA = a(arrayList);
            b0Var.n1(b0.g.j(zA ? 0 : i10, 1, zA ? i10 : 0, 1, false, ((Boolean) zVar.r().n(f0.f35911a.J(), C0262a.f35117b)).booleanValue()));
        }
    }

    private static final b0.f f(d dVar) {
        return b0.f.h(dVar.b(), dVar.a(), false, 0);
    }

    private static final b0.g g(androidx.compose.ui.semantics.e eVar, z zVar) {
        return b0.g.j(eVar.c(), eVar.d(), eVar.a(), eVar.b(), false, ((Boolean) zVar.r().n(f0.f35911a.J(), b.f35118b)).booleanValue());
    }
}