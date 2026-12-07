package kotlin.text;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.internal.IntrinsicConstEvaluation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.SequencesKt;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: Indent.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0006\u001a\u001d\u0010\u0002\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0002\u0010\u0003\u001a%\u0010\u0005\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00002\b\b\u0002\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0013\u0010\u0007\u001a\u00020\u0000*\u00020\u0000H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a\u001b\u0010\t\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u0000¢\u0006\u0004\b\t\u0010\u0003\u001a\u001b\u0010\u000b\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\n\u001a\u00020\u0000¢\u0006\u0004\b\u000b\u0010\u0003\u001a\u0013\u0010\r\u001a\u00020\f*\u00020\u0000H\u0002¢\u0006\u0004\b\r\u0010\u000e\u001a#\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00000\u000f2\u0006\u0010\n\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0010\u0010\u0011\u001aL\u0010\u0016\u001a\u00020\u0000*\b\u0012\u0004\u0012\u00020\u00000\u00122\u0006\u0010\u0013\u001a\u00020\f2\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00000\u000f2\u0014\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0006\u0012\u0004\u0018\u00010\u00000\u000fH\u0082\b¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"", "marginPrefix", "w", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "newIndent", "t", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "v", "(Ljava/lang/String;)Ljava/lang/String;", "r", "indent", "n", "", "m", "(Ljava/lang/String;)I", "Lkotlin/Function1;", "j", "(Ljava/lang/String;)Lkotlin/jvm/functions/Function1;", "", "resultSizeEstimate", "indentAddFunction", "indentCutFunction", "q", "(Ljava/util/List;ILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Ljava/lang/String;", "kotlin-stdlib"}, k = 5, mv = {2, 2, 0}, xi = 49, xs = "kotlin/text/StringsKt")
@SourceDebugExtension({"SMAP\nIndent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Indent.kt\nkotlin/text/StringsKt__IndentKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n*L\n1#1,129:1\n119#1,2:131\n121#1,4:146\n126#1,2:159\n119#1,2:168\n121#1,4:183\n126#1,2:190\n1#2:130\n1#2:156\n1#2:187\n1#2:211\n1583#3,11:133\n1878#3,2:144\n1880#3:157\n1594#3:158\n774#3:161\n865#3,2:162\n1563#3:164\n1634#3,3:165\n1583#3,11:170\n1878#3,2:181\n1880#3:188\n1594#3:189\n1583#3,11:198\n1878#3,2:209\n1880#3:212\n1594#3:213\n158#4,6:150\n158#4,6:192\n*S KotlinDebug\n*F\n+ 1 Indent.kt\nkotlin/text/StringsKt__IndentKt\n*L\n42#1:131,2\n42#1:146,4\n42#1:159,2\n83#1:168,2\n83#1:183,4\n83#1:190,2\n42#1:156\n83#1:187\n120#1:211\n42#1:133,11\n42#1:144,2\n42#1:157\n42#1:158\n79#1:161\n79#1:162,2\n80#1:164\n80#1:165,3\n83#1:170,11\n83#1:181,2\n83#1:188\n83#1:189\n120#1:198,11\n120#1:209,2\n120#1:212\n120#1:213\n43#1:150,6\n107#1:192,6\n*E\n"})
public class l extends h {
    public static String g(String line) {
        Intrinsics.p(line, "line");
        return line;
    }

    private static final Function1<String, String> j(final String str) {
        return str.length() == 0 ? new j() : new Function1() { // from class: kotlin.text.k
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return l.l(str, (String) obj);
            }
        };
    }

    private static final String k(String line) {
        Intrinsics.p(line, "line");
        return line;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String l(String str, String line) {
        Intrinsics.p(line, "line");
        return str + line;
    }

    private static final int m(String str) {
        int length = str.length();
        int i10 = 0;
        while (true) {
            if (i10 >= length) {
                i10 = -1;
                break;
            }
            if (!b.r(str.charAt(i10))) {
                break;
            }
            i10++;
        }
        return i10 == -1 ? str.length() : i10;
    }

    @qd.l
    public static final String n(@qd.l String str, @qd.l final String indent) {
        Intrinsics.p(str, "<this>");
        Intrinsics.p(indent, "indent");
        return SequencesKt.H1(SequencesKt.N1(StringsKt__StringsKt.d4(str), new Function1() { // from class: kotlin.text.i
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return l.p(indent, (String) obj);
            }
        }), "\n", null, null, 0, null, null, 62, null);
    }

    public static /* synthetic */ String o(String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str2 = "    ";
        }
        return n(str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String p(String str, String it) {
        Intrinsics.p(it, "it");
        return StringsKt__StringsKt.O3(it) ? it.length() < str.length() ? str : it : androidx.camera.core.k.a(str, it);
    }

    private static final String q(List<String> list, int i10, Function1<? super String, String> function1, Function1<? super String, String> function12) {
        String strInvoke;
        int iL = CollectionsKt.L(list);
        ArrayList arrayList = new ArrayList();
        int i11 = 0;
        for (Object obj : list) {
            int i12 = i11 + 1;
            String strInvoke2 = null;
            if (i11 < 0) {
                CollectionsKt.b0();
                throw null;
            }
            String str = (String) obj;
            if (((i11 != 0 && i11 != iL) || !StringsKt__StringsKt.O3(str)) && ((strInvoke = function12.invoke(str)) == null || (strInvoke2 = function1.invoke(strInvoke)) == null)) {
                strInvoke2 = str;
            }
            if (strInvoke2 != null) {
                arrayList.add(strInvoke2);
            }
            i11 = i12;
        }
        StringBuilder sb2 = new StringBuilder(i10);
        CollectionsKt.p3(arrayList, sb2, "\n", null, null, 0, null, null, org.objectweb.asm.w.f117690k2, null);
        return sb2.toString();
    }

    @qd.l
    public static final String r(@qd.l String str, @qd.l String newIndent) {
        Intrinsics.p(str, "<this>");
        Intrinsics.p(newIndent, "newIndent");
        List<String> listE4 = StringsKt__StringsKt.e4(str);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listE4) {
            if (!StringsKt__StringsKt.O3((String) obj)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.d0(arrayList, 10));
        int size = arrayList.size();
        int i10 = 0;
        int i11 = 0;
        while (i11 < size) {
            Object obj2 = arrayList.get(i11);
            i11++;
            arrayList2.add(Integer.valueOf(m((String) obj2)));
        }
        Integer num = (Integer) CollectionsKt.m4(arrayList2);
        int iIntValue = num != null ? num.intValue() : 0;
        int iA = androidx.datastore.preferences.protobuf.n.a(listE4, newIndent.length(), str.length());
        Function1<String, String> function1J = j(newIndent);
        int iL = CollectionsKt.L(listE4);
        ArrayList arrayList3 = new ArrayList();
        for (Object obj3 : listE4) {
            int i12 = i10 + 1;
            String strInvoke = null;
            if (i10 < 0) {
                CollectionsKt.b0();
                throw null;
            }
            String str2 = (String) obj3;
            if (((i10 != 0 && i10 != iL) || !StringsKt__StringsKt.O3(str2)) && (strInvoke = function1J.invoke(StringsKt___StringsKt.d7(str2, iIntValue))) == null) {
                strInvoke = str2;
            }
            if (strInvoke != null) {
                arrayList3.add(strInvoke);
            }
            i10 = i12;
        }
        StringBuilder sb2 = new StringBuilder(iA);
        CollectionsKt.p3(arrayList3, sb2, "\n", null, null, 0, null, null, org.objectweb.asm.w.f117690k2, null);
        return sb2.toString();
    }

    public static /* synthetic */ String s(String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str2 = "";
        }
        return r(str, str2);
    }

    @qd.l
    public static final String t(@qd.l String str, @qd.l String newIndent, @qd.l String marginPrefix) {
        String str2;
        Intrinsics.p(str, "<this>");
        Intrinsics.p(newIndent, "newIndent");
        Intrinsics.p(marginPrefix, "marginPrefix");
        if (StringsKt__StringsKt.O3(marginPrefix)) {
            throw new IllegalArgumentException("marginPrefix must be non-blank string.");
        }
        List<String> listE4 = StringsKt__StringsKt.e4(str);
        int iA = androidx.datastore.preferences.protobuf.n.a(listE4, newIndent.length(), str.length());
        Function1<String, String> function1J = j(newIndent);
        int iL = CollectionsKt.L(listE4);
        ArrayList arrayList = new ArrayList();
        int i10 = 0;
        for (Object obj : listE4) {
            int i11 = i10 + 1;
            String strSubstring = null;
            if (i10 < 0) {
                CollectionsKt.b0();
                throw null;
            }
            String str3 = (String) obj;
            if ((i10 != 0 && i10 != iL) || !StringsKt__StringsKt.O3(str3)) {
                int length = str3.length();
                int i12 = 0;
                while (true) {
                    if (i12 >= length) {
                        i12 = -1;
                        break;
                    }
                    if (!b.r(str3.charAt(i12))) {
                        break;
                    }
                    i12++;
                }
                if (i12 == -1) {
                    str2 = str3;
                } else {
                    int i13 = i12;
                    str2 = str3;
                    if (s.I2(str2, marginPrefix, i13, false, 4, null)) {
                        strSubstring = str2.substring(marginPrefix.length() + i13);
                        Intrinsics.o(strSubstring, "substring(...)");
                    }
                }
                if (strSubstring == null || (strSubstring = function1J.invoke(strSubstring)) == null) {
                    strSubstring = str2;
                }
            }
            if (strSubstring != null) {
                arrayList.add(strSubstring);
            }
            i10 = i11;
        }
        StringBuilder sb2 = new StringBuilder(iA);
        CollectionsKt.p3(arrayList, sb2, "\n", null, null, 0, null, null, org.objectweb.asm.w.f117690k2, null);
        return sb2.toString();
    }

    public static /* synthetic */ String u(String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str2 = "";
        }
        if ((i10 & 2) != 0) {
            str3 = "|";
        }
        return t(str, str2, str3);
    }

    @qd.l
    @IntrinsicConstEvaluation
    public static String v(@qd.l String str) {
        Intrinsics.p(str, "<this>");
        return r(str, "");
    }

    @qd.l
    @IntrinsicConstEvaluation
    public static final String w(@qd.l String str, @qd.l String marginPrefix) {
        Intrinsics.p(str, "<this>");
        Intrinsics.p(marginPrefix, "marginPrefix");
        return t(str, "", marginPrefix);
    }

    public static /* synthetic */ String x(String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str2 = "|";
        }
        return w(str, str2);
    }
}