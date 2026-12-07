package androidx.room;

import java.util.Set;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"androidx/room/x1", "androidx/room/y1"}, d2 = {}, k = 4, mv = {2, 1, 0}, xi = 48)
public final class w1 {
    @qd.m
    public static final <R> Object a(@qd.l u1 u1Var, @qd.l Function1<? super Continuation<? super R>, ? extends Object> function1, @qd.l Continuation<? super R> continuation) {
        return y1.c(u1Var, function1, continuation);
    }

    @Deprecated(message = "Replaced by equivalent API in InvalidationTracker.", replaceWith = @ReplaceWith(expression = "this.invalidationTracker.createFlow(*tables)", imports = {}))
    @qd.l
    public static final kotlinx.coroutines.flow.i<Set<String>> b(@qd.l u1 u1Var, @qd.l String[] strArr, boolean z10) {
        return y1.e(u1Var, strArr, z10);
    }

    @qd.m
    public static final <R> Object d(@qd.l u1 u1Var, @qd.l Function2<? super v2, ? super Continuation<? super R>, ? extends Object> function2, @qd.l Continuation<? super R> continuation) {
        return x1.a(u1Var, function2, continuation);
    }

    @qd.m
    public static final <R> Object e(@qd.l u1 u1Var, @qd.l Function2<? super v2, ? super Continuation<? super R>, ? extends Object> function2, @qd.l Continuation<? super R> continuation) {
        return x1.b(u1Var, function2, continuation);
    }

    public static final void f(@qd.l u1 u1Var, @qd.l p pVar) {
        x1.c(u1Var, pVar);
    }

    public static final void g(@qd.l Set<Integer> set, @qd.l Set<Integer> set2) {
        x1.d(set, set2);
    }

    public static final void h(@qd.l u1 u1Var, @qd.l p pVar) {
        x1.e(u1Var, pVar);
    }

    @qd.m
    public static final <R> Object i(@qd.l u1 u1Var, @qd.l Function1<? super Continuation<? super R>, ? extends Object> function1, @qd.l Continuation<? super R> continuation) {
        return y1.h(u1Var, function1, continuation);
    }

    @qd.m
    public static final <R> Object j(@qd.l u1 u1Var, @qd.l Function1<? super Continuation<? super R>, ? extends Object> function1, @qd.l Continuation<? super R> continuation) {
        return y1.i(u1Var, function1, continuation);
    }
}