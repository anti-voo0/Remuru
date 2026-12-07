package androidx.privacysandbox.ads.adservices.adselection;

import android.adservices.adselection.AdSelectionConfig;
import android.adservices.adselection.AdSelectionManager;
import android.adservices.adselection.AdSelectionOutcome;
import android.adservices.adselection.ReportImpressionRequest;
import android.adservices.common.AdSelectionSignals;
import android.adservices.common.AdTechIdentifier;
import android.annotation.SuppressLint;
import android.content.Context;
import android.net.Uri;
import androidx.annotation.b1;
import androidx.annotation.y0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: AdSelectionManager.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b&\u0018\u0000 \u000e2\u00020\u0001:\u0002\u000e\fB\t\b\u0000¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H§@ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH§@ø\u0001\u0000¢\u0006\u0004\b\f\u0010\r\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000f"}, d2 = {"Landroidx/privacysandbox/ads/adservices/adselection/v;", "", "<init>", "()V", "Landroidx/privacysandbox/ads/adservices/adselection/a;", "adSelectionConfig", "Landroidx/privacysandbox/ads/adservices/adselection/w;", "c", "(Landroidx/privacysandbox/ads/adservices/adselection/a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/privacysandbox/ads/adservices/adselection/x;", "reportImpressionRequest", "", "b", "(Landroidx/privacysandbox/ads/adservices/adselection/x;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "ads-adservices_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final b f60984a = new b();

    /* JADX INFO: compiled from: AdSelectionManager.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/privacysandbox/ads/adservices/adselection/v$b;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Landroidx/privacysandbox/ads/adservices/adselection/v;", "a", "(Landroid/content/Context;)Landroidx/privacysandbox/ads/adservices/adselection/v;", "ads-adservices_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class b {
        private b() {
        }

        @JvmStatic
        @qd.m
        @SuppressLint({"NewApi", "ClassVerificationFailure"})
        public final v a(@qd.l Context context) {
            Intrinsics.p(context, "context");
            if (androidx.privacysandbox.ads.adservices.internal.a.f61030a.a() >= 4) {
                return new a(context);
            }
            return null;
        }

        public b(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    @JvmStatic
    @qd.m
    @SuppressLint({"NewApi", "ClassVerificationFailure"})
    public static final v a(@qd.l Context context) {
        return f60984a.a(context);
    }

    @qd.m
    @b1("android.permission.ACCESS_ADSERVICES_CUSTOM_AUDIENCE")
    public abstract Object b(@qd.l x xVar, @qd.l Continuation<? super Unit> continuation);

    @qd.m
    @b1("android.permission.ACCESS_ADSERVICES_CUSTOM_AUDIENCE")
    public abstract Object c(@qd.l androidx.privacysandbox.ads.adservices.adselection.a aVar, @qd.l Continuation<? super w> continuation);

    /* JADX INFO: compiled from: AdSelectionManager.kt */
    @Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0011\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\bJ\u001b\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0083@ø\u0001\u0000¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J#\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ1\u0010\u001e\u001a\u0010\u0012\u0004\u0012\u00020\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u001d2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00120\u001dH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010\"\u001a\u00020!2\u0006\u0010 \u001a\u00020\u000bH\u0002¢\u0006\u0004\b\"\u0010#J\u0017\u0010&\u001a\u00020%2\u0006\u0010\u000f\u001a\u00020$H\u0002¢\u0006\u0004\b&\u0010'J\u001b\u0010(\u001a\u00020!2\u0006\u0010\n\u001a\u00020\u000eH\u0097@ø\u0001\u0000¢\u0006\u0004\b(\u0010)J\u001b\u0010,\u001a\u00020+2\u0006\u0010*\u001a\u00020$H\u0097@ø\u0001\u0000¢\u0006\u0004\b,\u0010-R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010.\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006/"}, d2 = {"Landroidx/privacysandbox/ads/adservices/adselection/v$a;", "Landroidx/privacysandbox/ads/adservices/adselection/v;", "Landroid/adservices/adselection/AdSelectionManager;", "mAdSelectionManager", "<init>", "(Landroid/adservices/adselection/AdSelectionManager;)V", "Landroid/content/Context;", "context", "(Landroid/content/Context;)V", "Landroid/adservices/adselection/AdSelectionConfig;", "adSelectionConfig", "Landroid/adservices/adselection/AdSelectionOutcome;", "m", "(Landroid/adservices/adselection/AdSelectionConfig;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/privacysandbox/ads/adservices/adselection/a;", "request", "g", "(Landroidx/privacysandbox/ads/adservices/adselection/a;)Landroid/adservices/adselection/AdSelectionConfig;", "Lk3/b;", "Landroid/adservices/common/AdSelectionSignals;", "h", "(Lk3/b;)Landroid/adservices/common/AdSelectionSignals;", "", "Lk3/c;", "buyers", "", "Landroid/adservices/common/AdTechIdentifier;", "i", "(Ljava/util/List;)Ljava/util/List;", "", "j", "(Ljava/util/Map;)Ljava/util/Map;", "response", "Landroidx/privacysandbox/ads/adservices/adselection/w;", "l", "(Landroid/adservices/adselection/AdSelectionOutcome;)Landroidx/privacysandbox/ads/adservices/adselection/w;", "Landroidx/privacysandbox/ads/adservices/adselection/x;", "Landroid/adservices/adselection/ReportImpressionRequest;", "k", "(Landroidx/privacysandbox/ads/adservices/adselection/x;)Landroid/adservices/adselection/ReportImpressionRequest;", "c", "(Landroidx/privacysandbox/ads/adservices/adselection/a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "reportImpressionRequest", "", "b", "(Landroidx/privacysandbox/ads/adservices/adselection/x;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/adservices/adselection/AdSelectionManager;", "ads-adservices_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SuppressLint({"NewApi", "ClassVerificationFailure"})
    @y0(extension = 1000000, version = 4)
    @SourceDebugExtension({"SMAP\nAdSelectionManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AdSelectionManager.kt\nandroidx/privacysandbox/ads/adservices/adselection/AdSelectionManager$Api33Ext4Impl\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,199:1\n314#2,11:200\n314#2,11:211\n*S KotlinDebug\n*F\n+ 1 AdSelectionManager.kt\nandroidx/privacysandbox/ads/adservices/adselection/AdSelectionManager$Api33Ext4Impl\n*L\n98#1:200,11\n162#1:211,11\n*E\n"})
    private static final class a extends v {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        private final AdSelectionManager f60985b;

        /* JADX INFO: renamed from: androidx.privacysandbox.ads.adservices.adselection.v$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: AdSelectionManager.kt */
        @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
        @DebugMetadata(c = "androidx.privacysandbox.ads.adservices.adselection.AdSelectionManager$Api33Ext4Impl", f = "AdSelectionManager.kt", i = {}, l = {org.objectweb.asm.w.E1}, m = "selectAds", n = {}, s = {})
        static final class C0548a extends ContinuationImpl {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            Object f60986a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ Object f60987b;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            int f60989d;

            C0548a(Continuation<? super C0548a> continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @qd.m
            public final Object invokeSuspend(@qd.l Object obj) {
                this.f60987b = obj;
                this.f60989d |= Integer.MIN_VALUE;
                return a.this.c(null, this);
            }
        }

        public a(@qd.l AdSelectionManager mAdSelectionManager) {
            Intrinsics.p(mAdSelectionManager, "mAdSelectionManager");
            this.f60985b = mAdSelectionManager;
        }

        private final AdSelectionConfig g(androidx.privacysandbox.ads.adservices.adselection.a aVar) {
            AdSelectionConfig adSelectionConfigA = h.a(g.a(f.a(e.a(d.a(c.a(u.a(t.a(j.a(), h(aVar.a())), i(aVar.b())), aVar.c()), p.a(aVar.e().a())), j(aVar.d())), h(aVar.f())), aVar.g()));
            Intrinsics.o(adSelectionConfigA, "Builder()\n              …\n                .build()");
            return adSelectionConfigA;
        }

        private final AdSelectionSignals h(k3.b bVar) {
            AdSelectionSignals adSelectionSignalsA = i.a(bVar.a());
            Intrinsics.o(adSelectionSignalsA, "fromString(request.signals)");
            return adSelectionSignalsA;
        }

        private final List<AdTechIdentifier> i(List<k3.c> list) {
            ArrayList arrayList = new ArrayList();
            Iterator<k3.c> it = list.iterator();
            while (it.hasNext()) {
                AdTechIdentifier adTechIdentifierA = p.a(it.next().a());
                Intrinsics.o(adTechIdentifierA, "fromString(buyer.identifier)");
                arrayList.add(adTechIdentifierA);
            }
            return arrayList;
        }

        private final Map<AdTechIdentifier, AdSelectionSignals> j(Map<k3.c, k3.b> map) {
            AdSelectionSignals adSelectionSignalsH;
            HashMap map2 = new HashMap();
            for (k3.c cVar : map.keySet()) {
                AdTechIdentifier adTechIdentifierA = p.a(cVar.a());
                Intrinsics.o(adTechIdentifierA, "fromString(key.identifier)");
                if (map.get(cVar) != null) {
                    k3.b bVar = map.get(cVar);
                    Intrinsics.m(bVar);
                    adSelectionSignalsH = h(bVar);
                } else {
                    adSelectionSignalsH = null;
                }
                map2.put(adTechIdentifierA, adSelectionSignalsH);
            }
            return map2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final ReportImpressionRequest k(x xVar) {
            l.a();
            return k.a(xVar.b(), g(xVar.a()));
        }

        private final w l(AdSelectionOutcome adSelectionOutcome) {
            long jA = q.a(adSelectionOutcome);
            Uri uriA = r.a(adSelectionOutcome);
            Intrinsics.o(uriA, "response.renderUri");
            return new w(jA, uriA);
        }

        /* JADX INFO: Access modifiers changed from: private */
        @b1("android.permission.ACCESS_ADSERVICES_CUSTOM_AUDIENCE")
        public final Object m(AdSelectionConfig adSelectionConfig, Continuation<? super AdSelectionOutcome> continuation) {
            kotlinx.coroutines.p pVar = new kotlinx.coroutines.p(IntrinsicsKt.e(continuation), 1);
            pVar.j0();
            s.a(this.f60985b, adSelectionConfig, new androidx.media3.exoplayer.dash.offline.b(), androidx.core.os.w.a(pVar));
            Object objX = pVar.x();
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            return objX;
        }

        @Override // androidx.privacysandbox.ads.adservices.adselection.v
        @qd.m
        @androidx.annotation.u
        @b1("android.permission.ACCESS_ADSERVICES_CUSTOM_AUDIENCE")
        public Object b(@qd.l x xVar, @qd.l Continuation<? super Unit> continuation) {
            kotlinx.coroutines.p pVar = new kotlinx.coroutines.p(IntrinsicsKt.e(continuation), 1);
            pVar.j0();
            n.a(this.f60985b, k(xVar), new androidx.media3.exoplayer.dash.offline.b(), androidx.core.os.w.a(pVar));
            Object objX = pVar.x();
            return objX == CoroutineSingletons.COROUTINE_SUSPENDED ? objX : Unit.f107790a;
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // androidx.privacysandbox.ads.adservices.adselection.v
        @qd.m
        @androidx.annotation.u
        @b1("android.permission.ACCESS_ADSERVICES_CUSTOM_AUDIENCE")
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public Object c(@qd.l androidx.privacysandbox.ads.adservices.adselection.a aVar, @qd.l Continuation<? super w> continuation) {
            C0548a c0548a;
            a aVar2;
            if (continuation instanceof C0548a) {
                c0548a = (C0548a) continuation;
                int i10 = c0548a.f60989d;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    c0548a.f60989d = i10 - Integer.MIN_VALUE;
                } else {
                    c0548a = new C0548a(continuation);
                }
            }
            Object objM = c0548a.f60987b;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i11 = c0548a.f60989d;
            if (i11 == 0) {
                ResultKt.n(objM);
                AdSelectionConfig adSelectionConfigG = g(aVar);
                c0548a.f60986a = this;
                c0548a.f60989d = 1;
                objM = m(adSelectionConfigG, c0548a);
                if (objM == coroutineSingletons) {
                    return coroutineSingletons;
                }
                aVar2 = this;
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                aVar2 = (a) c0548a.f60986a;
                ResultKt.n(objM);
            }
            return aVar2.l(o.a(objM));
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public a(@qd.l Context context) {
            Intrinsics.p(context, "context");
            Object systemService = context.getSystemService((Class<Object>) androidx.privacysandbox.ads.adservices.adselection.b.a());
            Intrinsics.o(systemService, "context.getSystemService…:class.java\n            )");
            this(m.a(systemService));
        }
    }
}