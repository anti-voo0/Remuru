package coil3.gif.internal;

import android.graphics.Canvas;
import android.graphics.PostProcessor;
import coil3.gif.h;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class d implements PostProcessor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h f69087a;

    public /* synthetic */ d(h hVar) {
        this.f69087a = hVar;
    }

    @Override // android.graphics.PostProcessor
    public final int onPostProcess(Canvas canvas) {
        return e.e(this.f69087a, canvas);
    }
}