package androidx.compose.ui.graphics;

import androidx.compose.runtime.a9;
import kotlin.Metadata;
import kotlin.ULong;
import kotlin.UnsignedKt;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Color.kt */
/* JADX INFO: loaded from: classes2.dex */
@androidx.compose.runtime.z2
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0087@\u0018\u0000 02\u00020\u0001:\u0001\"B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nH\u0087\n¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\nH\u0087\n¢\u0006\u0004\b\r\u0010\fJ\u0010\u0010\u000e\u001a\u00020\nH\u0087\n¢\u0006\u0004\b\u000e\u0010\fJ\u0010\u0010\u000f\u001a\u00020\nH\u0087\n¢\u0006\u0004\b\u000f\u0010\fJ\u0010\u0010\u0010\u001a\u00020\u0006H\u0087\n¢\u0006\u0004\b\u0010\u0010\u0011J7\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0012\u001a\u00020\n2\b\b\u0002\u0010\u0013\u001a\u00020\n2\b\b\u0002\u0010\u0014\u001a\u00020\n2\b\b\u0002\u0010\u0015\u001a\u00020\nH\u0007¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001c\u001a\u00020\u001bHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010 \u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b \u0010!R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b#\u0010$R\u001a\u0010\u0007\u001a\u00020\u00068FX\u0087\u0004¢\u0006\f\u0012\u0004\b&\u0010'\u001a\u0004\b%\u0010\u0011R\u001a\u0010\u0013\u001a\u00020\n8FX\u0087\u0004¢\u0006\f\u0012\u0004\b)\u0010'\u001a\u0004\b(\u0010\fR\u001a\u0010\u0014\u001a\u00020\n8FX\u0087\u0004¢\u0006\f\u0012\u0004\b+\u0010'\u001a\u0004\b*\u0010\fR\u001a\u0010\u0015\u001a\u00020\n8FX\u0087\u0004¢\u0006\f\u0012\u0004\b-\u0010'\u001a\u0004\b,\u0010\fR\u001a\u0010\u0012\u001a\u00020\n8FX\u0087\u0004¢\u0006\f\u0012\u0004\b/\u0010'\u001a\u0004\b.\u0010\f\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u00061"}, d2 = {"Landroidx/compose/ui/graphics/h2;", "", "Lkotlin/ULong;", "value", "t", "(J)J", "Landroidx/compose/ui/graphics/colorspace/c;", "colorSpace", "u", "(JLandroidx/compose/ui/graphics/colorspace/c;)J", "", "o", "(J)F", "p", "q", "r", "s", "(J)Landroidx/compose/ui/graphics/colorspace/c;", "alpha", "red", "green", "blue", "v", "(JFFFF)J", "", "L", "(J)Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "()J", "E", "D", "()V", "I", "H", "G", "F", "C", "B", "A", "z", "b", "ui-graphics"}, k = 1, mv = {2, 1, 0}, xi = 48)
@JvmInline
@SourceDebugExtension({"SMAP\nColor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Color.kt\nandroidx/compose/ui/graphics/Color\n+ 2 ColorSpaces.kt\nandroidx/compose/ui/graphics/colorspace/ColorSpaces\n+ 3 Float16.kt\nandroidx/compose/ui/graphics/Float16Kt\n+ 4 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,659:1\n360#2:660\n578#3,12:661\n590#3,17:674\n578#3,12:691\n590#3,17:704\n578#3,12:721\n590#3,17:734\n23#4:673\n23#4:703\n23#4:733\n*S KotlinDebug\n*F\n+ 1 Color.kt\nandroidx/compose/ui/graphics/Color\n*L\n123#1:660\n156#1:661,12\n156#1:674,17\n177#1:691,12\n177#1:704,17\n198#1:721,12\n198#1:734,17\n156#1:673\n177#1:703\n198#1:733\n*E\n"})
public final class h2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    public static final a f32494b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final long f32495c = j2.d(4278190080L);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final long f32496d = j2.d(4282664004L);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final long f32497e = j2.d(4287137928L);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final long f32498f = j2.d(4291611852L);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final long f32499g = j2.d(4294967295L);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final long f32500h = j2.d(4294901760L);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final long f32501i = j2.d(4278255360L);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final long f32502j = j2.d(4278190335L);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final long f32503k = j2.d(4294967040L);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final long f32504l = j2.d(4278255615L);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final long f32505m = j2.d(4294902015L);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final long f32506n = j2.b(0);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final long f32507o = j2.a(0.0f, 0.0f, 0.0f, 0.0f, androidx.compose.ui.graphics.colorspace.k.f32281a.N());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f32508a;

    /* JADX INFO: compiled from: Color.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b)\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJ/\u0010\r\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\u000bJ9\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u00062\b\b\u0002\u0010\u0011\u001a\u00020\u00062\b\b\u0002\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0015\u0010\u0016J9\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00062\b\b\u0002\u0010\u0011\u001a\u00020\u00062\b\b\u0002\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0018\u0010\u0016R \u0010\u0019\u001a\u00020\u00148\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u0012\u0004\b\u001d\u0010\u0003\u001a\u0004\b\u001b\u0010\u001cR \u0010\u001e\u001a\u00020\u00148\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001e\u0010\u001a\u0012\u0004\b\u0007\u0010\u0003\u001a\u0004\b\u001f\u0010\u001cR \u0010 \u001a\u00020\u00148\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b \u0010\u001a\u0012\u0004\b\"\u0010\u0003\u001a\u0004\b!\u0010\u001cR \u0010#\u001a\u00020\u00148\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b#\u0010\u001a\u0012\u0004\b\u0005\u0010\u0003\u001a\u0004\b$\u0010\u001cR \u0010%\u001a\u00020\u00148\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b%\u0010\u001a\u0012\u0004\b'\u0010\u0003\u001a\u0004\b&\u0010\u001cR \u0010(\u001a\u00020\u00148\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b(\u0010\u001a\u0012\u0004\b*\u0010\u0003\u001a\u0004\b)\u0010\u001cR \u0010+\u001a\u00020\u00148\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b+\u0010\u001a\u0012\u0004\b\f\u0010\u0003\u001a\u0004\b,\u0010\u001cR \u0010-\u001a\u00020\u00148\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b-\u0010\u001a\u0012\u0004\b/\u0010\u0003\u001a\u0004\b.\u0010\u001cR \u00100\u001a\u00020\u00148\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b0\u0010\u001a\u0012\u0004\b2\u0010\u0003\u001a\u0004\b1\u0010\u001cR \u00103\u001a\u00020\u00148\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b3\u0010\u001a\u0012\u0004\b5\u0010\u0003\u001a\u0004\b4\u0010\u001cR \u00106\u001a\u00020\u00148\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b6\u0010\u001a\u0012\u0004\b8\u0010\u0003\u001a\u0004\b7\u0010\u001cR \u00109\u001a\u00020\u00148\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b9\u0010\u001a\u0012\u0004\b:\u0010\u0003\u001a\u0004\b\b\u0010\u001cR \u0010;\u001a\u00020\u00148\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b;\u0010\u001a\u0012\u0004\b\t\u0010\u0003\u001a\u0004\b<\u0010\u001c¨\u0006="}, d2 = {"Landroidx/compose/ui/graphics/h2$a;", "", "<init>", "()V", "", "n", "", "h", "s", "v", "F", "(IFFF)F", "l", "C", "hue", "saturation", "value", "alpha", "Landroidx/compose/ui/graphics/colorspace/j0;", "colorSpace", "Landroidx/compose/ui/graphics/h2;", "D", "(FFFFLandroidx/compose/ui/graphics/colorspace/j0;)J", "lightness", "A", "Black", "J", "a", "()J", "b", "DarkGray", "g", "Gray", "i", "j", "LightGray", "m", "White", "w", "x", "Red", "q", "r", "Green", "k", "Blue", "c", "d", "Yellow", "y", "z", "Cyan", "e", "f", "Magenta", "o", "p", "Transparent", "t", "Unspecified", "u", "ui-graphics"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nColor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Color.kt\nandroidx/compose/ui/graphics/Color$Companion\n+ 2 InlineClassHelper.kt\nandroidx/compose/ui/graphics/InlineClassHelperKt\n*L\n1#1,659:1\n34#2,4:660\n34#2,4:664\n*S KotlinDebug\n*F\n+ 1 Color.kt\nandroidx/compose/ui/graphics/Color$Companion\n*L\n310#1:660,4\n343#1:664,4\n*E\n"})
    public static final class a {
        private a() {
        }

        public static /* synthetic */ long B(a aVar, float f10, float f11, float f12, float f13, androidx.compose.ui.graphics.colorspace.j0 j0Var, int i10, Object obj) {
            if ((i10 & 8) != 0) {
                f13 = 1.0f;
            }
            float f14 = f13;
            if ((i10 & 16) != 0) {
                j0Var = androidx.compose.ui.graphics.colorspace.k.f32281a.K();
            }
            return aVar.A(f10, f11, f12, f14, j0Var);
        }

        private final float C(int i10, float f10, float f11, float f12) {
            float f13 = ((f10 / 30.0f) + i10) % 12.0f;
            return f12 - (Math.max(-1.0f, Math.min(f13 - 3, Math.min(9 - f13, 1.0f))) * (Math.min(f12, 1.0f - f12) * f11));
        }

        public static /* synthetic */ long E(a aVar, float f10, float f11, float f12, float f13, androidx.compose.ui.graphics.colorspace.j0 j0Var, int i10, Object obj) {
            if ((i10 & 8) != 0) {
                f13 = 1.0f;
            }
            float f14 = f13;
            if ((i10 & 16) != 0) {
                j0Var = androidx.compose.ui.graphics.colorspace.k.f32281a.K();
            }
            return aVar.D(f10, f11, f12, f14, j0Var);
        }

        private final float F(int i10, float f10, float f11, float f12) {
            float f13 = ((f10 / 60.0f) + i10) % 6.0f;
            return f12 - (Math.max(0.0f, Math.min(f13, Math.min(4 - f13, 1.0f))) * (f11 * f12));
        }

        @a9
        public static /* synthetic */ void b() {
        }

        @a9
        public static /* synthetic */ void d() {
        }

        @a9
        public static /* synthetic */ void f() {
        }

        @a9
        public static /* synthetic */ void h() {
        }

        @a9
        public static /* synthetic */ void j() {
        }

        @a9
        public static /* synthetic */ void l() {
        }

        @a9
        public static /* synthetic */ void n() {
        }

        @a9
        public static /* synthetic */ void p() {
        }

        @a9
        public static /* synthetic */ void r() {
        }

        @a9
        public static /* synthetic */ void t() {
        }

        @a9
        public static /* synthetic */ void v() {
        }

        @a9
        public static /* synthetic */ void x() {
        }

        @a9
        public static /* synthetic */ void z() {
        }

        public final long A(float f10, float f11, float f12, float f13, @qd.l androidx.compose.ui.graphics.colorspace.j0 j0Var) {
            if (!(0.0f <= f10 && f10 <= 360.0f && 0.0f <= f11 && f11 <= 1.0f && 0.0f <= f12 && f12 <= 1.0f)) {
                o3.b("HSL (" + f10 + ", " + f11 + ", " + f12 + ") must be in range (0..360, 0..1, 0..1)");
            }
            return j2.a(C(0, f10, f11, f12), C(8, f10, f11, f12), C(4, f10, f11, f12), f13, j0Var);
        }

        public final long D(float f10, float f11, float f12, float f13, @qd.l androidx.compose.ui.graphics.colorspace.j0 j0Var) {
            if (!(0.0f <= f10 && f10 <= 360.0f && 0.0f <= f11 && f11 <= 1.0f && 0.0f <= f12 && f12 <= 1.0f)) {
                o3.b("HSV (" + f10 + ", " + f11 + ", " + f12 + ") must be in range (0..360, 0..1, 0..1)");
            }
            return j2.a(F(5, f10, f11, f12), F(3, f10, f11, f12), F(1, f10, f11, f12), f13, j0Var);
        }

        public final long a() {
            return h2.f32495c;
        }

        public final long c() {
            return h2.f32502j;
        }

        public final long e() {
            return h2.f32504l;
        }

        public final long g() {
            return h2.f32496d;
        }

        public final long i() {
            return h2.f32497e;
        }

        public final long k() {
            return h2.f32501i;
        }

        public final long m() {
            return h2.f32498f;
        }

        public final long o() {
            return h2.f32505m;
        }

        public final long q() {
            return h2.f32500h;
        }

        public final long s() {
            return h2.f32506n;
        }

        public final long u() {
            return h2.f32507o;
        }

        public final long w() {
            return h2.f32499g;
        }

        public final long y() {
            return h2.f32503k;
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    private /* synthetic */ h2(long j10) {
        this.f32508a = j10;
    }

    public static final float A(long j10) {
        float fQ;
        float f10;
        long j11 = 63 & j10;
        ULong.h(j11);
        if (j11 == 0) {
            fQ = (float) UnsignedKt.q((j10 >>> 56) & 255);
            f10 = 255.0f;
        } else {
            fQ = (float) UnsignedKt.q((j10 >>> 6) & 1023);
            f10 = 1023.0f;
        }
        return fQ / f10;
    }

    @a9
    public static /* synthetic */ void B() {
    }

    public static final float C(long j10) {
        int i10;
        int i11;
        int i12;
        long j11 = 63 & j10;
        ULong.h(j11);
        if (j11 == 0) {
            return ((float) UnsignedKt.q((j10 >>> 32) & 255)) / 255.0f;
        }
        short s10 = (short) ((j10 >>> 16) & okhttp3.internal.ws.g.f115525t);
        int i13 = Short.MIN_VALUE & s10;
        int i14 = ((65535 & s10) >>> 10) & 31;
        int i15 = s10 & 1023;
        if (i14 != 0) {
            int i16 = i15 << 13;
            if (i14 == 31) {
                i10 = 255;
                if (i16 != 0) {
                    i16 |= 4194304;
                }
            } else {
                i10 = i14 + org.objectweb.asm.w.Y1;
            }
            int i17 = i10;
            i11 = i16;
            i12 = i17;
        } else {
            if (i15 != 0) {
                float fIntBitsToFloat = Float.intBitsToFloat(i15 + 1056964608) - e3.f32444r;
                return i13 == 0 ? fIntBitsToFloat : -fIntBitsToFloat;
            }
            i12 = 0;
            i11 = 0;
        }
        return Float.intBitsToFloat((i12 << 23) | (i13 << 16) | i11);
    }

    @a9
    public static /* synthetic */ void D() {
    }

    @qd.l
    public static final androidx.compose.ui.graphics.colorspace.c E(long j10) {
        androidx.compose.ui.graphics.colorspace.k kVar = androidx.compose.ui.graphics.colorspace.k.f32281a;
        long j11 = j10 & 63;
        ULong.h(j11);
        return kVar.z()[(int) j11];
    }

    @a9
    public static /* synthetic */ void F() {
    }

    public static final float G(long j10) {
        int i10;
        int i11;
        int i12;
        long j11 = 63 & j10;
        ULong.h(j11);
        if (j11 == 0) {
            return ((float) UnsignedKt.q((j10 >>> 40) & 255)) / 255.0f;
        }
        short s10 = (short) ((j10 >>> 32) & okhttp3.internal.ws.g.f115525t);
        int i13 = Short.MIN_VALUE & s10;
        int i14 = ((65535 & s10) >>> 10) & 31;
        int i15 = s10 & 1023;
        if (i14 != 0) {
            int i16 = i15 << 13;
            if (i14 == 31) {
                i10 = 255;
                if (i16 != 0) {
                    i16 |= 4194304;
                }
            } else {
                i10 = i14 + org.objectweb.asm.w.Y1;
            }
            int i17 = i10;
            i11 = i16;
            i12 = i17;
        } else {
            if (i15 != 0) {
                float fIntBitsToFloat = Float.intBitsToFloat(i15 + 1056964608) - e3.f32444r;
                return i13 == 0 ? fIntBitsToFloat : -fIntBitsToFloat;
            }
            i12 = 0;
            i11 = 0;
        }
        return Float.intBitsToFloat((i12 << 23) | (i13 << 16) | i11);
    }

    @a9
    public static /* synthetic */ void H() {
    }

    public static final float I(long j10) {
        int i10;
        int i11;
        int i12;
        long j11 = 63 & j10;
        ULong.h(j11);
        if (j11 == 0) {
            return ((float) UnsignedKt.q((j10 >>> 48) & 255)) / 255.0f;
        }
        short s10 = (short) ((j10 >>> 48) & okhttp3.internal.ws.g.f115525t);
        int i13 = Short.MIN_VALUE & s10;
        int i14 = ((65535 & s10) >>> 10) & 31;
        int i15 = s10 & 1023;
        if (i14 != 0) {
            int i16 = i15 << 13;
            if (i14 == 31) {
                i10 = 255;
                if (i16 != 0) {
                    i16 |= 4194304;
                }
            } else {
                i10 = i14 + org.objectweb.asm.w.Y1;
            }
            int i17 = i10;
            i11 = i16;
            i12 = i17;
        } else {
            if (i15 != 0) {
                float fIntBitsToFloat = Float.intBitsToFloat(i15 + 1056964608) - e3.f32444r;
                return i13 == 0 ? fIntBitsToFloat : -fIntBitsToFloat;
            }
            i12 = 0;
            i11 = 0;
        }
        return Float.intBitsToFloat((i12 << 23) | (i13 << 16) | i11);
    }

    public static int K(long j10) {
        return ULong.u(j10);
    }

    @qd.l
    public static String L(long j10) {
        return "Color(" + I(j10) + ", " + G(j10) + ", " + C(j10) + ", " + A(j10) + ", " + E(j10).h() + ')';
    }

    public static final /* synthetic */ long k() {
        return f32507o;
    }

    public static final /* synthetic */ h2 n(long j10) {
        return new h2(j10);
    }

    @a9
    public static final float o(long j10) {
        return I(j10);
    }

    @a9
    public static final float p(long j10) {
        return G(j10);
    }

    @a9
    public static final float q(long j10) {
        return C(j10);
    }

    @a9
    public static final float r(long j10) {
        return A(j10);
    }

    @a9
    @qd.l
    public static final androidx.compose.ui.graphics.colorspace.c s(long j10) {
        return E(j10);
    }

    public static long t(long j10) {
        return j10;
    }

    public static final long u(long j10, @qd.l androidx.compose.ui.graphics.colorspace.c cVar) {
        return androidx.compose.ui.graphics.colorspace.d.k(E(j10), cVar, 0, 2, null).f(j10);
    }

    @a9
    public static final long v(long j10, float f10, float f11, float f12, float f13) {
        return j2.a(f11, f12, f13, f10, E(j10));
    }

    public static /* synthetic */ long w(long j10, float f10, float f11, float f12, float f13, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = A(j10);
        }
        float f14 = f10;
        if ((i10 & 2) != 0) {
            f11 = I(j10);
        }
        float f15 = f11;
        if ((i10 & 4) != 0) {
            f12 = G(j10);
        }
        float f16 = f12;
        if ((i10 & 8) != 0) {
            f13 = C(j10);
        }
        return v(j10, f14, f15, f16, f13);
    }

    public static boolean x(long j10, Object obj) {
        return (obj instanceof h2) && j10 == ((h2) obj).f32508a;
    }

    public static final boolean y(long j10, long j11) {
        return ULong.o(j10, j11);
    }

    @a9
    public static /* synthetic */ void z() {
    }

    public final long J() {
        return this.f32508a;
    }

    public final /* synthetic */ long M() {
        return this.f32508a;
    }

    public boolean equals(Object obj) {
        return x(this.f32508a, obj);
    }

    public int hashCode() {
        return ULong.u(this.f32508a);
    }

    @qd.l
    public String toString() {
        return L(this.f32508a);
    }
}