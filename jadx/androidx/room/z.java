package androidx.room;

import androidx.annotation.c1;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.builders.ListBuilder;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: EntityInsertAdapter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010\u001c\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\u0010\u0016\n\u0002\b\b\n\u0002\u0010 \n\u0002\b\u0005\b'\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H$¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00028\u0000H$¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\n\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u0010\u0010\u0011J)\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0012\u0010\u0013\u001a\u000e\u0012\b\b\u0001\u0012\u0004\u0018\u00018\u0000\u0018\u00010\u0012¢\u0006\u0004\b\u0014\u0010\u0015J'\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0010\u0010\u0013\u001a\f\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0018\u00010\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\n\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u001a\u0010\u001bJ'\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u000f\u001a\u00020\u000e2\u0010\u0010\u0013\u001a\f\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0018\u00010\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ)\u0010 \u001a\u00020\u001d2\u0006\u0010\u000f\u001a\u00020\u000e2\u0012\u0010\u0013\u001a\u000e\u0012\b\b\u0001\u0012\u0004\u0018\u00018\u0000\u0018\u00010\u0012¢\u0006\u0004\b \u0010!J/\u0010\"\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00190\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\u0010\u0010\u0013\u001a\f\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0018\u00010\u001c¢\u0006\u0004\b\"\u0010#J1\u0010$\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00190\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\u0012\u0010\u0013\u001a\u000e\u0012\b\b\u0001\u0012\u0004\u0018\u00018\u0000\u0018\u00010\u0012¢\u0006\u0004\b$\u0010%J/\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00190&2\u0006\u0010\u000f\u001a\u00020\u000e2\u0012\u0010\u0013\u001a\u000e\u0012\b\b\u0001\u0012\u0004\u0018\u00018\u0000\u0018\u00010\u0012¢\u0006\u0004\b'\u0010(J-\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00190&2\u0006\u0010\u000f\u001a\u00020\u000e2\u0010\u0010\u0013\u001a\f\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0018\u00010\u001c¢\u0006\u0004\b)\u0010*¨\u0006+"}, d2 = {"Landroidx/room/z;", "T", "", "<init>", "()V", "", "b", "()Ljava/lang/String;", "Lu3/f;", "statement", "entity", "", "a", "(Lu3/f;Ljava/lang/Object;)V", "Lu3/c;", "connection", "d", "(Lu3/c;Ljava/lang/Object;)V", "", "entities", "e", "(Lu3/c;[Ljava/lang/Object;)V", "", "c", "(Lu3/c;Ljava/lang/Iterable;)V", "", "f", "(Lu3/c;Ljava/lang/Object;)J", "", "", "g", "(Lu3/c;Ljava/util/Collection;)[J", "h", "(Lu3/c;[Ljava/lang/Object;)[J", "i", "(Lu3/c;Ljava/util/Collection;)[Ljava/lang/Long;", "j", "(Lu3/c;[Ljava/lang/Object;)[Ljava/lang/Long;", "", "l", "(Lu3/c;[Ljava/lang/Object;)Ljava/util/List;", "k", "(Lu3/c;Ljava/util/Collection;)Ljava/util/List;", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
@SourceDebugExtension({"SMAP\nEntityInsertAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EntityInsertAdapter.kt\nandroidx/room/EntityInsertAdapter\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,270:1\n13472#2,2:271\n1869#3,2:273\n*S KotlinDebug\n*F\n+ 1 EntityInsertAdapter.kt\nandroidx/room/EntityInsertAdapter\n*L\n229#1:271,2\n256#1:273,2\n*E\n"})
public abstract class z<T> {
    protected abstract void a(@qd.l u3.f fVar, T t10);

    @qd.l
    protected abstract String b();

    public final void c(@qd.l u3.c connection, @qd.m Iterable<? extends T> iterable) {
        Intrinsics.p(connection, "connection");
        if (iterable == null) {
            return;
        }
        u3.f fVarF2 = connection.F2(b());
        try {
            for (T t10 : iterable) {
                if (t10 != null) {
                    a(fVarF2, t10);
                    fVarF2.y2();
                    fVarF2.reset();
                }
            }
            Unit unit = Unit.f107790a;
            AutoCloseableKt.c(fVarF2, null);
        } finally {
        }
    }

    public final void d(@qd.l u3.c connection, @qd.m T t10) throws Exception {
        Intrinsics.p(connection, "connection");
        if (t10 == null) {
            return;
        }
        u3.f fVarF2 = connection.F2(b());
        try {
            a(fVarF2, t10);
            fVarF2.y2();
            androidx.activity.c1.a(fVarF2);
        } finally {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void e(@qd.l u3.c connection, @qd.m T[] tArr) {
        Intrinsics.p(connection, "connection");
        if (tArr == null) {
            return;
        }
        u3.f fVarF2 = connection.F2(b());
        try {
            Iterator itA = ArrayIteratorKt.a(tArr);
            while (itA.hasNext()) {
                Object next = itA.next();
                if (next != null) {
                    a(fVarF2, next);
                    fVarF2.y2();
                    fVarF2.reset();
                }
            }
            Unit unit = Unit.f107790a;
            AutoCloseableKt.c(fVarF2, null);
        } finally {
        }
    }

    public final long f(@qd.l u3.c connection, @qd.m T t10) throws Exception {
        Intrinsics.p(connection, "connection");
        if (t10 == null) {
            return -1L;
        }
        u3.f fVarF2 = connection.F2(b());
        try {
            a(fVarF2, t10);
            fVarF2.y2();
            androidx.activity.c1.a(fVarF2);
            return androidx.room.util.p.a(connection);
        } finally {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @qd.l
    public final long[] g(@qd.l u3.c connection, @qd.m Collection<? extends T> collection) {
        long jA;
        Intrinsics.p(connection, "connection");
        if (collection == null) {
            return new long[0];
        }
        u3.f fVarF2 = connection.F2(b());
        try {
            int size = collection.size();
            long[] jArr = new long[size];
            for (int i10 = 0; i10 < size; i10++) {
                Object objK2 = CollectionsKt.k2(collection, i10);
                if (objK2 != null) {
                    a(fVarF2, objK2);
                    fVarF2.y2();
                    fVarF2.reset();
                    jA = androidx.room.util.p.a(connection);
                } else {
                    jA = -1;
                }
                jArr[i10] = jA;
            }
            AutoCloseableKt.c(fVarF2, null);
            return jArr;
        } finally {
        }
    }

    @qd.l
    public final long[] h(@qd.l u3.c connection, @qd.m T[] tArr) {
        long jA;
        Intrinsics.p(connection, "connection");
        if (tArr == null) {
            return new long[0];
        }
        u3.f fVarF2 = connection.F2(b());
        try {
            int length = tArr.length;
            long[] jArr = new long[length];
            for (int i10 = 0; i10 < length; i10++) {
                T t10 = tArr[i10];
                if (t10 != null) {
                    a(fVarF2, t10);
                    fVarF2.y2();
                    fVarF2.reset();
                    jA = androidx.room.util.p.a(connection);
                } else {
                    jA = -1;
                }
                jArr[i10] = jA;
            }
            AutoCloseableKt.c(fVarF2, null);
            return jArr;
        } finally {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @qd.l
    public final Long[] i(@qd.l u3.c connection, @qd.m Collection<? extends T> collection) {
        long jA;
        Intrinsics.p(connection, "connection");
        if (collection == null) {
            return new Long[0];
        }
        u3.f fVarF2 = connection.F2(b());
        try {
            int size = collection.size();
            Long[] lArr = new Long[size];
            for (int i10 = 0; i10 < size; i10++) {
                Object objK2 = CollectionsKt.k2(collection, i10);
                if (objK2 != null) {
                    a(fVarF2, objK2);
                    fVarF2.y2();
                    fVarF2.reset();
                    jA = androidx.room.util.p.a(connection);
                } else {
                    jA = -1;
                }
                lArr[i10] = Long.valueOf(jA);
            }
            AutoCloseableKt.c(fVarF2, null);
            return lArr;
        } finally {
        }
    }

    @qd.l
    public final Long[] j(@qd.l u3.c connection, @qd.m T[] tArr) {
        long jA;
        Intrinsics.p(connection, "connection");
        if (tArr == null) {
            return new Long[0];
        }
        u3.f fVarF2 = connection.F2(b());
        try {
            int length = tArr.length;
            Long[] lArr = new Long[length];
            for (int i10 = 0; i10 < length; i10++) {
                T t10 = tArr[i10];
                if (t10 != null) {
                    a(fVarF2, t10);
                    fVarF2.y2();
                    fVarF2.reset();
                    jA = androidx.room.util.p.a(connection);
                } else {
                    jA = -1;
                }
                lArr[i10] = Long.valueOf(jA);
            }
            AutoCloseableKt.c(fVarF2, null);
            return lArr;
        } finally {
        }
    }

    @qd.l
    public final List<Long> k(@qd.l u3.c connection, @qd.m Collection<? extends T> collection) {
        Intrinsics.p(connection, "connection");
        if (collection == null) {
            return EmptyList.f107855a;
        }
        List listJ = CollectionsKt.j();
        u3.f fVarF2 = connection.F2(b());
        try {
            for (T t10 : collection) {
                if (t10 != null) {
                    a(fVarF2, t10);
                    fVarF2.y2();
                    fVarF2.reset();
                    ((ListBuilder) listJ).add(Long.valueOf(androidx.room.util.p.a(connection)));
                } else {
                    ((ListBuilder) listJ).add(-1L);
                }
            }
            Unit unit = Unit.f107790a;
            AutoCloseableKt.c(fVarF2, null);
            return CollectionsKt.b(listJ);
        } finally {
        }
    }

    @qd.l
    public final List<Long> l(@qd.l u3.c connection, @qd.m T[] tArr) {
        Intrinsics.p(connection, "connection");
        if (tArr == null) {
            return EmptyList.f107855a;
        }
        List listJ = CollectionsKt.j();
        u3.f fVarF2 = connection.F2(b());
        try {
            for (T t10 : tArr) {
                if (t10 != null) {
                    a(fVarF2, t10);
                    fVarF2.y2();
                    fVarF2.reset();
                    ((ListBuilder) listJ).add(Long.valueOf(androidx.room.util.p.a(connection)));
                } else {
                    ((ListBuilder) listJ).add(-1L);
                }
            }
            Unit unit = Unit.f107790a;
            AutoCloseableKt.c(fVarF2, null);
            return CollectionsKt.b(listJ);
        } finally {
        }
    }
}