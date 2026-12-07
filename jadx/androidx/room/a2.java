package androidx.room;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RoomTrackingLiveData.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002BE\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u000e\u0010\u000b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\n0\t\u0012\u0014\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00018\u00000\f¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00018\u0000H\u0096@¢\u0006\u0004\b\u0011\u0010\u0012R\"\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00018\u00000\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"Landroidx/room/a2;", "T", "Landroidx/room/k2;", "Landroidx/room/u1;", "database", "Landroidx/room/o0;", "container", "", "inTransaction", "", "", "tableNames", "Lkotlin/Function1;", "Lu3/c;", "lambdaFunction", "<init>", "(Landroidx/room/u1;Landroidx/room/o0;Z[Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "u", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/jvm/functions/Function1;", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class a2<T> extends k2<T> {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @qd.l
    private final Function1<u3.c, T> f62015u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public a2(@qd.l u1 database, @qd.l o0 container, boolean z10, @qd.l String[] tableNames, @qd.l Function1<? super u3.c, ? extends T> lambdaFunction) {
        super(database, container, z10, tableNames, null);
        Intrinsics.p(database, "database");
        Intrinsics.p(container, "container");
        Intrinsics.p(tableNames, "tableNames");
        Intrinsics.p(lambdaFunction, "lambdaFunction");
        this.f62015u = lambdaFunction;
    }

    @Override // androidx.room.k2
    @qd.m
    public Object u(@qd.l Continuation<? super T> continuation) {
        return androidx.room.util.c.j(v(), true, w(), this.f62015u, continuation);
    }
}