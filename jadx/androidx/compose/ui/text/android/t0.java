package androidx.compose.ui.text.android;

import android.os.Build;
import android.text.StaticLayout;
import kotlin.Metadata;

/* JADX INFO: compiled from: StaticLayoutFactory.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Landroidx/compose/ui/text/android/t0;", "Landroidx/compose/ui/text/android/i1;", "<init>", "()V", "Landroidx/compose/ui/text/android/k1;", "params", "Landroid/text/StaticLayout;", "a", "(Landroidx/compose/ui/text/android/k1;)Landroid/text/StaticLayout;", "layout", "", "useFallbackLineSpacing", "b", "(Landroid/text/StaticLayout;Z)Z", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.annotation.x0(23)
final class t0 implements i1 {
    @Override // androidx.compose.ui.text.android.i1
    @qd.l
    public StaticLayout a(@qd.l k1 k1Var) {
        StaticLayout.Builder builderObtain = StaticLayout.Builder.obtain(k1Var.r(), k1Var.q(), k1Var.e(), k1Var.o(), k1Var.u());
        builderObtain.setTextDirection(k1Var.s());
        builderObtain.setAlignment(k1Var.a());
        builderObtain.setMaxLines(k1Var.n());
        builderObtain.setEllipsize(k1Var.c());
        builderObtain.setEllipsizedWidth(k1Var.d());
        builderObtain.setLineSpacing(k1Var.l(), k1Var.m());
        builderObtain.setIncludePad(k1Var.g());
        builderObtain.setBreakStrategy(k1Var.b());
        builderObtain.setHyphenationFrequency(k1Var.f());
        builderObtain.setIndents(k1Var.i(), k1Var.p());
        int i10 = Build.VERSION.SDK_INT;
        builderObtain.setJustificationMode(k1Var.h());
        if (i10 >= 28) {
            builderObtain.setUseLineSpacingFromFallbacks(k1Var.t());
        }
        if (i10 >= 33) {
            d1.b(builderObtain, k1Var.j(), k1Var.k());
        }
        if (i10 >= 35) {
            e1.a(builderObtain, false);
        }
        return builderObtain.build();
    }

    @Override // androidx.compose.ui.text.android.i1
    public boolean b(@qd.l StaticLayout staticLayout, boolean z10) {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 33) {
            return staticLayout.isFallbackLineSpacingEnabled();
        }
        if (i10 >= 28) {
            return z10;
        }
        return false;
    }
}