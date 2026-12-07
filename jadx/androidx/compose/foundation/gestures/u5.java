package androidx.compose.foundation.gestures;

import kotlin.Metadata;

/* JADX INFO: compiled from: TransformableState.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J-\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0002H&¢\u0006\u0004\b\b\u0010\tJ7\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00042\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\rÀ\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/gestures/u5;", "", "", "zoomChange", "Lo0/g;", "panChange", "rotationChange", "", "a", "(FJF)V", "centroid", "b", "(JFJF)V", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface u5 {

    /* JADX INFO: compiled from: TransformableState.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        @Deprecated
        public static void b(@qd.l u5 u5Var, long j10, float f10, long j11, float f11) {
            u5Var.a(f10, j11, f11);
        }
    }

    static void c(u5 u5Var, float f10, long j10, float f11, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: transformBy-d-4ec7I");
        }
        if ((i10 & 1) != 0) {
            f10 = 1.0f;
        }
        if ((i10 & 2) != 0) {
            o0.g.f114490b.getClass();
            j10 = o0.g.f114491c;
        }
        if ((i10 & 4) != 0) {
            f11 = 0.0f;
        }
        u5Var.a(f10, j10, f11);
    }

    static void d(u5 u5Var, long j10, float f10, long j11, float f11, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: transformByWithCentroid-IEwrmTk");
        }
        if ((i10 & 1) != 0) {
            o0.g.f114490b.getClass();
            j10 = o0.g.f114493e;
        }
        long j12 = j10;
        if ((i10 & 2) != 0) {
            f10 = 1.0f;
        }
        float f12 = f10;
        if ((i10 & 4) != 0) {
            o0.g.f114490b.getClass();
            j11 = o0.g.f114491c;
        }
        long j13 = j11;
        if ((i10 & 8) != 0) {
            f11 = 0.0f;
        }
        u5Var.b(j12, f12, j13, f11);
    }

    static void e(u5 u5Var, long j10, float f10, long j11, float f11) {
        u5Var.a(f10, j11, f11);
    }

    void a(float f10, long j10, float f11);

    default void b(long j10, float f10, long j11, float f11) {
        a(f10, j11, f11);
    }
}