package androidx.compose.ui.graphics;

import android.graphics.Path;
import androidx.compose.ui.graphics.d4;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: compiled from: AndroidPath.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\r\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u0011\u0010\u0004\u001a\u00020\u0000*\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0014\u0010\u0006\u001a\u00020\u0003*\u00020\u0000H\u0086\b¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a\u0013\u0010\u000f\u001a\u00020\u000e*\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Landroidx/compose/ui/graphics/d4;", "a", "()Landroidx/compose/ui/graphics/d4;", "Landroid/graphics/Path;", "d", "(Landroid/graphics/Path;)Landroidx/compose/ui/graphics/d4;", "c", "(Landroidx/compose/ui/graphics/d4;)Landroid/graphics/Path;", "", "message", "", "e", "(Ljava/lang/String;)V", "Landroidx/compose/ui/graphics/d4$c;", "Landroid/graphics/Path$Direction;", "f", "(Landroidx/compose/ui/graphics/d4$c;)Landroid/graphics/Path$Direction;", "ui-graphics"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class c1 {

    /* JADX INFO: compiled from: AndroidPath.android.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f32217a;

        static {
            int[] iArr = new int[d4.c.values().length];
            try {
                iArr[d4.c.CounterClockwise.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[d4.c.Clockwise.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f32217a = iArr;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @qd.l
    public static final d4 a() {
        return new v0(null, 1, 0 == true ? 1 : 0);
    }

    @qd.l
    public static final Path c(@qd.l d4 d4Var) {
        if (d4Var instanceof v0) {
            return ((v0) d4Var).Y();
        }
        throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
    }

    @qd.l
    public static final d4 d(@qd.l Path path) {
        return new v0(path);
    }

    public static final void e(@qd.l String str) {
        throw new IllegalStateException(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Path.Direction f(d4.c cVar) {
        int i10 = a.f32217a[cVar.ordinal()];
        if (i10 == 1) {
            return Path.Direction.CCW;
        }
        if (i10 == 2) {
            return Path.Direction.CW;
        }
        throw new NoWhenBranchMatchedException();
    }
}