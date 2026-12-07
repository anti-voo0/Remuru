package androidx.room.util;

import androidx.activity.c1;
import androidx.room.j;
import androidx.room.util.w;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptySet;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.collections.builders.ListBuilder;
import kotlin.collections.builders.MapBuilder;
import kotlin.collections.builders.SetBuilder;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: SchemaInfoUtil.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0003\u001a\u0019\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\t\u0010\n\u001a%\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\r\u0010\u000e\u001a\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0013\u0010\u0014\u001a+\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00160\u00152\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0017\u0010\u0018\u001a'\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u001a\u0010\u000e\u001a)\u0010\u001e\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001f\u001a%\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00000\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0000H\u0000¢\u0006\u0004\b \u0010\u000e\u001a%\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00000\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0000H\u0000¢\u0006\u0004\b!\u0010\u000e\u001a\u001d\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00000\u000b2\u0006\u0010\"\u001a\u00020\u0000H\u0000¢\u0006\u0004\b#\u0010$\u001a\u001f\u0010'\u001a\u00020&2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010%\u001a\u00020\u0000H\u0000¢\u0006\u0004\b'\u0010(\"\u001a\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00000)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010*¨\u0006,"}, d2 = {"", "type", "", "a", "(Ljava/lang/String;)I", "Lu3/c;", "connection", "tableName", "Landroidx/room/util/w;", "j", "(Lu3/c;Ljava/lang/String;)Landroidx/room/util/w;", "", "Landroidx/room/util/w$d;", "e", "(Lu3/c;Ljava/lang/String;)Ljava/util/Set;", "Lu3/f;", "stmt", "", "Landroidx/room/util/g;", "d", "(Lu3/f;)Ljava/util/List;", "", "Landroidx/room/util/w$a;", "c", "(Lu3/c;Ljava/lang/String;)Ljava/util/Map;", "Landroidx/room/util/w$e;", "i", "name", "", "unique", "h", "(Lu3/c;Ljava/lang/String;Z)Landroidx/room/util/w$e;", "f", "g", "createStatement", "b", "(Ljava/lang/String;)Ljava/util/Set;", "viewName", "Landroidx/room/util/z;", "k", "(Lu3/c;Ljava/lang/String;)Landroidx/room/util/z;", "", "[Ljava/lang/String;", "FTS_OPTIONS", "room-runtime"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSchemaInfoUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SchemaInfoUtil.kt\nandroidx/room/util/SchemaInfoUtilKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n+ 4 Strings.kt\nkotlin/text/StringsKt__StringsKt\n+ 5 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,378:1\n774#2:379\n865#2,2:380\n1869#2,2:382\n1056#2:384\n1563#2:385\n1634#2,3:386\n1056#2:389\n1563#2:390\n1634#2,3:391\n774#2:420\n865#2:421\n866#2:424\n1188#3,2:394\n1190#3:419\n108#4:396\n80#4,22:397\n12637#5,2:422\n*S KotlinDebug\n*F\n+ 1 SchemaInfoUtil.kt\nandroidx/room/util/SchemaInfoUtilKt\n*L\n94#1:379\n94#1:380,2\n95#1:382,2\n256#1:384\n256#1:385\n256#1:386,3\n257#1:389\n257#1:390\n257#1:391,3\n360#1:420\n360#1:421\n360#1:424\n328#1:394,2\n328#1:419\n348#1:396\n348#1:397,22\n360#1:422,2\n*E\n"})
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final String[] f62935a = {"tokenize=", "compress=", "content=", "languageid=", "matchinfo=", "notindexed=", "order=", "prefix=", "uncompress="};

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 SchemaInfoUtil.kt\nandroidx/room/util/SchemaInfoUtilKt\n*L\n1#1,102:1\n256#2:103\n*E\n"})
    public static final class a<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t10, T t11) {
            return ComparisonsKt.l((Integer) ((Map.Entry) t10).getKey(), (Integer) ((Map.Entry) t11).getKey());
        }
    }

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 SchemaInfoUtil.kt\nandroidx/room/util/SchemaInfoUtilKt\n*L\n1#1,102:1\n257#2:103\n*E\n"})
    public static final class b<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t10, T t11) {
            return ComparisonsKt.l((Integer) ((Map.Entry) t10).getKey(), (Integer) ((Map.Entry) t11).getKey());
        }
    }

    @j.c
    public static final int a(@qd.m String str) {
        if (str == null) {
            return 5;
        }
        String upperCase = str.toUpperCase(Locale.ROOT);
        Intrinsics.o(upperCase, "toUpperCase(...)");
        if (StringsKt.n3(upperCase, "INT", false, 2, null)) {
            return 3;
        }
        if (StringsKt.n3(upperCase, "CHAR", false, 2, null) || StringsKt.n3(upperCase, "CLOB", false, 2, null) || StringsKt.n3(upperCase, "TEXT", false, 2, null)) {
            return 2;
        }
        if (StringsKt.n3(upperCase, "BLOB", false, 2, null)) {
            return 5;
        }
        return (StringsKt.n3(upperCase, "REAL", false, 2, null) || StringsKt.n3(upperCase, "FLOA", false, 2, null) || StringsKt.n3(upperCase, "DOUB", false, 2, null)) ? 4 : 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x00d2  */
    @qd.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Set<String> b(@qd.l String createStatement) {
        Character ch;
        Intrinsics.p(createStatement, "createStatement");
        if (createStatement.length() == 0) {
            return EmptySet.f107857a;
        }
        String strSubstring = createStatement.substring(StringsKt.I3(createStatement, '(', 0, false, 6, null) + 1, StringsKt.X3(createStatement, ')', 0, false, 6, null));
        Intrinsics.o(strSubstring, "substring(...)");
        ArrayList arrayList = new ArrayList();
        ArrayDeque arrayDeque = new ArrayDeque();
        int i10 = -1;
        int i11 = 0;
        int i12 = 0;
        while (i11 < strSubstring.length()) {
            char cCharAt = strSubstring.charAt(i11);
            int i13 = i12 + 1;
            if (cCharAt == '\"' || cCharAt == '\'') {
                if (arrayDeque.isEmpty()) {
                    arrayDeque.addFirst(Character.valueOf(cCharAt));
                } else {
                    Character ch2 = (Character) arrayDeque.n();
                    if (ch2 != null && ch2.charValue() == cCharAt) {
                        CollectionsKt.Q0(arrayDeque);
                    }
                }
            } else if (cCharAt != ',') {
                if (cCharAt != '[') {
                    if (cCharAt != ']') {
                        if (cCharAt != '`') {
                        }
                    } else if (!arrayDeque.isEmpty() && (ch = (Character) arrayDeque.n()) != null && ch.charValue() == '[') {
                        CollectionsKt.Q0(arrayDeque);
                    }
                } else if (arrayDeque.isEmpty()) {
                    arrayDeque.addFirst(Character.valueOf(cCharAt));
                }
            } else if (arrayDeque.isEmpty()) {
                String strSubstring2 = strSubstring.substring(i10 + 1, i12);
                Intrinsics.o(strSubstring2, "substring(...)");
                int length = strSubstring2.length() - 1;
                int i14 = 0;
                boolean z10 = false;
                while (i14 <= length) {
                    boolean z11 = Intrinsics.t(strSubstring2.charAt(!z10 ? i14 : length), 32) <= 0;
                    if (z10) {
                        if (!z11) {
                            break;
                        }
                        length--;
                    } else if (z11) {
                        i14++;
                    } else {
                        z10 = true;
                    }
                }
                arrayList.add(strSubstring2.subSequence(i14, length + 1).toString());
                i10 = i12;
            }
            i11++;
            i12 = i13;
        }
        String strSubstring3 = strSubstring.substring(i10 + 1);
        Intrinsics.o(strSubstring3, "substring(...)");
        arrayList.add(StringsKt.b6(strSubstring3).toString());
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i15 = 0;
        while (i15 < size) {
            Object obj = arrayList.get(i15);
            i15++;
            String str = (String) obj;
            String[] strArr = f62935a;
            int length2 = strArr.length;
            int i16 = 0;
            while (true) {
                if (i16 >= length2) {
                    break;
                }
                if (StringsKt.J2(str, strArr[i16], false, 2, null)) {
                    arrayList2.add(obj);
                    break;
                }
                i16++;
            }
        }
        return CollectionsKt.f6(arrayList2);
    }

    private static final Map<String, w.a> c(u3.c cVar, String str) throws Exception {
        u3.f fVarF2 = cVar.F2("PRAGMA table_info(`" + str + "`)");
        try {
            if (!fVarF2.y2()) {
                Map<String, w.a> mapZ = MapsKt.z();
                c1.a(fVarF2);
                return mapZ;
            }
            int iA = t.a(fVarF2, "name");
            int iA2 = t.a(fVarF2, "type");
            int iA3 = t.a(fVarF2, "notnull");
            int iA4 = t.a(fVarF2, "pk");
            int iA5 = t.a(fVarF2, "dflt_value");
            MapBuilder mapBuilder = new MapBuilder();
            do {
                String strR4 = fVarF2.r4(iA);
                mapBuilder.put(strR4, new w.a(strR4, fVarF2.r4(iA2), fVarF2.getLong(iA3) != 0, (int) fVarF2.getLong(iA4), fVarF2.isNull(iA5) ? null : fVarF2.r4(iA5), 2));
            } while (fVarF2.y2());
            Map<String, w.a> mapD = MapsKt.d(mapBuilder);
            c1.a(fVarF2);
            return mapD;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                AutoCloseableKt.c(fVarF2, th);
                throw th2;
            }
        }
    }

    private static final List<g> d(u3.f fVar) {
        int iA = t.a(fVar, "id");
        int iA2 = t.a(fVar, "seq");
        int iA3 = t.a(fVar, "from");
        int iA4 = t.a(fVar, "to");
        List listJ = CollectionsKt.j();
        while (fVar.y2()) {
            ((ListBuilder) listJ).add(new g((int) fVar.getLong(iA), (int) fVar.getLong(iA2), fVar.r4(iA3), fVar.r4(iA4)));
        }
        return CollectionsKt.v5(CollectionsKt.b(listJ));
    }

    private static final Set<w.d> e(u3.c cVar, String str) throws Exception {
        u3.f fVarF2 = cVar.F2("PRAGMA foreign_key_list(`" + str + "`)");
        try {
            int iA = t.a(fVarF2, "id");
            int iA2 = t.a(fVarF2, "seq");
            int iA3 = t.a(fVarF2, "table");
            int iA4 = t.a(fVarF2, "on_delete");
            int iA5 = t.a(fVarF2, "on_update");
            List<g> listD = d(fVarF2);
            fVarF2.reset();
            SetBuilder setBuilder = new SetBuilder();
            while (fVarF2.y2()) {
                if (fVarF2.getLong(iA2) == 0) {
                    int i10 = (int) fVarF2.getLong(iA);
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    for (Object obj : listD) {
                        if (((g) obj).c() == i10) {
                            arrayList3.add(obj);
                        }
                    }
                    int size = arrayList3.size();
                    int i11 = 0;
                    while (i11 < size) {
                        Object obj2 = arrayList3.get(i11);
                        i11++;
                        g gVar = (g) obj2;
                        arrayList.add(gVar.b());
                        arrayList2.add(gVar.e());
                    }
                    setBuilder.add(new w.d(fVarF2.r4(iA3), fVarF2.r4(iA4), fVarF2.r4(iA5), arrayList, arrayList2));
                }
            }
            Set<w.d> setA = SetsKt.a(setBuilder);
            c1.a(fVarF2);
            return setA;
        } finally {
        }
    }

    @qd.l
    public static final Set<String> f(@qd.l u3.c connection, @qd.l String tableName) throws Exception {
        Intrinsics.p(connection, "connection");
        Intrinsics.p(tableName, "tableName");
        SetBuilder setBuilder = new SetBuilder();
        u3.f fVarF2 = connection.F2("PRAGMA table_info(`" + tableName + "`)");
        try {
            if (fVarF2.y2()) {
                int iA = t.a(fVarF2, "name");
                do {
                    setBuilder.add(fVarF2.r4(iA));
                } while (fVarF2.y2());
            }
            Unit unit = Unit.f107790a;
            c1.a(fVarF2);
            return SetsKt.a(setBuilder);
        } finally {
        }
    }

    @qd.l
    public static final Set<String> g(@qd.l u3.c connection, @qd.l String tableName) throws Exception {
        Intrinsics.p(connection, "connection");
        Intrinsics.p(tableName, "tableName");
        u3.f fVarF2 = connection.F2("SELECT * FROM sqlite_master WHERE `name` = '" + tableName + '\'');
        try {
            String strR4 = fVarF2.y2() ? fVarF2.r4(t.a(fVarF2, "sql")) : "";
            c1.a(fVarF2);
            return b(strR4);
        } finally {
        }
    }

    private static final w.e h(u3.c cVar, String str, boolean z10) throws Exception {
        u3.f fVarF2 = cVar.F2("PRAGMA index_xinfo(`" + str + "`)");
        try {
            int iA = t.a(fVarF2, "seqno");
            int iA2 = t.a(fVarF2, "cid");
            int iA3 = t.a(fVarF2, "name");
            int iA4 = t.a(fVarF2, "desc");
            if (iA != -1 && iA2 != -1 && iA3 != -1 && iA4 != -1) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                while (fVarF2.y2()) {
                    if (((int) fVarF2.getLong(iA2)) >= 0) {
                        int i10 = (int) fVarF2.getLong(iA);
                        String strR4 = fVarF2.r4(iA3);
                        String str2 = fVarF2.getLong(iA4) > 0 ? "DESC" : "ASC";
                        linkedHashMap.put(Integer.valueOf(i10), strR4);
                        linkedHashMap2.put(Integer.valueOf(i10), str2);
                    }
                }
                List listZ5 = CollectionsKt.z5(linkedHashMap.entrySet(), new a());
                ArrayList arrayList = new ArrayList(CollectionsKt.d0(listZ5, 10));
                Iterator it = listZ5.iterator();
                while (it.hasNext()) {
                    arrayList.add((String) ((Map.Entry) it.next()).getValue());
                }
                List listA6 = CollectionsKt.a6(arrayList);
                List listZ52 = CollectionsKt.z5(linkedHashMap2.entrySet(), new b());
                ArrayList arrayList2 = new ArrayList(CollectionsKt.d0(listZ52, 10));
                Iterator it2 = listZ52.iterator();
                while (it2.hasNext()) {
                    arrayList2.add((String) ((Map.Entry) it2.next()).getValue());
                }
                w.e eVar = new w.e(str, z10, listA6, CollectionsKt.a6(arrayList2));
                c1.a(fVarF2);
                return eVar;
            }
            c1.a(fVarF2);
            return null;
        } finally {
        }
    }

    private static final Set<w.e> i(u3.c cVar, String str) throws Exception {
        u3.f fVarF2 = cVar.F2("PRAGMA index_list(`" + str + "`)");
        try {
            int iA = t.a(fVarF2, "name");
            int iA2 = t.a(fVarF2, "origin");
            int iA3 = t.a(fVarF2, "unique");
            if (iA != -1 && iA2 != -1 && iA3 != -1) {
                SetBuilder setBuilder = new SetBuilder();
                while (fVarF2.y2()) {
                    if ("c".equals(fVarF2.r4(iA2))) {
                        w.e eVarH = h(cVar, fVarF2.r4(iA), fVarF2.getLong(iA3) == 1);
                        if (eVarH == null) {
                            c1.a(fVarF2);
                            return null;
                        }
                        setBuilder.add(eVarH);
                    }
                }
                Set<w.e> setA = SetsKt.a(setBuilder);
                c1.a(fVarF2);
                return setA;
            }
            c1.a(fVarF2);
            return null;
        } finally {
        }
    }

    @qd.l
    public static final w j(@qd.l u3.c connection, @qd.l String tableName) {
        Intrinsics.p(connection, "connection");
        Intrinsics.p(tableName, "tableName");
        return new w(tableName, c(connection, tableName), e(connection, tableName), i(connection, tableName));
    }

    @qd.l
    public static final z k(@qd.l u3.c connection, @qd.l String viewName) throws Exception {
        Intrinsics.p(connection, "connection");
        Intrinsics.p(viewName, "viewName");
        u3.f fVarF2 = connection.F2("SELECT name, sql FROM sqlite_master WHERE type = 'view' AND name = '" + viewName + '\'');
        try {
            z zVar = fVarF2.y2() ? new z(fVarF2.r4(0), fVarF2.r4(1)) : new z(viewName, null);
            c1.a(fVarF2);
            return zVar;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                AutoCloseableKt.c(fVarF2, th);
                throw th2;
            }
        }
    }
}