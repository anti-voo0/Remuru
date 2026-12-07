package androidx.privacysandbox.ads.adservices.measurement;

import android.adservices.measurement.DeletionRequest;
import android.adservices.measurement.MeasurementManager;
import android.adservices.measurement.WebSourceParams;
import android.adservices.measurement.WebSourceRegistrationRequest;
import android.adservices.measurement.WebTriggerParams;
import android.adservices.measurement.WebTriggerRegistrationRequest;
import android.annotation.SuppressLint;
import android.content.Context;
import android.net.Uri;
import android.view.InputEvent;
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

/* JADX INFO: compiled from: MeasurementManager.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b&\u0018\u0000 \u00072\u00020\u0001:\u0002\u0007\u001aB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H¦@ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bJ%\u0010\r\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH§@ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000eJ\u001b\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\tH§@ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011J\u001b\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0012H§@ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0015J\u001b\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0016H§@ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018J\u0013\u0010\u001a\u001a\u00020\u0019H§@ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u001b\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001c"}, d2 = {"Landroidx/privacysandbox/ads/adservices/measurement/j0;", "", "<init>", "()V", "Landroidx/privacysandbox/ads/adservices/measurement/a;", "deletionRequest", "", "a", "(Landroidx/privacysandbox/ads/adservices/measurement/a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/net/Uri;", "attributionSource", "Landroid/view/InputEvent;", "inputEvent", "d", "(Landroid/net/Uri;Landroid/view/InputEvent;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "trigger", "e", "(Landroid/net/Uri;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/privacysandbox/ads/adservices/measurement/l0;", "request", "f", "(Landroidx/privacysandbox/ads/adservices/measurement/l0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/privacysandbox/ads/adservices/measurement/n0;", "g", "(Landroidx/privacysandbox/ads/adservices/measurement/n0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "b", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ads-adservices_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final b f61102a = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f61103b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f61104c = 1;

    /* JADX INFO: compiled from: MeasurementManager.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\u000b¨\u0006\r"}, d2 = {"Landroidx/privacysandbox/ads/adservices/measurement/j0$b;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Landroidx/privacysandbox/ads/adservices/measurement/j0;", "a", "(Landroid/content/Context;)Landroidx/privacysandbox/ads/adservices/measurement/j0;", "", "MEASUREMENT_API_STATE_DISABLED", "I", "MEASUREMENT_API_STATE_ENABLED", "ads-adservices_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class b {
        private b() {
        }

        @JvmStatic
        @qd.m
        @SuppressLint({"NewApi", "ClassVerificationFailure"})
        public final j0 a(@qd.l Context context) {
            Intrinsics.p(context, "context");
            androidx.privacysandbox.ads.adservices.internal.a aVar = androidx.privacysandbox.ads.adservices.internal.a.f61030a;
            aVar.a();
            if (aVar.a() >= 5) {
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
    public static final j0 c(@qd.l Context context) {
        return f61102a.a(context);
    }

    @qd.m
    public abstract Object a(@qd.l androidx.privacysandbox.ads.adservices.measurement.a aVar, @qd.l Continuation<? super Unit> continuation);

    @qd.m
    @b1("android.permission.ACCESS_ADSERVICES_ATTRIBUTION")
    public abstract Object b(@qd.l Continuation<? super Integer> continuation);

    @qd.m
    @b1("android.permission.ACCESS_ADSERVICES_ATTRIBUTION")
    public abstract Object d(@qd.l Uri uri, @qd.m InputEvent inputEvent, @qd.l Continuation<? super Unit> continuation);

    @qd.m
    @b1("android.permission.ACCESS_ADSERVICES_ATTRIBUTION")
    public abstract Object e(@qd.l Uri uri, @qd.l Continuation<? super Unit> continuation);

    @qd.m
    @b1("android.permission.ACCESS_ADSERVICES_ATTRIBUTION")
    public abstract Object f(@qd.l l0 l0Var, @qd.l Continuation<? super Unit> continuation);

    @qd.m
    @b1("android.permission.ACCESS_ADSERVICES_ATTRIBUTION")
    public abstract Object g(@qd.l n0 n0Var, @qd.l Continuation<? super Unit> continuation);

    /* JADX INFO: compiled from: MeasurementManager.kt */
    @Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0011\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J#\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00122\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\n\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ#\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00122\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u001b0\u0012H\u0002¢\u0006\u0004\b\u001d\u0010\u0016J\u001b\u0010 \u001a\u00020\u001f2\u0006\u0010\u001e\u001a\u00020\tH\u0097@ø\u0001\u0000¢\u0006\u0004\b \u0010!J%\u0010&\u001a\u00020\u001f2\u0006\u0010#\u001a\u00020\"2\b\u0010%\u001a\u0004\u0018\u00010$H\u0097@ø\u0001\u0000¢\u0006\u0004\b&\u0010'J\u001b\u0010)\u001a\u00020\u001f2\u0006\u0010(\u001a\u00020\"H\u0097@ø\u0001\u0000¢\u0006\u0004\b)\u0010*J\u001b\u0010+\u001a\u00020\u001f2\u0006\u0010\n\u001a\u00020\u000eH\u0097@ø\u0001\u0000¢\u0006\u0004\b+\u0010,J\u001b\u0010-\u001a\u00020\u001f2\u0006\u0010\n\u001a\u00020\u0017H\u0097@ø\u0001\u0000¢\u0006\u0004\b-\u0010.J\u0013\u00100\u001a\u00020/H\u0097@ø\u0001\u0000¢\u0006\u0004\b0\u00101R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u00102\u0082\u0002\u0004\n\u0002\b\u0019¨\u00063"}, d2 = {"Landroidx/privacysandbox/ads/adservices/measurement/j0$a;", "Landroidx/privacysandbox/ads/adservices/measurement/j0;", "Landroid/adservices/measurement/MeasurementManager;", "mMeasurementManager", "<init>", "(Landroid/adservices/measurement/MeasurementManager;)V", "Landroid/content/Context;", "context", "(Landroid/content/Context;)V", "Landroidx/privacysandbox/ads/adservices/measurement/a;", "request", "Landroid/adservices/measurement/DeletionRequest;", "l", "(Landroidx/privacysandbox/ads/adservices/measurement/a;)Landroid/adservices/measurement/DeletionRequest;", "Landroidx/privacysandbox/ads/adservices/measurement/l0;", "Landroid/adservices/measurement/WebSourceRegistrationRequest;", "n", "(Landroidx/privacysandbox/ads/adservices/measurement/l0;)Landroid/adservices/measurement/WebSourceRegistrationRequest;", "", "Landroidx/privacysandbox/ads/adservices/measurement/k0;", "Landroid/adservices/measurement/WebSourceParams;", "m", "(Ljava/util/List;)Ljava/util/List;", "Landroidx/privacysandbox/ads/adservices/measurement/n0;", "Landroid/adservices/measurement/WebTriggerRegistrationRequest;", "p", "(Landroidx/privacysandbox/ads/adservices/measurement/n0;)Landroid/adservices/measurement/WebTriggerRegistrationRequest;", "Landroidx/privacysandbox/ads/adservices/measurement/m0;", "Landroid/adservices/measurement/WebTriggerParams;", "o", "deletionRequest", "", "a", "(Landroidx/privacysandbox/ads/adservices/measurement/a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/net/Uri;", "attributionSource", "Landroid/view/InputEvent;", "inputEvent", "d", "(Landroid/net/Uri;Landroid/view/InputEvent;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "trigger", "e", "(Landroid/net/Uri;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "f", "(Landroidx/privacysandbox/ads/adservices/measurement/l0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "g", "(Landroidx/privacysandbox/ads/adservices/measurement/n0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "b", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/adservices/measurement/MeasurementManager;", "ads-adservices_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SuppressLint({"NewApi", "ClassVerificationFailure"})
    @y0(extension = 1000000, version = 5)
    @SourceDebugExtension({"SMAP\nMeasurementManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MeasurementManager.kt\nandroidx/privacysandbox/ads/adservices/measurement/MeasurementManager$Api33Ext5Impl\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,263:1\n314#2,11:264\n314#2,11:275\n314#2,11:286\n314#2,11:297\n314#2,11:308\n314#2,11:319\n*S KotlinDebug\n*F\n+ 1 MeasurementManager.kt\nandroidx/privacysandbox/ads/adservices/measurement/MeasurementManager$Api33Ext5Impl\n*L\n106#1:264,11\n131#1:275,11\n144#1:286,11\n155#1:297,11\n193#1:308,11\n226#1:319,11\n*E\n"})
    private static final class a extends j0 {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @qd.l
        private final MeasurementManager f61105d;

        public a(@qd.l MeasurementManager mMeasurementManager) {
            Intrinsics.p(mMeasurementManager, "mMeasurementManager");
            this.f61105d = mMeasurementManager;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final DeletionRequest l(androidx.privacysandbox.ads.adservices.measurement.a aVar) {
            DeletionRequest deletionRequestBuild = w.a().setDeletionMode(aVar.a()).setMatchBehavior(aVar.d()).setStart(aVar.f()).setEnd(aVar.c()).setDomainUris(aVar.b()).setOriginUris(aVar.e()).build();
            Intrinsics.o(deletionRequestBuild, "Builder()\n              …\n                .build()");
            return deletionRequestBuild;
        }

        private final List<WebSourceParams> m(List<k0> list) {
            ArrayList arrayList = new ArrayList();
            for (k0 k0Var : list) {
                v.a();
                WebSourceParams webSourceParamsBuild = u.a(k0Var.b()).setDebugKeyAllowed(k0Var.a()).build();
                Intrinsics.o(webSourceParamsBuild, "Builder(param.registrati…                 .build()");
                arrayList.add(webSourceParamsBuild);
            }
            return arrayList;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final WebSourceRegistrationRequest n(l0 l0Var) {
            z.a();
            WebSourceRegistrationRequest webSourceRegistrationRequestBuild = y.a(m(l0Var.f()), l0Var.c()).setWebDestination(l0Var.e()).setAppDestination(l0Var.a()).setInputEvent(l0Var.b()).setVerifiedDestination(l0Var.d()).build();
            Intrinsics.o(webSourceRegistrationRequestBuild, "Builder(\n               …\n                .build()");
            return webSourceRegistrationRequestBuild;
        }

        private final List<WebTriggerParams> o(List<m0> list) {
            ArrayList arrayList = new ArrayList();
            for (m0 m0Var : list) {
                t.a();
                WebTriggerParams webTriggerParamsBuild = s.a(m0Var.b()).setDebugKeyAllowed(m0Var.a()).build();
                Intrinsics.o(webTriggerParamsBuild, "Builder(param.registrati…                 .build()");
                arrayList.add(webTriggerParamsBuild);
            }
            return arrayList;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final WebTriggerRegistrationRequest p(n0 n0Var) {
            b0.a();
            WebTriggerRegistrationRequest webTriggerRegistrationRequestBuild = a0.a(o(n0Var.b()), n0Var.a()).build();
            Intrinsics.o(webTriggerRegistrationRequestBuild, "Builder(\n               …\n                .build()");
            return webTriggerRegistrationRequestBuild;
        }

        @Override // androidx.privacysandbox.ads.adservices.measurement.j0
        @qd.m
        @androidx.annotation.u
        public Object a(@qd.l androidx.privacysandbox.ads.adservices.measurement.a aVar, @qd.l Continuation<? super Unit> continuation) {
            kotlinx.coroutines.p pVar = new kotlinx.coroutines.p(IntrinsicsKt.e(continuation), 1);
            pVar.j0();
            this.f61105d.deleteRegistrations(l(aVar), new androidx.media3.exoplayer.dash.offline.b(), androidx.core.os.w.a(pVar));
            Object objX = pVar.x();
            return objX == CoroutineSingletons.COROUTINE_SUSPENDED ? objX : Unit.f107790a;
        }

        @Override // androidx.privacysandbox.ads.adservices.measurement.j0
        @qd.m
        @androidx.annotation.u
        @b1("android.permission.ACCESS_ADSERVICES_ATTRIBUTION")
        public Object b(@qd.l Continuation<? super Integer> continuation) {
            kotlinx.coroutines.p pVar = new kotlinx.coroutines.p(IntrinsicsKt.e(continuation), 1);
            pVar.j0();
            this.f61105d.getMeasurementApiStatus(new androidx.media3.exoplayer.dash.offline.b(), androidx.core.os.w.a(pVar));
            Object objX = pVar.x();
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            return objX;
        }

        @Override // androidx.privacysandbox.ads.adservices.measurement.j0
        @qd.m
        @androidx.annotation.u
        @b1("android.permission.ACCESS_ADSERVICES_ATTRIBUTION")
        public Object d(@qd.l Uri uri, @qd.m InputEvent inputEvent, @qd.l Continuation<? super Unit> continuation) {
            kotlinx.coroutines.p pVar = new kotlinx.coroutines.p(IntrinsicsKt.e(continuation), 1);
            pVar.j0();
            this.f61105d.registerSource(uri, inputEvent, new androidx.media3.exoplayer.dash.offline.b(), androidx.core.os.w.a(pVar));
            Object objX = pVar.x();
            return objX == CoroutineSingletons.COROUTINE_SUSPENDED ? objX : Unit.f107790a;
        }

        @Override // androidx.privacysandbox.ads.adservices.measurement.j0
        @qd.m
        @androidx.annotation.u
        @b1("android.permission.ACCESS_ADSERVICES_ATTRIBUTION")
        public Object e(@qd.l Uri uri, @qd.l Continuation<? super Unit> continuation) {
            kotlinx.coroutines.p pVar = new kotlinx.coroutines.p(IntrinsicsKt.e(continuation), 1);
            pVar.j0();
            this.f61105d.registerTrigger(uri, new androidx.media3.exoplayer.dash.offline.b(), androidx.core.os.w.a(pVar));
            Object objX = pVar.x();
            return objX == CoroutineSingletons.COROUTINE_SUSPENDED ? objX : Unit.f107790a;
        }

        @Override // androidx.privacysandbox.ads.adservices.measurement.j0
        @qd.m
        @androidx.annotation.u
        @b1("android.permission.ACCESS_ADSERVICES_ATTRIBUTION")
        public Object f(@qd.l l0 l0Var, @qd.l Continuation<? super Unit> continuation) {
            kotlinx.coroutines.p pVar = new kotlinx.coroutines.p(IntrinsicsKt.e(continuation), 1);
            pVar.j0();
            this.f61105d.registerWebSource(n(l0Var), new androidx.media3.exoplayer.dash.offline.b(), androidx.core.os.w.a(pVar));
            Object objX = pVar.x();
            return objX == CoroutineSingletons.COROUTINE_SUSPENDED ? objX : Unit.f107790a;
        }

        @Override // androidx.privacysandbox.ads.adservices.measurement.j0
        @qd.m
        @androidx.annotation.u
        @b1("android.permission.ACCESS_ADSERVICES_ATTRIBUTION")
        public Object g(@qd.l n0 n0Var, @qd.l Continuation<? super Unit> continuation) {
            kotlinx.coroutines.p pVar = new kotlinx.coroutines.p(IntrinsicsKt.e(continuation), 1);
            pVar.j0();
            this.f61105d.registerWebTrigger(p(n0Var), new androidx.media3.exoplayer.dash.offline.b(), androidx.core.os.w.a(pVar));
            Object objX = pVar.x();
            return objX == CoroutineSingletons.COROUTINE_SUSPENDED ? objX : Unit.f107790a;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public a(@qd.l Context context) {
            Intrinsics.p(context, "context");
            Object systemService = context.getSystemService((Class<Object>) g.a());
            Intrinsics.o(systemService, "context.getSystemService…:class.java\n            )");
            this(h.a(systemService));
        }
    }
}