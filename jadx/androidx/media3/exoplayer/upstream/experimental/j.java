package androidx.media3.exoplayer.upstream.experimental;

import androidx.media3.exoplayer.upstream.experimental.l;
import java.util.Deque;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class j implements l.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f54241a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ androidx.media3.common.util.k f54242b;

    public /* synthetic */ j(long j10, androidx.media3.common.util.k kVar) {
        this.f54241a = j10;
        this.f54242b = kVar;
    }

    @Override // androidx.media3.exoplayer.upstream.experimental.l.b
    public final boolean a(Deque deque) {
        return l.c(this.f54241a, this.f54242b, deque);
    }
}