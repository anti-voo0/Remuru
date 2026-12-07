package androidx.room.util;

import androidx.annotation.c1;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: StatementUtil.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0004\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001b\u0010\u0007\u001a\u00020\u0004*\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0007\u0010\u0006\u001a\u001f\u0010\b\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\b\u0010\u0006\u001a-\u0010\u000e\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u00002\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lu3/f;", "stmt", "", "name", "", "c", "(Lu3/f;Ljava/lang/String;)I", "a", "b", "statement", "", "columnNames", "", "mapping", "d", "(Lu3/f;[Ljava/lang/String;[I)Lu3/f;", "room-runtime"}, k = 5, mv = {2, 1, 0}, xi = 48, xs = "androidx/room/util/SQLiteStatementUtil")
@SourceDebugExtension({"SMAP\nStatementUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StatementUtil.kt\nandroidx/room/util/SQLiteStatementUtil__StatementUtilKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,112:1\n1#2:113\n*E\n"})
final /* synthetic */ class s {
    public static final int a(@qd.l u3.f fVar, @qd.l String name) {
        Intrinsics.p(fVar, "<this>");
        Intrinsics.p(name, "name");
        if (fVar instanceof k) {
            return ((k) fVar).getColumnIndex(name);
        }
        int columnCount = fVar.getColumnCount();
        for (int i10 = 0; i10 < columnCount; i10++) {
            if (name.equals(fVar.getColumnName(i10))) {
                return i10;
            }
        }
        return -1;
    }

    @c1({c1.a.LIBRARY_GROUP_PREFIX})
    public static final int b(@qd.l u3.f stmt, @qd.l String name) {
        Intrinsics.p(stmt, "stmt");
        Intrinsics.p(name, "name");
        return t.a(stmt, name);
    }

    @c1({c1.a.LIBRARY_GROUP_PREFIX})
    public static final int c(@qd.l u3.f stmt, @qd.l String name) {
        Intrinsics.p(stmt, "stmt");
        Intrinsics.p(name, "name");
        int iA = t.a(stmt, name);
        if (iA >= 0) {
            return iA;
        }
        int columnCount = stmt.getColumnCount();
        ArrayList arrayList = new ArrayList(columnCount);
        for (int i10 = 0; i10 < columnCount; i10++) {
            arrayList.add(stmt.getColumnName(i10));
        }
        throw new IllegalArgumentException("Column '" + name + "' does not exist. Available columns: [" + CollectionsKt.r3(arrayList, null, null, null, 0, null, null, 63, null) + ']');
    }

    @qd.l
    @c1({c1.a.LIBRARY_GROUP_PREFIX})
    public static final u3.f d(@qd.l u3.f statement, @qd.l String[] columnNames, @qd.l int[] mapping) {
        Intrinsics.p(statement, "statement");
        Intrinsics.p(columnNames, "columnNames");
        Intrinsics.p(mapping, "mapping");
        return new k(statement, columnNames, mapping);
    }
}