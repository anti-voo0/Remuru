package androidx.compose.runtime.composer.gapbuffer;

import androidx.collection.y1;
import androidx.compose.runtime.z5;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: SlotTable.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\t\b\u0081@\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\rJ\r\u0010\u000f\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\u0006¢\u0006\u0004\b\u0011\u0010\u0010J\r\u0010\u0012\u001a\u00020\b¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001a\u001a\u00020\u000b2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001c\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\u001d"}, d2 = {"Landroidx/compose/runtime/composer/gapbuffer/j;", "", "Landroidx/collection/y1;", "list", "c", "(Landroidx/collection/y1;)Landroidx/collection/y1;", "", "value", "", "a", "(Landroidx/collection/y1;I)V", "", "h", "(Landroidx/collection/y1;)Z", "i", "j", "(Landroidx/collection/y1;)I", "k", "n", "(Landroidx/collection/y1;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Landroidx/collection/y1;", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@JvmInline
@SourceDebugExtension({"SMAP\nSlotTable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SlotTable.kt\nandroidx/compose/runtime/composer/gapbuffer/PrioritySet\n+ 2 IntList.kt\nandroidx/collection/IntList\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Preconditions.kt\nandroidx/compose/runtime/PreconditionsKt\n+ 5 IntList.kt\nandroidx/collection/IntListKt\n*L\n1#1,4244:1\n366#2:4245\n65#2:4246\n65#2:4247\n363#2:4248\n366#2:4249\n65#2:4250\n366#2:4255\n65#2:4256\n65#2:4257\n65#2:4258\n65#2:4259\n1409#3,4:4251\n58#4,4:4260\n58#4,4:4264\n905#5:4268\n*S KotlinDebug\n*F\n+ 1 SlotTable.kt\nandroidx/compose/runtime/composer/gapbuffer/PrioritySet\n*L\n4150#1:4245\n4150#1:4246\n4152#1:4247\n4167#1:4248\n4169#1:4249\n4175#1:4250\n4182#1:4255\n4185#1:4256\n4187#1:4257\n4188#1:4258\n4219#1:4259\n4175#1:4251,4\n4223#1:4260,4\n4224#1:4264,4\n4146#1:4268\n*E\n"})
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final y1 f29761a;

    private /* synthetic */ j(y1 y1Var) {
        this.f29761a = y1Var;
    }

    public static final void a(y1 y1Var, int i10) {
        if (y1Var.f6066b == 0 || !(y1Var.w(0) == i10 || y1Var.w(y1Var.f6066b - 1) == i10)) {
            int i11 = y1Var.f6066b;
            y1Var.b0(i10);
            while (i11 > 0) {
                int i12 = ((i11 + 1) >>> 1) - 1;
                int iW = y1Var.w(i12);
                if (i10 <= iW) {
                    break;
                }
                y1Var.w0(i11, iW);
                i11 = i12;
            }
            y1Var.w0(i11, i10);
        }
    }

    public static final /* synthetic */ j b(y1 y1Var) {
        return new j(y1Var);
    }

    @qd.l
    public static y1 c(@qd.l y1 y1Var) {
        return y1Var;
    }

    public static y1 d(y1 y1Var, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        return (i10 & 1) != 0 ? new y1(0, 1, null) : y1Var;
    }

    public static boolean e(y1 y1Var, Object obj) {
        return (obj instanceof j) && Intrinsics.g(y1Var, ((j) obj).f29761a);
    }

    public static final boolean f(y1 y1Var, y1 y1Var2) {
        return Intrinsics.g(y1Var, y1Var2);
    }

    public static int g(y1 y1Var) {
        return y1Var.hashCode();
    }

    public static final boolean h(y1 y1Var) {
        return y1Var.f6066b == 0;
    }

    public static final boolean i(y1 y1Var) {
        return y1Var.f6066b != 0;
    }

    public static final int j(y1 y1Var) {
        return y1Var.m();
    }

    public static final int k(y1 y1Var) {
        int iW;
        int i10 = y1Var.f6066b;
        int iW2 = y1Var.w(0);
        while (y1Var.f6066b != 0 && y1Var.w(0) == iW2) {
            y1Var.w0(0, y1Var.V());
            y1Var.s0(y1Var.f6066b - 1);
            int i11 = y1Var.f6066b;
            int i12 = i11 >>> 1;
            int i13 = 0;
            while (i13 < i12) {
                int iW3 = y1Var.w(i13);
                int i14 = (i13 + 1) * 2;
                int i15 = i14 - 1;
                int iW4 = y1Var.w(i15);
                if (i14 >= i11 || (iW = y1Var.w(i14)) <= iW4) {
                    if (iW4 > iW3) {
                        y1Var.w0(i13, iW4);
                        y1Var.w0(i15, iW3);
                        i13 = i15;
                    }
                } else if (iW > iW3) {
                    y1Var.w0(i13, iW);
                    y1Var.w0(i14, iW3);
                    i13 = i14;
                }
            }
        }
        return iW2;
    }

    public static String l(y1 y1Var) {
        return "PrioritySet(list=" + y1Var + ')';
    }

    public static final void n(y1 y1Var) {
        int i10 = y1Var.f6066b;
        int i11 = i10 / 2;
        int i12 = 0;
        while (i12 < i11) {
            int i13 = i12 + 1;
            int i14 = i13 * 2;
            boolean z10 = true;
            if (!(y1Var.w(i12) >= y1Var.w(i14 + (-1)))) {
                z5.e("Check failed.");
            }
            if (i14 < i10 && y1Var.w(i12) < y1Var.w(i14)) {
                z10 = false;
            }
            if (!z10) {
                z5.e("Check failed.");
            }
            i12 = i13;
        }
    }

    public boolean equals(Object obj) {
        return e(this.f29761a, obj);
    }

    public int hashCode() {
        return this.f29761a.hashCode();
    }

    public final /* synthetic */ y1 m() {
        return this.f29761a;
    }

    public String toString() {
        return l(this.f29761a);
    }
}