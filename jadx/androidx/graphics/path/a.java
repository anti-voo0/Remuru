package androidx.graphics.path;

import android.graphics.Path;
import android.os.Build;
import androidx.graphics.path.e;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;
import qd.l;

/* JADX INFO: compiled from: PathIterator.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001cB#\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u000bH\u0096\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010\u0017\u001a\u00020\rH\u0007¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b \u0010\"R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001e\u0010#\u001a\u0004\b$\u0010%R\u0014\u0010)\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(¨\u0006*"}, d2 = {"Landroidx/graphics/path/a;", "", "Landroidx/graphics/path/e;", "Landroid/graphics/Path;", "path", "Landroidx/graphics/path/a$a;", "conicEvaluation", "", "tolerance", "<init>", "(Landroid/graphics/Path;Landroidx/graphics/path/a$a;F)V", "", "includeConvertedConics", "", "k2", "(Z)I", "hasNext", "()Z", "Landroidx/graphics/path/e$a;", "i", "()Landroidx/graphics/path/e$a;", "", "points", "offset", "e", "([FI)Landroidx/graphics/path/e$a;", "g", "()Landroidx/graphics/path/e;", "a", "Landroid/graphics/Path;", "c", "()Landroid/graphics/Path;", "b", "Landroidx/graphics/path/a$a;", "()Landroidx/graphics/path/a$a;", "F", "H0", "()F", "Landroidx/graphics/path/c;", "d", "Landroidx/graphics/path/c;", "implementation", "graphics-path_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class a implements Iterator<e>, KMappedMarker {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    private final Path f46466a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @l
    private final EnumC0403a f46467b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f46468c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @l
    private final c f46469d;

    /* JADX INFO: renamed from: androidx.graphics.path.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: PathIterator.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Landroidx/graphics/path/a$a;", "", "<init>", "(Ljava/lang/String;I)V", "AsConic", "AsQuadratics", "graphics-path_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public enum EnumC0403a {
        AsConic,
        AsQuadratics
    }

    public a(@l Path path, @l EnumC0403a conicEvaluation, float f10) {
        Intrinsics.p(path, "path");
        Intrinsics.p(conicEvaluation, "conicEvaluation");
        this.f46466a = path;
        this.f46467b = conicEvaluation;
        this.f46468c = f10;
        this.f46469d = Build.VERSION.SDK_INT >= 34 ? new b(path, conicEvaluation, f10) : new PathIteratorPreApi34Impl(path, conicEvaluation, f10);
    }

    public static int a(a aVar, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        return aVar.f46469d.a(z10);
    }

    public static /* synthetic */ e.a h(a aVar, float[] fArr, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        return aVar.e(fArr, i10);
    }

    public final float H0() {
        return this.f46468c;
    }

    @l
    public final EnumC0403a b() {
        return this.f46467b;
    }

    @l
    public final Path c() {
        return this.f46466a;
    }

    @JvmOverloads
    @l
    public final e.a d(@l float[] points) {
        Intrinsics.p(points, "points");
        return e(points, 0);
    }

    @JvmOverloads
    @l
    public final e.a e(@l float[] points, int i10) {
        Intrinsics.p(points, "points");
        return this.f46469d.g(points, i10);
    }

    @l
    public e g() {
        return this.f46469d.h();
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f46469d.f();
    }

    @l
    public final e.a i() {
        return this.f46469d.j();
    }

    public final int k2(boolean z10) {
        return this.f46469d.a(z10);
    }

    @Override // java.util.Iterator
    public e next() {
        return this.f46469d.h();
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public /* synthetic */ a(Path path, EnumC0403a enumC0403a, float f10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(path, (i10 & 2) != 0 ? EnumC0403a.AsQuadratics : enumC0403a, (i10 & 4) != 0 ? 0.25f : f10);
    }
}