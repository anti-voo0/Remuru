package androidx.navigationevent.compose;

import kotlin.Metadata;

/* JADX INFO: compiled from: RememberNavigationEventDispatcherOwner.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Landroidx/navigationevent/compose/a;", "Landroidx/navigationevent/d;", "Landroidx/navigationevent/c;", "navigationEventDispatcher", "<init>", "(Landroidx/navigationevent/c;)V", "a", "Landroidx/navigationevent/c;", "getNavigationEventDispatcher", "()Landroidx/navigationevent/c;", "navigationevent-compose"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class a implements androidx.navigationevent.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final androidx.navigationevent.c f59470a;

    public a(@qd.l androidx.navigationevent.c cVar) {
        this.f59470a = cVar;
    }

    @Override // androidx.navigationevent.d
    @qd.l
    public androidx.navigationevent.c getNavigationEventDispatcher() {
        return this.f59470a;
    }
}