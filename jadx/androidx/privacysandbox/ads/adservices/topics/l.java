package androidx.privacysandbox.ads.adservices.topics;

import android.adservices.topics.GetTopicsRequest;
import android.annotation.SuppressLint;
import android.content.Context;
import androidx.annotation.c1;
import androidx.annotation.y0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TopicsManagerApi33Ext5Impl.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0010¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Landroidx/privacysandbox/ads/adservices/topics/l;", "Landroidx/privacysandbox/ads/adservices/topics/t;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroidx/privacysandbox/ads/adservices/topics/a;", "request", "Landroid/adservices/topics/GetTopicsRequest;", "e", "(Landroidx/privacysandbox/ads/adservices/topics/a;)Landroid/adservices/topics/GetTopicsRequest;", "ads-adservices_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SuppressLint({"NewApi", "ClassVerificationFailure"})
@y0(extension = 1000000, version = 5)
@c1({c1.a.LIBRARY})
public final class l extends t {
    /* JADX WARN: Illegal instructions before constructor call */
    public l(@qd.l Context context) {
        Intrinsics.p(context, "context");
        Object systemService = context.getSystemService((Class<Object>) e.a());
        Intrinsics.o(systemService, "context.getSystemService…opicsManager::class.java)");
        super(f.a(systemService));
    }

    @Override // androidx.privacysandbox.ads.adservices.topics.t
    @qd.l
    public GetTopicsRequest e(@qd.l a request) {
        Intrinsics.p(request, "request");
        GetTopicsRequest getTopicsRequestBuild = k.a().setAdsSdkName(request.a()).setShouldRecordObservation(request.b()).build();
        Intrinsics.o(getTopicsRequestBuild, "Builder()\n            .s…ion)\n            .build()");
        return getTopicsRequestBuild;
    }
}