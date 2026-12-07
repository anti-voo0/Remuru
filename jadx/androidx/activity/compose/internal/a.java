package androidx.activity.compose.internal;

import androidx.activity.f1;
import androidx.activity.m;
import androidx.annotation.i;
import androidx.compose.runtime.internal.y0;
import androidx.navigationevent.e;
import androidx.navigationevent.g;
import kotlin.Metadata;
import qd.l;

/* JADX INFO: compiled from: BackHandlerCompat.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b!\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\f\u001a\u00020\bH&¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000e\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0011R\u0017\u0010\u0017\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001d\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00020\u00188\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0013\u0010\u001aR$\u0010\"\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001c8W@WX\u0096\u000e¢\u0006\f\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!¨\u0006#"}, d2 = {"Landroidx/activity/compose/internal/a;", "", "Landroidx/navigationevent/g;", "info", "<init>", "(Landroidx/navigationevent/g;)V", "Landroidx/activity/m;", "event", "", "h", "(Landroidx/activity/m;)V", "g", "f", "()V", "e", "a", "Landroidx/navigationevent/g;", "()Landroidx/navigationevent/g;", "Landroidx/activity/f1;", "b", "Landroidx/activity/f1;", "c", "()Landroidx/activity/f1;", "onBackPressedCallback", "Landroidx/navigationevent/e;", "Landroidx/navigationevent/e;", "()Landroidx/navigationevent/e;", "navigationEventHandler", "", "value", "d", "()Z", "i", "(Z)V", "isBackEnabled", "activity-compose"}, k = 1, mv = {2, 0, 0}, xi = 48)
@y0(parameters = 0)
public abstract class a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f1289d = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    private final g f1290a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @l
    private final f1 f1291b = new b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @l
    private final e<g> f1292c;

    /* JADX INFO: renamed from: androidx.activity.compose.internal.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BackHandlerCompat.kt */
    @Metadata(d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0014¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\b\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0014¢\u0006\u0004\b\b\u0010\u0007J\u000f\u0010\t\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\u000b\u0010\n¨\u0006\f"}, d2 = {"androidx/activity/compose/internal/a$a", "Landroidx/navigationevent/e;", "Landroidx/navigationevent/g;", "Landroidx/navigationevent/b;", "event", "", "s", "(Landroidx/navigationevent/b;)V", "r", "q", "()V", "p", "activity-compose"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class C0003a extends e<g> {
        C0003a(g gVar) {
            super(gVar, false);
        }

        @Override // androidx.navigationevent.e
        protected void p() {
            a.this.e();
        }

        @Override // androidx.navigationevent.e
        protected void q() {
            a.this.f();
        }

        @Override // androidx.navigationevent.e
        protected void r(androidx.navigationevent.b bVar) {
            a.this.g(new m(bVar));
        }

        @Override // androidx.navigationevent.e
        protected void s(androidx.navigationevent.b bVar) {
            a.this.h(new m(bVar));
        }
    }

    /* JADX INFO: compiled from: BackHandlerCompat.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\t¨\u0006\u000b"}, d2 = {"androidx/activity/compose/internal/a$b", "Landroidx/activity/f1;", "Landroidx/activity/m;", "backEvent", "", "handleOnBackStarted", "(Landroidx/activity/m;)V", "handleOnBackProgressed", "handleOnBackPressed", "()V", "handleOnBackCancelled", "activity-compose"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class b extends f1 {
        b() {
            super(false);
        }

        @Override // androidx.activity.f1
        public void handleOnBackCancelled() {
            a.this.e();
        }

        @Override // androidx.activity.f1
        public void handleOnBackPressed() {
            a.this.f();
        }

        @Override // androidx.activity.f1
        public void handleOnBackProgressed(m mVar) {
            a.this.g(mVar);
        }

        @Override // androidx.activity.f1
        public void handleOnBackStarted(m mVar) {
            a.this.h(mVar);
        }
    }

    public a(@l g gVar) {
        this.f1290a = gVar;
        this.f1292c = new C0003a(gVar);
    }

    @l
    public final g a() {
        return this.f1290a;
    }

    @l
    public final e<g> b() {
        return this.f1292c;
    }

    @l
    public final f1 c() {
        return this.f1291b;
    }

    @i
    public boolean d() {
        return this.f1291b.isEnabled() && this.f1292c.n();
    }

    public void e() {
    }

    public abstract void f();

    public void g(@l m mVar) {
    }

    public void h(@l m mVar) {
    }

    @i
    public void i(boolean z10) {
        this.f1291b.setEnabled(z10);
        this.f1292c.y(z10);
    }
}