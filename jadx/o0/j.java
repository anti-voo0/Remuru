package o0;

import androidx.compose.animation.r2;
import androidx.compose.animation.v0;
import androidx.compose.runtime.a9;
import androidx.compose.runtime.z2;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Rect.kt */
/* JADX INFO: loaded from: classes2.dex */
@z2
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b$\b\u0087\b\u0018\u0000 *2\u00020\u0001:\u00011B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000f\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0014\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0016\u0010\u0017J/\u0010\u001c\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0015\u001a\u00020\u0000¢\u0006\u0004\b\u001f\u0010 J\u0018\u0010!\u001a\u00020\u001e2\u0006\u0010\n\u001a\u00020\tH\u0086\u0002¢\u0006\u0004\b!\u0010\"J\u000f\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b$\u0010%J\u0010\u0010&\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b&\u0010'J\u0010\u0010(\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b(\u0010'J\u0010\u0010)\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b)\u0010'J\u0010\u0010*\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b*\u0010'J8\u0010+\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b+\u0010\u001dJ\u0010\u0010-\u001a\u00020,HÖ\u0001¢\u0006\u0004\b-\u0010.J\u001a\u0010/\u001a\u00020\u001e2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b/\u00100R \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b1\u00102\u0012\u0004\b4\u00105\u001a\u0004\b3\u0010'R \u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b&\u00102\u0012\u0004\b7\u00105\u001a\u0004\b6\u0010'R \u0010\u0005\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b(\u00102\u0012\u0004\b9\u00105\u001a\u0004\b8\u0010'R \u0010\u0006\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b)\u00102\u0012\u0004\b;\u00105\u001a\u0004\b:\u0010'R\u001b\u0010>\u001a\u00020\u00028Æ\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b=\u00105\u001a\u0004\b<\u0010'R\u001b\u0010A\u001a\u00020\u00028Æ\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b@\u00105\u001a\u0004\b?\u0010'R\u001a\u0010F\u001a\u00020B8FX\u0087\u0004¢\u0006\f\u0012\u0004\bE\u00105\u001a\u0004\bC\u0010DR\u001a\u0010J\u001a\u00020\u001e8FX\u0087\u0004¢\u0006\f\u0012\u0004\bI\u00105\u001a\u0004\bG\u0010HR\u001a\u0010M\u001a\u00020\u001e8FX\u0087\u0004¢\u0006\f\u0012\u0004\bL\u00105\u001a\u0004\bK\u0010HR\u001a\u0010P\u001a\u00020\u001e8FX\u0087\u0004¢\u0006\f\u0012\u0004\bO\u00105\u001a\u0004\bN\u0010HR\u0011\u0010R\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\bQ\u0010'R\u0011\u0010T\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\bS\u0010'R\u0011\u0010V\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\bU\u0010DR\u0011\u0010X\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\bW\u0010DR\u0011\u0010Y\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b2\u0010DR\u0011\u0010[\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\bZ\u0010DR\u0011\u0010]\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\\\u0010DR\u0011\u0010_\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b^\u0010DR\u0011\u0010a\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b`\u0010DR\u0011\u0010c\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\bb\u0010DR\u0011\u0010e\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\bd\u0010D¨\u0006f"}, d2 = {"Lo0/j;", "", "", "left", "top", "right", "bottom", "<init>", "(FFFF)V", "Lo0/g;", "offset", "T", "(J)Lo0/j;", "translateX", "translateY", "S", "(FF)Lo0/j;", "delta", "I", "(F)Lo0/j;", "i", "other", "K", "(Lo0/j;)Lo0/j;", "otherLeft", "otherTop", "otherRight", "otherBottom", "J", "(FFFF)Lo0/j;", "", "R", "(Lo0/j;)Z", "f", "(J)Z", "", "toString", "()Ljava/lang/String;", "b", "()F", "c", "d", "e", "g", "", "hashCode", "()I", "equals", "(Ljava/lang/Object;)Z", "a", "F", "t", "u", "()V", "B", "C", "x", "y", "j", "k", "G", "H", "width", "r", "s", "height", "Lo0/n;", "z", "()J", "A", "size", "P", "()Z", "Q", "isInfinite", "N", "O", "isFinite", "L", "M", "isEmpty", "w", "minDimension", "v", "maxDimension", "E", "topLeft", "D", "topCenter", "topRight", "p", "centerLeft", "o", "center", "q", "centerRight", "m", "bottomLeft", "l", "bottomCenter", "n", "bottomRight", "ui-geometry"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRect.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Rect.kt\nandroidx/compose/ui/geometry/Rect\n+ 2 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 5 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 6 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n*L\n1#1,288:1\n57#1,6:289\n57#1,6:304\n57#1,6:310\n57#1:320\n62#1:329\n57#1,6:334\n62#1:344\n57#1:353\n33#2:295\n53#3,3:296\n60#3:300\n70#3:303\n53#3,3:317\n53#3,3:322\n53#3,3:326\n53#3,3:331\n53#3,3:341\n53#3,3:346\n53#3,3:350\n53#3,3:355\n53#3,3:359\n60#3:363\n70#3:366\n65#4:299\n69#4:302\n65#4:362\n69#4:365\n23#5:301\n23#5:364\n23#5:367\n30#6:316\n30#6:321\n30#6:325\n30#6:330\n30#6:340\n30#6:345\n30#6:349\n30#6:354\n30#6:358\n*S KotlinDebug\n*F\n+ 1 Rect.kt\nandroidx/compose/ui/geometry/Rect\n*L\n67#1:289,6\n162#1:304,6\n166#1:310,6\n174#1:320\n182#1:329\n191#1:334,6\n195#1:344\n204#1:353\n67#1:295\n67#1:296,3\n101#1:300\n101#1:303\n170#1:317,3\n174#1:322,3\n178#1:326,3\n182#1:331,3\n191#1:341,3\n195#1:346,3\n199#1:350,3\n204#1:355,3\n210#1:359,3\n220#1:363\n221#1:366\n101#1:299\n101#1:302\n220#1:362\n221#1:365\n101#1:301\n220#1:364\n221#1:367\n170#1:316\n174#1:321\n178#1:325\n182#1:330\n191#1:340\n195#1:345\n199#1:349\n204#1:354\n210#1:358\n*E\n"})
public final class j {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f114496f = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f114498a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f114499b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f114500c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f114501d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    public static final a f114495e = new a();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private static final j f114497g = new j(0.0f, 0.0f, 0.0f, 0.0f);

    /* JADX INFO: compiled from: Rect.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u0012\u0004\b\t\u0010\u0003\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Lo0/j$a;", "", "<init>", "()V", "Lo0/j;", "Zero", "Lo0/j;", "a", "()Lo0/j;", "b", "ui-geometry"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        @a9
        public static /* synthetic */ void b() {
        }

        @qd.l
        public final j a() {
            return j.f114497g;
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public j(float f10, float f11, float f12, float f13) {
        this.f114498a = f10;
        this.f114499b = f11;
        this.f114500c = f12;
        this.f114501d = f13;
    }

    @a9
    public static /* synthetic */ void A() {
    }

    @a9
    public static /* synthetic */ void C() {
    }

    @a9
    public static /* synthetic */ void H() {
    }

    @a9
    public static /* synthetic */ void M() {
    }

    @a9
    public static /* synthetic */ void O() {
    }

    @a9
    public static /* synthetic */ void Q() {
    }

    public static j h(j jVar, float f10, float f11, float f12, float f13, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = jVar.f114498a;
        }
        if ((i10 & 2) != 0) {
            f11 = jVar.f114499b;
        }
        if ((i10 & 4) != 0) {
            f12 = jVar.f114500c;
        }
        if ((i10 & 8) != 0) {
            f13 = jVar.f114501d;
        }
        jVar.getClass();
        return new j(f10, f11, f12, f13);
    }

    @a9
    public static /* synthetic */ void k() {
    }

    @a9
    public static /* synthetic */ void s() {
    }

    @a9
    public static /* synthetic */ void u() {
    }

    @a9
    public static /* synthetic */ void y() {
    }

    public final float B() {
        return this.f114499b;
    }

    public final long D() {
        float f10 = this.f114498a;
        float fA = r2.a(this.f114500c, f10, 2.0f, f10);
        return (((long) Float.floatToRawIntBits(this.f114499b)) & 4294967295L) | (Float.floatToRawIntBits(fA) << 32);
    }

    public final long E() {
        float f10 = this.f114498a;
        return (((long) Float.floatToRawIntBits(this.f114499b)) & 4294967295L) | (Float.floatToRawIntBits(f10) << 32);
    }

    public final long F() {
        float f10 = this.f114500c;
        return (((long) Float.floatToRawIntBits(this.f114499b)) & 4294967295L) | (Float.floatToRawIntBits(f10) << 32);
    }

    public final float G() {
        return this.f114500c - this.f114498a;
    }

    @a9
    @qd.l
    public final j I(float f10) {
        return new j(this.f114498a - f10, this.f114499b - f10, this.f114500c + f10, this.f114501d + f10);
    }

    @a9
    @qd.l
    public final j J(float f10, float f11, float f12, float f13) {
        return new j(Math.max(this.f114498a, f10), Math.max(this.f114499b, f11), Math.min(this.f114500c, f12), Math.min(this.f114501d, f13));
    }

    @a9
    @qd.l
    public final j K(@qd.l j jVar) {
        return new j(Math.max(this.f114498a, jVar.f114498a), Math.max(this.f114499b, jVar.f114499b), Math.min(this.f114500c, jVar.f114500c), Math.min(this.f114501d, jVar.f114501d));
    }

    public final boolean L() {
        return (this.f114498a >= this.f114500c) | (this.f114499b >= this.f114501d);
    }

    public final boolean N() {
        return ((Float.floatToRawIntBits(this.f114498a) & Integer.MAX_VALUE) < 2139095040) & ((Float.floatToRawIntBits(this.f114499b) & Integer.MAX_VALUE) < 2139095040) & ((Float.floatToRawIntBits(this.f114500c) & Integer.MAX_VALUE) < 2139095040) & ((Integer.MAX_VALUE & Float.floatToRawIntBits(this.f114501d)) < 2139095040);
    }

    public final boolean P() {
        return (this.f114498a == Float.POSITIVE_INFINITY) | (this.f114499b == Float.POSITIVE_INFINITY) | (this.f114500c == Float.POSITIVE_INFINITY) | (this.f114501d == Float.POSITIVE_INFINITY);
    }

    public final boolean R(@qd.l j jVar) {
        return (this.f114498a < jVar.f114500c) & (jVar.f114498a < this.f114500c) & (this.f114499b < jVar.f114501d) & (jVar.f114499b < this.f114501d);
    }

    @a9
    @qd.l
    public final j S(float f10, float f11) {
        return new j(this.f114498a + f10, this.f114499b + f11, this.f114500c + f10, this.f114501d + f11);
    }

    @a9
    @qd.l
    public final j T(long j10) {
        int i10 = (int) (j10 >> 32);
        int i11 = (int) (j10 & 4294967295L);
        return new j(Float.intBitsToFloat(i10) + this.f114498a, Float.intBitsToFloat(i11) + this.f114499b, Float.intBitsToFloat(i10) + this.f114500c, Float.intBitsToFloat(i11) + this.f114501d);
    }

    public final float b() {
        return this.f114498a;
    }

    public final float c() {
        return this.f114499b;
    }

    public final float d() {
        return this.f114500c;
    }

    public final float e() {
        return this.f114501d;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return Float.compare(this.f114498a, jVar.f114498a) == 0 && Float.compare(this.f114499b, jVar.f114499b) == 0 && Float.compare(this.f114500c, jVar.f114500c) == 0 && Float.compare(this.f114501d, jVar.f114501d) == 0;
    }

    public final boolean f(long j10) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j10 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j10 & 4294967295L));
        return (fIntBitsToFloat >= this.f114498a) & (fIntBitsToFloat < this.f114500c) & (fIntBitsToFloat2 >= this.f114499b) & (fIntBitsToFloat2 < this.f114501d);
    }

    @qd.l
    public final j g(float f10, float f11, float f12, float f13) {
        return new j(f10, f11, f12, f13);
    }

    public int hashCode() {
        return Float.hashCode(this.f114501d) + v0.a(this.f114500c, v0.a(this.f114499b, Float.hashCode(this.f114498a) * 31, 31), 31);
    }

    @a9
    @qd.l
    public final j i(float f10) {
        return I(-f10);
    }

    public final float j() {
        return this.f114501d;
    }

    public final long l() {
        float f10 = this.f114498a;
        float fA = r2.a(this.f114500c, f10, 2.0f, f10);
        return (((long) Float.floatToRawIntBits(this.f114501d)) & 4294967295L) | (Float.floatToRawIntBits(fA) << 32);
    }

    public final long m() {
        float f10 = this.f114498a;
        return (((long) Float.floatToRawIntBits(this.f114501d)) & 4294967295L) | (Float.floatToRawIntBits(f10) << 32);
    }

    public final long n() {
        float f10 = this.f114500c;
        return (((long) Float.floatToRawIntBits(this.f114501d)) & 4294967295L) | (Float.floatToRawIntBits(f10) << 32);
    }

    public final long o() {
        float f10 = this.f114498a;
        float fA = r2.a(this.f114500c, f10, 2.0f, f10);
        float f11 = this.f114499b;
        return (((long) Float.floatToRawIntBits(r2.a(this.f114501d, f11, 2.0f, f11))) & 4294967295L) | (Float.floatToRawIntBits(fA) << 32);
    }

    public final long p() {
        float f10 = this.f114498a;
        float f11 = this.f114499b;
        return (((long) Float.floatToRawIntBits(r2.a(this.f114501d, f11, 2.0f, f11))) & 4294967295L) | (Float.floatToRawIntBits(f10) << 32);
    }

    public final long q() {
        float f10 = this.f114500c;
        float f11 = this.f114499b;
        return (((long) Float.floatToRawIntBits(r2.a(this.f114501d, f11, 2.0f, f11))) & 4294967295L) | (Float.floatToRawIntBits(f10) << 32);
    }

    public final float r() {
        return this.f114501d - this.f114499b;
    }

    public final float t() {
        return this.f114498a;
    }

    @qd.l
    public String toString() {
        return "Rect.fromLTRB(" + c.a(this.f114498a, 1) + ", " + c.a(this.f114499b, 1) + ", " + c.a(this.f114500c, 1) + ", " + c.a(this.f114501d, 1) + ')';
    }

    public final float v() {
        return Math.max(Math.abs(this.f114500c - this.f114498a), Math.abs(this.f114501d - this.f114499b));
    }

    public final float w() {
        return Math.min(Math.abs(this.f114500c - this.f114498a), Math.abs(this.f114501d - this.f114499b));
    }

    public final float x() {
        return this.f114500c;
    }

    public final long z() {
        float f10 = this.f114500c - this.f114498a;
        return (((long) Float.floatToRawIntBits(this.f114501d - this.f114499b)) & 4294967295L) | (Float.floatToRawIntBits(f10) << 32);
    }
}