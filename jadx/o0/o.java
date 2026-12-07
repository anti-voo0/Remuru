package o0;

import androidx.compose.runtime.a9;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Size.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a \u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\u0087\b¢\u0006\u0004\b\u0004\u0010\u0005\u001a\"\u0010\b\u001a\u00020\u0003*\u00020\u00032\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006H\u0086\b¢\u0006\u0004\b\b\u0010\t\u001a'\u0010\r\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\r\u0010\u000e\u001a\u001c\u0010\u0011\u001a\u00020\u0003*\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0003H\u0087\n¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u001c\u0010\u0014\u001a\u00020\u0003*\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u0003H\u0087\n¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u001c\u0010\u0016\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u0003H\u0087\n¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0013\u0010\u0019\u001a\u00020\u0018*\u00020\u0003H\u0007¢\u0006\u0004\b\u0019\u0010\u001a\"\u001f\u0010 \u001a\u00020\u001b*\u00020\u00038Æ\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001c\u0010\u001d\"\u001f\u0010#\u001a\u00020\u001b*\u00020\u00038Æ\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b\"\u0010\u001f\u001a\u0004\b!\u0010\u001d\"\u001e\u0010(\u001a\u00020$*\u00020\u00038FX\u0087\u0004¢\u0006\f\u0012\u0004\b'\u0010\u001f\u001a\u0004\b%\u0010&¨\u0006)"}, d2 = {"", "width", "height", "Lo0/n;", "a", "(FF)J", "Lkotlin/Function0;", "block", "i", "(JLkotlin/jvm/functions/Function0;)J", "start", "stop", "fraction", "h", "(JJF)J", "", "size", "l", "(IJ)J", "", "j", "(DJ)J", "k", "(FJ)J", "Lo0/j;", "m", "(J)Lo0/j;", "", "d", "(J)Z", "e", "(J)V", "isSpecified", "f", "g", "isUnspecified", "Lo0/g;", "b", "(J)J", "c", "center", "ui-geometry"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSize.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n+ 2 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 3 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 4 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n*L\n1#1,187:1\n136#1:191\n53#2,3:188\n60#2:192\n70#2:194\n53#2,3:196\n60#2:199\n70#2:201\n53#2,3:203\n23#3:193\n23#3:195\n23#3:200\n30#4:202\n*S KotlinDebug\n*F\n+ 1 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n*L\n147#1:191\n33#1:188,3\n166#1:192\n167#1:194\n165#1:196,3\n186#1:199\n186#1:201\n186#1:203,3\n166#1:193\n167#1:195\n186#1:200\n186#1:202\n*E\n"})
public final class o {
    @a9
    public static final long a(float f10, float f11) {
        return (((long) Float.floatToRawIntBits(f11)) & 4294967295L) | (Float.floatToRawIntBits(f10) << 32);
    }

    public static final long b(long j10) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j10 >> 32)) / 2.0f;
        return (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j10 & 4294967295L)) / 2.0f)) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32);
    }

    @a9
    public static /* synthetic */ void c(long j10) {
    }

    public static final boolean d(long j10) {
        return j10 != 9205357640488583168L;
    }

    @a9
    public static /* synthetic */ void e(long j10) {
    }

    public static final boolean f(long j10) {
        return j10 == 9205357640488583168L;
    }

    @a9
    public static /* synthetic */ void g(long j10) {
    }

    @a9
    public static final long h(long j10, long j11, float f10) {
        float fR = androidx.compose.ui.util.f.r(Float.intBitsToFloat((int) (j10 >> 32)), Float.intBitsToFloat((int) (j11 >> 32)), f10);
        float fR2 = androidx.compose.ui.util.f.r(Float.intBitsToFloat((int) (j10 & 4294967295L)), Float.intBitsToFloat((int) (j11 & 4294967295L)), f10);
        return (((long) Float.floatToRawIntBits(fR)) << 32) | (((long) Float.floatToRawIntBits(fR2)) & 4294967295L);
    }

    public static final long i(long j10, @qd.l Function0<n> function0) {
        return j10 != 9205357640488583168L ? j10 : ((n) function0.invoke()).y();
    }

    @a9
    public static final long j(double d10, long j10) {
        return n.w(j10, (float) d10);
    }

    @a9
    public static final long k(float f10, long j10) {
        return n.w(j10, f10);
    }

    @a9
    public static final long l(int i10, long j10) {
        return n.w(j10, i10);
    }

    @a9
    @qd.l
    public static final j m(long j10) {
        g.f114490b.getClass();
        return k.c(g.c(), j10);
    }
}