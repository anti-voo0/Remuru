package androidx.room;

import android.database.sqlite.SQLiteConstraintException;
import androidx.annotation.c1;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.collections.CollectionsKt;
import kotlin.collections.builders.ListBuilder;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: EntityUpsertionAdapter.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010\u001c\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0016\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u000b\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B#\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00028\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0013\u001a\u00020\u000b2\u000e\u0010\u0012\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u001b\u0010\u0016\u001a\u00020\u000b2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u0015¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u000e\u001a\u00028\u0000¢\u0006\u0004\b\u0019\u0010\u001aJ\u001d\u0010\u001c\u001a\u00020\u001b2\u000e\u0010\u0012\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0011¢\u0006\u0004\b\u001c\u0010\u001dJ\u001b\u0010\u001f\u001a\u00020\u001b2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u001e¢\u0006\u0004\b\u001f\u0010 J#\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00180!2\u000e\u0010\u0012\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0011¢\u0006\u0004\b\"\u0010#J!\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00180!2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u001e¢\u0006\u0004\b$\u0010%J%\u0010&\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00180\u00112\u000e\u0010\u0012\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0011¢\u0006\u0004\b&\u0010'J#\u0010(\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00180\u00112\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u001e¢\u0006\u0004\b(\u0010)R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010*R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010+¨\u0006,"}, d2 = {"Landroidx/room/c0;", "T", "", "Landroidx/room/a0;", "insertionAdapter", "Landroidx/room/y;", "updateAdapter", "<init>", "(Landroidx/room/a0;Landroidx/room/y;)V", "Landroid/database/sqlite/SQLiteConstraintException;", "ex", "", "a", "(Landroid/database/sqlite/SQLiteConstraintException;)V", "entity", "c", "(Ljava/lang/Object;)V", "", "entities", "d", "([Ljava/lang/Object;)V", "", "b", "(Ljava/lang/Iterable;)V", "", "e", "(Ljava/lang/Object;)J", "", "g", "([Ljava/lang/Object;)[J", "", "f", "(Ljava/util/Collection;)[J", "", "k", "([Ljava/lang/Object;)Ljava/util/List;", "j", "(Ljava/util/Collection;)Ljava/util/List;", "i", "([Ljava/lang/Object;)[Ljava/lang/Long;", "h", "(Ljava/util/Collection;)[Ljava/lang/Long;", "Landroidx/room/a0;", "Landroidx/room/y;", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Deprecated(message = "No longer used by generated code.", replaceWith = @ReplaceWith(expression = "EntityUpsertAdapter", imports = {}))
@androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
@SourceDebugExtension({"SMAP\nEntityUpsertionAdapter.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EntityUpsertionAdapter.android.kt\nandroidx/room/EntityUpsertionAdapter\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,217:1\n13472#2,2:218\n13472#2,2:222\n1869#3,2:220\n1869#3,2:224\n*S KotlinDebug\n*F\n+ 1 EntityUpsertionAdapter.android.kt\nandroidx/room/EntityUpsertionAdapter\n*L\n73#1:218,2\n145#1:222,2\n84#1:220,2\n159#1:224,2\n*E\n"})
public final class c0<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final a0<T> f62033a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final y<T> f62034b;

    public c0(@qd.l a0<T> insertionAdapter, @qd.l y<T> updateAdapter) {
        Intrinsics.p(insertionAdapter, "insertionAdapter");
        Intrinsics.p(updateAdapter, "updateAdapter");
        this.f62033a = insertionAdapter;
        this.f62034b = updateAdapter;
    }

    private final void a(SQLiteConstraintException sQLiteConstraintException) {
        String message = sQLiteConstraintException.getMessage();
        if (message == null) {
            throw sQLiteConstraintException;
        }
        if (!StringsKt.k3(message, "unique", true) && !StringsKt.n3(message, "2067", false, 2, null) && !StringsKt.n3(message, "1555", false, 2, null)) {
            throw sQLiteConstraintException;
        }
    }

    public final void b(@qd.l Iterable<? extends T> entities) {
        Intrinsics.p(entities, "entities");
        for (T t10 : entities) {
            try {
                this.f62033a.l(t10);
            } catch (SQLiteConstraintException e10) {
                a(e10);
                this.f62034b.k(t10);
            }
        }
    }

    public final void c(T t10) {
        try {
            this.f62033a.l(t10);
        } catch (SQLiteConstraintException e10) {
            a(e10);
            this.f62034b.k(t10);
        }
    }

    public final void d(@qd.l T[] entities) {
        Intrinsics.p(entities, "entities");
        for (T t10 : entities) {
            try {
                this.f62033a.l(t10);
            } catch (SQLiteConstraintException e10) {
                a(e10);
                this.f62034b.k(t10);
            }
        }
    }

    public final long e(T t10) {
        try {
            return this.f62033a.n(t10);
        } catch (SQLiteConstraintException e10) {
            a(e10);
            this.f62034b.k(t10);
            return -1L;
        }
    }

    @qd.l
    public final long[] f(@qd.l Collection<? extends T> entities) {
        long jN;
        Intrinsics.p(entities, "entities");
        Iterator<? extends T> it = entities.iterator();
        int size = entities.size();
        long[] jArr = new long[size];
        for (int i10 = 0; i10 < size; i10++) {
            T next = it.next();
            try {
                jN = this.f62033a.n(next);
            } catch (SQLiteConstraintException e10) {
                a(e10);
                this.f62034b.k(next);
                jN = -1;
            }
            jArr[i10] = jN;
        }
        return jArr;
    }

    @qd.l
    public final long[] g(@qd.l T[] entities) {
        long jN;
        Intrinsics.p(entities, "entities");
        int length = entities.length;
        long[] jArr = new long[length];
        for (int i10 = 0; i10 < length; i10++) {
            try {
                jN = this.f62033a.n(entities[i10]);
            } catch (SQLiteConstraintException e10) {
                a(e10);
                this.f62034b.k(entities[i10]);
                jN = -1;
            }
            jArr[i10] = jN;
        }
        return jArr;
    }

    @qd.l
    public final Long[] h(@qd.l Collection<? extends T> entities) {
        long jN;
        Intrinsics.p(entities, "entities");
        Iterator<? extends T> it = entities.iterator();
        int size = entities.size();
        Long[] lArr = new Long[size];
        for (int i10 = 0; i10 < size; i10++) {
            T next = it.next();
            try {
                jN = this.f62033a.n(next);
            } catch (SQLiteConstraintException e10) {
                a(e10);
                this.f62034b.k(next);
                jN = -1;
            }
            lArr[i10] = Long.valueOf(jN);
        }
        return lArr;
    }

    @qd.l
    public final Long[] i(@qd.l T[] entities) {
        long jN;
        Intrinsics.p(entities, "entities");
        int length = entities.length;
        Long[] lArr = new Long[length];
        for (int i10 = 0; i10 < length; i10++) {
            try {
                jN = this.f62033a.n(entities[i10]);
            } catch (SQLiteConstraintException e10) {
                a(e10);
                this.f62034b.k(entities[i10]);
                jN = -1;
            }
            lArr[i10] = Long.valueOf(jN);
        }
        return lArr;
    }

    @qd.l
    public final List<Long> j(@qd.l Collection<? extends T> entities) {
        Intrinsics.p(entities, "entities");
        List listJ = CollectionsKt.j();
        for (T t10 : entities) {
            try {
                ((ListBuilder) listJ).add(Long.valueOf(this.f62033a.n(t10)));
            } catch (SQLiteConstraintException e10) {
                a(e10);
                this.f62034b.k(t10);
                ((ListBuilder) listJ).add(-1L);
            }
        }
        return CollectionsKt.b(listJ);
    }

    @qd.l
    public final List<Long> k(@qd.l T[] entities) {
        Intrinsics.p(entities, "entities");
        List listJ = CollectionsKt.j();
        for (T t10 : entities) {
            try {
                ((ListBuilder) listJ).add(Long.valueOf(this.f62033a.n(t10)));
            } catch (SQLiteConstraintException e10) {
                a(e10);
                this.f62034b.k(t10);
                ((ListBuilder) listJ).add(-1L);
            }
        }
        return CollectionsKt.b(listJ);
    }
}