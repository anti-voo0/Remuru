package androidx.compose.runtime.snapshots;

import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Snapshot.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0012\b'\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\t\b\u0016¢\u0006\u0004\b\u0005\u0010\u0007B\u0011\b\u0017\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0005\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0000H&¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0000H&¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\bH\u0017¢\u0006\u0004\b\u0011\u0010\u0012J\u001b\u0010\u0013\u001a\u00020\u00002\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R&\u0010\u0004\u001a\u00060\u0002j\u0002`\u00038\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u0006R$\u0010\u001d\u001a\u0004\u0018\u00010\u00008\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u001a\u001a\u0004\b\u001b\u0010\u0010\"\u0004\b\u001c\u0010\u000e¨\u0006\u001e"}, d2 = {"Landroidx/compose/runtime/snapshots/e1;", "", "", "Landroidx/compose/runtime/snapshots/SnapshotId;", "snapshotId", "<init>", "(J)V", "()V", "", "id", "(I)V", "value", "", "b", "(Landroidx/compose/runtime/snapshots/e1;)V", "c", "()Landroidx/compose/runtime/snapshots/e1;", "e", "(I)Landroidx/compose/runtime/snapshots/e1;", "f", "(J)Landroidx/compose/runtime/snapshots/e1;", "a", "J", "h", "()J", "j", "Landroidx/compose/runtime/snapshots/e1;", "g", "i", "next", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nSnapshot.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Snapshot.kt\nandroidx/compose/runtime/snapshots/StateRecord\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,2541:1\n1#2:2542\n*E\n"})
public abstract class e1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f31200c = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f31201a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private e1 f31202b;

    public e1(long j10) {
        this.f31201a = j10;
    }

    public abstract void b(@qd.l e1 e1Var);

    @qd.l
    public abstract e1 c();

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Use snapshotId: Long version instead")
    public e1 e(int i10) {
        e1 e1VarC = c();
        e1VarC.f31201a = i10;
        return e1VarC;
    }

    @qd.l
    public e1 f(long j10) {
        e1 e1VarC = c();
        e1VarC.f31201a = j10;
        return e1VarC;
    }

    @qd.m
    public final e1 g() {
        return this.f31202b;
    }

    public final long h() {
        return this.f31201a;
    }

    public final void i(@qd.m e1 e1Var) {
        this.f31202b = e1Var;
    }

    public final void j(long j10) {
        this.f31201a = j10;
    }

    public e1() {
        this(a0.L().p());
    }

    @Deprecated(message = "Use snapshotId: Long constructor instead")
    public e1(int i10) {
        this(i10);
    }
}