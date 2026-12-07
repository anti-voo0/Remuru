package androidx.media3.extractor.mp4;

import androidx.media3.common.h1;
import androidx.media3.common.m0;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: MimeTypeResolver.java */
/* JADX INFO: loaded from: classes3.dex */
final class l {
    private l() {
    }

    public static String a(m0 m0Var) {
        String str = m0Var.f48328p;
        return h1.w(str) ? "video/mp4" : h1.r(str) ? "audio/mp4" : h1.t(str) ? Objects.equals(str, "image/heic") ? "image/heif" : Objects.equals(str, "image/avif") ? "image/avif" : "application/mp4" : "application/mp4";
    }

    public static String b(List<b0> list) {
        Iterator<b0> it = list.iterator();
        boolean z10 = false;
        String str = null;
        while (it.hasNext()) {
            String str2 = it.next().f56105a.f56298g.f48328p;
            if (h1.w(str2)) {
                return "video/mp4";
            }
            if (h1.r(str2)) {
                z10 = true;
            } else if (h1.t(str2)) {
                if (Objects.equals(str2, "image/heic")) {
                    str = "image/heif";
                } else if (Objects.equals(str2, "image/avif")) {
                    str = "image/avif";
                }
            }
        }
        return z10 ? "audio/mp4" : str != null ? str : "application/mp4";
    }
}