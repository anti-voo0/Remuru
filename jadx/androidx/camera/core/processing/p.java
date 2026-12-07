package androidx.camera.core.processing;

import androidx.camera.core.g3;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class p implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g3 f5342a;

    public /* synthetic */ p(g3 g3Var) {
        this.f5342a = g3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f5342a.close();
    }
}