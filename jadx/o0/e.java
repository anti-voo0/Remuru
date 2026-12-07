package o0;

import androidx.compose.animation.r2;
import androidx.compose.runtime.internal.y0;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: MutableRect.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b \b\u0007\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u0002¢\u0006\u0004\b\u0015\u0010\u0014J-\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0016\u0010\bJ\u0015\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0000¢\u0006\u0004\b\u001c\u0010\u001dJ\u0018\u0010\u001e\u001a\u00020\u00192\u0006\u0010\n\u001a\u00020\tH\u0086\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ-\u0010 \u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b \u0010\bJ\u000f\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b\"\u0010#R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010\u0014R\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010$\u001a\u0004\b(\u0010&\"\u0004\b$\u0010\u0014R\"\u0010\u0005\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010$\u001a\u0004\b*\u0010&\"\u0004\b+\u0010\u0014R\"\u0010\u0006\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010$\u001a\u0004\b)\u0010&\"\u0004\b-\u0010\u0014R\u0012\u0010/\u001a\u00020\u00028Æ\u0002¢\u0006\u0006\u001a\u0004\b.\u0010&R\u0012\u00101\u001a\u00020\u00028Æ\u0002¢\u0006\u0006\u001a\u0004\b0\u0010&R\u0011\u00105\u001a\u0002028F¢\u0006\u0006\u001a\u0004\b3\u00104R\u0011\u00108\u001a\u00020\u00198F¢\u0006\u0006\u001a\u0004\b6\u00107R\u0011\u0010:\u001a\u00020\u00198F¢\u0006\u0006\u001a\u0004\b9\u00107R\u0011\u0010<\u001a\u00020\u00198F¢\u0006\u0006\u001a\u0004\b;\u00107R\u0011\u0010>\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b=\u0010&R\u0011\u0010@\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b?\u0010&R\u0011\u0010B\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\bA\u00104R\u0011\u0010D\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\bC\u00104R\u0011\u0010F\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\bE\u00104R\u0011\u0010H\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\bG\u00104R\u0011\u0010J\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\bI\u00104R\u0011\u0010L\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\bK\u00104R\u0011\u0010N\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\bM\u00104R\u0011\u0010O\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b,\u00104R\u0011\u0010Q\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\bP\u00104¨\u0006R"}, d2 = {"Lo0/e;", "", "", "left", "top", "right", "bottom", "<init>", "(FFFF)V", "Lo0/g;", "offset", "", "H", "(J)V", "translateX", "translateY", "G", "(FF)V", "delta", "u", "(F)V", "b", "v", "Lo0/j;", "other", "", "A", "(Lo0/j;)Z", "z", "(Lo0/e;)Z", "a", "(J)Z", "B", "", "toString", "()Ljava/lang/String;", "F", "k", "()F", "D", "p", "c", "n", "E", "d", "C", "t", "width", "j", "height", "Lo0/n;", "o", "()J", "size", "y", "()Z", "isInfinite", "x", "isFinite", "w", "isEmpty", "m", "minDimension", "l", "maxDimension", "r", "topLeft", "q", "topCenter", "s", "topRight", "h", "centerLeft", "g", "center", "i", "centerRight", "e", "bottomLeft", "bottomCenter", "f", "bottomRight", "ui-geometry"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
@SourceDebugExtension({"SMAP\nMutableRect.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MutableRect.kt\nandroidx/compose/ui/geometry/MutableRect\n+ 2 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 5 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 6 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n*L\n1#1,232:1\n37#1,5:233\n37#1,5:247\n37#1,5:252\n37#1:261\n41#1:270\n37#1,5:275\n41#1:284\n37#1:293\n33#2:238\n53#3,3:239\n60#3:243\n70#3:246\n53#3,3:258\n53#3,3:263\n53#3,3:267\n53#3,3:272\n53#3,3:281\n53#3,3:286\n53#3,3:290\n53#3,3:295\n53#3,3:299\n60#3:303\n70#3:306\n65#4:242\n69#4:245\n65#4:302\n69#4:305\n23#5:244\n23#5:304\n23#5:307\n30#6:257\n30#6:262\n30#6:266\n30#6:271\n30#6:280\n30#6:285\n30#6:289\n30#6:294\n30#6:298\n*S KotlinDebug\n*F\n+ 1 MutableRect.kt\nandroidx/compose/ui/geometry/MutableRect\n*L\n45#1:233,5\n121#1:247,5\n125#1:252,5\n133#1:261\n141#1:270\n150#1:275,5\n154#1:284\n163#1:293\n45#1:238\n45#1:239,3\n69#1:243\n69#1:246\n129#1:258,3\n133#1:263,3\n137#1:267,3\n141#1:272,3\n150#1:281,3\n154#1:286,3\n158#1:290,3\n163#1:295,3\n169#1:299,3\n179#1:303\n180#1:306\n69#1:242\n69#1:245\n179#1:302\n180#1:305\n69#1:244\n179#1:304\n180#1:307\n129#1:257\n133#1:262\n137#1:266\n141#1:271\n150#1:280\n154#1:285\n158#1:289\n163#1:294\n169#1:298\n*E\n"})
public final class e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f114485e = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f114486a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f114487b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f114488c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f114489d;

    public e(float f10, float f11, float f12, float f13) {
        this.f114486a = f10;
        this.f114487b = f11;
        this.f114488c = f12;
        this.f114489d = f13;
    }

    public final boolean A(@qd.l j jVar) {
        return (this.f114486a < jVar.x()) & (jVar.t() < this.f114488c) & (this.f114487b < jVar.j()) & (jVar.B() < this.f114489d);
    }

    public final void B(float f10, float f11, float f12, float f13) {
        this.f114486a = f10;
        this.f114487b = f11;
        this.f114488c = f12;
        this.f114489d = f13;
    }

    public final void C(float f10) {
        this.f114489d = f10;
    }

    public final void D(float f10) {
        this.f114486a = f10;
    }

    public final void E(float f10) {
        this.f114488c = f10;
    }

    public final void F(float f10) {
        this.f114487b = f10;
    }

    public final void G(float f10, float f11) {
        this.f114486a += f10;
        this.f114487b += f11;
        this.f114488c += f10;
        this.f114489d += f11;
    }

    public final void H(long j10) {
        G(Float.intBitsToFloat((int) (j10 >> 32)), Float.intBitsToFloat((int) (j10 & 4294967295L)));
    }

    public final boolean a(long j10) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j10 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j10 & 4294967295L));
        return (fIntBitsToFloat >= this.f114486a) & (fIntBitsToFloat < this.f114488c) & (fIntBitsToFloat2 >= this.f114487b) & (fIntBitsToFloat2 < this.f114489d);
    }

    public final void b(float f10) {
        u(-f10);
    }

    public final float c() {
        return this.f114489d;
    }

    public final long d() {
        float f10 = this.f114486a;
        float fA = r2.a(this.f114488c, f10, 2.0f, f10);
        return (((long) Float.floatToRawIntBits(this.f114489d)) & 4294967295L) | (Float.floatToRawIntBits(fA) << 32);
    }

    public final long e() {
        float f10 = this.f114486a;
        return (((long) Float.floatToRawIntBits(this.f114489d)) & 4294967295L) | (Float.floatToRawIntBits(f10) << 32);
    }

    public final long f() {
        float f10 = this.f114488c;
        return (((long) Float.floatToRawIntBits(this.f114489d)) & 4294967295L) | (Float.floatToRawIntBits(f10) << 32);
    }

    public final long g() {
        float f10 = this.f114486a;
        float fA = r2.a(this.f114488c, f10, 2.0f, f10);
        float f11 = this.f114487b;
        return (((long) Float.floatToRawIntBits(r2.a(this.f114489d, f11, 2.0f, f11))) & 4294967295L) | (Float.floatToRawIntBits(fA) << 32);
    }

    public final long h() {
        float f10 = this.f114486a;
        float f11 = this.f114487b;
        return (((long) Float.floatToRawIntBits(r2.a(this.f114489d, f11, 2.0f, f11))) & 4294967295L) | (Float.floatToRawIntBits(f10) << 32);
    }

    public final long i() {
        float f10 = this.f114488c;
        float f11 = this.f114487b;
        return (((long) Float.floatToRawIntBits(r2.a(this.f114489d, f11, 2.0f, f11))) & 4294967295L) | (Float.floatToRawIntBits(f10) << 32);
    }

    public final float j() {
        return this.f114489d - this.f114487b;
    }

    public final float k() {
        return this.f114486a;
    }

    public final float l() {
        return Math.max(Math.abs(this.f114488c - this.f114486a), Math.abs(this.f114489d - this.f114487b));
    }

    public final float m() {
        return Math.min(Math.abs(this.f114488c - this.f114486a), Math.abs(this.f114489d - this.f114487b));
    }

    public final float n() {
        return this.f114488c;
    }

    public final long o() {
        float f10 = this.f114488c - this.f114486a;
        return (((long) Float.floatToRawIntBits(this.f114489d - this.f114487b)) & 4294967295L) | (Float.floatToRawIntBits(f10) << 32);
    }

    public final float p() {
        return this.f114487b;
    }

    public final long q() {
        float f10 = this.f114486a;
        float fA = r2.a(this.f114488c, f10, 2.0f, f10);
        return (((long) Float.floatToRawIntBits(this.f114487b)) & 4294967295L) | (Float.floatToRawIntBits(fA) << 32);
    }

    public final long r() {
        float f10 = this.f114486a;
        return (((long) Float.floatToRawIntBits(this.f114487b)) & 4294967295L) | (Float.floatToRawIntBits(f10) << 32);
    }

    public final long s() {
        float f10 = this.f114488c;
        return (((long) Float.floatToRawIntBits(this.f114487b)) & 4294967295L) | (Float.floatToRawIntBits(f10) << 32);
    }

    public final float t() {
        return this.f114488c - this.f114486a;
    }

    @qd.l
    public String toString() {
        return "MutableRect(" + c.a(this.f114486a, 1) + ", " + c.a(this.f114487b, 1) + ", " + c.a(this.f114488c, 1) + ", " + c.a(this.f114489d, 1) + ')';
    }

    public final void u(float f10) {
        this.f114486a -= f10;
        this.f114487b -= f10;
        this.f114488c += f10;
        this.f114489d += f10;
    }

    public final void v(float f10, float f11, float f12, float f13) {
        this.f114486a = Math.max(f10, this.f114486a);
        this.f114487b = Math.max(f11, this.f114487b);
        this.f114488c = Math.min(f12, this.f114488c);
        this.f114489d = Math.min(f13, this.f114489d);
    }

    public final boolean w() {
        return (this.f114486a >= this.f114488c) | (this.f114487b >= this.f114489d);
    }

    public final boolean x() {
        return ((Float.floatToRawIntBits(this.f114486a) & Integer.MAX_VALUE) < 2139095040) & ((Float.floatToRawIntBits(this.f114487b) & Integer.MAX_VALUE) < 2139095040) & ((Float.floatToRawIntBits(this.f114488c) & Integer.MAX_VALUE) < 2139095040) & ((Integer.MAX_VALUE & Float.floatToRawIntBits(this.f114489d)) < 2139095040);
    }

    public final boolean y() {
        return (this.f114486a == Float.POSITIVE_INFINITY) | (this.f114487b == Float.POSITIVE_INFINITY) | (this.f114488c == Float.POSITIVE_INFINITY) | (this.f114489d == Float.POSITIVE_INFINITY);
    }

    public final boolean z(@qd.l e eVar) {
        return this.f114488c > eVar.f114486a && eVar.f114488c > this.f114486a && this.f114489d > eVar.f114487b && eVar.f114489d > this.f114487b;
    }
}