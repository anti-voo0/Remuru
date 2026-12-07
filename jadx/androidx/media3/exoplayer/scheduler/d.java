package androidx.media3.exoplayer.scheduler;

import androidx.media3.common.util.h1;

/* JADX INFO: compiled from: Scheduler.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public interface d {
    boolean a(Requirements requirements, String str, String str2);

    Requirements b(Requirements requirements);

    boolean cancel();
}