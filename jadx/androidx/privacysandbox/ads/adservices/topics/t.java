package androidx.privacysandbox.ads.adservices.topics;

import android.adservices.topics.GetTopicsRequest;
import android.adservices.topics.GetTopicsResponse;
import android.adservices.topics.Topic;
import android.adservices.topics.TopicsManager;
import android.annotation.SuppressLint;
import androidx.annotation.b1;
import androidx.annotation.c1;
import androidx.annotation.u;
import androidx.annotation.y0;
import androidx.core.os.w;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: TopicsManagerImplCommon.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0017\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0083@ø\u0001\u0000¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0097@ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0010¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\bH\u0000¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0017"}, d2 = {"Landroidx/privacysandbox/ads/adservices/topics/t;", "Landroidx/privacysandbox/ads/adservices/topics/d;", "Landroid/adservices/topics/TopicsManager;", "mTopicsManager", "<init>", "(Landroid/adservices/topics/TopicsManager;)V", "Landroid/adservices/topics/GetTopicsRequest;", "getTopicsRequest", "Landroid/adservices/topics/GetTopicsResponse;", "h", "(Landroid/adservices/topics/GetTopicsRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/privacysandbox/ads/adservices/topics/a;", "request", "Landroidx/privacysandbox/ads/adservices/topics/b;", "a", "(Landroidx/privacysandbox/ads/adservices/topics/a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "e", "(Landroidx/privacysandbox/ads/adservices/topics/a;)Landroid/adservices/topics/GetTopicsRequest;", "response", "f", "(Landroid/adservices/topics/GetTopicsResponse;)Landroidx/privacysandbox/ads/adservices/topics/b;", "b", "Landroid/adservices/topics/TopicsManager;", "ads-adservices_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SuppressLint({"NewApi"})
@y0(extension = 1000000, version = 4)
@c1({c1.a.LIBRARY})
@SourceDebugExtension({"SMAP\nTopicsManagerImplCommon.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TopicsManagerImplCommon.kt\nandroidx/privacysandbox/ads/adservices/topics/TopicsManagerImplCommon\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,54:1\n314#2,11:55\n*S KotlinDebug\n*F\n+ 1 TopicsManagerImplCommon.kt\nandroidx/privacysandbox/ads/adservices/topics/TopicsManagerImplCommon\n*L\n28#1:55,11\n*E\n"})
public class t extends d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final TopicsManager f61133b;

    /* JADX INFO: compiled from: TopicsManagerImplCommon.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "androidx.privacysandbox.ads.adservices.topics.TopicsManagerImplCommon", f = "TopicsManagerImplCommon.kt", i = {}, l = {22}, m = "getTopics$suspendImpl", n = {}, s = {})
    static final class a extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f61134a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f61135b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f61137d;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f61135b = obj;
            this.f61137d |= Integer.MIN_VALUE;
            return t.g(t.this, null, this);
        }
    }

    public t(@qd.l TopicsManager mTopicsManager) {
        Intrinsics.p(mTopicsManager, "mTopicsManager");
        this.f61133b = mTopicsManager;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @u
    @b1("android.permission.ACCESS_ADSERVICES_TOPICS")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static Object g(t tVar, androidx.privacysandbox.ads.adservices.topics.a aVar, Continuation<? super b> continuation) {
        a aVar2;
        if (continuation instanceof a) {
            aVar2 = (a) continuation;
            int i10 = aVar2.f61137d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar2.f61137d = i10 - Integer.MIN_VALUE;
            } else {
                aVar2 = tVar.new a(continuation);
            }
        }
        Object objH = aVar2.f61135b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = aVar2.f61137d;
        if (i11 == 0) {
            ResultKt.n(objH);
            GetTopicsRequest getTopicsRequestE = tVar.e(aVar);
            aVar2.f61134a = tVar;
            aVar2.f61137d = 1;
            objH = tVar.h(getTopicsRequestE, aVar2);
            if (objH == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            tVar = (t) aVar2.f61134a;
            ResultKt.n(objH);
        }
        return tVar.f(m.a(objH));
    }

    /* JADX INFO: Access modifiers changed from: private */
    @b1("android.permission.ACCESS_ADSERVICES_TOPICS")
    public final Object h(GetTopicsRequest getTopicsRequest, Continuation<? super GetTopicsResponse> continuation) {
        kotlinx.coroutines.p pVar = new kotlinx.coroutines.p(IntrinsicsKt.e(continuation), 1);
        pVar.j0();
        this.f61133b.getTopics(getTopicsRequest, new androidx.media3.exoplayer.dash.offline.b(), w.a(pVar));
        Object objX = pVar.x();
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        return objX;
    }

    @Override // androidx.privacysandbox.ads.adservices.topics.d
    @qd.m
    @u
    @b1("android.permission.ACCESS_ADSERVICES_TOPICS")
    public Object a(@qd.l androidx.privacysandbox.ads.adservices.topics.a aVar, @qd.l Continuation<? super b> continuation) {
        return g(this, aVar, continuation);
    }

    @qd.l
    public GetTopicsRequest e(@qd.l androidx.privacysandbox.ads.adservices.topics.a request) {
        Intrinsics.p(request, "request");
        GetTopicsRequest getTopicsRequestBuild = k.a().setAdsSdkName(request.a()).build();
        Intrinsics.o(getTopicsRequestBuild, "Builder()\n            .s…ame)\n            .build()");
        return getTopicsRequestBuild;
    }

    @qd.l
    public final b f(@qd.l GetTopicsResponse response) {
        Intrinsics.p(response, "response");
        ArrayList arrayList = new ArrayList();
        Iterator it = response.getTopics().iterator();
        while (it.hasNext()) {
            Topic topicA = o.a(it.next());
            arrayList.add(new c(topicA.getTaxonomyVersion(), topicA.getModelVersion(), topicA.getTopicId()));
        }
        return new b(arrayList);
    }
}