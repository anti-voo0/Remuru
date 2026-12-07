package androidx.activity.compose.internal;

import androidx.activity.j1;
import androidx.compose.runtime.internal.y0;
import androidx.navigationevent.c;
import kotlin.Metadata;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: BackHandlerDispatcherCompat.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\r\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\r\u0010\fR\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u000eR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000f¨\u0006\u0010"}, d2 = {"Landroidx/activity/compose/internal/b;", "", "Landroidx/navigationevent/c;", "navigationEventDispatcher", "Landroidx/activity/j1;", "onBackPressedDispatcher", "<init>", "(Landroidx/navigationevent/c;Landroidx/activity/j1;)V", "Landroidx/activity/compose/internal/a;", "handler", "", "a", "(Landroidx/activity/compose/internal/a;)V", "b", "Landroidx/navigationevent/c;", "Landroidx/activity/j1;", "activity-compose"}, k = 1, mv = {2, 0, 0}, xi = 48)
@y0(parameters = 0)
public final class b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f1295c = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @m
    private final c f1296a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @m
    private final j1 f1297b;

    public b(@m c cVar, @m j1 j1Var) {
        this.f1296a = cVar;
        this.f1297b = j1Var;
        if ((cVar == null ? j1Var : cVar) == null) {
            throw new IllegalArgumentException("At least one dispatcher (NavigationEventDispatcher or OnBackPressedDispatcher) must be non-null.");
        }
    }

    public final void a(@l a aVar) {
        c cVar = this.f1296a;
        if (cVar != null) {
            c.c(cVar, aVar.b(), 0, 2, null);
            return;
        }
        j1 j1Var = this.f1297b;
        if (j1Var == null) {
            throw new IllegalStateException("Unreachable");
        }
        j1Var.e(aVar.c());
    }

    public final void b(@l a aVar) {
        if (this.f1296a != null) {
            aVar.b().x();
        } else {
            if (this.f1297b == null) {
                throw new IllegalStateException("Unreachable");
            }
            aVar.c().remove();
        }
    }
}