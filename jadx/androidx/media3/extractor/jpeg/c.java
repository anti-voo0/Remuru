package androidx.media3.extractor.jpeg;

import androidx.annotation.q0;
import java.util.List;

/* JADX INFO: compiled from: MotionPhotoDescription.java */
/* JADX INFO: loaded from: classes3.dex */
final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f55530a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List<a> f55531b;

    /* JADX INFO: compiled from: MotionPhotoDescription.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f55532a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f55533b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f55534c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final long f55535d;

        public a(String str, String str2, long j10, long j11) {
            this.f55532a = str;
            this.f55533b = str2;
            this.f55534c = j10;
            this.f55535d = j11;
        }
    }

    public c(long j10, List<a> list) {
        this.f55530a = j10;
        this.f55531b = list;
    }

    @q0
    public androidx.media3.extractor.metadata.c a(long j10) {
        androidx.media3.extractor.metadata.c cVar;
        long j11;
        androidx.media3.extractor.metadata.c cVar2 = null;
        if (this.f55531b.size() < 2) {
            return null;
        }
        boolean z10 = true;
        int size = this.f55531b.size() - 1;
        long j12 = j10;
        long j13 = -1;
        long j14 = -1;
        long j15 = -1;
        long j16 = -1;
        while (size >= 0) {
            a aVar = this.f55531b.get(size);
            boolean z11 = (aVar.f55532a.equals("video/mp4") || aVar.f55532a.equals("video/quicktime")) ? z10 : false;
            if (size == 0) {
                cVar = cVar2;
                j12 -= aVar.f55535d;
                j11 = 0;
            } else {
                cVar = cVar2;
                j11 = j12 - aVar.f55534c;
            }
            long j17 = j12;
            j12 = j11;
            if (z11 && j12 != j17) {
                j16 = j17 - j12;
                j15 = j12;
            }
            if (size == 0) {
                j14 = j17;
                j13 = j12;
            }
            size--;
            cVar2 = cVar;
            z10 = true;
        }
        return (j15 == -1 || j16 == -1 || j13 == -1 || j14 == -1) ? cVar2 : new androidx.media3.extractor.metadata.c(j13, j14, this.f55530a, j15, j16);
    }
}