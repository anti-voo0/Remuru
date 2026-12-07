package androidx.compose.foundation.gestures;

import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: AnchoredDraggable.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0014\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\b\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0013\u0010\n\u001a\u00020\t*\u00020\u0005H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0013\u0010\f\u001a\u00020\t*\u00020\u0005H\u0002¢\u0006\u0004\b\f\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\t2\u0006\u0010\r\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0014\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u0013\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J!\u0010\u0017\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001b\u0010\u001aJ\u0019\u0010\u001e\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\t2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b \u0010!J\u001a\u0010$\u001a\u00020\u00102\b\u0010#\u001a\u0004\u0018\u00010\"H\u0096\u0002¢\u0006\u0004\b$\u0010\u0012J\u000f\u0010%\u001a\u00020\u001cH\u0016¢\u0006\u0004\b%\u0010&J\u000f\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b(\u0010)R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010*R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010+R\u001a\u0010.\u001a\u00020\u001c8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000e\u0010,\u001a\u0004\b-\u0010&¨\u0006/"}, d2 = {"Landroidx/compose/foundation/gestures/s0;", "T", "Landroidx/compose/foundation/gestures/p2;", "", "keys", "", "anchors", "<init>", "(Ljava/util/List;[F)V", "", "j", "([F)F", "i", "anchor", "c", "(Ljava/lang/Object;)F", "", "d", "(Ljava/lang/Object;)Z", "position", "b", "(F)Ljava/lang/Object;", "searchUpwards", "a", "(FZ)Ljava/lang/Object;", "h", "()F", "f", "", "index", "e", "(I)Ljava/lang/Object;", "g", "(I)F", "", "other", "equals", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Ljava/util/List;", "[F", "I", "m", "size", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAnchoredDraggable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnchoredDraggable.kt\nandroidx/compose/foundation/gestures/DefaultDraggableAnchors\n+ 2 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,1819:1\n97#2,4:1820\n13587#3,3:1824\n13587#3,3:1827\n*S KotlinDebug\n*F\n+ 1 AnchoredDraggable.kt\nandroidx/compose/foundation/gestures/DefaultDraggableAnchors\n*L\n1607#1:1820,4\n1623#1:1824,3\n1637#1:1827,3\n*E\n"})
final class s0<T> implements p2<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final List<T> f9034a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final float[] f9035b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f9036c;

    /* JADX WARN: Multi-variable type inference failed */
    public s0(@qd.l List<? extends T> list, @qd.l float[] fArr) {
        this.f9034a = list;
        this.f9035b = fArr;
        if (!(list.size() == fArr.length)) {
            androidx.compose.foundation.internal.g.g("DraggableAnchors were constructed with inconsistent key-value sizes. Keys: " + list + " | Anchors: " + ArraysKt.Zy(fArr));
        }
        this.f9036c = fArr.length;
    }

    private final float i(float[] fArr) {
        if (fArr.length == 0) {
            return Float.NaN;
        }
        float fMax = fArr[0];
        int iLe = ArraysKt.Le(fArr);
        int i10 = 1;
        if (1 <= iLe) {
            while (true) {
                fMax = Math.max(fMax, fArr[i10]);
                if (i10 == iLe) {
                    break;
                }
                i10++;
            }
        }
        return fMax;
    }

    private final float j(float[] fArr) {
        if (fArr.length == 0) {
            return Float.NaN;
        }
        float fMin = fArr[0];
        int iLe = ArraysKt.Le(fArr);
        int i10 = 1;
        if (1 <= iLe) {
            while (true) {
                fMin = Math.min(fMin, fArr[i10]);
                if (i10 == iLe) {
                    break;
                }
                i10++;
            }
        }
        return fMin;
    }

    @Override // androidx.compose.foundation.gestures.p2
    @qd.m
    public T a(float f10, boolean z10) {
        float[] fArr = this.f9035b;
        int length = fArr.length;
        int i10 = 0;
        int i11 = -1;
        float f11 = Float.POSITIVE_INFINITY;
        int i12 = 0;
        while (i10 < length) {
            float f12 = fArr[i10];
            int i13 = i12 + 1;
            float f13 = z10 ? f12 - f10 : f10 - f12;
            if (f13 < 0.0f) {
                f13 = Float.POSITIVE_INFINITY;
            }
            if (f13 <= f11) {
                i11 = i12;
                f11 = f13;
            }
            i10++;
            i12 = i13;
        }
        if (i11 == -1) {
            return null;
        }
        return this.f9034a.get(i11);
    }

    @Override // androidx.compose.foundation.gestures.p2
    @qd.m
    public T b(float f10) {
        float[] fArr = this.f9035b;
        int length = fArr.length;
        float f11 = Float.POSITIVE_INFINITY;
        int i10 = 0;
        int i11 = -1;
        int i12 = 0;
        while (i10 < length) {
            int i13 = i12 + 1;
            float fAbs = Math.abs(f10 - fArr[i10]);
            if (fAbs <= f11) {
                i11 = i12;
                f11 = fAbs;
            }
            i10++;
            i12 = i13;
        }
        if (i11 == -1) {
            return null;
        }
        return this.f9034a.get(i11);
    }

    @Override // androidx.compose.foundation.gestures.p2
    public float c(T t10) {
        int iIndexOf = this.f9034a.indexOf(t10);
        float[] fArr = this.f9035b;
        return (iIndexOf < 0 || iIndexOf >= fArr.length) ? ((Number) k.v().invoke(Integer.valueOf(iIndexOf))).floatValue() : fArr[iIndexOf];
    }

    @Override // androidx.compose.foundation.gestures.p2
    public boolean d(T t10) {
        return this.f9034a.indexOf(t10) != -1;
    }

    @Override // androidx.compose.foundation.gestures.p2
    @qd.m
    public T e(int i10) {
        return (T) CollectionsKt.b3(this.f9034a, i10);
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s0)) {
            return false;
        }
        s0 s0Var = (s0) obj;
        return Intrinsics.g(this.f9034a, s0Var.f9034a) && Arrays.equals(this.f9035b, s0Var.f9035b) && this.f9036c == s0Var.f9036c;
    }

    @Override // androidx.compose.foundation.gestures.p2
    public float f() {
        return i(this.f9035b);
    }

    @Override // androidx.compose.foundation.gestures.p2
    public float g(int i10) {
        float[] fArr = this.f9035b;
        return (i10 < 0 || i10 >= fArr.length) ? ((Number) k.v().invoke(Integer.valueOf(i10))).floatValue() : fArr[i10];
    }

    @Override // androidx.compose.foundation.gestures.p2
    public float h() {
        return j(this.f9035b);
    }

    public int hashCode() {
        return ((Arrays.hashCode(this.f9035b) + (this.f9034a.hashCode() * 31)) * 31) + this.f9036c;
    }

    @Override // androidx.compose.foundation.gestures.p2
    public int m() {
        return this.f9036c;
    }

    @qd.l
    public String toString() {
        StringBuilder sb2 = new StringBuilder("DraggableAnchors(anchors={");
        int i10 = this.f9036c;
        for (int i11 = 0; i11 < i10; i11++) {
            StringBuilder sb3 = new StringBuilder();
            sb3.append(CollectionsKt.b3(this.f9034a, i11));
            sb3.append(org.objectweb.asm.signature.b.f117579d);
            sb3.append(g(i11));
            sb2.append(sb3.toString());
            if (i11 < this.f9036c - 1) {
                sb2.append(", ");
            }
        }
        sb2.append("})");
        return sb2.toString();
    }
}