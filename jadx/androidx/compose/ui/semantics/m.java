package androidx.compose.ui.semantics;

import androidx.compose.runtime.internal.y0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: SemanticsProperties.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\f\b\u0007\u0018\u0000 \u001b2\u00020\u0001:\u0001\u0013B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001a\u001a\u0004\b\u001b\u0010\u000f¨\u0006\u001c"}, d2 = {"Landroidx/compose/ui/semantics/m;", "", "", "current", "Lkotlin/ranges/ClosedFloatingPointRange;", "range", "", "steps", "<init>", "(FLkotlin/ranges/ClosedFloatingPointRange;I)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "a", "F", "b", "()F", "Lkotlin/ranges/ClosedFloatingPointRange;", "c", "()Lkotlin/ranges/ClosedFloatingPointRange;", "I", "d", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 1)
@SourceDebugExtension({"SMAP\nSemanticsProperties.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SemanticsProperties.kt\nandroidx/compose/ui/semantics/ProgressBarRangeInfo\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1714:1\n1#2:1715\n*E\n"})
public final class m {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f35983e = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f35985a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final ClosedFloatingPointRange<Float> f35986b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f35987c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    public static final a f35982d = new a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private static final m f35984f = new m(0.0f, RangesKt.e(0.0f, 0.0f), 0, 4, null);

    /* JADX INFO: compiled from: SemanticsProperties.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/compose/ui/semantics/m$a;", "", "<init>", "()V", "Landroidx/compose/ui/semantics/m;", "Indeterminate", "Landroidx/compose/ui/semantics/m;", "a", "()Landroidx/compose/ui/semantics/m;", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        @qd.l
        public final m a() {
            return m.f35984f;
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public m(float f10, @qd.l ClosedFloatingPointRange<Float> closedFloatingPointRange, int i10) {
        this.f35985a = f10;
        this.f35986b = closedFloatingPointRange;
        this.f35987c = i10;
        if (Float.isNaN(f10)) {
            throw new IllegalArgumentException("current must not be NaN");
        }
    }

    public final float b() {
        return this.f35985a;
    }

    @qd.l
    public final ClosedFloatingPointRange<Float> c() {
        return this.f35986b;
    }

    public final int d() {
        return this.f35987c;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return this.f35985a == mVar.f35985a && Intrinsics.g(this.f35986b, mVar.f35986b) && this.f35987c == mVar.f35987c;
    }

    public int hashCode() {
        return ((this.f35986b.hashCode() + (Float.hashCode(this.f35985a) * 31)) * 31) + this.f35987c;
    }

    @qd.l
    public String toString() {
        StringBuilder sb2 = new StringBuilder("ProgressBarRangeInfo(current=");
        sb2.append(this.f35985a);
        sb2.append(", range=");
        sb2.append(this.f35986b);
        sb2.append(", steps=");
        return androidx.collection.j0.a(sb2, this.f35987c, ')');
    }

    public /* synthetic */ m(float f10, ClosedFloatingPointRange closedFloatingPointRange, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(f10, closedFloatingPointRange, (i11 & 4) != 0 ? 0 : i10);
    }
}