package androidx.media3.exoplayer.drm;

import androidx.media3.common.DrmInitData;
import androidx.media3.common.util.h1;
import com.google.common.collect.k6;
import java.util.List;

/* JADX INFO: compiled from: KeyRequestInfo.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class n0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k6<androidx.media3.exoplayer.source.c0> f51733a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @androidx.annotation.q0
    public final k6<DrmInitData.SchemeData> f51734b;

    /* JADX INFO: compiled from: KeyRequestInfo.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final k6.a<androidx.media3.exoplayer.source.c0> f51735a = k6.s();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private k6<DrmInitData.SchemeData> f51736b;

        @y5.a
        public b c(androidx.media3.exoplayer.source.c0 c0Var) {
            this.f51735a.j(c0Var);
            return this;
        }

        @md.e
        public n0 d() {
            return new n0(this);
        }

        @y5.a
        public b e(List<DrmInitData.SchemeData> list) {
            this.f51736b = k6.z(list);
            return this;
        }
    }

    private n0(b bVar) {
        this.f51733a = bVar.f51735a.e();
        this.f51734b = bVar.f51736b;
    }
}