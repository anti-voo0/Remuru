package androidx.compose.material3.carousel;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Arrangement.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0001\u0018\u0000 \u00182\u00020\u0001:\u0001\u0015B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0004\u0012\u0006\u0010\n\u001a\u00020\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\u0002¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0016\u001a\u0004\b\u001b\u0010\u0014R\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0017\u001a\u0004\b\u001d\u0010\u0019R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0016\u001a\u0004\b\u001e\u0010\u0014R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0017\u001a\u0004\b\u001c\u0010\u0019R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0016\u001a\u0004\b\u001a\u0010\u0014¨\u0006\u001f"}, d2 = {"Landroidx/compose/material3/carousel/a;", "", "", "priority", "", "smallSize", "smallCount", "mediumSize", "mediumCount", "largeSize", "largeCount", "<init>", "(IFIFIFI)V", "", "i", "()Z", "targetLargeSize", "b", "(F)F", "j", "()I", "a", "I", "F", "h", "()F", "c", "g", "d", "f", "e", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
public final class a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    public static final C0156a f20818h = new C0156a();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f20819i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final float f20820j = 0.1f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f20821a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f20822b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f20823c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f20824d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f20825e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final float f20826f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f20827g;

    /* JADX INFO: renamed from: androidx.compose.material3.carousel.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Arrangement.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0015\n\u0002\b\n\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Jg\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J7\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J_\u0010\u001d\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u0017¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010\u001f\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006!"}, d2 = {"Landroidx/compose/material3/carousel/a$a;", "", "<init>", "()V", "", "priority", "", "availableSpace", "itemSpacing", "smallCount", "smallSize", "minSmallSize", "maxSmallSize", "mediumCount", "mediumSize", "largeCount", "largeSize", "Landroidx/compose/material3/carousel/a;", "c", "(IFFIFFFIFIF)Landroidx/compose/material3/carousel/a;", "a", "(FIFII)F", "targetSmallSize", "", "smallCounts", "targetMediumSize", "mediumCounts", "targetLargeSize", "largeCounts", "b", "(FFFFF[IF[IF[I)Landroidx/compose/material3/carousel/a;", "MediumItemFlexPercentage", "F", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class C0156a {
        private C0156a() {
        }

        private final float a(float f10, int i10, float f11, int i11, int i12) {
            float f12 = i11 / 2.0f;
            return (f10 - ((i10 + f12) * f11)) / (i12 + f12);
        }

        /* JADX WARN: Removed duplicated region for block: B:13:0x0037  */
        /* JADX WARN: Removed duplicated region for block: B:14:0x003c  */
        /* JADX WARN: Removed duplicated region for block: B:22:0x0064  */
        /* JADX WARN: Removed duplicated region for block: B:24:0x006e  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private final a c(int i10, float f10, float f11, int i11, float f12, float f13, float f14, int i12, float f15, int i13, float f16) {
            float fMax;
            float f17;
            C0156a c0156a;
            int i14;
            int i15;
            float fA;
            float f18;
            float f19;
            float f20 = f10 - ((((i13 + i12) + i11) - 1) * f11);
            float fH = RangesKt.H(f12, f13, f14);
            float f21 = i13;
            float f22 = i12;
            float f23 = i11;
            float f24 = f20 - ((fH * f23) + ((f15 * f22) + (f16 * f21)));
            if (i11 <= 0 || f24 <= 0.0f) {
                if (i11 > 0 && f24 < 0.0f) {
                    fMax = Math.max(f24 / f23, f13 - fH);
                }
                if (i11 <= 0) {
                    f17 = fH;
                    i14 = i12;
                    i15 = i13;
                    c0156a = this;
                } else {
                    f17 = 0.0f;
                    c0156a = this;
                    i14 = i12;
                    i15 = i13;
                }
                fA = c0156a.a(f20, i11, f17, i14, i15);
                float f25 = f17;
                f18 = (fA + f25) / 2.0f;
                if (i14 > 0 && fA != f16) {
                    f19 = (f16 - fA) * f21;
                    float fMin = Math.min(Math.abs(f19), 0.1f * f18 * f22);
                    if (f19 <= 0.0f) {
                        f18 -= fMin / f22;
                        fA += fMin / f21;
                    } else {
                        f18 += fMin / f22;
                        fA -= fMin / f21;
                    }
                }
                return new a(i10, f25, i11, f18, i14, fA, i15);
            }
            fMax = Math.min(f24 / f23, f14 - fH);
            fH += fMax;
            if (i11 <= 0) {
            }
            fA = c0156a.a(f20, i11, f17, i14, i15);
            float f252 = f17;
            f18 = (fA + f252) / 2.0f;
            if (i14 > 0) {
                f19 = (f16 - fA) * f21;
                float fMin2 = Math.min(Math.abs(f19), 0.1f * f18 * f22);
                if (f19 <= 0.0f) {
                }
            }
            return new a(i10, f252, i11, f18, i14, fA, i15);
        }

        @qd.m
        public final a b(float f10, float f11, float f12, float f13, float f14, @qd.l int[] iArr, float f15, @qd.l int[] iArr2, float f16, @qd.l int[] iArr3) {
            int[] iArr4 = iArr;
            int length = iArr3.length;
            a aVar = null;
            int i10 = 1;
            int i11 = 0;
            while (i11 < length) {
                int i12 = iArr3[i11];
                int length2 = iArr2.length;
                int i13 = 0;
                while (i13 < length2) {
                    int i14 = iArr2[i13];
                    int length3 = iArr4.length;
                    int i15 = 0;
                    while (i15 < length3) {
                        int i16 = i13;
                        int i17 = iArr4[i15];
                        a aVar2 = aVar;
                        int i18 = i11;
                        int i19 = length2;
                        int i20 = length3;
                        int i21 = i15;
                        a aVarC = c(i10, f10, f11, i17, f12, f13, f14, i14, f15, i12, f16);
                        if (aVar2 != null && aVarC.b(f16) >= aVar2.b(f16)) {
                            aVar = aVar2;
                        } else {
                            if (aVarC.b(f16) == 0.0f) {
                                return aVarC;
                            }
                            aVar = aVarC;
                        }
                        i10++;
                        i15 = i21 + 1;
                        iArr4 = iArr;
                        i11 = i18;
                        length2 = i19;
                        i13 = i16;
                        length3 = i20;
                    }
                    i13++;
                    iArr4 = iArr;
                }
                i11++;
                iArr4 = iArr;
            }
            return aVar;
        }

        public C0156a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public a(int i10, float f10, int i11, float f11, int i12, float f12, int i13) {
        this.f20821a = i10;
        this.f20822b = f10;
        this.f20823c = i11;
        this.f20824d = f11;
        this.f20825e = i12;
        this.f20826f = f12;
        this.f20827g = i13;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final float b(float f10) {
        if (i()) {
            return Math.abs(f10 - this.f20826f) * this.f20821a;
        }
        return Float.MAX_VALUE;
    }

    private final boolean i() {
        int i10 = this.f20827g;
        if (i10 <= 0 || this.f20823c <= 0 || this.f20825e <= 0) {
            return i10 <= 0 || this.f20823c <= 0 || this.f20826f > this.f20822b;
        }
        float f10 = this.f20826f;
        float f11 = this.f20824d;
        return f10 > f11 && f11 > this.f20822b;
    }

    public final int c() {
        return this.f20827g;
    }

    public final float d() {
        return this.f20826f;
    }

    public final int e() {
        return this.f20825e;
    }

    public final float f() {
        return this.f20824d;
    }

    public final int g() {
        return this.f20823c;
    }

    public final float h() {
        return this.f20822b;
    }

    public final int j() {
        return this.f20827g + this.f20825e + this.f20823c;
    }
}