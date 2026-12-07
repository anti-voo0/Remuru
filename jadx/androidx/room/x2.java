package androidx.room;

import androidx.room.v2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Transactor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u001c\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0086@¢\u0006\u0004\b\u0004\u0010\u0005\u001aI\u0010\u000e\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0006*\u00020\u00072-\u0010\r\u001a)\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\t\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\b¢\u0006\u0002\b\fH\u0086@¢\u0006\u0004\b\u000e\u0010\u000f\u001aI\u0010\u0010\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0006*\u00020\u00072-\u0010\r\u001a)\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\t\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\b¢\u0006\u0002\b\fH\u0086@¢\u0006\u0004\b\u0010\u0010\u000f\u001aI\u0010\u0011\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0006*\u00020\u00072-\u0010\r\u001a)\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\t\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\b¢\u0006\u0002\b\fH\u0086@¢\u0006\u0004\b\u0011\u0010\u000f¨\u0006\u0012"}, d2 = {"Landroidx/room/b1;", "", "sql", "", "d", "(Landroidx/room/b1;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "R", "Landroidx/room/v2;", "Lkotlin/Function2;", "Landroidx/room/u2;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "block", "b", "(Landroidx/room/v2;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "f", "c", "room-runtime"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class x2 {
    @qd.m
    public static final <R> Object b(@qd.l v2 v2Var, @qd.l Function2<? super u2<R>, ? super Continuation<? super R>, ? extends Object> function2, @qd.l Continuation<? super R> continuation) {
        return v2Var.d(v2.a.DEFERRED, function2, continuation);
    }

    @qd.m
    public static final <R> Object c(@qd.l v2 v2Var, @qd.l Function2<? super u2<R>, ? super Continuation<? super R>, ? extends Object> function2, @qd.l Continuation<? super R> continuation) {
        return v2Var.d(v2.a.EXCLUSIVE, function2, continuation);
    }

    @qd.m
    public static final Object d(@qd.l b1 b1Var, @qd.l String str, @qd.l Continuation<? super Unit> continuation) {
        Object objC = b1Var.c(str, new w2(), continuation);
        return objC == CoroutineSingletons.COROUTINE_SUSPENDED ? objC : Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean e(u3.f it) {
        Intrinsics.p(it, "it");
        return it.y2();
    }

    @qd.m
    public static final <R> Object f(@qd.l v2 v2Var, @qd.l Function2<? super u2<R>, ? super Continuation<? super R>, ? extends Object> function2, @qd.l Continuation<? super R> continuation) {
        return v2Var.d(v2.a.IMMEDIATE, function2, continuation);
    }
}