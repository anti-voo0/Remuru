package androidx.compose.foundation.gestures;

import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: DifferentialVelocityTracker.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u000f¨\u0006\u0012"}, d2 = {"Landroidx/compose/foundation/gestures/a1;", "", "<init>", "()V", "", "timeMillis", "Lo0/g;", "delta", "", "a", "(JJ)V", "Landroidx/compose/ui/unit/d0;", "b", "()J", "Lt0/g;", "Lt0/g;", "xVelocityTracker", "yVelocityTracker", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nDifferentialVelocityTracker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DifferentialVelocityTracker.kt\nandroidx/compose/foundation/gestures/DifferentialVelocityTracker\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,38:1\n65#2:39\n69#2:42\n60#3:40\n70#3:43\n23#4:41\n23#4:44\n*S KotlinDebug\n*F\n+ 1 DifferentialVelocityTracker.kt\nandroidx/compose/foundation/gestures/DifferentialVelocityTracker\n*L\n28#1:39\n29#1:42\n28#1:40\n29#1:43\n28#1:41\n29#1:44\n*E\n"})
public final class a1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f8251c = t0.g.f118590i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final t0.g f8252a = new t0.g(true);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final t0.g f8253b = new t0.g(true);

    public final void a(long j10, long j11) {
        this.f8252a.a(j10, Float.intBitsToFloat((int) (j11 >> 32)));
        this.f8253b.a(j10, Float.intBitsToFloat((int) (j11 & 4294967295L)));
    }

    public final long b() {
        return androidx.compose.ui.unit.e0.a(this.f8252a.d(Float.MAX_VALUE), this.f8253b.d(Float.MAX_VALUE));
    }
}