package androidx.work.impl.utils;

import android.net.NetworkRequest;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NetworkRequestCompat.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0004\bÃ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"Landroidx/work/impl/utils/c0;", "", "<init>", "()V", "Landroid/net/NetworkRequest;", "request", "", "a", "(Landroid/net/NetworkRequest;)[I", "b", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@androidx.annotation.x0(31)
final class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final c0 f65721a = new c0();

    private c0() {
    }

    @qd.l
    public final int[] a(@qd.l NetworkRequest request) {
        Intrinsics.p(request, "request");
        int[] iArrA = b0.a(request);
        Intrinsics.o(iArrA, "request.capabilities");
        return iArrA;
    }

    @qd.l
    public final int[] b(@qd.l NetworkRequest request) {
        Intrinsics.p(request, "request");
        int[] iArrA = a0.a(request);
        Intrinsics.o(iArrA, "request.transportTypes");
        return iArrA;
    }
}