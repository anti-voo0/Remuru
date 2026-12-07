package androidx.privacysandbox.ads.adservices.java.appsetid;

import android.content.Context;
import androidx.annotation.u;
import androidx.privacysandbox.ads.adservices.appsetid.h;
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

/* JADX INFO: compiled from: AppSetIdManagerFutures.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u0000 \b2\u00020\u0001:\u0002\b\u0006B\t\b\u0000¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H&¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Landroidx/privacysandbox/ads/adservices/java/appsetid/a;", "", "<init>", "()V", "Lcom/google/common/util/concurrent/t1;", "Landroidx/privacysandbox/ads/adservices/appsetid/a;", "b", "()Lcom/google/common/util/concurrent/t1;", "a", "ads-adservices-java_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    public static final b f61044a = new b();

    /* JADX INFO: renamed from: androidx.privacysandbox.ads.adservices.java.appsetid.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AppSetIdManagerFutures.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0017¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\n¨\u0006\u000b"}, d2 = {"Landroidx/privacysandbox/ads/adservices/java/appsetid/a$a;", "Landroidx/privacysandbox/ads/adservices/java/appsetid/a;", "Landroidx/privacysandbox/ads/adservices/appsetid/h;", "mAppSetIdManager", "<init>", "(Landroidx/privacysandbox/ads/adservices/appsetid/h;)V", "Lcom/google/common/util/concurrent/t1;", "Landroidx/privacysandbox/ads/adservices/appsetid/a;", "b", "()Lcom/google/common/util/concurrent/t1;", "Landroidx/privacysandbox/ads/adservices/appsetid/h;", "ads-adservices-java_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    private static final class C0557a extends a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @l
        private final h f61045b;

        /* JADX INFO: renamed from: androidx.privacysandbox.ads.adservices.java.appsetid.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: AppSetIdManagerFutures.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "Landroidx/privacysandbox/ads/adservices/appsetid/a;", "<anonymous>", "(Lkotlinx/coroutines/r0;)Landroidx/privacysandbox/ads/adservices/appsetid/a;"}, k = 3, mv = {1, 8, 0})
        @DebugMetadata(c = "androidx.privacysandbox.ads.adservices.java.appsetid.AppSetIdManagerFutures$Api33Ext4JavaImpl$getAppSetIdAsync$1", f = "AppSetIdManagerFutures.kt", i = {}, l = {50}, m = "invokeSuspend", n = {}, s = {})
        static final class C0558a extends SuspendLambda implements Function2<r0, Continuation<? super androidx.privacysandbox.ads.adservices.appsetid.a>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f61046a;

            C0558a(Continuation<? super C0558a> continuation) {
                super(2, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @l
            public final Continuation<Unit> create(@m Object obj, @l Continuation<?> continuation) {
                return C0557a.this.new C0558a(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @m
            public final Object invokeSuspend(@l Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.f61046a;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.n(obj);
                    return obj;
                }
                ResultKt.n(obj);
                h hVar = C0557a.this.f61045b;
                this.f61046a = 1;
                Object objA = hVar.a(this);
                return objA == coroutineSingletons ? coroutineSingletons : objA;
            }

            @Override // kotlin.jvm.functions.Function2
            @m
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(@l r0 r0Var, @m Continuation<? super androidx.privacysandbox.ads.adservices.appsetid.a> continuation) {
                return ((C0558a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        public C0557a(@l h mAppSetIdManager) {
            Intrinsics.p(mAppSetIdManager, "mAppSetIdManager");
            this.f61045b = mAppSetIdManager;
        }

        @Override // androidx.privacysandbox.ads.adservices.java.appsetid.a
        @u
        @l
        public t1<androidx.privacysandbox.ads.adservices.appsetid.a> b() {
            return androidx.privacysandbox.ads.adservices.java.internal.b.c(k.b(s0.a(j1.a()), null, null, new C0558a(null), 3, null), null, 1, null);
        }
    }

    /* JADX INFO: compiled from: AppSetIdManagerFutures.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/privacysandbox/ads/adservices/java/appsetid/a$b;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Landroidx/privacysandbox/ads/adservices/java/appsetid/a;", "a", "(Landroid/content/Context;)Landroidx/privacysandbox/ads/adservices/java/appsetid/a;", "ads-adservices-java_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nAppSetIdManagerFutures.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppSetIdManagerFutures.kt\nandroidx/privacysandbox/ads/adservices/java/appsetid/AppSetIdManagerFutures$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,67:1\n1#2:68\n*E\n"})
    public static final class b {
        private b() {
        }

        @JvmStatic
        @m
        public final a a(@l Context context) {
            Intrinsics.p(context, "context");
            h hVarA = h.f60999a.a(context);
            if (hVarA != null) {
                return new C0557a(hVarA);
            }
            return null;
        }

        public b(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    @JvmStatic
    @m
    public static final a a(@l Context context) {
        return f61044a.a(context);
    }

    @l
    public abstract t1<androidx.privacysandbox.ads.adservices.appsetid.a> b();
}