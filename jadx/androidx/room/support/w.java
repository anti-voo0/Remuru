package androidx.room.support;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import v3.e;

/* JADX INFO: compiled from: AutoClosingRoomOpenHelperFactory.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0002\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000e¨\u0006\u000f"}, d2 = {"Landroidx/room/support/w;", "Lv3/e$c;", "delegate", "Landroidx/room/support/b;", "autoCloser", "<init>", "(Lv3/e$c;Landroidx/room/support/b;)V", "Lv3/e$b;", "configuration", "Landroidx/room/support/p;", "b", "(Lv3/e$b;)Landroidx/room/support/p;", "a", "Lv3/e$c;", "Landroidx/room/support/b;", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class w implements e.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final e.c f62714a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final b f62715b;

    public w(@qd.l e.c delegate, @qd.l b autoCloser) {
        Intrinsics.p(delegate, "delegate");
        Intrinsics.p(autoCloser, "autoCloser");
        this.f62714a = delegate;
        this.f62715b = autoCloser;
    }

    @Override // v3.e.c
    @qd.l
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public p a(@qd.l e.b configuration) {
        Intrinsics.p(configuration, "configuration");
        return new p(this.f62714a.a(configuration), this.f62715b);
    }
}