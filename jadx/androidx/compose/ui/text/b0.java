package androidx.compose.ui.text;

import androidx.compose.ui.text.f;
import java.util.ArrayList;
import java.util.List;
import java.util.SortedSet;
import java.util.TreeSet;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: JvmAnnotatedString.jvmAndAndroid.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a3\u0010\u0005\u001a\u00020\u0000*\u00020\u00002\u001e\u0010\u0004\u001a\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00020\u0001H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a1\u0010\r\u001a\u00020\f2\u0012\u0010\t\u001a\u000e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b\u0018\u00010\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\nH\u0002¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Landroidx/compose/ui/text/f;", "Lkotlin/Function3;", "", "", "transform", "c", "(Landroidx/compose/ui/text/f;Lkotlin/jvm/functions/Function3;)Landroidx/compose/ui/text/f;", "", "Landroidx/compose/ui/text/f$e;", "ranges", "Ljava/util/SortedSet;", "target", "", "b", "(Ljava/util/List;Ljava/util/SortedSet;)V", "ui-text"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nJvmAnnotatedString.jvmAndAndroid.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JvmAnnotatedString.jvmAndAndroid.kt\nandroidx/compose/ui/text/JvmAnnotatedString_jvmAndAndroidKt\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,65:1\n151#2,2:66\n35#2,5:68\n153#2:73\n270#2,2:74\n35#2,5:76\n272#2:81\n*S KotlinDebug\n*F\n+ 1 JvmAnnotatedString.jvmAndAndroid.kt\nandroidx/compose/ui/text/JvmAnnotatedString_jvmAndAndroidKt\n*L\n46#1:66,2\n46#1:68,5\n46#1:73\n58#1:74,2\n58#1:76,5\n58#1:81\n*E\n"})
public final class b0 {
    private static final void b(List<? extends f.e<?>> list, SortedSet<Integer> sortedSet) {
        if (list != null) {
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                f.e<?> eVar = list.get(i10);
                sortedSet.add(Integer.valueOf(eVar.i()));
                sortedSet.add(Integer.valueOf(eVar.g()));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @qd.l
    public static final f c(@qd.l final f fVar, @qd.l final Function3<? super String, ? super Integer, ? super Integer, String> function3) {
        ArrayList arrayList;
        TreeSet treeSetH = SetsKt.h(0, Integer.valueOf(fVar.m().length()));
        b(fVar.d(), treeSetH);
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.f108336a = "";
        final androidx.collection.x1 x1VarJ = androidx.collection.i0.j();
        x1VarJ.k0(0, 0);
        CollectionsKt.l6(treeSetH, 2, 0, false, new Function1() { // from class: androidx.compose.ui.text.a0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return b0.d(objectRef, function3, fVar, x1VarJ, (List) obj);
            }
        }, 6, null);
        List<f.e<? extends f.a>> listD = fVar.d();
        if (listD != null) {
            arrayList = new ArrayList(listD.size());
            int size = listD.size();
            for (int i10 = 0; i10 < size; i10++) {
                f.e<? extends f.a> eVar = listD.get(i10);
                arrayList.add(new f.e(eVar.h(), x1VarJ.n(eVar.i()), x1VarJ.n(eVar.g())));
            }
        } else {
            arrayList = null;
        }
        return new f(arrayList, (String) objectRef.f108336a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v3, types: [T, java.lang.String] */
    public static final Unit d(Ref.ObjectRef objectRef, Function3 function3, f fVar, androidx.collection.x1 x1Var, List list) {
        int iIntValue = ((Number) list.get(0)).intValue();
        int iIntValue2 = ((Number) list.get(1)).intValue();
        ?? r42 = ((String) objectRef.f108336a) + ((String) function3.r(fVar.m(), Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2)));
        objectRef.f108336a = r42;
        x1Var.k0(iIntValue2, r42.length());
        return Unit.f107790a;
    }
}