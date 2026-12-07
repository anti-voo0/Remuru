package androidx.room.util;

import androidx.compose.foundation.layout.c5;
import androidx.compose.foundation.text.modifiers.k0;
import androidx.room.util.w;
import java.util.Collection;
import java.util.Comparator;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: TableInfo.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u001e\n\u0002\b\u0006\u001a\u001d\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0013\u0010\u0007\u001a\u00020\u0006*\u00020\u0000H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a\u0013\u0010\n\u001a\u00020\t*\u00020\u0000H\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a\u001d\u0010\r\u001a\u00020\u0003*\u00020\f2\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a!\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\t2\b\u0010\u0002\u001a\u0004\u0018\u00010\tH\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0017\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0013\u0010\u0014\u001a\u00020\u0006*\u00020\fH\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0013\u0010\u0016\u001a\u00020\t*\u00020\fH\u0000¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u001d\u0010\u0019\u001a\u00020\u0003*\u00020\u00182\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0000¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u0013\u0010\u001b\u001a\u00020\u0006*\u00020\u0018H\u0000¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u0013\u0010\u001d\u001a\u00020\t*\u00020\u0018H\u0000¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u001d\u0010 \u001a\u00020\u0003*\u00020\u001f2\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0000¢\u0006\u0004\b \u0010!\u001a\u0013\u0010\"\u001a\u00020\u0006*\u00020\u001fH\u0000¢\u0006\u0004\b\"\u0010#\u001a\u0013\u0010$\u001a\u00020\t*\u00020\u001fH\u0000¢\u0006\u0004\b$\u0010%\u001a\u001b\u0010(\u001a\u00020\t2\n\u0010'\u001a\u0006\u0012\u0002\b\u00030&H\u0000¢\u0006\u0004\b(\u0010)\u001a\u0017\u0010*\u001a\u00020\t*\u0006\u0012\u0002\b\u00030&H\u0002¢\u0006\u0004\b*\u0010)\u001a\u0017\u0010+\u001a\u00020\t*\u0006\u0012\u0002\b\u00030&H\u0002¢\u0006\u0004\b+\u0010)¨\u0006,"}, d2 = {"Landroidx/room/util/w;", "", "other", "", "f", "(Landroidx/room/util/w;Ljava/lang/Object;)Z", "", "k", "(Landroidx/room/util/w;)I", "", "q", "(Landroidx/room/util/w;)Ljava/lang/String;", "Landroidx/room/util/w$a;", "c", "(Landroidx/room/util/w$a;Ljava/lang/Object;)Z", "current", "b", "(Ljava/lang/String;Ljava/lang/String;)Z", "a", "(Ljava/lang/String;)Z", "h", "(Landroidx/room/util/w$a;)I", "n", "(Landroidx/room/util/w$a;)Ljava/lang/String;", "Landroidx/room/util/w$d;", "d", "(Landroidx/room/util/w$d;Ljava/lang/Object;)Z", "i", "(Landroidx/room/util/w$d;)I", "o", "(Landroidx/room/util/w$d;)Ljava/lang/String;", "Landroidx/room/util/w$e;", "e", "(Landroidx/room/util/w$e;Ljava/lang/Object;)Z", "j", "(Landroidx/room/util/w$e;)I", "p", "(Landroidx/room/util/w$e;)Ljava/lang/String;", "", "collection", "g", "(Ljava/util/Collection;)Ljava/lang/String;", "m", "l", "room-runtime"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTableInfo.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TableInfo.kt\nandroidx/room/util/TableInfoKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n*L\n1#1,395:1\n1056#2:396\n1056#2:397\n1188#3,3:398\n*S KotlinDebug\n*F\n+ 1 TableInfo.kt\nandroidx/room/util/TableInfoKt\n*L\n192#1:396\n194#1:397\n261#1:398,3\n*E\n"})
public final class x {

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 TableInfo.kt\nandroidx/room/util/TableInfoKt\n*L\n1#1,102:1\n192#2:103\n*E\n"})
    public static final class a<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t10, T t11) {
            return ComparisonsKt.l(((w.a) t10).f62946a, ((w.a) t11).f62946a);
        }
    }

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 TableInfo.kt\nandroidx/room/util/TableInfoKt\n*L\n1#1,102:1\n194#2:103\n*E\n"})
    public static final class b<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t10, T t11) {
            return ComparisonsKt.l(((w.e) t10).f62960a, ((w.e) t11).f62960a);
        }
    }

    private static final boolean a(String str) {
        if (str.length() == 0) {
            return false;
        }
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        while (i10 < str.length()) {
            char cCharAt = str.charAt(i10);
            int i13 = i12 + 1;
            if (i12 == 0 && cCharAt != '(') {
                return false;
            }
            if (cCharAt == '(') {
                i11++;
            } else if (cCharAt == ')' && i11 - 1 == 0 && i12 != str.length() - 1) {
                return false;
            }
            i10++;
            i12 = i13;
        }
        return i11 == 0;
    }

    public static final boolean b(@qd.l String current, @qd.m String str) {
        Intrinsics.p(current, "current");
        if (current.equals(str)) {
            return true;
        }
        if (!a(current)) {
            return false;
        }
        String strSubstring = current.substring(1, current.length() - 1);
        Intrinsics.o(strSubstring, "substring(...)");
        return Intrinsics.g(StringsKt.b6(strSubstring).toString(), str);
    }

    public static final boolean c(@qd.l w.a aVar, @qd.m Object obj) {
        Intrinsics.p(aVar, "<this>");
        if (aVar == obj) {
            return true;
        }
        if (!(obj instanceof w.a)) {
            return false;
        }
        w.a aVar2 = (w.a) obj;
        if (aVar.c() != aVar2.c() || !Intrinsics.g(aVar.f62946a, aVar2.f62946a) || aVar.f62948c != aVar2.f62948c) {
            return false;
        }
        String str = aVar.f62950e;
        String str2 = aVar2.f62950e;
        if (aVar.f62951f == 1 && aVar2.f62951f == 2 && str != null && !b(str, str2)) {
            return false;
        }
        if (aVar.f62951f == 2 && aVar2.f62951f == 1 && str2 != null && !b(str2, str)) {
            return false;
        }
        int i10 = aVar.f62951f;
        return (i10 == 0 || i10 != aVar2.f62951f || (str == null ? str2 == null : b(str, str2))) && aVar.f62952g == aVar2.f62952g;
    }

    public static final boolean d(@qd.l w.d dVar, @qd.m Object obj) {
        Intrinsics.p(dVar, "<this>");
        if (dVar == obj) {
            return true;
        }
        if (!(obj instanceof w.d)) {
            return false;
        }
        w.d dVar2 = (w.d) obj;
        if (Intrinsics.g(dVar.f62953a, dVar2.f62953a) && Intrinsics.g(dVar.f62954b, dVar2.f62954b) && Intrinsics.g(dVar.f62955c, dVar2.f62955c) && Intrinsics.g(dVar.f62956d, dVar2.f62956d)) {
            return Intrinsics.g(dVar.f62957e, dVar2.f62957e);
        }
        return false;
    }

    public static final boolean e(@qd.l w.e eVar, @qd.m Object obj) {
        Intrinsics.p(eVar, "<this>");
        if (eVar == obj) {
            return true;
        }
        if (!(obj instanceof w.e)) {
            return false;
        }
        w.e eVar2 = (w.e) obj;
        if (eVar.f62961b == eVar2.f62961b && Intrinsics.g(eVar.f62962c, eVar2.f62962c) && Intrinsics.g(eVar.f62963d, eVar2.f62963d)) {
            return StringsKt.J2(eVar.f62960a, "index_", false, 2, null) ? StringsKt.J2(eVar2.f62960a, "index_", false, 2, null) : Intrinsics.g(eVar.f62960a, eVar2.f62960a);
        }
        return false;
    }

    public static final boolean f(@qd.l w wVar, @qd.m Object obj) {
        Set<w.e> set;
        Intrinsics.p(wVar, "<this>");
        if (wVar == obj) {
            return true;
        }
        if (!(obj instanceof w)) {
            return false;
        }
        w wVar2 = (w) obj;
        if (!Intrinsics.g(wVar.f62941a, wVar2.f62941a) || !Intrinsics.g(wVar.f62942b, wVar2.f62942b) || !Intrinsics.g(wVar.f62943c, wVar2.f62943c)) {
            return false;
        }
        Set<w.e> set2 = wVar.f62944d;
        if (set2 == null || (set = wVar2.f62944d) == null) {
            return true;
        }
        return Intrinsics.g(set2, set);
    }

    @qd.l
    public static final String g(@qd.l Collection<?> collection) {
        Intrinsics.p(collection, "collection");
        return !collection.isEmpty() ? android.support.v4.media.c.a(new StringBuilder(), StringsKt.o(CollectionsKt.r3(collection, ",\n", "\n", "\n", 0, null, null, 56, null), null, 1, null), "},") : " }";
    }

    public static final int h(@qd.l w.a aVar) {
        Intrinsics.p(aVar, "<this>");
        return (((((aVar.f62946a.hashCode() * 31) + aVar.f62952g) * 31) + (aVar.f62948c ? 1231 : 1237)) * 31) + aVar.f62949d;
    }

    public static final int i(@qd.l w.d dVar) {
        Intrinsics.p(dVar, "<this>");
        return dVar.f62957e.hashCode() + c5.a(dVar.f62956d, k0.a(dVar.f62955c, k0.a(dVar.f62954b, dVar.f62953a.hashCode() * 31, 31), 31), 31);
    }

    public static final int j(@qd.l w.e eVar) {
        Intrinsics.p(eVar, "<this>");
        return eVar.f62963d.hashCode() + c5.a(eVar.f62962c, (((StringsKt.J2(eVar.f62960a, "index_", false, 2, null) ? -1184239155 : eVar.f62960a.hashCode()) * 31) + (eVar.f62961b ? 1 : 0)) * 31, 31);
    }

    public static final int k(@qd.l w wVar) {
        Intrinsics.p(wVar, "<this>");
        return wVar.f62943c.hashCode() + ((wVar.f62942b.hashCode() + (wVar.f62941a.hashCode() * 31)) * 31);
    }

    private static final String l(Collection<?> collection) {
        return StringsKt.o(CollectionsKt.r3(collection, ",", null, null, 0, null, null, 62, null), null, 1, null) + StringsKt.o(" }", null, 1, null);
    }

    private static final String m(Collection<?> collection) {
        return StringsKt.o(CollectionsKt.r3(collection, ",", null, null, 0, null, null, 62, null), null, 1, null) + StringsKt.o("},", null, 1, null);
    }

    @qd.l
    public static final String n(@qd.l w.a aVar) {
        Intrinsics.p(aVar, "<this>");
        StringBuilder sb2 = new StringBuilder("\n            |Column {\n            |   name = '");
        sb2.append(aVar.f62946a);
        sb2.append("',\n            |   type = '");
        sb2.append(aVar.f62947b);
        sb2.append("',\n            |   affinity = '");
        sb2.append(aVar.f62952g);
        sb2.append("',\n            |   notNull = '");
        sb2.append(aVar.f62948c);
        sb2.append("',\n            |   primaryKeyPosition = '");
        sb2.append(aVar.f62949d);
        sb2.append("',\n            |   defaultValue = '");
        String str = aVar.f62950e;
        if (str == null) {
            str = "undefined";
        }
        return StringsKt.o(StringsKt.x(android.support.v4.media.c.a(sb2, str, "'\n            |}\n        "), null, 1, null), null, 1, null);
    }

    @qd.l
    public static final String o(@qd.l w.d dVar) {
        Intrinsics.p(dVar, "<this>");
        StringBuilder sb2 = new StringBuilder("\n            |ForeignKey {\n            |   referenceTable = '");
        sb2.append(dVar.f62953a);
        sb2.append("',\n            |   onDelete = '");
        sb2.append(dVar.f62954b);
        sb2.append("',\n            |   onUpdate = '");
        sb2.append(dVar.f62955c);
        sb2.append("',\n            |   columnNames = {");
        sb2.append(m(CollectionsKt.v5(dVar.f62956d)));
        sb2.append("\n            |   referenceColumnNames = {");
        return StringsKt.o(StringsKt.x(android.support.v4.media.c.a(sb2, l(CollectionsKt.v5(dVar.f62957e)), "\n            |}\n        "), null, 1, null), null, 1, null);
    }

    @qd.l
    public static final String p(@qd.l w.e eVar) {
        Intrinsics.p(eVar, "<this>");
        StringBuilder sb2 = new StringBuilder("\n            |Index {\n            |   name = '");
        sb2.append(eVar.f62960a);
        sb2.append("',\n            |   unique = '");
        sb2.append(eVar.f62961b);
        sb2.append("',\n            |   columns = {");
        sb2.append(m(eVar.f62962c));
        sb2.append("\n            |   orders = {");
        return StringsKt.o(StringsKt.x(android.support.v4.media.c.a(sb2, l(eVar.f62963d), "\n            |}\n        "), null, 1, null), null, 1, null);
    }

    @qd.l
    public static final String q(@qd.l w wVar) {
        Collection collectionZ5;
        Intrinsics.p(wVar, "<this>");
        StringBuilder sb2 = new StringBuilder("\n            |TableInfo {\n            |    name = '");
        sb2.append(wVar.f62941a);
        sb2.append("',\n            |    columns = {");
        sb2.append(g(CollectionsKt.z5(wVar.f62942b.values(), new a())));
        sb2.append("\n            |    foreignKeys = {");
        sb2.append(g(wVar.f62943c));
        sb2.append("\n            |    indices = {");
        Set<w.e> set = wVar.f62944d;
        if (set == null || (collectionZ5 = CollectionsKt.z5(set, new b())) == null) {
            collectionZ5 = EmptyList.f107855a;
        }
        sb2.append(g(collectionZ5));
        sb2.append("\n            |}\n        ");
        return StringsKt.x(sb2.toString(), null, 1, null);
    }
}