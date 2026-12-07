package androidx.graphics.path;

import android.graphics.Path;
import android.graphics.PathIterator;
import androidx.annotation.x0;
import androidx.graphics.path.a;
import androidx.graphics.path.e;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import qd.l;

/* JADX INFO: compiled from: PathIteratorImpl.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001b\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u001aR\u0014\u0010\u001e\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u001d¨\u0006\u001f"}, d2 = {"Landroidx/graphics/path/b;", "Landroidx/graphics/path/c;", "Landroid/graphics/Path;", "path", "Landroidx/graphics/path/a$a;", "conicEvaluation", "", "tolerance", "<init>", "(Landroid/graphics/Path;Landroidx/graphics/path/a$a;F)V", "", "includeConvertedConics", "", "a", "(Z)I", "", "points", "offset", "Landroidx/graphics/path/e$a;", "g", "([FI)Landroidx/graphics/path/e$a;", "f", "()Z", "j", "()Landroidx/graphics/path/e$a;", "Landroid/graphics/PathIterator;", "Landroid/graphics/PathIterator;", "platformIterator", "Landroidx/graphics/path/ConicConverter;", "Landroidx/graphics/path/ConicConverter;", "conicConverter", "graphics-path_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@x0(34)
public final class b extends c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @l
    private final PathIterator f46470f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @l
    private final ConicConverter f46471g;

    public /* synthetic */ b(Path path, a.EnumC0403a enumC0403a, float f10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(path, (i10 & 2) != 0 ? a.EnumC0403a.AsQuadratics : enumC0403a, (i10 & 4) != 0 ? 0.25f : f10);
    }

    @Override // androidx.graphics.path.c
    public int a(boolean z10) {
        boolean z11 = z10 && c() == a.EnumC0403a.AsQuadratics;
        PathIterator pathIterator = d().getPathIterator();
        Intrinsics.o(pathIterator, "path.pathIterator");
        float[] fArr = new float[8];
        int iD = 0;
        while (pathIterator.hasNext()) {
            if (pathIterator.next(fArr, 0) == 3 && z11) {
                ConicConverter conicConverter = this.f46471g;
                ConicConverter.b(conicConverter, fArr, fArr[6], e(), 0, 8, null);
                iD += conicConverter.d();
            } else {
                iD++;
            }
        }
        return iD;
    }

    @Override // androidx.graphics.path.c
    public boolean f() {
        return this.f46470f.hasNext();
    }

    @Override // androidx.graphics.path.c
    @l
    public e.a g(@l float[] points, int i10) {
        Intrinsics.p(points, "points");
        if (this.f46471g.c() < this.f46471g.d()) {
            this.f46471g.e(points, i10);
            return e.a.Quadratic;
        }
        e.a aVarC = d.c(this.f46470f.next(points, i10));
        if (aVarC != e.a.Conic || c() != a.EnumC0403a.AsQuadratics) {
            return aVarC;
        }
        ConicConverter conicConverter = this.f46471g;
        conicConverter.a(points, points[i10 + 6], e(), i10);
        if (conicConverter.d() > 0) {
            conicConverter.e(points, i10);
        }
        return e.a.Quadratic;
    }

    @Override // androidx.graphics.path.c
    @l
    public e.a j() {
        return d.c(this.f46470f.peek());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(@l Path path, @l a.EnumC0403a conicEvaluation, float f10) {
        super(path, conicEvaluation, f10);
        Intrinsics.p(path, "path");
        Intrinsics.p(conicEvaluation, "conicEvaluation");
        PathIterator pathIterator = path.getPathIterator();
        Intrinsics.o(pathIterator, "path.pathIterator");
        this.f46470f = pathIterator;
        this.f46471g = new ConicConverter();
    }
}