package androidx.compose.ui.graphics.colorspace;

import androidx.compose.runtime.internal.y0;
import kotlin.Metadata;

/* JADX INFO: compiled from: Illuminant.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0018\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\f\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u000e\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\r\u0010\t\u001a\u0004\b\b\u0010\u000bR\u0017\u0010\u0010\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u000f\u0010\t\u001a\u0004\b\r\u0010\u000bR\u0017\u0010\u0012\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0011\u0010\t\u001a\u0004\b\u000f\u0010\u000bR\u0017\u0010\u0014\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0013\u0010\t\u001a\u0004\b\u0013\u0010\u000bR\u0017\u0010\u0016\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0015\u0010\t\u001a\u0004\b\u0015\u0010\u000bR\u0017\u0010\u0018\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0017\u0010\t\u001a\u0004\b\u0017\u0010\u000bR\u0017\u0010\u001a\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0019\u0010\t\u001a\u0004\b\u0019\u0010\u000bR\u0017\u0010\u001c\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001b\u0010\t\u001a\u0004\b\u001b\u0010\u000bR\u001a\u0010\u001e\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001d\u001a\u0004\b\u0011\u0010\u0006¨\u0006\u001f"}, d2 = {"Landroidx/compose/ui/graphics/colorspace/o;", "", "<init>", "()V", "", "k", "()[F", "Landroidx/compose/ui/graphics/colorspace/o0;", "b", "Landroidx/compose/ui/graphics/colorspace/o0;", "a", "()Landroidx/compose/ui/graphics/colorspace/o0;", "A", "c", "B", "d", "C", "e", "D50", "f", "D55", "g", "D60", "h", "D65", "i", "D75", "j", "E", "[F", "D50Xyz", "ui-graphics"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final o f32330a = new o();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private static final o0 f32331b = new o0(0.44757f, 0.40745f);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private static final o0 f32332c = new o0(0.34842f, 0.35161f);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private static final o0 f32333d = new o0(0.31006f, 0.31616f);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private static final o0 f32334e = new o0(0.34567f, 0.3585f);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private static final o0 f32335f = new o0(0.33242f, 0.34743f);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private static final o0 f32336g = new o0(0.32168f, 0.33767f);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private static final o0 f32337h = new o0(0.31271f, 0.32902f);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private static final o0 f32338i = new o0(0.29902f, 0.31485f);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.l
    private static final o0 f32339j = new o0(0.33333f, 0.33333f);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.l
    private static final float[] f32340k = {0.964212f, 1.0f, 0.825188f};

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f32341l = 8;

    private o() {
    }

    @qd.l
    public final o0 a() {
        return f32331b;
    }

    @qd.l
    public final o0 b() {
        return f32332c;
    }

    @qd.l
    public final o0 c() {
        return f32333d;
    }

    @qd.l
    public final o0 d() {
        return f32334e;
    }

    @qd.l
    public final float[] e() {
        return f32340k;
    }

    @qd.l
    public final o0 f() {
        return f32335f;
    }

    @qd.l
    public final o0 g() {
        return f32336g;
    }

    @qd.l
    public final o0 h() {
        return f32337h;
    }

    @qd.l
    public final o0 i() {
        return f32338i;
    }

    @qd.l
    public final o0 j() {
        return f32339j;
    }

    @qd.l
    public final float[] k() {
        return new float[]{0.964212f, 1.0f, 0.825188f};
    }
}