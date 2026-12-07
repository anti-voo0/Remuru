package androidx.camera.core.processing;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Edge.java */
/* JADX INFO: loaded from: classes.dex */
public class t<T> implements androidx.core.util.e<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private androidx.core.util.e<T> f5382a;

    public void a(@androidx.annotation.o0 androidx.core.util.e<T> eVar) {
        this.f5382a = eVar;
    }

    @Override // androidx.core.util.e
    public void accept(@androidx.annotation.o0 T t10) {
        Intrinsics.n(this.f5382a, "Listener is not set.");
        this.f5382a.accept(t10);
    }
}