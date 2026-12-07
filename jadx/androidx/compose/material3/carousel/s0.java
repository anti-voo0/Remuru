package androidx.compose.material3.carousel;

import androidx.camera.core.impl.r3;
import androidx.compose.material3.carousel.b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: KeylineList.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010!\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u001eB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J[\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u000f2\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\b2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J'\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0015\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ-\u0010!\u001a\u00020 2\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b!\u0010\"J%\u0010%\u001a\u00020 2\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\b2\u0006\u0010$\u001a\u00020#¢\u0006\u0004\b%\u0010&R\u0016\u0010\n\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010'R\u0016\u0010*\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010\u0007\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010'R\u0016\u0010\t\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010)R\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010,¨\u0006-"}, d2 = {"Landroidx/compose/material3/carousel/s0;", "Landroidx/compose/material3/carousel/r0;", "<init>", "()V", "", "f", "()I", "pivotIndex", "", "pivotOffset", "firstFocalIndex", "lastFocalIndex", "itemMainAxisSize", "carouselMainAxisSize", "itemSpacing", "", "Landroidx/compose/material3/carousel/s0$a;", "tmpKeylines", "Landroidx/compose/material3/carousel/o0;", "c", "(IFIIFFFLjava/util/List;)Ljava/util/List;", "size", "offset", "", "g", "(FF)Z", "h", "(FFF)Z", "isAnchor", "", "a", "(FZ)V", "Landroidx/compose/material3/carousel/p0;", "e", "(FFIF)Landroidx/compose/material3/carousel/p0;", "Landroidx/compose/material3/carousel/b;", "carouselAlignment", "d", "(FFI)Landroidx/compose/material3/carousel/p0;", "I", "b", "F", "focalItemSize", "", "Ljava/util/List;", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nKeylineList.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KeylineList.kt\nandroidx/compose/material3/carousel/KeylineListScopeImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,569:1\n1863#2,2:570\n1863#2,2:572\n*S KotlinDebug\n*F\n+ 1 KeylineList.kt\nandroidx/compose/material3/carousel/KeylineListScopeImpl\n*L\n458#1:570,2\n486#1:572,2\n*E\n"})
final class s0 implements r0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f20967b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f20969d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f20966a = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f20968c = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final List<a> f20970e = new ArrayList();

    /* JADX INFO: compiled from: KeylineList.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0015\u001a\u00020\u00042\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0017\u001a\u0004\b\u0018\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u0019\u001a\u0004\b\u001a\u0010\u000b¨\u0006\u001b"}, d2 = {"Landroidx/compose/material3/carousel/s0$a;", "", "", "size", "", "isAnchor", "<init>", "(FZ)V", "a", "()F", "b", "()Z", "c", "(FZ)Landroidx/compose/material3/carousel/s0$a;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "F", "e", "Z", "f", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final float f20971a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f20972b;

        public a(float f10, boolean z10) {
            this.f20971a = f10;
            this.f20972b = z10;
        }

        public static a d(a aVar, float f10, boolean z10, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                f10 = aVar.f20971a;
            }
            if ((i10 & 2) != 0) {
                z10 = aVar.f20972b;
            }
            aVar.getClass();
            return new a(f10, z10);
        }

        public final float a() {
            return this.f20971a;
        }

        public final boolean b() {
            return this.f20972b;
        }

        @qd.l
        public final a c(float f10, boolean z10) {
            return new a(f10, z10);
        }

        public final float e() {
            return this.f20971a;
        }

        public boolean equals(@qd.m Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Float.compare(this.f20971a, aVar.f20971a) == 0 && this.f20972b == aVar.f20972b;
        }

        public final boolean f() {
            return this.f20972b;
        }

        public int hashCode() {
            return Boolean.hashCode(this.f20972b) + (Float.hashCode(this.f20971a) * 31);
        }

        @qd.l
        public String toString() {
            StringBuilder sb2 = new StringBuilder("TmpKeyline(size=");
            sb2.append(this.f20971a);
            sb2.append(", isAnchor=");
            return r3.a(sb2, this.f20972b, ')');
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00fa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final List<o0> c(int i10, float f10, int i11, int i12, float f11, float f12, float f13, List<a> list) {
        a aVar;
        float f14;
        float fE;
        a aVar2;
        a aVar3;
        boolean z10;
        Iterator<Integer> it;
        Iterator<Integer> it2;
        a aVar4 = list.get(i10);
        ArrayList arrayList = new ArrayList();
        if (g(aVar4.e(), f10)) {
            fE = f10 - (aVar4.e() / 2);
        } else {
            if (!h(aVar4.e(), f10, f12)) {
                aVar = aVar4;
                f14 = 0.0f;
                aVar2 = aVar;
                float fE2 = aVar2.e();
                if (i11 <= i10 || i10 > i12) {
                    aVar3 = aVar2;
                    z10 = false;
                } else {
                    aVar3 = aVar2;
                    z10 = true;
                }
                arrayList.add(new o0(fE2, f10, f10, z10, aVar3.f(), true, f14));
                float f15 = 2;
                float f16 = f11 / f15;
                float fE3 = (f10 - f16) - f13;
                it = RangesKt.k0(i10 - 1, 0).iterator();
                float f17 = fE3;
                while (it.hasNext()) {
                    int iB = ((IntIterator) it).b();
                    a aVar5 = list.get(iB);
                    float fE4 = fE3 - (aVar5.e() / f15);
                    arrayList.add(0, new o0(aVar5.e(), fE4, f17 - f16, i11 <= iB && iB <= i12, aVar5.f(), false, g(aVar5.e(), fE4) ? Math.abs(fE4 - (aVar5.e() / f15)) : 0.0f));
                    fE3 -= aVar5.e() + f13;
                    f17 -= f11 + f13;
                }
                float fE5 = f10 + f16 + f13;
                it2 = RangesKt.W1(i10 + 1, list.size()).iterator();
                float f18 = fE5;
                while (it2.hasNext()) {
                    int iB2 = ((IntIterator) it2).b();
                    a aVar6 = list.get(iB2);
                    float fE6 = (aVar6.e() / f15) + fE5;
                    arrayList.add(new o0(aVar6.e(), fE6, f18 + f16, i11 <= iB2 && iB2 <= i12, aVar6.f(), false, h(aVar6.e(), fE6, f12) ? ((aVar6.e() / f15) + fE6) - f12 : 0.0f));
                    fE5 += aVar6.e() + f13;
                    f18 += f11 + f13;
                }
                return arrayList;
            }
            fE = ((aVar4.e() / 2) + f10) - f12;
        }
        f14 = fE;
        aVar = aVar4;
        aVar2 = aVar;
        float fE22 = aVar2.e();
        if (i11 <= i10) {
            aVar3 = aVar2;
            z10 = false;
        }
        arrayList.add(new o0(fE22, f10, f10, z10, aVar3.f(), true, f14));
        float f152 = 2;
        float f162 = f11 / f152;
        float fE32 = (f10 - f162) - f13;
        it = RangesKt.k0(i10 - 1, 0).iterator();
        float f172 = fE32;
        while (it.hasNext()) {
        }
        float fE52 = f10 + f162 + f13;
        it2 = RangesKt.W1(i10 + 1, list.size()).iterator();
        float f182 = fE52;
        while (it2.hasNext()) {
        }
        return arrayList;
    }

    private final int f() {
        int i10 = this.f20966a;
        while (i10 < CollectionsKt.L(this.f20970e)) {
            int i11 = i10 + 1;
            if (this.f20970e.get(i11).e() != this.f20967b) {
                break;
            }
            i10 = i11;
        }
        return i10;
    }

    private final boolean g(float f10, float f11) {
        float f12 = f10 / 2;
        return f11 - f12 < 0.0f && f11 + f12 > 0.0f;
    }

    private final boolean h(float f10, float f11, float f12) {
        float f13 = f10 / 2;
        return f11 - f13 < f12 && f11 + f13 > f12;
    }

    @Override // androidx.compose.material3.carousel.r0
    public void a(float f10, boolean z10) {
        this.f20970e.add(new a(f10, z10));
        if (f10 > this.f20967b) {
            this.f20966a = CollectionsKt.L(this.f20970e);
            this.f20967b = f10;
        }
    }

    @qd.l
    public final p0 d(float f10, float f11, int i10) {
        float f12;
        int iF = f();
        int i11 = this.f20966a;
        int i12 = iF - i11;
        this.f20968c = i11;
        b.a aVar = b.f20831b;
        aVar.getClass();
        if (i10 == b.a()) {
            float f13 = 0.0f;
            if (f11 != 0.0f) {
                int i13 = i12 % 2;
                if (i13 + ((((i13 ^ 2) & ((-i13) | i13)) >> 31) & 2) != 0) {
                    f13 = f11 / 2.0f;
                }
            }
            float f14 = 2;
            f12 = ((f10 / f14) - ((this.f20967b / f14) * i12)) - f13;
        } else {
            aVar.getClass();
            f12 = i10 == b.b() ? f10 - (this.f20967b / 2) : this.f20967b / 2;
        }
        this.f20969d = f12;
        return new p0(c(this.f20968c, f12, this.f20966a, iF, this.f20967b, f10, f11, this.f20970e));
    }

    @qd.l
    public final p0 e(float f10, float f11, int i10, float f12) {
        return new p0(c(i10, f12, this.f20966a, f(), this.f20967b, f10, f11, this.f20970e));
    }
}