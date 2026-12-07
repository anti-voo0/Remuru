package androidx.compose.ui.graphics;

import android.graphics.Shader;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Brush.kt */
/* JADX INFO: loaded from: classes2.dex */
@androidx.compose.runtime.z2
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0015\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002BC\b\u0000\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\u0006\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u001b\u0010\u0013\u001a\u00060\u0011j\u0002`\u00122\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0096\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ#\u0010!\u001a\u0004\u0018\u00010\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010 \u001a\u00020\u0006H\u0016¢\u0006\u0004\b!\u0010\"R \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0000X\u0080\u0004¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b#\u0010%R\"\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00038\u0000X\u0080\u0004¢\u0006\f\n\u0004\b&\u0010$\u001a\u0004\b'\u0010%R\u001a\u0010\t\u001a\u00020\b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u001a\u0010\n\u001a\u00020\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b&\u0010-R\u001a\u0010\f\u001a\u00020\u000b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b+\u0010\u001cR\u0014\u00101\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b0\u0010*¨\u00062"}, d2 = {"Landroidx/compose/ui/graphics/u4;", "Landroidx/compose/ui/graphics/f5;", "Landroidx/compose/ui/graphics/p3;", "", "Landroidx/compose/ui/graphics/h2;", "colors", "", "stops", "Lo0/g;", "center", "radius", "Landroidx/compose/ui/graphics/q5;", "tileMode", "<init>", "(Ljava/util/List;Ljava/util/List;JFILkotlin/jvm/internal/DefaultConstructorMarker;)V", "Lo0/n;", "size", "Landroid/graphics/Shader;", "Landroidx/compose/ui/graphics/Shader;", "d", "(J)Landroid/graphics/Shader;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "t", "b", "(Ljava/lang/Object;F)Ljava/lang/Object;", "i", "Ljava/util/List;", "()Ljava/util/List;", "j", "k", "J", "h", "()J", "l", "F", "()F", "m", "I", "c", "intrinsicSize", "ui-graphics"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBrush.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Brush.kt\nandroidx/compose/ui/graphics/RadialGradient\n+ 2 MathHelpers.kt\nandroidx/compose/ui/util/MathHelpersKt\n+ 3 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 6 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 7 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 8 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 9 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,872:1\n139#2:873\n139#2:898\n33#3:874\n53#4,3:875\n60#4:880\n70#4:883\n60#4:886\n70#4:890\n53#4,3:894\n278#5:878\n30#5:893\n273#5:897\n65#6:879\n69#6:882\n65#6:885\n69#6:889\n23#7:881\n23#7:884\n23#7:887\n23#7:891\n57#8:888\n61#8:892\n151#9,2:899\n35#9,5:901\n153#9:906\n*S KotlinDebug\n*F\n+ 1 Brush.kt\nandroidx/compose/ui/graphics/RadialGradient\n*L\n576#1:873\n627#1:898\n577#1:874\n577#1:875,3\n587#1:880\n588#1:883\n590#1:886\n591#1:890\n597#1:894,3\n585#1:878\n597#1:893\n626#1:897\n587#1:879\n588#1:882\n590#1:885\n591#1:889\n587#1:881\n588#1:884\n590#1:887\n591#1:891\n590#1:888\n591#1:892\n647#1:899,2\n647#1:901,5\n647#1:906\n*E\n"})
public final class u4 extends f5 implements p3 {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int f32986n = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private final List<h2> f32987i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.m
    private final List<Float> f32988j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final long f32989k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final float f32990l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final int f32991m;

    public /* synthetic */ u4(List list, List list2, long j10, float f10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, list2, j10, f10, i10);
    }

    @Override // androidx.compose.ui.graphics.p3
    @qd.m
    public Object b(@qd.m Object obj, float f10) {
        if (obj == null) {
            h2.f32494b.getClass();
            obj = new l5(h2.j(), null);
        }
        if (obj instanceof l5) {
            List<h2> list = this.f32987i;
            ArrayList arrayList = new ArrayList(list.size());
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                list.get(i10).getClass();
                arrayList.add(h2.n(((l5) obj).d()));
            }
            obj = new u4(arrayList, this.f32988j, this.f32989k, this.f32990l, this.f32991m);
        }
        if (!(obj instanceof u4)) {
            return null;
        }
        u4 u4Var = (u4) obj;
        return new u4(y1.b(this.f32987i, u4Var.f32987i, f10), y1.d(this.f32988j, u4Var.f32988j, f10), o0.h.h(this.f32989k, u4Var.f32989k, f10), androidx.compose.ui.util.f.r(this.f32990l, u4Var.f32990l, f10), f10 < 0.5f ? this.f32991m : u4Var.f32991m);
    }

    @Override // androidx.compose.ui.graphics.x1
    public long c() {
        if ((Float.floatToRawIntBits(this.f32990l) & Integer.MAX_VALUE) >= 2139095040) {
            o0.n.f114514b.getClass();
            return o0.n.f114516d;
        }
        float f10 = this.f32990l;
        float f11 = 2;
        return (((long) Float.floatToRawIntBits(f10 * f11)) << 32) | (((long) Float.floatToRawIntBits(f10 * f11)) & 4294967295L);
    }

    @Override // androidx.compose.ui.graphics.f5
    @qd.l
    public Shader d(long j10) {
        float fIntBitsToFloat;
        float fIntBitsToFloat2;
        long j11 = this.f32989k;
        if ((9223372034707292159L & j11) == o0.d.f114479d) {
            long jB = o0.o.b(j10);
            fIntBitsToFloat = Float.intBitsToFloat((int) (jB >> 32));
            fIntBitsToFloat2 = Float.intBitsToFloat((int) (jB & 4294967295L));
        } else {
            fIntBitsToFloat = Float.intBitsToFloat((int) (Float.intBitsToFloat((int) (j11 >> 32)) == Float.POSITIVE_INFINITY ? j10 >> 32 : this.f32989k >> 32));
            fIntBitsToFloat2 = Float.intBitsToFloat((int) (Float.intBitsToFloat((int) (this.f32989k & 4294967295L)) == Float.POSITIVE_INFINITY ? j10 & 4294967295L : this.f32989k & 4294967295L));
        }
        List<h2> list = this.f32987i;
        List<Float> list2 = this.f32988j;
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (4294967295L & ((long) Float.floatToRawIntBits(fIntBitsToFloat2)));
        float fQ = this.f32990l;
        if (fQ == Float.POSITIVE_INFINITY) {
            fQ = o0.n.q(j10) / 2;
        }
        return h1.d(jFloatToRawIntBits, fQ, list, list2, this.f32991m);
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u4)) {
            return false;
        }
        u4 u4Var = (u4) obj;
        return Intrinsics.g(this.f32987i, u4Var.f32987i) && Intrinsics.g(this.f32988j, u4Var.f32988j) && o0.g.l(this.f32989k, u4Var.f32989k) && this.f32990l == u4Var.f32990l && this.f32991m == u4Var.f32991m;
    }

    public final long h() {
        return this.f32989k;
    }

    public int hashCode() {
        int iHashCode = this.f32987i.hashCode() * 31;
        List<Float> list = this.f32988j;
        return Integer.hashCode(this.f32991m) + androidx.compose.animation.v0.a(this.f32990l, androidx.compose.foundation.h4.a(this.f32989k, (iHashCode + (list != null ? list.hashCode() : 0)) * 31, 31), 31);
    }

    @qd.l
    public final List<h2> i() {
        return this.f32987i;
    }

    public final float j() {
        return this.f32990l;
    }

    @qd.m
    public final List<Float> k() {
        return this.f32988j;
    }

    public final int l() {
        return this.f32991m;
    }

    @qd.l
    public String toString() {
        String str;
        String str2 = "";
        if ((this.f32989k & 9223372034707292159L) != o0.d.f114479d) {
            str = "center=" + ((Object) o0.g.z(this.f32989k)) + ", ";
        } else {
            str = "";
        }
        if ((Float.floatToRawIntBits(this.f32990l) & Integer.MAX_VALUE) < 2139095040) {
            str2 = "radius=" + this.f32990l + ", ";
        }
        return "RadialGradient(colors=" + this.f32987i + ", stops=" + this.f32988j + ", " + str + str2 + "tileMode=" + ((Object) q5.j(this.f32991m)) + ')';
    }

    private u4(List<h2> list, List<Float> list2, long j10, float f10, int i10) {
        this.f32987i = list;
        this.f32988j = list2;
        this.f32989k = j10;
        this.f32990l = f10;
        this.f32991m = i10;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public u4(List list, List list2, long j10, float f10, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        List list3 = (i11 & 2) != 0 ? null : list2;
        if ((i11 & 16) != 0) {
            q5.f32866b.getClass();
            i10 = q5.a();
        }
        this(list, list3, j10, f10, i10);
    }
}