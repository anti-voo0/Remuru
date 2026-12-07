package org.webrtc;

import android.view.Choreographer;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class e1 implements Choreographer.FrameCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RenderSynchronizer f118051a;

    public /* synthetic */ e1(RenderSynchronizer renderSynchronizer) {
        this.f118051a = renderSynchronizer;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j10) {
        this.f118051a.onDisplayRefreshCycleBegin(j10);
    }
}