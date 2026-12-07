package androidx.activity.compose;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: BackHandler.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR(\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00060\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Landroidx/activity/compose/q;", "Landroidx/activity/compose/internal/a;", "Landroidx/activity/compose/g;", "info", "<init>", "(Landroidx/activity/compose/g;)V", "", "f", "()V", "Lkotlin/Function0;", "e", "Lkotlin/jvm/functions/Function0;", "l", "()Lkotlin/jvm/functions/Function0;", "m", "(Lkotlin/jvm/functions/Function0;)V", "currentOnBackCompleted", "activity-compose"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class q extends androidx.activity.compose.internal.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private Function0<Unit> f1329e;

    public q(@qd.l g gVar) {
        super(gVar);
        this.f1329e = new p();
    }

    public static Unit j() {
        return Unit.f107790a;
    }

    private static final Unit k() {
        return Unit.f107790a;
    }

    @Override // androidx.activity.compose.internal.a
    public void f() {
        this.f1329e.invoke();
    }

    @qd.l
    public final Function0<Unit> l() {
        return this.f1329e;
    }

    public final void m(@qd.l Function0<Unit> function0) {
        this.f1329e = function0;
    }
}