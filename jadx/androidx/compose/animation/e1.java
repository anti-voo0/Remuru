package androidx.compose.animation;

import androidx.camera.core.impl.r3;
import kotlin.Metadata;
import kotlin.ULong;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: LookaheadAnimationVisualDebugConfig.kt */
/* JADX INFO: loaded from: classes.dex */
@s0
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\b\u0001\u0018\u00002\u00020\u0001B9\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\f\u001a\u00020\u00022\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0019\u001a\u0004\b\u0014\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0019\u001a\u0004\b\u001b\u0010\u001aR\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0015\u001a\u0004\b\u001c\u0010\u0017¨\u0006\u001d"}, d2 = {"Landroidx/compose/animation/e1;", "", "", "isEnabled", "Landroidx/compose/ui/graphics/h2;", "overlayColor", "multipleMatchesColor", "unmatchedElementColor", "isShowKeyLabelEnabled", "<init>", "(ZJJJZLkotlin/jvm/internal/DefaultConstructorMarker;)V", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "a", "Z", "d", "()Z", "b", "J", "()J", "c", "e", "animation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
public final class e1 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f7094f = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f7095a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f7096b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f7097c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f7098d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f7099e;

    public /* synthetic */ e1(boolean z10, long j10, long j11, long j12, boolean z11, DefaultConstructorMarker defaultConstructorMarker) {
        this(z10, j10, j11, j12, z11);
    }

    public final long a() {
        return this.f7097c;
    }

    public final long b() {
        return this.f7096b;
    }

    public final long c() {
        return this.f7098d;
    }

    public final boolean d() {
        return this.f7095a;
    }

    public final boolean e() {
        return this.f7099e;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e1)) {
            return false;
        }
        e1 e1Var = (e1) obj;
        return this.f7095a == e1Var.f7095a && androidx.compose.ui.graphics.h2.y(this.f7096b, e1Var.f7096b) && ULong.o(this.f7097c, e1Var.f7097c) && ULong.o(this.f7098d, e1Var.f7098d) && this.f7099e == e1Var.f7099e;
    }

    public int hashCode() {
        return Boolean.hashCode(this.f7099e) + d1.a(this.f7098d, d1.a(this.f7097c, (androidx.compose.ui.graphics.h2.K(this.f7096b) + (Boolean.hashCode(this.f7095a) * 31)) * 31, 31), 31);
    }

    @qd.l
    public String toString() {
        StringBuilder sb2 = new StringBuilder("LookaheadAnimationVisualDebugConfig(isEnabled=");
        sb2.append(this.f7095a);
        sb2.append(", overlayColor=");
        c1.a(this.f7096b, sb2, ", multipleMatchesColor=");
        c1.a(this.f7097c, sb2, ", unmatchedElementColor=");
        c1.a(this.f7098d, sb2, ", isShowKeyLabelEnabled=");
        return r3.a(sb2, this.f7099e, ')');
    }

    private e1(boolean z10, long j10, long j11, long j12, boolean z11) {
        this.f7095a = z10;
        this.f7096b = j10;
        this.f7097c = j11;
        this.f7098d = j12;
        this.f7099e = z11;
    }

    public /* synthetic */ e1(boolean z10, long j10, long j11, long j12, boolean z11, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? true : z10, (i10 & 2) != 0 ? androidx.compose.ui.graphics.j2.d(2150934611L) : j10, (i10 & 4) != 0 ? androidx.compose.ui.graphics.j2.d(4293542709L) : j11, (i10 & 8) != 0 ? androidx.compose.ui.graphics.j2.d(4288323750L) : j12, (i10 & 16) != 0 ? false : z11);
    }
}