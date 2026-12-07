package androidx.room;

import java.util.concurrent.Callable;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RoomTrackingLiveData.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B?\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u000e\u0010\u000b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\n0\t\u0012\u000e\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00018\u0000H\u0096@¢\u0006\u0004\b\u0010\u0010\u0011R\u001c\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, d2 = {"Landroidx/room/n1;", "T", "Landroidx/room/k2;", "Landroidx/room/u1;", "database", "Landroidx/room/o0;", "container", "", "inTransaction", "", "", "tableNames", "Ljava/util/concurrent/Callable;", "callableFunction", "<init>", "(Landroidx/room/u1;Landroidx/room/o0;Z[Ljava/lang/String;Ljava/util/concurrent/Callable;)V", "u", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ljava/util/concurrent/Callable;", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class n1<T> extends k2<T> {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @qd.l
    private final Callable<T> f62469u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n1(@qd.l u1 database, @qd.l o0 container, boolean z10, @qd.l String[] tableNames, @qd.l Callable<T> callableFunction) {
        super(database, container, z10, tableNames, null);
        Intrinsics.p(database, "database");
        Intrinsics.p(container, "container");
        Intrinsics.p(tableNames, "tableNames");
        Intrinsics.p(callableFunction, "callableFunction");
        this.f62469u = callableFunction;
    }

    @Override // androidx.room.k2
    @qd.m
    public Object u(@qd.l Continuation<? super T> continuation) {
        return this.f62469u.call();
    }
}