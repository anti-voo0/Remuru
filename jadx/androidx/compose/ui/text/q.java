package androidx.compose.ui.text;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Html.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\b\b\u0081\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ.\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0013\u0010\fJ\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0018\u001a\u0004\b\u0019\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u001a\u001a\u0004\b\u001b\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u001a\u001a\u0004\b\u001c\u0010\f¨\u0006\u001d"}, d2 = {"Landroidx/compose/ui/text/q;", "", "Landroidx/compose/ui/text/p;", "bullet", "", "indentationLevel", "start", "<init>", "(Landroidx/compose/ui/text/p;II)V", "a", "()Landroidx/compose/ui/text/p;", "b", "()I", "c", "d", "(Landroidx/compose/ui/text/p;II)Landroidx/compose/ui/text/q;", "", "toString", "()Ljava/lang/String;", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "Landroidx/compose/ui/text/p;", "f", "I", "g", "h", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
public final class q {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f36971d = androidx.compose.ui.graphics.drawscope.i.f32411a;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final p f36972a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f36973b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f36974c;

    public q(@qd.l p pVar, int i10, int i11) {
        this.f36972a = pVar;
        this.f36973b = i10;
        this.f36974c = i11;
    }

    public static q e(q qVar, p pVar, int i10, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            pVar = qVar.f36972a;
        }
        if ((i12 & 2) != 0) {
            i10 = qVar.f36973b;
        }
        if ((i12 & 4) != 0) {
            i11 = qVar.f36974c;
        }
        qVar.getClass();
        return new q(pVar, i10, i11);
    }

    @qd.l
    public final p a() {
        return this.f36972a;
    }

    public final int b() {
        return this.f36973b;
    }

    public final int c() {
        return this.f36974c;
    }

    @qd.l
    public final q d(@qd.l p pVar, int i10, int i11) {
        return new q(pVar, i10, i11);
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return Intrinsics.g(this.f36972a, qVar.f36972a) && this.f36973b == qVar.f36973b && this.f36974c == qVar.f36974c;
    }

    @qd.l
    public final p f() {
        return this.f36972a;
    }

    public final int g() {
        return this.f36973b;
    }

    public final int h() {
        return this.f36974c;
    }

    public int hashCode() {
        return Integer.hashCode(this.f36974c) + androidx.compose.animation.core.r1.a(this.f36973b, this.f36972a.hashCode() * 31, 31);
    }

    @qd.l
    public String toString() {
        StringBuilder sb2 = new StringBuilder("BulletSpanWithLevel(bullet=");
        sb2.append(this.f36972a);
        sb2.append(", indentationLevel=");
        sb2.append(this.f36973b);
        sb2.append(", start=");
        return androidx.collection.j0.a(sb2, this.f36974c, ')');
    }
}