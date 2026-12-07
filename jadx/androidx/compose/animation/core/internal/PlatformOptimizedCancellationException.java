package androidx.compose.animation.core.internal;

import androidx.compose.runtime.internal.y0;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import qd.l;
import qd.m;
import s.b;

/* JADX INFO: compiled from: PlatformOptimizedCancellationException.jvmAndAndroid.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\b!\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\t"}, d2 = {"Landroidx/compose/animation/core/internal/PlatformOptimizedCancellationException;", "Ljava/util/concurrent/CancellationException;", "Lkotlinx/coroutines/CancellationException;", "message", "", "<init>", "(Ljava/lang/String;)V", "fillInStackTrace", "", "animation-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
public abstract class PlatformOptimizedCancellationException extends CancellationException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f6663a = 8;

    public PlatformOptimizedCancellationException() {
        this(null, 1, null);
    }

    @Override // java.lang.Throwable
    @l
    public Throwable fillInStackTrace() {
        setStackTrace(b.f118504a);
        return this;
    }

    public PlatformOptimizedCancellationException(@m String str) {
        super(str);
    }

    public PlatformOptimizedCancellationException(String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        super((i10 & 1) != 0 ? null : str);
    }
}