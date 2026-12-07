package androidx.room;

import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;
import java.util.concurrent.Callable;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InvalidationLiveDataContainer.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010#\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005JA\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e\"\u0004\b\u0000\u0010\u00062\u000e\u0010\t\u001a\n\u0012\u0006\b\u0001\u0012\u00020\b0\u00072\u0006\u0010\u000b\u001a\u00020\n2\u000e\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\f¢\u0006\u0004\b\u000f\u0010\u0010JG\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e\"\u0004\b\u0000\u0010\u00062\u000e\u0010\t\u001a\n\u0012\u0006\b\u0001\u0012\u00020\b0\u00072\u0006\u0010\u000b\u001a\u00020\n2\u0014\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0012\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0011¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0018\u001a\u00020\u00172\n\u0010\u0016\u001a\u0006\u0012\u0002\b\u00030\u000e¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001a\u001a\u00020\u00172\n\u0010\u0016\u001a\u0006\u0012\u0002\b\u00030\u000e¢\u0006\u0004\b\u001a\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u001bR$\u0010 \u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000e0\u001c8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006!"}, d2 = {"Landroidx/room/o0;", "", "Landroidx/room/u1;", "database", "<init>", "(Landroidx/room/u1;)V", "T", "", "", "tableNames", "", "inTransaction", "Ljava/util/concurrent/Callable;", "callableFunction", "Landroidx/lifecycle/v0;", "a", "([Ljava/lang/String;ZLjava/util/concurrent/Callable;)Landroidx/lifecycle/v0;", "Lkotlin/Function1;", "Lu3/c;", "lambdaFunction", "b", "([Ljava/lang/String;ZLkotlin/jvm/functions/Function1;)Landroidx/lifecycle/v0;", "liveData", "", "d", "(Landroidx/lifecycle/v0;)V", "e", "Landroidx/room/u1;", "", "Ljava/util/Set;", "c", "()Ljava/util/Set;", "liveDataSet", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final u1 f62471a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final Set<androidx.lifecycle.v0<?>> f62472b;

    public o0(@qd.l u1 database) {
        Intrinsics.p(database, "database");
        this.f62471a = database;
        Set<androidx.lifecycle.v0<?>> setNewSetFromMap = Collections.newSetFromMap(new IdentityHashMap());
        Intrinsics.o(setNewSetFromMap, "newSetFromMap(...)");
        this.f62472b = setNewSetFromMap;
    }

    @qd.l
    public final <T> androidx.lifecycle.v0<T> a(@qd.l String[] tableNames, boolean z10, @qd.l Callable<T> callableFunction) {
        Intrinsics.p(tableNames, "tableNames");
        Intrinsics.p(callableFunction, "callableFunction");
        return new n1(this.f62471a, this, z10, tableNames, callableFunction);
    }

    @qd.l
    public final <T> androidx.lifecycle.v0<T> b(@qd.l String[] tableNames, boolean z10, @qd.l Function1<? super u3.c, ? extends T> lambdaFunction) {
        Intrinsics.p(tableNames, "tableNames");
        Intrinsics.p(lambdaFunction, "lambdaFunction");
        return new a2(this.f62471a, this, z10, tableNames, lambdaFunction);
    }

    @qd.l
    public final Set<androidx.lifecycle.v0<?>> c() {
        return this.f62472b;
    }

    public final void d(@qd.l androidx.lifecycle.v0<?> liveData) {
        Intrinsics.p(liveData, "liveData");
        this.f62472b.add(liveData);
    }

    public final void e(@qd.l androidx.lifecycle.v0<?> liveData) {
        Intrinsics.p(liveData, "liveData");
        this.f62472b.remove(liveData);
    }
}