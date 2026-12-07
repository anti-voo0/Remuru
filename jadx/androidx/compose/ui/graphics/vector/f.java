package androidx.compose.ui.graphics.vector;

import androidx.compose.runtime.internal.y0;
import androidx.compose.ui.graphics.vector.h;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: PathBuilder.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b'\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0004\u001a\u00020\u0000¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\t\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\r\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\nJ\u001d\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\u000e\u0010\nJ\u001d\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\nJ\u0015\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\u0012\u0010\u0011J\u0015\u0010\u0013\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\u0013\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u0006¢\u0006\u0004\b\u0014\u0010\u0011J=\u0010\u001b\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u0006¢\u0006\u0004\b\u001b\u0010\u001cJ=\u0010#\u001a\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u00062\u0006\u0010!\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\u0006¢\u0006\u0004\b#\u0010\u001cJ-\u0010$\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u0006¢\u0006\u0004\b$\u0010%J-\u0010&\u001a\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u0006¢\u0006\u0004\b&\u0010%J-\u0010'\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u0006¢\u0006\u0004\b'\u0010%J-\u0010(\u001a\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u0006¢\u0006\u0004\b(\u0010%J\u001d\u0010)\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0006¢\u0006\u0004\b)\u0010\nJ\u001d\u0010*\u001a\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u0006¢\u0006\u0004\b*\u0010\nJE\u00101\u001a\u00020\u00002\u0006\u0010+\u001a\u00020\u00062\u0006\u0010,\u001a\u00020\u00062\u0006\u0010-\u001a\u00020\u00062\u0006\u0010/\u001a\u00020.2\u0006\u00100\u001a\u00020.2\u0006\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0006¢\u0006\u0004\b1\u00102JE\u00103\u001a\u00020\u00002\u0006\u00101\u001a\u00020\u00062\u0006\u00103\u001a\u00020\u00062\u0006\u0010-\u001a\u00020\u00062\u0006\u0010/\u001a\u00020.2\u0006\u00100\u001a\u00020.2\u0006\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u0006¢\u0006\u0004\b3\u00102R$\u00108\u001a\u0012\u0012\u0004\u0012\u00020504j\b\u0012\u0004\u0012\u000205`68\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00107R\u0017\u0010<\u001a\b\u0012\u0004\u0012\u000205098F¢\u0006\u0006\u001a\u0004\b:\u0010;¨\u0006="}, d2 = {"Landroidx/compose/ui/graphics/vector/f;", "", "<init>", "()V", "c", "()Landroidx/compose/ui/graphics/vector/f;", "", "x", "y", "k", "(FF)Landroidx/compose/ui/graphics/vector/f;", "dx", "dy", "l", "i", "j", "g", "(F)Landroidx/compose/ui/graphics/vector/f;", "h", "s", "t", "x1", "y1", "x2", "y2", "x3", "y3", "d", "(FFFFFF)Landroidx/compose/ui/graphics/vector/f;", "dx1", "dy1", "dx2", "dy2", "dx3", "dy3", "e", "o", "(FFFF)Landroidx/compose/ui/graphics/vector/f;", "p", "m", "n", "q", "r", "horizontalEllipseRadius", "verticalEllipseRadius", "theta", "", "isMoreThanHalf", "isPositiveArc", "a", "(FFFZZFF)Landroidx/compose/ui/graphics/vector/f;", "b", "Ljava/util/ArrayList;", "Landroidx/compose/ui/graphics/vector/h;", "Lkotlin/collections/ArrayList;", "Ljava/util/ArrayList;", "_nodes", "", "f", "()Ljava/util/List;", "nodes", "ui-graphics"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
public final class f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f33133b = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final ArrayList<h> f33134a = new ArrayList<>(32);

    @qd.l
    public final f a(float f10, float f11, float f12, boolean z10, boolean z11, float f13, float f14) {
        this.f33134a.add(new h.a(f10, f11, f12, z10, z11, f13, f14));
        return this;
    }

    @qd.l
    public final f b(float f10, float f11, float f12, boolean z10, boolean z11, float f13, float f14) {
        this.f33134a.add(new h.j(f10, f11, f12, z10, z11, f13, f14));
        return this;
    }

    @qd.l
    public final f c() {
        this.f33134a.add(h.b.f33170d);
        return this;
    }

    @qd.l
    public final f d(float f10, float f11, float f12, float f13, float f14, float f15) {
        this.f33134a.add(new h.c(f10, f11, f12, f13, f14, f15));
        return this;
    }

    @qd.l
    public final f e(float f10, float f11, float f12, float f13, float f14, float f15) {
        this.f33134a.add(new h.k(f10, f11, f12, f13, f14, f15));
        return this;
    }

    @qd.l
    public final List<h> f() {
        return this.f33134a;
    }

    @qd.l
    public final f g(float f10) {
        this.f33134a.add(new h.d(f10));
        return this;
    }

    @qd.l
    public final f h(float f10) {
        this.f33134a.add(new h.l(f10));
        return this;
    }

    @qd.l
    public final f i(float f10, float f11) {
        this.f33134a.add(new h.e(f10, f11));
        return this;
    }

    @qd.l
    public final f j(float f10, float f11) {
        this.f33134a.add(new h.m(f10, f11));
        return this;
    }

    @qd.l
    public final f k(float f10, float f11) {
        this.f33134a.add(new h.f(f10, f11));
        return this;
    }

    @qd.l
    public final f l(float f10, float f11) {
        this.f33134a.add(new h.n(f10, f11));
        return this;
    }

    @qd.l
    public final f m(float f10, float f11, float f12, float f13) {
        this.f33134a.add(new h.g(f10, f11, f12, f13));
        return this;
    }

    @qd.l
    public final f n(float f10, float f11, float f12, float f13) {
        this.f33134a.add(new h.o(f10, f11, f12, f13));
        return this;
    }

    @qd.l
    public final f o(float f10, float f11, float f12, float f13) {
        this.f33134a.add(new h.C0240h(f10, f11, f12, f13));
        return this;
    }

    @qd.l
    public final f p(float f10, float f11, float f12, float f13) {
        this.f33134a.add(new h.p(f10, f11, f12, f13));
        return this;
    }

    @qd.l
    public final f q(float f10, float f11) {
        this.f33134a.add(new h.i(f10, f11));
        return this;
    }

    @qd.l
    public final f r(float f10, float f11) {
        this.f33134a.add(new h.q(f10, f11));
        return this;
    }

    @qd.l
    public final f s(float f10) {
        this.f33134a.add(new h.s(f10));
        return this;
    }

    @qd.l
    public final f t(float f10) {
        this.f33134a.add(new h.r(f10));
        return this;
    }
}