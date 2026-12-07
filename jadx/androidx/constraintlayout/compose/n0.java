package androidx.constraintlayout.compose;

import androidx.constraintlayout.compose.m0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: ConstraintLayout.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\u001d\b\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nB\u0011\b\u0016\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\u000bB\u0011\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\t\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0000¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\b\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0015\u001a\u00020\u00108\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0017\u001a\u00020\u00108\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0012\u001a\u0004\b\u0011\u0010\u0014¨\u0006\u0018"}, d2 = {"Landroidx/constraintlayout/compose/n0;", "Landroidx/constraintlayout/compose/m0$a;", "Landroidx/constraintlayout/compose/m0$d;", "Landroidx/constraintlayout/compose/m0$c;", "Landroidx/constraintlayout/compose/m0;", "Landroidx/compose/ui/unit/i;", "value", "", "valueSymbol", "<init>", "(Landroidx/compose/ui/unit/i;Ljava/lang/String;)V", "(Ljava/lang/String;)V", "(FLkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/constraintlayout/core/parser/e;", "a", "()Landroidx/constraintlayout/core/parser/e;", "Landroidx/constraintlayout/compose/o0;", "b", "Landroidx/constraintlayout/compose/o0;", "c", "()Landroidx/constraintlayout/compose/o0;", "min", "d", "max", "constraintlayout-compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
public final class n0 implements m0.a, m0.d, m0.c, m0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f38190e = 8;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final o0 f38191b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final o0 f38192c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final o0 f38193d;

    public /* synthetic */ n0(float f10, DefaultConstructorMarker defaultConstructorMarker) {
        this(f10);
    }

    @qd.l
    public final androidx.constraintlayout.core.parser.e a() {
        if (this.f38192c.b() && this.f38193d.b()) {
            return this.f38191b.a();
        }
        androidx.constraintlayout.core.parser.h hVar = new androidx.constraintlayout.core.parser.h(new char[0]);
        if (!this.f38192c.b()) {
            hVar.x0("min", this.f38192c.a());
        }
        if (!this.f38193d.b()) {
            hVar.x0("max", this.f38193d.a());
        }
        hVar.x0("value", this.f38191b.a());
        return hVar;
    }

    @qd.l
    public final o0 b() {
        return this.f38193d;
    }

    @qd.l
    public final o0 c() {
        return this.f38192c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private n0(androidx.compose.ui.unit.i iVar, String str) {
        this.f38191b = new o0(iVar, str, "base", null);
        this.f38192c = new o0(0 == true ? 1 : 0, 0 == true ? 1 : 0, "min", 0 == true ? 1 : 0);
        this.f38193d = new o0(0 == true ? 1 : 0, 0 == true ? 1 : 0, "max", 0 == true ? 1 : 0);
    }

    private n0(float f10) {
        this(androidx.compose.ui.unit.i.d(f10), (String) null);
    }

    public n0(@qd.l String str) {
        this((androidx.compose.ui.unit.i) null, str);
    }
}