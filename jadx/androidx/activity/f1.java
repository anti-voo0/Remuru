package androidx.activity;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OnBackPressedCallback.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u00002\u00020\u0001:\u0001)B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0017¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0017¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000e\u001a\u00020\u0006H'¢\u0006\u0004\b\u000e\u0010\bJ\u000f\u0010\u000f\u001a\u00020\u0006H\u0017¢\u0006\u0004\b\u000f\u0010\bJ\u001b\u0010\u0015\u001a\u00020\u00062\n\u0010\u0012\u001a\u00060\u0010j\u0002`\u0011H\u0000¢\u0006\u0004\b\u0013\u0010\u0014J\u001b\u0010\u0017\u001a\u00020\u00062\n\u0010\u0012\u001a\u00060\u0010j\u0002`\u0011H\u0000¢\u0006\u0004\b\u0016\u0010\u0014J\u0017\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u0018H\u0000¢\u0006\u0004\b\u001b\u0010\u001cR\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001a0\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R*\u0010\"\u001a\u00020\u00022\u0006\u0010!\u001a\u00020\u00028\u0007@GX\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b\"\u0010$\"\u0004\b%\u0010\u0005R\u001e\u0010'\u001a\f\u0012\b\u0012\u00060\u0010j\u0002`\u00110&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(¨\u0006*"}, d2 = {"Landroidx/activity/f1;", "", "", "enabled", "<init>", "(Z)V", "", "remove", "()V", "Landroidx/activity/m;", "backEvent", "handleOnBackStarted", "(Landroidx/activity/m;)V", "handleOnBackProgressed", "handleOnBackPressed", "handleOnBackCancelled", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "closeable", "addCloseable$activity", "(Ljava/lang/AutoCloseable;)V", "addCloseable", "removeCloseable$activity", "removeCloseable", "Landroidx/navigationevent/g;", "info", "Landroidx/activity/f1$a;", "createNavigationEventHandler$activity", "(Landroidx/navigationevent/g;)Landroidx/activity/f1$a;", "createNavigationEventHandler", "", "eventHandlers", "Ljava/util/List;", "value", "isEnabled", "Z", "()Z", "setEnabled", "Ljava/util/concurrent/CopyOnWriteArrayList;", "closeables", "Ljava/util/concurrent/CopyOnWriteArrayList;", "a", "activity"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class f1 {
    private boolean isEnabled;

    @qd.l
    private final List<a> eventHandlers = new ArrayList();

    @qd.l
    private final CopyOnWriteArrayList<AutoCloseable> closeables = new CopyOnWriteArrayList<>();

    /* JADX INFO: compiled from: OnBackPressedCallback.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\t\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000e\u001a\u00020\nH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\nH\u0014¢\u0006\u0004\b\u0010\u0010\u000fR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R*\u0010\u001b\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00138\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, d2 = {"Landroidx/activity/f1$a;", "Landroidx/navigationevent/e;", "Landroidx/navigationevent/g;", "Landroidx/activity/f1;", "onBackPressedCallback", "info", "<init>", "(Landroidx/activity/f1;Landroidx/navigationevent/g;)V", "Landroidx/navigationevent/b;", "event", "", "s", "(Landroidx/navigationevent/b;)V", "r", "q", "()V", "p", "h", "Landroidx/activity/f1;", "", "value", "i", "Z", "F", "()Z", "G", "(Z)V", "isLifecycleActive", "activity"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a extends androidx.navigationevent.e<androidx.navigationevent.g> {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        @qd.l
        private final f1 f1371h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private boolean f1372i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@qd.l f1 onBackPressedCallback, @qd.l androidx.navigationevent.g info) {
            super(info, onBackPressedCallback.isEnabled());
            Intrinsics.p(onBackPressedCallback, "onBackPressedCallback");
            Intrinsics.p(info, "info");
            this.f1371h = onBackPressedCallback;
            this.f1372i = true;
        }

        public final boolean F() {
            return this.f1372i;
        }

        public final void G(boolean z10) {
            this.f1372i = z10;
            y(z10 && this.f1371h.isEnabled());
        }

        @Override // androidx.navigationevent.e
        protected void p() {
            this.f1371h.handleOnBackCancelled();
        }

        @Override // androidx.navigationevent.e
        protected void q() {
            this.f1371h.handleOnBackPressed();
        }

        @Override // androidx.navigationevent.e
        protected void r(@qd.l androidx.navigationevent.b event) {
            Intrinsics.p(event, "event");
            this.f1371h.handleOnBackProgressed(new m(event));
        }

        @Override // androidx.navigationevent.e
        protected void s(@qd.l androidx.navigationevent.b event) {
            Intrinsics.p(event, "event");
            this.f1371h.handleOnBackStarted(new m(event));
        }
    }

    public f1(boolean z10) {
        this.isEnabled = z10;
    }

    public final void addCloseable$activity(@qd.l AutoCloseable closeable) {
        Intrinsics.p(closeable, "closeable");
        this.closeables.add(closeable);
    }

    @qd.l
    public final a createNavigationEventHandler$activity(@qd.l androidx.navigationevent.g info) {
        Intrinsics.p(info, "info");
        a aVar = new a(this, info);
        this.eventHandlers.add(aVar);
        return aVar;
    }

    @androidx.annotation.l0
    public void handleOnBackCancelled() {
    }

    @androidx.annotation.l0
    public abstract void handleOnBackPressed();

    @androidx.annotation.l0
    public void handleOnBackProgressed(@qd.l m backEvent) {
        Intrinsics.p(backEvent, "backEvent");
    }

    @androidx.annotation.l0
    public void handleOnBackStarted(@qd.l m backEvent) {
        Intrinsics.p(backEvent, "backEvent");
    }

    @androidx.annotation.l0
    public final boolean isEnabled() {
        return this.isEnabled;
    }

    @androidx.annotation.l0
    public final void remove() {
        Iterator<AutoCloseable> it = this.closeables.iterator();
        Intrinsics.o(it, "iterator(...)");
        while (it.hasNext()) {
            c1.a(it.next());
        }
        this.closeables.clear();
        Iterator<a> it2 = this.eventHandlers.iterator();
        while (it2.hasNext()) {
            it2.next().x();
        }
        this.eventHandlers.clear();
    }

    public final void removeCloseable$activity(@qd.l AutoCloseable closeable) {
        Intrinsics.p(closeable, "closeable");
        this.closeables.remove(closeable);
    }

    @androidx.annotation.l0
    public final void setEnabled(boolean z10) {
        this.isEnabled = z10;
        for (a aVar : this.eventHandlers) {
            aVar.y(aVar.F() && z10);
        }
    }
}