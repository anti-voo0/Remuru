package androidx.compose.ui.graphics;

import kotlin.Metadata;

/* JADX INFO: compiled from: PathMeasure.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J1\u0010\t\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\t\u0010\nJ!\u0010\u000e\u001a\u00020\r2\b\u0010\u000b\u001a\u0004\u0018\u00010\u00052\u0006\u0010\f\u001a\u00020\u0007H&¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u0002H&¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u0002H&¢\u0006\u0004\b\u0014\u0010\u0013R\u0014\u0010\u0017\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0018À\u0006\u0003"}, d2 = {"Landroidx/compose/ui/graphics/l4;", "", "", "startDistance", "stopDistance", "Landroidx/compose/ui/graphics/d4;", "destination", "", "startWithMoveTo", "b", "(FFLandroidx/compose/ui/graphics/d4;Z)Z", "path", "forceClosed", "", "d", "(Landroidx/compose/ui/graphics/d4;Z)V", "distance", "Lo0/g;", "e", "(F)J", "a", "getLength", "()F", "length", "ui-graphics"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface l4 {

    /* JADX INFO: compiled from: PathMeasure.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a {
    }

    static /* synthetic */ boolean c(l4 l4Var, float f10, float f11, d4 d4Var, boolean z10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getSegment");
        }
        if ((i10 & 8) != 0) {
            z10 = true;
        }
        return l4Var.b(f10, f11, d4Var, z10);
    }

    long a(float f10);

    boolean b(float f10, float f11, @qd.l d4 d4Var, boolean z10);

    void d(@qd.m d4 d4Var, boolean z10);

    long e(float f10);

    float getLength();
}