package androidx.room.util;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.annotation.c1;
import androidx.room.b1;
import androidx.room.u1;
import java.io.File;
import java.io.IOException;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"androidx/room/util/d", "androidx/room/util/e"}, d2 = {}, k = 4, mv = {2, 1, 0}, xi = 48)
public final class c {
    @Deprecated(message = "Use constructor", replaceWith = @ReplaceWith(expression = "CancellationSignal()", imports = {"android.os.CancellationSignal"}))
    @qd.l
    @c1({c1.a.LIBRARY_GROUP_PREFIX})
    public static final CancellationSignal a() {
        return new CancellationSignal();
    }

    @c1({c1.a.LIBRARY_GROUP_PREFIX})
    public static final void b(@qd.l u3.c cVar) {
        d.a(cVar);
    }

    @Deprecated(message = "Replaced by dropFtsSyncTriggers(connection: SQLiteConnection)")
    @c1({c1.a.LIBRARY_GROUP_PREFIX})
    public static final void c(@qd.l v3.d dVar) {
        e.c(dVar);
    }

    @c1({c1.a.LIBRARY_GROUP_PREFIX})
    public static final void d(@qd.l u3.c cVar, @qd.l String str) {
        d.b(cVar, str);
    }

    @c1({c1.a.LIBRARY_GROUP_PREFIX})
    public static final void e(@qd.l v3.d dVar, @qd.l String str) {
        e.d(dVar, str);
    }

    @qd.m
    public static final Object f(@qd.l u1 u1Var, boolean z10, @qd.l Continuation<? super CoroutineContext> continuation) {
        return e.e(u1Var, z10, continuation);
    }

    @qd.m
    public static final <R> Object g(@qd.l u1 u1Var, boolean z10, boolean z11, @qd.l Function2<? super b1, ? super Continuation<? super R>, ? extends Object> function2, @qd.l Continuation<? super R> continuation) {
        return d.c(u1Var, z10, z11, function2, continuation);
    }

    @c1({c1.a.LIBRARY_GROUP_PREFIX})
    public static final <R> R h(@qd.l u1 u1Var, boolean z10, boolean z11, @qd.l Function1<? super u3.c, ? extends R> function1) {
        return (R) e.f(u1Var, z10, z11, function1);
    }

    @qd.m
    @c1({c1.a.LIBRARY_GROUP_PREFIX})
    public static final <R> Object i(@qd.l u1 u1Var, @qd.l Function1<? super Continuation<? super R>, ? extends Object> function1, @qd.l Continuation<? super R> continuation) {
        return e.g(u1Var, function1, continuation);
    }

    @qd.m
    @c1({c1.a.LIBRARY_GROUP_PREFIX})
    public static final <R> Object j(@qd.l u1 u1Var, boolean z10, boolean z11, @qd.l Function1<? super u3.c, ? extends R> function1, @qd.l Continuation<? super R> continuation) {
        return e.h(u1Var, z10, z11, function1, continuation);
    }

    @Deprecated(message = "This is only used in the generated code and shouldn't be called directly.")
    @qd.l
    @c1({c1.a.LIBRARY_GROUP_PREFIX})
    public static final Cursor k(@qd.l u1 u1Var, @qd.l v3.g gVar, boolean z10) {
        return e.i(u1Var, gVar, z10);
    }

    @qd.l
    @c1({c1.a.LIBRARY_GROUP_PREFIX})
    public static final Cursor l(@qd.l u1 u1Var, @qd.l v3.g gVar, boolean z10, @qd.m CancellationSignal cancellationSignal) {
        return e.j(u1Var, gVar, z10, cancellationSignal);
    }

    @c1({c1.a.LIBRARY_GROUP_PREFIX})
    public static final int m(@qd.l File file) throws IOException {
        return e.k(file);
    }

    @qd.l
    @c1({c1.a.LIBRARY_GROUP_PREFIX})
    public static final u3.c n(@qd.l v3.d dVar) {
        return e.l(dVar);
    }
}