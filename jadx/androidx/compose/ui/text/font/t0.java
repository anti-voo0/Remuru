package androidx.compose.ui.text.font;

import android.graphics.Typeface;
import android.os.Build;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FontSynthesis.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a3\u0010\t\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Landroidx/compose/ui/text/font/r0;", "", "typeface", "Landroidx/compose/ui/text/font/x;", "font", "Landroidx/compose/ui/text/font/v0;", "requestedWeight", "Landroidx/compose/ui/text/font/q0;", "requestedStyle", "a", "(ILjava/lang/Object;Landroidx/compose/ui/text/font/x;Landroidx/compose/ui/text/font/v0;I)Ljava/lang/Object;", "ui-text"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class t0 {
    /* JADX WARN: Removed duplicated region for block: B:39:0x0084  */
    @qd.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(int i10, @qd.l Object obj, @qd.l x xVar, @qd.l v0 v0Var, int i11) {
        if (!(obj instanceof Typeface)) {
            return obj;
        }
        boolean z10 = false;
        boolean z11 = r0.l(i10) && !Intrinsics.g(xVar.b(), v0Var) && v0Var.compareTo(j.a(v0.f36556b)) >= 0 && xVar.b().compareTo(v0.f36563i) < 0;
        boolean z12 = r0.k(i10) && i11 != xVar.d();
        if (!z12 && !z11) {
            return obj;
        }
        if (Build.VERSION.SDK_INT < 28) {
            if (z12) {
                q0.f36507b.getClass();
                if (i11 == q0.f36509d) {
                    z10 = true;
                }
            }
            return Typeface.create((Typeface) obj, j.b(z11, z10));
        }
        int iU = z11 ? v0Var.u() : xVar.b().u();
        if (z12) {
            q0.f36507b.getClass();
            if (i11 == q0.f36509d) {
                z10 = true;
            }
        } else {
            int iD = xVar.d();
            q0.f36507b.getClass();
            if (iD == q0.f36509d) {
            }
        }
        r1.f36522a.getClass();
        return i1.a((Typeface) obj, iU, z10);
    }
}