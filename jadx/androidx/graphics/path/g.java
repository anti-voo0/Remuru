package androidx.graphics.path;

import android.graphics.Path;
import androidx.graphics.path.a;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import qd.l;

/* JADX INFO: compiled from: PathIterator.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\u001a\u0014\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0086\u0002¢\u0006\u0004\b\u0002\u0010\u0003\u001a#\u0010\b\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Landroid/graphics/Path;", "Landroidx/graphics/path/a;", "a", "(Landroid/graphics/Path;)Landroidx/graphics/path/a;", "Landroidx/graphics/path/a$a;", "conicEvaluation", "", "tolerance", "b", "(Landroid/graphics/Path;Landroidx/graphics/path/a$a;F)Landroidx/graphics/path/a;", "graphics-path_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
@JvmName(name = "PathUtilities")
public final class g {
    @l
    public static final a a(@l Path path) {
        Intrinsics.p(path, "<this>");
        return new a(path, null, 0.0f, 6, null);
    }

    @l
    public static final a b(@l Path path, @l a.EnumC0403a conicEvaluation, float f10) {
        Intrinsics.p(path, "<this>");
        Intrinsics.p(conicEvaluation, "conicEvaluation");
        return new a(path, conicEvaluation, f10);
    }

    public static /* synthetic */ a c(Path path, a.EnumC0403a enumC0403a, float f10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            f10 = 0.25f;
        }
        return b(path, enumC0403a, f10);
    }
}