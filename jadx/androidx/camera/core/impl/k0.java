package androidx.camera.core.impl;

import android.os.SystemClock;
import androidx.camera.core.CameraUnavailableException;
import androidx.camera.core.InitializationException;
import androidx.camera.core.impl.CameraValidator;
import androidx.camera.core.z2;

/* JADX INFO: compiled from: CameraProviderExecutionState.java */
/* JADX INFO: loaded from: classes.dex */
@androidx.camera.core.s0
public final class k0 implements z2.c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f4554d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f4555e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f4556f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @androidx.annotation.q0
    private final Throwable f4557g;

    public k0(long j10, int i10, @androidx.annotation.q0 Throwable th) {
        this.f4556f = SystemClock.elapsedRealtime() - j10;
        this.f4555e = i10;
        if (th instanceof CameraValidator.CameraIdListIncorrectException) {
            this.f4554d = 2;
            this.f4557g = th;
            return;
        }
        if (!(th instanceof InitializationException)) {
            this.f4554d = 0;
            this.f4557g = th;
            return;
        }
        Throwable cause = th.getCause();
        th = cause != null ? cause : th;
        this.f4557g = th;
        if (th instanceof CameraUnavailableException) {
            this.f4554d = 2;
        } else if (th instanceof IllegalArgumentException) {
            this.f4554d = 1;
        } else {
            this.f4554d = 0;
        }
    }

    @Override // androidx.camera.core.z2.c
    public int a() {
        return this.f4555e;
    }

    @Override // androidx.camera.core.z2.c
    public long b() {
        return this.f4556f;
    }

    @Override // androidx.camera.core.z2.c
    @androidx.annotation.q0
    public Throwable getCause() {
        return this.f4557g;
    }

    @Override // androidx.camera.core.z2.c
    public int getStatus() {
        return this.f4554d;
    }
}