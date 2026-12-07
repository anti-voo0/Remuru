package androidx.navigationevent.compose;

import androidx.navigationevent.g;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: NavigationEventHandler.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0002\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B%\u0012\u0006\u0010\u0004\u001a\u00028\u0000\u0012\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u0012\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u0013\u0010\u000eJ\u0017\u0010\u0014\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u0014\u0010\u000eJ\u000f\u0010\u0015\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u0015\u0010\u0011J\u000f\u0010\u0016\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u0016\u0010\u0011R \u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R(\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00070\u00198\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR(\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00070\u00198\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\u001b\u001a\u0004\b\"\u0010\u001d\"\u0004\b#\u0010\u001fR(\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00070\u00198\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010\u001b\u001a\u0004\b&\u0010\u001d\"\u0004\b\u0002\u0010\u001fR(\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00070\u00198\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010\u001b\u001a\u0004\b)\u0010\u001d\"\u0004\b*\u0010\u001f¨\u0006,"}, d2 = {"Landroidx/navigationevent/compose/g;", "Landroidx/navigationevent/g;", "T", "Landroidx/navigationevent/e;", "initialInfo", "Lkotlin/Function1;", "Landroidx/navigationevent/j;", "", "onTransitionStateChanged", "<init>", "(Landroidx/navigationevent/g;Lkotlin/jvm/functions/Function1;)V", "Landroidx/navigationevent/b;", "event", "w", "(Landroidx/navigationevent/b;)V", "v", "t", "()V", "u", "s", "r", "p", "q", "h", "Lkotlin/jvm/functions/Function1;", "Lkotlin/Function0;", "i", "Lkotlin/jvm/functions/Function0;", "R", "()Lkotlin/jvm/functions/Function0;", "V", "(Lkotlin/jvm/functions/Function0;)V", "currentOnForwardCancelled", "j", "S", "W", "currentOnForwardCompleted", "k", "P", "currentOnBackCancelled", "l", "Q", "U", "currentOnBackCompleted", "navigationevent-compose"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class g<T extends androidx.navigationevent.g> extends androidx.navigationevent.e<T> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private final Function1<androidx.navigationevent.j, Unit> f59480h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private Function0<Unit> f59481i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.l
    private Function0<Unit> f59482j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.l
    private Function0<Unit> f59483k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.l
    private Function0<Unit> f59484l;

    public /* synthetic */ g(androidx.navigationevent.g gVar, Function1 function1, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(gVar, (i10 & 2) != 0 ? new b() : function1);
    }

    public static Unit F() {
        return Unit.f107790a;
    }

    public static Unit G() {
        return Unit.f107790a;
    }

    public static Unit H() {
        return Unit.f107790a;
    }

    public static Unit I() {
        return Unit.f107790a;
    }

    public static Unit J(androidx.navigationevent.j jVar) {
        return Unit.f107790a;
    }

    private static final Unit K(androidx.navigationevent.j jVar) {
        return Unit.f107790a;
    }

    private static final Unit L() {
        return Unit.f107790a;
    }

    private static final Unit M() {
        return Unit.f107790a;
    }

    private static final Unit N() {
        return Unit.f107790a;
    }

    private static final Unit O() {
        return Unit.f107790a;
    }

    @qd.l
    public final Function0<Unit> P() {
        return this.f59483k;
    }

    @qd.l
    public final Function0<Unit> Q() {
        return this.f59484l;
    }

    @qd.l
    public final Function0<Unit> R() {
        return this.f59481i;
    }

    @qd.l
    public final Function0<Unit> S() {
        return this.f59482j;
    }

    public final void T(@qd.l Function0<Unit> function0) {
        this.f59483k = function0;
    }

    public final void U(@qd.l Function0<Unit> function0) {
        this.f59484l = function0;
    }

    public final void V(@qd.l Function0<Unit> function0) {
        this.f59481i = function0;
    }

    public final void W(@qd.l Function0<Unit> function0) {
        this.f59482j = function0;
    }

    @Override // androidx.navigationevent.e
    protected void p() {
        this.f59480h.invoke(m());
        this.f59483k.invoke();
    }

    @Override // androidx.navigationevent.e
    protected void q() {
        this.f59480h.invoke(m());
        this.f59484l.invoke();
    }

    @Override // androidx.navigationevent.e
    protected void r(@qd.l androidx.navigationevent.b bVar) {
        this.f59480h.invoke(m());
    }

    @Override // androidx.navigationevent.e
    protected void s(@qd.l androidx.navigationevent.b bVar) {
        this.f59480h.invoke(m());
    }

    @Override // androidx.navigationevent.e
    protected void t() {
        this.f59480h.invoke(m());
        this.f59481i.invoke();
    }

    @Override // androidx.navigationevent.e
    protected void u() {
        this.f59480h.invoke(m());
        this.f59482j.invoke();
    }

    @Override // androidx.navigationevent.e
    protected void v(@qd.l androidx.navigationevent.b bVar) {
        this.f59480h.invoke(m());
    }

    @Override // androidx.navigationevent.e
    protected void w(@qd.l androidx.navigationevent.b bVar) {
        this.f59480h.invoke(m());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public g(@qd.l T t10, @qd.l Function1<? super androidx.navigationevent.j, Unit> function1) {
        super(t10, false, false);
        this.f59480h = function1;
        this.f59481i = new c();
        this.f59482j = new d();
        this.f59483k = new e();
        this.f59484l = new f();
    }
}