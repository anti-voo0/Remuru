package androidx.graphics.path;

import android.graphics.Path;
import android.graphics.PointF;
import androidx.graphics.path.a;
import androidx.graphics.path.e;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import qd.l;

/* JADX INFO: compiled from: PathIteratorImpl.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u0014\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\r\b \u0018\u0000 )2\u00020\u0001:\u0001\u0015B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ%\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012H&¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0012H&¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\fH&¢\u0006\u0004\b\u0019\u0010\u001aJ!\u0010\u001d\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\n2\b\b\u0002\u0010\u001c\u001a\u00020\u0014H&¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010 \u001a\u00020\u001f¢\u0006\u0004\b \u0010!R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\"\u001a\u0004\b#\u0010$R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0010\u0010%\u001a\u0004\b&\u0010'R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b&\u0010(\u001a\u0004\b)\u0010*R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010+¨\u0006,"}, d2 = {"Landroidx/graphics/path/c;", "", "Landroid/graphics/Path;", "path", "Landroidx/graphics/path/a$a;", "conicEvaluation", "", "tolerance", "<init>", "(Landroid/graphics/Path;Landroidx/graphics/path/a$a;F)V", "", "pointsData", "Landroidx/graphics/path/e$a;", "type", "", "Landroid/graphics/PointF;", "b", "([FLandroidx/graphics/path/e$a;)[Landroid/graphics/PointF;", "", "includeConvertedConics", "", "a", "(Z)I", "f", "()Z", "j", "()Landroidx/graphics/path/e$a;", "points", "offset", "g", "([FI)Landroidx/graphics/path/e$a;", "Landroidx/graphics/path/e;", "h", "()Landroidx/graphics/path/e;", "Landroid/graphics/Path;", "d", "()Landroid/graphics/Path;", "Landroidx/graphics/path/a$a;", "c", "()Landroidx/graphics/path/a$a;", "F", "e", "()F", "[F", "graphics-path_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPathIteratorImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PathIteratorImpl.kt\nandroidx/graphics/path/PathIteratorImpl\n+ 2 ArrayIntrinsics.kt\nkotlin/ArrayIntrinsicsKt\n*L\n1#1,304:1\n26#2:305\n*S KotlinDebug\n*F\n+ 1 PathIteratorImpl.kt\nandroidx/graphics/path/PathIteratorImpl\n*L\n104#1:305\n*E\n"})
public abstract class c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @l
    private static final a f46472e = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    private final Path f46473a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @l
    private final a.EnumC0403a f46474b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f46475c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @l
    private final float[] f46476d;

    /* JADX INFO: compiled from: PathIteratorImpl.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/graphics/path/c$a;", "", "<init>", "()V", "graphics-path_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    private static final class a {
        private a() {
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: compiled from: PathIteratorImpl.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f46477a;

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
            f46477a = iArr;
        }
    }

    static {
        System.loadLibrary("androidx.graphics.path");
    }

    public c(@l Path path, @l a.EnumC0403a conicEvaluation, float f10) {
        Intrinsics.p(path, "path");
        Intrinsics.p(conicEvaluation, "conicEvaluation");
        this.f46473a = path;
        this.f46474b = conicEvaluation;
        this.f46475c = f10;
        this.f46476d = new float[8];
    }

    private final PointF[] b(float[] fArr, e.a aVar) {
        int i10 = b.f46477a[aVar.ordinal()];
        return i10 != 1 ? i10 != 2 ? (i10 == 3 || i10 == 4) ? new PointF[]{new PointF(fArr[0], fArr[1]), new PointF(fArr[2], fArr[3]), new PointF(fArr[4], fArr[5])} : i10 != 5 ? new PointF[0] : new PointF[]{new PointF(fArr[0], fArr[1]), new PointF(fArr[2], fArr[3]), new PointF(fArr[4], fArr[5]), new PointF(fArr[6], fArr[7])} : new PointF[]{new PointF(fArr[0], fArr[1]), new PointF(fArr[2], fArr[3])} : new PointF[]{new PointF(fArr[0], fArr[1])};
    }

    public static /* synthetic */ e.a i(c cVar, float[] fArr, int i10, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: next");
        }
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        return cVar.g(fArr, i10);
    }

    public abstract int a(boolean z10);

    @l
    public final a.EnumC0403a c() {
        return this.f46474b;
    }

    @l
    public final Path d() {
        return this.f46473a;
    }

    public final float e() {
        return this.f46475c;
    }

    public abstract boolean f();

    @l
    public abstract e.a g(@l float[] fArr, int i10);

    @l
    public final e h() {
        e.a aVarG = g(this.f46476d, 0);
        if (aVarG == e.a.Done) {
            return f.b();
        }
        if (aVarG == e.a.Close) {
            return f.a();
        }
        return new e(aVarG, b(this.f46476d, aVarG), aVarG == e.a.Conic ? this.f46476d[6] : 0.0f);
    }

    @l
    public abstract e.a j();

    public /* synthetic */ c(Path path, a.EnumC0403a enumC0403a, float f10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(path, (i10 & 2) != 0 ? a.EnumC0403a.AsQuadratics : enumC0403a, (i10 & 4) != 0 ? 0.25f : f10);
    }
}