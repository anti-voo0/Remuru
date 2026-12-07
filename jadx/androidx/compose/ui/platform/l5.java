package androidx.compose.ui.platform;

import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ViewConfiguration.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\bf\u0018\u00002\u00020\u0001R\u0014\u0010\u0005\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\u0004R\u0014\u0010\r\u001a\u00020\n8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u000f\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\fR\u0014\u0010\u0012\u001a\u00020\u00108VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0004R\u0014\u0010\u0014\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\fR\u0014\u0010\u0016\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\fR\u0014\u0010\u0018\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\fø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0019À\u0006\u0003"}, d2 = {"Landroidx/compose/ui/platform/l5;", "", "", "j", "()J", "longPressTimeoutMillis", "i", "doubleTapTimeoutMillis", "a", "doubleTapMinTimeMillis", "", "g", "()F", "touchSlop", "b", "handwritingSlop", "Landroidx/compose/ui/unit/m;", "l", "minimumTouchTargetSize", "m", "maximumFlingVelocity", "k", "minimumFlingVelocity", "h", "handwritingGestureLineMargin", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nViewConfiguration.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewConfiguration.kt\nandroidx/compose/ui/platform/ViewConfiguration\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,73:1\n118#2:74\n*S KotlinDebug\n*F\n+ 1 ViewConfiguration.kt\nandroidx/compose/ui/platform/ViewConfiguration\n*L\n54#1:74\n*E\n"})
public interface l5 {

    /* JADX INFO: compiled from: ViewConfiguration.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        @Deprecated
        public static float a(@qd.l l5 l5Var) {
            l5.f(l5Var);
            return 16.0f;
        }

        @Deprecated
        public static float b(@qd.l l5 l5Var) {
            l5.n(l5Var);
            return 2.0f;
        }

        @Deprecated
        public static float c(@qd.l l5 l5Var) {
            l5.c(l5Var);
            return Float.MAX_VALUE;
        }

        @Deprecated
        public static float d(@qd.l l5 l5Var) {
            l5.e(l5Var);
            return 0.0f;
        }

        @Deprecated
        public static long e(@qd.l l5 l5Var) {
            return l5.super.l();
        }
    }

    static /* synthetic */ float c(l5 l5Var) {
        l5Var.getClass();
        return Float.MAX_VALUE;
    }

    static /* synthetic */ float e(l5 l5Var) {
        l5Var.getClass();
        return 0.0f;
    }

    static /* synthetic */ float f(l5 l5Var) {
        l5Var.getClass();
        return 16.0f;
    }

    static /* synthetic */ float n(l5 l5Var) {
        l5Var.getClass();
        return 2.0f;
    }

    long a();

    default float b() {
        return 2.0f;
    }

    float g();

    default float h() {
        return 16.0f;
    }

    long i();

    long j();

    default float k() {
        return 0.0f;
    }

    default long l() {
        float f10 = 48;
        return androidx.compose.ui.unit.j.b(f10, f10);
    }

    default float m() {
        return Float.MAX_VALUE;
    }
}