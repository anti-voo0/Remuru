package androidx.camera.core.impl;

import androidx.camera.core.impl.u0;

/* JADX INFO: compiled from: CaptureStage.java */
/* JADX INFO: loaded from: classes.dex */
public interface v0 {

    /* JADX INFO: compiled from: CaptureStage.java */
    public static final class a implements v0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final u0 f4926a = new u0.a().h();

        @Override // androidx.camera.core.impl.v0
        @androidx.annotation.o0
        public u0 a() {
            return this.f4926a;
        }

        @Override // androidx.camera.core.impl.v0
        public int getId() {
            return 0;
        }
    }

    @androidx.annotation.o0
    u0 a();

    int getId();
}