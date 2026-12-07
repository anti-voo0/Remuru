package androidx.camera.core.internal;

import android.graphics.Matrix;
import androidx.annotation.o0;
import androidx.camera.core.impl.j3;
import androidx.camera.core.impl.utils.l;
import androidx.camera.core.impl.v;
import androidx.camera.core.y1;

/* JADX INFO: compiled from: CameraCaptureResultImageInfo.java */
/* JADX INFO: loaded from: classes.dex */
public final class d implements y1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final v f5041a;

    public d(@o0 v vVar) {
        this.f5041a = vVar;
    }

    @Override // androidx.camera.core.y1
    @o0
    public j3 a() {
        return this.f5041a.a();
    }

    @Override // androidx.camera.core.y1
    public void b(@o0 l.b bVar) {
        this.f5041a.b(bVar);
    }

    @Override // androidx.camera.core.y1
    public int c() {
        return 0;
    }

    @Override // androidx.camera.core.y1
    public long d() {
        return this.f5041a.d();
    }

    @Override // androidx.camera.core.y1
    @o0
    public Matrix e() {
        return new Matrix();
    }

    @o0
    public v f() {
        return this.f5041a;
    }
}