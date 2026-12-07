package androidx.navigation;

import androidx.navigation.k0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NavDestinationBuilder.kt */
/* JADX INFO: loaded from: classes3.dex */
@d2
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0015\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\bR\u001c\u0010\r\u001a\b\u0012\u0002\b\u0003\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\fR*\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012\"\u0004\b\u0013\u0010\u0014R.\u0010\u001b\u001a\u0004\u0018\u00010\u00012\b\u0010\u000f\u001a\u0004\u0018\u00010\u00018\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u000b\u0010\u0018\"\u0004\b\u0019\u0010\u001aR*\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e8\u0000@@X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u0011\u001a\u0004\b\u001c\u0010\u0012\"\u0004\b\u001d\u0010\u0014R,\u0010\"\u001a\u0006\u0012\u0002\b\u00030\n2\n\u0010\u000f\u001a\u0006\u0012\u0002\b\u00030\n8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0016\u0010\u001f\"\u0004\b \u0010!¨\u0006#"}, d2 = {"Landroidx/navigation/l0;", "", "<init>", "()V", "Landroidx/navigation/k0;", "a", "()Landroidx/navigation/k0;", "Landroidx/navigation/k0$a;", "Landroidx/navigation/k0$a;", "builder", "Landroidx/navigation/g3;", "b", "Landroidx/navigation/g3;", "_type", "", "value", "c", "Z", "()Z", "g", "(Z)V", "nullable", "d", "Ljava/lang/Object;", "()Ljava/lang/Object;", "f", "(Ljava/lang/Object;)V", "defaultValue", "e", "i", "unknownDefaultValuePresent", "()Landroidx/navigation/g3;", "h", "(Landroidx/navigation/g3;)V", "type", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class l0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final k0.a f59219a = new k0.a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private g3<?> f59220b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f59221c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.m
    private Object f59222d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f59223e;

    @qd.l
    public final k0 a() {
        return this.f59219a.a();
    }

    @qd.m
    public final Object b() {
        return this.f59222d;
    }

    public final boolean c() {
        return this.f59221c;
    }

    @qd.l
    public final g3<?> d() {
        g3<?> g3Var = this.f59220b;
        if (g3Var != null) {
            return g3Var;
        }
        throw new IllegalStateException("NavType has not been set on this builder.");
    }

    public final boolean e() {
        return this.f59223e;
    }

    public final void f(@qd.m Object obj) {
        this.f59222d = obj;
        this.f59219a.b(obj);
    }

    public final void g(boolean z10) {
        this.f59221c = z10;
        this.f59219a.c(z10);
    }

    public final void h(@qd.l g3<?> value) {
        Intrinsics.p(value, "value");
        this.f59220b = value;
        this.f59219a.d(value);
    }

    public final void i(boolean z10) {
        this.f59223e = z10;
        this.f59219a.e(z10);
    }
}