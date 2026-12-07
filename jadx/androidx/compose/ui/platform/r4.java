package androidx.compose.ui.platform;

import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: SemanticsUtils.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00000\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00000\u00048\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u000e\u0010\u0014R$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017\"\u0004\b\u0018\u0010\u0019R$\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u0016\u001a\u0004\b\u001a\u0010\u0017\"\u0004\b\u001b\u0010\u0019R$\u0010\n\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u001c\u001a\u0004\b\u0012\u0010\u001d\"\u0004\b\u001e\u0010\u001fR$\u0010\u000b\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010\u001c\u001a\u0004\b \u0010\u001d\"\u0004\b!\u0010\u001fR\u0014\u0010%\u001a\u00020\"8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b#\u0010$¨\u0006&"}, d2 = {"Landroidx/compose/ui/platform/r4;", "Landroidx/compose/ui/node/a2;", "", "semanticsNodeId", "", "allScopes", "", "oldXValue", "oldYValue", "Landroidx/compose/ui/semantics/p;", "horizontalScrollAxisRange", "verticalScrollAxisRange", "<init>", "(ILjava/util/List;Ljava/lang/Float;Ljava/lang/Float;Landroidx/compose/ui/semantics/p;Landroidx/compose/ui/semantics/p;)V", "a", "I", "e", "()I", "b", "Ljava/util/List;", "()Ljava/util/List;", "c", "Ljava/lang/Float;", "()Ljava/lang/Float;", "h", "(Ljava/lang/Float;)V", "d", "i", "Landroidx/compose/ui/semantics/p;", "()Landroidx/compose/ui/semantics/p;", "g", "(Landroidx/compose/ui/semantics/p;)V", "f", "j", "", "E3", "()Z", "isValidOwnerScope", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
public final class r4 implements androidx.compose.ui.node.a2 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f35658g = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f35659a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final List<r4> f35660b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.m
    private Float f35661c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.m
    private Float f35662d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.m
    private androidx.compose.ui.semantics.p f35663e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.m
    private androidx.compose.ui.semantics.p f35664f;

    public r4(int i10, @qd.l List<r4> list, @qd.m Float f10, @qd.m Float f11, @qd.m androidx.compose.ui.semantics.p pVar, @qd.m androidx.compose.ui.semantics.p pVar2) {
        this.f35659a = i10;
        this.f35660b = list;
        this.f35661c = f10;
        this.f35662d = f11;
        this.f35663e = pVar;
        this.f35664f = pVar2;
    }

    @Override // androidx.compose.ui.node.a2
    public boolean E3() {
        return this.f35660b.contains(this);
    }

    @qd.l
    public final List<r4> a() {
        return this.f35660b;
    }

    @qd.m
    public final androidx.compose.ui.semantics.p b() {
        return this.f35663e;
    }

    @qd.m
    public final Float c() {
        return this.f35661c;
    }

    @qd.m
    public final Float d() {
        return this.f35662d;
    }

    public final int e() {
        return this.f35659a;
    }

    @qd.m
    public final androidx.compose.ui.semantics.p f() {
        return this.f35664f;
    }

    public final void g(@qd.m androidx.compose.ui.semantics.p pVar) {
        this.f35663e = pVar;
    }

    public final void h(@qd.m Float f10) {
        this.f35661c = f10;
    }

    public final void i(@qd.m Float f10) {
        this.f35662d = f10;
    }

    public final void j(@qd.m androidx.compose.ui.semantics.p pVar) {
        this.f35664f = pVar;
    }
}