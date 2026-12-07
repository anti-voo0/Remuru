package androidx.graphics.shapes;

import android.graphics.Matrix;
import android.graphics.Path;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Shapes.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u0019\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001d\u0010\u0007\u001a\u00020\u0005*\u00020\u00002\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a#\u0010\f\u001a\u00020\u0005*\u00020\t2\u0006\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\f\u0010\r\u001a%\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0006\u001a\u00020\u00052\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0002¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Landroidx/graphics/shapes/x;", "Landroid/graphics/Matrix;", "matrix", "g", "(Landroidx/graphics/shapes/x;Landroid/graphics/Matrix;)Landroidx/graphics/shapes/x;", "Landroid/graphics/Path;", "path", "d", "(Landroidx/graphics/shapes/x;Landroid/graphics/Path;)Landroid/graphics/Path;", "Landroidx/graphics/shapes/n;", "", "progress", "b", "(Landroidx/graphics/shapes/n;FLandroid/graphics/Path;)Landroid/graphics/Path;", "", "Landroidx/graphics/shapes/d;", "cubics", "", "a", "(Landroid/graphics/Path;Ljava/util/List;)V", "graphics-shapes_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class a0 {

    /* JADX INFO: compiled from: Shapes.android.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00060\u0003j\u0002`\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "x", "y", "Landroidx/collection/t;", "Landroidx/graphics/shapes/TransformResult;", "a", "(FF)J"}, k = 3, mv = {1, 8, 0})
    static final class a implements s {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ float[] f46488a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Matrix f46489b;

        a(float[] fArr, Matrix matrix) {
            this.f46488a = fArr;
            this.f46489b = matrix;
        }

        @Override // androidx.graphics.shapes.s
        public final long a(float f10, float f11) {
            float[] fArr = this.f46488a;
            fArr[0] = f10;
            fArr[1] = f11;
            this.f46489b.mapPoints(fArr);
            float[] fArr2 = this.f46488a;
            return androidx.collection.t.d(fArr2[0], fArr2[1]);
        }
    }

    private static final void a(Path path, List<? extends d> list) {
        path.rewind();
        int size = list.size();
        boolean z10 = true;
        for (int i10 = 0; i10 < size; i10++) {
            d dVar = list.get(i10);
            if (z10) {
                path.moveTo(dVar.f(), dVar.g());
                z10 = false;
            }
            path.cubicTo(dVar.j(), dVar.k(), dVar.l(), dVar.m(), dVar.h(), dVar.i());
        }
        path.close();
    }

    @qd.l
    public static final Path b(@qd.l n nVar, float f10, @qd.l Path path) {
        Intrinsics.p(nVar, "<this>");
        Intrinsics.p(path, "path");
        a(path, nVar.a(f10));
        return path;
    }

    @JvmOverloads
    @qd.l
    public static final Path c(@qd.l x xVar) {
        Intrinsics.p(xVar, "<this>");
        return f(xVar, null, 1, null);
    }

    @JvmOverloads
    @qd.l
    public static final Path d(@qd.l x xVar, @qd.l Path path) {
        Intrinsics.p(xVar, "<this>");
        Intrinsics.p(path, "path");
        a(path, xVar.i());
        return path;
    }

    public static /* synthetic */ Path e(n nVar, float f10, Path path, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            path = new Path();
        }
        b(nVar, f10, path);
        return path;
    }

    public static /* synthetic */ Path f(x xVar, Path path, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            path = new Path();
        }
        d(xVar, path);
        return path;
    }

    @qd.l
    public static final x g(@qd.l x xVar, @qd.l Matrix matrix) {
        Intrinsics.p(xVar, "<this>");
        Intrinsics.p(matrix, "matrix");
        return xVar.l(new a(new float[2], matrix));
    }
}