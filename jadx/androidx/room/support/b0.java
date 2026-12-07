package androidx.room.support;

import androidx.room.u1;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.r0;
import v3.e;

/* JADX INFO: compiled from: QueryInterceptorOpenHelperFactory.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0002\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u000eR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Landroidx/room/support/b0;", "Lv3/e$c;", "delegate", "Lkotlinx/coroutines/r0;", "queryCallbackScope", "Landroidx/room/u1$g;", "queryCallback", "<init>", "(Lv3/e$c;Lkotlinx/coroutines/r0;Landroidx/room/u1$g;)V", "Lv3/e$b;", "configuration", "Lv3/e;", "a", "(Lv3/e$b;)Lv3/e;", "Lv3/e$c;", "b", "Lkotlinx/coroutines/r0;", "c", "Landroidx/room/u1$g;", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class b0 implements e.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final e.c f62636a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final r0 f62637b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final u1.g f62638c;

    public b0(@qd.l e.c delegate, @qd.l r0 queryCallbackScope, @qd.l u1.g queryCallback) {
        Intrinsics.p(delegate, "delegate");
        Intrinsics.p(queryCallbackScope, "queryCallbackScope");
        Intrinsics.p(queryCallback, "queryCallback");
        this.f62636a = delegate;
        this.f62637b = queryCallbackScope;
        this.f62638c = queryCallback;
    }

    @Override // v3.e.c
    @qd.l
    public v3.e a(@qd.l e.b configuration) {
        Intrinsics.p(configuration, "configuration");
        return new a0(this.f62636a.a(configuration), this.f62637b, this.f62638c);
    }
}