package androidx.compose.ui.unit;

import androidx.compose.runtime.a9;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: IntOffset.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\u001a \u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\u0087\b¢\u0006\u0004\b\u0004\u0010\u0005\u001a'\u0010\n\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a\u0014\u0010\r\u001a\u00020\f*\u00020\u0003H\u0087\b¢\u0006\u0004\b\r\u0010\u000e\u001a\u001c\u0010\u0010\u001a\u00020\f*\u00020\f2\u0006\u0010\u000f\u001a\u00020\u0003H\u0087\u0002¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u001c\u0010\u0012\u001a\u00020\f*\u00020\f2\u0006\u0010\u000f\u001a\u00020\u0003H\u0087\u0002¢\u0006\u0004\b\u0012\u0010\u0011\u001a\u001c\u0010\u0013\u001a\u00020\f*\u00020\u00032\u0006\u0010\u000f\u001a\u00020\fH\u0087\u0002¢\u0006\u0004\b\u0013\u0010\u0011\u001a\u001c\u0010\u0014\u001a\u00020\f*\u00020\u00032\u0006\u0010\u000f\u001a\u00020\fH\u0087\u0002¢\u0006\u0004\b\u0014\u0010\u0011\u001a\u0013\u0010\u0015\u001a\u00020\u0003*\u00020\fH\u0007¢\u0006\u0004\b\u0015\u0010\u000e¨\u0006\u0016"}, d2 = {"", "x", "y", "Landroidx/compose/ui/unit/r;", "a", "(II)J", "start", "stop", "", "fraction", "b", "(JJF)J", "Lo0/g;", "h", "(J)J", "offset", "e", "(JJ)J", "c", "f", "d", "g", "ui-unit"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nIntOffset.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n+ 2 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 3 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 4 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 5 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,171:1\n80#2:172\n80#2:173\n53#2,3:175\n60#2:179\n70#2:182\n53#2,3:184\n60#2:188\n70#2:191\n53#2,3:193\n60#2:197\n70#2:200\n53#2,3:202\n60#2:206\n70#2:209\n53#2,3:211\n60#2:215\n70#2,11:222\n30#3:174\n30#3:183\n30#3:192\n30#3:201\n30#3:210\n65#4:178\n69#4:181\n65#4:187\n69#4:190\n65#4:196\n69#4:199\n65#4:205\n69#4:208\n65#4:214\n69#4:221\n23#5:180\n23#5:189\n23#5:198\n23#5:207\n23#5,5:216\n*S KotlinDebug\n*F\n+ 1 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n*L\n32#1:172\n156#1:173\n159#1:175,3\n161#1:179\n161#1:182\n161#1:184,3\n163#1:188\n163#1:191\n163#1:193,3\n165#1:197\n165#1:200\n165#1:202,3\n167#1:206\n167#1:209\n167#1:211,3\n170#1:215\n170#1:222,11\n159#1:174\n161#1:183\n163#1:192\n165#1:201\n167#1:210\n161#1:178\n161#1:181\n163#1:187\n163#1:190\n165#1:196\n165#1:199\n167#1:205\n167#1:208\n170#1:214\n170#1:221\n161#1:180\n163#1:189\n165#1:198\n167#1:207\n170#1:216,5\n*E\n"})
public final class s {
    @a9
    public static final long a(int i10, int i11) {
        return (((long) i11) & 4294967295L) | (((long) i10) << 32);
    }

    @a9
    public static final long b(long j10, long j11, float f10) {
        return (((long) androidx.compose.ui.util.f.s((int) (j10 >> 32), (int) (j11 >> 32), f10)) << 32) | (((long) androidx.compose.ui.util.f.s((int) (j10 & 4294967295L), (int) (j11 & 4294967295L), f10)) & 4294967295L);
    }

    @a9
    public static final long c(long j10, long j11) {
        return (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j10 >> 32)) - ((int) (j11 >> 32)))) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j10 & 4294967295L)) - ((int) (j11 & 4294967295L)))) & 4294967295L);
    }

    @a9
    public static final long d(long j10, long j11) {
        return (((long) Float.floatToRawIntBits(((int) (j10 >> 32)) - Float.intBitsToFloat((int) (j11 >> 32)))) << 32) | (((long) Float.floatToRawIntBits(((int) (j10 & 4294967295L)) - Float.intBitsToFloat((int) (j11 & 4294967295L)))) & 4294967295L);
    }

    @a9
    public static final long e(long j10, long j11) {
        return (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j10 >> 32)) + ((int) (j11 >> 32)))) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j10 & 4294967295L)) + ((int) (j11 & 4294967295L)))) & 4294967295L);
    }

    @a9
    public static final long f(long j10, long j11) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j11 >> 32)) + ((int) (j10 >> 32));
        return (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j11 & 4294967295L)) + ((int) (j10 & 4294967295L)))) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32);
    }

    @a9
    public static final long g(long j10) {
        int iRound = Math.round(Float.intBitsToFloat((int) (j10 >> 32)));
        return (((long) Math.round(Float.intBitsToFloat((int) (j10 & 4294967295L)))) & 4294967295L) | (((long) iRound) << 32);
    }

    @a9
    public static final long h(long j10) {
        return (((long) Float.floatToRawIntBits((int) (j10 & 4294967295L))) & 4294967295L) | (Float.floatToRawIntBits((int) (j10 >> 32)) << 32);
    }
}