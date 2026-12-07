package androidx.compose.ui.text.platform;

import android.graphics.Typeface;
import android.os.Build;
import androidx.compose.runtime.internal.y0;
import androidx.compose.ui.text.font.i1;
import androidx.compose.ui.text.font.q0;
import androidx.compose.ui.text.font.r1;
import androidx.compose.ui.text.font.v0;
import androidx.compose.ui.text.font.z0;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AndroidGenericFontFamilyTypeface.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated(message = "This path for preloading loading fonts is not supported.")
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\f\u001a\n \u000b*\u0004\u0018\u00010\n0\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\f\u0010\rJ'\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0003\u001a\u00020\u00128\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u0014\u0010\u0017\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0016¨\u0006\u0018"}, d2 = {"Landroidx/compose/ui/text/platform/d;", "Landroidx/compose/ui/text/platform/q;", "Landroidx/compose/ui/text/font/z0;", "fontFamily", "<init>", "(Landroidx/compose/ui/text/font/z0;)V", "Landroidx/compose/ui/text/font/v0;", "fontWeight", "Landroidx/compose/ui/text/font/q0;", "fontStyle", "Landroid/graphics/Typeface;", "kotlin.jvm.PlatformType", "c", "(Landroidx/compose/ui/text/font/v0;I)Landroid/graphics/Typeface;", "Landroidx/compose/ui/text/font/r0;", "synthesis", "b", "(Landroidx/compose/ui/text/font/v0;II)Landroid/graphics/Typeface;", "Landroidx/compose/ui/text/font/y;", "a", "Landroidx/compose/ui/text/font/y;", "()Landroidx/compose/ui/text/font/y;", "Landroid/graphics/Typeface;", "nativeTypeface", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
public final class d implements q {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f36916c = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.text.font.y f36917a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final Typeface f36918b;

    public d(@qd.l z0 z0Var) {
        this.f36917a = z0Var;
        Typeface typefaceCreate = Typeface.create(z0Var.n(), 0);
        Intrinsics.m(typefaceCreate);
        this.f36918b = typefaceCreate;
    }

    private final Typeface c(v0 v0Var, int i10) {
        if (Build.VERSION.SDK_INT < 28) {
            return Typeface.create(this.f36918b, androidx.compose.ui.text.font.j.c(v0Var, i10));
        }
        r1 r1Var = r1.f36522a;
        Typeface typeface = this.f36918b;
        int iU = v0Var.u();
        q0.f36507b.getClass();
        boolean z10 = i10 == q0.f36509d;
        r1Var.getClass();
        return i1.a(typeface, iU, z10);
    }

    @Override // androidx.compose.ui.text.font.o1
    @qd.l
    public androidx.compose.ui.text.font.y a() {
        return this.f36917a;
    }

    @Override // androidx.compose.ui.text.platform.q
    @qd.l
    public Typeface b(@qd.l v0 v0Var, int i10, int i11) {
        return c(v0Var, i10);
    }
}