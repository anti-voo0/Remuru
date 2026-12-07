package androidx.compose.runtime.composer.gapbuffer;

import androidx.compose.runtime.internal.y0;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: SlotTable.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0016\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J,\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0006H\u0082\b¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0086\u0002¢\u0006\u0004\b\f\u0010\rJ \u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u000bH\u0086\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0014\u0010\u0013J\u001d\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0004¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0016\u0010\u001d\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u001cR\u0016\u0010\u001f\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001cR\u0016\u0010\"\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010!R\u0011\u0010$\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u001e\u0010#¨\u0006%"}, d2 = {"Landroidx/compose/runtime/composer/gapbuffer/c;", "", "<init>", "()V", "", "index", "Lkotlin/Function1;", "", "valueSelector", "c", "(ILkotlin/jvm/functions/Function1;)I", "", "a", "(I)Z", "value", "", "f", "(IZ)V", "e", "(I)I", "d", "start", "end", "g", "(II)V", "", "toString", "()Ljava/lang/String;", "J", "first", "b", "second", "", "[J", "others", "()I", "size", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
@SourceDebugExtension({"SMAP\nSlotTable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SlotTable.kt\nandroidx/compose/runtime/composer/gapbuffer/BitVector\n+ 2 SlotTable.kt\nandroidx/compose/runtime/composer/gapbuffer/SlotTableKt\n*L\n1#1,4244:1\n3778#1,5:4248\n3783#1,27:4254\n3778#1,5:4281\n3783#1,27:4287\n4088#2:4245\n4088#2:4246\n4088#2:4247\n3858#2:4253\n3858#2:4286\n3858#2:4314\n3858#2:4315\n3858#2:4316\n4088#2:4317\n4088#2:4318\n*S KotlinDebug\n*F\n+ 1 SlotTable.kt\nandroidx/compose/runtime/composer/gapbuffer/BitVector\n*L\n3768#1:4248,5\n3768#1:4254,27\n3770#1:4281,5\n3770#1:4287,27\n3745#1:4245\n3751#1:4246\n3765#1:4247\n3768#1:4253\n3770#1:4286\n3782#1:4314\n3788#1:4315\n3805#1:4316\n3822#1:4317\n3833#1:4318\n*E\n"})
public final class c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f29610d = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f29611a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f29612b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private long[] f29613c = p.f29802a;

    private final int c(int i10, Function1<? super Long, Long> function1) {
        int iNumberOfTrailingZeros;
        if (i10 < 64 && (iNumberOfTrailingZeros = Long.numberOfTrailingZeros((function1.invoke(Long.valueOf(this.f29611a)).longValue() >>> i10) << i10)) < 64) {
            return iNumberOfTrailingZeros;
        }
        if (i10 < 128) {
            int i11 = i10 - 64;
            int iNumberOfTrailingZeros2 = Long.numberOfTrailingZeros((function1.invoke(Long.valueOf(this.f29612b)).longValue() >>> i11) << i11);
            if (iNumberOfTrailingZeros2 < 64) {
                return iNumberOfTrailingZeros2 + 64;
            }
        }
        int iMax = Math.max(i10, 128);
        int i12 = (iMax / 64) - 2;
        long[] jArr = this.f29613c;
        int length = jArr.length;
        for (int i13 = i12; i13 < length; i13++) {
            long jLongValue = function1.invoke(Long.valueOf(jArr[i13])).longValue();
            if (i13 == i12) {
                int i14 = iMax % 64;
                jLongValue = (jLongValue >>> i14) << i14;
            }
            int iNumberOfTrailingZeros3 = Long.numberOfTrailingZeros(jLongValue);
            if (iNumberOfTrailingZeros3 < 64) {
                return b.a(i13, 64, 128, iNumberOfTrailingZeros3);
            }
        }
        return Integer.MAX_VALUE;
    }

    public final boolean a(int i10) {
        int i11;
        if (i10 < 64) {
            return ((1 << i10) & this.f29611a) != 0;
        }
        if (i10 < 128) {
            return ((1 << (i10 - 64)) & this.f29612b) != 0;
        }
        long[] jArr = this.f29613c;
        int length = jArr.length;
        if (length != 0 && (i10 / 64) - 2 < length) {
            return ((1 << (i10 % 64)) & jArr[i11]) != 0;
        }
        return false;
    }

    public final int b() {
        return (this.f29613c.length + 2) * 64;
    }

    public final int d(int i10) {
        int iNumberOfTrailingZeros;
        if (i10 < 64 && (iNumberOfTrailingZeros = Long.numberOfTrailingZeros(((~this.f29611a) >>> i10) << i10)) < 64) {
            return iNumberOfTrailingZeros;
        }
        if (i10 < 128) {
            int i11 = i10 - 64;
            int iNumberOfTrailingZeros2 = Long.numberOfTrailingZeros(((~this.f29612b) >>> i11) << i11);
            if (iNumberOfTrailingZeros2 < 64) {
                return iNumberOfTrailingZeros2 + 64;
            }
        }
        int iMax = Math.max(i10, 128);
        int i12 = (iMax / 64) - 2;
        long[] jArr = this.f29613c;
        int length = jArr.length;
        for (int i13 = i12; i13 < length; i13++) {
            long j10 = ~jArr[i13];
            if (i13 == i12) {
                int i14 = iMax % 64;
                j10 = (j10 >>> i14) << i14;
            }
            int iNumberOfTrailingZeros3 = Long.numberOfTrailingZeros(j10);
            if (iNumberOfTrailingZeros3 < 64) {
                return b.a(i13, 64, 128, iNumberOfTrailingZeros3);
            }
        }
        return Integer.MAX_VALUE;
    }

    public final int e(int i10) {
        int iNumberOfTrailingZeros;
        if (i10 < 64 && (iNumberOfTrailingZeros = Long.numberOfTrailingZeros((this.f29611a >>> i10) << i10)) < 64) {
            return iNumberOfTrailingZeros;
        }
        if (i10 < 128) {
            int i11 = i10 - 64;
            int iNumberOfTrailingZeros2 = Long.numberOfTrailingZeros((this.f29612b >>> i11) << i11);
            if (iNumberOfTrailingZeros2 < 64) {
                return iNumberOfTrailingZeros2 + 64;
            }
        }
        int iMax = Math.max(i10, 128);
        int i12 = (iMax / 64) - 2;
        long[] jArr = this.f29613c;
        int length = jArr.length;
        for (int i13 = i12; i13 < length; i13++) {
            long j10 = jArr[i13];
            if (i13 == i12) {
                int i14 = iMax % 64;
                j10 = (j10 >>> i14) << i14;
            }
            int iNumberOfTrailingZeros3 = Long.numberOfTrailingZeros(j10);
            if (iNumberOfTrailingZeros3 < 64) {
                return b.a(i13, 64, 128, iNumberOfTrailingZeros3);
            }
        }
        return Integer.MAX_VALUE;
    }

    public final void f(int i10, boolean z10) {
        if (i10 < 64) {
            this.f29611a = ((z10 ? 1L : 0L) << i10) | ((~(1 << i10)) & this.f29611a);
            return;
        }
        if (i10 < 128) {
            this.f29612b = ((z10 ? 1L : 0L) << i10) | ((~(1 << (i10 - 64))) & this.f29612b);
            return;
        }
        int i11 = i10 / 64;
        int i12 = i11 - 2;
        int i13 = i10 % 64;
        long j10 = 1 << i13;
        long[] jArrCopyOf = this.f29613c;
        if (i12 >= jArrCopyOf.length) {
            jArrCopyOf = Arrays.copyOf(jArrCopyOf, i11 - 1);
            Intrinsics.o(jArrCopyOf, "copyOf(...)");
            this.f29613c = jArrCopyOf;
        }
        jArrCopyOf[i12] = ((z10 ? 1L : 0L) << i13) | ((~j10) & jArrCopyOf[i12]);
    }

    public final void g(int i10, int i11) {
        long j10 = i10 < i11 ? -1L : 0L;
        this.f29611a = (((((long) (i10 < 64 ? 1 : 0)) * j10) >>> (64 - (Math.min(64, i11) - i10))) << i10) | this.f29611a;
        if (i11 > 64) {
            int iMax = Math.max(i10, 64);
            this.f29612b = (((j10 * ((long) (iMax < 128 ? 1 : 0))) >>> (128 - (Math.min(128, i11) - iMax))) << iMax) | this.f29612b;
            if (i11 > 128) {
                for (int iMax2 = Math.max(iMax, 128); iMax2 < i11; iMax2++) {
                    f(iMax2, true);
                }
            }
        }
    }

    @qd.l
    public String toString() {
        StringBuilder sb2 = new StringBuilder("BitVector [");
        int iB = b();
        boolean z10 = true;
        for (int i10 = 0; i10 < iB; i10++) {
            if (a(i10)) {
                if (!z10) {
                    sb2.append(", ");
                }
                sb2.append(i10);
                z10 = false;
            }
        }
        sb2.append(']');
        return sb2.toString();
    }
}