package androidx.compose.animation.core;

import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ArcSpline.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001:\u0001\u000eB%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0010\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0004¢\u0006\u0004\b\u0010\u0010\u000fR \u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00060\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00148\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0010\u0010\u0015¨\u0006\u0017"}, d2 = {"Landroidx/compose/animation/core/b0;", "", "", "arcModes", "", "timePoints", "", "y", "<init>", "([I[F[[F)V", "", "time", "v", "", "a", "(F[F)V", "b", "Landroidx/compose/animation/core/b0$a;", "[[Landroidx/compose/animation/core/b0$a;", "arcs", "", "Z", "isExtrapolate", "animation-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nArcSpline.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ArcSpline.kt\nandroidx/compose/animation/core/ArcSpline\n+ 2 ArcSpline.kt\nandroidx/compose/animation/core/ArcSpline$Arc\n+ 3 MathHelpers.kt\nandroidx/compose/ui/util/MathHelpersKt\n*L\n1#1,397:1\n222#2:398\n225#2:399\n273#2:400\n277#2:401\n273#2:402\n277#2:403\n222#2:414\n225#2:415\n65#3,10:404\n*S KotlinDebug\n*F\n+ 1 ArcSpline.kt\nandroidx/compose/animation/core/ArcSpline\n*L\n115#1:398\n116#1:399\n119#1:400\n120#1:401\n145#1:402\n146#1:403\n174#1:414\n175#1:415\n162#1:404,10\n*E\n"})
public final class b0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f6409c = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final a[][] f6410a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f6411b = true;

    /* JADX INFO: compiled from: ArcSpline.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\r\n\u0002\u0010\u0002\n\u0002\b\u0014\n\u0002\u0010\u0014\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001BA\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\u0004\u0012\u0006\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\u000e\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u0004H\u0082\b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0011\u0010\u000fJ\u0015\u0010\u0013\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u0004¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0004H\u0086\b¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0004H\u0086\b¢\u0006\u0004\b\u0017\u0010\u0016J\r\u0010\u0018\u001a\u00020\u0004¢\u0006\u0004\b\u0018\u0010\u0016J\r\u0010\u0019\u001a\u00020\u0004¢\u0006\u0004\b\u0019\u0010\u0016J\u0015\u0010\u001a\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u0004¢\u0006\u0004\b\u001a\u0010\u000fJ\u0015\u0010\u001b\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u0004¢\u0006\u0004\b\u001b\u0010\u000fJ/\u0010\u001c\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010\u0016R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\u001f\u001a\u0004\b\"\u0010\u0016R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001fR\u0014\u0010\b\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u001fR\u0014\u0010\t\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u001fR\u0014\u0010\n\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001fR\u0016\u0010#\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u001fR\u0016\u0010$\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u001fR\u0016\u0010&\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010\u001fR\u0014\u0010*\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010+\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001fR\u0014\u0010,\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001fR\u0014\u0010-\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010\u001fR\u0014\u0010.\u001a\u00020\u00048\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b\"\u0010\u001fR\u0014\u0010/\u001a\u00020\u00048\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u001fR\u0014\u00102\u001a\u0002008\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b\u0013\u00101R\u0014\u00104\u001a\u00020\u00048\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b3\u0010\u001fR\u0014\u00106\u001a\u00020\u00048\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b5\u0010\u001fR\u0015\u00107\u001a\u00020\u00048À\u0002X\u0080\u0004¢\u0006\u0006\u001a\u0004\b%\u0010\u0016R\u0015\u00108\u001a\u00020\u00048À\u0002X\u0080\u0004¢\u0006\u0006\u001a\u0004\b(\u0010\u0016¨\u00069"}, d2 = {"Landroidx/compose/animation/core/b0$a;", "", "", "mode", "", "time1", "time2", "x1", "y1", "x2", "y2", "<init>", "(IFFFFFF)V", "time", "d", "(F)F", "v", "o", "", "p", "(F)V", "g", "()F", "h", "e", "f", "k", "l", "c", "(FFFF)V", "a", "F", "m", "b", "n", "arcDistance", "tmpSinAngle", "i", "tmpCosAngle", "", "j", "[F", "lut", "oneOverDeltaTime", "arcVelocity", "vertical", "ellipseA", "ellipseB", "", "Z", "isLinear", "q", "ellipseCenterX", "r", "ellipseCenterY", "linearDX", "linearDY", "animation-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @androidx.compose.runtime.internal.y0(parameters = 0)
    @SourceDebugExtension({"SMAP\nArcSpline.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ArcSpline.kt\nandroidx/compose/animation/core/ArcSpline$Arc\n+ 2 ArcSpline.kt\nandroidx/compose/animation/core/ArcSplineKt\n+ 3 ArcSpline.jvmAndAndroid.kt\nandroidx/compose/animation/core/ArcSpline_jvmAndAndroidKt\n*L\n1#1,397:1\n268#1,2:398\n393#2:400\n21#3:401\n*S KotlinDebug\n*F\n+ 1 ArcSpline.kt\nandroidx/compose/animation/core/ArcSpline$Arc\n*L\n262#1:398,2\n334#1:400\n353#1:401\n*E\n"})
    public static final class a {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public static final int f6412s = 8;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final float f6413a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final float f6414b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final float f6415c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final float f6416d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final float f6417e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final float f6418f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private float f6419g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private float f6420h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private float f6421i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        @qd.l
        private final float[] f6422j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private final float f6423k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private final float f6424l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private final float f6425m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        @JvmField
        public final float f6426n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        @JvmField
        public final float f6427o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        @JvmField
        public final boolean f6428p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        @JvmField
        public final float f6429q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        @JvmField
        public final float f6430r;

        public a(int i10, float f10, float f11, float f12, float f13, float f14, float f15) {
            this.f6413a = f10;
            this.f6414b = f11;
            this.f6415c = f12;
            this.f6416d = f13;
            this.f6417e = f14;
            this.f6418f = f15;
            float f16 = f14 - f12;
            float f17 = f15 - f13;
            boolean z10 = true;
            boolean z11 = i10 == 1 || (i10 == 4 ? f17 > 0.0f : !(i10 != 5 || f17 >= 0.0f));
            float f18 = z11 ? -1.0f : 1.0f;
            this.f6425m = f18;
            float f19 = 1 / (f11 - f10);
            this.f6423k = f19;
            this.f6422j = new float[101];
            boolean z12 = i10 == 3;
            if (z12 || Math.abs(f16) < 0.001f || Math.abs(f17) < 0.001f) {
                float fHypot = (float) Math.hypot(f17, f16);
                this.f6419g = fHypot;
                this.f6424l = fHypot * f19;
                this.f6429q = f16 * f19;
                this.f6430r = f17 * f19;
                this.f6426n = Float.NaN;
                this.f6427o = Float.NaN;
            } else {
                this.f6426n = f16 * f18;
                this.f6427o = f17 * (-f18);
                this.f6429q = z11 ? f14 : f12;
                this.f6430r = z11 ? f13 : f15;
                c(f12, f13, f14, f15);
                this.f6424l = this.f6419g * f19;
                z10 = z12;
            }
            this.f6428p = z10;
        }

        private final float d(float f10) {
            return o((this.f6425m == -1.0f ? this.f6414b - f10 : f10 - this.f6413a) * this.f6423k) * 1.5707964f;
        }

        private final float o(float f10) {
            if (f10 <= 0.0f) {
                return 0.0f;
            }
            if (f10 >= 1.0f) {
                return 1.0f;
            }
            float f11 = f10 * 100;
            int i10 = (int) f11;
            float f12 = f11 - i10;
            float[] fArr = this.f6422j;
            float f13 = fArr[i10];
            return androidx.appcompat.graphics.drawable.d.a(fArr[i10 + 1], f13, f12, f13);
        }

        public final void c(float f10, float f11, float f12, float f13) {
            float f14;
            float f15;
            float fHypot;
            float f16 = f12 - f10;
            float f17 = f11 - f13;
            float[] fArr = c0.f6503o;
            int length = fArr.length - 1;
            float f18 = length;
            float[] fArr2 = this.f6422j;
            if (1 <= length) {
                float f19 = f17;
                int i10 = 1;
                fHypot = 0.0f;
                float f20 = 0.0f;
                while (true) {
                    f15 = 0.0f;
                    double d10 = (float) (((((double) i10) * 90.0d) / ((double) length)) * 0.017453292519943295d);
                    float fSin = ((float) Math.sin(d10)) * f16;
                    float fCos = ((float) Math.cos(d10)) * f17;
                    f14 = f18;
                    fHypot += (float) Math.hypot(fSin - f20, fCos - f19);
                    fArr[i10] = fHypot;
                    if (i10 == length) {
                        break;
                    }
                    i10++;
                    f19 = fCos;
                    f18 = f14;
                    f20 = fSin;
                }
            } else {
                f14 = f18;
                f15 = 0.0f;
                fHypot = 0.0f;
            }
            this.f6419g = fHypot;
            if (1 <= length) {
                int i11 = 1;
                while (true) {
                    fArr[i11] = fArr[i11] / fHypot;
                    if (i11 == length) {
                        break;
                    } else {
                        i11++;
                    }
                }
            }
            int length2 = fArr2.length;
            for (int i12 = 0; i12 < length2; i12++) {
                float f21 = i12 / 100.0f;
                int I = ArraysKt.I(fArr, f21, 0, 0, 6, null);
                if (I >= 0) {
                    fArr2[i12] = I / f14;
                } else if (I == -1) {
                    fArr2[i12] = f15;
                } else {
                    int i13 = -I;
                    int i14 = i13 - 2;
                    float f22 = i14;
                    float f23 = fArr[i14];
                    fArr2[i12] = (((f21 - f23) / (fArr[i13 - 1] - f23)) + f22) / f14;
                }
            }
        }

        public final float e() {
            float f10 = this.f6426n * this.f6421i;
            return f10 * this.f6425m * (this.f6424l / ((float) Math.hypot(f10, (-this.f6427o) * this.f6420h)));
        }

        public final float f() {
            float f10 = this.f6426n * this.f6421i;
            float f11 = (-this.f6427o) * this.f6420h;
            return f11 * this.f6425m * (this.f6424l / ((float) Math.hypot(f10, f11)));
        }

        public final float g() {
            return (this.f6426n * this.f6420h) + this.f6429q;
        }

        public final float h() {
            return (this.f6427o * this.f6421i) + this.f6430r;
        }

        public final float i() {
            return this.f6429q;
        }

        public final float j() {
            return this.f6430r;
        }

        public final float k(float f10) {
            float f11 = (f10 - this.f6413a) * this.f6423k;
            float f12 = this.f6415c;
            return androidx.appcompat.graphics.drawable.d.a(this.f6417e, f12, f11, f12);
        }

        public final float l(float f10) {
            float f11 = (f10 - this.f6413a) * this.f6423k;
            float f12 = this.f6416d;
            return androidx.appcompat.graphics.drawable.d.a(this.f6418f, f12, f11, f12);
        }

        public final float m() {
            return this.f6413a;
        }

        public final float n() {
            return this.f6414b;
        }

        public final void p(float f10) {
            double dO = o((this.f6425m == -1.0f ? this.f6414b - f10 : f10 - this.f6413a) * this.f6423k) * 1.5707964f;
            this.f6420h = (float) Math.sin(dO);
            this.f6421i = (float) Math.cos(dO);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0028 A[PHI: r10
      0x0028: PHI (r10v1 int) = (r10v0 int), (r10v3 int), (r10v4 int) binds: [B:5:0x0018, B:10:0x0021, B:12:0x0024] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public b0(@qd.l int[] iArr, @qd.l float[] fArr, @qd.l float[][] fArr2) {
        int i10;
        int i11 = 1;
        int length = fArr.length - 1;
        a[][] aVarArr = new a[length][];
        int i12 = 1;
        int i13 = 1;
        int i14 = 0;
        while (i14 < length) {
            int i15 = iArr[i14];
            int i16 = 3;
            if (i15 == 0) {
                i10 = i16;
            } else if (i15 == i11) {
                i12 = i11;
                i10 = i12;
            } else {
                if (i15 != 2) {
                    if (i15 != 3) {
                        i16 = 4;
                        if (i15 != 4) {
                            i16 = 5;
                            if (i15 != 5) {
                                i10 = i13;
                            }
                        }
                    } else {
                        if (i12 == i11) {
                        }
                        i10 = i12;
                    }
                }
                i12 = 2;
                i10 = i12;
            }
            float[] fArr3 = fArr2[i14];
            int i17 = i14 + 1;
            float[] fArr4 = fArr2[i17];
            float f10 = fArr[i14];
            float f11 = fArr[i17];
            int length2 = (fArr3.length % 2) + (fArr3.length / 2);
            a[] aVarArr2 = new a[length2];
            int i18 = 0;
            while (i18 < length2) {
                int i19 = i18 * 2;
                int i20 = i18;
                int i21 = i19 + 1;
                aVarArr2[i20] = new a(i10, f10, f11, fArr3[i19], fArr3[i21], fArr4[i19], fArr4[i21]);
                i18 = i20 + 1;
            }
            aVarArr[i14] = aVarArr2;
            i14 = i17;
            i13 = i10;
            i11 = 1;
        }
        this.f6410a = aVarArr;
    }

    public final void a(float f10, @qd.l float[] fArr) {
        a[][] aVarArr = this.f6410a;
        int length = aVarArr.length - 1;
        int i10 = 0;
        float fM = aVarArr[0][0].m();
        float fN = aVarArr[length][0].n();
        int length2 = fArr.length;
        if (!this.f6411b) {
            f10 = Math.min(Math.max(f10, fM), fN);
        } else if (f10 < fM || f10 > fN) {
            if (f10 > fN) {
                fM = fN;
            } else {
                length = 0;
            }
            float f11 = f10 - fM;
            int i11 = 0;
            while (i10 < length2 - 1) {
                a aVar = aVarArr[length][i11];
                if (aVar.f6428p) {
                    fArr[i10] = (aVar.f6429q * f11) + aVar.k(fM);
                    fArr[i10 + 1] = (aVar.f6430r * f11) + aVar.l(fM);
                } else {
                    aVar.p(fM);
                    fArr[i10] = (aVar.e() * f11) + (aVar.f6420h * aVar.f6426n) + aVar.f6429q;
                    fArr[i10 + 1] = (aVar.f() * f11) + (aVar.f6421i * aVar.f6427o) + aVar.f6430r;
                }
                i10 += 2;
                i11++;
            }
            return;
        }
        boolean z10 = false;
        for (a[] aVarArr2 : aVarArr) {
            int i12 = 0;
            int i13 = 0;
            while (i12 < length2 - 1) {
                a aVar2 = aVarArr2[i13];
                if (f10 <= aVar2.n()) {
                    if (aVar2.f6428p) {
                        fArr[i12] = aVar2.k(f10);
                        fArr[i12 + 1] = aVar2.l(f10);
                    } else {
                        aVar2.p(f10);
                        fArr[i12] = (aVar2.f6420h * aVar2.f6426n) + aVar2.f6429q;
                        fArr[i12 + 1] = (aVar2.f6421i * aVar2.f6427o) + aVar2.f6430r;
                    }
                    z10 = true;
                }
                i12 += 2;
                i13++;
            }
            if (z10) {
                return;
            }
        }
    }

    public final void b(float f10, @qd.l float[] fArr) {
        a[][] aVarArr = this.f6410a;
        float fM = aVarArr[0][0].m();
        float fN = aVarArr[aVarArr.length - 1][0].n();
        if (f10 < fM) {
            f10 = fM;
        }
        if (f10 <= fN) {
            fN = f10;
        }
        int length = fArr.length;
        boolean z10 = false;
        for (a[] aVarArr2 : aVarArr) {
            int i10 = 0;
            int i11 = 0;
            while (i10 < length - 1) {
                a aVar = aVarArr2[i11];
                if (fN <= aVar.n()) {
                    if (aVar.f6428p) {
                        fArr[i10] = aVar.f6429q;
                        fArr[i10 + 1] = aVar.f6430r;
                    } else {
                        aVar.p(fN);
                        fArr[i10] = aVar.e();
                        fArr[i10 + 1] = aVar.f();
                    }
                    z10 = true;
                }
                i10 += 2;
                i11++;
            }
            if (z10) {
                return;
            }
        }
    }
}