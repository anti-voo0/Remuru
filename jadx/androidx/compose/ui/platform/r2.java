package androidx.compose.ui.platform;

import android.graphics.Matrix;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: LayerMatrixCache.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0001\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B?\u00126\u0010\n\u001a2\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t0\u0003¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\t¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\t¢\u0006\u0004\b\u000f\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0006\u001a\u00028\u0000¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0006\u001a\u00028\u0000¢\u0006\u0004\b\u0013\u0010\u0012J\u001d\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00028\u00002\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00028\u00002\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0018\u0010\u0017J\u001d\u0010\u001b\u001a\u00020\u00192\u0006\u0010\u0006\u001a\u00028\u00002\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\u001d\u0010\u001d\u001a\u00020\u00192\u0006\u0010\u0006\u001a\u00028\u00002\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001d\u0010\u001cRD\u0010\n\u001a2\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t0\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u001eR\u0018\u0010 \u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u001fR\u0016\u0010\"\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010!R\u0016\u0010#\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010!R\u0016\u0010&\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010%R\u0016\u0010'\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010%R\u0016\u0010(\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010%R\u0016\u0010)\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010%¨\u0006*"}, d2 = {"Landroidx/compose/ui/platform/r2;", "T", "", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "target", "Landroid/graphics/Matrix;", "matrix", "", "getMatrix", "<init>", "(Lkotlin/jvm/functions/Function2;)V", "h", "()V", "c", "Landroidx/compose/ui/graphics/v3;", "b", "(Ljava/lang/Object;)[F", "a", "Lo0/e;", "rect", "d", "(Ljava/lang/Object;Lo0/e;)V", "f", "Lo0/g;", "offset", "e", "(Ljava/lang/Object;J)J", "g", "Lkotlin/jvm/functions/Function2;", "Landroid/graphics/Matrix;", "androidMatrixCache", "[F", "matrixCache", "inverseMatrixCache", "", "Z", "isDirty", "isInverseDirty", "isInverseValid", "isIdentity", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nLayerMatrixCache.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LayerMatrixCache.android.kt\nandroidx/compose/ui/platform/LayerMatrixCache\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,134:1\n1#2:135\n*E\n"})
public final class r2<T> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f35649i = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final Function2<T, Matrix, Unit> f35650a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private Matrix f35651b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f35654e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f35655f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private float[] f35652c = androidx.compose.ui.graphics.v3.c(null, 1, null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private float[] f35653d = androidx.compose.ui.graphics.v3.c(null, 1, null);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f35656g = true;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f35657h = true;

    /* JADX WARN: Multi-variable type inference failed */
    public r2(@qd.l Function2<? super T, ? super Matrix, Unit> function2) {
        this.f35650a = function2;
    }

    @qd.m
    public final float[] a(T t10) {
        float[] fArr = this.f35653d;
        if (this.f35655f) {
            this.f35656g = p2.a(b(t10), fArr);
            this.f35655f = false;
        }
        if (this.f35656g) {
            return fArr;
        }
        return null;
    }

    @qd.l
    public final float[] b(T t10) {
        float[] fArr = this.f35652c;
        if (!this.f35654e) {
            return fArr;
        }
        Matrix matrix = this.f35651b;
        if (matrix == null) {
            matrix = new Matrix();
            this.f35651b = matrix;
        }
        this.f35650a.invoke(t10, matrix);
        androidx.compose.ui.graphics.s0.b(fArr, matrix);
        this.f35654e = false;
        this.f35657h = androidx.compose.ui.graphics.w3.b(fArr);
        return fArr;
    }

    public final void c() {
        this.f35654e = true;
        this.f35655f = true;
    }

    public final void d(T t10, @qd.l o0.e eVar) {
        float[] fArrB = b(t10);
        if (this.f35657h) {
            return;
        }
        androidx.compose.ui.graphics.v3.l(fArrB, eVar);
    }

    public final long e(T t10, long j10) {
        return !this.f35657h ? androidx.compose.ui.graphics.v3.j(b(t10), j10) : j10;
    }

    public final void f(T t10, @qd.l o0.e eVar) {
        float[] fArrA = a(t10);
        if (fArrA == null) {
            eVar.B(0.0f, 0.0f, 0.0f, 0.0f);
        } else {
            if (this.f35657h) {
                return;
            }
            androidx.compose.ui.graphics.v3.l(fArrA, eVar);
        }
    }

    public final long g(T t10, long j10) {
        float[] fArrA = a(t10);
        if (fArrA != null) {
            return !this.f35657h ? androidx.compose.ui.graphics.v3.j(fArrA, j10) : j10;
        }
        o0.g.f114490b.getClass();
        return o0.g.f114492d;
    }

    public final void h() {
        this.f35654e = false;
        this.f35655f = false;
        this.f35657h = true;
        this.f35656g = true;
        androidx.compose.ui.graphics.v3.m(this.f35652c);
        androidx.compose.ui.graphics.v3.m(this.f35653d);
    }
}