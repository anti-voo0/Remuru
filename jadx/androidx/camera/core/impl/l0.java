package androidx.camera.core.impl;

import androidx.camera.core.impl.CameraValidator;
import androidx.camera.core.z2;

/* JADX INFO: compiled from: CameraProviderInitRetryPolicy.java */
/* JADX INFO: loaded from: classes.dex */
@androidx.camera.core.s0
public final class l0 implements y2 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final androidx.camera.core.z2 f4567e;

    /* JADX INFO: compiled from: CameraProviderInitRetryPolicy.java */
    class a implements androidx.camera.core.z2 {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ long f4568e;

        a(long j10) {
            this.f4568e = j10;
        }

        @Override // androidx.camera.core.z2
        public long a() {
            return this.f4568e;
        }

        @Override // androidx.camera.core.z2
        @androidx.annotation.o0
        public z2.d d(@androidx.annotation.o0 z2.c cVar) {
            return cVar.getStatus() == 1 ? z2.d.f5797f : z2.d.f5798g;
        }
    }

    /* JADX INFO: compiled from: CameraProviderInitRetryPolicy.java */
    public static final class b implements y2 {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final androidx.camera.core.z2 f4570e;

        public b(long j10) {
            this.f4570e = new l0(j10);
        }

        @Override // androidx.camera.core.z2
        public long a() {
            return this.f4570e.a();
        }

        @Override // androidx.camera.core.impl.y2
        @androidx.annotation.o0
        public androidx.camera.core.z2 b(long j10) {
            return new b(j10);
        }

        @Override // androidx.camera.core.z2
        @androidx.annotation.o0
        public z2.d d(@androidx.annotation.o0 z2.c cVar) {
            if (this.f4570e.d(cVar).d()) {
                return z2.d.f5798g;
            }
            Throwable cause = cVar.getCause();
            if (cause instanceof CameraValidator.CameraIdListIncorrectException) {
                androidx.camera.core.j2.c("CameraX", "The device might underreport the amount of the cameras. Finish the initialize task since we are already reaching the maximum number of retries.");
                if (((CameraValidator.CameraIdListIncorrectException) cause).a() > 0) {
                    return z2.d.f5800i;
                }
            }
            return z2.d.f5797f;
        }
    }

    public l0(long j10) {
        this.f4567e = new l3(j10, new a(j10));
    }

    @Override // androidx.camera.core.z2
    public long a() {
        return this.f4567e.a();
    }

    @Override // androidx.camera.core.impl.y2
    @androidx.annotation.o0
    public androidx.camera.core.z2 b(long j10) {
        return new l0(j10);
    }

    @Override // androidx.camera.core.z2
    @androidx.annotation.o0
    public z2.d d(@androidx.annotation.o0 z2.c cVar) {
        return this.f4567e.d(cVar);
    }
}