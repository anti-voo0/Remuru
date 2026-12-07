package androidx.compose.ui.text;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: AndroidTextStyle.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a#\u0010\u0005\u001a\u00020\u00042\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a%\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\f\u001a%\u0010\r\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\r\u0010\u000e\"\u0014\u0010\u0011\u001a\u00020\u000f8\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0010¨\u0006\u0012"}, d2 = {"Landroidx/compose/ui/text/z0;", "spanStyle", "Landroidx/compose/ui/text/y0;", "paragraphStyle", "Landroidx/compose/ui/text/b1;", "a", "(Landroidx/compose/ui/text/z0;Landroidx/compose/ui/text/y0;)Landroidx/compose/ui/text/b1;", "start", "stop", "", "fraction", "b", "(Landroidx/compose/ui/text/y0;Landroidx/compose/ui/text/y0;F)Landroidx/compose/ui/text/y0;", "c", "(Landroidx/compose/ui/text/z0;Landroidx/compose/ui/text/z0;F)Landroidx/compose/ui/text/z0;", "", "Z", "DefaultIncludeFontPadding", "ui-text"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final boolean f36329a = false;

    @qd.l
    public static final b1 a(@qd.m z0 z0Var, @qd.m y0 y0Var) {
        return new b1(z0Var, y0Var);
    }

    @qd.l
    public static final y0 b(@qd.l y0 y0Var, @qd.l y0 y0Var2, float f10) {
        return y0Var.c() == y0Var2.c() ? y0Var : new y0(((w) b4.e(w.d(y0Var.b()), w.d(y0Var2.b()), f10)).j(), ((Boolean) b4.e(Boolean.valueOf(y0Var.c()), Boolean.valueOf(y0Var2.c()), f10)).booleanValue(), (DefaultConstructorMarker) null);
    }

    @qd.l
    public static final z0 c(@qd.l z0 z0Var, @qd.l z0 z0Var2, float f10) {
        return z0Var;
    }
}