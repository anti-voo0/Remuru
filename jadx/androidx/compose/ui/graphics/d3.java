package androidx.compose.ui.graphics;

import kotlin.Metadata;
import kotlin.UShort;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.ShortCompanionObject;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.CharsKt;
import kotlin.text.Regex;

/* JADX INFO: compiled from: Float16.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\n\n\u0002\b\u0003\n\u0002\u0010\u0005\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0002\b\f\b\u0081@\u0018\u0000 ?2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001&B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bB\u000f\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\t¢\u0006\u0004\b\u0010\u0010\fJ\r\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\u0006¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\u0011¢\u0006\u0004\b\u001b\u0010\u0013J\r\u0010\u001c\u001a\u00020\u0011¢\u0006\u0004\b\u001c\u0010\u0013J\u000f\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0018\u0010!\u001a\u00020\u00112\u0006\u0010 \u001a\u00020\u0000H\u0096\u0002¢\u0006\u0004\b!\u0010\"J\u0015\u0010$\u001a\u00020\u00002\u0006\u0010#\u001a\u00020\u0000¢\u0006\u0004\b$\u0010%J\r\u0010&\u001a\u00020\u0000¢\u0006\u0004\b&\u0010\fJ\r\u0010'\u001a\u00020\u0000¢\u0006\u0004\b'\u0010\fJ\r\u0010(\u001a\u00020\u0000¢\u0006\u0004\b(\u0010\fJ\r\u0010)\u001a\u00020\u0000¢\u0006\u0004\b)\u0010\fJ\r\u0010*\u001a\u00020\u0000¢\u0006\u0004\b*\u0010\fJ\r\u0010,\u001a\u00020+¢\u0006\u0004\b,\u0010-J\r\u0010.\u001a\u00020+¢\u0006\u0004\b.\u0010-J\r\u0010/\u001a\u00020+¢\u0006\u0004\b/\u0010-J\r\u00100\u001a\u00020+¢\u0006\u0004\b0\u0010-J\r\u00101\u001a\u00020\u001d¢\u0006\u0004\b1\u0010\u001fJ\u0010\u00102\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b2\u00103J\u001a\u00105\u001a\u00020+2\b\u0010 \u001a\u0004\u0018\u000104HÖ\u0003¢\u0006\u0004\b5\u00106R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b&\u00107\u001a\u0004\b8\u00109R\u0011\u0010#\u001a\u00020\u00008F¢\u0006\u0006\u001a\u0004\b:\u0010\fR\u0011\u0010<\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\b;\u0010\u0013R\u0011\u0010>\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\b=\u0010\u0013\u0088\u0001\n\u0092\u0001\u00020\t¨\u0006@"}, d2 = {"Landroidx/compose/ui/graphics/d3;", "", "", "value", "q", "(F)S", "", "p", "(D)S", "", "halfValue", "r", "(S)S", "", "G", "(S)B", "N", "", "K", "(S)I", "", "L", "(S)J", "I", "(S)F", "H", "(S)D", "F", "M", "", "O", "(S)Ljava/lang/String;", "other", "o", "(SS)I", "sign", "R", "(SS)S", "a", "E", "m", "u", "P", "", "C", "(S)Z", "B", "A", "D", "J", "hashCode", "()I", "", "equals", "(Ljava/lang/Object;)Z", "S", "w", "()S", "x", "v", "exponent", "y", "significand", "b", "ui-graphics"}, k = 1, mv = {2, 1, 0}, xi = 48)
@JvmInline
@SourceDebugExtension({"SMAP\nFloat16.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Float16.kt\nandroidx/compose/ui/graphics/Float16\n+ 2 Float16.kt\nandroidx/compose/ui/graphics/Float16Kt\n+ 3 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,642:1\n535#2,38:643\n578#2,12:681\n590#2,17:694\n522#2,4:711\n23#3:693\n*S KotlinDebug\n*F\n+ 1 Float16.kt\nandroidx/compose/ui/graphics/Float16\n*L\n95#1:643,38\n138#1:681,12\n138#1:694,17\n198#1:711,4\n138#1:693\n*E\n"})
public final class d3 implements Comparable<d3> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    public static final a f32373b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f32374c = 16;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final short f32375d = 5120;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f32376e = 15;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f32377f = -14;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final short f32378g = -1025;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final short f32379h = 31743;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final short f32380i = 1024;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final short f32381j = 1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final short f32382k = 32256;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final short f32383l = -1024;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final short f32384m = Short.MIN_VALUE;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final short f32385n = 31744;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final short f32386o = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final short f32387a;

    /* JADX INFO: compiled from: Float16.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u0017\u0010\u000b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\bR\u0017\u0010\r\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\u000e\u0010\bR\u0017\u0010\u000f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0006\u001a\u0004\b\u0010\u0010\bR\u0017\u0010\u0011\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0006\u001a\u0004\b\u0012\u0010\bR\u0017\u0010\u0013\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0006\u001a\u0004\b\u0014\u0010\bR\u0017\u0010\u0015\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0006\u001a\u0004\b\u0016\u0010\bR\u0017\u0010\u0017\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0006\u001a\u0004\b\u0018\u0010\bR\u0017\u0010\u0019\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0006\u001a\u0004\b\u001a\u0010\bR\u0014\u0010\u001c\u001a\u00020\u001b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001e\u001a\u00020\u001b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001e\u0010\u001dR\u0014\u0010\u001f\u001a\u00020\u001b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001f\u0010\u001d¨\u0006 "}, d2 = {"Landroidx/compose/ui/graphics/d3$a;", "", "<init>", "()V", "Landroidx/compose/ui/graphics/d3;", "Epsilon", "S", "a", "()S", "LowestValue", "b", "MaxValue", "c", "MinNormal", "d", "MinValue", "e", "NaN", "f", "NegativeInfinity", "g", "NegativeZero", "h", "PositiveInfinity", "i", "PositiveZero", "j", "", "Size", "I", "MaxExponent", "MinExponent", "ui-graphics"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public final short a() {
            return d3.f32375d;
        }

        public final short b() {
            return d3.f32378g;
        }

        public final short c() {
            return d3.f32379h;
        }

        public final short d() {
            return d3.f32380i;
        }

        public final short e() {
            return d3.f32381j;
        }

        public final short f() {
            return d3.f32382k;
        }

        public final short g() {
            return d3.f32383l;
        }

        public final short h() {
            return d3.f32384m;
        }

        public final short i() {
            return d3.f32385n;
        }

        public final short j() {
            return d3.f32386o;
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    private /* synthetic */ d3(short s10) {
        this.f32387a = s10;
    }

    public static final boolean A(short s10) {
        return (s10 & ShortCompanionObject.f108344c) != 31744;
    }

    public static final boolean B(short s10) {
        return (s10 & ShortCompanionObject.f108344c) == 31744;
    }

    public static final boolean C(short s10) {
        return (s10 & ShortCompanionObject.f108344c) > 31744;
    }

    public static final boolean D(short s10) {
        int i10 = s10 & 31744;
        return (i10 != 0) & (i10 != 31744);
    }

    public static final short E(short s10) {
        int i10 = s10 & UShort.f107783d;
        int i11 = s10 & ShortCompanionObject.f108344c;
        if (i11 < 15360) {
            i10 = (s10 & ShortCompanionObject.f108343b) | ((i11 < 14336 ? 0 : 65535) & 15360);
        } else if (i11 < 25600) {
            int i12 = i11 >> 10;
            i10 = (i10 + (1 << (24 - i12))) & (~((1 << (25 - i12)) - 1));
        }
        return (short) i10;
    }

    public static final int F(short s10) {
        if (C(s10)) {
            return 32256;
        }
        return s10 & UShort.f107783d;
    }

    public static final byte G(short s10) {
        return (byte) I(s10);
    }

    public static final double H(short s10) {
        return I(s10);
    }

    public static final float I(short s10) {
        int i10;
        int i11;
        int i12;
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

    @qd.l
    public static final String J(short s10) {
        StringBuilder sb2 = new StringBuilder();
        int i10 = 65535 & s10;
        int i11 = i10 >>> 15;
        int i12 = (i10 >>> 10) & 31;
        int i13 = s10 & 1023;
        if (i12 != 31) {
            if (i11 == 1) {
                sb2.append(org.objectweb.asm.signature.b.f117578c);
            }
            if (i12 != 0) {
                sb2.append("0x1.");
                CharsKt.a(16);
                String string = Integer.toString(i13, 16);
                Intrinsics.o(string, "toString(...)");
                sb2.append(new Regex("0{2,}$").r(string, ""));
                sb2.append('p');
                sb2.append(String.valueOf(i12 - 15));
            } else if (i13 == 0) {
                sb2.append("0x0.0p0");
            } else {
                sb2.append("0x0.");
                CharsKt.a(16);
                String string2 = Integer.toString(i13, 16);
                Intrinsics.o(string2, "toString(...)");
                sb2.append(new Regex("0{2,}$").r(string2, ""));
                sb2.append("p-14");
            }
        } else if (i13 == 0) {
            if (i11 != 0) {
                sb2.append(org.objectweb.asm.signature.b.f117578c);
            }
            sb2.append("Infinity");
        } else {
            sb2.append("NaN");
        }
        return sb2.toString();
    }

    public static final int K(short s10) {
        return (int) I(s10);
    }

    public static final long L(short s10) {
        return (long) I(s10);
    }

    public static final int M(short s10) {
        return s10 & UShort.f107783d;
    }

    public static final short N(short s10) {
        return (short) I(s10);
    }

    @qd.l
    public static String O(short s10) {
        return String.valueOf(I(s10));
    }

    public static final short P(short s10) {
        int i10 = 65535 & s10;
        int i11 = s10 & ShortCompanionObject.f108344c;
        if (i11 < 15360) {
            i10 = Short.MIN_VALUE & s10;
        } else if (i11 < 25600) {
            i10 &= ~((1 << (25 - (i11 >> 10))) - 1);
        }
        return (short) i10;
    }

    public static final short R(short s10, short s11) {
        return (short) ((s10 & ShortCompanionObject.f108344c) | (s11 & ShortCompanionObject.f108343b));
    }

    public static final short a(short s10) {
        return (short) (s10 & ShortCompanionObject.f108344c);
    }

    public static final /* synthetic */ d3 l(short s10) {
        return new d3(s10);
    }

    public static final short m(short s10) {
        int i10 = 65535 & s10;
        int i11 = s10 & ShortCompanionObject.f108344c;
        if (i11 < 15360) {
            i10 = ((-((~(i10 >> 15)) & (i11 == 0 ? 0 : 1))) & 15360) | (s10 & ShortCompanionObject.f108343b);
        } else if (i11 < 25600) {
            int i12 = (1 << (25 - (i11 >> 10))) - 1;
            i10 = (i10 + (((i10 >> 15) - 1) & i12)) & (~i12);
        }
        return (short) i10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static int o(short s10, short s11) {
        if (C(s10)) {
            return !C(s11) ? 1 : 0;
        }
        if (C(s11)) {
            return -1;
        }
        return Intrinsics.t((s10 & ShortCompanionObject.f108343b) != 0 ? 32768 - (s10 & UShort.f107783d) : s10 & UShort.f107783d, (s11 & ShortCompanionObject.f108343b) != 0 ? 32768 - (s11 & UShort.f107783d) : s11 & UShort.f107783d);
    }

    public static short p(double d10) {
        return q((float) d10);
    }

    public static short q(float f10) {
        int i10;
        int iFloatToRawIntBits = Float.floatToRawIntBits(f10);
        int i11 = iFloatToRawIntBits >>> 31;
        int i12 = (iFloatToRawIntBits >>> 23) & 255;
        int i13 = 8388607 & iFloatToRawIntBits;
        int i14 = 31;
        int i15 = 0;
        if (i12 != 255) {
            int i16 = i12 - 112;
            if (i16 >= 31) {
                i14 = 49;
            } else if (i16 > 0) {
                i15 = i13 >> 13;
                if ((iFloatToRawIntBits & 4096) != 0) {
                    i10 = (((i16 << 10) | i15) + 1) | (i11 << 15);
                    return (short) i10;
                }
                i14 = i16;
            } else if (i16 >= -10) {
                int i17 = (8388608 | i13) >> (1 - i16);
                if ((i17 & 4096) != 0) {
                    i17 += 8192;
                }
                i14 = 0;
                i15 = i17 >> 13;
            } else {
                i14 = 0;
            }
        } else if (i13 != 0) {
            i15 = 512;
        }
        i10 = (i11 << 15) | (i14 << 10) | i15;
        return (short) i10;
    }

    public static short r(short s10) {
        return s10;
    }

    public static boolean s(short s10, Object obj) {
        return (obj instanceof d3) && s10 == ((d3) obj).f32387a;
    }

    public static final boolean t(short s10, short s11) {
        return s10 == s11;
    }

    public static final short u(short s10) {
        int i10 = s10 & UShort.f107783d;
        int i11 = s10 & ShortCompanionObject.f108344c;
        if (i11 < 15360) {
            i10 = (s10 & ShortCompanionObject.f108343b) | ((i10 <= 32768 ? 0 : 65535) & 15360);
        } else if (i11 < 25600) {
            int i12 = (1 << (25 - (i11 >> 10))) - 1;
            i10 = (i10 + ((-(i10 >> 15)) & i12)) & (~i12);
        }
        return (short) i10;
    }

    public static final int v(short s10) {
        return ((s10 >>> 10) & 31) - 15;
    }

    public static final short x(short s10) {
        int i10 = s10 & ShortCompanionObject.f108344c;
        if (!((i10 > 31744) | (i10 == 0))) {
            i10 = (s10 & ShortCompanionObject.f108343b) | 15360;
        }
        return (short) i10;
    }

    public static final int y(short s10) {
        return s10 & 1023;
    }

    public static int z(short s10) {
        return Short.hashCode(s10);
    }

    public final /* synthetic */ short Q() {
        return this.f32387a;
    }

    @Override // java.lang.Comparable
    public int compareTo(d3 d3Var) {
        return o(this.f32387a, d3Var.f32387a);
    }

    public boolean equals(Object obj) {
        return s(this.f32387a, obj);
    }

    public int hashCode() {
        return Short.hashCode(this.f32387a);
    }

    public int n(short s10) {
        return o(this.f32387a, s10);
    }

    @qd.l
    public String toString() {
        return O(this.f32387a);
    }

    public final short w() {
        return this.f32387a;
    }
}