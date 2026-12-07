package androidx.media3.exoplayer.text;

import androidx.camera.camera2.internal.q2;
import androidx.media3.common.m0;
import androidx.media3.common.util.h1;
import androidx.media3.extractor.text.k;
import androidx.media3.extractor.text.q;
import java.util.Objects;

/* JADX INFO: compiled from: SubtitleDecoderFactory.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public interface g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g f53872a = new a();

    /* JADX INFO: compiled from: SubtitleDecoderFactory.java */
    class a implements g {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final androidx.media3.extractor.text.g f53873b = new androidx.media3.extractor.text.g();

        a() {
        }

        @Override // androidx.media3.exoplayer.text.g
        public boolean a(m0 m0Var) {
            String str = m0Var.f48328p;
            return this.f53873b.a(m0Var) || Objects.equals(str, "application/cea-608") || Objects.equals(str, "application/x-mp4-cea-608") || Objects.equals(str, "application/cea-708");
        }

        @Override // androidx.media3.exoplayer.text.g
        public k b(m0 m0Var) {
            String str = m0Var.f48328p;
            if (str != null) {
                switch (str) {
                    case "application/x-mp4-cea-608":
                    case "application/cea-608":
                        return new androidx.media3.extractor.text.cea.a(str, m0Var.M, androidx.media3.extractor.text.cea.a.B);
                    case "application/cea-708":
                        return new androidx.media3.extractor.text.cea.c(m0Var.M, m0Var.f48331s);
                }
            }
            if (!this.f53873b.a(m0Var)) {
                throw new IllegalArgumentException(q2.a("Attempted to create decoder for unsupported MIME type: ", str));
            }
            q qVarC = this.f53873b.c(m0Var);
            return new b(qVarC.getClass().getSimpleName().concat("Decoder"), qVarC);
        }
    }

    boolean a(m0 m0Var);

    k b(m0 m0Var);
}