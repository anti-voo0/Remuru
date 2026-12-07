package androidx.navigationevent;

import androidx.annotation.c1;
import androidx.annotation.l0;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.annotation.AnnotationRetention;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.x0;

/* JADX INFO: compiled from: NavigationEventDispatcher.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010#\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000  2\u00020\u0001:\u0002\u0010$B\u001d\b\u0002\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0000\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\t\b\u0016¢\u0006\u0004\b\u0005\u0010\u0007B\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\bB\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0000¢\u0006\u0004\b\u0005\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\u0007J%\u0010\u0010\u001a\u00020\n2\n\u0010\r\u001a\u0006\u0012\u0002\b\u00030\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u001b\u0010\u0012\u001a\u00020\n2\n\u0010\r\u001a\u0006\u0012\u0002\b\u00030\fH\u0000¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u0014H\u0007¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u0014H\u0007¢\u0006\u0004\b\u001a\u0010\u0017J)\u0010\u001e\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u001b\u001a\u00020\u000e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0000¢\u0006\u0004\b\u001e\u0010\u001fJ'\u0010 \u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\u001cH\u0000¢\u0006\u0004\b \u0010\u001fJ\u001f\u0010!\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u001b\u001a\u00020\u000eH\u0000¢\u0006\u0004\b!\u0010\u0019J\u001f\u0010\"\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u001b\u001a\u00020\u000eH\u0000¢\u0006\u0004\b\"\u0010\u0019J\u000f\u0010#\u001a\u00020\nH\u0007¢\u0006\u0004\b#\u0010\u0007R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010&R\u001c\u0010,\u001a\u00020'8B@\u0002X\u0082\u000e¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R*\u00101\u001a\u00020'2\u0006\u0010-\u001a\u00020'8F@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010)\u001a\u0004\b.\u0010+\"\u0004\b/\u00100R\u001a\u00106\u001a\u0002028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0018\u00103\u001a\u0004\b4\u00105R \u0010;\u001a\b\u0012\u0004\u0012\u00020\u0000078\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000b\u00108\u001a\u0004\b9\u0010:R\u001e\u0010<\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\f078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u00108R\u001a\u0010=\u001a\b\u0012\u0004\u0012\u00020\u0014078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u00108R\u0017\u0010B\u001a\b\u0012\u0004\u0012\u00020?0>8F¢\u0006\u0006\u001a\u0004\b@\u0010AR\u0017\u0010E\u001a\b\u0012\u0004\u0012\u00020C0>8F¢\u0006\u0006\u001a\u0004\bD\u0010A¨\u0006F"}, d2 = {"Landroidx/navigationevent/c;", "", "parent", "Landroidx/navigationevent/l;", "onBackCompletedFallback", "<init>", "(Landroidx/navigationevent/c;Landroidx/navigationevent/l;)V", "()V", "(Landroidx/navigationevent/l;)V", "(Landroidx/navigationevent/c;)V", "", "f", "Landroidx/navigationevent/e;", "handler", "", "priority", "b", "(Landroidx/navigationevent/e;I)V", "r", "(Landroidx/navigationevent/e;)V", "Landroidx/navigationevent/h;", "input", "d", "(Landroidx/navigationevent/h;)V", "e", "(Landroidx/navigationevent/h;I)V", "s", "direction", "Landroidx/navigationevent/b;", "event", "j", "(Landroidx/navigationevent/h;ILandroidx/navigationevent/b;)V", "i", "h", "g", "k", "a", "Landroidx/navigationevent/c;", "Landroidx/navigationevent/l;", "", "c", "Z", "p", "()Z", "isDisposed", "value", "q", "t", "(Z)V", "isEnabled", "Landroidx/navigationevent/i;", "Landroidx/navigationevent/i;", "n", "()Landroidx/navigationevent/i;", "sharedProcessor", "", "Ljava/util/Set;", "l", "()Ljava/util/Set;", "childDispatchers", "handlers", "inputs", "Lkotlinx/coroutines/flow/x0;", "Landroidx/navigationevent/j;", "o", "()Lkotlinx/coroutines/flow/x0;", "transitionState", "Landroidx/navigationevent/f;", "m", "history", "navigationevent"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    public static final a f59459i = new a();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f59460j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f59461k = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.m
    private c f59462a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private final l f59463b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f59464c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f59465d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final i f59466e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final Set<c> f59467f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private final Set<e<?>> f59468g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private final Set<h> f59469h;

    /* JADX INFO: compiled from: NavigationEventDispatcher.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"Landroidx/navigationevent/c$a;", "", "<init>", "()V", "", "PRIORITY_OVERLAY", "I", "PRIORITY_DEFAULT", "navigationevent"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: compiled from: NavigationEventDispatcher.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0002\b\u0003\b\u0087\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/navigationevent/c$b;", "", "<init>", "()V", "navigationevent"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @c1({c1.a.LIBRARY})
    @Retention(RetentionPolicy.SOURCE)
    @kotlin.annotation.Retention(AnnotationRetention.SOURCE)
    public @interface b {
    }

    private c(c cVar, l lVar) {
        i iVar;
        this.f59462a = cVar;
        this.f59463b = lVar;
        this.f59465d = true;
        this.f59466e = (cVar == null || (iVar = cVar.f59466e) == null) ? new i() : iVar;
        this.f59467f = new LinkedHashSet();
        this.f59468g = new LinkedHashSet();
        this.f59469h = new LinkedHashSet();
        c cVar2 = this.f59462a;
        if (cVar2 != null) {
            cVar2.f59467f.add(this);
        }
    }

    public static /* synthetic */ void c(c cVar, e eVar, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = 1;
        }
        cVar.b(eVar, i10);
    }

    private final void f() {
        if (p()) {
            throw new IllegalStateException("This NavigationEventDispatcher has already been disposed and cannot be used.");
        }
    }

    private final boolean p() {
        c cVar = this.f59462a;
        if (cVar == null || !cVar.p()) {
            return this.f59464c;
        }
        return true;
    }

    @JvmOverloads
    @l0
    public final void a(@qd.l e<?> handler) {
        Intrinsics.p(handler, "handler");
        b(handler, 1);
    }

    @JvmOverloads
    @l0
    public final void b(@qd.l e<?> handler, int i10) {
        Intrinsics.p(handler, "handler");
        f();
        if (this.f59468g.add(handler)) {
            this.f59466e.a(this, handler, i10);
        }
    }

    @l0
    public final void d(@qd.l h input) {
        Intrinsics.p(input, "input");
        f();
        if (this.f59469h.add(input)) {
            this.f59466e.c(this, input, -1);
        }
    }

    @l0
    public final void e(@qd.l h input, int i10) {
        Intrinsics.p(input, "input");
        f();
        if (i10 != 1 && i10 != 0) {
            throw new IllegalArgumentException(android.support.v4.media.a.a("Unsupported priority value: ", i10).toString());
        }
        if (this.f59469h.add(input)) {
            this.f59466e.c(this, input, i10);
        }
    }

    public final void g(@qd.l h input, int i10) {
        Intrinsics.p(input, "input");
        f();
        if (q()) {
            this.f59466e.d(input, i10);
        }
    }

    public final void h(@qd.l h input, int i10) {
        Intrinsics.p(input, "input");
        f();
        if (q()) {
            this.f59466e.e(input, i10, this.f59463b);
        }
    }

    public final void i(@qd.l h input, int i10, @qd.l androidx.navigationevent.b event) {
        Intrinsics.p(input, "input");
        Intrinsics.p(event, "event");
        f();
        if (q()) {
            this.f59466e.f(input, i10, event);
        }
    }

    public final void j(@qd.l h input, int i10, @qd.m androidx.navigationevent.b bVar) {
        Intrinsics.p(input, "input");
        f();
        if (q()) {
            this.f59466e.g(input, i10, bVar);
        }
    }

    @l0
    public final void k() {
        Set<c> set;
        f();
        this.f59464c = true;
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.add(this);
        while (!arrayDeque.isEmpty()) {
            c cVar = (c) arrayDeque.removeFirst();
            cVar.f59464c = true;
            CollectionsKt.s0(arrayDeque, cVar.f59467f);
            Iterator it = CollectionsKt.a6(cVar.f59469h).iterator();
            while (it.hasNext()) {
                this.f59466e.o((h) it.next());
            }
            cVar.f59469h.clear();
            Iterator it2 = CollectionsKt.a6(cVar.f59468g).iterator();
            while (it2.hasNext()) {
                ((e) it2.next()).x();
            }
            cVar.f59468g.clear();
            cVar.f59467f.clear();
            c cVar2 = cVar.f59462a;
            if (cVar2 != null && (set = cVar2.f59467f) != null) {
                set.remove(cVar);
            }
            cVar.f59462a = null;
        }
    }

    @qd.l
    public final Set<c> l() {
        return this.f59467f;
    }

    @qd.l
    public final x0<f> m() {
        return this.f59466e.j();
    }

    @qd.l
    public final i n() {
        return this.f59466e;
    }

    @qd.l
    public final x0<j> o() {
        return this.f59466e.l();
    }

    public final boolean q() {
        c cVar = this.f59462a;
        if (cVar == null || cVar.q()) {
            return this.f59465d;
        }
        return false;
    }

    public final void r(@qd.l e<?> handler) {
        Intrinsics.p(handler, "handler");
        if (this.f59468g.remove(handler)) {
            this.f59466e.n(handler);
        }
    }

    @l0
    public final void s(@qd.l h input) {
        Intrinsics.p(input, "input");
        f();
        if (this.f59469h.remove(input)) {
            this.f59466e.o(input);
        }
    }

    public final void t(boolean z10) {
        f();
        if (this.f59465d == z10) {
            return;
        }
        this.f59465d = z10;
        this.f59466e.m();
    }

    public c() {
        this(null, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public c(@qd.l l onBackCompletedFallback) {
        this(null, onBackCompletedFallback);
        Intrinsics.p(onBackCompletedFallback, "onBackCompletedFallback");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public c(@qd.l c parent) {
        this(parent, null);
        Intrinsics.p(parent, "parent");
    }
}