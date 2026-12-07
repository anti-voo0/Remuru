package androidx.compose.ui.graphics;

import kotlin.Metadata;

/* JADX INFO: compiled from: PixelMap.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nJ$\u0010\u000e\u001a\u00020\r2\b\b\u0001\u0010\u000b\u001a\u00020\u00042\b\b\u0001\u0010\f\u001a\u00020\u0004H\u0086\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0017\u0010\u0015R\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0013\u001a\u0004\b\u0016\u0010\u0015R\u0017\u0010\b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0013\u001a\u0004\b\u0018\u0010\u0015¨\u0006\u0019"}, d2 = {"Landroidx/compose/ui/graphics/r4;", "", "", "buffer", "", "width", "height", "bufferOffset", "stride", "<init>", "([IIIII)V", "x", "y", "Landroidx/compose/ui/graphics/h2;", "a", "(II)J", "[I", "b", "()[I", "I", "f", "()I", "c", "d", "e", "ui-graphics"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
public final class r4 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f32886f = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final int[] f32887a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f32888b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f32889c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f32890d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f32891e;

    public r4(@qd.l int[] iArr, int i10, int i11, int i12, int i13) {
        this.f32887a = iArr;
        this.f32888b = i10;
        this.f32889c = i11;
        this.f32890d = i12;
        this.f32891e = i13;
    }

    public final long a(@androidx.annotation.g0(from = 0) int i10, @androidx.annotation.g0(from = 0) int i11) {
        return j2.b(this.f32887a[androidx.compose.runtime.composer.gapbuffer.b.a(i11, this.f32891e, this.f32890d, i10)]);
    }

    @qd.l
    public final int[] b() {
        return this.f32887a;
    }

    public final int c() {
        return this.f32890d;
    }

    public final int d() {
        return this.f32889c;
    }

    public final int e() {
        return this.f32891e;
    }

    public final int f() {
        return this.f32888b;
    }
}