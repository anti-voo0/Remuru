package androidx.compose.animation;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EnterExitTransition.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0081\b\u0018\u0000 \f2\u00020\u0001:\u0001\u001eB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0019\u001a\u0004\b\u001a\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u001b\u001a\u0004\b\u001c\u0010\u000bR\u0018\u0010 \u001a\u0006\u0012\u0002\b\u00030\u001d8PX\u0090\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001f¨\u0006!"}, d2 = {"Landroidx/compose/animation/e0;", "Landroidx/compose/animation/a3;", "Landroidx/compose/ui/layout/n;", "contentScale", "Landroidx/compose/ui/e;", "alignment", "<init>", "(Landroidx/compose/ui/layout/n;Landroidx/compose/ui/e;)V", "b", "()Landroidx/compose/ui/layout/n;", "c", "()Landroidx/compose/ui/e;", "d", "(Landroidx/compose/ui/layout/n;Landroidx/compose/ui/e;)Landroidx/compose/animation/e0;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Landroidx/compose/ui/layout/n;", "g", "Landroidx/compose/ui/e;", "f", "Landroidx/compose/animation/b3;", "a", "()Landroidx/compose/animation/b3;", "key", "animation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
public final class e0 extends a3 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    public static final a f7090d = new a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f7091e = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.layout.n f7092b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.e f7093c;

    /* JADX INFO: compiled from: EnterExitTransition.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Landroidx/compose/animation/e0$a;", "Landroidx/compose/animation/b3;", "Landroidx/compose/animation/e0;", "<init>", "()V", "animation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a implements b3<e0> {
        private a() {
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public e0(@qd.l androidx.compose.ui.layout.n nVar, @qd.l androidx.compose.ui.e eVar) {
        super(null);
        this.f7092b = nVar;
        this.f7093c = eVar;
    }

    public static e0 e(e0 e0Var, androidx.compose.ui.layout.n nVar, androidx.compose.ui.e eVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            nVar = e0Var.f7092b;
        }
        if ((i10 & 2) != 0) {
            eVar = e0Var.f7093c;
        }
        e0Var.getClass();
        return new e0(nVar, eVar);
    }

    @Override // androidx.compose.animation.a3
    @qd.l
    public b3<?> a() {
        return f7090d;
    }

    @qd.l
    public final androidx.compose.ui.layout.n b() {
        return this.f7092b;
    }

    @qd.l
    public final androidx.compose.ui.e c() {
        return this.f7093c;
    }

    @qd.l
    public final e0 d(@qd.l androidx.compose.ui.layout.n nVar, @qd.l androidx.compose.ui.e eVar) {
        return new e0(nVar, eVar);
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e0)) {
            return false;
        }
        e0 e0Var = (e0) obj;
        return Intrinsics.g(this.f7092b, e0Var.f7092b) && Intrinsics.g(this.f7093c, e0Var.f7093c);
    }

    @qd.l
    public final androidx.compose.ui.e f() {
        return this.f7093c;
    }

    @qd.l
    public final androidx.compose.ui.layout.n g() {
        return this.f7092b;
    }

    public int hashCode() {
        return this.f7093c.hashCode() + (this.f7092b.hashCode() * 31);
    }

    @qd.l
    public String toString() {
        return "ContentScaleTransitionEffect(contentScale=" + this.f7092b + ", alignment=" + this.f7093c + ')';
    }
}