package androidx.compose.foundation.layout;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Size.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0002\u0018\u0000 \u000f2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001 B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0013\u0010\u0012\u001a\u00020\u000e*\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0096\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u001cR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u001f¨\u0006!"}, d2 = {"Landroidx/compose/foundation/layout/r2;", "Landroidx/compose/ui/node/g1;", "Landroidx/compose/foundation/layout/t2;", "Landroidx/compose/foundation/layout/j2;", "direction", "", "fraction", "", "inspectorName", "<init>", "(Landroidx/compose/foundation/layout/j2;FLjava/lang/String;)V", "e", "()Landroidx/compose/foundation/layout/t2;", "node", "", "f", "(Landroidx/compose/foundation/layout/t2;)V", "Landroidx/compose/ui/platform/n2;", "c", "(Landroidx/compose/ui/platform/n2;)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "Landroidx/compose/foundation/layout/j2;", "d", "F", "Ljava/lang/String;", "a", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class r2 extends androidx.compose.ui.node.g1<t2> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    public static final a f10370f = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final j2 f10371c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f10372d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final String f10373e;

    /* JADX INFO: compiled from: Size.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\t\u0010\bJ\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\n\u0010\b¨\u0006\u000b"}, d2 = {"Landroidx/compose/foundation/layout/r2$a;", "", "<init>", "()V", "", "fraction", "Landroidx/compose/foundation/layout/r2;", "c", "(F)Landroidx/compose/foundation/layout/r2;", "a", "b", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        @androidx.compose.runtime.a9
        @qd.l
        public final r2 a(float f10) {
            return new r2(j2.Vertical, f10, "fillMaxHeight");
        }

        @androidx.compose.runtime.a9
        @qd.l
        public final r2 b(float f10) {
            return new r2(j2.Both, f10, "fillMaxSize");
        }

        @androidx.compose.runtime.a9
        @qd.l
        public final r2 c(float f10) {
            return new r2(j2.Horizontal, f10, "fillMaxWidth");
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public r2(@qd.l j2 j2Var, float f10, @qd.l String str) {
        this.f10371c = j2Var;
        this.f10372d = f10;
        this.f10373e = str;
    }

    @Override // androidx.compose.ui.node.g1
    public void c(@qd.l androidx.compose.ui.platform.n2 n2Var) {
        n2Var.d(this.f10373e);
        n2Var.b().c("fraction", Float.valueOf(this.f10372d));
    }

    @Override // androidx.compose.ui.node.g1
    @qd.l
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public t2 a() {
        return new t2(this.f10371c, this.f10372d);
    }

    @Override // androidx.compose.ui.node.g1
    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r2)) {
            return false;
        }
        r2 r2Var = (r2) obj;
        return this.f10371c == r2Var.f10371c && this.f10372d == r2Var.f10372d;
    }

    @Override // androidx.compose.ui.node.g1
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public void d(@qd.l t2 t2Var) {
        t2Var.kc(this.f10371c);
        t2Var.lc(this.f10372d);
    }

    @Override // androidx.compose.ui.node.g1
    public int hashCode() {
        return Float.hashCode(this.f10372d) + (this.f10371c.hashCode() * 31);
    }
}