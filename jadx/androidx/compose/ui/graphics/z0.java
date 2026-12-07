package androidx.compose.ui.graphics;

import androidx.compose.ui.graphics.j4;
import androidx.compose.ui.graphics.o4;
import androidx.graphics.path.e;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: compiled from: AndroidPathIterator.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a)\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b\u001a\u0013\u0010\u000b\u001a\u00020\n*\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Landroidx/compose/ui/graphics/d4;", "path", "Landroidx/compose/ui/graphics/j4$a;", "conicEvaluation", "", "tolerance", "Landroidx/compose/ui/graphics/j4;", "a", "(Landroidx/compose/ui/graphics/d4;Landroidx/compose/ui/graphics/j4$a;F)Landroidx/compose/ui/graphics/j4;", "Landroidx/graphics/path/e$a;", "Landroidx/compose/ui/graphics/o4$a;", "d", "(Landroidx/graphics/path/e$a;)Landroidx/compose/ui/graphics/o4$a;", "ui-graphics"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class z0 {

    /* JADX INFO: compiled from: AndroidPathIterator.android.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f33494a;

        static {
            int[] iArr = new int[e.a.values().length];
            try {
                iArr[e.a.Move.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[e.a.Line.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[e.a.Quadratic.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[e.a.Conic.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[e.a.Cubic.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[e.a.Close.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[e.a.Done.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            f33494a = iArr;
        }
    }

    @qd.l
    public static final j4 a(@qd.l d4 d4Var, @qd.l j4.a aVar, float f10) {
        return new y0(d4Var, aVar, f10);
    }

    public static j4 b(d4 d4Var, j4.a aVar, float f10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            aVar = j4.a.AsQuadratics;
        }
        if ((i10 & 4) != 0) {
            f10 = 0.25f;
        }
        return new y0(d4Var, aVar, f10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final o4.a d(e.a aVar) {
        switch (a.f33494a[aVar.ordinal()]) {
            case 1:
                return o4.a.Move;
            case 2:
                return o4.a.Line;
            case 3:
                return o4.a.Quadratic;
            case 4:
                return o4.a.Conic;
            case 5:
                return o4.a.Cubic;
            case 6:
                return o4.a.Close;
            case 7:
                return o4.a.Done;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}