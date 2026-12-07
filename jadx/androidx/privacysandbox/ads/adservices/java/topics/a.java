package androidx.privacysandbox.ads.adservices.java.topics;

import android.content.Context;
import androidx.annotation.b1;
import androidx.annotation.u;
import androidx.privacysandbox.ads.adservices.topics.d;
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

/* JADX INFO: compiled from: TopicsManagerFutures.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u0000 \n2\u00020\u0001:\u0002\n\bB\t\b\u0000¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"Landroidx/privacysandbox/ads/adservices/java/topics/a;", "", "<init>", "()V", "Landroidx/privacysandbox/ads/adservices/topics/a;", "request", "Lcom/google/common/util/concurrent/t1;", "Landroidx/privacysandbox/ads/adservices/topics/b;", "b", "(Landroidx/privacysandbox/ads/adservices/topics/a;)Lcom/google/common/util/concurrent/t1;", "a", "ads-adservices-java_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    public static final b f61080a = new b();

    /* JADX INFO: renamed from: androidx.privacysandbox.ads.adservices.java.topics.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: TopicsManagerFutures.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0017¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\f¨\u0006\r"}, d2 = {"Landroidx/privacysandbox/ads/adservices/java/topics/a$a;", "Landroidx/privacysandbox/ads/adservices/java/topics/a;", "Landroidx/privacysandbox/ads/adservices/topics/d;", "mTopicsManager", "<init>", "(Landroidx/privacysandbox/ads/adservices/topics/d;)V", "Landroidx/privacysandbox/ads/adservices/topics/a;", "request", "Lcom/google/common/util/concurrent/t1;", "Landroidx/privacysandbox/ads/adservices/topics/b;", "b", "(Landroidx/privacysandbox/ads/adservices/topics/a;)Lcom/google/common/util/concurrent/t1;", "Landroidx/privacysandbox/ads/adservices/topics/d;", "ads-adservices-java_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    private static final class C0563a extends a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @l
        private final d f61081b;

        /* JADX INFO: renamed from: androidx.privacysandbox.ads.adservices.java.topics.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: TopicsManagerFutures.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "Landroidx/privacysandbox/ads/adservices/topics/b;", "<anonymous>", "(Lkotlinx/coroutines/r0;)Landroidx/privacysandbox/ads/adservices/topics/b;"}, k = 3, mv = {1, 8, 0})
        @DebugMetadata(c = "androidx.privacysandbox.ads.adservices.java.topics.TopicsManagerFutures$Api33Ext4JavaImpl$getTopicsAsync$1", f = "TopicsManagerFutures.kt", i = {}, l = {56}, m = "invokeSuspend", n = {}, s = {})
        static final class C0564a extends SuspendLambda implements Function2<r0, Continuation<? super androidx.privacysandbox.ads.adservices.topics.b>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f61082a;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ androidx.privacysandbox.ads.adservices.topics.a f61084c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0564a(androidx.privacysandbox.ads.adservices.topics.a aVar, Continuation<? super C0564a> continuation) {
                super(2, continuation);
                this.f61084c = aVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @l
            public final Continuation<Unit> create(@m Object obj, @l Continuation<?> continuation) {
                return C0563a.this.new C0564a(this.f61084c, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @m
            public final Object invokeSuspend(@l Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.f61082a;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.n(obj);
                    return obj;
                }
                ResultKt.n(obj);
                d dVar = C0563a.this.f61081b;
                androidx.privacysandbox.ads.adservices.topics.a aVar = this.f61084c;
                this.f61082a = 1;
                Object objA = dVar.a(aVar, this);
                return objA == coroutineSingletons ? coroutineSingletons : objA;
            }

            @Override // kotlin.jvm.functions.Function2
            @m
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(@l r0 r0Var, @m Continuation<? super androidx.privacysandbox.ads.adservices.topics.b> continuation) {
                return ((C0564a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        public C0563a(@l d mTopicsManager) {
            Intrinsics.p(mTopicsManager, "mTopicsManager");
            this.f61081b = mTopicsManager;
        }

        @Override // androidx.privacysandbox.ads.adservices.java.topics.a
        @u
        @l
        @b1("android.permission.ACCESS_ADSERVICES_TOPICS")
        public t1<androidx.privacysandbox.ads.adservices.topics.b> b(@l androidx.privacysandbox.ads.adservices.topics.a request) {
            Intrinsics.p(request, "request");
            return androidx.privacysandbox.ads.adservices.java.internal.b.c(k.b(s0.a(j1.e()), null, null, new C0564a(request, null), 3, null), null, 1, null);
        }
    }

    /* JADX INFO: compiled from: TopicsManagerFutures.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/privacysandbox/ads/adservices/java/topics/a$b;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Landroidx/privacysandbox/ads/adservices/java/topics/a;", "a", "(Landroid/content/Context;)Landroidx/privacysandbox/ads/adservices/java/topics/a;", "ads-adservices-java_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTopicsManagerFutures.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TopicsManagerFutures.kt\nandroidx/privacysandbox/ads/adservices/java/topics/TopicsManagerFutures$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,73:1\n1#2:74\n*E\n"})
    public static final class b {
        private b() {
        }

        @JvmStatic
        @m
        public final a a(@l Context context) {
            Intrinsics.p(context, "context");
            d dVarA = d.f61132a.a(context);
            if (dVarA != null) {
                return new C0563a(dVarA);
            }
            return null;
        }

        public b(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    @JvmStatic
    @m
    public static final a a(@l Context context) {
        return f61080a.a(context);
    }

    @l
    @b1("android.permission.ACCESS_ADSERVICES_TOPICS")
    public abstract t1<androidx.privacysandbox.ads.adservices.topics.b> b(@l androidx.privacysandbox.ads.adservices.topics.a aVar);
}