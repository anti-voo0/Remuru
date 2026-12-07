package androidx.media3.extractor.mp4;

import androidx.media3.common.util.h1;
import androidx.media3.extractor.w0;

/* JADX INFO: compiled from: IncorrectFragmentationSniffFailure.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class j implements w0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final j f56183b = new j(true);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final j f56184c = new j(false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f56185a;

    private j(boolean z10) {
        this.f56185a = z10;
    }

    public String toString() {
        return androidx.appcompat.app.h.a(new StringBuilder("IncorrectFragmentation{expected="), !this.f56185a, "}");
    }
}