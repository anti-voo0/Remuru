package androidx.compose.ui.text;

import androidx.compose.ui.text.f;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: AnnotatedString.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0002\n\u0002\b\u0014\u001aG\u0010\u0007\u001a\u0012\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u0001\u0018\u00010\u00002\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\u0012\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00010\u0000H\u0002¢\u0006\u0004\b\u0007\u0010\b\u001a'\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00010\u0000*\u00020\t2\u0006\u0010\n\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a1\u0010\u0010\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0001\u0018\u00010\u0000*\u00020\t2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011\u001aK\u0010\u0015\u001a\u0012\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u0001\u0018\u00010\u0000*\u00020\t2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0016\b\u0002\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016\u001a#\u0010\u0017\u001a\u00020\t*\u00020\t2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0017\u0010\u0018\u001ah\u0010 \u001a\b\u0012\u0004\u0012\u00028\u00000\u0000\"\u0004\b\u0000\u0010\u0019*\u00020\t2\u0006\u0010\n\u001a\u00020\u00042>\b\u0004\u0010\u001f\u001a8\u0012\u0013\u0012\u00110\t¢\u0006\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\b(\u001d\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u00040\u0001¢\u0006\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\b(\u001e\u0012\u0004\u0012\u00028\u00000\u001aH\u0080\b¢\u0006\u0004\b \u0010!\u001a\u001b\u0010$\u001a\u00020\t*\u00020\t2\b\b\u0002\u0010#\u001a\u00020\"¢\u0006\u0004\b$\u0010%\u001a\u001b\u0010&\u001a\u00020\t*\u00020\t2\b\b\u0002\u0010#\u001a\u00020\"¢\u0006\u0004\b&\u0010%\u001a\u001b\u0010'\u001a\u00020\t*\u00020\t2\b\b\u0002\u0010#\u001a\u00020\"¢\u0006\u0004\b'\u0010%\u001a\u001b\u0010(\u001a\u00020\t*\u00020\t2\b\b\u0002\u0010#\u001a\u00020\"¢\u0006\u0004\b(\u0010%\u001a?\u0010.\u001a\u00028\u0000\"\b\b\u0000\u0010**\u00020)*\u00020+2\u0006\u0010,\u001a\u00020\u00022\u0017\u0010\u001f\u001a\u0013\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00028\u00000\u0012¢\u0006\u0002\b-H\u0086\b¢\u0006\u0004\b.\u0010/\u001aA\u00100\u001a\u00028\u0000\"\b\b\u0000\u0010**\u00020)*\u00020+2\u0006\u0010,\u001a\u00020\u00042\u0019\b\u0004\u0010\u001f\u001a\u0013\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00028\u00000\u0012¢\u0006\u0002\b-H\u0086\b¢\u0006\u0004\b0\u00101\u001aI\u00105\u001a\u00028\u0000\"\b\b\u0000\u0010**\u00020)*\u00020+2\u0006\u00103\u001a\u0002022\u0006\u00104\u001a\u0002022\u0019\b\u0004\u0010\u001f\u001a\u0013\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00028\u00000\u0012¢\u0006\u0002\b-H\u0086\b¢\u0006\u0004\b5\u00106\u001aA\u00109\u001a\u00028\u0000\"\b\b\u0000\u0010**\u00020)*\u00020+2\u0006\u00108\u001a\u0002072\u0019\b\u0004\u0010\u001f\u001a\u0013\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00028\u00000\u0012¢\u0006\u0002\b-H\u0086\b¢\u0006\u0004\b9\u0010:\u001aA\u0010=\u001a\u00028\u0000\"\b\b\u0000\u0010**\u00020)*\u00020+2\u0006\u0010<\u001a\u00020;2\u0019\b\u0004\u0010\u001f\u001a\u0013\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00028\u00000\u0012¢\u0006\u0002\b-H\u0087\b¢\u0006\u0004\b=\u0010>\u001a?\u0010A\u001a\u00028\u0000\"\b\b\u0000\u0010**\u00020)*\u00020+2\u0006\u0010@\u001a\u00020?2\u0017\u0010\u001f\u001a\u0013\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00028\u00000\u0012¢\u0006\u0002\b-H\u0086\b¢\u0006\u0004\bA\u0010B\u001aK\u0010D\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0001\u0018\u00010\u0000\"\u0004\b\u0000\u0010\u00192\u0016\u0010C\u001a\u0012\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0001\u0018\u00010\u00002\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\rH\u0002¢\u0006\u0004\bD\u0010E\u001a)\u0010H\u001a\u00020\t2\u0006\u0010F\u001a\u0002022\u0006\u0010G\u001a\u00020\u00022\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\bH\u0010I\u001a\u001d\u0010J\u001a\u00020\t2\u0006\u0010F\u001a\u0002022\u0006\u0010\u001e\u001a\u00020\u0004¢\u0006\u0004\bJ\u0010K\u001a)\u0010N\u001a\u00020\t2\u0017\u0010M\u001a\u0013\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020L0\u0012¢\u0006\u0002\b-H\u0086\b¢\u0006\u0004\bN\u0010O\u001a/\u0010T\u001a\u00020\u00132\u0006\u0010P\u001a\u00020\r2\u0006\u0010Q\u001a\u00020\r2\u0006\u0010R\u001a\u00020\r2\u0006\u0010S\u001a\u00020\rH\u0000¢\u0006\u0004\bT\u0010U\u001a/\u0010Z\u001a\u00020\u00132\u0006\u0010V\u001a\u00020\r2\u0006\u0010W\u001a\u00020\r2\u0006\u0010X\u001a\u00020\r2\u0006\u0010Y\u001a\u00020\rH\u0000¢\u0006\u0004\bZ\u0010U\u001a\u000f\u0010[\u001a\u00020\tH\u0000¢\u0006\u0004\b[\u0010\\\"\u0014\u0010_\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b]\u0010^¨\u0006`"}, d2 = {"", "Landroidx/compose/ui/text/f$e;", "Landroidx/compose/ui/text/z3;", "spanStyles", "Landroidx/compose/ui/text/u0;", "paragraphStyles", "Landroidx/compose/ui/text/f$a;", "p", "(Ljava/util/List;Ljava/util/List;)Ljava/util/List;", "Landroidx/compose/ui/text/f;", "defaultParagraphStyle", "B", "(Landroidx/compose/ui/text/f;Landroidx/compose/ui/text/u0;)Ljava/util/List;", "", "start", "end", "y", "(Landroidx/compose/ui/text/f;II)Ljava/util/List;", "Lkotlin/Function1;", "", "predicate", "w", "(Landroidx/compose/ui/text/f;IILkotlin/jvm/functions/Function1;)Ljava/util/List;", "C", "(Landroidx/compose/ui/text/f;II)Landroidx/compose/ui/text/f;", "T", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "annotatedString", "paragraphStyle", "block", "A", "(Landroidx/compose/ui/text/f;Landroidx/compose/ui/text/u0;Lkotlin/jvm/functions/Function2;)Ljava/util/List;", "La1/e;", "localeList", "H", "(Landroidx/compose/ui/text/f;La1/e;)Landroidx/compose/ui/text/f;", "E", "m", "r", "", "R", "Landroidx/compose/ui/text/f$b;", "style", "Lkotlin/ExtensionFunctionType;", "P", "(Landroidx/compose/ui/text/f$b;Landroidx/compose/ui/text/z3;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "O", "(Landroidx/compose/ui/text/f$b;Landroidx/compose/ui/text/u0;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "", "tag", "annotation", "M", "(Landroidx/compose/ui/text/f$b;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "Landroidx/compose/ui/text/x4;", "ttsAnnotation", "K", "(Landroidx/compose/ui/text/f$b;Landroidx/compose/ui/text/x4;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "Landroidx/compose/ui/text/y4;", "urlAnnotation", "L", "(Landroidx/compose/ui/text/f$b;Landroidx/compose/ui/text/y4;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "Landroidx/compose/ui/text/c0;", "link", "N", "(Landroidx/compose/ui/text/f$b;Landroidx/compose/ui/text/c0;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "ranges", "v", "(Ljava/util/List;II)Ljava/util/List;", "text", "spanStyle", "g", "(Ljava/lang/String;Landroidx/compose/ui/text/z3;Landroidx/compose/ui/text/u0;)Landroidx/compose/ui/text/f;", "f", "(Ljava/lang/String;Landroidx/compose/ui/text/u0;)Landroidx/compose/ui/text/f;", "", "builder", "l", "(Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/text/f;", "baseStart", "baseEnd", "targetStart", "targetEnd", "q", "(IIII)Z", "lStart", "lEnd", "rStart", "rEnd", "z", "u", "()Landroidx/compose/ui/text/f;", "a", "Landroidx/compose/ui/text/f;", "EmptyAnnotatedString", "ui-text"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAnnotatedString.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnnotatedString.kt\nandroidx/compose/ui/text/AnnotatedStringKt\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 MathHelpers.kt\nandroidx/compose/ui/util/MathHelpersKt\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/text/internal/InlineClassHelperKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1622:1\n35#2,5:1623\n35#2,5:1628\n35#2,5:1634\n251#2,2:1639\n35#2,3:1641\n39#2:1664\n253#2:1665\n231#2,2:1666\n35#2,5:1668\n233#2:1673\n251#2,2:1674\n35#2,5:1676\n253#2:1681\n151#2,2:1682\n35#2,5:1684\n153#2:1689\n251#2,2:1694\n35#2,5:1696\n253#2:1701\n1056#3:1633\n101#4,10:1644\n101#4,10:1654\n118#5,4:1690\n1#6:1702\n*S KotlinDebug\n*F\n+ 1 AnnotatedString.kt\nandroidx/compose/ui/text/AnnotatedStringKt\n*L\n1069#1:1623,5\n1070#1:1628,5\n1112#1:1634,5\n1222#1:1639,2\n1222#1:1641,3\n1222#1:1664\n1222#1:1665\n1248#1:1666,2\n1248#1:1668,5\n1248#1:1673\n1251#1:1674,2\n1251#1:1676,5\n1251#1:1681\n1284#1:1682,2\n1284#1:1684,5\n1284#1:1689\n1534#1:1694,2\n1534#1:1696,5\n1534#1:1701\n1105#1:1633\n1225#1:1644,10\n1226#1:1654,10\n1528#1:1690,4\n*E\n"})
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final f f36815a = new f("", null, 2, null);

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 AnnotatedString.kt\nandroidx/compose/ui/text/AnnotatedStringKt\n*L\n1#1,102:1\n1105#2:103\n*E\n"})
    public static final class a<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t10, T t11) {
            return ComparisonsKt.l(Integer.valueOf(((f.e) t10).i()), Integer.valueOf(((f.e) t11).i()));
        }
    }

    @qd.l
    public static final <T> List<T> A(@qd.l f fVar, @qd.l u0 u0Var, @qd.l Function2<? super f, ? super f.e<u0>, ? extends T> function2) {
        List<f.e<u0>> listB = B(fVar, u0Var);
        ArrayList arrayList = (ArrayList) listB;
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size = listB.size();
        for (int i10 = 0; i10 < size; i10++) {
            f.e eVar = (f.e) arrayList.get(i10);
            arrayList2.add(function2.invoke(C(fVar, eVar.i(), eVar.g()), eVar));
        }
        return arrayList2;
    }

    @qd.l
    public static final List<f.e<u0>> B(@qd.l f fVar, @qd.l u0 u0Var) {
        List listZ5;
        List<f.e<u0>> listH = fVar.h();
        if (listH == null || (listZ5 = CollectionsKt.z5(listH, new a())) == null) {
            listZ5 = EmptyList.f107855a;
        }
        ArrayList arrayList = new ArrayList();
        ArrayDeque arrayDeque = new ArrayDeque();
        int size = listZ5.size();
        int iG = 0;
        for (int i10 = 0; i10 < size; i10++) {
            f.e eVar = (f.e) listZ5.get(i10);
            f.e eVarF = f.e.f(eVar, u0Var.B((u0) eVar.h()), 0, 0, null, 14, null);
            while (iG < eVarF.i() && !arrayDeque.isEmpty()) {
                f.e eVar2 = (f.e) arrayDeque.last();
                if (eVarF.i() < eVar2.g()) {
                    arrayList.add(new f.e(eVar2.h(), iG, eVarF.i()));
                    iG = eVarF.i();
                } else {
                    arrayList.add(new f.e(eVar2.h(), iG, eVar2.g()));
                    iG = eVar2.g();
                    while (!arrayDeque.isEmpty() && iG == ((f.e) arrayDeque.last()).g()) {
                        arrayDeque.removeLast();
                    }
                }
            }
            if (iG < eVarF.i()) {
                arrayList.add(new f.e(u0Var, iG, eVarF.i()));
                iG = eVarF.i();
            }
            f.e eVar3 = (f.e) arrayDeque.w();
            if (eVar3 == null) {
                arrayDeque.addLast(new f.e(eVarF.h(), eVarF.i(), eVarF.g()));
            } else if (eVar3.i() == eVarF.i() && eVar3.g() == eVarF.g()) {
                arrayDeque.removeLast();
                arrayDeque.addLast(new f.e(((u0) eVar3.h()).B((u0) eVarF.h()), eVarF.i(), eVarF.g()));
            } else if (eVar3.i() == eVar3.g()) {
                arrayList.add(new f.e(eVar3.h(), eVar3.i(), eVar3.g()));
                arrayDeque.removeLast();
                arrayDeque.addLast(new f.e(eVarF.h(), eVarF.i(), eVarF.g()));
            } else {
                if (eVar3.g() < eVarF.g()) {
                    throw new IllegalArgumentException();
                }
                arrayDeque.addLast(new f.e(((u0) eVar3.h()).B((u0) eVarF.h()), eVarF.i(), eVarF.g()));
            }
        }
        while (iG <= fVar.m().length() && !arrayDeque.isEmpty()) {
            f.e eVar4 = (f.e) arrayDeque.last();
            arrayList.add(new f.e(eVar4.h(), iG, eVar4.g()));
            iG = eVar4.g();
            while (!arrayDeque.isEmpty() && iG == ((f.e) arrayDeque.last()).g()) {
                arrayDeque.removeLast();
            }
        }
        if (iG < fVar.m().length()) {
            arrayList.add(new f.e(u0Var, iG, fVar.m().length()));
        }
        if (arrayList.isEmpty()) {
            arrayList.add(new f.e(u0Var, 0, 0));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final f C(f fVar, int i10, int i11) {
        String strSubstring;
        if (i10 != i11) {
            strSubstring = fVar.m().substring(i10, i11);
            Intrinsics.o(strSubstring, "substring(...)");
        } else {
            strSubstring = "";
        }
        List listW = w(fVar, i10, i11, new j());
        if (listW == null) {
            listW = EmptyList.f107855a;
        }
        return new f(strSubstring, (List<? extends f.e<? extends f.a>>) listW);
    }

    private static final boolean D(f.a aVar) {
        return !(aVar instanceof u0);
    }

    @qd.l
    public static final f E(@qd.l f fVar, @qd.l final a1.e eVar) {
        return b0.c(fVar, new Function3() { // from class: androidx.compose.ui.text.k
            @Override // kotlin.jvm.functions.Function3
            public final Object r(Object obj, Object obj2, Object obj3) {
                return l.G(eVar, (String) obj, ((Integer) obj2).intValue(), ((Integer) obj3).intValue());
            }
        });
    }

    public static /* synthetic */ f F(f fVar, a1.e eVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            eVar = a1.e.f39c.a();
        }
        return E(fVar, eVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String G(a1.e eVar, String str, int i10, int i11) {
        String strSubstring = str.substring(i10, i11);
        Intrinsics.o(strSubstring, "substring(...)");
        return e4.f(strSubstring, eVar);
    }

    @qd.l
    public static final f H(@qd.l f fVar, @qd.l final a1.e eVar) {
        return b0.c(fVar, new Function3() { // from class: androidx.compose.ui.text.i
            @Override // kotlin.jvm.functions.Function3
            public final Object r(Object obj, Object obj2, Object obj3) {
                return l.J(eVar, (String) obj, ((Integer) obj2).intValue(), ((Integer) obj3).intValue());
            }
        });
    }

    public static /* synthetic */ f I(f fVar, a1.e eVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            eVar = a1.e.f39c.a();
        }
        return H(fVar, eVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String J(a1.e eVar, String str, int i10, int i11) {
        String strSubstring = str.substring(i10, i11);
        Intrinsics.o(strSubstring, "substring(...)");
        return e4.h(strSubstring, eVar);
    }

    @qd.l
    public static final <R> R K(@qd.l f.b bVar, @qd.l x4 x4Var, @qd.l Function1<? super f.b, ? extends R> function1) {
        int iA = bVar.A(x4Var);
        try {
            return function1.invoke(bVar);
        } finally {
            bVar.u(iA);
        }
    }

    @x
    @Deprecated(message = "Use LinkAnnotation API for links instead", replaceWith = @ReplaceWith(expression = "withLink(, block)", imports = {}))
    @qd.l
    public static final <R> R L(@qd.l f.b bVar, @qd.l y4 y4Var, @qd.l Function1<? super f.b, ? extends R> function1) {
        int iB = bVar.B(y4Var);
        try {
            return function1.invoke(bVar);
        } finally {
            bVar.u(iB);
        }
    }

    @qd.l
    public static final <R> R M(@qd.l f.b bVar, @qd.l String str, @qd.l String str2, @qd.l Function1<? super f.b, ? extends R> function1) {
        int iX = bVar.x(str, str2);
        try {
            return function1.invoke(bVar);
        } finally {
            bVar.u(iX);
        }
    }

    @qd.l
    public static final <R> R N(@qd.l f.b bVar, @qd.l c0 c0Var, @qd.l Function1<? super f.b, ? extends R> function1) {
        int iW = bVar.w(c0Var);
        try {
            return function1.invoke(bVar);
        } finally {
            bVar.u(iW);
        }
    }

    @qd.l
    public static final <R> R O(@qd.l f.b bVar, @qd.l u0 u0Var, @qd.l Function1<? super f.b, ? extends R> function1) {
        int iY = bVar.y(u0Var);
        try {
            return function1.invoke(bVar);
        } finally {
            bVar.u(iY);
        }
    }

    @qd.l
    public static final <R> R P(@qd.l f.b bVar, @qd.l z3 z3Var, @qd.l Function1<? super f.b, ? extends R> function1) {
        int iZ = bVar.z(z3Var);
        try {
            return function1.invoke(bVar);
        } finally {
            bVar.u(iZ);
        }
    }

    public static boolean e(f.a aVar) {
        return !(aVar instanceof u0);
    }

    @qd.l
    public static final f f(@qd.l String str, @qd.l u0 u0Var) {
        return new f(str, EmptyList.f107855a, CollectionsKt.l(new f.e(u0Var, 0, str.length())));
    }

    @qd.l
    public static final f g(@qd.l String str, @qd.l z3 z3Var, @qd.m u0 u0Var) {
        return new f((List<? extends f.e<? extends f.a>>) p(CollectionsKt.l(new f.e(z3Var, 0, str.length())), u0Var == null ? EmptyList.f107855a : CollectionsKt.l(new f.e(u0Var, 0, str.length()))), str);
    }

    public static /* synthetic */ f h(String str, z3 z3Var, u0 u0Var, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            u0Var = null;
        }
        return g(str, z3Var, u0Var);
    }

    @qd.l
    public static final f l(@qd.l Function1<? super f.b, Unit> function1) {
        f.b bVar = new f.b(0, 1, null);
        function1.invoke(bVar);
        return bVar.C();
    }

    @qd.l
    public static final f m(@qd.l f fVar, @qd.l final a1.e eVar) {
        return b0.c(fVar, new Function3() { // from class: androidx.compose.ui.text.h
            @Override // kotlin.jvm.functions.Function3
            public final Object r(Object obj, Object obj2, Object obj3) {
                return l.o(eVar, (String) obj, ((Integer) obj2).intValue(), ((Integer) obj3).intValue());
            }
        });
    }

    public static /* synthetic */ f n(f fVar, a1.e eVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            eVar = a1.e.f39c.a();
        }
        return m(fVar, eVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String o(a1.e eVar, String str, int i10, int i11) {
        if (i10 == 0) {
            String strSubstring = str.substring(i10, i11);
            Intrinsics.o(strSubstring, "substring(...)");
            return e4.b(strSubstring, eVar);
        }
        String strSubstring2 = str.substring(i10, i11);
        Intrinsics.o(strSubstring2, "substring(...)");
        return strSubstring2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<f.e<? extends f.a>> p(List<f.e<z3>> list, List<f.e<u0>> list2) {
        if (list.isEmpty() && list2.isEmpty()) {
            return null;
        }
        if (list2.isEmpty()) {
            return list;
        }
        if (list.isEmpty()) {
            return list2;
        }
        ArrayList arrayList = new ArrayList(list2.size() + list.size());
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            arrayList.add(list.get(i10));
        }
        int size2 = list2.size();
        for (int i11 = 0; i11 < size2; i11++) {
            arrayList.add(list2.get(i11));
        }
        return arrayList;
    }

    public static final boolean q(int i10, int i11, int i12, int i13) {
        if (i10 <= i12 && i13 <= i11) {
            if (i11 == i13) {
                if ((i12 == i13) == (i10 == i11)) {
                }
            }
            return true;
        }
        return false;
    }

    @qd.l
    public static final f r(@qd.l f fVar, @qd.l final a1.e eVar) {
        return b0.c(fVar, new Function3() { // from class: androidx.compose.ui.text.g
            @Override // kotlin.jvm.functions.Function3
            public final Object r(Object obj, Object obj2, Object obj3) {
                return l.t(eVar, (String) obj, ((Integer) obj2).intValue(), ((Integer) obj3).intValue());
            }
        });
    }

    public static /* synthetic */ f s(f fVar, a1.e eVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            eVar = a1.e.f39c.a();
        }
        return r(fVar, eVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String t(a1.e eVar, String str, int i10, int i11) {
        if (i10 == 0) {
            String strSubstring = str.substring(i10, i11);
            Intrinsics.o(strSubstring, "substring(...)");
            return e4.d(strSubstring, eVar);
        }
        String strSubstring2 = str.substring(i10, i11);
        Intrinsics.o(strSubstring2, "substring(...)");
        return strSubstring2;
    }

    @qd.l
    public static final f u() {
        return f36815a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <T> List<f.e<T>> v(List<? extends f.e<? extends T>> list, int i10, int i11) {
        if (!(i10 <= i11)) {
            z0.a.e("start (" + i10 + ") should be less than or equal to end (" + i11 + ')');
        }
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i12 = 0; i12 < size; i12++) {
            f.e<? extends T> eVar = list.get(i12);
            if (z(i10, i11, eVar.i(), eVar.g())) {
                arrayList.add(new f.e(eVar.h(), Math.max(i10, eVar.i()) - i10, Math.min(i11, eVar.g()) - i10, eVar.j()));
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return arrayList;
    }

    private static final List<f.e<? extends f.a>> w(f fVar, int i10, int i11, Function1<? super f.a, Boolean> function1) {
        List<f.e<? extends f.a>> listD;
        if (i10 == i11 || (listD = fVar.d()) == null) {
            return null;
        }
        if (i10 != 0 || i11 < fVar.m().length()) {
            ArrayList arrayList = new ArrayList(listD.size());
            int size = listD.size();
            for (int i12 = 0; i12 < size; i12++) {
                f.e<? extends f.a> eVar = listD.get(i12);
                if ((function1 != null ? function1.invoke(eVar.h()).booleanValue() : true) && z(i10, i11, eVar.i(), eVar.g())) {
                    arrayList.add(new f.e(eVar.h(), RangesKt.I(eVar.i(), i10, i11) - i10, RangesKt.I(eVar.g(), i10, i11) - i10, eVar.j()));
                }
            }
            return arrayList;
        }
        if (function1 == null) {
            return listD;
        }
        ArrayList arrayList2 = new ArrayList(listD.size());
        int size2 = listD.size();
        for (int i13 = 0; i13 < size2; i13++) {
            f.e<? extends f.a> eVar2 = listD.get(i13);
            if (function1.invoke(eVar2.h()).booleanValue()) {
                arrayList2.add(eVar2);
            }
        }
        return arrayList2;
    }

    static /* synthetic */ List x(f fVar, int i10, int i11, Function1 function1, int i12, Object obj) {
        if ((i12 & 4) != 0) {
            function1 = null;
        }
        return w(fVar, i10, i11, function1);
    }

    private static final List<f.e<u0>> y(f fVar, int i10, int i11) {
        List<f.e<u0>> listH;
        if (i10 == i11 || (listH = fVar.h()) == null) {
            return null;
        }
        if (i10 == 0 && i11 >= fVar.m().length()) {
            return listH;
        }
        ArrayList arrayList = new ArrayList(listH.size());
        int size = listH.size();
        for (int i12 = 0; i12 < size; i12++) {
            f.e<u0> eVar = listH.get(i12);
            if (z(i10, i11, eVar.i(), eVar.g())) {
                u0 u0VarH = eVar.h();
                int i13 = eVar.i();
                if (i13 < i10) {
                    i13 = i10;
                }
                if (i13 > i11) {
                    i13 = i11;
                }
                int i14 = i13 - i10;
                int iG = eVar.g();
                if (iG < i10) {
                    iG = i10;
                }
                if (iG > i11) {
                    iG = i11;
                }
                arrayList.add(new f.e(u0VarH, i14, iG - i10));
            }
        }
        return arrayList;
    }

    public static final boolean z(int i10, int i11, int i12, int i13) {
        return ((i10 < i13) & (i12 < i11)) | (((i10 == i11) | (i12 == i13)) & (i10 == i12));
    }
}