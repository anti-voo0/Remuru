package androidx.compose.material.ripple;

import androidx.compose.runtime.h0;
import androidx.compose.runtime.internal.k0;
import androidx.compose.ui.graphics.h2;
import androidx.compose.ui.graphics.j2;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;

/* JADX INFO: compiled from: RippleTheme.kt */
/* JADX INFO: loaded from: classes.dex */
@Deprecated(level = DeprecationLevel.ERROR, message = "RippleTheme and LocalRippleTheme have been deprecated - they are not compatible with the new ripple implementation using the new Indication APIs that provide notable performance improvements. For a migration guide and background information, please visit developer.android.com")
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u0000 \u00032\u00020\u0001:\u0001\u0003J\u000f\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H'¢\u0006\u0004\b\u0006\u0010\u0007ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\bÀ\u0006\u0001"}, d2 = {"Landroidx/compose/material/ripple/v;", "", "Landroidx/compose/ui/graphics/h2;", "a", "(Landroidx/compose/runtime/h0;I)J", "Landroidx/compose/material/ripple/l;", "b", "(Landroidx/compose/runtime/h0;I)Landroidx/compose/material/ripple/l;", "material-ripple"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final a f19186a = a.f19187a;

    /* JADX INFO: compiled from: RippleTheme.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Landroidx/compose/material/ripple/v$a;", "", "<init>", "()V", "Landroidx/compose/ui/graphics/h2;", "contentColor", "", "lightTheme", "b", "(JZ)J", "Landroidx/compose/material/ripple/l;", "a", "(JZ)Landroidx/compose/material/ripple/l;", "material-ripple"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ a f19187a = new a();

        private a() {
        }

        @Deprecated(level = DeprecationLevel.WARNING, message = "The default ripple alpha varies between design system versions: this function technically implements the default used by the material library, but is not used by the material3 library. To remove confusion and link the defaults more strongly to the design system library, these default values have been moved to the material and material3 libraries. For material, use RippleDefaults#rippleAlpha. For material3, use RippleDefaults#RippleAlpha.")
        @qd.l
        public final l a(long j10, boolean z10) {
            return z10 ? ((double) j2.r(j10)) > 0.5d ? x.f19189b : x.f19190c : x.f19191d;
        }

        @Deprecated(level = DeprecationLevel.WARNING, message = "The default ripple color varies between design system versions: this function technically implements the default used by the material library, but is not used by the material3 library. To remove confusion and link the defaults more strongly to the design system library, these default values have been moved to the material and material3 libraries. For material, use RippleDefaults#rippleColor. For material3, use content color directly.")
        public final long b(long j10, boolean z10) {
            float fR = j2.r(j10);
            if (z10 || fR >= 0.5d) {
                return j10;
            }
            h2.f32494b.getClass();
            return h2.f32499g;
        }
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "RippleTheme and LocalRippleTheme have been deprecated - they are not compatible with the new ripple implementation using the new Indication APIs that provide notable performance improvements. For a migration guide and background information, please visit developer.android.com")
    @k0(endOffset = 1737, key = -1918455425, startOffset = 1712)
    @androidx.compose.runtime.q
    long a(@qd.m h0 h0Var, int i10);

    @k0(endOffset = 2175, key = 1577455812, startOffset = 2145)
    @qd.l
    @Deprecated(level = DeprecationLevel.ERROR, message = "RippleTheme and LocalRippleTheme have been deprecated - they are not compatible with the new ripple implementation using the new Indication APIs that provide notable performance improvements. For a migration guide and background information, please visit developer.android.com")
    @androidx.compose.runtime.q
    l b(@qd.m h0 h0Var, int i10);
}