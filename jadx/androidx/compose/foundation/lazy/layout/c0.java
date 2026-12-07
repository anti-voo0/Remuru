package androidx.compose.foundation.lazy.layout;

import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: LazyLayoutCacheWindow.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\u001a#\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\u001a#\u0010\t\u001a\u00020\u00032\b\b\u0003\u0010\u0007\u001a\u00020\u00062\b\b\u0003\u0010\b\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\u0005¨\u0006\n"}, d2 = {"Landroidx/compose/ui/unit/i;", "ahead", "behind", "Landroidx/compose/foundation/lazy/layout/b0;", "c", "(FF)Landroidx/compose/foundation/lazy/layout/b0;", "", "aheadFraction", "behindFraction", "a", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLazyLayoutCacheWindow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyLayoutCacheWindow.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutCacheWindowKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,119:1\n118#2:120\n*S KotlinDebug\n*F\n+ 1 LazyLayoutCacheWindow.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutCacheWindowKt\n*L\n63#1:120\n*E\n"})
public final class c0 {
    @qd.l
    @androidx.compose.foundation.w2
    public static final b0 a(@androidx.annotation.x(from = 0.0d) float f10, @androidx.annotation.x(from = 0.0d) float f11) {
        return new o(f10, f11);
    }

    public static b0 b(float f10, float f11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = 0.0f;
        }
        if ((i10 & 2) != 0) {
            f11 = 0.0f;
        }
        return new o(f10, f11);
    }

    @qd.l
    @androidx.compose.foundation.w2
    public static final b0 c(float f10, float f11) {
        return new m(f10, f11, null);
    }

    public static b0 d(float f10, float f11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = 0;
        }
        if ((i10 & 2) != 0) {
            f11 = 0;
        }
        return c(f10, f11);
    }
}