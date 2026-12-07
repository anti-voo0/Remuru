package androidx.graphics.path;

import androidx.graphics.path.e;
import kotlin.Metadata;
import qd.l;

/* JADX INFO: compiled from: PathIteratorImpl.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0004\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0003\u0010\u0004\"\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"", "platformType", "Landroidx/graphics/path/e$a;", "c", "(I)Landroidx/graphics/path/e$a;", "", "a", "[Landroidx/graphics/path/e$a;", "PathSegmentTypes", "graphics-path_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    private static final e.a[] f46478a = e.a.values();

    /* JADX INFO: Access modifiers changed from: private */
    public static final e.a c(int i10) {
        switch (i10) {
            case 0:
                return e.a.Move;
            case 1:
                return e.a.Line;
            case 2:
                return e.a.Quadratic;
            case 3:
                return e.a.Conic;
            case 4:
                return e.a.Cubic;
            case 5:
                return e.a.Close;
            case 6:
                return e.a.Done;
            default:
                throw new IllegalArgumentException(android.support.v4.media.a.a("Unknown path segment type ", i10));
        }
    }
}