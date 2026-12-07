package androidx.media3.extractor.avi;

import androidx.media3.common.util.s0;
import java.nio.charset.StandardCharsets;

/* JADX INFO: compiled from: StreamNameChunk.java */
/* JADX INFO: loaded from: classes3.dex */
final class h implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f55189a;

    private h(String str) {
        this.f55189a = str;
    }

    public static h a(s0 s0Var) {
        return new h(s0Var.S(s0Var.a(), StandardCharsets.UTF_8));
    }

    @Override // androidx.media3.extractor.avi.a
    public int getType() {
        return b.E;
    }
}