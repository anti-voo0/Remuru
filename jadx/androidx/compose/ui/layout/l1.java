package androidx.compose.ui.layout;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: LayoutInfo.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\f\u0010\u0012R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00018\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0013\u001a\u0004\b\u0010\u0010\u0014¨\u0006\u0015"}, d2 = {"Landroidx/compose/ui/layout/l1;", "", "Landroidx/compose/ui/g0;", "modifier", "Landroidx/compose/ui/layout/j0;", "coordinates", "extra", "<init>", "(Landroidx/compose/ui/g0;Landroidx/compose/ui/layout/j0;Ljava/lang/Object;)V", "", "toString", "()Ljava/lang/String;", "a", "Landroidx/compose/ui/g0;", "c", "()Landroidx/compose/ui/g0;", "b", "Landroidx/compose/ui/layout/j0;", "()Landroidx/compose/ui/layout/j0;", "Ljava/lang/Object;", "()Ljava/lang/Object;", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
public final class l1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f34202d = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.g0 f34203a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final j0 f34204b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.m
    private final Object f34205c;

    public l1(@qd.l androidx.compose.ui.g0 g0Var, @qd.l j0 j0Var, @qd.m Object obj) {
        this.f34203a = g0Var;
        this.f34204b = j0Var;
        this.f34205c = obj;
    }

    @qd.l
    public final j0 a() {
        return this.f34204b;
    }

    @qd.m
    public final Object b() {
        return this.f34205c;
    }

    @qd.l
    public final androidx.compose.ui.g0 c() {
        return this.f34203a;
    }

    @qd.l
    public String toString() {
        StringBuilder sb2 = new StringBuilder("ModifierInfo(");
        sb2.append(this.f34203a);
        sb2.append(", ");
        sb2.append(this.f34204b);
        sb2.append(", ");
        return androidx.compose.foundation.text.modifiers.g.a(sb2, this.f34205c, ')');
    }

    public /* synthetic */ l1(androidx.compose.ui.g0 g0Var, j0 j0Var, Object obj, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(g0Var, j0Var, (i10 & 4) != 0 ? null : obj);
    }
}