package androidx.compose.ui.text;

import androidx.compose.ui.text.t4;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: MultiParagraph.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\u000e\n\u0002\b\u0018\b\u0081\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0004\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\u0011\u0010\u000e\u001a\u00020\u0004*\u00020\u0004¢\u0006\u0004\b\u000e\u0010\u000fJ\u0011\u0010\u0010\u001a\u00020\u0004*\u00020\u0004¢\u0006\u0004\b\u0010\u0010\u000fJ\u0011\u0010\u0011\u001a\u00020\u0004*\u00020\u0004¢\u0006\u0004\b\u0011\u0010\u000fJ\u0011\u0010\u0012\u001a\u00020\u0004*\u00020\u0004¢\u0006\u0004\b\u0012\u0010\u000fJ\u0011\u0010\u0013\u001a\u00020\t*\u00020\t¢\u0006\u0004\b\u0013\u0010\u0014J\u0011\u0010\u0015\u001a\u00020\t*\u00020\t¢\u0006\u0004\b\u0015\u0010\u0014J\u0011\u0010\u0017\u001a\u00020\u0016*\u00020\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0011\u0010\u001a\u001a\u00020\u0019*\u00020\u0019¢\u0006\u0004\b\u001a\u0010\u001bJ\u0011\u0010\u001c\u001a\u00020\u0019*\u00020\u0019¢\u0006\u0004\b\u001c\u0010\u001bJ\u0011\u0010\u001e\u001a\u00020\u001d*\u00020\u001d¢\u0006\u0004\b\u001e\u0010\u001fJ\u001b\u0010#\u001a\u00020 *\u00020 2\b\b\u0002\u0010\"\u001a\u00020!¢\u0006\u0004\b#\u0010$J\u0010\u0010%\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b%\u0010&J\u0010\u0010'\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b'\u0010(J\u0010\u0010)\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b)\u0010(J\u0010\u0010*\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b*\u0010(J\u0010\u0010+\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b+\u0010(J\u0010\u0010,\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b,\u0010-J\u0010\u0010.\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b.\u0010-JV\u0010/\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\tHÆ\u0001¢\u0006\u0004\b/\u00100J\u0010\u00102\u001a\u000201HÖ\u0001¢\u0006\u0004\b2\u00103J\u0010\u00104\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b4\u0010(J\u001a\u00106\u001a\u00020!2\b\u00105\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b6\u00107R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b%\u00108\u001a\u0004\b9\u0010&R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b'\u0010:\u001a\u0004\b;\u0010(R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b)\u0010:\u001a\u0004\b<\u0010(R\"\u0010\u0007\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010:\u001a\u0004\b=\u0010(\"\u0004\b>\u0010?R\"\u0010\b\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010:\u001a\u0004\b@\u0010(\"\u0004\bA\u0010?R\"\u0010\n\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010\u0011\u001a\u0004\bB\u0010-\"\u0004\bC\u0010DR\"\u0010\u000b\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b.\u0010\u0011\u001a\u0004\bE\u0010-\"\u0004\bF\u0010DR\u0011\u0010H\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\bG\u0010(¨\u0006I"}, d2 = {"Landroidx/compose/ui/text/p0;", "", "Landroidx/compose/ui/text/o0;", "paragraph", "", "startIndex", "endIndex", "startLineIndex", "endLineIndex", "", "top", "bottom", "<init>", "(Landroidx/compose/ui/text/o0;IIIIFF)V", "E", "(I)I", "z", "F", "A", "B", "(F)F", "G", "Lo0/g;", "D", "(J)J", "Lo0/j;", "w", "(Lo0/j;)Lo0/j;", "C", "Landroidx/compose/ui/graphics/d4;", "v", "(Landroidx/compose/ui/graphics/d4;)Landroidx/compose/ui/graphics/d4;", "Landroidx/compose/ui/text/t4;", "", "treatZeroAsNull", "x", "(JZ)J", "a", "()Landroidx/compose/ui/text/o0;", "b", "()I", "c", "d", "e", "f", "()F", "g", "h", "(Landroidx/compose/ui/text/o0;IIIIFF)Landroidx/compose/ui/text/p0;", "", "toString", "()Ljava/lang/String;", "hashCode", "other", "equals", "(Ljava/lang/Object;)Z", "Landroidx/compose/ui/text/o0;", "n", "I", "o", "k", "p", "t", "(I)V", "l", "s", "q", "u", "(F)V", "j", "r", "m", "length", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nMultiParagraph.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MultiParagraph.kt\nandroidx/compose/ui/text/ParagraphInfo\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 5 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n*L\n1#1,1227:1\n65#2:1228\n69#2:1231\n60#3:1229\n70#3:1232\n53#3,3:1234\n53#3,3:1238\n53#3,3:1242\n53#3,3:1246\n23#4:1230\n30#5:1233\n30#5:1237\n30#5:1241\n30#5:1245\n*S KotlinDebug\n*F\n+ 1 MultiParagraph.kt\nandroidx/compose/ui/text/ParagraphInfo\n*L\n1183#1:1228\n1183#1:1231\n1183#1:1229\n1183#1:1232\n1183#1:1234,3\n1191#1:1238,3\n1199#1:1242,3\n1209#1:1246,3\n1183#1:1230\n1183#1:1233\n1191#1:1237\n1199#1:1241\n1209#1:1245\n*E\n"})
public final class p0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f36897h = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final o0 f36898a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f36899b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f36900c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f36901d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f36902e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f36903f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f36904g;

    public p0(@qd.l o0 o0Var, int i10, int i11, int i12, int i13, float f10, float f11) {
        this.f36898a = o0Var;
        this.f36899b = i10;
        this.f36900c = i11;
        this.f36901d = i12;
        this.f36902e = i13;
        this.f36903f = f10;
        this.f36904g = f11;
    }

    public static p0 i(p0 p0Var, o0 o0Var, int i10, int i11, int i12, int i13, float f10, float f11, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            o0Var = p0Var.f36898a;
        }
        if ((i14 & 2) != 0) {
            i10 = p0Var.f36899b;
        }
        if ((i14 & 4) != 0) {
            i11 = p0Var.f36900c;
        }
        if ((i14 & 8) != 0) {
            i12 = p0Var.f36901d;
        }
        if ((i14 & 16) != 0) {
            i13 = p0Var.f36902e;
        }
        if ((i14 & 32) != 0) {
            f10 = p0Var.f36903f;
        }
        if ((i14 & 64) != 0) {
            f11 = p0Var.f36904g;
        }
        float f12 = f11;
        p0Var.getClass();
        float f13 = f10;
        int i15 = i13;
        int i16 = i11;
        return new p0(o0Var, i10, i16, i12, i15, f13, f12);
    }

    public static /* synthetic */ long y(p0 p0Var, long j10, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        return p0Var.x(j10, z10);
    }

    public final int A(int i10) {
        return i10 + this.f36901d;
    }

    public final float B(float f10) {
        return f10 + this.f36903f;
    }

    @qd.l
    public final o0.j C(@qd.l o0.j jVar) {
        float f10 = -this.f36903f;
        return jVar.T((((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(f10)) & 4294967295L));
    }

    public final long D(long j10) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j10 >> 32));
        return (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j10 & 4294967295L)) - this.f36903f)) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32);
    }

    public final int E(int i10) {
        return RangesKt.I(i10, this.f36899b, this.f36900c) - this.f36899b;
    }

    public final int F(int i10) {
        return i10 - this.f36901d;
    }

    public final float G(float f10) {
        return f10 - this.f36903f;
    }

    @qd.l
    public final o0 a() {
        return this.f36898a;
    }

    public final int b() {
        return this.f36899b;
    }

    public final int c() {
        return this.f36900c;
    }

    public final int d() {
        return this.f36901d;
    }

    public final int e() {
        return this.f36902e;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p0)) {
            return false;
        }
        p0 p0Var = (p0) obj;
        return Intrinsics.g(this.f36898a, p0Var.f36898a) && this.f36899b == p0Var.f36899b && this.f36900c == p0Var.f36900c && this.f36901d == p0Var.f36901d && this.f36902e == p0Var.f36902e && Float.compare(this.f36903f, p0Var.f36903f) == 0 && Float.compare(this.f36904g, p0Var.f36904g) == 0;
    }

    public final float f() {
        return this.f36903f;
    }

    public final float g() {
        return this.f36904g;
    }

    @qd.l
    public final p0 h(@qd.l o0 o0Var, int i10, int i11, int i12, int i13, float f10, float f11) {
        return new p0(o0Var, i10, i11, i12, i13, f10, f11);
    }

    public int hashCode() {
        return Float.hashCode(this.f36904g) + androidx.compose.animation.v0.a(this.f36903f, androidx.compose.animation.core.r1.a(this.f36902e, androidx.compose.animation.core.r1.a(this.f36901d, androidx.compose.animation.core.r1.a(this.f36900c, androidx.compose.animation.core.r1.a(this.f36899b, this.f36898a.hashCode() * 31, 31), 31), 31), 31), 31);
    }

    public final float j() {
        return this.f36904g;
    }

    public final int k() {
        return this.f36900c;
    }

    public final int l() {
        return this.f36902e;
    }

    public final int m() {
        return this.f36900c - this.f36899b;
    }

    @qd.l
    public final o0 n() {
        return this.f36898a;
    }

    public final int o() {
        return this.f36899b;
    }

    public final int p() {
        return this.f36901d;
    }

    public final float q() {
        return this.f36903f;
    }

    public final void r(float f10) {
        this.f36904g = f10;
    }

    public final void s(int i10) {
        this.f36902e = i10;
    }

    public final void t(int i10) {
        this.f36901d = i10;
    }

    @qd.l
    public String toString() {
        StringBuilder sb2 = new StringBuilder("ParagraphInfo(paragraph=");
        sb2.append(this.f36898a);
        sb2.append(", startIndex=");
        sb2.append(this.f36899b);
        sb2.append(", endIndex=");
        sb2.append(this.f36900c);
        sb2.append(", startLineIndex=");
        sb2.append(this.f36901d);
        sb2.append(", endLineIndex=");
        sb2.append(this.f36902e);
        sb2.append(", top=");
        sb2.append(this.f36903f);
        sb2.append(", bottom=");
        return androidx.compose.animation.e.a(sb2, this.f36904g, ')');
    }

    public final void u(float f10) {
        this.f36903f = f10;
    }

    @qd.l
    public final androidx.compose.ui.graphics.d4 v(@qd.l androidx.compose.ui.graphics.d4 d4Var) {
        float f10 = this.f36903f;
        d4Var.m((((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(f10)) & 4294967295L));
        return d4Var;
    }

    @qd.l
    public final o0.j w(@qd.l o0.j jVar) {
        float f10 = this.f36903f;
        return jVar.T((((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(f10)) & 4294967295L));
    }

    public final long x(long j10, boolean z10) {
        if (z10) {
            t4.a aVar = t4.f37106b;
            aVar.getClass();
            if (t4.g(j10, t4.f37107c)) {
                aVar.getClass();
                return t4.f37107c;
            }
        }
        int iN = t4.n(j10);
        int i10 = this.f36899b;
        return u4.b(iN + i10, ((int) (j10 & 4294967295L)) + i10);
    }

    public final int z(int i10) {
        return i10 + this.f36899b;
    }

    public /* synthetic */ p0(o0 o0Var, int i10, int i11, int i12, int i13, float f10, float f11, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(o0Var, i10, i11, (i14 & 8) != 0 ? -1 : i12, (i14 & 16) != 0 ? -1 : i13, (i14 & 32) != 0 ? -1.0f : f10, (i14 & 64) != 0 ? -1.0f : f11);
    }
}