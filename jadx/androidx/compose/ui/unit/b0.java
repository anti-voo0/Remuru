package androidx.compose.ui.unit;

import androidx.compose.runtime.a9;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: TextUnit.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u001c\u001a\u001d\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a\"\u0010\t\u001a\u00020\u0004*\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0007H\u0086\b¢\u0006\u0004\b\t\u0010\n\u001a\u001c\u0010\f\u001a\u00020\u0004*\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u0004H\u0087\n¢\u0006\u0004\b\f\u0010\u0006\u001a\u001c\u0010\u000e\u001a\u00020\u0004*\u00020\r2\u0006\u0010\u000b\u001a\u00020\u0004H\u0087\n¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u001c\u0010\u0011\u001a\u00020\u0004*\u00020\u00102\u0006\u0010\u000b\u001a\u00020\u0004H\u0087\n¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u001f\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u001f\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u001a\u0010\u001b\u001a'\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u001c\u0010\u001d\u001a'\u0010!\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u0000H\u0007¢\u0006\u0004\b!\u0010\"\"\u0014\u0010$\u001a\u00020\u00138\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010#\"\u0014\u0010%\u001a\u00020\u00138\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0018\u0010#\"\u0014\u0010&\u001a\u00020\u00138\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001a\u0010#\"\u0014\u0010'\u001a\u00020\u00138\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001c\u0010#\"\u001f\u0010,\u001a\u00020(*\u00020\u00048Æ\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b+\u0010\u0019\u001a\u0004\b)\u0010*\"\u001f\u0010/\u001a\u00020(*\u00020\u00048Æ\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b.\u0010\u0019\u001a\u0004\b-\u0010*\"\u001e\u00104\u001a\u00020\u0004*\u00020\u00008FX\u0087\u0004¢\u0006\f\u0012\u0004\b2\u00103\u001a\u0004\b0\u00101\"\u001e\u00107\u001a\u00020\u0004*\u00020\u00008FX\u0087\u0004¢\u0006\f\u0012\u0004\b6\u00103\u001a\u0004\b5\u00101\"\u001e\u00104\u001a\u00020\u0004*\u00020\r8FX\u0087\u0004¢\u0006\f\u0012\u0004\b:\u0010;\u001a\u0004\b8\u00109\"\u001e\u00107\u001a\u00020\u0004*\u00020\r8FX\u0087\u0004¢\u0006\f\u0012\u0004\b=\u0010;\u001a\u0004\b<\u00109\"\u001e\u00104\u001a\u00020\u0004*\u00020\u00108FX\u0087\u0004¢\u0006\f\u0012\u0004\b@\u0010A\u001a\u0004\b>\u0010?\"\u001e\u00107\u001a\u00020\u0004*\u00020\u00108FX\u0087\u0004¢\u0006\f\u0012\u0004\bC\u0010A\u001a\u0004\bB\u0010?¨\u0006D"}, d2 = {"", "value", "Landroidx/compose/ui/unit/c0;", "type", "Landroidx/compose/ui/unit/a0;", "a", "(FJ)J", "Lkotlin/Function0;", "block", "w", "(JLkotlin/jvm/functions/Function0;)J", "other", "y", "", "x", "(DJ)J", "", "z", "(IJ)J", "", "unitType", "v", "(JF)J", "", "b", "(J)V", "c", "(JJ)V", "d", "(JJJ)V", "start", "stop", "fraction", "u", "(JJF)J", "J", "UNIT_MASK", "UNIT_TYPE_UNSPECIFIED", "UNIT_TYPE_SP", "UNIT_TYPE_EM", "", "q", "(J)Z", "r", "isSpecified", "s", "t", "isUnspecified", "l", "(F)J", "o", "(F)V", "sp", "f", "i", "em", "k", "(D)J", "n", "(D)V", "e", "h", "m", "(I)J", "p", "(I)V", "g", "j", "ui-unit"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTextUnit.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextUnit.kt\nandroidx/compose/ui/unit/TextUnitKt\n+ 2 InlineClassHelper.kt\nandroidx/compose/ui/unit/InlineClassHelperKt\n*L\n1#1,371:1\n252#1:372\n247#1,6:373\n252#1:379\n252#1:384\n252#1:393\n38#2,4:380\n38#2,4:385\n38#2,4:389\n38#2,4:394\n38#2,4:398\n*S KotlinDebug\n*F\n+ 1 TextUnit.kt\nandroidx/compose/ui/unit/TextUnitKt\n*L\n247#1:372\n258#1:373,6\n332#1:379\n337#1:384\n345#1:393\n332#1:380,4\n337#1:385,4\n340#1:389,4\n345#1:394,4\n348#1:398,4\n*E\n"})
public final class b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final long f37200a = 1095216660480L;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final long f37201b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final long f37202c = 4294967296L;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final long f37203d = 8589934592L;

    public static final long a(float f10, long j10) {
        return v(j10, f10);
    }

    @PublishedApi
    public static final void b(long j10) {
        if (a0.l(j10) == 0) {
            q.c("Cannot perform operation for Unspecified type.");
        }
    }

    @PublishedApi
    public static final void c(long j10, long j11) {
        if (!((a0.l(j10) == 0 || (f37200a & j11) == 0) ? false : true)) {
            q.c("Cannot perform operation for Unspecified type.");
        }
        if (c0.g(a0.m(j10), a0.m(j11))) {
            return;
        }
        q.c("Cannot perform operation for " + ((Object) c0.i(a0.m(j10))) + " and " + ((Object) c0.i(a0.m(j11))));
    }

    @PublishedApi
    public static final void d(long j10, long j11, long j12) {
        boolean z10 = false;
        if (!((a0.l(j10) == 0 || (j11 & f37200a) == 0 || (f37200a & j12) == 0) ? false : true)) {
            q.c("Cannot perform operation for Unspecified type.");
        }
        if (c0.g(a0.m(j10), a0.m(j11)) && c0.g(a0.m(j11), a0.m(j12))) {
            z10 = true;
        }
        if (z10) {
            return;
        }
        q.c("Cannot perform operation for " + ((Object) c0.i(a0.m(j10))) + " and " + ((Object) c0.i(a0.m(j11))));
    }

    public static final long e(double d10) {
        return v(f37203d, (float) d10);
    }

    public static final long f(float f10) {
        return v(f37203d, f10);
    }

    public static final long g(int i10) {
        return v(f37203d, i10);
    }

    @a9
    public static /* synthetic */ void h(double d10) {
    }

    @a9
    public static /* synthetic */ void i(float f10) {
    }

    @a9
    public static /* synthetic */ void j(int i10) {
    }

    public static final long k(double d10) {
        return v(f37202c, (float) d10);
    }

    public static final long l(float f10) {
        return v(f37202c, f10);
    }

    public static final long m(int i10) {
        return v(f37202c, i10);
    }

    @a9
    public static /* synthetic */ void n(double d10) {
    }

    @a9
    public static /* synthetic */ void o(float f10) {
    }

    @a9
    public static /* synthetic */ void p(int i10) {
    }

    public static final boolean q(long j10) {
        return !(a0.l(j10) == 0);
    }

    @a9
    public static /* synthetic */ void r(long j10) {
    }

    public static final boolean s(long j10) {
        return a0.l(j10) == 0;
    }

    @a9
    public static /* synthetic */ void t(long j10) {
    }

    @a9
    public static final long u(long j10, long j11, float f10) {
        c(j10, j11);
        return v(f37200a & j10, androidx.compose.ui.util.f.r(a0.n(j10), a0.n(j11), f10));
    }

    @PublishedApi
    public static final long v(long j10, float f10) {
        long jFloatToRawIntBits = j10 | (((long) Float.floatToRawIntBits(f10)) & 4294967295L);
        a0.e(jFloatToRawIntBits);
        return jFloatToRawIntBits;
    }

    public static final long w(long j10, @qd.l Function0<a0> function0) {
        return !((a0.l(j10) > 0L ? 1 : (a0.l(j10) == 0L ? 0 : -1)) == 0) ? j10 : function0.invoke().w();
    }

    @a9
    public static final long x(double d10, long j10) {
        b(j10);
        return v(f37200a & j10, a0.n(j10) * ((float) d10));
    }

    @a9
    public static final long y(float f10, long j10) {
        b(j10);
        return v(f37200a & j10, a0.n(j10) * f10);
    }

    @a9
    public static final long z(int i10, long j10) {
        b(j10);
        return v(f37200a & j10, a0.n(j10) * i10);
    }
}