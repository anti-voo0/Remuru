package androidx.room.paging.util;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.annotation.c1;
import androidx.paging.w3;
import androidx.paging.y3;
import androidx.room.h2;
import androidx.room.j2;
import androidx.room.u1;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import qd.l;
import qd.m;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"androidx/room/paging/util/b", "androidx/room/paging/util/d"}, d2 = {}, k = 4, mv = {2, 1, 0}, xi = 48)
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @c1({c1.a.LIBRARY_GROUP})
    public static final int f62564a = -1;

    @m
    @c1({c1.a.LIBRARY_GROUP})
    public static final <Value> Integer a(@l y3<Integer, Value> y3Var) {
        return b.a(y3Var);
    }

    @l
    @c1({c1.a.LIBRARY_GROUP})
    public static final w3.b<Object, Object> b() {
        return d.a();
    }

    @c1({c1.a.LIBRARY_GROUP})
    public static final int c(@l w3.a<Integer> aVar, int i10) {
        return b.b(aVar, i10);
    }

    @c1({c1.a.LIBRARY_GROUP})
    public static final int d(@l w3.a<Integer> aVar, int i10, int i11) {
        return b.c(aVar, i10, i11);
    }

    @l
    @c1({c1.a.LIBRARY_GROUP})
    public static final <Value> w3.b<Integer, Value> e(@l w3.a<Integer> aVar, @l j2 j2Var, @l u1 u1Var, int i10, @m CancellationSignal cancellationSignal, @l Function1<? super Cursor, ? extends List<? extends Value>> function1) {
        return d.b(aVar, j2Var, u1Var, i10, cancellationSignal, function1);
    }

    @m
    @c1({c1.a.LIBRARY_GROUP})
    public static final <Value> Object f(@l w3.a<Integer> aVar, @l h2 h2Var, int i10, @l Function3<? super h2, ? super Integer, ? super Continuation<? super List<? extends Value>>, ? extends Object> function3, @l Continuation<? super w3.b<Integer, Value>> continuation) {
        return b.d(aVar, h2Var, i10, function3, continuation);
    }

    @c1({c1.a.LIBRARY_GROUP})
    public static final int h(@l j2 j2Var, @l u1 u1Var) {
        return d.d(j2Var, u1Var);
    }

    @m
    @c1({c1.a.LIBRARY_GROUP})
    public static final Object i(@l h2 h2Var, @l u1 u1Var, @l Continuation<? super Integer> continuation) {
        return b.e(h2Var, u1Var, continuation);
    }
}