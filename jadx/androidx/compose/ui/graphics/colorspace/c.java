package androidx.compose.ui.graphics.colorspace;

import androidx.annotation.e1;
import androidx.compose.runtime.internal.y0;
import androidx.compose.ui.graphics.j2;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ColorSpace.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\u0014\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0012\b'\u0018\u0000 72\u00020\u0001:\u0001$B!\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tB\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\nJ\u0019\u0010\r\u001a\u00020\f2\b\b\u0001\u0010\u000b\u001a\u00020\u0006H&¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u000f\u001a\u00020\f2\b\b\u0001\u0010\u000b\u001a\u00020\u0006H&¢\u0006\u0004\b\u000f\u0010\u000eJ'\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\fH\u0007¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0017\u001a\u00020\u00132\b\b\u0001\u0010\u0016\u001a\u00020\u0013H'¢\u0006\u0004\b\u0017\u0010\u0018J'\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0019\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\fH\u0010¢\u0006\u0004\b\u001d\u0010\u001eJ'\u0010\u001f\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\fH\u0010¢\u0006\u0004\b\u001f\u0010 J7\u0010'\u001a\u00020&2\u0006\u0010!\u001a\u00020\f2\u0006\u0010\"\u001a\u00020\f2\u0006\u0010#\u001a\u00020\f2\u0006\u0010$\u001a\u00020\f2\u0006\u0010%\u001a\u00020\u0000H\u0010¢\u0006\u0004\b'\u0010(J'\u0010$\u001a\u00020\u00132\u0006\u0010!\u001a\u00020\f2\u0006\u0010\"\u001a\u00020\f2\u0006\u0010#\u001a\u00020\fH\u0007¢\u0006\u0004\b$\u0010\u0015J\u0019\u0010\u0012\u001a\u00020\u00132\b\b\u0001\u0010\u0016\u001a\u00020\u0013H'¢\u0006\u0004\b\u0012\u0010\u0018J\u000f\u0010)\u001a\u00020\u0002H\u0016¢\u0006\u0004\b)\u0010*J\u001a\u0010-\u001a\u00020,2\b\u0010+\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\u0006H\u0016¢\u0006\u0004\b/\u00100R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b$\u00101\u001a\u0004\b2\u0010*R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0012\u00103\u001a\u0004\b\u0011\u00104R\u001a\u0010\u0007\u001a\u00020\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00100R\u0011\u00108\u001a\u00020\u00068G¢\u0006\u0006\u001a\u0004\b5\u00100R\u0014\u0010;\u001a\u00020,8&X¦\u0004¢\u0006\u0006\u001a\u0004\b9\u0010:R\u0014\u0010=\u001a\u00020,8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b<\u0010:¨\u0006>"}, d2 = {"Landroidx/compose/ui/graphics/colorspace/c;", "", "", "name", "Landroidx/compose/ui/graphics/colorspace/b;", "model", "", "id", "<init>", "(Ljava/lang/String;JILkotlin/jvm/internal/DefaultConstructorMarker;)V", "(Ljava/lang/String;JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "component", "", "f", "(I)F", "e", "r", "g", "b", "", "l", "(FFF)[F", "v", "m", "([F)[F", "v0", "v1", "v2", "", "k", "(FFF)J", "n", "(FFF)F", "x", "y", "z", "a", "colorSpace", "Landroidx/compose/ui/graphics/h2;", "o", "(FFFFLandroidx/compose/ui/graphics/colorspace/c;)J", "toString", "()Ljava/lang/String;", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "Ljava/lang/String;", "h", "J", "()J", "c", "I", "d", "componentCount", "j", "()Z", "isWideGamut", "i", "isSrgb", "ui-graphics"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 1)
@SourceDebugExtension({"SMAP\nColorSpace.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ColorSpace.kt\nandroidx/compose/ui/graphics/colorspace/ColorSpace\n+ 2 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,717:1\n53#2,3:718\n*S KotlinDebug\n*F\n+ 1 ColorSpace.kt\nandroidx/compose/ui/graphics/colorspace/ColorSpace\n*L\n246#1:718,3\n*E\n"})
public abstract class c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    public static final a f32247d = new a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f32248e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f32249f = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f32250g = 63;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final String f32251a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f32252b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f32253c;

    /* JADX INFO: compiled from: ColorSpace.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"Landroidx/compose/ui/graphics/colorspace/c$a;", "", "<init>", "()V", "", "MinId", "I", "MaxId", "ui-graphics"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    private c(String str, long j10) {
        this(str, j10, -1);
    }

    @e1(min = 3)
    @qd.l
    public final float[] a(float f10, float f11, float f12) {
        float[] fArr = new float[b.j(this.f32252b)];
        fArr[0] = f10;
        fArr[1] = f11;
        fArr[2] = f12;
        return b(fArr);
    }

    @e1(min = 3)
    @qd.l
    public abstract float[] b(@e1(min = 3) @qd.l float[] fArr);

    @androidx.annotation.g0(from = 1, to = 4)
    public final int c() {
        return b.j(this.f32252b);
    }

    public final int d() {
        return this.f32253c;
    }

    public abstract float e(@androidx.annotation.g0(from = 0, to = 3) int i10);

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        c cVar = (c) obj;
        if (this.f32253c == cVar.f32253c && Intrinsics.g(this.f32251a, cVar.f32251a)) {
            return b.h(this.f32252b, cVar.f32252b);
        }
        return false;
    }

    public abstract float f(@androidx.annotation.g0(from = 0, to = 3) int i10);

    public final long g() {
        return this.f32252b;
    }

    @qd.l
    public final String h() {
        return this.f32251a;
    }

    public int hashCode() {
        return ((b.k(this.f32252b) + (this.f32251a.hashCode() * 31)) * 31) + this.f32253c;
    }

    public boolean i() {
        return false;
    }

    public abstract boolean j();

    public long k(float f10, float f11, float f12) {
        float[] fArrL = l(f10, f11, f12);
        float f13 = fArrL[0];
        float f14 = fArrL[1];
        return (((long) Float.floatToRawIntBits(f13)) << 32) | (((long) Float.floatToRawIntBits(f14)) & 4294967295L);
    }

    @e1(3)
    @qd.l
    public final float[] l(float f10, float f11, float f12) {
        return m(new float[]{f10, f11, f12});
    }

    @e1(min = 3)
    @qd.l
    public abstract float[] m(@e1(min = 3) @qd.l float[] fArr);

    public float n(float f10, float f11, float f12) {
        return l(f10, f11, f12)[2];
    }

    public long o(float f10, float f11, float f12, float f13, @qd.l c cVar) {
        float[] fArrA = a(f10, f11, f12);
        return j2.a(fArrA[0], fArrA[1], fArrA[2], f13, cVar);
    }

    @qd.l
    public String toString() {
        return this.f32251a + " (id=" + this.f32253c + ", model=" + ((Object) b.l(this.f32252b)) + ')';
    }

    public /* synthetic */ c(String str, long j10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, j10, i10);
    }

    public c(String str, long j10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, j10, -1);
    }

    private c(String str, long j10, int i10) {
        this.f32251a = str;
        this.f32252b = j10;
        this.f32253c = i10;
        if (str.length() == 0) {
            throw new IllegalArgumentException("The name of a color space cannot be null and must contain at least 1 character");
        }
        if (i10 < -1 || i10 > 63) {
            throw new IllegalArgumentException("The id must be between -1 and 63");
        }
    }
}