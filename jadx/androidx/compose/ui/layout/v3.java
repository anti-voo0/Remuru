package androidx.compose.ui.layout;

import kotlin.Metadata;

/* JADX INFO: compiled from: WindowInsetsRulers.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001R\u0014\u0010\u0005\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0004R\u0014\u0010\t\u001a\u00020\b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\nR\u0014\u0010\u0010\u001a\u00020\r8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0014\u001a\u00020\u00118'X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\r8'X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u000f\u0082\u0001\u0003\u0017\u0018\u0019ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u001aÀ\u0006\u0001"}, d2 = {"Landroidx/compose/ui/layout/v3;", "", "Landroidx/compose/ui/layout/x2;", "getSource", "()Landroidx/compose/ui/layout/x2;", "source", "c", "target", "", "isVisible", "()Z", "b", "isAnimating", "", "d", "()F", "fraction", "", "a", "()J", "durationMillis", "getAlpha", "alpha", "Landroidx/compose/ui/layout/x;", "Landroidx/compose/ui/layout/q1;", "Landroidx/compose/ui/layout/w2;", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface v3 {
    @androidx.annotation.g0(from = 0)
    long a();

    boolean b();

    @qd.l
    x2 c();

    float d();

    @androidx.annotation.x(from = 0.0d, to = 1.0d)
    float getAlpha();

    @qd.l
    x2 getSource();

    boolean isVisible();
}