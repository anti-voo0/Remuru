package androidx.camera.core.streamsharing;

import androidx.annotation.o0;
import androidx.camera.core.impl.m2;
import androidx.camera.core.impl.s3;
import androidx.camera.core.impl.t3;
import androidx.camera.core.impl.u1;
import androidx.camera.core.impl.w0;
import java.util.List;

/* JADX INFO: compiled from: StreamSharingConfig.java */
/* JADX INFO: loaded from: classes.dex */
public class h implements s3<f>, u1, androidx.camera.core.internal.n {
    static final w0.a<List<t3.b>> N = w0.a.a("camerax.core.streamSharing.captureTypes", List.class);
    private final m2 M;

    h(@o0 m2 m2Var) {
        this.M = m2Var;
    }

    @Override // androidx.camera.core.impl.u2
    @o0
    public w0 getConfig() {
        return this.M;
    }

    @o0
    public List<t3.b> p0() {
        return (List) c(N);
    }
}