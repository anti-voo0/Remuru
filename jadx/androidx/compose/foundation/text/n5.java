package androidx.compose.foundation.text;

import androidx.compose.ui.text.font.y;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TextFieldSize.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u001f\b\u0002\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ5\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0001¢\u0006\u0004\b\u0011\u0010\fR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\u001e\"\u0004\b\u001f\u0010 R\"\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\"\u0010\n\u001a\u00020\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R$\u0010.\u001a\u00020\r2\u0006\u0010,\u001a\u00020\r8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\"\u0010-\u001a\u0004\b&\u0010\u000f¨\u0006/"}, d2 = {"Landroidx/compose/foundation/text/n5;", "", "Landroidx/compose/ui/unit/x;", "layoutDirection", "Landroidx/compose/ui/unit/e;", "density", "Landroidx/compose/ui/text/font/y$b;", "fontFamilyResolver", "Landroidx/compose/ui/text/v4;", "resolvedStyle", "typeface", "<init>", "(Landroidx/compose/ui/unit/x;Landroidx/compose/ui/unit/e;Landroidx/compose/ui/text/font/y$b;Landroidx/compose/ui/text/v4;Ljava/lang/Object;)V", "Landroidx/compose/ui/unit/v;", "a", "()J", "", "m", "Landroidx/compose/ui/unit/x;", "d", "()Landroidx/compose/ui/unit/x;", "j", "(Landroidx/compose/ui/unit/x;)V", "b", "Landroidx/compose/ui/unit/e;", "()Landroidx/compose/ui/unit/e;", "h", "(Landroidx/compose/ui/unit/e;)V", "c", "Landroidx/compose/ui/text/font/y$b;", "()Landroidx/compose/ui/text/font/y$b;", "i", "(Landroidx/compose/ui/text/font/y$b;)V", "Landroidx/compose/ui/text/v4;", "f", "()Landroidx/compose/ui/text/v4;", "k", "(Landroidx/compose/ui/text/v4;)V", "e", "Ljava/lang/Object;", "g", "()Ljava/lang/Object;", "l", "(Ljava/lang/Object;)V", "value", "J", "minSize", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class n5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private androidx.compose.ui.unit.x f15010a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private androidx.compose.ui.unit.e f15011b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private y.b f15012c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private androidx.compose.ui.text.v4 f15013d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private Object f15014e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f15015f = a();

    public n5(@qd.l androidx.compose.ui.unit.x xVar, @qd.l androidx.compose.ui.unit.e eVar, @qd.l y.b bVar, @qd.l androidx.compose.ui.text.v4 v4Var, @qd.l Object obj) {
        this.f15010a = xVar;
        this.f15011b = eVar;
        this.f15012c = bVar;
        this.f15013d = v4Var;
        this.f15014e = obj;
    }

    private final long a() {
        return z6.b(this.f15013d, this.f15011b, this.f15012c, null, 0, 24, null);
    }

    @qd.l
    public final androidx.compose.ui.unit.e b() {
        return this.f15011b;
    }

    @qd.l
    public final y.b c() {
        return this.f15012c;
    }

    @qd.l
    public final androidx.compose.ui.unit.x d() {
        return this.f15010a;
    }

    public final long e() {
        return this.f15015f;
    }

    @qd.l
    public final androidx.compose.ui.text.v4 f() {
        return this.f15013d;
    }

    @qd.l
    public final Object g() {
        return this.f15014e;
    }

    public final void h(@qd.l androidx.compose.ui.unit.e eVar) {
        this.f15011b = eVar;
    }

    public final void i(@qd.l y.b bVar) {
        this.f15012c = bVar;
    }

    public final void j(@qd.l androidx.compose.ui.unit.x xVar) {
        this.f15010a = xVar;
    }

    public final void k(@qd.l androidx.compose.ui.text.v4 v4Var) {
        this.f15013d = v4Var;
    }

    public final void l(@qd.l Object obj) {
        this.f15014e = obj;
    }

    public final void m(@qd.l androidx.compose.ui.unit.x xVar, @qd.l androidx.compose.ui.unit.e eVar, @qd.l y.b bVar, @qd.l androidx.compose.ui.text.v4 v4Var, @qd.l Object obj) {
        if (xVar == this.f15010a && Intrinsics.g(eVar, this.f15011b) && Intrinsics.g(bVar, this.f15012c) && Intrinsics.g(v4Var, this.f15013d) && Intrinsics.g(obj, this.f15014e)) {
            return;
        }
        this.f15010a = xVar;
        this.f15011b = eVar;
        this.f15012c = bVar;
        this.f15013d = v4Var;
        this.f15014e = obj;
        this.f15015f = a();
    }
}