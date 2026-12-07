package androidx.camera.core.impl.capability;

import androidx.annotation.c1;
import androidx.annotation.o0;
import androidx.camera.core.impl.h0;
import androidx.camera.core.v;
import androidx.camera.core.v2;

/* JADX INFO: compiled from: PreviewCapabilitiesImpl.java */
/* JADX INFO: loaded from: classes.dex */
@c1({c1.a.LIBRARY_GROUP})
public class a implements v2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f4469a;

    a(@o0 h0 h0Var) {
        this.f4469a = h0Var.K();
    }

    @o0
    public static v2 b(@o0 v vVar) {
        return new a((h0) vVar);
    }

    @Override // androidx.camera.core.v2
    public boolean a() {
        return this.f4469a;
    }
}