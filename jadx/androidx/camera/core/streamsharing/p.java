package androidx.camera.core.streamsharing;

import androidx.annotation.o0;
import androidx.camera.core.impl.h0;
import androidx.camera.core.impl.n1;
import androidx.camera.core.impl.utils.y;
import java.util.UUID;

/* JADX INFO: compiled from: VirtualCameraInfo.java */
/* JADX INFO: loaded from: classes.dex */
public class p extends n1 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f5620g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f5621h;

    p(@o0 h0 h0Var) {
        super(h0Var);
        this.f5620g = "virtual-" + h0Var.h() + "-" + UUID.randomUUID().toString();
    }

    void L(int i10) {
        this.f5621h = i10;
    }

    @Override // androidx.camera.core.impl.n1, androidx.camera.core.impl.h0
    @o0
    public String h() {
        return this.f5620g;
    }

    @Override // androidx.camera.core.impl.n1, androidx.camera.core.v
    public int p(int i10) {
        return y.D(super.p(i10) - this.f5621h);
    }

    @Override // androidx.camera.core.impl.n1, androidx.camera.core.v
    public int t() {
        return p(0);
    }
}