package androidx.window.core;

import android.graphics.Rect;
import com.hivemq.client.internal.shaded.io.netty.util.internal.StringUtil;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Bounds.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0000\u0018\u0000 \u001d2\u00020\u0001:\u0001\u0017B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bB\u0011\b\u0016\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0007\u0010\u000bJ\r\u0010\f\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u0016R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0018\u001a\u0004\b\u001b\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0018\u001a\u0004\b\u001d\u0010\u0016R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0018\u001a\u0004\b\u001a\u0010\u0016R\u0011\u0010\u001f\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u0016R\u0011\u0010 \u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u0016R\u0011\u0010#\u001a\u00020\u00128F¢\u0006\u0006\u001a\u0004\b!\u0010\"R\u0011\u0010%\u001a\u00020\u00128F¢\u0006\u0006\u001a\u0004\b$\u0010\"¨\u0006&"}, d2 = {"Landroidx/window/core/c;", "", "", "left", "top", "right", "bottom", "<init>", "(IIII)V", "Landroid/graphics/Rect;", "rect", "(Landroid/graphics/Rect;)V", "j", "()Landroid/graphics/Rect;", "", "toString", "()Ljava/lang/String;", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "a", "I", "d", "b", "f", "c", "e", "g", "width", "height", "h", "()Z", "isEmpty", "i", "isZero", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    public static final a f64276e = new a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private static final c f64277f = new c(0, 0, 0, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f64278a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f64279b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f64280c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f64281d;

    /* JADX INFO: compiled from: Bounds.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/window/core/c$a;", "", "<init>", "()V", "Landroidx/window/core/c;", "EMPTY_BOUNDS", "Landroidx/window/core/c;", "a", "()Landroidx/window/core/c;", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        @qd.l
        public final c a() {
            return c.f64277f;
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public c(int i10, int i11, int i12, int i13) {
        this.f64278a = i10;
        this.f64279b = i11;
        this.f64280c = i12;
        this.f64281d = i13;
        if (i10 > i12) {
            throw new IllegalArgumentException(androidx.compose.foundation.text.input.j.a("Left must be less than or equal to right, left: ", i10, ", right: ", i12).toString());
        }
        if (i11 > i13) {
            throw new IllegalArgumentException(androidx.compose.foundation.text.input.j.a("top must be less than or equal to bottom, top: ", i11, ", bottom: ", i13).toString());
        }
    }

    public final int b() {
        return this.f64281d;
    }

    public final int c() {
        return this.f64281d - this.f64279b;
    }

    public final int d() {
        return this.f64278a;
    }

    public final int e() {
        return this.f64280c;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!c.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        Intrinsics.n(obj, "null cannot be cast to non-null type androidx.window.core.Bounds");
        c cVar = (c) obj;
        return this.f64278a == cVar.f64278a && this.f64279b == cVar.f64279b && this.f64280c == cVar.f64280c && this.f64281d == cVar.f64281d;
    }

    public final int f() {
        return this.f64279b;
    }

    public final int g() {
        return this.f64280c - this.f64278a;
    }

    public final boolean h() {
        return c() == 0 || g() == 0;
    }

    public int hashCode() {
        return (((((this.f64278a * 31) + this.f64279b) * 31) + this.f64280c) * 31) + this.f64281d;
    }

    public final boolean i() {
        return c() == 0 && g() == 0;
    }

    @qd.l
    public final Rect j() {
        return new Rect(this.f64278a, this.f64279b, this.f64280c, this.f64281d);
    }

    @qd.l
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(c.class.getSimpleName());
        sb2.append(" { [");
        sb2.append(this.f64278a);
        sb2.append(StringUtil.COMMA);
        sb2.append(this.f64279b);
        sb2.append(StringUtil.COMMA);
        sb2.append(this.f64280c);
        sb2.append(StringUtil.COMMA);
        return android.support.v4.media.b.a(sb2, this.f64281d, "] }");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public c(@qd.l Rect rect) {
        this(rect.left, rect.top, rect.right, rect.bottom);
        Intrinsics.p(rect, "rect");
    }
}