package androidx.graphics.shapes;

import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: FloatMapping.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a'\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a'\u0010\u000b\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"", "progress", "progressFrom", "progressTo", "", "b", "(FFF)Z", "Landroidx/collection/w;", "xValues", "yValues", "x", "a", "(Landroidx/collection/w;Landroidx/collection/w;F)F", "p", "", "c", "(Landroidx/collection/w;)V", "graphics-shapes_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFloatMapping.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FloatMapping.kt\nandroidx/graphics/shapes/FloatMappingKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 FloatList.kt\nandroidx/collection/FloatList\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,99:1\n1#2:100\n75#3:101\n190#3,3:104\n253#3,4:107\n193#3,2:111\n258#3:113\n195#3:114\n223#4,2:102\n1774#4,4:115\n*S KotlinDebug\n*F\n+ 1 FloatMapping.kt\nandroidx/graphics/shapes/FloatMappingKt\n*L\n42#1:101\n93#1:104,3\n93#1:107,4\n93#1:111,2\n93#1:113\n93#1:114\n42#1:102,2\n96#1:115,4\n*E\n"})
public final class j {
    public static final float a(@qd.l androidx.collection.w xValues, @qd.l androidx.collection.w yValues, float f10) {
        Intrinsics.p(xValues, "xValues");
        Intrinsics.p(yValues, "yValues");
        if (0.0f > f10 || f10 > 1.0f) {
            throw new IllegalArgumentException(("Invalid progress: " + f10).toString());
        }
        Iterator<Integer> it = RangesKt.W1(0, xValues.f6270b).iterator();
        while (it.hasNext()) {
            int iB = ((IntIterator) it).b();
            int i10 = iB + 1;
            if (b(f10, xValues.w(iB), xValues.w(i10 % xValues.f6270b))) {
                int i11 = i10 % xValues.f6270b;
                float fM = b0.m(xValues.w(i11) - xValues.w(iB), 1.0f);
                return b0.m((b0.m(yValues.w(i11) - yValues.w(iB), 1.0f) * (fM < 0.001f ? 0.5f : b0.m(f10 - xValues.w(iB), 1.0f) / fM)) + yValues.w(iB), 1.0f);
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    public static final boolean b(float f10, float f11, float f12) {
        return f12 >= f11 ? f11 <= f10 && f10 <= f12 : f10 >= f11 || f10 <= f12;
    }

    public static final void c(@qd.l androidx.collection.w p10) {
        int i10;
        Intrinsics.p(p10, "p");
        Boolean boolValueOf = Boolean.TRUE;
        float[] fArr = p10.f6269a;
        int i11 = p10.f6270b;
        int i12 = 0;
        while (true) {
            boolean z10 = true;
            if (i12 >= i11) {
                break;
            }
            float f10 = fArr[i12];
            if (!boolValueOf.booleanValue() || 0.0f > f10 || f10 > 1.0f) {
                z10 = false;
            }
            boolValueOf = Boolean.valueOf(z10);
            i12++;
        }
        if (!boolValueOf.booleanValue()) {
            throw new IllegalArgumentException("FloatMapping - Progress outside of range: ".concat(androidx.collection.w.T(p10, null, null, null, 0, null, 31, null)).toString());
        }
        Iterable iterableW1 = RangesKt.W1(1, p10.f6270b);
        if ((iterableW1 instanceof Collection) && ((Collection) iterableW1).isEmpty()) {
            i10 = 0;
        } else {
            Iterator it = iterableW1.iterator();
            i10 = 0;
            while (it.hasNext()) {
                int iB = ((IntIterator) it).b();
                if (p10.w(iB) < p10.w(iB - 1) && (i10 = i10 + 1) < 0) {
                    CollectionsKt.a0();
                    throw null;
                }
            }
        }
        if (!(i10 <= 1)) {
            throw new IllegalArgumentException("FloatMapping - Progress wraps more than once: ".concat(androidx.collection.w.T(p10, null, null, null, 0, null, 31, null)).toString());
        }
    }
}