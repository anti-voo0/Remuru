package androidx.room;

import androidx.room.s0;
import java.lang.ref.WeakReference;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InvalidationTracker.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\u000b\u001a\u00020\n2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00010\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0010¨\u0006\u0012"}, d2 = {"Landroidx/room/i3;", "Landroidx/room/s0$c;", "Landroidx/room/s0;", "tracker", "delegate", "<init>", "(Landroidx/room/s0;Landroidx/room/s0$c;)V", "", "", "tables", "", "c", "(Ljava/util/Set;)V", "b", "Landroidx/room/s0;", "Ljava/lang/ref/WeakReference;", "Ljava/lang/ref/WeakReference;", "delegateRef", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class i3 extends s0.c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final s0 f62346b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final WeakReference<s0.c> f62347c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i3(@qd.l s0 tracker, @qd.l s0.c delegate) {
        super(delegate.a());
        Intrinsics.p(tracker, "tracker");
        Intrinsics.p(delegate, "delegate");
        this.f62346b = tracker;
        this.f62347c = new WeakReference<>(delegate);
    }

    @Override // androidx.room.s0.c
    public void c(@qd.l Set<String> tables) {
        Intrinsics.p(tables, "tables");
        s0.c cVar = this.f62347c.get();
        if (cVar == null) {
            this.f62346b.H(this);
        } else {
            cVar.c(tables);
        }
    }
}