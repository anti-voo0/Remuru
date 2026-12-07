package t7;

import android.os.SystemClock;
import kotlin.Metadata;

/* JADX INFO: compiled from: AndroidSystemClock.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"Lt7/a;", "Ls7/c;", "<init>", "()V", "", "a", "()J", "f", "kronos-android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a implements s7.c {
    @Override // s7.c
    public long a() {
        return System.currentTimeMillis();
    }

    @Override // s7.c
    public long f() {
        return SystemClock.elapsedRealtime();
    }
}