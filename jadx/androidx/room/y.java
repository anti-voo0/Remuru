package androidx.room;

import androidx.annotation.c1;
import java.util.Iterator;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: EntityDeletionOrUpdateAdapter.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u001c\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0003\b'\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H$¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00028\u0000H$¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0011\u001a\u00020\u00102\u0006\u0010\f\u001a\u00028\u0000¢\u0006\u0004\b\u0011\u0010\u0012J\u001b\u0010\u0015\u001a\u00020\u00102\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u0018\u001a\u00020\u00102\u000e\u0010\u0014\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0017¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Landroidx/room/y;", "T", "Landroidx/room/o2;", "Landroidx/room/u1;", "database", "<init>", "(Landroidx/room/u1;)V", "", "e", "()Ljava/lang/String;", "Lv3/i;", "statement", "entity", "", "j", "(Lv3/i;Ljava/lang/Object;)V", "", "k", "(Ljava/lang/Object;)I", "", "entities", "l", "(Ljava/lang/Iterable;)I", "", "m", "([Ljava/lang/Object;)I", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Deprecated(message = "No longer used by generated code.", replaceWith = @ReplaceWith(expression = "EntityDeleteOrUpdateAdapter", imports = {}))
@androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
@SourceDebugExtension({"SMAP\nEntityDeletionOrUpdateAdapter.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EntityDeletionOrUpdateAdapter.android.kt\nandroidx/room/EntityDeletionOrUpdateAdapter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,105:1\n1869#2,2:106\n13472#3,2:108\n*S KotlinDebug\n*F\n+ 1 EntityDeletionOrUpdateAdapter.android.kt\nandroidx/room/EntityDeletionOrUpdateAdapter\n*L\n75#1:106,2\n95#1:108,2\n*E\n"})
public abstract class y<T> extends o2 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(@qd.l u1 database) {
        super(database);
        Intrinsics.p(database, "database");
    }

    @Override // androidx.room.o2
    @qd.l
    protected abstract String e();

    protected abstract void j(@qd.l v3.i iVar, T t10);

    public final int k(T t10) {
        v3.i iVarB = b();
        try {
            j(iVarB, t10);
            return iVarB.D0();
        } finally {
            h(iVarB);
        }
    }

    public final int l(@qd.l Iterable<? extends T> entities) {
        Intrinsics.p(entities, "entities");
        v3.i iVarB = b();
        try {
            Iterator<? extends T> it = entities.iterator();
            int iD0 = 0;
            while (it.hasNext()) {
                j(iVarB, it.next());
                iD0 += iVarB.D0();
            }
            return iD0;
        } finally {
            h(iVarB);
        }
    }

    public final int m(@qd.l T[] entities) {
        Intrinsics.p(entities, "entities");
        v3.i iVarB = b();
        try {
            int iD0 = 0;
            for (T t10 : entities) {
                j(iVarB, t10);
                iD0 += iVarB.D0();
            }
            return iD0;
        } finally {
            h(iVarB);
        }
    }
}