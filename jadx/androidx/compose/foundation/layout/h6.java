package androidx.compose.foundation.layout;

import kotlin.Metadata;

/* JADX INFO: compiled from: Grid.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0011\b\u0002\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\r\u001a\u0004\b\u0010\u0010\u000fR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0012\u001a\u0004\b\u0015\u0010\u0014R\u0017\u0010\b\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0012\u001a\u0004\b\f\u0010\u0014R\u0017\u0010\t\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0011\u0010\u0014¨\u0006\u0016"}, d2 = {"Landroidx/compose/foundation/layout/h6;", "", "", "columnWidths", "rowHeights", "", "totalWidth", "totalHeight", "columnGapPx", "rowGapPx", "<init>", "([I[IIIII)V", "a", "[I", "b", "()[I", "d", "c", "I", "f", "()I", "e", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class h6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final int[] f10023a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final int[] f10024b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f10025c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f10026d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f10027e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f10028f;

    public h6(@qd.l int[] iArr, @qd.l int[] iArr2, int i10, int i11, int i12, int i13) {
        this.f10023a = iArr;
        this.f10024b = iArr2;
        this.f10025c = i10;
        this.f10026d = i11;
        this.f10027e = i12;
        this.f10028f = i13;
    }

    public final int a() {
        return this.f10027e;
    }

    @qd.l
    public final int[] b() {
        return this.f10023a;
    }

    public final int c() {
        return this.f10028f;
    }

    @qd.l
    public final int[] d() {
        return this.f10024b;
    }

    public final int e() {
        return this.f10026d;
    }

    public final int f() {
        return this.f10025c;
    }
}