package androidx.compose.ui.text;

import androidx.compose.ui.text.style.o;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: compiled from: TextStyle.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a%\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001d\u0010\n\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000b\u001a\u001f\u0010\u000f\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\rH\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a%\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Landroidx/compose/ui/text/v4;", "start", "stop", "", "fraction", "c", "(Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/v4;F)Landroidx/compose/ui/text/v4;", "style", "Landroidx/compose/ui/unit/x;", "direction", "d", "(Landroidx/compose/ui/text/v4;Landroidx/compose/ui/unit/x;)Landroidx/compose/ui/text/v4;", "layoutDirection", "Landroidx/compose/ui/text/style/o;", "textDirection", "e", "(Landroidx/compose/ui/unit/x;I)I", "Landroidx/compose/ui/text/z0;", "platformSpanStyle", "Landroidx/compose/ui/text/y0;", "platformParagraphStyle", "Landroidx/compose/ui/text/b1;", "b", "(Landroidx/compose/ui/text/z0;Landroidx/compose/ui/text/y0;)Landroidx/compose/ui/text/b1;", "ui-text"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class w4 {

    /* JADX INFO: compiled from: TextStyle.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f37142a;

        static {
            int[] iArr = new int[androidx.compose.ui.unit.x.values().length];
            try {
                iArr[androidx.compose.ui.unit.x.Ltr.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[androidx.compose.ui.unit.x.Rtl.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f37142a = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b1 b(z0 z0Var, y0 y0Var) {
        if (z0Var == null && y0Var == null) {
            return null;
        }
        return new b1(z0Var, y0Var);
    }

    @qd.l
    public static final v4 c(@qd.l v4 v4Var, @qd.l v4 v4Var2, float f10) {
        return new v4(b4.d(v4Var.o0(), v4Var2.o0(), f10), v0.b(v4Var.n0(), v4Var2.n0(), f10));
    }

    @qd.l
    public static final v4 d(@qd.l v4 v4Var, @qd.l androidx.compose.ui.unit.x xVar) {
        return new v4(b4.j(v4Var.O()), v0.e(v4Var.L(), xVar), v4Var.M());
    }

    public static final int e(@qd.l androidx.compose.ui.unit.x xVar, int i10) {
        o.a aVar = androidx.compose.ui.text.style.o.f37062b;
        aVar.getClass();
        if (i10 == androidx.compose.ui.text.style.o.f37065e) {
            int i11 = a.f37142a[xVar.ordinal()];
            if (i11 == 1) {
                aVar.getClass();
                return androidx.compose.ui.text.style.o.f37066f;
            }
            if (i11 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            aVar.getClass();
            return androidx.compose.ui.text.style.o.f37067g;
        }
        aVar.getClass();
        if (i10 != androidx.compose.ui.text.style.o.f37068h) {
            return i10;
        }
        int i12 = a.f37142a[xVar.ordinal()];
        if (i12 == 1) {
            aVar.getClass();
            return androidx.compose.ui.text.style.o.f37063c;
        }
        if (i12 != 2) {
            throw new NoWhenBranchMatchedException();
        }
        aVar.getClass();
        return androidx.compose.ui.text.style.o.f37064d;
    }
}