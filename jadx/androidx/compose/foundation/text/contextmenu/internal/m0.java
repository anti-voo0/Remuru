package androidx.compose.foundation.text.contextmenu.internal;

import kotlin.Metadata;

/* JADX INFO: compiled from: DefaultTextContextMenuDropdownProvider.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001b\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J/\u0010\r\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0002\u001a\u00020\u00018\u0006¢\u0006\f\n\u0004\b\r\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R$\u0010\u0017\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R$\u0010\u001d\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001a\"\u0004\b\u001b\u0010\u001cR$\u0010 \u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u0012\u001a\u0004\b\u001e\u0010\u0014\"\u0004\b\u001f\u0010\u0016R$\u0010&\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b!\u0010#\"\u0004\b$\u0010%¨\u0006'"}, d2 = {"Landroidx/compose/foundation/text/contextmenu/internal/m0;", "Landroidx/compose/ui/window/v;", "popupPositionProvider", "<init>", "(Landroidx/compose/ui/window/v;)V", "Landroidx/compose/ui/unit/t;", "anchorBounds", "Landroidx/compose/ui/unit/v;", "windowSize", "Landroidx/compose/ui/unit/x;", "layoutDirection", "popupContentSize", "Landroidx/compose/ui/unit/r;", "a", "(Landroidx/compose/ui/unit/t;JLandroidx/compose/ui/unit/x;J)J", "Landroidx/compose/ui/window/v;", "b", "()Landroidx/compose/ui/window/v;", "Landroidx/compose/ui/unit/v;", "f", "()Landroidx/compose/ui/unit/v;", "j", "(Landroidx/compose/ui/unit/v;)V", "previousWindowSize", "c", "Landroidx/compose/ui/unit/x;", "()Landroidx/compose/ui/unit/x;", "g", "(Landroidx/compose/ui/unit/x;)V", "previousLayoutDirection", "d", "h", "previousPopupContentSize", "e", "Landroidx/compose/ui/unit/r;", "()Landroidx/compose/ui/unit/r;", "i", "(Landroidx/compose/ui/unit/r;)V", "previousPosition", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class m0 implements androidx.compose.ui.window.v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.window.v f13310a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private androidx.compose.ui.unit.v f13311b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.m
    private androidx.compose.ui.unit.x f13312c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.m
    private androidx.compose.ui.unit.v f13313d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.m
    private androidx.compose.ui.unit.r f13314e;

    public m0(@qd.l androidx.compose.ui.window.v vVar) {
        this.f13310a = vVar;
    }

    @Override // androidx.compose.ui.window.v
    public long a(@qd.l androidx.compose.ui.unit.t tVar, long j10, @qd.l androidx.compose.ui.unit.x xVar, long j11) {
        androidx.compose.ui.unit.r rVar = this.f13314e;
        if (rVar != null) {
            androidx.compose.ui.unit.v vVar = this.f13311b;
            if ((vVar == null ? false : androidx.compose.ui.unit.v.h(vVar.q(), j10)) && this.f13312c == xVar) {
                androidx.compose.ui.unit.v vVar2 = this.f13313d;
                if (vVar2 != null ? androidx.compose.ui.unit.v.h(vVar2.q(), j11) : false) {
                    return rVar.x();
                }
            }
        }
        long jA = this.f13310a.a(tVar, j10, xVar, j11);
        this.f13311b = androidx.compose.ui.unit.v.b(j10);
        this.f13312c = xVar;
        this.f13313d = androidx.compose.ui.unit.v.b(j11);
        this.f13314e = androidx.compose.ui.unit.r.c(jA);
        return jA;
    }

    @qd.l
    public final androidx.compose.ui.window.v b() {
        return this.f13310a;
    }

    @qd.m
    public final androidx.compose.ui.unit.x c() {
        return this.f13312c;
    }

    @qd.m
    public final androidx.compose.ui.unit.v d() {
        return this.f13313d;
    }

    @qd.m
    public final androidx.compose.ui.unit.r e() {
        return this.f13314e;
    }

    @qd.m
    public final androidx.compose.ui.unit.v f() {
        return this.f13311b;
    }

    public final void g(@qd.m androidx.compose.ui.unit.x xVar) {
        this.f13312c = xVar;
    }

    public final void h(@qd.m androidx.compose.ui.unit.v vVar) {
        this.f13313d = vVar;
    }

    public final void i(@qd.m androidx.compose.ui.unit.r rVar) {
        this.f13314e = rVar;
    }

    public final void j(@qd.m androidx.compose.ui.unit.v vVar) {
        this.f13311b = vVar;
    }
}