package androidx.compose.animation;

import androidx.compose.runtime.a9;
import androidx.compose.runtime.e5;
import androidx.compose.runtime.y8;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: SharedTransitionStateMachine.kt */
/* JADX INFO: loaded from: classes.dex */
@a9
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0001\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR+\u0010\u0003\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u00028F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR+\u0010\u0005\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00048F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0010\u0010\u000b\u001a\u0004\b\u0010\u0010\r\"\u0004\b\u0011\u0010\u000fR+\u0010\u0006\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00048F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\f\u0010\u000b\u001a\u0004\b\u0012\u0010\r\"\u0004\b\u0013\u0010\u000fR+\u0010\u0015\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00048F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0012\u0010\u000b\u001a\u0004\b\n\u0010\r\"\u0004\b\u0014\u0010\u000f¨\u0006\u0016"}, d2 = {"Landroidx/compose/animation/x2;", "", "Lo0/n;", "size", "Lo0/g;", "initialMfrOffset", "targetStructuralOffset", "<init>", "(JJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "<set-?>", "a", "Landroidx/compose/runtime/e5;", "c", "()J", "g", "(J)V", "b", "f", "d", "h", "e", "currentMfrOffset", "animation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSharedTransitionStateMachine.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SharedTransitionStateMachine.kt\nandroidx/compose/animation/TargetData\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,601:1\n85#2:602\n117#2,2:603\n85#2:605\n117#2,2:606\n85#2:608\n117#2,2:609\n85#2:611\n117#2,2:612\n*S KotlinDebug\n*F\n+ 1 SharedTransitionStateMachine.kt\nandroidx/compose/animation/TargetData\n*L\n555#1:602\n555#1:603,2\n561#1:605\n561#1:606,2\n570#1:608\n570#1:609,2\n580#1:611\n580#1:612,2\n*E\n"})
public final class x2 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f7697e = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final e5 f7698a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final e5 f7699b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final e5 f7700c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final e5 f7701d;

    public /* synthetic */ x2(long j10, long j11, long j12, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, j11, j12);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final long a() {
        return ((o0.g) this.f7701d.getValue()).B();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final long b() {
        return ((o0.g) this.f7699b.getValue()).B();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final long c() {
        return ((o0.n) this.f7698a.getValue()).y();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final long d() {
        return ((o0.g) this.f7700c.getValue()).B();
    }

    public final void e(long j10) {
        this.f7701d.setValue(o0.g.d(j10));
    }

    public final void f(long j10) {
        this.f7699b.setValue(o0.g.d(j10));
    }

    public final void g(long j10) {
        this.f7698a.setValue(o0.n.c(j10));
    }

    public final void h(long j10) {
        this.f7700c.setValue(o0.g.d(j10));
    }

    private x2(long j10, long j11, long j12) {
        this.f7698a = y8.g(o0.n.c(j10), null, 2, null);
        this.f7699b = y8.g(o0.g.d(j11), null, 2, null);
        this.f7700c = y8.g(o0.g.d(j12), null, 2, null);
        this.f7701d = y8.g(o0.g.d(j11), null, 2, null);
    }
}