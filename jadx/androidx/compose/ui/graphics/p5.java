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
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B1\b\u0000\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005¢\u0006\u0004\b\n\u0010\u000bJ\u001b\u0010\u0010\u001a\u00060\u000ej\u0002`\u000f2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0096\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ#\u0010\u001e\u001a\u0004\u0018\u00010\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u001d\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001e\u0010\u001fR\u001a\u0010\u0004\u001a\u00020\u00038\u0000X\u0080\u0004¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b \u0010&R\"\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b'\u0010%\u001a\u0004\b$\u0010&¨\u0006("}, d2 = {"Landroidx/compose/ui/graphics/p5;", "Landroidx/compose/ui/graphics/f5;", "Landroidx/compose/ui/graphics/p3;", "Lo0/g;", "center", "", "Landroidx/compose/ui/graphics/h2;", "colors", "", "stops", "<init>", "(JLjava/util/List;Ljava/util/List;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "Lo0/n;", "size", "Landroid/graphics/Shader;", "Landroidx/compose/ui/graphics/Shader;", "d", "(J)Landroid/graphics/Shader;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "t", "b", "(Ljava/lang/Object;F)Ljava/lang/Object;", "i", "J", "h", "()J", "j", "Ljava/util/List;", "()Ljava/util/List;", "k", "ui-graphics"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBrush.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Brush.kt\nandroidx/compose/ui/graphics/SweepGradient\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 3 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 6 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 7 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,872:1\n278#2:873\n30#2:882\n273#2:886\n65#3:874\n69#3:878\n60#4:875\n70#4:879\n53#4,3:883\n23#5:876\n23#5:880\n57#6:877\n61#6:881\n151#7,2:887\n35#7,5:889\n153#7:894\n*S KotlinDebug\n*F\n+ 1 Brush.kt\nandroidx/compose/ui/graphics/SweepGradient\n*L\n754#1:873\n757#1:882\n785#1:886\n758#1:874\n759#1:878\n758#1:875\n759#1:879\n757#1:883,3\n758#1:876\n759#1:880\n758#1:877\n759#1:881\n798#1:887,2\n798#1:889,5\n798#1:894\n*E\n"})
public final class p5 extends f5 implements p3 {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f32829l = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final long f32830i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.l
    private final List<h2> f32831j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.m
    private final List<Float> f32832k;

    public /* synthetic */ p5(long j10, List list, List list2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, list, (i10 & 4) != 0 ? null : list2);
    }

    @Override // androidx.compose.ui.graphics.p3
    @qd.m
    public Object b(@qd.m Object obj, float f10) {
        if (obj == null) {
            h2.f32494b.getClass();
            obj = new l5(h2.j(), null);
        }
        if (obj instanceof l5) {
            long j10 = this.f32830i;
            List<h2> list = this.f32831j;
            ArrayList arrayList = new ArrayList(list.size());
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                list.get(i10).getClass();
                arrayList.add(h2.n(((l5) obj).d()));
            }
            obj = new p5(j10, arrayList, this.f32832k);
        }
        if (!(obj instanceof p5)) {
            return null;
        }
        p5 p5Var = (p5) obj;
        return new p5(o0.h.h(this.f32830i, p5Var.f32830i, f10), y1.b(this.f32831j, p5Var.f32831j, f10), y1.d(this.f32832k, p5Var.f32832k, f10));
    }

    @Override // androidx.compose.ui.graphics.f5
    @qd.l
    public Shader d(long j10) {
        long jFloatToRawIntBits;
        long j11 = this.f32830i;
        if ((9223372034707292159L & j11) == o0.d.f114479d) {
            jFloatToRawIntBits = o0.o.b(j10);
        } else {
            float fIntBitsToFloat = Float.intBitsToFloat((int) (Float.intBitsToFloat((int) (j11 >> 32)) == Float.POSITIVE_INFINITY ? j10 >> 32 : this.f32830i >> 32));
            if (Float.intBitsToFloat((int) (this.f32830i & 4294967295L)) != Float.POSITIVE_INFINITY) {
                j10 = this.f32830i;
            }
            float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j10 & 4294967295L));
            jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32);
        }
        return h1.e(jFloatToRawIntBits, this.f32831j, this.f32832k);
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p5)) {
            return false;
        }
        p5 p5Var = (p5) obj;
        return o0.g.l(this.f32830i, p5Var.f32830i) && Intrinsics.g(this.f32831j, p5Var.f32831j) && Intrinsics.g(this.f32832k, p5Var.f32832k);
    }

    public final long h() {
        return this.f32830i;
    }

    public int hashCode() {
        int iA = androidx.compose.foundation.layout.c5.a(this.f32831j, Long.hashCode(this.f32830i) * 31, 31);
        List<Float> list = this.f32832k;
        return iA + (list != null ? list.hashCode() : 0);
    }

    @qd.l
    public final List<h2> i() {
        return this.f32831j;
    }

    @qd.m
    public final List<Float> j() {
        return this.f32832k;
    }

    @qd.l
    public String toString() {
        String str;
        if ((this.f32830i & 9223372034707292159L) != o0.d.f114479d) {
            str = "center=" + ((Object) o0.g.z(this.f32830i)) + ", ";
        } else {
            str = "";
        }
        StringBuilder sbA = androidx.appcompat.view.g.a("SweepGradient(", str, "colors=");
        sbA.append(this.f32831j);
        sbA.append(", stops=");
        sbA.append(this.f32832k);
        sbA.append(')');
        return sbA.toString();
    }

    public /* synthetic */ p5(long j10, List list, List list2, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, list, list2);
    }

    private p5(long j10, List<h2> list, List<Float> list2) {
        this.f32830i = j10;
        this.f32831j = list;
        this.f32832k = list2;
    }
}