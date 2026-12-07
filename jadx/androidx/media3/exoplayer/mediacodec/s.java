package androidx.media3.exoplayer.mediacodec;

import android.media.LoudnessCodecController;
import android.media.LoudnessCodecController$OnLoudnessCodecUpdateListener;
import android.media.MediaCodec;
import android.os.Bundle;
import androidx.annotation.x0;
import androidx.media3.common.util.h1;
import com.google.common.util.concurrent.a2;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: compiled from: LoudnessCodecController.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
@x0(35)
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final HashSet<MediaCodec> f52322a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f52323b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @androidx.annotation.q0
    private LoudnessCodecController f52324c;

    /* JADX INFO: compiled from: LoudnessCodecController.java */
    class a implements LoudnessCodecController$OnLoudnessCodecUpdateListener {
        a() {
        }

        public Bundle onLoudnessCodecUpdate(MediaCodec mediaCodec, Bundle bundle) {
            return s.this.f52323b.b(bundle);
        }
    }

    /* JADX INFO: compiled from: LoudnessCodecController.java */
    public interface b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f52326a = new t();

        static /* synthetic */ Bundle a(Bundle bundle) {
            return bundle;
        }

        Bundle b(Bundle bundle);
    }

    public s() {
        this(b.f52326a);
    }

    public void b(MediaCodec mediaCodec) {
        LoudnessCodecController loudnessCodecController = this.f52324c;
        if (loudnessCodecController == null || loudnessCodecController.addMediaCodec(mediaCodec)) {
            com.google.common.base.j0.g0(this.f52322a.add(mediaCodec));
        }
    }

    public void c() {
        this.f52322a.clear();
        LoudnessCodecController loudnessCodecController = this.f52324c;
        if (loudnessCodecController != null) {
            loudnessCodecController.close();
        }
    }

    public void d(MediaCodec mediaCodec) {
        LoudnessCodecController loudnessCodecController;
        if (!this.f52322a.remove(mediaCodec) || (loudnessCodecController = this.f52324c) == null) {
            return;
        }
        loudnessCodecController.removeMediaCodec(mediaCodec);
    }

    public void e(int i10) {
        LoudnessCodecController loudnessCodecController = this.f52324c;
        if (loudnessCodecController != null) {
            loudnessCodecController.close();
            this.f52324c = null;
        }
        LoudnessCodecController loudnessCodecControllerCreate = LoudnessCodecController.create(i10, a2.c(), new a());
        this.f52324c = loudnessCodecControllerCreate;
        Iterator<MediaCodec> it = this.f52322a.iterator();
        while (it.hasNext()) {
            if (!loudnessCodecControllerCreate.addMediaCodec(it.next())) {
                it.remove();
            }
        }
    }

    public s(b bVar) {
        this.f52322a = new HashSet<>();
        this.f52323b = bVar;
    }
}