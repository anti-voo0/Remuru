package androidx.core.os;

import android.os.Bundle;
import androidx.annotation.c1;
import androidx.annotation.x0;
import kotlin.Metadata;

/* JADX INFO: compiled from: Profiling.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0015¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0015¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0000H\u0015¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\r\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u0007¢\u0006\u0004\b\u0010\u0010\u000eJ\u0015\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001a\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0019¨\u0006\u001b"}, d2 = {"Landroidx/core/os/m;", "Landroidx/core/os/n0;", "<init>", "()V", "Landroid/os/Bundle;", "b", "()Landroid/os/Bundle;", "", "c", "()I", "g", "()Landroidx/core/os/m;", "bufferSizeKb", "h", "(I)Landroidx/core/os/m;", "durationMs", "i", "", "samplingIntervalBytes", "j", "(J)Landroidx/core/os/m;", "", "traceJavaAllocations", "k", "(Z)Landroidx/core/os/m;", "Landroid/os/Bundle;", "mParams", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@x0(api = 35)
public final class m extends n0<m> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final Bundle f43245c = new Bundle();

    @Override // androidx.core.os.n0
    @qd.l
    @c1({c1.a.SUBCLASSES})
    protected Bundle b() {
        return this.f43245c;
    }

    @Override // androidx.core.os.n0
    @c1({c1.a.SUBCLASSES})
    protected int c() {
        return 2;
    }

    @Override // androidx.core.os.n0
    public n0 d() {
        return this;
    }

    @qd.l
    @c1({c1.a.SUBCLASSES})
    protected m g() {
        return this;
    }

    @qd.l
    public final m h(int i10) {
        this.f43245c.putInt("KEY_SIZE_KB", i10);
        return this;
    }

    @qd.l
    public final m i(int i10) {
        this.f43245c.putInt("KEY_DURATION_MS", i10);
        return this;
    }

    @qd.l
    public final m j(long j10) {
        this.f43245c.putLong("KEY_SAMPLING_INTERVAL_BYTES", j10);
        return this;
    }

    @qd.l
    public final m k(boolean z10) {
        this.f43245c.putBoolean("KEY_TRACK_JAVA_ALLOCATIONS", z10);
        return this;
    }
}