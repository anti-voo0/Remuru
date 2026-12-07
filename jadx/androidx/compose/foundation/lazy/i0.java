package androidx.compose.foundation.lazy;

import androidx.compose.foundation.gestures.u3;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: LazyListLayoutInfo.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\bf\u0018\u00002\u00020\u0001R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0014\u0010\n\u001a\u00020\u00078&X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0014\u0010\f\u001a\u00020\u00078&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\tR\u0014\u0010\u000e\u001a\u00020\u00078&X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\tR\u0014\u0010\u0012\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0016\u001a\u00020\u00138VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u001a\u001a\u00020\u00178VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001c\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\tR\u0014\u0010\u001e\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\tR\u0014\u0010 \u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010\tø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006!À\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/lazy/i0;", "", "", "Landroidx/compose/foundation/lazy/x;", "i", "()Ljava/util/List;", "visibleItemsInfo", "", "e", "()I", "viewportStartOffset", "f", "viewportEndOffset", "d", "totalItemsCount", "Landroidx/compose/ui/unit/v;", "b", "()J", "viewportSize", "Landroidx/compose/foundation/gestures/u3;", "a", "()Landroidx/compose/foundation/gestures/u3;", "orientation", "", "j", "()Z", "reverseLayout", "g", "beforeContentPadding", "c", "afterContentPadding", "h", "mainAxisItemSpacing", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface i0 {

    /* JADX INFO: compiled from: LazyListLayoutInfo.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        @Deprecated
        public static int a(@qd.l i0 i0Var) {
            i0Var.getClass();
            return 0;
        }

        @Deprecated
        public static int b(@qd.l i0 i0Var) {
            i0Var.getClass();
            return 0;
        }

        @Deprecated
        public static int c(@qd.l i0 i0Var) {
            i0Var.getClass();
            return 0;
        }

        @qd.l
        @Deprecated
        public static u3 d(@qd.l i0 i0Var) {
            i0Var.getClass();
            return u3.Vertical;
        }

        @Deprecated
        public static boolean e(@qd.l i0 i0Var) {
            i0Var.getClass();
            return false;
        }

        @Deprecated
        public static long f(@qd.l i0 i0Var) {
            return i0.super.b();
        }
    }

    static /* synthetic */ int k(i0 i0Var) {
        i0Var.getClass();
        return 0;
    }

    static /* synthetic */ int m(i0 i0Var) {
        i0Var.getClass();
        return 0;
    }

    static u3 n(i0 i0Var) {
        i0Var.getClass();
        return u3.Vertical;
    }

    static /* synthetic */ boolean o(i0 i0Var) {
        i0Var.getClass();
        return false;
    }

    static /* synthetic */ int p(i0 i0Var) {
        i0Var.getClass();
        return 0;
    }

    @qd.l
    default u3 a() {
        return u3.Vertical;
    }

    default long b() {
        androidx.compose.ui.unit.v.f37266b.getClass();
        return androidx.compose.ui.unit.v.f37267c;
    }

    default int c() {
        return 0;
    }

    int d();

    int e();

    int f();

    default int g() {
        return 0;
    }

    default int h() {
        return 0;
    }

    @qd.l
    List<x> i();

    default boolean j() {
        return false;
    }
}