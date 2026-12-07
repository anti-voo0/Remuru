package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraCharacteristics;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c1 implements androidx.camera.camera2.internal.compat.workaround.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ androidx.camera.camera2.internal.compat.w f3192a;

    public /* synthetic */ c1(androidx.camera.camera2.internal.compat.w wVar) {
        this.f3192a = wVar;
    }

    @Override // androidx.camera.camera2.internal.compat.workaround.c
    public final Object b(CameraCharacteristics.Key key) {
        return this.f3192a.a(key);
    }
}