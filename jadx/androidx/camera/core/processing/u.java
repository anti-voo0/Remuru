package androidx.camera.core.processing;

import androidx.camera.core.b2;
import androidx.camera.core.c2;

/* JADX INFO: compiled from: ImageProcessorRequest.java */
/* JADX INFO: loaded from: classes.dex */
public class u implements b2.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @androidx.annotation.o0
    private final c2 f5384a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f5385b;

    public u(@androidx.annotation.o0 c2 c2Var, int i10) {
        this.f5384a = c2Var;
        this.f5385b = i10;
    }

    @Override // androidx.camera.core.b2.b
    @androidx.annotation.o0
    public c2 a() {
        return this.f5384a;
    }

    @Override // androidx.camera.core.b2.b
    public int getOutputFormat() {
        return this.f5385b;
    }
}