package androidx.navigationevent;

import androidx.annotation.w;
import androidx.navigationevent.g;
import androidx.navigationevent.j;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NavigationEventHandler.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003B\u001f\u0012\u0006\u0010\u0004\u001a\u00028\u0000\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tB\u0019\b\u0016\u0012\u0006\u0010\u0004\u001a\u00028\u0000\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ7\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00028\u00002\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u000f2\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u000fH\u0007¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u0014H\u0000¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u0014H\u0015¢\u0006\u0004\b\u0018\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u0014H\u0000¢\u0006\u0004\b\u0019\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u0014H\u0015¢\u0006\u0004\b\u001a\u0010\u0017J\u000f\u0010\u001b\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\u001b\u0010\rJ\u000f\u0010\u001c\u001a\u00020\u000bH\u0015¢\u0006\u0004\b\u001c\u0010\rJ\u000f\u0010\u001d\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\u001d\u0010\rJ\u000f\u0010\u001e\u001a\u00020\u000bH\u0015¢\u0006\u0004\b\u001e\u0010\rJ\u0017\u0010\u001f\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u0014H\u0000¢\u0006\u0004\b\u001f\u0010\u0017J\u0017\u0010 \u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u0014H\u0015¢\u0006\u0004\b \u0010\u0017J\u0017\u0010!\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u0014H\u0000¢\u0006\u0004\b!\u0010\u0017J\u0017\u0010\"\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u0014H\u0015¢\u0006\u0004\b\"\u0010\u0017J\u000f\u0010#\u001a\u00020\u000bH\u0000¢\u0006\u0004\b#\u0010\rJ\u000f\u0010$\u001a\u00020\u000bH\u0015¢\u0006\u0004\b$\u0010\rJ\u000f\u0010%\u001a\u00020\u000bH\u0000¢\u0006\u0004\b%\u0010\rJ\u000f\u0010&\u001a\u00020\u000bH\u0015¢\u0006\u0004\b&\u0010\rR$\u0010\u000e\u001a\u00028\u00002\u0006\u0010'\u001a\u00028\u00008\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u001d\u0010(\u001a\u0004\b)\u0010*R0\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u000f2\f\u0010'\u001a\b\u0012\u0004\u0012\u00028\u00000\u000f8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u001b\u0010+\u001a\u0004\b,\u0010-R0\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u000f2\f\u0010'\u001a\b\u0012\u0004\u0012\u00028\u00000\u000f8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0019\u0010+\u001a\u0004\b.\u0010-R$\u00103\u001a\u00020/2\u0006\u0010'\u001a\u00020/8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0016\u00100\u001a\u0004\b1\u00102R*\u0010\u0006\u001a\u00020\u00052\u0006\u0010'\u001a\u00020\u00058F@FX\u0086\u000e¢\u0006\u0012\n\u0004\b%\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108R*\u0010\u0007\u001a\u00020\u00052\u0006\u0010'\u001a\u00020\u00058F@FX\u0086\u000e¢\u0006\u0012\n\u0004\b#\u00104\u001a\u0004\b9\u00106\"\u0004\b:\u00108R$\u0010A\u001a\u0004\u0018\u00010;8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b!\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@¨\u0006B"}, d2 = {"Landroidx/navigationevent/e;", "Landroidx/navigationevent/g;", "T", "", "initialInfo", "", "isBackEnabled", "isForwardEnabled", "<init>", "(Landroidx/navigationevent/g;ZZ)V", "(Landroidx/navigationevent/g;Z)V", "", "x", "()V", "currentInfo", "", "backInfo", "forwardInfo", "D", "(Landroidx/navigationevent/g;Ljava/util/List;Ljava/util/List;)V", "Landroidx/navigationevent/b;", "event", "d", "(Landroidx/navigationevent/b;)V", "s", "c", "r", "b", "q", "a", "p", "h", "w", "g", "v", "f", "u", "e", "t", "value", "Landroidx/navigationevent/g;", "j", "()Landroidx/navigationevent/g;", "Ljava/util/List;", "i", "()Ljava/util/List;", "l", "Landroidx/navigationevent/j;", "Landroidx/navigationevent/j;", "m", "()Landroidx/navigationevent/j;", "transitionState", "Z", "n", "()Z", "y", "(Z)V", "o", "A", "Landroidx/navigationevent/c;", "Landroidx/navigationevent/c;", "k", "()Landroidx/navigationevent/c;", "z", "(Landroidx/navigationevent/c;)V", "dispatcher", "navigationevent"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class e<T extends g> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private T f59538a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private List<? extends T> f59539b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private List<? extends T> f59540c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private j f59541d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f59542e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f59543f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.m
    private c f59544g;

    public e(@qd.l T initialInfo, boolean z10, boolean z11) {
        Intrinsics.p(initialInfo, "initialInfo");
        this.f59538a = initialInfo;
        EmptyList emptyList = EmptyList.f107855a;
        this.f59539b = emptyList;
        this.f59540c = emptyList;
        this.f59541d = j.c.f59570e;
        this.f59542e = z10;
        this.f59543f = z11;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void E(e eVar, g gVar, List list, List list2, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setInfo");
        }
        if ((i10 & 2) != 0) {
            list = EmptyList.f107855a;
        }
        if ((i10 & 4) != 0) {
            list2 = EmptyList.f107855a;
        }
        eVar.D(gVar, list, list2);
    }

    public final void A(boolean z10) {
        i iVarN;
        if (this.f59543f == z10) {
            return;
        }
        this.f59543f = z10;
        c cVar = this.f59544g;
        if (cVar == null || (iVarN = cVar.n()) == null) {
            return;
        }
        iVarN.m();
    }

    @JvmOverloads
    public final void B(@qd.l T currentInfo) {
        Intrinsics.p(currentInfo, "currentInfo");
        E(this, currentInfo, null, null, 6, null);
    }

    @JvmOverloads
    public final void C(@qd.l T currentInfo, @qd.l List<? extends T> backInfo) {
        Intrinsics.p(currentInfo, "currentInfo");
        Intrinsics.p(backInfo, "backInfo");
        E(this, currentInfo, backInfo, null, 4, null);
    }

    @JvmOverloads
    public final void D(@qd.l T currentInfo, @qd.l List<? extends T> backInfo, @qd.l List<? extends T> forwardInfo) {
        i iVarN;
        Intrinsics.p(currentInfo, "currentInfo");
        Intrinsics.p(backInfo, "backInfo");
        Intrinsics.p(forwardInfo, "forwardInfo");
        this.f59538a = currentInfo;
        this.f59539b = backInfo;
        this.f59540c = forwardInfo;
        c cVar = this.f59544g;
        if (cVar == null || (iVarN = cVar.n()) == null) {
            return;
        }
        iVarN.s(this);
    }

    public final void a() {
        this.f59541d = j.c.f59570e;
        p();
    }

    public final void b() {
        this.f59541d = j.c.f59570e;
        q();
    }

    public final void c(@qd.l b event) {
        Intrinsics.p(event, "event");
        this.f59541d = new j.d(event, -1);
        r(event);
    }

    public final void d(@qd.l b event) {
        Intrinsics.p(event, "event");
        this.f59541d = new j.d(event, -1);
        s(event);
    }

    public final void e() {
        this.f59541d = j.c.f59570e;
        t();
    }

    public final void f() {
        this.f59541d = j.c.f59570e;
        u();
    }

    public final void g(@qd.l b event) {
        Intrinsics.p(event, "event");
        this.f59541d = new j.d(event, 1);
        v(event);
    }

    public final void h(@qd.l b event) {
        Intrinsics.p(event, "event");
        this.f59541d = new j.d(event, 1);
        w(event);
    }

    @qd.l
    public final List<T> i() {
        return this.f59539b;
    }

    @qd.l
    public final T j() {
        return this.f59538a;
    }

    @qd.m
    public final c k() {
        return this.f59544g;
    }

    @qd.l
    public final List<T> l() {
        return this.f59540c;
    }

    @qd.l
    public final j m() {
        return this.f59541d;
    }

    public final boolean n() {
        c cVar = this.f59544g;
        if (cVar == null || cVar.q()) {
            return this.f59542e;
        }
        return false;
    }

    public final boolean o() {
        c cVar = this.f59544g;
        if (cVar == null || cVar.q()) {
            return this.f59543f;
        }
        return false;
    }

    @w
    protected void p() {
    }

    @w
    protected void q() {
        throw new UnsupportedOperationException("A handler that receives a 'backCompleted' event must override 'onBackCompleted()' to handle the callback.");
    }

    @w
    protected void r(@qd.l b event) {
        Intrinsics.p(event, "event");
    }

    @w
    protected void s(@qd.l b event) {
        Intrinsics.p(event, "event");
    }

    @w
    protected void t() {
    }

    @w
    protected void u() {
        throw new UnsupportedOperationException("A handler that receives a 'forwardCompleted' event must override 'onForwardCompleted()' to handle the callback.");
    }

    @w
    protected void v(@qd.l b event) {
        Intrinsics.p(event, "event");
    }

    @w
    protected void w(@qd.l b event) {
        Intrinsics.p(event, "event");
    }

    public final void x() {
        c cVar = this.f59544g;
        if (cVar != null) {
            cVar.r(this);
        }
    }

    public final void y(boolean z10) {
        i iVarN;
        if (this.f59542e == z10) {
            return;
        }
        this.f59542e = z10;
        c cVar = this.f59544g;
        if (cVar == null || (iVarN = cVar.n()) == null) {
            return;
        }
        iVarN.m();
    }

    public final void z(@qd.m c cVar) {
        this.f59544g = cVar;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public e(@qd.l T initialInfo, boolean z10) {
        this(initialInfo, z10, false);
        Intrinsics.p(initialInfo, "initialInfo");
    }
}