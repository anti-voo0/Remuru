package androidx.compose.ui.text.platform;

import android.graphics.Typeface;
import android.os.Build;
import androidx.compose.runtime.internal.y0;
import androidx.compose.ui.text.font.i1;
import androidx.compose.ui.text.font.q0;
import androidx.compose.ui.text.font.r1;
import androidx.compose.ui.text.font.v0;
import kotlin.Deprecated;
import kotlin.Metadata;

/* JADX INFO: compiled from: AndroidDefaultTypeface.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated(message = "This path for preloading fonts is not supported")
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0011\u001a\u00020\r8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u000e\u0010\u0010¨\u0006\u0012"}, d2 = {"Landroidx/compose/ui/text/platform/b;", "Landroidx/compose/ui/text/platform/q;", "<init>", "()V", "Landroidx/compose/ui/text/font/v0;", "fontWeight", "Landroidx/compose/ui/text/font/q0;", "fontStyle", "Landroidx/compose/ui/text/font/r0;", "synthesis", "Landroid/graphics/Typeface;", "b", "(Landroidx/compose/ui/text/font/v0;II)Landroid/graphics/Typeface;", "Landroidx/compose/ui/text/font/y;", "a", "Landroidx/compose/ui/text/font/y;", "()Landroidx/compose/ui/text/font/y;", "fontFamily", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 1)
public final class b implements q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f36907b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.text.font.y f36908a;

    public b() {
        androidx.compose.ui.text.font.y.f36592b.getClass();
        this.f36908a = androidx.compose.ui.text.font.y.f36594d;
    }

    @Override // androidx.compose.ui.text.font.o1
    @qd.l
    public androidx.compose.ui.text.font.y a() {
        return this.f36908a;
    }

    @Override // androidx.compose.ui.text.platform.q
    @qd.l
    public Typeface b(@qd.l v0 v0Var, int i10, int i11) {
        if (Build.VERSION.SDK_INT < 28) {
            return Typeface.defaultFromStyle(androidx.compose.ui.text.font.j.c(v0Var, i10));
        }
        r1 r1Var = r1.f36522a;
        Typeface typeface = Typeface.DEFAULT;
        int iU = v0Var.u();
        q0.f36507b.getClass();
        boolean z10 = i10 == q0.f36509d;
        r1Var.getClass();
        return i1.a(typeface, iU, z10);
    }
}