package androidx.room.paging.util;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.annotation.c1;
import androidx.paging.w3;
import androidx.room.j2;
import androidx.room.u1;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: RoomPagingUtil.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u001aq\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00028\u00000\u0010\"\b\b\u0000\u0010\u0001*\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0018\u0010\u000f\u001a\u0014\u0012\u0004\u0012\u00020\r\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000e0\fH\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u001f\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u0013\u0010\u0014\"#\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00000\u00108G¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0019"}, d2 = {"", "Value", "Landroidx/paging/w3$a;", "", "params", "Landroidx/room/j2;", "sourceQuery", "Landroidx/room/u1;", "db", "itemCount", "Landroid/os/CancellationSignal;", "cancellationSignal", "Lkotlin/Function1;", "Landroid/database/Cursor;", "", "convertRows", "Landroidx/paging/w3$b;", "b", "(Landroidx/paging/w3$a;Landroidx/room/j2;Landroidx/room/u1;ILandroid/os/CancellationSignal;Lkotlin/jvm/functions/Function1;)Landroidx/paging/w3$b;", "d", "(Landroidx/room/j2;Landroidx/room/u1;)I", "a", "Landroidx/paging/w3$b;", "()Landroidx/paging/w3$b;", "INVALID", "room-paging"}, k = 5, mv = {2, 1, 0}, xi = 48, xs = "androidx/room/paging/util/RoomPagingUtil")
final /* synthetic */ class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    private static final w3.b<Object, Object> f62579a = new w3.b.C0541b(null);

    @l
    @c1({c1.a.LIBRARY_GROUP})
    public static final w3.b<Object, Object> a() {
        return f62579a;
    }

    @l
    @c1({c1.a.LIBRARY_GROUP})
    public static final <Value> w3.b<Integer, Value> b(@l w3.a<Integer> params, @l j2 sourceQuery, @l u1 db2, int i10, @m CancellationSignal cancellationSignal, @l Function1<? super Cursor, ? extends List<? extends Value>> convertRows) {
        Intrinsics.p(params, "params");
        Intrinsics.p(sourceQuery, "sourceQuery");
        Intrinsics.p(db2, "db");
        Intrinsics.p(convertRows, "convertRows");
        Integer num = (Integer) params.a();
        int iIntValue = num != null ? num.intValue() : 0;
        int iB = b.b(params, iIntValue);
        int iC = b.c(params, iIntValue, i10);
        j2 j2VarA = j2.f62379i.a("SELECT * FROM ( " + sourceQuery.b() + " ) LIMIT " + iB + " OFFSET " + iC, sourceQuery.a());
        j2VarA.g(sourceQuery);
        Cursor cursorF0 = db2.f0(j2VarA, cancellationSignal);
        try {
            List<? extends Value> listInvoke = convertRows.invoke(cursorF0);
            cursorF0.close();
            j2VarA.release();
            int size = listInvoke.size() + iC;
            Integer numValueOf = null;
            Integer numValueOf2 = (listInvoke.isEmpty() || listInvoke.size() < iB || size >= i10) ? null : Integer.valueOf(size);
            if (iC > 0 && !listInvoke.isEmpty()) {
                numValueOf = Integer.valueOf(iC);
            }
            return new w3.b.c(listInvoke, numValueOf, numValueOf2, iC, Math.max(0, i10 - size));
        } catch (Throwable th) {
            cursorF0.close();
            j2VarA.release();
            throw th;
        }
    }

    public static w3.b c(w3.a aVar, j2 j2Var, u1 u1Var, int i10, CancellationSignal cancellationSignal, Function1 function1, int i11, Object obj) {
        if ((i11 & 16) != 0) {
            cancellationSignal = null;
        }
        return b(aVar, j2Var, u1Var, i10, cancellationSignal, function1);
    }

    @c1({c1.a.LIBRARY_GROUP})
    public static final int d(@l j2 sourceQuery, @l u1 db2) {
        Intrinsics.p(sourceQuery, "sourceQuery");
        Intrinsics.p(db2, "db");
        j2 j2VarA = j2.f62379i.a("SELECT COUNT(*) FROM ( " + sourceQuery.b() + " )", sourceQuery.a());
        j2VarA.g(sourceQuery);
        Cursor cursorG0 = u1.g0(db2, j2VarA, null, 2, null);
        try {
            if (cursorG0.moveToFirst()) {
                return cursorG0.getInt(0);
            }
            return 0;
        } finally {
            cursorG0.close();
            j2VarA.release();
        }
    }
}