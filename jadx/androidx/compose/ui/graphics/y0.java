package androidx.compose.ui.graphics;

import android.graphics.Path;
import androidx.compose.ui.graphics.j4;
import androidx.compose.ui.graphics.o4;
import androidx.graphics.path.a;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: AndroidPathIterator.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\nH\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017H\u0096\u0002¢\u0006\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u001a\u0010\u0007\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0014\u0010(\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010,\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+¨\u0006-"}, d2 = {"Landroidx/compose/ui/graphics/y0;", "Landroidx/compose/ui/graphics/j4;", "Landroidx/compose/ui/graphics/d4;", "path", "Landroidx/compose/ui/graphics/j4$a;", "conicEvaluation", "", "tolerance", "<init>", "(Landroidx/compose/ui/graphics/d4;Landroidx/compose/ui/graphics/j4$a;F)V", "", "includeConvertedConics", "", "k2", "(Z)I", "hasNext", "()Z", "", "outPoints", "offset", "Landroidx/compose/ui/graphics/o4$a;", "b1", "([FI)Landroidx/compose/ui/graphics/o4$a;", "Landroidx/compose/ui/graphics/o4;", "next", "()Landroidx/compose/ui/graphics/o4;", "a", "Landroidx/compose/ui/graphics/d4;", "getPath", "()Landroidx/compose/ui/graphics/d4;", "b", "Landroidx/compose/ui/graphics/j4$a;", "R0", "()Landroidx/compose/ui/graphics/j4$a;", "c", "F", "H0", "()F", "d", "[F", "segmentPoints", "Landroidx/graphics/path/a;", "e", "Landroidx/graphics/path/a;", "implementation", "ui-graphics"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAndroidPathIterator.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidPathIterator.android.kt\nandroidx/compose/ui/graphics/AndroidPathIterator\n+ 2 AndroidPath.android.kt\nandroidx/compose/ui/graphics/AndroidPath_androidKt\n*L\n1#1,88:1\n36#2,5:89\n*S KotlinDebug\n*F\n+ 1 AndroidPathIterator.android.kt\nandroidx/compose/ui/graphics/AndroidPathIterator\n*L\n38#1:89,5\n*E\n"})
final class y0 implements j4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final d4 f33471a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final j4.a f33472b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f33473c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final float[] f33474d = new float[8];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final androidx.graphics.path.a f33475e;

    /* JADX INFO: compiled from: AndroidPathIterator.android.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f33476a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f33477b;

        static {
            int[] iArr = new int[j4.a.values().length];
            try {
                iArr[j4.a.AsConic.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[j4.a.AsQuadratics.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f33476a = iArr;
            int[] iArr2 = new int[o4.a.values().length];
            try {
                iArr2[o4.a.Move.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[o4.a.Line.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[o4.a.Quadratic.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[o4.a.Conic.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[o4.a.Cubic.ordinal()] = 5;
            } catch (NoSuchFieldError unused7) {
            }
            f33477b = iArr2;
        }
    }

    public y0(@qd.l d4 d4Var, @qd.l j4.a aVar, float f10) {
        a.EnumC0403a enumC0403a;
        this.f33471a = d4Var;
        this.f33472b = aVar;
        this.f33473c = f10;
        if (!(d4Var instanceof v0)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        Path pathY = ((v0) d4Var).Y();
        int i10 = a.f33476a[aVar.ordinal()];
        if (i10 == 1) {
            enumC0403a = a.EnumC0403a.AsConic;
        } else {
            if (i10 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            enumC0403a = a.EnumC0403a.AsQuadratics;
        }
        this.f33475e = new androidx.graphics.path.a(pathY, enumC0403a, f10);
    }

    @Override // androidx.compose.ui.graphics.j4
    public float H0() {
        return this.f33473c;
    }

    @Override // androidx.compose.ui.graphics.j4
    @qd.l
    public j4.a R0() {
        return this.f33472b;
    }

    @Override // androidx.compose.ui.graphics.j4
    @qd.l
    public o4.a b1(@qd.l float[] fArr, int i10) {
        return z0.d(this.f33475e.e(fArr, i10));
    }

    @Override // androidx.compose.ui.graphics.j4
    @qd.l
    public d4 getPath() {
        return this.f33471a;
    }

    @Override // androidx.compose.ui.graphics.j4, java.util.Iterator
    public boolean hasNext() {
        return this.f33475e.hasNext();
    }

    @Override // androidx.compose.ui.graphics.j4
    public int k2(boolean z10) {
        return this.f33475e.k2(z10);
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.util.Iterator
    @qd.l
    public o4 next() {
        o4.a aVarD;
        float[] fArr = this.f33474d;
        if (fArr.length >= 8 && (aVarD = z0.d(this.f33475e.e(fArr, 0))) != o4.a.Done) {
            if (aVarD == o4.a.Close) {
                return p4.a();
            }
            int i10 = a.f33477b[aVarD.ordinal()];
            float[] fArr2 = i10 != 1 ? i10 != 2 ? (i10 == 3 || i10 == 4) ? new float[]{fArr[0], fArr[1], fArr[2], fArr[3], fArr[4], fArr[5]} : i10 != 5 ? new float[0] : new float[]{fArr[0], fArr[1], fArr[2], fArr[3], fArr[4], fArr[5], fArr[6], fArr[7]} : new float[]{fArr[0], fArr[1], fArr[2], fArr[3]} : new float[]{fArr[0], fArr[1]};
            return new o4(aVarD, fArr2, aVarD == o4.a.Conic ? fArr[6] : 0.0f);
        }
        return p4.b();
    }
}