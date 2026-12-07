package androidx.compose.material.ripple;

import androidx.compose.runtime.e9;
import androidx.compose.runtime.g6;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;

/* JADX INFO: compiled from: RippleTheme.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0004\"&\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\u00008\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0002\u0010\u0003\u0012\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0004\u0010\u0005\"\u0014\u0010\f\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b\"\u0014\u0010\u000e\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000b\"\u0014\u0010\u0010\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u000b\"\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Landroidx/compose/runtime/g6;", "Landroidx/compose/material/ripple/v;", "a", "Landroidx/compose/runtime/g6;", "f", "()Landroidx/compose/runtime/g6;", "g", "()V", "LocalRippleTheme", "Landroidx/compose/material/ripple/l;", "b", "Landroidx/compose/material/ripple/l;", "LightThemeHighContrastRippleAlpha", "c", "LightThemeLowContrastRippleAlpha", "d", "DarkThemeRippleAlpha", "", "e", "Ljava/lang/String;", "RippleThemeDeprecationMessage", "material-ripple"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class x {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private static final String f19192e = "RippleTheme and LocalRippleTheme have been deprecated - they are not compatible with the new ripple implementation using the new Indication APIs that provide notable performance improvements. For a migration guide and background information, please visit developer.android.com";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final g6<v> f19188a = new e9(new w(), null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private static final l f19189b = new l(0.16f, 0.24f, 0.08f, 0.24f);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private static final l f19190c = new l(0.08f, 0.12f, 0.04f, 0.12f);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private static final l f19191d = new l(0.08f, 0.12f, 0.04f, 0.1f);

    public static v a() {
        return h.f19112b;
    }

    private static final v b() {
        return h.f19112b;
    }

    @qd.l
    public static final g6<v> f() {
        return f19188a;
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "RippleTheme and LocalRippleTheme have been deprecated - they are not compatible with the new ripple implementation using the new Indication APIs that provide notable performance improvements. For a migration guide and background information, please visit developer.android.com")
    public static /* synthetic */ void g() {
    }
}