package androidx.navigationevent;

import androidx.annotation.l0;
import androidx.annotation.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: NavigationEventInput.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0012\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0015¢\u0006\u0004\b\t\u0010\bJ\u000f\u0010\n\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\u0006H\u0015¢\u0006\u0004\b\u000b\u0010\u0003J\u0017\u0010\u000e\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\fH\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\fH\u0015¢\u0006\u0004\b\u0010\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0011H\u0015¢\u0006\u0004\b\u0015\u0010\u0014J\u0017\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0016H\u0005¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0016H\u0005¢\u0006\u0004\b\u001a\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u0006H\u0005¢\u0006\u0004\b\u001b\u0010\u0003J\u000f\u0010\u001c\u001a\u00020\u0006H\u0005¢\u0006\u0004\b\u001c\u0010\u0003J\u0017\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0016H\u0005¢\u0006\u0004\b\u001d\u0010\u0019J\u0017\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0016H\u0005¢\u0006\u0004\b\u001e\u0010\u0019J\u000f\u0010\u001f\u001a\u00020\u0006H\u0005¢\u0006\u0004\b\u001f\u0010\u0003J\u000f\u0010 \u001a\u00020\u0006H\u0005¢\u0006\u0004\b \u0010\u0003R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010\bR\u0016\u0010&\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010%R\u0016\u0010'\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010%¨\u0006("}, d2 = {"Landroidx/navigationevent/h;", "", "<init>", "()V", "Landroidx/navigationevent/c;", "dispatcher", "", "i", "(Landroidx/navigationevent/c;)V", "n", "l", "q", "", "hasEnabledHandlers", "j", "(Z)V", "o", "Landroidx/navigationevent/f;", "history", "k", "(Landroidx/navigationevent/f;)V", "p", "Landroidx/navigationevent/b;", "event", "d", "(Landroidx/navigationevent/b;)V", "c", "a", "b", "h", "g", "e", "f", "Landroidx/navigationevent/c;", "m", "()Landroidx/navigationevent/c;", "r", "Z", "isPredictiveBackInProgress", "isPredictiveForwardInProgress", "navigationevent"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNavigationEventInput.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavigationEventInput.kt\nandroidx/navigationevent/NavigationEventInput\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,338:1\n1#2:339\n*E\n"})
public abstract class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.m
    private c f59548a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f59549b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f59550c;

    @l0
    protected final void a() {
        c cVar = this.f59548a;
        if (cVar == null) {
            throw new IllegalStateException("This input is not added to any dispatcher.");
        }
        if (!this.f59549b) {
            cVar.j(this, -1, null);
        }
        cVar.g(this, -1);
        this.f59549b = false;
    }

    @l0
    protected final void b() {
        c cVar = this.f59548a;
        if (cVar == null) {
            throw new IllegalStateException("This input is not added to any dispatcher.");
        }
        if (!this.f59549b) {
            cVar.j(this, -1, null);
        }
        cVar.h(this, -1);
        this.f59549b = false;
    }

    @l0
    protected final void c(@qd.l b event) {
        Intrinsics.p(event, "event");
        c cVar = this.f59548a;
        if (cVar == null) {
            throw new IllegalStateException("This input is not added to any dispatcher.");
        }
        if (this.f59549b) {
            cVar.i(this, -1, event);
        }
    }

    @l0
    protected final void d(@qd.l b event) {
        Intrinsics.p(event, "event");
        c cVar = this.f59548a;
        if (cVar == null) {
            throw new IllegalStateException("This input is not added to any dispatcher.");
        }
        if (this.f59549b) {
            return;
        }
        cVar.j(this, -1, event);
        this.f59549b = true;
    }

    @l0
    protected final void e() {
        c cVar = this.f59548a;
        if (cVar == null) {
            throw new IllegalStateException("This input is not added to any dispatcher.");
        }
        if (!this.f59550c) {
            cVar.j(this, 1, null);
        }
        cVar.g(this, 1);
        this.f59550c = false;
    }

    @l0
    protected final void f() {
        c cVar = this.f59548a;
        if (cVar == null) {
            throw new IllegalStateException("This input is not added to any dispatcher.");
        }
        if (!this.f59550c) {
            cVar.j(this, 1, null);
        }
        cVar.h(this, 1);
        this.f59550c = false;
    }

    @l0
    protected final void g(@qd.l b event) {
        Intrinsics.p(event, "event");
        c cVar = this.f59548a;
        if (cVar == null) {
            throw new IllegalStateException("This input is not added to any dispatcher.");
        }
        if (this.f59550c) {
            cVar.i(this, 1, event);
        }
    }

    @l0
    protected final void h(@qd.l b event) {
        Intrinsics.p(event, "event");
        c cVar = this.f59548a;
        if (cVar == null) {
            throw new IllegalStateException("This input is not added to any dispatcher.");
        }
        if (this.f59550c) {
            return;
        }
        cVar.j(this, 1, event);
        this.f59550c = true;
    }

    @l0
    public final void i(@qd.l c dispatcher) {
        Intrinsics.p(dispatcher, "dispatcher");
        n(dispatcher);
    }

    @l0
    public final void j(boolean z10) {
        o(z10);
    }

    @l0
    public final void k(@qd.l f history) {
        Intrinsics.p(history, "history");
        p(history);
    }

    @l0
    public final void l() {
        q();
    }

    @qd.m
    public final c m() {
        return this.f59548a;
    }

    @l0
    @w
    protected void n(@qd.l c dispatcher) {
        Intrinsics.p(dispatcher, "dispatcher");
    }

    @l0
    @w
    protected void o(boolean z10) {
    }

    @l0
    @w
    protected void p(@qd.l f history) {
        Intrinsics.p(history, "history");
    }

    @l0
    @w
    protected void q() {
    }

    public final void r(@qd.m c cVar) {
        this.f59548a = cVar;
    }
}