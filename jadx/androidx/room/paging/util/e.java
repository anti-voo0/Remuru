package androidx.room.paging.util;

import androidx.annotation.c1;
import androidx.room.s0;
import androidx.room.u1;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import qd.l;

/* JADX INFO: compiled from: ThreadSafeInvalidationObserver.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@c1({c1.a.LIBRARY_GROUP})
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B%\u0012\u000e\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000b\u001a\u00020\u00062\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0017\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0016¨\u0006\u0018"}, d2 = {"Landroidx/room/paging/util/e;", "Landroidx/room/s0$c;", "", "", "tables", "Lkotlin/Function0;", "", "onInvalidated", "<init>", "([Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "", "c", "(Ljava/util/Set;)V", "Landroidx/room/u1;", "db", "e", "(Landroidx/room/u1;)V", "b", "Lkotlin/jvm/functions/Function0;", "d", "()Lkotlin/jvm/functions/Function0;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "registered", "room-paging"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class e extends s0.c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @l
    private final Function0<Unit> f62580b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @l
    private final AtomicBoolean f62581c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(@l String[] tables, @l Function0<Unit> onInvalidated) {
        super(tables);
        Intrinsics.p(tables, "tables");
        Intrinsics.p(onInvalidated, "onInvalidated");
        this.f62580b = onInvalidated;
        this.f62581c = new AtomicBoolean(false);
    }

    @Override // androidx.room.s0.c
    public void c(@l Set<String> tables) {
        Intrinsics.p(tables, "tables");
        this.f62580b.invoke();
    }

    @l
    public final Function0<Unit> d() {
        return this.f62580b;
    }

    public final void e(@l u1 db2) {
        Intrinsics.p(db2, "db");
        if (this.f62581c.compareAndSet(false, true)) {
            db2.y().m(this);
        }
    }
}