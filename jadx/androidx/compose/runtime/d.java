package androidx.compose.runtime;

import android.os.Looper;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;

/* JADX INFO: compiled from: MonotonicFrameClock.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\"\u0014\u0010\u0003\u001a\u00020\u00008\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0001\u0010\u0002\"!\u0010\u000b\u001a\u00020\u00048FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u0012\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\b¨\u0006\f"}, d2 = {"", "a", "Z", "DisallowDefaultMonotonicFrameClock", "Landroidx/compose/runtime/a4;", "b", "Lkotlin/Lazy;", "c", "()Landroidx/compose/runtime/a4;", "d", "()V", "DefaultMonotonicFrameClock", "runtime"}, k = 5, mv = {2, 1, 0}, xi = 48, xs = "androidx/compose/runtime/ActualAndroid_androidKt")
final /* synthetic */ class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final boolean f30217a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private static final Lazy f30218b = LazyKt.c(new c());

    /* JADX INFO: Access modifiers changed from: private */
    public static final a4 b() {
        return Looper.getMainLooper() != null ? k1.f30822a : c2.f29569a;
    }

    @qd.l
    public static final a4 c() {
        return (a4) f30218b.getValue();
    }

    @Deprecated(message = "MonotonicFrameClocks are not globally applicable across platforms. Use an appropriate local clock.")
    public static /* synthetic */ void d() {
    }
}