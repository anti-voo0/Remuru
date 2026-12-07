package org.webrtc;

import org.webrtc.EglThread;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class l0 implements EglThread.ReleaseMonitor {
    @Override // org.webrtc.EglThread.ReleaseMonitor
    public final boolean onRelease(EglThread eglThread) {
        EglThread.b(eglThread);
        return true;
    }
}