package androidx.compose.runtime.internal;

import kotlin.Metadata;
import kotlin.jvm.JvmName;

/* JADX INFO: compiled from: Thread.jvmAndAndroid.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u000f\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"", "a", "()J", "", "b", "()Ljava/lang/String;", "runtime"}, k = 2, mv = {2, 1, 0}, xi = 48)
@JvmName(name = "Thread_jvmKt")
public final class c1 {
    public static final long a() {
        return Thread.currentThread().getId();
    }

    @qd.l
    public static final String b() {
        return Thread.currentThread().getName();
    }
}