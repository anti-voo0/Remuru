package androidx.room;

import android.database.SQLException;
import androidx.annotation.c1;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.builders.ListBuilder;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: EntityUpsertAdapter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010\u001c\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0016\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u000b\b\u0007\u0018\u0000 \u0012*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001\rB#\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\r\u001a\u00020\f2\n\u0010\u000b\u001a\u00060\tj\u0002`\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0011\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u0012\u0010\u0013J)\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0012\u0010\u0015\u001a\u000e\u0012\b\b\u0001\u0012\u0004\u0018\u00018\u0000\u0018\u00010\u0014¢\u0006\u0004\b\u0016\u0010\u0017J'\u0010\u0019\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0010\u0010\u0015\u001a\f\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0018\u00010\u0018¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0011\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u001c\u0010\u001dJ)\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0010\u001a\u00020\u000f2\u0012\u0010\u0015\u001a\u000e\u0012\b\b\u0001\u0012\u0004\u0018\u00018\u0000\u0018\u00010\u0014¢\u0006\u0004\b\u001f\u0010 J'\u0010\"\u001a\u00020\u001e2\u0006\u0010\u0010\u001a\u00020\u000f2\u0010\u0010\u0015\u001a\f\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0018\u00010!¢\u0006\u0004\b\"\u0010#J/\u0010%\u001a\b\u0012\u0004\u0012\u00020\u001b0$2\u0006\u0010\u0010\u001a\u00020\u000f2\u0012\u0010\u0015\u001a\u000e\u0012\b\b\u0001\u0012\u0004\u0018\u00018\u0000\u0018\u00010\u0014¢\u0006\u0004\b%\u0010&J-\u0010'\u001a\b\u0012\u0004\u0012\u00020\u001b0$2\u0006\u0010\u0010\u001a\u00020\u000f2\u0010\u0010\u0015\u001a\f\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0018\u00010!¢\u0006\u0004\b'\u0010(J1\u0010)\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u001b0\u00142\u0006\u0010\u0010\u001a\u00020\u000f2\u0012\u0010\u0015\u001a\u000e\u0012\b\b\u0001\u0012\u0004\u0018\u00018\u0000\u0018\u00010\u0014¢\u0006\u0004\b)\u0010*J/\u0010+\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u001b0\u00142\u0006\u0010\u0010\u001a\u00020\u000f2\u0010\u0010\u0015\u001a\f\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0018\u00010!¢\u0006\u0004\b+\u0010,R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010-R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010.¨\u0006/"}, d2 = {"Landroidx/room/b0;", "T", "", "Landroidx/room/z;", "entityInsertAdapter", "Landroidx/room/x;", "updateAdapter", "<init>", "(Landroidx/room/z;Landroidx/room/x;)V", "Landroid/database/SQLException;", "Landroidx/sqlite/SQLiteException;", "ex", "", "a", "(Landroid/database/SQLException;)V", "Lu3/c;", "connection", "entity", "c", "(Lu3/c;Ljava/lang/Object;)V", "", "entities", "d", "(Lu3/c;[Ljava/lang/Object;)V", "", "b", "(Lu3/c;Ljava/lang/Iterable;)V", "", "e", "(Lu3/c;Ljava/lang/Object;)J", "", "g", "(Lu3/c;[Ljava/lang/Object;)[J", "", "f", "(Lu3/c;Ljava/util/Collection;)[J", "", "k", "(Lu3/c;[Ljava/lang/Object;)Ljava/util/List;", "j", "(Lu3/c;Ljava/util/Collection;)Ljava/util/List;", "i", "(Lu3/c;[Ljava/lang/Object;)[Ljava/lang/Long;", "h", "(Lu3/c;Ljava/util/Collection;)[Ljava/lang/Long;", "Landroidx/room/z;", "Landroidx/room/x;", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
@SourceDebugExtension({"SMAP\nEntityUpsertAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EntityUpsertAdapter.kt\nandroidx/room/EntityUpsertAdapter\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,244:1\n13472#2,2:245\n13472#2,2:249\n1869#3,2:247\n1869#3,2:251\n*S KotlinDebug\n*F\n+ 1 EntityUpsertAdapter.kt\nandroidx/room/EntityUpsertAdapter\n*L\n61#1:245,2\n145#1:249,2\n73#1:247,2\n163#1:251,2\n*E\n"})
public final class b0<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final z<T> f62022a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final x<T> f62023b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private static final String f62019d = "1555";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private static final String f62020e = "2067";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private static final String f62021f = "unique";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    public static final a f62018c = new a();

    /* JADX INFO: compiled from: EntityUpsertAdapter.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\u0006¨\u0006\t"}, d2 = {"Landroidx/room/b0$a;", "", "<init>", "()V", "", "SQLITE_CONSTRAINT_PRIMARYKEY", "Ljava/lang/String;", "SQLITE_CONSTRAINT_UNIQUE", "ErrorMsg", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public b0(@qd.l z<T> entityInsertAdapter, @qd.l x<T> updateAdapter) {
        Intrinsics.p(entityInsertAdapter, "entityInsertAdapter");
        Intrinsics.p(updateAdapter, "updateAdapter");
        this.f62022a = entityInsertAdapter;
        this.f62023b = updateAdapter;
    }

    private final void a(SQLException sQLException) {
        String message = sQLException.getMessage();
        if (message == null) {
            throw sQLException;
        }
        if (!StringsKt.k3(message, "unique", true) && !StringsKt.n3(message, "2067", false, 2, null) && !StringsKt.n3(message, "1555", false, 2, null)) {
            throw sQLException;
        }
    }

    public final void b(@qd.l u3.c connection, @qd.m Iterable<? extends T> iterable) throws Exception {
        Intrinsics.p(connection, "connection");
        if (iterable == null) {
            return;
        }
        for (T t10 : iterable) {
            try {
                this.f62022a.d(connection, t10);
            } catch (SQLException e10) {
                a(e10);
                this.f62023b.c(connection, t10);
            }
        }
    }

    public final void c(@qd.l u3.c connection, @qd.m T t10) throws Exception {
        Intrinsics.p(connection, "connection");
        try {
            this.f62022a.d(connection, t10);
        } catch (SQLException e10) {
            a(e10);
            this.f62023b.c(connection, t10);
        }
    }

    public final void d(@qd.l u3.c connection, @qd.m T[] tArr) throws Exception {
        Intrinsics.p(connection, "connection");
        if (tArr == null) {
            return;
        }
        for (T t10 : tArr) {
            try {
                this.f62022a.d(connection, t10);
            } catch (SQLException e10) {
                a(e10);
                this.f62023b.c(connection, t10);
            }
        }
    }

    public final long e(@qd.l u3.c connection, @qd.m T t10) throws Exception {
        Intrinsics.p(connection, "connection");
        try {
            return this.f62022a.f(connection, t10);
        } catch (SQLException e10) {
            a(e10);
            this.f62023b.c(connection, t10);
            return -1L;
        }
    }

    @qd.l
    public final long[] f(@qd.l u3.c connection, @qd.m Collection<? extends T> collection) throws Exception {
        long jF;
        Intrinsics.p(connection, "connection");
        if (collection == null) {
            return new long[0];
        }
        int size = collection.size();
        long[] jArr = new long[size];
        for (int i10 = 0; i10 < size; i10++) {
            try {
                jF = this.f62022a.f(connection, (T) CollectionsKt.k2(collection, i10));
            } catch (SQLException e10) {
                a(e10);
                this.f62023b.c(connection, (T) CollectionsKt.k2(collection, i10));
                jF = -1;
            }
            jArr[i10] = jF;
        }
        return jArr;
    }

    @qd.l
    public final long[] g(@qd.l u3.c connection, @qd.m T[] tArr) throws Exception {
        long jF;
        Intrinsics.p(connection, "connection");
        if (tArr == null) {
            return new long[0];
        }
        int length = tArr.length;
        long[] jArr = new long[length];
        for (int i10 = 0; i10 < length; i10++) {
            try {
                jF = this.f62022a.f(connection, tArr[i10]);
            } catch (SQLException e10) {
                a(e10);
                this.f62023b.c(connection, tArr[i10]);
                jF = -1;
            }
            jArr[i10] = jF;
        }
        return jArr;
    }

    @qd.l
    public final Long[] h(@qd.l u3.c connection, @qd.m Collection<? extends T> collection) throws Exception {
        long jF;
        Intrinsics.p(connection, "connection");
        if (collection == null) {
            return new Long[0];
        }
        int size = collection.size();
        Long[] lArr = new Long[size];
        for (int i10 = 0; i10 < size; i10++) {
            try {
                jF = this.f62022a.f(connection, (T) CollectionsKt.k2(collection, i10));
            } catch (SQLException e10) {
                a(e10);
                this.f62023b.c(connection, (T) CollectionsKt.k2(collection, i10));
                jF = -1;
            }
            lArr[i10] = Long.valueOf(jF);
        }
        return lArr;
    }

    @qd.l
    public final Long[] i(@qd.l u3.c connection, @qd.m T[] tArr) throws Exception {
        long jF;
        Intrinsics.p(connection, "connection");
        if (tArr == null) {
            return new Long[0];
        }
        int length = tArr.length;
        Long[] lArr = new Long[length];
        for (int i10 = 0; i10 < length; i10++) {
            try {
                jF = this.f62022a.f(connection, tArr[i10]);
            } catch (SQLException e10) {
                a(e10);
                this.f62023b.c(connection, tArr[i10]);
                jF = -1;
            }
            lArr[i10] = Long.valueOf(jF);
        }
        return lArr;
    }

    @qd.l
    public final List<Long> j(@qd.l u3.c connection, @qd.m Collection<? extends T> collection) throws Exception {
        Intrinsics.p(connection, "connection");
        if (collection == null) {
            return EmptyList.f107855a;
        }
        List listJ = CollectionsKt.j();
        for (T t10 : collection) {
            try {
                ((ListBuilder) listJ).add(Long.valueOf(this.f62022a.f(connection, t10)));
            } catch (SQLException e10) {
                a(e10);
                this.f62023b.c(connection, t10);
                ((ListBuilder) listJ).add(-1L);
            }
        }
        return CollectionsKt.b(listJ);
    }

    @qd.l
    public final List<Long> k(@qd.l u3.c connection, @qd.m T[] tArr) throws Exception {
        Intrinsics.p(connection, "connection");
        if (tArr == null) {
            return EmptyList.f107855a;
        }
        List listJ = CollectionsKt.j();
        for (T t10 : tArr) {
            try {
                ((ListBuilder) listJ).add(Long.valueOf(this.f62022a.f(connection, t10)));
            } catch (SQLException e10) {
                a(e10);
                this.f62023b.c(connection, t10);
                ((ListBuilder) listJ).add(-1L);
            }
        }
        return CollectionsKt.b(listJ);
    }
}