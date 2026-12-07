package androidx.privacysandbox.ads.adservices.java.adid;

import android.content.Context;
import androidx.annotation.b1;
import androidx.annotation.u;
import androidx.privacysandbox.ads.adservices.adid.h;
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
import qd.l;
import qd.m;

/* JADX INFO: compiled from: AdIdManagerFutures.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u0000 \b2\u00020\u0001:\u0002\b\u0006B\t\b\u0000¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H'¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Landroidx/privacysandbox/ads/adservices/java/adid/a;", "", "<init>", "()V", "Lcom/google/common/util/concurrent/t1;", "Landroidx/privacysandbox/ads/adservices/adid/a;", "b", "()Lcom/google/common/util/concurrent/t1;", "a", "ads-adservices-java_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    public static final b f61032a = new b();

    /* JADX INFO: renamed from: androidx.privacysandbox.ads.adservices.java.adid.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AdIdManagerFutures.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0017¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\n¨\u0006\u000b"}, d2 = {"Landroidx/privacysandbox/ads/adservices/java/adid/a$a;", "Landroidx/privacysandbox/ads/adservices/java/adid/a;", "Landroidx/privacysandbox/ads/adservices/adid/h;", "mAdIdManager", "<init>", "(Landroidx/privacysandbox/ads/adservices/adid/h;)V", "Lcom/google/common/util/concurrent/t1;", "Landroidx/privacysandbox/ads/adservices/adid/a;", "b", "()Lcom/google/common/util/concurrent/t1;", "Landroidx/privacysandbox/ads/adservices/adid/h;", "ads-adservices-java_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    private static final class C0553a extends a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @l
        private final h f61033b;

        /* JADX INFO: renamed from: androidx.privacysandbox.ads.adservices.java.adid.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: AdIdManagerFutures.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "Landroidx/privacysandbox/ads/adservices/adid/a;", "<anonymous>", "(Lkotlinx/coroutines/r0;)Landroidx/privacysandbox/ads/adservices/adid/a;"}, k = 3, mv = {1, 8, 0})
        @DebugMetadata(c = "androidx.privacysandbox.ads.adservices.java.adid.AdIdManagerFutures$Api33Ext4JavaImpl$getAdIdAsync$1", f = "AdIdManagerFutures.kt", i = {}, l = {54}, m = "invokeSuspend", n = {}, s = {})
        static final class C0554a extends SuspendLambda implements Function2<r0, Continuation<? super androidx.privacysandbox.ads.adservices.adid.a>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f61034a;

            C0554a(Continuation<? super C0554a> continuation) {
                super(2, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @l
            public final Continuation<Unit> create(@m Object obj, @l Continuation<?> continuation) {
                return C0553a.this.new C0554a(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @m
            public final Object invokeSuspend(@l Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.f61034a;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.n(obj);
                    return obj;
                }
                ResultKt.n(obj);
                h hVar = C0553a.this.f61033b;
                this.f61034a = 1;
                Object objA = hVar.a(this);
                return objA == coroutineSingletons ? coroutineSingletons : objA;
            }

            @Override // kotlin.jvm.functions.Function2
            @m
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(@l r0 r0Var, @m Continuation<? super androidx.privacysandbox.ads.adservices.adid.a> continuation) {
                return ((C0554a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        public C0553a(@l h mAdIdManager) {
            Intrinsics.p(mAdIdManager, "mAdIdManager");
            this.f61033b = mAdIdManager;
        }

        @Override // androidx.privacysandbox.ads.adservices.java.adid.a
        @u
        @l
        @b1("android.permission.ACCESS_ADSERVICES_AD_ID")
        public t1<androidx.privacysandbox.ads.adservices.adid.a> b() {
            return androidx.privacysandbox.ads.adservices.java.internal.b.c(k.b(s0.a(j1.a()), null, null, new C0554a(null), 3, null), null, 1, null);
        }
    }

    /* JADX INFO: compiled from: AdIdManagerFutures.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/privacysandbox/ads/adservices/java/adid/a$b;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Landroidx/privacysandbox/ads/adservices/java/adid/a;", "a", "(Landroid/content/Context;)Landroidx/privacysandbox/ads/adservices/java/adid/a;", "ads-adservices-java_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nAdIdManagerFutures.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AdIdManagerFutures.kt\nandroidx/privacysandbox/ads/adservices/java/adid/AdIdManagerFutures$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,71:1\n1#2:72\n*E\n"})
    public static final class b {
        private b() {
        }

        @JvmStatic
        @m
        public final a a(@l Context context) {
            Intrinsics.p(context, "context");
            h hVarA = h.f60971a.a(context);
            if (hVarA != null) {
                return new C0553a(hVarA);
            }
            return null;
        }

        public b(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    @JvmStatic
    @m
    public static final a a(@l Context context) {
        return f61032a.a(context);
    }

    @l
    @b1("android.permission.ACCESS_ADSERVICES_AD_ID")
    public abstract t1<androidx.privacysandbox.ads.adservices.adid.a> b();
}