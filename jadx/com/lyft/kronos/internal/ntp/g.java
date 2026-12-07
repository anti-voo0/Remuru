package com.lyft.kronos.internal.ntp;

import com.lyft.kronos.internal.ntp.e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: SntpResponseCache.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0011\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/lyft/kronos/internal/ntp/g;", "Lcom/lyft/kronos/internal/ntp/f;", "Ls7/j;", "syncResponseCache", "Ls7/c;", "deviceClock", "<init>", "(Ls7/j;Ls7/c;)V", "Lcom/lyft/kronos/internal/ntp/e$b;", "get", "()Lcom/lyft/kronos/internal/ntp/e$b;", "response", "", "a", "(Lcom/lyft/kronos/internal/ntp/e$b;)V", "clear", "()V", "Ls7/j;", "b", "Ls7/c;", "kronos-java"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class g implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    private final s7.j f92877a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @l
    private final s7.c f92878b;

    public g(@l s7.j syncResponseCache, @l s7.c deviceClock) {
        Intrinsics.p(syncResponseCache, "syncResponseCache");
        Intrinsics.p(deviceClock, "deviceClock");
        this.f92877a = syncResponseCache;
        this.f92878b = deviceClock;
    }

    @Override // com.lyft.kronos.internal.ntp.f
    public void a(@l e.b response) {
        Intrinsics.p(response, "response");
        synchronized (this) {
            this.f92877a.f(response.b());
            this.f92877a.a(response.c());
            this.f92877a.d(response.d());
            Unit unit = Unit.f107790a;
        }
    }

    @Override // com.lyft.kronos.internal.ntp.f
    public void clear() {
        synchronized (this) {
            this.f92877a.clear();
            Unit unit = Unit.f107790a;
        }
    }

    @Override // com.lyft.kronos.internal.ntp.f
    @m
    public e.b get() {
        long jB = this.f92877a.b();
        long jC = this.f92877a.c();
        long jE = this.f92877a.e();
        if (jC == 0) {
            return null;
        }
        return new e.b(jB, jC, jE, this.f92878b);
    }
}