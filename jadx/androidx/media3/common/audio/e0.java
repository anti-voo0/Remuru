package androidx.media3.common.audio;

import androidx.media3.common.util.h1;

/* JADX INFO: compiled from: SpeedProvider.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public interface e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e0 f47695a = new a();

    /* JADX INFO: compiled from: SpeedProvider.java */
    class a implements e0 {
        a() {
        }

        @Override // androidx.media3.common.audio.e0
        public long a(long j10) {
            return androidx.media3.common.z.f49203b;
        }

        @Override // androidx.media3.common.audio.e0
        public float b(long j10) {
            return 1.0f;
        }
    }

    long a(long j10);

    float b(long j10);
}