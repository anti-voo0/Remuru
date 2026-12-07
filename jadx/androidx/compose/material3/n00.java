package androidx.compose.material3;

import java.util.Arrays;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Slider.kt */
/* JADX INFO: loaded from: classes.dex */
@androidx.compose.runtime.a9
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0014\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000f\b\u0007\u0018\u00002\u00020\u0001B!\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR7\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028F@@X\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013\"\u0004\b\u0014\u0010\u0015R+\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u00058F@@X\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0017\u0010\u0012\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, d2 = {"Landroidx/compose/material3/n00;", "", "Lkotlin/ranges/ClosedFloatingPointRange;", "", "initialActiveRange", "", "initialTickFractions", "<init>", "(Lkotlin/ranges/ClosedFloatingPointRange;[F)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "<set-?>", "a", "Landroidx/compose/runtime/e5;", "()Lkotlin/ranges/ClosedFloatingPointRange;", "c", "(Lkotlin/ranges/ClosedFloatingPointRange;)V", "activeRange", "b", "()[F", "d", "([F)V", "tickFractions", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Deprecated(message = "Not necessary with the introduction of Slider state")
@SourceDebugExtension({"SMAP\nSlider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Slider.kt\nandroidx/compose/material3/SliderPositions\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,3223:1\n85#2:3224\n117#2,2:3225\n85#2:3227\n117#2,2:3228\n*S KotlinDebug\n*F\n+ 1 Slider.kt\nandroidx/compose/material3/SliderPositions\n*L\n2686#1:3224\n2686#1:3225,2\n2694#1:3227\n2694#1:3228,2\n*E\n"})
public final class n00 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f25069c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.e5 f25070a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.e5 f25071b;

    /* JADX WARN: Multi-variable type inference failed */
    public n00() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    @qd.l
    public final ClosedFloatingPointRange<Float> a() {
        return (ClosedFloatingPointRange) this.f25070a.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @qd.l
    public final float[] b() {
        return (float[]) this.f25071b.getValue();
    }

    public final void c(@qd.l ClosedFloatingPointRange<Float> closedFloatingPointRange) {
        this.f25070a.setValue(closedFloatingPointRange);
    }

    public final void d(@qd.l float[] fArr) {
        this.f25071b.setValue(fArr);
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n00)) {
            return false;
        }
        n00 n00Var = (n00) obj;
        return Intrinsics.g(a(), n00Var.a()) && Arrays.equals(b(), n00Var.b());
    }

    public int hashCode() {
        return Arrays.hashCode(b()) + (a().hashCode() * 31);
    }

    public n00(@qd.l ClosedFloatingPointRange<Float> closedFloatingPointRange, @qd.l float[] fArr) {
        this.f25070a = androidx.compose.runtime.y8.g(closedFloatingPointRange, null, 2, null);
        this.f25071b = androidx.compose.runtime.y8.g(fArr, null, 2, null);
    }

    public /* synthetic */ n00(ClosedFloatingPointRange closedFloatingPointRange, float[] fArr, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? RangesKt.e(0.0f, 1.0f) : closedFloatingPointRange, (i10 & 2) != 0 ? new float[0] : fArr);
    }
}