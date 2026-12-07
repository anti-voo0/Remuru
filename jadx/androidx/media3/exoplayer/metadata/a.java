package androidx.media3.exoplayer.metadata;

import androidx.camera.camera2.internal.q2;
import androidx.media3.common.m0;
import androidx.media3.common.util.h1;
import androidx.media3.extractor.metadata.id3.h;

/* JADX INFO: compiled from: MetadataDecoderFactory.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public interface a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f52354a = new C0443a();

    /* JADX INFO: renamed from: androidx.media3.exoplayer.metadata.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MetadataDecoderFactory.java */
    class C0443a implements a {
        C0443a() {
        }

        @Override // androidx.media3.exoplayer.metadata.a
        public boolean a(m0 m0Var) {
            String str = m0Var.f48328p;
            return "application/id3".equals(str) || "application/x-emsg".equals(str) || "application/x-scte35".equals(str) || "application/x-icy".equals(str) || "application/vnd.dvb.ait".equals(str);
        }

        @Override // androidx.media3.exoplayer.metadata.a
        public androidx.media3.extractor.metadata.a b(m0 m0Var) {
            String str = m0Var.f48328p;
            if (str != null) {
                switch (str) {
                    case "application/vnd.dvb.ait":
                        return new androidx.media3.extractor.metadata.dvbsi.b();
                    case "application/x-icy":
                        return new androidx.media3.extractor.metadata.icy.a();
                    case "application/id3":
                        return new h(null);
                    case "application/x-emsg":
                        return new androidx.media3.extractor.metadata.emsg.b();
                    case "application/x-scte35":
                        return new androidx.media3.extractor.metadata.scte35.c();
                }
            }
            throw new IllegalArgumentException(q2.a("Attempted to create decoder for unsupported MIME type: ", str));
        }
    }

    boolean a(m0 m0Var);

    androidx.media3.extractor.metadata.a b(m0 m0Var);
}