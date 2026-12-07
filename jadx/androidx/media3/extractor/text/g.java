package androidx.media3.extractor.text;

import androidx.camera.camera2.internal.q2;
import androidx.media3.common.m0;
import androidx.media3.common.util.h1;
import androidx.media3.extractor.text.q;
import java.util.Objects;

/* JADX INFO: compiled from: DefaultSubtitleParserFactory.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class g implements q.a {
    @Override // androidx.media3.extractor.text.q.a
    public boolean a(m0 m0Var) {
        String str = m0Var.f48328p;
        return Objects.equals(str, "text/x-ssa") || Objects.equals(str, "text/vtt") || Objects.equals(str, "application/x-mp4-vtt") || Objects.equals(str, "application/x-subrip") || Objects.equals(str, "application/x-quicktime-tx3g") || Objects.equals(str, "application/pgs") || Objects.equals(str, "application/vobsub") || Objects.equals(str, "application/dvbsubs") || Objects.equals(str, "application/ttml+xml");
    }

    @Override // androidx.media3.extractor.text.q.a
    public int b(m0 m0Var) {
        String str = m0Var.f48328p;
        if (str != null) {
            switch (str) {
                case "application/dvbsubs":
                case "application/pgs":
                case "application/x-mp4-vtt":
                    return 2;
                case "text/vtt":
                    return 1;
                case "application/x-quicktime-tx3g":
                    return 2;
                case "text/x-ssa":
                    return 1;
                case "application/vobsub":
                    return 2;
                case "application/x-subrip":
                case "application/ttml+xml":
                    return 1;
            }
        }
        throw new IllegalArgumentException(q2.a("Unsupported MIME type: ", str));
    }

    @Override // androidx.media3.extractor.text.q.a
    public q c(m0 m0Var) {
        String str = m0Var.f48328p;
        if (str != null) {
            switch (str) {
                case "application/dvbsubs":
                    return new androidx.media3.extractor.text.dvb.a(m0Var.f48331s);
                case "application/pgs":
                    return new androidx.media3.extractor.text.pgs.a();
                case "application/x-mp4-vtt":
                    return new androidx.media3.extractor.text.webvtt.a();
                case "text/vtt":
                    return new androidx.media3.extractor.text.webvtt.g();
                case "application/x-quicktime-tx3g":
                    return new androidx.media3.extractor.text.tx3g.a(m0Var.f48331s);
                case "text/x-ssa":
                    return new androidx.media3.extractor.text.ssa.b(m0Var.f48331s);
                case "application/vobsub":
                    return new androidx.media3.extractor.text.vobsub.a(m0Var.f48331s);
                case "application/x-subrip":
                    return new androidx.media3.extractor.text.subrip.a();
                case "application/ttml+xml":
                    return new androidx.media3.extractor.text.ttml.d();
            }
        }
        throw new IllegalArgumentException(q2.a("Unsupported MIME type: ", str));
    }
}