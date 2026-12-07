package androidx.lifecycle;

import java.time.Duration;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CoroutineLiveData.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/lifecycle/d;", "", "<init>", "()V", "Ljava/time/Duration;", "timeout", "", "a", "(Ljava/time/Duration;)J", "lifecycle-livedata_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@androidx.annotation.x0(26)
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final d f46721a = new d();

    private d() {
    }

    public final long a(@qd.l Duration timeout) {
        Intrinsics.p(timeout, "timeout");
        return timeout.toMillis();
    }
}