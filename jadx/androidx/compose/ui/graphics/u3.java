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
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0013\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002BC\b\u0000\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u001b\u0010\u0013\u001a\u00060\u0011j\u0002`\u00122\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0096\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ#\u0010!\u001a\u0004\u0018\u00010\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010 \u001a\u00020\u0006H\u0016¢\u0006\u0004\b!\u0010\"R \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0000X\u0080\u0004¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\"\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00038\u0000X\u0080\u0004¢\u0006\f\n\u0004\b'\u0010$\u001a\u0004\b(\u0010&R\u001a\u0010\t\u001a\u00020\b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b'\u0010*R\u001a\u0010\n\u001a\u00020\b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b+\u0010)\u001a\u0004\b#\u0010*R\u001a\u0010\f\u001a\u00020\u000b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b+\u0010\u001cR\u0014\u0010/\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b.\u0010*¨\u00060"}, d2 = {"Landroidx/compose/ui/graphics/u3;", "Landroidx/compose/ui/graphics/f5;", "Landroidx/compose/ui/graphics/p3;", "", "Landroidx/compose/ui/graphics/h2;", "colors", "", "stops", "Lo0/g;", "start", "end", "Landroidx/compose/ui/graphics/q5;", "tileMode", "<init>", "(Ljava/util/List;Ljava/util/List;JJILkotlin/jvm/internal/DefaultConstructorMarker;)V", "Lo0/n;", "size", "Landroid/graphics/Shader;", "Landroidx/compose/ui/graphics/Shader;", "d", "(J)Landroid/graphics/Shader;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "t", "b", "(Ljava/lang/Object;F)Ljava/lang/Object;", "i", "Ljava/util/List;", "h", "()Ljava/util/List;", "j", "k", "J", "()J", "l", "m", "I", "c", "intrinsicSize", "ui-graphics"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBrush.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Brush.kt\nandroidx/compose/ui/graphics/LinearGradient\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 5 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n+ 6 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 7 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 8 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,872:1\n65#2:873\n69#2:876\n65#2:883\n69#2:887\n65#2:891\n69#2:895\n60#3:874\n70#3:877\n53#3,3:880\n60#3:884\n70#3:888\n60#3:892\n70#3:896\n53#3,3:900\n53#3,3:904\n23#4:875\n23#4:878\n23#4:885\n23#4:889\n23#4:893\n23#4:897\n33#5:879\n57#6:886\n61#6:890\n57#6:894\n61#6:898\n30#7:899\n30#7:903\n266#7,2:907\n266#7,2:909\n151#8,2:911\n35#8,5:913\n153#8:918\n*S KotlinDebug\n*F\n+ 1 Brush.kt\nandroidx/compose/ui/graphics/LinearGradient\n*L\n482#1:873\n483#1:876\n487#1:883\n488#1:887\n489#1:891\n490#1:895\n482#1:874\n483#1:877\n481#1:880,3\n487#1:884\n488#1:888\n489#1:892\n490#1:896\n494#1:900,3\n495#1:904,3\n482#1:875\n483#1:878\n487#1:885\n488#1:889\n489#1:893\n490#1:897\n481#1:879\n487#1:886\n488#1:890\n489#1:894\n490#1:898\n494#1:899\n495#1:903\n523#1:907,2\n524#1:909,2\n543#1:911,2\n543#1:913,5\n543#1:918\n*E\n"})
public final class u3 extends f5 implements p3 {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int f32980n = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private final List<h2> f32981i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.m
    private final List<Float> f32982j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final long f32983k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final long f32984l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final int f32985m;

    public /* synthetic */ u3(List list, List list2, long j10, long j11, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, list2, j10, j11, i10);
    }

    @Override // androidx.compose.ui.graphics.p3
    @qd.m
    public Object b(@qd.m Object obj, float f10) {
        if (obj == null) {
            h2.f32494b.getClass();
            obj = new l5(h2.j(), null);
        }
        if (obj instanceof l5) {
            List<h2> list = this.f32981i;
            ArrayList arrayList = new ArrayList(list.size());
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                list.get(i10).getClass();
                arrayList.add(h2.n(((l5) obj).d()));
            }
            obj = new u3(arrayList, this.f32982j, this.f32983k, this.f32984l, this.f32985m);
        }
        if (!(obj instanceof u3)) {
            return null;
        }
        u3 u3Var = (u3) obj;
        return new u3(y1.b(this.f32981i, u3Var.f32981i, f10), y1.d(this.f32982j, u3Var.f32982j, f10), y1.e(this.f32983k, u3Var.f32983k, f10), y1.e(this.f32984l, u3Var.f32984l, f10), f10 < 0.5f ? this.f32985m : u3Var.f32985m);
    }

    @Override // androidx.compose.ui.graphics.x1
    public long c() {
        float fAbs = Float.NaN;
        float fAbs2 = (Math.abs(Float.intBitsToFloat((int) (this.f32983k >> 32))) > Float.MAX_VALUE || Math.abs(Float.intBitsToFloat((int) (this.f32984l >> 32))) > Float.MAX_VALUE) ? Float.NaN : Math.abs(Float.intBitsToFloat((int) (this.f32983k >> 32)) - Float.intBitsToFloat((int) (this.f32984l >> 32)));
        if (Math.abs(Float.intBitsToFloat((int) (this.f32983k & 4294967295L))) <= Float.MAX_VALUE && Math.abs(Float.intBitsToFloat((int) (this.f32984l & 4294967295L))) <= Float.MAX_VALUE) {
            fAbs = Math.abs(Float.intBitsToFloat((int) (this.f32983k & 4294967295L)) - Float.intBitsToFloat((int) (this.f32984l & 4294967295L)));
        }
        return (((long) Float.floatToRawIntBits(fAbs2)) << 32) | (((long) Float.floatToRawIntBits(fAbs)) & 4294967295L);
    }

    @Override // androidx.compose.ui.graphics.f5
    @qd.l
    public Shader d(long j10) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (Float.intBitsToFloat((int) (this.f32983k >> 32)) == Float.POSITIVE_INFINITY ? j10 >> 32 : this.f32983k >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (Float.intBitsToFloat((int) (this.f32983k & 4294967295L)) == Float.POSITIVE_INFINITY ? j10 & 4294967295L : this.f32983k & 4294967295L));
        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (Float.intBitsToFloat((int) (this.f32984l >> 32)) == Float.POSITIVE_INFINITY ? j10 >> 32 : this.f32984l >> 32));
        float fIntBitsToFloat4 = Float.intBitsToFloat((int) (Float.intBitsToFloat((int) (this.f32984l & 4294967295L)) == Float.POSITIVE_INFINITY ? j10 & 4294967295L : this.f32984l & 4294967295L));
        return h1.c((((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L), (((long) Float.floatToRawIntBits(fIntBitsToFloat3)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat4)) & 4294967295L), this.f32981i, this.f32982j, this.f32985m);
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u3)) {
            return false;
        }
        u3 u3Var = (u3) obj;
        return Intrinsics.g(this.f32981i, u3Var.f32981i) && Intrinsics.g(this.f32982j, u3Var.f32982j) && o0.g.l(this.f32983k, u3Var.f32983k) && o0.g.l(this.f32984l, u3Var.f32984l) && this.f32985m == u3Var.f32985m;
    }

    @qd.l
    public final List<h2> h() {
        return this.f32981i;
    }

    public int hashCode() {
        int iHashCode = this.f32981i.hashCode() * 31;
        List<Float> list = this.f32982j;
        return Integer.hashCode(this.f32985m) + androidx.compose.foundation.h4.a(this.f32984l, androidx.compose.foundation.h4.a(this.f32983k, (iHashCode + (list != null ? list.hashCode() : 0)) * 31, 31), 31);
    }

    public final long i() {
        return this.f32984l;
    }

    public final long j() {
        return this.f32983k;
    }

    @qd.m
    public final List<Float> k() {
        return this.f32982j;
    }

    public final int l() {
        return this.f32985m;
    }

    @qd.l
    public String toString() {
        String str;
        String str2 = "";
        if (((((this.f32983k & o0.d.f114478c) ^ o0.d.f114478c) - o0.d.f114482g) & (-9223372034707292160L)) == 0) {
            str = "start=" + ((Object) o0.g.z(this.f32983k)) + ", ";
        } else {
            str = "";
        }
        if ((((o0.d.f114478c ^ (this.f32984l & o0.d.f114478c)) - o0.d.f114482g) & (-9223372034707292160L)) == 0) {
            str2 = "end=" + ((Object) o0.g.z(this.f32984l)) + ", ";
        }
        return "LinearGradient(colors=" + this.f32981i + ", stops=" + this.f32982j + ", " + str + str2 + "tileMode=" + ((Object) q5.j(this.f32985m)) + ')';
    }

    private u3(List<h2> list, List<Float> list2, long j10, long j11, int i10) {
        this.f32981i = list;
        this.f32982j = list2;
        this.f32983k = j10;
        this.f32984l = j11;
        this.f32985m = i10;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public u3(List list, List list2, long j10, long j11, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        int iA;
        List list3 = (i11 & 2) != 0 ? null : list2;
        if ((i11 & 16) != 0) {
            q5.f32866b.getClass();
            iA = q5.a();
        } else {
            iA = i10;
        }
        this(list, list3, j10, j11, iA);
    }
}