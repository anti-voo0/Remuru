package androidx.privacysandbox.ads.adservices.java.adselection;

import android.content.Context;
import androidx.annotation.b1;
import androidx.annotation.u;
import androidx.privacysandbox.ads.adservices.adselection.v;
import androidx.privacysandbox.ads.adservices.adselection.x;
import com.google.common.util.concurrent.t1;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.j1;
import kotlinx.coroutines.k;
import kotlinx.coroutines.r0;
import kotlinx.coroutines.s0;
import org.objectweb.asm.w;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: AdSelectionManagerFutures.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b&\u0018\u0000 \u000f2\u00020\u0001:\u0002\u000f\rB\t\b\u0000¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u00062\u0006\u0010\u000b\u001a\u00020\nH'¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Landroidx/privacysandbox/ads/adservices/java/adselection/a;", "", "<init>", "()V", "Landroidx/privacysandbox/ads/adservices/adselection/a;", "adSelectionConfig", "Lcom/google/common/util/concurrent/t1;", "Landroidx/privacysandbox/ads/adservices/adselection/w;", "c", "(Landroidx/privacysandbox/ads/adservices/adselection/a;)Lcom/google/common/util/concurrent/t1;", "Landroidx/privacysandbox/ads/adservices/adselection/x;", "reportImpressionRequest", "", "b", "(Landroidx/privacysandbox/ads/adservices/adselection/x;)Lcom/google/common/util/concurrent/t1;", "a", "ads-adservices-java_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    public static final b f61036a = new b();

    /* JADX INFO: renamed from: androidx.privacysandbox.ads.adservices.java.adselection.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AdSelectionManagerFutures.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0017¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\b2\u0006\u0010\r\u001a\u00020\fH\u0017¢\u0006\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0011¨\u0006\u0012"}, d2 = {"Landroidx/privacysandbox/ads/adservices/java/adselection/a$a;", "Landroidx/privacysandbox/ads/adservices/java/adselection/a;", "Landroidx/privacysandbox/ads/adservices/adselection/v;", "mAdSelectionManager", "<init>", "(Landroidx/privacysandbox/ads/adservices/adselection/v;)V", "Landroidx/privacysandbox/ads/adservices/adselection/a;", "adSelectionConfig", "Lcom/google/common/util/concurrent/t1;", "Landroidx/privacysandbox/ads/adservices/adselection/w;", "c", "(Landroidx/privacysandbox/ads/adservices/adselection/a;)Lcom/google/common/util/concurrent/t1;", "Landroidx/privacysandbox/ads/adservices/adselection/x;", "reportImpressionRequest", "", "b", "(Landroidx/privacysandbox/ads/adservices/adselection/x;)Lcom/google/common/util/concurrent/t1;", "Landroidx/privacysandbox/ads/adservices/adselection/v;", "ads-adservices-java_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    private static final class C0555a extends a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @m
        private final v f61037b;

        /* JADX INFO: renamed from: androidx.privacysandbox.ads.adservices.java.adselection.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: AdSelectionManagerFutures.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {1, 8, 0})
        @DebugMetadata(c = "androidx.privacysandbox.ads.adservices.java.adselection.AdSelectionManagerFutures$Api33Ext4JavaImpl$reportImpressionAsync$1", f = "AdSelectionManagerFutures.kt", i = {}, l = {104}, m = "invokeSuspend", n = {}, s = {})
        static final class C0556a extends SuspendLambda implements Function2<r0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f61038a;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ x f61040c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0556a(x xVar, Continuation<? super C0556a> continuation) {
                super(2, continuation);
                this.f61040c = xVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @l
            public final Continuation<Unit> create(@m Object obj, @l Continuation<?> continuation) {
                return C0555a.this.new C0556a(this.f61040c, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @m
            public final Object invokeSuspend(@l Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.f61038a;
                if (i10 == 0) {
                    ResultKt.n(obj);
                    v vVar = C0555a.this.f61037b;
                    Intrinsics.m(vVar);
                    x xVar = this.f61040c;
                    this.f61038a = 1;
                    if (vVar.b(xVar, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.n(obj);
                }
                return Unit.f107790a;
            }

            @Override // kotlin.jvm.functions.Function2
            @m
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(@l r0 r0Var, @m Continuation<? super Unit> continuation) {
                return ((C0556a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        /* JADX INFO: renamed from: androidx.privacysandbox.ads.adservices.java.adselection.a$a$b */
        /* JADX INFO: compiled from: AdSelectionManagerFutures.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "Landroidx/privacysandbox/ads/adservices/adselection/w;", "<anonymous>", "(Lkotlinx/coroutines/r0;)Landroidx/privacysandbox/ads/adservices/adselection/w;"}, k = 3, mv = {1, 8, 0})
        @DebugMetadata(c = "androidx.privacysandbox.ads.adservices.java.adselection.AdSelectionManagerFutures$Api33Ext4JavaImpl$selectAdsAsync$1", f = "AdSelectionManagerFutures.kt", i = {}, l = {w.G1}, m = "invokeSuspend", n = {}, s = {})
        static final class b extends SuspendLambda implements Function2<r0, Continuation<? super androidx.privacysandbox.ads.adservices.adselection.w>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f61041a;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ androidx.privacysandbox.ads.adservices.adselection.a f61043c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(androidx.privacysandbox.ads.adservices.adselection.a aVar, Continuation<? super b> continuation) {
                super(2, continuation);
                this.f61043c = aVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @l
            public final Continuation<Unit> create(@m Object obj, @l Continuation<?> continuation) {
                return C0555a.this.new b(this.f61043c, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @m
            public final Object invokeSuspend(@l Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.f61041a;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.n(obj);
                    return obj;
                }
                ResultKt.n(obj);
                v vVar = C0555a.this.f61037b;
                Intrinsics.m(vVar);
                androidx.privacysandbox.ads.adservices.adselection.a aVar = this.f61043c;
                this.f61041a = 1;
                Object objC = vVar.c(aVar, this);
                return objC == coroutineSingletons ? coroutineSingletons : objC;
            }

            @Override // kotlin.jvm.functions.Function2
            @m
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(@l r0 r0Var, @m Continuation<? super androidx.privacysandbox.ads.adservices.adselection.w> continuation) {
                return ((b) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        public C0555a(@m v vVar) {
            this.f61037b = vVar;
        }

        @Override // androidx.privacysandbox.ads.adservices.java.adselection.a
        @u
        @l
        @b1("android.permission.ACCESS_ADSERVICES_CUSTOM_AUDIENCE")
        public t1<Unit> b(@l x reportImpressionRequest) {
            Intrinsics.p(reportImpressionRequest, "reportImpressionRequest");
            return androidx.privacysandbox.ads.adservices.java.internal.b.c(k.b(s0.a(j1.a()), null, null, new C0556a(reportImpressionRequest, null), 3, null), null, 1, null);
        }

        @Override // androidx.privacysandbox.ads.adservices.java.adselection.a
        @u
        @l
        @b1("android.permission.ACCESS_ADSERVICES_CUSTOM_AUDIENCE")
        public t1<androidx.privacysandbox.ads.adservices.adselection.w> c(@l androidx.privacysandbox.ads.adservices.adselection.a adSelectionConfig) {
            Intrinsics.p(adSelectionConfig, "adSelectionConfig");
            return androidx.privacysandbox.ads.adservices.java.internal.b.c(k.b(s0.a(j1.a()), null, null, new b(adSelectionConfig, null), 3, null), null, 1, null);
        }
    }

    /* JADX INFO: compiled from: AdSelectionManagerFutures.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/privacysandbox/ads/adservices/java/adselection/a$b;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Landroidx/privacysandbox/ads/adservices/java/adselection/a;", "a", "(Landroid/content/Context;)Landroidx/privacysandbox/ads/adservices/java/adselection/a;", "ads-adservices-java_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nAdSelectionManagerFutures.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AdSelectionManagerFutures.kt\nandroidx/privacysandbox/ads/adservices/java/adselection/AdSelectionManagerFutures$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,121:1\n1#2:122\n*E\n"})
    public static final class b {
        private b() {
        }

        @JvmStatic
        @m
        public final a a(@l Context context) {
            Intrinsics.p(context, "context");
            v vVarA = v.f60984a.a(context);
            if (vVarA != null) {
                return new C0555a(vVarA);
            }
            return null;
        }

        public b(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    @JvmStatic
    @m
    public static final a a(@l Context context) {
        return f61036a.a(context);
    }

    @l
    @b1("android.permission.ACCESS_ADSERVICES_CUSTOM_AUDIENCE")
    public abstract t1<Unit> b(@l x xVar);

    @l
    @b1("android.permission.ACCESS_ADSERVICES_CUSTOM_AUDIENCE")
    public abstract t1<androidx.privacysandbox.ads.adservices.adselection.w> c(@l androidx.privacysandbox.ads.adservices.adselection.a aVar);
}