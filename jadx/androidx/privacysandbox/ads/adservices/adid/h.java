package androidx.privacysandbox.ads.adservices.adid;

import android.adservices.adid.AdId;
import android.adservices.adid.AdIdManager;
import android.annotation.SuppressLint;
import android.content.Context;
import androidx.annotation.b1;
import androidx.annotation.u;
import androidx.annotation.y0;
import androidx.core.os.w;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.p;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: AdIdManager.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u0000 \u00052\u00020\u0001:\u0002\u0005\u0007B\t\b\u0000¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0005\u001a\u00020\u0004H§@ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\b"}, d2 = {"Landroidx/privacysandbox/ads/adservices/adid/h;", "", "<init>", "()V", "Landroidx/privacysandbox/ads/adservices/adid/a;", "a", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "b", "ads-adservices_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    public static final b f60971a = new b();

    /* JADX INFO: compiled from: AdIdManager.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/privacysandbox/ads/adservices/adid/h$b;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Landroidx/privacysandbox/ads/adservices/adid/h;", "a", "(Landroid/content/Context;)Landroidx/privacysandbox/ads/adservices/adid/h;", "ads-adservices_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class b {
        private b() {
        }

        @JvmStatic
        @m
        @SuppressLint({"NewApi", "ClassVerificationFailure"})
        public final h a(@l Context context) {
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
    @m
    @SuppressLint({"NewApi", "ClassVerificationFailure"})
    public static final h b(@l Context context) {
        return f60971a.a(context);
    }

    @m
    @b1("android.permission.ACCESS_ADSERVICES_AD_ID")
    public abstract Object a(@l Continuation<? super androidx.privacysandbox.ads.adservices.adid.a> continuation);

    /* JADX INFO: compiled from: AdIdManager.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0011\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\bJ\u0013\u0010\n\u001a\u00020\tH\u0083@ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0013\u0010\u0010\u001a\u00020\rH\u0097@ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0013"}, d2 = {"Landroidx/privacysandbox/ads/adservices/adid/h$a;", "Landroidx/privacysandbox/ads/adservices/adid/h;", "Landroid/adservices/adid/AdIdManager;", "mAdIdManager", "<init>", "(Landroid/adservices/adid/AdIdManager;)V", "Landroid/content/Context;", "context", "(Landroid/content/Context;)V", "Landroid/adservices/adid/AdId;", "f", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "response", "Landroidx/privacysandbox/ads/adservices/adid/a;", "e", "(Landroid/adservices/adid/AdId;)Landroidx/privacysandbox/ads/adservices/adid/a;", "a", "b", "Landroid/adservices/adid/AdIdManager;", "ads-adservices_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SuppressLint({"ClassVerificationFailure", "NewApi"})
    @y0(extension = 1000000, version = 4)
    @SourceDebugExtension({"SMAP\nAdIdManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AdIdManager.kt\nandroidx/privacysandbox/ads/adservices/adid/AdIdManager$Api33Ext4Impl\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,98:1\n314#2,11:99\n*S KotlinDebug\n*F\n+ 1 AdIdManager.kt\nandroidx/privacysandbox/ads/adservices/adid/AdIdManager$Api33Ext4Impl\n*L\n67#1:99,11\n*E\n"})
    private static final class a extends h {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @l
        private final AdIdManager f60972b;

        /* JADX INFO: renamed from: androidx.privacysandbox.ads.adservices.adid.h$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: AdIdManager.kt */
        @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
        @DebugMetadata(c = "androidx.privacysandbox.ads.adservices.adid.AdIdManager$Api33Ext4Impl", f = "AdIdManager.kt", i = {}, l = {62}, m = "getAdId", n = {}, s = {})
        static final class C0547a extends ContinuationImpl {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            Object f60973a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ Object f60974b;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            int f60976d;

            C0547a(Continuation<? super C0547a> continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @m
            public final Object invokeSuspend(@l Object obj) {
                this.f60974b = obj;
                this.f60976d |= Integer.MIN_VALUE;
                return a.this.a(this);
            }
        }

        public a(@l AdIdManager mAdIdManager) {
            Intrinsics.p(mAdIdManager, "mAdIdManager");
            this.f60972b = mAdIdManager;
        }

        private final androidx.privacysandbox.ads.adservices.adid.a e(AdId adId) {
            String strA = androidx.privacysandbox.ads.adservices.adid.b.a(adId);
            Intrinsics.o(strA, "response.adId");
            return new androidx.privacysandbox.ads.adservices.adid.a(strA, c.a(adId));
        }

        /* JADX INFO: Access modifiers changed from: private */
        @b1("android.permission.ACCESS_ADSERVICES_AD_ID")
        public final Object f(Continuation<? super AdId> continuation) {
            p pVar = new p(IntrinsicsKt.e(continuation), 1);
            pVar.j0();
            g.a(this.f60972b, new androidx.media3.exoplayer.dash.offline.b(), w.a(pVar));
            Object objX = pVar.x();
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            return objX;
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // androidx.privacysandbox.ads.adservices.adid.h
        @m
        @u
        @b1("android.permission.ACCESS_ADSERVICES_AD_ID")
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public Object a(@l Continuation<? super androidx.privacysandbox.ads.adservices.adid.a> continuation) {
            C0547a c0547a;
            a aVar;
            if (continuation instanceof C0547a) {
                c0547a = (C0547a) continuation;
                int i10 = c0547a.f60976d;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    c0547a.f60976d = i10 - Integer.MIN_VALUE;
                } else {
                    c0547a = new C0547a(continuation);
                }
            }
            Object objF = c0547a.f60974b;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i11 = c0547a.f60976d;
            if (i11 == 0) {
                ResultKt.n(objF);
                c0547a.f60973a = this;
                c0547a.f60976d = 1;
                objF = f(c0547a);
                if (objF == coroutineSingletons) {
                    return coroutineSingletons;
                }
                aVar = this;
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                aVar = (a) c0547a.f60973a;
                ResultKt.n(objF);
            }
            return aVar.e(d.a(objF));
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public a(@l Context context) {
            Intrinsics.p(context, "context");
            Object systemService = context.getSystemService((Class<Object>) e.a());
            Intrinsics.o(systemService, "context.getSystemService…:class.java\n            )");
            this(f.a(systemService));
        }
    }
}