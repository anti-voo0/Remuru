package androidx.room.util;

import androidx.annotation.c1;
import androidx.room.j;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.annotation.AnnotationRetention;
import kotlin.collections.EmptySet;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: TableInfo.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@c1({c1.a.LIBRARY_GROUP_PREFIX})
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\b\u0007\u0018\u0000 \u001f2\u00020\u0001:\u0005\u001c\u001a\u0018\u001e\u001fBC\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u0004\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0007¢\u0006\u0004\b\f\u0010\rB3\b\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u0004\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\f\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R \u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u001c\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001d¨\u0006 "}, d2 = {"Landroidx/room/util/w;", "", "", "name", "", "Landroidx/room/util/w$a;", "columns", "", "Landroidx/room/util/w$d;", "foreignKeys", "Landroidx/room/util/w$e;", "indices", "<init>", "(Ljava/lang/String;Ljava/util/Map;Ljava/util/Set;Ljava/util/Set;)V", "(Ljava/lang/String;Ljava/util/Map;Ljava/util/Set;)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "a", "Ljava/lang/String;", "b", "Ljava/util/Map;", "c", "Ljava/util/Set;", "d", "e", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class w {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    public static final b f62937e = new b();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f62938f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f62939g = 1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f62940h = 2;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    @JvmField
    public final String f62941a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    @JvmField
    public final Map<String, a> f62942b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    @JvmField
    public final Set<d> f62943c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.m
    @JvmField
    public final Set<e> f62944d;

    /* JADX INFO: compiled from: TableInfo.android.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0011¨\u0006\u0014"}, d2 = {"Landroidx/room/util/w$b;", "", "<init>", "()V", "Lv3/d;", "database", "", "tableName", "Landroidx/room/util/w;", "b", "(Lv3/d;Ljava/lang/String;)Landroidx/room/util/w;", "Lu3/c;", "connection", "a", "(Lu3/c;Ljava/lang/String;)Landroidx/room/util/w;", "", "CREATED_FROM_UNKNOWN", "I", "CREATED_FROM_ENTITY", "CREATED_FROM_DATABASE", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b {
        private b() {
        }

        @JvmStatic
        @qd.l
        public final w a(@qd.l u3.c connection, @qd.l String tableName) {
            Intrinsics.p(connection, "connection");
            Intrinsics.p(tableName, "tableName");
            return u.j(connection, tableName);
        }

        @Deprecated(message = "No longer used by generated code.")
        @JvmStatic
        @qd.l
        public final w b(@qd.l v3.d database, @qd.l String tableName) {
            Intrinsics.p(database, "database");
            Intrinsics.p(tableName, "tableName");
            return a(new androidx.sqlite.driver.d(database), tableName);
        }

        public b(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: compiled from: TableInfo.android.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0002\b\u0003\b\u0081\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/room/util/w$c;", "", "<init>", "()V", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Retention(RetentionPolicy.SOURCE)
    @kotlin.annotation.Retention(AnnotationRetention.SOURCE)
    public @interface c {
    }

    /* JADX INFO: compiled from: TableInfo.android.kt */
    @c1({c1.a.LIBRARY_GROUP_PREFIX})
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0015R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0019¨\u0006\u001b"}, d2 = {"Landroidx/room/util/w$d;", "", "", "referenceTable", "onDelete", "onUpdate", "", "columnNames", "referenceColumnNames", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "a", "Ljava/lang/String;", "b", "c", "d", "Ljava/util/List;", "e", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        @JvmField
        public final String f62953a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        @JvmField
        public final String f62954b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @qd.l
        @JvmField
        public final String f62955c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @qd.l
        @JvmField
        public final List<String> f62956d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @qd.l
        @JvmField
        public final List<String> f62957e;

        public d(@qd.l String referenceTable, @qd.l String onDelete, @qd.l String onUpdate, @qd.l List<String> columnNames, @qd.l List<String> referenceColumnNames) {
            Intrinsics.p(referenceTable, "referenceTable");
            Intrinsics.p(onDelete, "onDelete");
            Intrinsics.p(onUpdate, "onUpdate");
            Intrinsics.p(columnNames, "columnNames");
            Intrinsics.p(referenceColumnNames, "referenceColumnNames");
            this.f62953a = referenceTable;
            this.f62954b = onDelete;
            this.f62955c = onUpdate;
            this.f62956d = columnNames;
            this.f62957e = referenceColumnNames;
        }

        public boolean equals(@qd.m Object obj) {
            return x.d(this, obj);
        }

        public int hashCode() {
            return x.i(this);
        }

        @qd.l
        public String toString() {
            return x.o(this);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @Deprecated(message = "No longer used by generated code.")
    public w(@qd.l String name, @qd.l Map<String, a> columns, @qd.l Set<d> foreignKeys) {
        this(name, columns, foreignKeys, EmptySet.f107857a);
        Intrinsics.p(name, "name");
        Intrinsics.p(columns, "columns");
        Intrinsics.p(foreignKeys, "foreignKeys");
    }

    @JvmStatic
    @qd.l
    public static final w a(@qd.l u3.c cVar, @qd.l String str) {
        return f62937e.a(cVar, str);
    }

    @Deprecated(message = "No longer used by generated code.")
    @JvmStatic
    @qd.l
    public static final w b(@qd.l v3.d dVar, @qd.l String str) {
        return f62937e.b(dVar, str);
    }

    public boolean equals(@qd.m Object obj) {
        return x.f(this, obj);
    }

    public int hashCode() {
        return x.k(this);
    }

    @qd.l
    public String toString() {
        return x.q(this);
    }

    public w(@qd.l String name, @qd.l Map<String, a> columns, @qd.l Set<d> foreignKeys, @qd.m Set<e> set) {
        Intrinsics.p(name, "name");
        Intrinsics.p(columns, "columns");
        Intrinsics.p(foreignKeys, "foreignKeys");
        this.f62941a = name;
        this.f62942b = columns;
        this.f62943c = foreignKeys;
        this.f62944d = set;
    }

    /* JADX INFO: compiled from: TableInfo.android.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\r\b\u0007\u0018\u0000 \u001b2\u00020\u0001:\u0001\u0014B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006¢\u0006\u0004\b\t\u0010\nB'\b\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006¢\u0006\u0004\b\t\u0010\u000bJ\u001a\u0010\r\u001a\u00020\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001c\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u0019¨\u0006\u001c"}, d2 = {"Landroidx/room/util/w$e;", "", "", "name", "", "unique", "", "columns", "orders", "<init>", "(Ljava/lang/String;ZLjava/util/List;Ljava/util/List;)V", "(Ljava/lang/String;ZLjava/util/List;)V", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "a", "Ljava/lang/String;", "b", "Z", "c", "Ljava/util/List;", "d", "e", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @c1({c1.a.LIBRARY_GROUP_PREFIX})
    @SourceDebugExtension({"SMAP\nTableInfo.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TableInfo.android.kt\nandroidx/room/util/TableInfo$Index\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,209:1\n1#2:210\n*E\n"})
    public static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        @JvmField
        public final String f62960a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @JvmField
        public final boolean f62961b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @qd.l
        @JvmField
        public final List<String> f62962c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @qd.l
        @JvmField
        public List<String> f62963d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @qd.l
        public static final String f62959f = "index_";

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @qd.l
        public static final a f62958e = new a();

        /* JADX INFO: compiled from: TableInfo.android.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/room/util/w$e$a;", "", "<init>", "()V", "", "DEFAULT_PREFIX", "Ljava/lang/String;", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class a {
            private a() {
            }

            public a(DefaultConstructorMarker defaultConstructorMarker) {
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r5v1, types: [java.util.Collection] */
        /* JADX WARN: Type inference failed for: r5v2 */
        /* JADX WARN: Type inference failed for: r5v4, types: [java.util.ArrayList] */
        public e(@qd.l String name, boolean z10, @qd.l List<String> columns, @qd.l List<String> orders) {
            Intrinsics.p(name, "name");
            Intrinsics.p(columns, "columns");
            Intrinsics.p(orders, "orders");
            this.f62960a = name;
            this.f62961b = z10;
            this.f62962c = columns;
            this.f62963d = orders;
            List<String> arrayList = orders;
            if (arrayList.isEmpty()) {
                int size = columns.size();
                arrayList = new ArrayList(size);
                for (int i10 = 0; i10 < size; i10++) {
                    arrayList.add("ASC");
                }
            }
            this.f62963d = (List) arrayList;
        }

        public boolean equals(@qd.m Object obj) {
            return x.e(this, obj);
        }

        public int hashCode() {
            return x.j(this);
        }

        @qd.l
        public String toString() {
            return x.p(this);
        }

        @Deprecated(message = "No longer used by generated code.")
        public e(@qd.l String name, boolean z10, @qd.l List<String> columns) {
            Intrinsics.p(name, "name");
            Intrinsics.p(columns, "columns");
            int size = columns.size();
            ArrayList arrayList = new ArrayList(size);
            for (int i10 = 0; i10 < size; i10++) {
                arrayList.add("ASC");
            }
            this(name, z10, columns, arrayList);
        }
    }

    /* JADX INFO: compiled from: TableInfo.android.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u001d\b\u0007\u0018\u0000 #2\u00020\u0001:\u0001\u0015B9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\n\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\fB)\b\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\rJ\u001a\u0010\u000f\u001a\u00020\u00052\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0016R\u0014\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0016\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u0016R\u0014\u0010\n\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001bR\u001a\u0010 \u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u001b\u0012\u0004\b\u0017\u0010\u001fR\u0011\u0010\"\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0018\u0010!¨\u0006$"}, d2 = {"Landroidx/room/util/w$a;", "", "", "name", "type", "", "notNull", "", "primaryKeyPosition", "defaultValue", "createdFrom", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/String;I)V", "(Ljava/lang/String;Ljava/lang/String;ZI)V", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "()Ljava/lang/String;", "a", "Ljava/lang/String;", "b", "c", "Z", "d", "I", "e", "f", "g", "()V", "affinity", "()Z", "isPrimaryKey", "h", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @c1({c1.a.LIBRARY_GROUP_PREFIX})
    public static final class a {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        @qd.l
        public static final C0595a f62945h = new C0595a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        @JvmField
        public final String f62946a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        @JvmField
        public final String f62947b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @JvmField
        public final boolean f62948c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @JvmField
        public final int f62949d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @qd.m
        @JvmField
        public final String f62950e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @JvmField
        public final int f62951f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @JvmField
        public final int f62952g;

        /* JADX INFO: renamed from: androidx.room.util.w$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: TableInfo.android.kt */
        @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Landroidx/room/util/w$a$a;", "", "<init>", "()V", "", "current", "other", "", "a", "(Ljava/lang/String;Ljava/lang/String;)Z", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class C0595a {
            private C0595a() {
            }

            @JvmStatic
            public final boolean a(@qd.l String current, @qd.m String str) {
                Intrinsics.p(current, "current");
                return x.b(current, str);
            }

            public C0595a(DefaultConstructorMarker defaultConstructorMarker) {
            }
        }

        public a(@qd.l String name, @qd.l String type, boolean z10, int i10, @qd.m String str, int i11) {
            Intrinsics.p(name, "name");
            Intrinsics.p(type, "type");
            this.f62946a = name;
            this.f62947b = type;
            this.f62948c = z10;
            this.f62949d = i10;
            this.f62950e = str;
            this.f62951f = i11;
            this.f62952g = u.a(type);
        }

        @JvmStatic
        public static final boolean a(@qd.l String str, @qd.m String str2) {
            return f62945h.a(str, str2);
        }

        @j.c
        public static /* synthetic */ void b() {
        }

        public final boolean c() {
            return this.f62949d > 0;
        }

        public boolean equals(@qd.m Object obj) {
            return x.c(this, obj);
        }

        public int hashCode() {
            return x.h(this);
        }

        @qd.l
        public String toString() {
            return x.n(this);
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        @Deprecated(message = "No longer used by generated code.")
        public a(@qd.l String name, @qd.l String type, boolean z10, int i10) {
            this(name, type, z10, i10, null, 0);
            Intrinsics.p(name, "name");
            Intrinsics.p(type, "type");
        }
    }

    public /* synthetic */ w(String str, Map map, Set set, Set set2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, map, set, (i10 & 8) != 0 ? null : set2);
    }
}