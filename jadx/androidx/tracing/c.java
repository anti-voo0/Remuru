package androidx.tracing;

import android.os.Trace;
import androidx.annotation.o0;
import androidx.annotation.x0;

/* JADX INFO: compiled from: TraceApi18Impl.java */
/* JADX INFO: loaded from: classes3.dex */
@x0(18)
final class c {
    private c() {
    }

    public static void a(@o0 String str) {
        Trace.beginSection(str);
    }

    public static void b() {
        Trace.endSection();
    }
}