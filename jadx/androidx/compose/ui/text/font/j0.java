package androidx.compose.ui.text.font;

import androidx.compose.runtime.a9;
import androidx.compose.ui.text.font.u0;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;

/* JADX INFO: compiled from: Font.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a+\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a5\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a?\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000e\u001a\u00020\rH\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0013\u0010\u0012\u001a\u00020\u0011*\u00020\u0006H\u0007¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"", "resId", "Landroidx/compose/ui/text/font/v0;", "weight", "Landroidx/compose/ui/text/font/q0;", "style", "Landroidx/compose/ui/text/font/x;", "c", "(ILandroidx/compose/ui/text/font/v0;I)Landroidx/compose/ui/text/font/x;", "Landroidx/compose/ui/text/font/o0;", "loadingStrategy", "e", "(ILandroidx/compose/ui/text/font/v0;II)Landroidx/compose/ui/text/font/x;", "Landroidx/compose/ui/text/font/u0$e;", "variationSettings", "a", "(ILandroidx/compose/ui/text/font/v0;IILandroidx/compose/ui/text/font/u0$e;)Landroidx/compose/ui/text/font/x;", "Landroidx/compose/ui/text/font/y;", "g", "(Landroidx/compose/ui/text/font/x;)Landroidx/compose/ui/text/font/y;", "ui-text"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class j0 {
    @androidx.compose.ui.text.x
    @qd.l
    public static final x a(int i10, @qd.l v0 v0Var, int i11, int i12, @qd.l u0.e eVar) {
        return new m1(i10, v0Var, i11, eVar, i12, null);
    }

    public static x b(int i10, v0 v0Var, int i11, int i12, u0.e eVar, int i13, Object obj) {
        if ((i13 & 2) != 0) {
            v0.f36556b.getClass();
            v0Var = v0.f36570p;
        }
        if ((i13 & 4) != 0) {
            q0.f36507b.getClass();
            i11 = q0.f36508c;
        }
        if ((i13 & 8) != 0) {
            o0.f36495b.getClass();
            i12 = o0.f36496c;
        }
        if ((i13 & 16) != 0) {
            eVar = u0.f36539a.b(v0Var, i11, new u0.a[0]);
        }
        return a(i10, v0Var, i11, i12, eVar);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Maintained for binary compatibility until Compose 1.3.", replaceWith = @ReplaceWith(expression = "Font(resId, weight, style)", imports = {}))
    @a9
    public static final x c(int i10, v0 v0Var, int i11) {
        o0.f36495b.getClass();
        return new m1(i10, v0Var, i11, null, o0.f36496c, 8, null);
    }

    public static x d(int i10, v0 v0Var, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            v0.f36556b.getClass();
            v0Var = v0.f36570p;
        }
        if ((i12 & 4) != 0) {
            q0.f36507b.getClass();
            i11 = q0.f36508c;
        }
        return c(i10, v0Var, i11);
    }

    @a9
    @qd.l
    public static final x e(int i10, @qd.l v0 v0Var, int i11, int i12) {
        return new m1(i10, v0Var, i11, new u0.e(new u0.a[0]), i12, null);
    }

    public static x f(int i10, v0 v0Var, int i11, int i12, int i13, Object obj) {
        if ((i13 & 2) != 0) {
            v0.f36556b.getClass();
            v0Var = v0.f36570p;
        }
        if ((i13 & 4) != 0) {
            q0.f36507b.getClass();
            i11 = q0.f36508c;
        }
        if ((i13 & 8) != 0) {
            o0.f36495b.getClass();
            i12 = o0.f36496c;
        }
        return e(i10, v0Var, i11, i12);
    }

    @a9
    @qd.l
    public static final y g(@qd.l x xVar) {
        return z.c(xVar);
    }
}