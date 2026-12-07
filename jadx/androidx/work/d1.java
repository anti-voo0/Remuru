package androidx.work;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkerExceptionInfo.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\r\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0011\u001a\u0004\b\n\u0010\u0012¨\u0006\u0013"}, d2 = {"Landroidx/work/d1;", "", "", "workerClassName", "Landroidx/work/WorkerParameters;", "workerParameters", "", "throwable", "<init>", "(Ljava/lang/String;Landroidx/work/WorkerParameters;Ljava/lang/Throwable;)V", "a", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "Landroidx/work/WorkerParameters;", "c", "()Landroidx/work/WorkerParameters;", "Ljava/lang/Throwable;", "()Ljava/lang/Throwable;", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class d1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final String f64975a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final WorkerParameters f64976b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final Throwable f64977c;

    public d1(@qd.l String workerClassName, @qd.l WorkerParameters workerParameters, @qd.l Throwable throwable) {
        Intrinsics.p(workerClassName, "workerClassName");
        Intrinsics.p(workerParameters, "workerParameters");
        Intrinsics.p(throwable, "throwable");
        this.f64975a = workerClassName;
        this.f64976b = workerParameters;
        this.f64977c = throwable;
    }

    @qd.l
    public final Throwable a() {
        return this.f64977c;
    }

    @qd.l
    public final String b() {
        return this.f64975a;
    }

    @qd.l
    public final WorkerParameters c() {
        return this.f64976b;
    }
}