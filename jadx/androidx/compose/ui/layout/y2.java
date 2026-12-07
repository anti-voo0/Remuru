package androidx.compose.ui.layout;

import androidx.compose.foundation.layout.bc;
import kotlin.Metadata;

/* JADX INFO: compiled from: RectRulers.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\b\u0002\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007R\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tR\"\u0010\u0010\u001a\u00020\n8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000b\u0010\u000fR\"\u0010\u0018\u001a\u00020\u00118\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\"\u0010\u001a\u001a\u00020\n8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\f\u001a\u0004\b\u0019\u0010\u000e\"\u0004\b\u0012\u0010\u000fR\"\u0010\u001c\u001a\u00020\u00118\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\b\u0010\u0015\"\u0004\b\u001b\u0010\u0017¨\u0006\u001d"}, d2 = {"Landroidx/compose/ui/layout/y2;", "Landroidx/compose/ui/layout/x2;", "", "name", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "b", "Ljava/lang/String;", "Landroidx/compose/ui/layout/u3;", "c", "Landroidx/compose/ui/layout/u3;", "H", "()Landroidx/compose/ui/layout/u3;", "(Landroidx/compose/ui/layout/u3;)V", "left", "Landroidx/compose/ui/layout/v;", "d", "Landroidx/compose/ui/layout/v;", "e", "()Landroidx/compose/ui/layout/v;", "f", "(Landroidx/compose/ui/layout/v;)V", "top", "G", "right", "a", "bottom", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class y2 implements x2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private final String f34424b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private u3 f34425c = new u3(null, 0 == true ? 1 : 0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private v f34426d = new v(0 == true ? 1 : 0, 0 == true ? 1 : 0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private u3 f34427e = new u3(0 == true ? 1 : 0, 0 == true ? 1 : 0);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private v f34428f = new v(0 == true ? 1 : 0, 0 == true ? 1 : 0);

    /* JADX WARN: Multi-variable type inference failed */
    public y2(@qd.m String str) {
        this.f34424b = str;
    }

    @Override // androidx.compose.ui.layout.x2
    @qd.l
    public u3 G() {
        return this.f34427e;
    }

    @Override // androidx.compose.ui.layout.x2
    @qd.l
    public u3 H() {
        return this.f34425c;
    }

    public void a(@qd.l v vVar) {
        this.f34428f = vVar;
    }

    @Override // androidx.compose.ui.layout.x2
    @qd.l
    public v b() {
        return this.f34428f;
    }

    public void c(@qd.l u3 u3Var) {
        this.f34425c = u3Var;
    }

    public void d(@qd.l u3 u3Var) {
        this.f34427e = u3Var;
    }

    @Override // androidx.compose.ui.layout.x2
    @qd.l
    public v e() {
        return this.f34426d;
    }

    public void f(@qd.l v vVar) {
        this.f34426d = vVar;
    }

    @qd.l
    public String toString() {
        return this.f34424b != null ? bc.a(new StringBuilder("RectRulers("), this.f34424b, ')') : super.toString();
    }
}