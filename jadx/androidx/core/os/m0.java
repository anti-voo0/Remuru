package androidx.core.os;

import android.os.Bundle;
import android.os.CancellationSignal;
import androidx.annotation.x0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Profiling.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0007\u0018\u00002\u00020\u0001B-\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\f\u0010\u0017¨\u0006\u0018"}, d2 = {"Landroidx/core/os/m0;", "", "", "profilingType", "Landroid/os/Bundle;", "params", "", "tag", "Landroid/os/CancellationSignal;", "cancellationSignal", "<init>", "(ILandroid/os/Bundle;Ljava/lang/String;Landroid/os/CancellationSignal;)V", "a", "I", "c", "()I", "b", "Landroid/os/Bundle;", "()Landroid/os/Bundle;", "Ljava/lang/String;", "d", "()Ljava/lang/String;", "Landroid/os/CancellationSignal;", "()Landroid/os/CancellationSignal;", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@x0(api = 35)
public final class m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f43246a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final Bundle f43247b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.m
    private final String f43248c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.m
    private final CancellationSignal f43249d;

    public m0(int i10, @qd.l Bundle params, @qd.m String str, @qd.m CancellationSignal cancellationSignal) {
        Intrinsics.p(params, "params");
        this.f43246a = i10;
        this.f43247b = params;
        this.f43248c = str;
        this.f43249d = cancellationSignal;
    }

    @qd.m
    public final CancellationSignal a() {
        return this.f43249d;
    }

    @qd.l
    public final Bundle b() {
        return this.f43247b;
    }

    public final int c() {
        return this.f43246a;
    }

    @qd.m
    public final String d() {
        return this.f43248c;
    }
}