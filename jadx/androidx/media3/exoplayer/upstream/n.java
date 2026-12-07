package androidx.media3.exoplayer.upstream;

import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class n implements androidx.media3.common.util.r {
    @Override // androidx.media3.common.util.r
    public final void accept(Object obj) {
        ((ExecutorService) obj).shutdown();
    }
}