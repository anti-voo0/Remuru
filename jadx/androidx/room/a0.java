package androidx.room;

import androidx.annotation.c1;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.collections.CollectionsKt;
import kotlin.collections.builders.ListBuilder;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: EntityInsertionAdapter.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010\u001c\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\u0010\u0016\n\u0002\b\b\n\u0002\u0010 \n\u0002\b\u0005\b'\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00028\u0000H$¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\r\u001a\u00020\n2\u0006\u0010\t\u001a\u00028\u0000¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0011\u001a\u00020\n2\u000e\u0010\u0010\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u001b\u0010\u0014\u001a\u00020\n2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0017\u001a\u00020\u00162\u0006\u0010\t\u001a\u00028\u0000¢\u0006\u0004\b\u0017\u0010\u0018J\u001b\u0010\u001b\u001a\u00020\u001a2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\u001d\u0010\u001d\u001a\u00020\u001a2\u000e\u0010\u0010\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u000f¢\u0006\u0004\b\u001d\u0010\u001eJ#\u0010\u001f\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00160\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u0019¢\u0006\u0004\b\u001f\u0010 J%\u0010!\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00160\u000f2\u000e\u0010\u0010\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u000f¢\u0006\u0004\b!\u0010\"J#\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00160#2\u000e\u0010\u0010\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u000f¢\u0006\u0004\b$\u0010%J!\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00160#2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u0019¢\u0006\u0004\b&\u0010'¨\u0006("}, d2 = {"Landroidx/room/a0;", "T", "Landroidx/room/o2;", "Landroidx/room/u1;", "database", "<init>", "(Landroidx/room/u1;)V", "Lv3/i;", "statement", "entity", "", "j", "(Lv3/i;Ljava/lang/Object;)V", "l", "(Ljava/lang/Object;)V", "", "entities", "m", "([Ljava/lang/Object;)V", "", "k", "(Ljava/lang/Iterable;)V", "", "n", "(Ljava/lang/Object;)J", "", "", "o", "(Ljava/util/Collection;)[J", "p", "([Ljava/lang/Object;)[J", "q", "(Ljava/util/Collection;)[Ljava/lang/Long;", "r", "([Ljava/lang/Object;)[Ljava/lang/Long;", "", "t", "([Ljava/lang/Object;)Ljava/util/List;", "s", "(Ljava/util/Collection;)Ljava/util/List;", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Deprecated(message = "No longer used by generated code.", replaceWith = @ReplaceWith(expression = "EntityInsertAdapter", imports = {}))
@androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
@SourceDebugExtension({"SMAP\nEntityInsertionAdapter.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EntityInsertionAdapter.android.kt\nandroidx/room/EntityInsertionAdapter\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,232:1\n13472#2,2:233\n13537#2,3:240\n13472#2,2:243\n1869#3,2:235\n1878#3,3:237\n1869#3,2:245\n*S KotlinDebug\n*F\n+ 1 EntityInsertionAdapter.android.kt\nandroidx/room/EntityInsertionAdapter\n*L\n66#1:233,2\n138#1:240,3\n202#1:243,2\n83#1:235,2\n118#1:237,3\n222#1:245,2\n*E\n"})
public abstract class a0<T> extends o2 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(@qd.l u1 database) {
        super(database);
        Intrinsics.p(database, "database");
    }

    protected abstract void j(@qd.l v3.i iVar, T t10);

    public final void k(@qd.l Iterable<? extends T> entities) {
        Intrinsics.p(entities, "entities");
        v3.i iVarB = b();
        try {
            Iterator<? extends T> it = entities.iterator();
            while (it.hasNext()) {
                j(iVarB, it.next());
                iVarB.O3();
            }
        } finally {
            h(iVarB);
        }
    }

    public final void l(T t10) {
        v3.i iVarB = b();
        try {
            j(iVarB, t10);
            iVarB.O3();
        } finally {
            h(iVarB);
        }
    }

    public final void m(@qd.l T[] entities) {
        Intrinsics.p(entities, "entities");
        v3.i iVarB = b();
        try {
            for (T t10 : entities) {
                j(iVarB, t10);
                iVarB.O3();
            }
        } finally {
            h(iVarB);
        }
    }

    public final long n(T t10) {
        v3.i iVarB = b();
        try {
            j(iVarB, t10);
            return iVarB.O3();
        } finally {
            h(iVarB);
        }
    }

    @qd.l
    public final long[] o(@qd.l Collection<? extends T> entities) {
        Intrinsics.p(entities, "entities");
        v3.i iVarB = b();
        try {
            long[] jArr = new long[entities.size()];
            int i10 = 0;
            for (T t10 : entities) {
                int i11 = i10 + 1;
                if (i10 < 0) {
                    CollectionsKt.b0();
                    throw null;
                }
                j(iVarB, t10);
                jArr[i10] = iVarB.O3();
                i10 = i11;
            }
            h(iVarB);
            return jArr;
        } catch (Throwable th) {
            h(iVarB);
            throw th;
        }
    }

    @qd.l
    public final long[] p(@qd.l T[] entities) {
        Intrinsics.p(entities, "entities");
        v3.i iVarB = b();
        try {
            long[] jArr = new long[entities.length];
            int length = entities.length;
            int i10 = 0;
            int i11 = 0;
            while (i10 < length) {
                int i12 = i11 + 1;
                j(iVarB, entities[i10]);
                jArr[i11] = iVarB.O3();
                i10++;
                i11 = i12;
            }
            return jArr;
        } finally {
            h(iVarB);
        }
    }

    @qd.l
    public final Long[] q(@qd.l Collection<? extends T> entities) {
        Intrinsics.p(entities, "entities");
        v3.i iVarB = b();
        Iterator<? extends T> it = entities.iterator();
        try {
            int size = entities.size();
            Long[] lArr = new Long[size];
            for (int i10 = 0; i10 < size; i10++) {
                j(iVarB, it.next());
                lArr[i10] = Long.valueOf(iVarB.O3());
            }
            return lArr;
        } finally {
            h(iVarB);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @qd.l
    public final Long[] r(@qd.l T[] entities) {
        Intrinsics.p(entities, "entities");
        v3.i iVarB = b();
        Iterator itA = ArrayIteratorKt.a(entities);
        try {
            int length = entities.length;
            Long[] lArr = new Long[length];
            for (int i10 = 0; i10 < length; i10++) {
                j(iVarB, itA.next());
                lArr[i10] = Long.valueOf(iVarB.O3());
            }
            return lArr;
        } finally {
            h(iVarB);
        }
    }

    @qd.l
    public final List<Long> s(@qd.l Collection<? extends T> entities) {
        Intrinsics.p(entities, "entities");
        v3.i iVarB = b();
        try {
            List listJ = CollectionsKt.j();
            Iterator<T> it = entities.iterator();
            while (it.hasNext()) {
                j(iVarB, it.next());
                ((ListBuilder) listJ).add(Long.valueOf(iVarB.O3()));
            }
            List<Long> listB = CollectionsKt.b(listJ);
            h(iVarB);
            return listB;
        } catch (Throwable th) {
            h(iVarB);
            throw th;
        }
    }

    @qd.l
    public final List<Long> t(@qd.l T[] entities) {
        Intrinsics.p(entities, "entities");
        v3.i iVarB = b();
        try {
            List listJ = CollectionsKt.j();
            for (T t10 : entities) {
                j(iVarB, t10);
                ((ListBuilder) listJ).add(Long.valueOf(iVarB.O3()));
            }
            List<Long> listB = CollectionsKt.b(listJ);
            h(iVarB);
            return listB;
        } catch (Throwable th) {
            h(iVarB);
            throw th;
        }
    }
}