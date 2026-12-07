package androidx.work.impl.utils;

import android.net.NetworkRequest;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: NetworkRequestCompat.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0011\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\u0011\u0010\u000fJ\u001f\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Landroidx/work/impl/utils/x;", "", "<init>", "()V", "", "capabilities", "transports", "Landroid/net/NetworkRequest;", "a", "([I[I)Landroid/net/NetworkRequest;", "request", "", "capability", "", "c", "(Landroid/net/NetworkRequest;I)Z", "transport", "d", "Landroidx/work/impl/utils/d0;", "b", "([I[I)Landroidx/work/impl/utils/d0;", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@androidx.annotation.x0(28)
@SourceDebugExtension({"SMAP\nNetworkRequestCompat.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NetworkRequestCompat.kt\nandroidx/work/impl/utils/NetworkRequest28\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,177:1\n13600#2,2:178\n13600#2,2:180\n13600#2,2:182\n*S KotlinDebug\n*F\n+ 1 NetworkRequestCompat.kt\nandroidx/work/impl/utils/NetworkRequest28\n*L\n120#1:178,2\n137#1:180,2\n154#1:182,2\n*E\n"})
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final x f65850a = new x();

    private x() {
    }

    @JvmStatic
    @qd.l
    public static final NetworkRequest a(@qd.l int[] capabilities, @qd.l int[] transports) {
        Intrinsics.p(capabilities, "capabilities");
        Intrinsics.p(transports, "transports");
        NetworkRequest.Builder builder = new NetworkRequest.Builder();
        for (int i10 : capabilities) {
            try {
                builder.addCapability(i10);
            } catch (IllegalArgumentException unused) {
                androidx.work.d0 d0VarE = androidx.work.d0.e();
                d0.f65729b.getClass();
                String unused2 = d0.f65730c;
                d0VarE.getClass();
            }
        }
        for (int i11 : e0.f65734a) {
            if (!ArraysKt.z8(capabilities, i11)) {
                try {
                    builder.removeCapability(i11);
                } catch (IllegalArgumentException unused3) {
                    androidx.work.d0 d0VarE2 = androidx.work.d0.e();
                    d0.f65729b.getClass();
                    String unused4 = d0.f65730c;
                    d0VarE2.getClass();
                }
            }
        }
        for (int i12 : transports) {
            builder.addTransportType(i12);
        }
        NetworkRequest networkRequestBuild = builder.build();
        Intrinsics.o(networkRequestBuild, "networkRequest.build()");
        return networkRequestBuild;
    }

    @qd.l
    public final d0 b(@qd.l int[] capabilities, @qd.l int[] transports) {
        Intrinsics.p(capabilities, "capabilities");
        Intrinsics.p(transports, "transports");
        return new d0(a(capabilities, transports));
    }

    public final boolean c(@qd.l NetworkRequest request, int i10) {
        Intrinsics.p(request, "request");
        return request.hasCapability(i10);
    }

    public final boolean d(@qd.l NetworkRequest request, int i10) {
        Intrinsics.p(request, "request");
        return request.hasTransport(i10);
    }
}