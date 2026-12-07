package androidx.work.impl.constraints.trackers;

import android.content.Context;
import androidx.annotation.c1;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Trackers.kt */
/* JADX INFO: loaded from: classes3.dex */
@c1({c1.a.LIBRARY_GROUP})
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0007\u0018\u00002\u00020\u0001BS\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0006\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0010\u0010\u0016R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0017\u001a\u0004\b\u0014\u0010\u0018R\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00068\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0015\u001a\u0004\b\u0019\u0010\u0016R\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0015\u001a\u0004\b\u001a\u0010\u0016¨\u0006\u001b"}, d2 = {"Landroidx/work/impl/constraints/trackers/n;", "", "Landroid/content/Context;", "context", "Landroidx/work/impl/utils/taskexecutor/b;", "taskExecutor", "Landroidx/work/impl/constraints/trackers/g;", "", "batteryChargingTracker", "Landroidx/work/impl/constraints/trackers/c;", "batteryNotLowTracker", "Landroidx/work/impl/constraints/e;", "networkStateTracker", "storageNotLowTracker", "<init>", "(Landroid/content/Context;Landroidx/work/impl/utils/taskexecutor/b;Landroidx/work/impl/constraints/trackers/g;Landroidx/work/impl/constraints/trackers/c;Landroidx/work/impl/constraints/trackers/g;Landroidx/work/impl/constraints/trackers/g;)V", "a", "Landroid/content/Context;", "c", "()Landroid/content/Context;", "b", "Landroidx/work/impl/constraints/trackers/g;", "()Landroidx/work/impl/constraints/trackers/g;", "Landroidx/work/impl/constraints/trackers/c;", "()Landroidx/work/impl/constraints/trackers/c;", "d", "e", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final Context f65301a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final g<Boolean> f65302b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final c f65303c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final g<androidx.work.impl.constraints.e> f65304d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final g<Boolean> f65305e;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public n(@qd.l Context context, @qd.l androidx.work.impl.utils.taskexecutor.b taskExecutor) {
        this(context, taskExecutor, null, null, null, null, 60, null);
        Intrinsics.p(context, "context");
        Intrinsics.p(taskExecutor, "taskExecutor");
    }

    @qd.l
    public final g<Boolean> a() {
        return this.f65302b;
    }

    @qd.l
    public final c b() {
        return this.f65303c;
    }

    @qd.l
    public final Context c() {
        return this.f65301a;
    }

    @qd.l
    public final g<androidx.work.impl.constraints.e> d() {
        return this.f65304d;
    }

    @qd.l
    public final g<Boolean> e() {
        return this.f65305e;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public n(@qd.l Context context, @qd.l androidx.work.impl.utils.taskexecutor.b taskExecutor, @qd.l g<Boolean> batteryChargingTracker) {
        this(context, taskExecutor, batteryChargingTracker, null, null, null, 56, null);
        Intrinsics.p(context, "context");
        Intrinsics.p(taskExecutor, "taskExecutor");
        Intrinsics.p(batteryChargingTracker, "batteryChargingTracker");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public n(@qd.l Context context, @qd.l androidx.work.impl.utils.taskexecutor.b taskExecutor, @qd.l g<Boolean> batteryChargingTracker, @qd.l c batteryNotLowTracker) {
        this(context, taskExecutor, batteryChargingTracker, batteryNotLowTracker, null, null, 48, null);
        Intrinsics.p(context, "context");
        Intrinsics.p(taskExecutor, "taskExecutor");
        Intrinsics.p(batteryChargingTracker, "batteryChargingTracker");
        Intrinsics.p(batteryNotLowTracker, "batteryNotLowTracker");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public n(@qd.l Context context, @qd.l androidx.work.impl.utils.taskexecutor.b taskExecutor, @qd.l g<Boolean> batteryChargingTracker, @qd.l c batteryNotLowTracker, @qd.l g<androidx.work.impl.constraints.e> networkStateTracker) {
        this(context, taskExecutor, batteryChargingTracker, batteryNotLowTracker, networkStateTracker, null, 32, null);
        Intrinsics.p(context, "context");
        Intrinsics.p(taskExecutor, "taskExecutor");
        Intrinsics.p(batteryChargingTracker, "batteryChargingTracker");
        Intrinsics.p(batteryNotLowTracker, "batteryNotLowTracker");
        Intrinsics.p(networkStateTracker, "networkStateTracker");
    }

    @JvmOverloads
    public n(@qd.l Context context, @qd.l androidx.work.impl.utils.taskexecutor.b taskExecutor, @qd.l g<Boolean> batteryChargingTracker, @qd.l c batteryNotLowTracker, @qd.l g<androidx.work.impl.constraints.e> networkStateTracker, @qd.l g<Boolean> storageNotLowTracker) {
        Intrinsics.p(context, "context");
        Intrinsics.p(taskExecutor, "taskExecutor");
        Intrinsics.p(batteryChargingTracker, "batteryChargingTracker");
        Intrinsics.p(batteryNotLowTracker, "batteryNotLowTracker");
        Intrinsics.p(networkStateTracker, "networkStateTracker");
        Intrinsics.p(storageNotLowTracker, "storageNotLowTracker");
        this.f65301a = context;
        this.f65302b = batteryChargingTracker;
        this.f65303c = batteryNotLowTracker;
        this.f65304d = networkStateTracker;
        this.f65305e = storageNotLowTracker;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public /* synthetic */ n(android.content.Context r8, androidx.work.impl.utils.taskexecutor.b r9, androidx.work.impl.constraints.trackers.g r10, androidx.work.impl.constraints.trackers.c r11, androidx.work.impl.constraints.trackers.g r12, androidx.work.impl.constraints.trackers.g r13, int r14, kotlin.jvm.internal.DefaultConstructorMarker r15) {
        /*
            r7 = this;
            r0 = r14 & 4
            java.lang.String r1 = "context.applicationContext"
            if (r0 == 0) goto L14
            androidx.work.impl.constraints.trackers.a r0 = new androidx.work.impl.constraints.trackers.a
            android.content.Context r3 = r8.getApplicationContext()
            kotlin.jvm.internal.Intrinsics.o(r3, r1)
            r0.<init>(r3, r9)
            r3 = r0
            goto L15
        L14:
            r3 = r10
        L15:
            r0 = r14 & 8
            if (r0 == 0) goto L27
            androidx.work.impl.constraints.trackers.c r0 = new androidx.work.impl.constraints.trackers.c
            android.content.Context r4 = r8.getApplicationContext()
            kotlin.jvm.internal.Intrinsics.o(r4, r1)
            r0.<init>(r4, r9)
            r4 = r0
            goto L28
        L27:
            r4 = r11
        L28:
            r0 = r14 & 16
            if (r0 == 0) goto L39
            android.content.Context r0 = r8.getApplicationContext()
            kotlin.jvm.internal.Intrinsics.o(r0, r1)
            androidx.work.impl.constraints.trackers.g r0 = androidx.work.impl.constraints.trackers.j.a(r0, r9)
            r5 = r0
            goto L3a
        L39:
            r5 = r12
        L3a:
            r0 = r14 & 32
            if (r0 == 0) goto L4f
            androidx.work.impl.constraints.trackers.l r0 = new androidx.work.impl.constraints.trackers.l
            android.content.Context r6 = r8.getApplicationContext()
            kotlin.jvm.internal.Intrinsics.o(r6, r1)
            r0.<init>(r6, r9)
            r6 = r0
            r1 = r8
            r2 = r9
            r0 = r7
            goto L53
        L4f:
            r6 = r13
            r0 = r7
            r1 = r8
            r2 = r9
        L53:
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.work.impl.constraints.trackers.n.<init>(android.content.Context, androidx.work.impl.utils.taskexecutor.b, androidx.work.impl.constraints.trackers.g, androidx.work.impl.constraints.trackers.c, androidx.work.impl.constraints.trackers.g, androidx.work.impl.constraints.trackers.g, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}