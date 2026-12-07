package t7;

import com.lyft.kronos.internal.ntp.h;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import qd.l;
import qd.m;
import s7.f;
import s7.g;

/* JADX INFO: compiled from: KronosClockImpl.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0011\u0010\u0015\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0019¨\u0006\u001a"}, d2 = {"Lt7/c;", "Ls7/f;", "Lcom/lyft/kronos/internal/ntp/h;", "ntpService", "Ls7/c;", "fallbackClock", "<init>", "(Lcom/lyft/kronos/internal/ntp/h;Ls7/c;)V", "", "sync", "()Z", "", "c", "()V", "shutdown", "", "f", "()J", "Ls7/g;", "b", "()Ls7/g;", "d", "()Ljava/lang/Long;", "a", "Lcom/lyft/kronos/internal/ntp/h;", "Ls7/c;", "kronos-java"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class c implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    private final h f118773a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @l
    private final s7.c f118774b;

    public c(@l h ntpService, @l s7.c fallbackClock) {
        Intrinsics.p(ntpService, "ntpService");
        Intrinsics.p(fallbackClock, "fallbackClock");
        this.f118773a = ntpService;
        this.f118774b = fallbackClock;
    }

    @Override // s7.f, s7.c
    public /* bridge */ long a() {
        return super.a();
    }

    @Override // s7.f
    @l
    public g b() {
        g gVarA = this.f118773a.a();
        return gVarA == null ? new g(this.f118774b.a(), null) : gVarA;
    }

    @Override // s7.f
    public void c() {
        this.f118773a.c();
    }

    @Override // s7.f
    @m
    public Long d() {
        g gVarA = this.f118773a.a();
        if (gVarA != null) {
            return Long.valueOf(gVarA.e());
        }
        return null;
    }

    @Override // s7.c
    public long f() {
        return this.f118774b.f();
    }

    @Override // s7.f
    public void shutdown() {
        this.f118773a.shutdown();
    }

    @Override // s7.f
    public boolean sync() {
        return this.f118773a.sync();
    }
}