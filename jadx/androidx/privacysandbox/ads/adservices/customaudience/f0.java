package androidx.privacysandbox.ads.adservices.customaudience;

import android.adservices.common.AdData;
import android.adservices.common.AdSelectionSignals;
import android.adservices.common.AdTechIdentifier;
import android.adservices.customaudience.CustomAudience;
import android.adservices.customaudience.CustomAudienceManager;
import android.adservices.customaudience.JoinCustomAudienceRequest;
import android.adservices.customaudience.LeaveCustomAudienceRequest;
import android.adservices.customaudience.TrustedBiddingData;
import android.annotation.SuppressLint;
import android.content.Context;
import androidx.annotation.b1;
import androidx.annotation.y0;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: CustomAudienceManager.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u0000 \u00072\u00020\u0001:\u0002\u0007\nB\t\b\u0000¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H§@ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\tH§@ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000b\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\f"}, d2 = {"Landroidx/privacysandbox/ads/adservices/customaudience/f0;", "", "<init>", "()V", "Landroidx/privacysandbox/ads/adservices/customaudience/g0;", "request", "", "a", "(Landroidx/privacysandbox/ads/adservices/customaudience/g0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/privacysandbox/ads/adservices/customaudience/h0;", "b", "(Landroidx/privacysandbox/ads/adservices/customaudience/h0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ads-adservices_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final b f61023a = new b();

    /* JADX INFO: compiled from: CustomAudienceManager.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/privacysandbox/ads/adservices/customaudience/f0$b;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Landroidx/privacysandbox/ads/adservices/customaudience/f0;", "a", "(Landroid/content/Context;)Landroidx/privacysandbox/ads/adservices/customaudience/f0;", "ads-adservices_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class b {
        private b() {
        }

        @JvmStatic
        @qd.m
        @SuppressLint({"NewApi", "ClassVerificationFailure"})
        public final f0 a(@qd.l Context context) {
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
    public static final f0 c(@qd.l Context context) {
        return f61023a.a(context);
    }

    @qd.m
    @b1("android.permission.ACCESS_ADSERVICES_CUSTOM_AUDIENCE")
    public abstract Object a(@qd.l g0 g0Var, @qd.l Continuation<? super Unit> continuation);

    @qd.m
    @b1("android.permission.ACCESS_ADSERVICES_CUSTOM_AUDIENCE")
    public abstract Object b(@qd.l h0 h0Var, @qd.l Continuation<? super Unit> continuation);

    /* JADX INFO: compiled from: CustomAudienceManager.kt */
    @Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0011\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\n\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J#\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00162\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0018\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u001b\u0010\"\u001a\u0004\u0018\u00010!2\b\u0010\u0018\u001a\u0004\u0018\u00010 H\u0002¢\u0006\u0004\b\"\u0010#J\u001b\u0010&\u001a\u0004\u0018\u00010%2\b\u0010\u0018\u001a\u0004\u0018\u00010$H\u0002¢\u0006\u0004\b&\u0010'J\u001b\u0010)\u001a\u00020(2\u0006\u0010\n\u001a\u00020\tH\u0097@ø\u0001\u0000¢\u0006\u0004\b)\u0010*J\u001b\u0010+\u001a\u00020(2\u0006\u0010\n\u001a\u00020\u000eH\u0097@ø\u0001\u0000¢\u0006\u0004\b+\u0010,R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010-\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006."}, d2 = {"Landroidx/privacysandbox/ads/adservices/customaudience/f0$a;", "Landroidx/privacysandbox/ads/adservices/customaudience/f0;", "Landroid/adservices/customaudience/CustomAudienceManager;", "customAudienceManager", "<init>", "(Landroid/adservices/customaudience/CustomAudienceManager;)V", "Landroid/content/Context;", "context", "(Landroid/content/Context;)V", "Landroidx/privacysandbox/ads/adservices/customaudience/g0;", "request", "Landroid/adservices/customaudience/JoinCustomAudienceRequest;", "k", "(Landroidx/privacysandbox/ads/adservices/customaudience/g0;)Landroid/adservices/customaudience/JoinCustomAudienceRequest;", "Landroidx/privacysandbox/ads/adservices/customaudience/h0;", "Landroid/adservices/customaudience/LeaveCustomAudienceRequest;", "l", "(Landroidx/privacysandbox/ads/adservices/customaudience/h0;)Landroid/adservices/customaudience/LeaveCustomAudienceRequest;", "Landroidx/privacysandbox/ads/adservices/customaudience/a;", "Landroid/adservices/customaudience/CustomAudience;", "j", "(Landroidx/privacysandbox/ads/adservices/customaudience/a;)Landroid/adservices/customaudience/CustomAudience;", "", "Lk3/a;", "input", "Landroid/adservices/common/AdData;", "g", "(Ljava/util/List;)Ljava/util/List;", "Lk3/c;", "Landroid/adservices/common/AdTechIdentifier;", "h", "(Lk3/c;)Landroid/adservices/common/AdTechIdentifier;", "Landroidx/privacysandbox/ads/adservices/customaudience/i0;", "Landroid/adservices/customaudience/TrustedBiddingData;", "m", "(Landroidx/privacysandbox/ads/adservices/customaudience/i0;)Landroid/adservices/customaudience/TrustedBiddingData;", "Lk3/b;", "Landroid/adservices/common/AdSelectionSignals;", "i", "(Lk3/b;)Landroid/adservices/common/AdSelectionSignals;", "", "a", "(Landroidx/privacysandbox/ads/adservices/customaudience/g0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "b", "(Landroidx/privacysandbox/ads/adservices/customaudience/h0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/adservices/customaudience/CustomAudienceManager;", "ads-adservices_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SuppressLint({"ClassVerificationFailure", "NewApi"})
    @y0(extension = 1000000, version = 4)
    @SourceDebugExtension({"SMAP\nCustomAudienceManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CustomAudienceManager.kt\nandroidx/privacysandbox/ads/adservices/customaudience/CustomAudienceManager$Api33Ext4Impl\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,220:1\n314#2,11:221\n314#2,11:232\n*S KotlinDebug\n*F\n+ 1 CustomAudienceManager.kt\nandroidx/privacysandbox/ads/adservices/customaudience/CustomAudienceManager$Api33Ext4Impl\n*L\n111#1:221,11\n123#1:232,11\n*E\n"})
    private static final class a extends f0 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        private final CustomAudienceManager f61024b;

        public a(@qd.l CustomAudienceManager customAudienceManager) {
            Intrinsics.p(customAudienceManager, "customAudienceManager");
            this.f61024b = customAudienceManager;
        }

        private final List<AdData> g(List<k3.a> list) {
            ArrayList arrayList = new ArrayList();
            for (k3.a aVar : list) {
                AdData adDataBuild = s.a().setMetadata(aVar.a()).setRenderUri(aVar.b()).build();
                Intrinsics.o(adDataBuild, "Builder()\n              …                 .build()");
                arrayList.add(adDataBuild);
            }
            return arrayList;
        }

        private final AdTechIdentifier h(k3.c cVar) {
            AdTechIdentifier adTechIdentifierA = androidx.privacysandbox.ads.adservices.adselection.p.a(cVar.a());
            Intrinsics.o(adTechIdentifierA, "fromString(input.identifier)");
            return adTechIdentifierA;
        }

        private final AdSelectionSignals i(k3.b bVar) {
            if (bVar == null) {
                return null;
            }
            return androidx.privacysandbox.ads.adservices.adselection.i.a(bVar.a());
        }

        private final CustomAudience j(androidx.privacysandbox.ads.adservices.customaudience.a aVar) {
            CustomAudience customAudienceA = f.a(e.a(d.a(c.a(e0.a(d0.a(c0.a(b0.a(a0.a(t.a().setActivationTime(aVar.a()), g(aVar.b())), aVar.c()), h(aVar.d())), aVar.e()), aVar.f()), aVar.g()), m(aVar.h())), i(aVar.i())));
            Intrinsics.o(customAudienceA, "Builder()\n              …\n                .build()");
            return customAudienceA;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final JoinCustomAudienceRequest k(g0 g0Var) {
            JoinCustomAudienceRequest joinCustomAudienceRequestBuild = v.a().setCustomAudience(j(g0Var.a())).build();
            Intrinsics.o(joinCustomAudienceRequestBuild, "Builder()\n              …\n                .build()");
            return joinCustomAudienceRequestBuild;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final LeaveCustomAudienceRequest l(h0 h0Var) {
            LeaveCustomAudienceRequest leaveCustomAudienceRequestBuild = u.a().setBuyer(h(h0Var.a())).setName(h0Var.b()).build();
            Intrinsics.o(leaveCustomAudienceRequestBuild, "Builder()\n              …\n                .build()");
            return leaveCustomAudienceRequestBuild;
        }

        private final TrustedBiddingData m(i0 i0Var) {
            if (i0Var == null) {
                return null;
            }
            return w.a().setTrustedBiddingKeys(i0Var.a()).setTrustedBiddingUri(i0Var.b()).build();
        }

        @Override // androidx.privacysandbox.ads.adservices.customaudience.f0
        @qd.m
        @androidx.annotation.u
        @b1("android.permission.ACCESS_ADSERVICES_CUSTOM_AUDIENCE")
        public Object a(@qd.l g0 g0Var, @qd.l Continuation<? super Unit> continuation) {
            kotlinx.coroutines.p pVar = new kotlinx.coroutines.p(IntrinsicsKt.e(continuation), 1);
            pVar.j0();
            androidx.privacysandbox.ads.adservices.customaudience.b.a(this.f61024b, k(g0Var), new androidx.media3.exoplayer.dash.offline.b(), androidx.core.os.w.a(pVar));
            Object objX = pVar.x();
            return objX == CoroutineSingletons.COROUTINE_SUSPENDED ? objX : Unit.f107790a;
        }

        @Override // androidx.privacysandbox.ads.adservices.customaudience.f0
        @qd.m
        @androidx.annotation.u
        @b1("android.permission.ACCESS_ADSERVICES_CUSTOM_AUDIENCE")
        public Object b(@qd.l h0 h0Var, @qd.l Continuation<? super Unit> continuation) {
            kotlinx.coroutines.p pVar = new kotlinx.coroutines.p(IntrinsicsKt.e(continuation), 1);
            pVar.j0();
            this.f61024b.leaveCustomAudience(l(h0Var), new androidx.media3.exoplayer.dash.offline.b(), androidx.core.os.w.a(pVar));
            Object objX = pVar.x();
            return objX == CoroutineSingletons.COROUTINE_SUSPENDED ? objX : Unit.f107790a;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public a(@qd.l Context context) {
            Intrinsics.p(context, "context");
            Object systemService = context.getSystemService((Class<Object>) m.a());
            Intrinsics.o(systemService, "context.getSystemService…:class.java\n            )");
            this(x.a(systemService));
        }
    }
}