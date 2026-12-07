package androidx.camera.core.impl;

import android.content.Context;
import androidx.camera.core.InitializationException;

/* JADX INFO: compiled from: UseCaseConfigFactory.java */
/* JADX INFO: loaded from: classes.dex */
public interface t3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final t3 f4664a = new a();

    /* JADX INFO: compiled from: UseCaseConfigFactory.java */
    class a implements t3 {
        a() {
        }

        @Override // androidx.camera.core.impl.t3
        @androidx.annotation.q0
        public w0 a(@androidx.annotation.o0 b bVar, int i10) {
            return null;
        }
    }

    /* JADX INFO: compiled from: UseCaseConfigFactory.java */
    public enum b {
        IMAGE_CAPTURE,
        PREVIEW,
        IMAGE_ANALYSIS,
        VIDEO_CAPTURE,
        STREAM_SHARING,
        METERING_REPEATING
    }

    /* JADX INFO: compiled from: UseCaseConfigFactory.java */
    public interface c {
        @androidx.annotation.o0
        t3 a(@androidx.annotation.o0 Context context) throws InitializationException;
    }

    @androidx.annotation.q0
    w0 a(@androidx.annotation.o0 b bVar, int i10);
}