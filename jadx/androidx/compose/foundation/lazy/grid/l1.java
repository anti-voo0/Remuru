package androidx.compose.foundation.lazy.grid;

import kotlin.Metadata;

/* JADX INFO: compiled from: LazyGrid.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0015\n\u0002\b\t\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\b\u001a\u0004\b\u0007\u0010\n¨\u0006\u000b"}, d2 = {"Landroidx/compose/foundation/lazy/grid/l1;", "", "", "sizes", "positions", "<init>", "([I[I)V", "a", "[I", "b", "()[I", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
public final class l1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f10985c = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final int[] f10986a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final int[] f10987b;

    public l1(@qd.l int[] iArr, @qd.l int[] iArr2) {
        this.f10986a = iArr;
        this.f10987b = iArr2;
    }

    @qd.l
    public final int[] a() {
        return this.f10987b;
    }

    @qd.l
    public final int[] b() {
        return this.f10986a;
    }
}