package androidx.paging;

import androidx.paging.b2;
import androidx.paging.h4;
import androidx.paging.o1;
import androidx.paging.w3;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.channels.m0;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.w;
import kotlinx.coroutines.m2;

/* JADX INFO: compiled from: PageFetcher.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0003*\u00020\u00012\u00020\u0001:\u0005/+')2B[\u0012(\u0010\u0007\u001a$\b\u0001\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00018\u0000\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0016\b\u0002\u0010\f\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011JI\u0010\u0019\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00180\u0017*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00122\u0006\u0010\u0014\u001a\u00020\u00132\u0014\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u0015H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ2\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00062\u0014\u0010\u001b\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u0006H\u0082@¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010 \u001a\u00020\u000f2\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b \u0010!J\r\u0010\"\u001a\u00020\u000f¢\u0006\u0004\b\"\u0010\u0011J\u0019\u0010$\u001a\u00020\u000f2\n\b\u0002\u0010#\u001a\u0004\u0018\u00018\u0001¢\u0006\u0004\b$\u0010%J\r\u0010&\u001a\u00020\u000f¢\u0006\u0004\b&\u0010\u0011R6\u0010\u0007\u001a$\b\u0001\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0016\u0010\b\u001a\u0004\u0018\u00018\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u001a\u00101\u001a\b\u0012\u0004\u0012\u00020.0-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u001a\u00103\u001a\b\u0012\u0004\u0012\u00020\u000f0-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00100R#\u00109\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u0001040\u00178\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108¨\u0006:"}, d2 = {"Landroidx/paging/c2;", "", "Key", "Value", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "Landroidx/paging/w3;", "pagingSourceFactory", "initialKey", "Landroidx/paging/c3;", "config", "Landroidx/paging/h4;", "remoteMediator", "<init>", "(Lkotlin/jvm/functions/Function1;Ljava/lang/Object;Landroidx/paging/c3;Landroidx/paging/h4;)V", "", "k", "()V", "Landroidx/paging/e2;", "Lkotlinx/coroutines/m2;", "job", "Landroidx/paging/u4;", "accessor", "Lkotlinx/coroutines/flow/i;", "Landroidx/paging/b2;", "j", "(Landroidx/paging/e2;Lkotlinx/coroutines/m2;Landroidx/paging/u4;)Lkotlinx/coroutines/flow/i;", "currentPagingSource", "h", "(Landroidx/paging/w3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/paging/r1;", "loadType", "l", "(Landroidx/paging/r1;)V", "o", "item", "m", "(Ljava/lang/Object;)V", "p", "a", "Lkotlin/jvm/functions/Function1;", "b", "Ljava/lang/Object;", "c", "Landroidx/paging/c3;", "Landroidx/paging/w;", "Landroidx/paging/c2$b;", "d", "Landroidx/paging/w;", "loadRequests", "e", "retryEvents", "Landroidx/paging/d3;", "f", "Lkotlinx/coroutines/flow/i;", "i", "()Lkotlinx/coroutines/flow/i;", "flow", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPageFetcher.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PageFetcher.kt\nandroidx/paging/PageFetcher\n+ 2 PagingLogger.kt\nandroidx/paging/PagingLoggerKt\n*L\n1#1,397:1\n33#2,10:398\n*S KotlinDebug\n*F\n+ 1 PageFetcher.kt\nandroidx/paging/PageFetcher\n*L\n340#1:398,10\n*E\n"})
public final class c2<Key, Value> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final Function1<Continuation<? super w3<Key, Value>>, Object> f59737a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private final Key f59738b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final c3 f59739c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final w<b> f59740d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final w<Unit> f59741e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final kotlinx.coroutines.flow.i<d3<Value>> f59742f;

    /* JADX INFO: compiled from: PageFetcher.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\b\u0002\u0018\u0000*\b\b\u0002\u0010\u0002*\u00020\u0001*\b\b\u0003\u0010\u0003*\u00020\u00012\u00020\u0001B9\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0004\u0012\u0014\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u0003\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR#\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR%\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u0003\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\f\u0010\u0012R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0013\u001a\u0004\b\u0010\u0010\u0014¨\u0006\u0015"}, d2 = {"Landroidx/paging/c2$a;", "", "Key", "Value", "Landroidx/paging/e2;", "snapshot", "Landroidx/paging/y3;", "cachedInitialState", "Lkotlinx/coroutines/m2;", "job", "<init>", "(Landroidx/paging/e2;Landroidx/paging/y3;Lkotlinx/coroutines/m2;)V", "a", "Landroidx/paging/e2;", "c", "()Landroidx/paging/e2;", "b", "Landroidx/paging/y3;", "()Landroidx/paging/y3;", "Lkotlinx/coroutines/m2;", "()Lkotlinx/coroutines/m2;", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class a<Key, Value> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final e2<Key, Value> f59743a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.m
        private final y3<Key, Value> f59744b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @qd.l
        private final kotlinx.coroutines.m2 f59745c;

        public a(@qd.l e2<Key, Value> snapshot, @qd.m y3<Key, Value> y3Var, @qd.l kotlinx.coroutines.m2 job) {
            Intrinsics.p(snapshot, "snapshot");
            Intrinsics.p(job, "job");
            this.f59743a = snapshot;
            this.f59744b = y3Var;
            this.f59745c = job;
        }

        @qd.m
        public final y3<Key, Value> a() {
            return this.f59744b;
        }

        @qd.l
        public final kotlinx.coroutines.m2 b() {
            return this.f59745c;
        }

        @qd.l
        public final e2<Key, Value> c() {
            return this.f59743a;
        }
    }

    /* JADX INFO: compiled from: PageFetcher.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b2\u0018\u00002\u00020\u0001:\u0003\t\u0006\nB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b\u0082\u0001\u0003\u000b\f\r¨\u0006\u000e"}, d2 = {"Landroidx/paging/c2$b;", "", "Landroidx/paging/r1;", "loadType", "<init>", "(Landroidx/paging/r1;)V", "a", "Landroidx/paging/r1;", "()Landroidx/paging/r1;", "c", "b", "Landroidx/paging/c2$b$a;", "Landroidx/paging/c2$b$b;", "Landroidx/paging/c2$b$c;", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static abstract class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final r1 f59746a;

        /* JADX INFO: compiled from: PageFetcher.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/paging/c2$b$a;", "Landroidx/paging/c2$b;", "<init>", "()V", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class a extends b {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            @qd.l
            public static final a f59747b = new a();

            private a() {
                super(r1.APPEND, null);
            }
        }

        /* JADX INFO: renamed from: androidx.paging.c2$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: PageFetcher.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/paging/c2$b$b;", "Landroidx/paging/c2$b;", "<init>", "()V", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class C0499b extends b {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            @qd.l
            public static final C0499b f59748b = new C0499b();

            private C0499b() {
                super(r1.PREPEND, null);
            }
        }

        /* JADX INFO: compiled from: PageFetcher.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\r¨\u0006\u000e"}, d2 = {"Landroidx/paging/c2$b$c;", "Landroidx/paging/c2$b;", "", "triggerRemoteRefresh", "Landroidx/paging/c2$e;", "type", "<init>", "(ZLandroidx/paging/c2$e;)V", "b", "Z", "()Z", "c", "Landroidx/paging/c2$e;", "()Landroidx/paging/c2$e;", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class c extends b {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final boolean f59749b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            @qd.l
            private final e f59750c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(boolean z10, @qd.l e type) {
                super(r1.REFRESH, null);
                Intrinsics.p(type, "type");
                this.f59749b = z10;
                this.f59750c = type;
            }

            public final boolean b() {
                return this.f59749b;
            }

            @qd.l
            public final e c() {
                return this.f59750c;
            }
        }

        public /* synthetic */ b(r1 r1Var, DefaultConstructorMarker defaultConstructorMarker) {
            this(r1Var);
        }

        @qd.l
        public final r1 a() {
            return this.f59746a;
        }

        private b(r1 r1Var) {
            this.f59746a = r1Var;
        }
    }

    /* JADX INFO: compiled from: PageFetcher.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0086\u0004\u0018\u0000*\b\b\u0002\u0010\u0002*\u00020\u0001*\b\b\u0003\u0010\u0003*\u00020\u00012\u00020\u0004B\u001b\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rR&\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u00058\u0001X\u0080\u0004¢\u0006\f\n\u0004\b\f\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Landroidx/paging/c2$c;", "", "Key", "Value", "Landroidx/paging/t0;", "Landroidx/paging/e2;", "pageFetcherSnapshot", "<init>", "(Landroidx/paging/c2;Landroidx/paging/e2;)V", "Landroidx/paging/k5;", "viewportHint", "", "a", "(Landroidx/paging/k5;)V", "Landroidx/paging/e2;", "b", "()Landroidx/paging/e2;", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public final class c<Key, Value> implements t0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final e2<Key, Value> f59751a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ c2<Key, Value> f59752b;

        public c(@qd.l c2 c2Var, e2<Key, Value> pageFetcherSnapshot) {
            Intrinsics.p(pageFetcherSnapshot, "pageFetcherSnapshot");
            this.f59752b = c2Var;
            this.f59751a = pageFetcherSnapshot;
        }

        @Override // androidx.paging.t0
        public void a(@qd.l k5 viewportHint) {
            Intrinsics.p(viewportHint, "viewportHint");
            this.f59751a.G(viewportHint);
        }

        @qd.l
        @androidx.annotation.m1
        public final e2<Key, Value> b() {
            return this.f59751a;
        }
    }

    /* JADX INFO: compiled from: PageFetcher.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\t\u0010\bR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\n¨\u0006\u000b"}, d2 = {"Landroidx/paging/c2$d;", "Landroidx/paging/i5;", "Landroidx/paging/w;", "", "retryEventBus", "<init>", "(Landroidx/paging/c2;Landroidx/paging/w;)V", "a", "()V", "b", "Landroidx/paging/w;", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public final class d implements i5 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final w<Unit> f59753a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ c2<Key, Value> f59754b;

        public d(@qd.l c2 c2Var, w<Unit> retryEventBus) {
            Intrinsics.p(retryEventBus, "retryEventBus");
            this.f59754b = c2Var;
            this.f59753a = retryEventBus;
        }

        @Override // androidx.paging.i5
        public void a() {
            this.f59753a.b(Unit.f107790a);
        }

        @Override // androidx.paging.i5
        public void b() {
            c2.n(this.f59754b, null, 1, null);
        }
    }

    /* JADX INFO: compiled from: PageFetcher.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b2\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Landroidx/paging/c2$e;", "", "<init>", "()V", "c", "a", "b", "d", "Landroidx/paging/c2$e$a;", "Landroidx/paging/c2$e$b;", "Landroidx/paging/c2$e$c;", "Landroidx/paging/c2$e$d;", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static abstract class e {

        /* JADX INFO: compiled from: PageFetcher.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/paging/c2$e$a;", "Landroidx/paging/c2$e;", "<init>", "()V", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class a extends e {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            @qd.l
            public static final a f59755a = new a(null);

            private a() {
                super(null);
            }
        }

        /* JADX INFO: compiled from: PageFetcher.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/paging/c2$e$b;", "Landroidx/paging/c2$e;", "<init>", "()V", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class b extends e {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            @qd.l
            public static final b f59756a = new b(null);

            private b() {
                super(null);
            }
        }

        /* JADX INFO: compiled from: PageFetcher.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/paging/c2$e$c;", "Landroidx/paging/c2$e;", "<init>", "()V", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class c extends e {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            @qd.l
            public static final c f59757a = new c(null);

            private c() {
                super(null);
            }
        }

        /* JADX INFO: compiled from: PageFetcher.kt */
        @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0014\u001a\u0004\b\u0015\u0010\u0007¨\u0006\u0016"}, d2 = {"Landroidx/paging/c2$e$d;", "Landroidx/paging/c2$e;", "", "item", "<init>", "(Ljava/lang/Object;)V", "a", "()Ljava/lang/Object;", "b", "(Ljava/lang/Object;)Landroidx/paging/c2$e$d;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Object;", "d", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class d extends e {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            @qd.l
            private final Object f59758a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(@qd.l Object item) {
                super(null);
                Intrinsics.p(item, "item");
                this.f59758a = item;
            }

            public static /* synthetic */ d c(d dVar, Object obj, int i10, Object obj2) {
                if ((i10 & 1) != 0) {
                    obj = dVar.f59758a;
                }
                return dVar.b(obj);
            }

            @qd.l
            public final Object a() {
                return this.f59758a;
            }

            @qd.l
            public final d b(@qd.l Object item) {
                Intrinsics.p(item, "item");
                return new d(item);
            }

            @qd.l
            public final Object d() {
                return this.f59758a;
            }

            public boolean equals(@qd.m Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof d) && Intrinsics.g(this.f59758a, ((d) obj).f59758a);
            }

            public int hashCode() {
                return this.f59758a.hashCode();
            }

            @qd.l
            public String toString() {
                return androidx.compose.foundation.text.modifiers.g.a(new StringBuilder("Item(item="), this.f59758a, ')');
            }
        }

        public /* synthetic */ e(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private e() {
        }
    }

    /* JADX INFO: compiled from: PageFetcher.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final /* synthetic */ class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f59759a;

        static {
            int[] iArr = new int[r1.values().length];
            try {
                iArr[r1.APPEND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[r1.PREPEND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[r1.REFRESH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f59759a = iArr;
        }
    }

    /* JADX INFO: compiled from: PageFetcher.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "Value", "Landroidx/paging/b5;", "Landroidx/paging/d3;", "", "<anonymous>", "(Landroidx/paging/b5;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.paging.PageFetcher$flow$1", f = "PageFetcher.kt", i = {}, l = {234}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nPageFetcher.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PageFetcher.kt\nandroidx/paging/PageFetcher$flow$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 FlowExt.kt\nandroidx/paging/FlowExtKt\n*L\n1#1,397:1\n1#2:398\n91#3:399\n*S KotlinDebug\n*F\n+ 1 PageFetcher.kt\nandroidx/paging/PageFetcher$flow$1\n*L\n222#1:399\n*E\n"})
    static final class g extends SuspendLambda implements Function2<b5<d3<Value>>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f59760a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f59761b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ h4<Key, Value> f59762c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ c2<Key, Value> f59763d;

        /* JADX INFO: compiled from: PageFetcher.kt */
        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/flow/j;", "Landroidx/paging/c2$b;", "", "<anonymous>", "(Lkotlinx/coroutines/flow/j;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "androidx.paging.PageFetcher$flow$1$1", f = "PageFetcher.kt", i = {}, l = {65, 63}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.flow.j<? super b>, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f59764a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private /* synthetic */ Object f59765b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ u4<Key, Value> f59766c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(u4<Key, Value> u4Var, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f59766c = u4Var;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f59766c, continuation);
                aVar.f59765b = obj;
                return aVar;
            }

            /* JADX WARN: Code restructure failed: missing block: B:13:0x0035, code lost:
            
                if (r7 == r0) goto L23;
             */
            /* JADX WARN: Code restructure failed: missing block: B:22:0x0051, code lost:
            
                if (r1.emit(r5, r6) != r0) goto L24;
             */
            /* JADX WARN: Code restructure failed: missing block: B:23:0x0053, code lost:
            
                return r0;
             */
            /* JADX WARN: Removed duplicated region for block: B:20:0x0041  */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invokeSuspend(Object obj) {
                kotlinx.coroutines.flow.j jVar;
                h4.a aVar;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.f59764a;
                if (i10 == 0) {
                    ResultKt.n(obj);
                    jVar = (kotlinx.coroutines.flow.j) this.f59765b;
                    u4<Key, Value> u4Var = this.f59766c;
                    if (u4Var != null) {
                        this.f59765b = jVar;
                        this.f59764a = 1;
                        obj = u4Var.a(this);
                    } else {
                        aVar = null;
                        b.c cVar = new b.c(aVar == h4.a.LAUNCH_INITIAL_REFRESH, e.c.f59757a);
                        this.f59765b = null;
                        this.f59764a = 2;
                    }
                } else {
                    if (i10 != 1) {
                        if (i10 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.n(obj);
                        return Unit.f107790a;
                    }
                    jVar = (kotlinx.coroutines.flow.j) this.f59765b;
                    ResultKt.n(obj);
                }
                aVar = (h4.a) obj;
                b.c cVar2 = new b.c(aVar == h4.a.LAUNCH_INITIAL_REFRESH, e.c.f59757a);
                this.f59765b = null;
                this.f59764a = 2;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(kotlinx.coroutines.flow.j<? super b> jVar, Continuation<? super Unit> continuation) {
                return ((a) create(jVar, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        /* JADX INFO: compiled from: PageFetcher.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u00002\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"", "Key", "Value", "Landroidx/paging/c2$a;", "currentGeneration", "Landroidx/paging/c2$b;", "loadRequest", "<anonymous>", "(Landroidx/paging/c2$a;Landroidx/paging/c2$b;)Landroidx/paging/c2$a;"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "androidx.paging.PageFetcher$flow$1$2", f = "PageFetcher.kt", i = {1, 1, 2, 2, 2, 2, 3, 3, 3, 3, 4, 4, 4, 5}, l = {90, 108, org.objectweb.asm.w.Y1, org.objectweb.asm.w.W2, 168, 211}, m = "invokeSuspend", n = {"currentGeneration", "loadRequest", "currentGeneration", "loadRequest", "newPagingSource", "currentPagingState", "currentGeneration", "newPagingSource", "currentPagingState", "item", "currentGeneration", "newPagingSource", "currentPagingState", "currentGeneration"}, s = {"L$0", "L$1", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$0"}, v = 1)
        @SourceDebugExtension({"SMAP\nPageFetcher.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PageFetcher.kt\nandroidx/paging/PageFetcher$flow$1$2\n+ 2 PagingLogger.kt\nandroidx/paging/PagingLoggerKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,397:1\n33#2,10:398\n33#2,10:411\n33#2,10:421\n295#3,2:408\n1#4:410\n*S KotlinDebug\n*F\n+ 1 PageFetcher.kt\nandroidx/paging/PageFetcher$flow$1$2\n*L\n149#1:398,10\n163#1:411,10\n170#1:421,10\n156#1:408,2\n*E\n"})
        static final class b extends SuspendLambda implements Function3<a<Key, Value>, b, Continuation<? super a<Key, Value>>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            Object f59767a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            Object f59768b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            Object f59769c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            int f59770d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            /* synthetic */ Object f59771e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            /* synthetic */ Object f59772f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            final /* synthetic */ u4<Key, Value> f59773g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            final /* synthetic */ c2<Key, Value> f59774h;

            /* JADX INFO: compiled from: PageFetcher.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            static final /* synthetic */ class a extends AdaptedFunctionReference implements Function0<Unit> {
                a(Object obj) {
                    super(0, obj, c2.class, "refresh", "refresh(Ljava/lang/Object;)V", 0);
                }

                public final void e() {
                    c2.n((c2) this.f108257a, null, 1, null);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    e();
                    return Unit.f107790a;
                }
            }

            /* JADX INFO: renamed from: androidx.paging.c2$g$b$b, reason: collision with other inner class name */
            /* JADX INFO: compiled from: PageFetcher.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            static final /* synthetic */ class C0500b extends AdaptedFunctionReference implements Function0<Unit> {
                C0500b(Object obj) {
                    super(0, obj, c2.class, "refresh", "refresh(Ljava/lang/Object;)V", 0);
                }

                public final void e() {
                    c2.n((c2) this.f108257a, null, 1, null);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    e();
                    return Unit.f107790a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(u4<Key, Value> u4Var, c2<Key, Value> c2Var, Continuation<? super b> continuation) {
                super(3, continuation);
                this.f59773g = u4Var;
                this.f59774h = c2Var;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:103:0x031d  */
            /* JADX WARN: Removed duplicated region for block: B:34:0x0127  */
            /* JADX WARN: Removed duplicated region for block: B:46:0x015f  */
            /* JADX WARN: Removed duplicated region for block: B:82:0x0240  */
            /* JADX WARN: Removed duplicated region for block: B:93:0x02a9  */
            /* JADX WARN: Removed duplicated region for block: B:97:0x02e6 A[LOOP:0: B:95:0x02e0->B:97:0x02e6, LOOP_END] */
            /* JADX WARN: Type inference failed for: r9v38, types: [T, androidx.paging.y3] */
            /* JADX WARN: Type inference failed for: r9v45, types: [T, androidx.paging.y3] */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invokeSuspend(Object obj) {
                a aVar;
                b bVar;
                Object objH;
                Object objH2;
                Object obj2;
                u4<Key, Value> u4Var;
                w3 w3Var;
                Ref.ObjectRef objectRef;
                Object objT;
                b bVar2;
                a aVar2;
                Ref.ObjectRef objectRef2;
                T t10;
                b.c cVar;
                Pair pair;
                a aVar3;
                Object objY;
                Ref.ObjectRef objectRef3;
                w3 w3Var2;
                Object next;
                Object objY2;
                Object obj3;
                y3<Key, Value> y3VarA;
                List<w3.b.c<Key, Value>> listI;
                w3 w3Var3;
                Iterator<T> it;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int size = 0;
                switch (this.f59770d) {
                    case 0:
                        ResultKt.n(obj);
                        aVar = (a) this.f59771e;
                        bVar = (b) this.f59772f;
                        if (bVar instanceof b.c) {
                            if (((b.c) bVar).b() && (u4Var = this.f59773g) != null) {
                                u4Var.b();
                            }
                            if (aVar == null) {
                                Object obj4 = ((c2) this.f59774h).f59738b;
                                c2<Key, Value> c2Var = this.f59774h;
                                this.f59771e = obj4;
                                this.f59770d = 1;
                                objH2 = c2Var.h(null, this);
                                if (objH2 != coroutineSingletons) {
                                    obj2 = obj4;
                                    return new a(new e2(obj2, (w3) objH2, ((c2) this.f59774h).f59739c, ((c2) this.f59774h).f59741e.a(), 0, this.f59773g, null, new a(this.f59774h), 16, null), null, kotlinx.coroutines.q2.c(null, 1, null));
                                }
                            } else {
                                c2<Key, Value> c2Var2 = this.f59774h;
                                w3<Key, Value> w3VarA = aVar.c().A();
                                this.f59771e = aVar;
                                this.f59772f = bVar;
                                this.f59770d = 2;
                                objH = c2Var2.h(w3VarA, this);
                                if (objH != coroutineSingletons) {
                                    b bVar3 = bVar;
                                    w3Var = (w3) objH;
                                    objectRef = new Ref.ObjectRef();
                                    e2<Key, Value> e2VarC = aVar.c();
                                    this.f59771e = aVar;
                                    this.f59772f = bVar3;
                                    this.f59767a = w3Var;
                                    this.f59768b = objectRef;
                                    this.f59769c = objectRef;
                                    this.f59770d = 3;
                                    objT = e2VarC.t(this);
                                    if (objT != coroutineSingletons) {
                                        bVar2 = bVar3;
                                        aVar2 = aVar;
                                        objectRef2 = objectRef;
                                        t10 = objT;
                                        objectRef2.f108336a = t10;
                                        if (((y3) objectRef.f108336a).i().isEmpty() && (y3VarA = aVar2.a()) != null && (listI = y3VarA.i()) != null && (!listI.isEmpty())) {
                                            objectRef.f108336a = aVar2.a();
                                        }
                                        if (((y3) objectRef.f108336a).g() == null) {
                                            y3<Key, Value> y3VarA2 = aVar2.a();
                                            if ((y3VarA2 != null ? y3VarA2.g() : null) != null) {
                                                objectRef.f108336a = aVar2.a();
                                            }
                                        }
                                        cVar = (b.c) bVar2;
                                        if (!Intrinsics.g(cVar.c(), e.b.f59756a) || (((y3) objectRef.f108336a).i().isEmpty() && ((y3) objectRef.f108336a).g() == null)) {
                                            Object objG = w3Var.g((y3) objectRef.f108336a);
                                            if (t3.f60761a.a(3)) {
                                                String message = "Refresh key " + objG + " returned from PagingSource " + w3Var;
                                                Intrinsics.p(message, "message");
                                            }
                                            pair = new Pair(objG, new Integer(((c2) this.f59774h).f59739c.f59822d));
                                            aVar3 = aVar2;
                                            w3Var3 = w3Var;
                                            Object objA = pair.a();
                                            int iIntValue = ((Number) pair.b()).intValue();
                                            aVar3.c().r();
                                            m2.a.b(aVar3.b(), null, 1, null);
                                            return new a(new e2(objA, w3Var3, ((c2) this.f59774h).f59739c, ((c2) this.f59774h).f59741e.a(), iIntValue, this.f59773g, (y3) objectRef.f108336a, new C0500b(this.f59774h)), (y3) objectRef.f108336a, kotlinx.coroutines.q2.c(null, 1, null));
                                        }
                                        if (cVar.c() instanceof e.d) {
                                            Object objD = ((e.d) cVar.c()).d();
                                            Iterator<T> it2 = ((y3) objectRef.f108336a).i().iterator();
                                            while (true) {
                                                if (it2.hasNext()) {
                                                    next = it2.next();
                                                    if (CollectionsKt.a2(((w3.b.c) next).o(), objD)) {
                                                    }
                                                } else {
                                                    next = null;
                                                }
                                            }
                                            w3.b.c<Key, Value> cVar2 = (w3.b.c) next;
                                            if (cVar2 == null) {
                                                StringBuilder sb2 = new StringBuilder("Invalid Refresh item. Item ");
                                                sb2.append(objD);
                                                sb2.append(" not found in ");
                                                Iterator<T> it3 = ((y3) objectRef.f108336a).i().iterator();
                                                while (it3.hasNext()) {
                                                    size += ((w3.b.c) it3.next()).o().size();
                                                }
                                                throw new IllegalArgumentException(android.support.v4.media.b.a(sb2, size, " loaded items.").toString());
                                            }
                                            e2<Key, Value> e2VarC2 = aVar2.c();
                                            this.f59771e = aVar2;
                                            this.f59772f = w3Var;
                                            this.f59767a = objectRef;
                                            this.f59768b = objD;
                                            this.f59769c = null;
                                            this.f59770d = 4;
                                            objY2 = e2VarC2.y(cVar2, this);
                                            if (objY2 != coroutineSingletons) {
                                                obj3 = objD;
                                                aVar3 = aVar2;
                                                if (t3.f60761a.a(3)) {
                                                    String message2 = "Refresh key " + objY2 + " based around item " + obj3;
                                                    Intrinsics.p(message2, "message");
                                                }
                                                pair = new Pair(objY2, new Integer(((c2) this.f59774h).f59739c.f59822d));
                                                w3Var3 = w3Var;
                                                Object objA2 = pair.a();
                                                int iIntValue2 = ((Number) pair.b()).intValue();
                                                aVar3.c().r();
                                                m2.a.b(aVar3.b(), null, 1, null);
                                                return new a(new e2(objA2, w3Var3, ((c2) this.f59774h).f59739c, ((c2) this.f59774h).f59741e.a(), iIntValue2, this.f59773g, (y3) objectRef.f108336a, new C0500b(this.f59774h)), (y3) objectRef.f108336a, kotlinx.coroutines.q2.c(null, 1, null));
                                            }
                                        } else {
                                            if (!Intrinsics.g(cVar.c(), e.a.f59755a)) {
                                                throw new IllegalStateException("should not get here");
                                            }
                                            e2<Key, Value> e2VarC3 = aVar2.c();
                                            w3.b.c<Key, Value> cVar3 = (w3.b.c) CollectionsKt.G2(((y3) objectRef.f108336a).i());
                                            this.f59771e = aVar2;
                                            this.f59772f = w3Var;
                                            this.f59767a = objectRef;
                                            this.f59768b = null;
                                            this.f59769c = null;
                                            this.f59770d = 5;
                                            objY = e2VarC3.y(cVar3, this);
                                            if (objY != coroutineSingletons) {
                                                objectRef3 = objectRef;
                                                w3Var2 = w3Var;
                                                if (t3.f60761a.a(3)) {
                                                    String message3 = "Refresh key " + objY + " from first item " + CollectionsKt.E2((Iterable) CollectionsKt.G2(((y3) objectRef3.f108336a).i()));
                                                    Intrinsics.p(message3, "message");
                                                }
                                                it = ((y3) objectRef3.f108336a).i().iterator();
                                                while (it.hasNext()) {
                                                    size += ((w3.b.c) it.next()).o().size();
                                                }
                                                Pair pair2 = new Pair(objY, new Integer(size));
                                                aVar3 = aVar2;
                                                w3Var3 = w3Var2;
                                                objectRef = objectRef3;
                                                pair = pair2;
                                                Object objA22 = pair.a();
                                                int iIntValue22 = ((Number) pair.b()).intValue();
                                                aVar3.c().r();
                                                m2.a.b(aVar3.b(), null, 1, null);
                                                return new a(new e2(objA22, w3Var3, ((c2) this.f59774h).f59739c, ((c2) this.f59774h).f59741e.a(), iIntValue22, this.f59773g, (y3) objectRef.f108336a, new C0500b(this.f59774h)), (y3) objectRef.f108336a, kotlinx.coroutines.q2.c(null, 1, null));
                                            }
                                        }
                                    }
                                }
                            }
                        } else {
                            if (aVar == null) {
                                throw new IllegalArgumentException("Append or Prepend request should be sent after a Refresh. This error indicates a bug in the Paging library. Please file a bug report in Buganizer.");
                            }
                            e2<Key, Value> e2VarC4 = aVar.c();
                            r1 r1VarA = bVar.a();
                            this.f59771e = aVar;
                            this.f59770d = 6;
                            if (e2VarC4.w(r1VarA, this) != coroutineSingletons) {
                                return aVar;
                            }
                        }
                        return coroutineSingletons;
                    case 1:
                        Object obj5 = this.f59771e;
                        ResultKt.n(obj);
                        objH2 = obj;
                        obj2 = obj5;
                        return new a(new e2(obj2, (w3) objH2, ((c2) this.f59774h).f59739c, ((c2) this.f59774h).f59741e.a(), 0, this.f59773g, null, new a(this.f59774h), 16, null), null, kotlinx.coroutines.q2.c(null, 1, null));
                    case 2:
                        bVar = (b) this.f59772f;
                        aVar = (a) this.f59771e;
                        ResultKt.n(obj);
                        objH = obj;
                        b bVar32 = bVar;
                        w3Var = (w3) objH;
                        objectRef = new Ref.ObjectRef();
                        e2<Key, Value> e2VarC5 = aVar.c();
                        this.f59771e = aVar;
                        this.f59772f = bVar32;
                        this.f59767a = w3Var;
                        this.f59768b = objectRef;
                        this.f59769c = objectRef;
                        this.f59770d = 3;
                        objT = e2VarC5.t(this);
                        if (objT != coroutineSingletons) {
                        }
                        return coroutineSingletons;
                    case 3:
                        Ref.ObjectRef objectRef4 = (Ref.ObjectRef) this.f59769c;
                        Ref.ObjectRef objectRef5 = (Ref.ObjectRef) this.f59768b;
                        w3Var = (w3) this.f59767a;
                        b bVar4 = (b) this.f59772f;
                        a aVar4 = (a) this.f59771e;
                        ResultKt.n(obj);
                        objectRef2 = objectRef4;
                        objectRef = objectRef5;
                        bVar2 = bVar4;
                        aVar2 = aVar4;
                        t10 = obj;
                        objectRef2.f108336a = t10;
                        if (((y3) objectRef.f108336a).i().isEmpty()) {
                            objectRef.f108336a = aVar2.a();
                        }
                        if (((y3) objectRef.f108336a).g() == null) {
                        }
                        cVar = (b.c) bVar2;
                        if (Intrinsics.g(cVar.c(), e.b.f59756a)) {
                            break;
                        }
                        Object objG2 = w3Var.g((y3) objectRef.f108336a);
                        if (t3.f60761a.a(3)) {
                        }
                        pair = new Pair(objG2, new Integer(((c2) this.f59774h).f59739c.f59822d));
                        aVar3 = aVar2;
                        w3Var3 = w3Var;
                        Object objA222 = pair.a();
                        int iIntValue222 = ((Number) pair.b()).intValue();
                        aVar3.c().r();
                        m2.a.b(aVar3.b(), null, 1, null);
                        return new a(new e2(objA222, w3Var3, ((c2) this.f59774h).f59739c, ((c2) this.f59774h).f59741e.a(), iIntValue222, this.f59773g, (y3) objectRef.f108336a, new C0500b(this.f59774h)), (y3) objectRef.f108336a, kotlinx.coroutines.q2.c(null, 1, null));
                    case 4:
                        obj3 = this.f59768b;
                        objectRef = (Ref.ObjectRef) this.f59767a;
                        w3 w3Var4 = (w3) this.f59772f;
                        aVar3 = (a) this.f59771e;
                        ResultKt.n(obj);
                        w3Var = w3Var4;
                        objY2 = obj;
                        if (t3.f60761a.a(3)) {
                        }
                        pair = new Pair(objY2, new Integer(((c2) this.f59774h).f59739c.f59822d));
                        w3Var3 = w3Var;
                        Object objA2222 = pair.a();
                        int iIntValue2222 = ((Number) pair.b()).intValue();
                        aVar3.c().r();
                        m2.a.b(aVar3.b(), null, 1, null);
                        return new a(new e2(objA2222, w3Var3, ((c2) this.f59774h).f59739c, ((c2) this.f59774h).f59741e.a(), iIntValue2222, this.f59773g, (y3) objectRef.f108336a, new C0500b(this.f59774h)), (y3) objectRef.f108336a, kotlinx.coroutines.q2.c(null, 1, null));
                    case 5:
                        objectRef3 = (Ref.ObjectRef) this.f59767a;
                        w3Var2 = (w3) this.f59772f;
                        a aVar5 = (a) this.f59771e;
                        ResultKt.n(obj);
                        aVar2 = aVar5;
                        objY = obj;
                        if (t3.f60761a.a(3)) {
                        }
                        it = ((y3) objectRef3.f108336a).i().iterator();
                        while (it.hasNext()) {
                        }
                        Pair pair22 = new Pair(objY, new Integer(size));
                        aVar3 = aVar2;
                        w3Var3 = w3Var2;
                        objectRef = objectRef3;
                        pair = pair22;
                        Object objA22222 = pair.a();
                        int iIntValue22222 = ((Number) pair.b()).intValue();
                        aVar3.c().r();
                        m2.a.b(aVar3.b(), null, 1, null);
                        return new a(new e2(objA22222, w3Var3, ((c2) this.f59774h).f59739c, ((c2) this.f59774h).f59741e.a(), iIntValue22222, this.f59773g, (y3) objectRef.f108336a, new C0500b(this.f59774h)), (y3) objectRef.f108336a, kotlinx.coroutines.q2.c(null, 1, null));
                    case 6:
                        a aVar6 = (a) this.f59771e;
                        ResultKt.n(obj);
                        return aVar6;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }

            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object r(a<Key, Value> aVar, b bVar, Continuation<? super a<Key, Value>> continuation) {
                b bVar2 = new b(this.f59773g, this.f59774h, continuation);
                bVar2.f59771e = aVar;
                bVar2.f59772f = bVar;
                return bVar2.invokeSuspend(Unit.f107790a);
            }
        }

        /* JADX INFO: compiled from: PageFetcher.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "Value", "Landroidx/paging/b2;", "it", "", "<anonymous>", "(Landroidx/paging/b2;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "androidx.paging.PageFetcher$flow$1$3$downstreamFlow$1", f = "PageFetcher.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        @SourceDebugExtension({"SMAP\nPageFetcher.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PageFetcher.kt\nandroidx/paging/PageFetcher$flow$1$3$downstreamFlow$1\n+ 2 PagingLogger.kt\nandroidx/paging/PagingLoggerKt\n*L\n1#1,397:1\n33#2,10:398\n*S KotlinDebug\n*F\n+ 1 PageFetcher.kt\nandroidx/paging/PageFetcher$flow$1$3$downstreamFlow$1\n*L\n226#1:398,10\n*E\n"})
        static final class c extends SuspendLambda implements Function2<b2<Value>, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f59775a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ Object f59776b;

            c(Continuation<? super c> continuation) {
                super(2, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                c cVar = new c(2, continuation);
                cVar.f59776b = obj;
                return cVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (this.f59775a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
                b2 b2Var = (b2) this.f59776b;
                if (t3.f60761a.a(2)) {
                    String message = "Sent " + b2Var;
                    Intrinsics.p(message, "message");
                }
                return Unit.f107790a;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(b2<Value> b2Var, Continuation<? super Unit> continuation) {
                return ((c) create(b2Var, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        /* JADX INFO: compiled from: PageFetcher.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final /* synthetic */ class d implements kotlinx.coroutines.flow.j, FunctionAdapter {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ b5<d3<Value>> f59777a;

            d(b5<d3<Value>> b5Var) {
                this.f59777a = b5Var;
            }

            @Override // kotlinx.coroutines.flow.j
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(d3<Value> d3Var, Continuation<? super Unit> continuation) {
                Object objR0 = this.f59777a.r0(d3Var, continuation);
                return objR0 == CoroutineSingletons.COROUTINE_SUSPENDED ? objR0 : Unit.f107790a;
            }

            public final boolean equals(Object obj) {
                if ((obj instanceof kotlinx.coroutines.flow.j) && (obj instanceof FunctionAdapter)) {
                    return Intrinsics.g(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
                }
                return false;
            }

            @Override // kotlin.jvm.internal.FunctionAdapter
            public final Function<?> getFunctionDelegate() {
                return new FunctionReferenceImpl(2, this.f59777a, b5.class, "send", "send(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            }

            public final int hashCode() {
                return getFunctionDelegate().hashCode();
            }
        }

        /* JADX INFO: compiled from: FlowExt.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0003\u001a\u00028\u0001H\n¨\u0006\u0005"}, d2 = {"R", "T", "Lkotlinx/coroutines/flow/j;", "it", "", "androidx/paging/n0$c", "<anonymous>"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "androidx.paging.PageFetcher$flow$1$invokeSuspend$$inlined$simpleMapLatest$1", f = "PageFetcher.kt", i = {}, l = {org.objectweb.asm.w.D1}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        @SourceDebugExtension({"SMAP\nFlowExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FlowExt.kt\nandroidx/paging/FlowExtKt$simpleMapLatest$1\n+ 2 PageFetcher.kt\nandroidx/paging/PageFetcher$flow$1\n*L\n1#1,208:1\n224#2,3:209\n223#2,10:212\n*E\n"})
        public static final class e extends SuspendLambda implements Function3<kotlinx.coroutines.flow.j<? super d3<Value>>, a<Key, Value>, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f59778a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private /* synthetic */ Object f59779b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            /* synthetic */ Object f59780c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ c2 f59781d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ u4 f59782e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public e(Continuation continuation, c2 c2Var, u4 u4Var) {
                super(3, continuation);
                this.f59781d = c2Var;
                this.f59782e = u4Var;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.f59778a;
                if (i10 == 0) {
                    ResultKt.n(obj);
                    kotlinx.coroutines.flow.j jVar = (kotlinx.coroutines.flow.j) this.f59779b;
                    a aVar = (a) this.f59780c;
                    e0.j jVar2 = new e0.j(this.f59781d.j(aVar.c(), aVar.b(), this.f59782e), new c(2, null));
                    c2 c2Var = this.f59781d;
                    d3 d3Var = new d3(jVar2, new d(c2Var, c2Var.f59741e), new c(this.f59781d, aVar.c()), null, 8, null);
                    this.f59778a = 1;
                    if (jVar.emit(d3Var, this) == coroutineSingletons) {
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

            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object r(kotlinx.coroutines.flow.j<? super d3<Value>> jVar, a<Key, Value> aVar, Continuation<? super Unit> continuation) {
                e eVar = new e(continuation, this.f59781d, this.f59782e);
                eVar.f59779b = jVar;
                eVar.f59780c = aVar;
                return eVar.invokeSuspend(Unit.f107790a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(h4<Key, Value> h4Var, c2<Key, Value> c2Var, Continuation<? super g> continuation) {
            super(2, continuation);
            this.f59762c = h4Var;
            this.f59763d = c2Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            g gVar = new g(this.f59762c, this.f59763d, continuation);
            gVar.f59761b = obj;
            return gVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f59760a;
            if (i10 == 0) {
                ResultKt.n(obj);
                b5 b5Var = (b5) this.f59761b;
                h4<Key, Value> h4Var = this.f59762c;
                u4 u4VarA = h4Var != null ? v4.a(b5Var, h4Var) : null;
                kotlinx.coroutines.flow.i iVarH = n0.h(kotlinx.coroutines.flow.k.g0(new e0.g(n0.g(new w.e(new a(u4VarA, null), ((c2) this.f59763d).f59740d.a()), null, new b(u4VarA, this.f59763d, null)))), new e(null, this.f59763d, u4VarA));
                d dVar = new d(b5Var);
                this.f59760a = 1;
                if (iVarH.collect(dVar, this) == coroutineSingletons) {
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
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(b5<d3<Value>> b5Var, Continuation<? super Unit> continuation) {
            return ((g) create(b5Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: PageFetcher.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.paging.PageFetcher", f = "PageFetcher.kt", i = {0}, l = {322}, m = "generateNewPagingSource", n = {"currentPagingSource"}, s = {"L$0"}, v = 1)
    static final class h extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f59783a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f59784b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ c2<Key, Value> f59785c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f59786d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(c2<Key, Value> c2Var, Continuation<? super h> continuation) {
            super(continuation);
            this.f59785c = c2Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f59784b = obj;
            this.f59786d |= Integer.MIN_VALUE;
            return this.f59785c.h(null, this);
        }
    }

    /* JADX INFO: compiled from: PageFetcher.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final /* synthetic */ class i extends FunctionReferenceImpl implements Function0<Unit> {
        i(Object obj) {
            super(0, obj, c2.class, "invalidate", "invalidate()V", 0);
        }

        public final void i() {
            ((c2) this.receiver).k();
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            i();
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: PageFetcher.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final /* synthetic */ class j extends FunctionReferenceImpl implements Function0<Unit> {
        j(Object obj) {
            super(0, obj, c2.class, "invalidate", "invalidate()V", 0);
        }

        public final void i() {
            ((c2) this.receiver).k();
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            i();
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: PageFetcher.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "Value", "Landroidx/paging/b5;", "Landroidx/paging/b2;", "", "<anonymous>", "(Landroidx/paging/b5;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.paging.PageFetcher$injectRemoteEvents$1", f = "PageFetcher.kt", i = {}, l = {315}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nPageFetcher.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PageFetcher.kt\nandroidx/paging/PageFetcher$injectRemoteEvents$1\n+ 2 FlowExt.kt\nandroidx/paging/FlowExtKt\n*L\n1#1,397:1\n122#2:398\n*S KotlinDebug\n*F\n+ 1 PageFetcher.kt\nandroidx/paging/PageFetcher$injectRemoteEvents$1\n*L\n278#1:398\n*E\n"})
    static final class k extends SuspendLambda implements Function2<b5<b2<Value>>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f59787a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f59788b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ u4<Key, Value> f59789c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ e2<Key, Value> f59790d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ z1 f59791e;

        /* JADX INFO: compiled from: PageFetcher.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class a<T> implements kotlinx.coroutines.flow.j {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ b5<b2<Value>> f59792a;

            a(b5<b2<Value>> b5Var) {
                this.f59792a = b5Var;
            }

            @Override // kotlinx.coroutines.flow.j
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(b2<Value> b2Var, Continuation<? super Unit> continuation) {
                Object objR0 = this.f59792a.r0(b2Var, continuation);
                return objR0 == CoroutineSingletons.COROUTINE_SUSPENDED ? objR0 : Unit.f107790a;
            }
        }

        /* JADX INFO: compiled from: FlowExt.kt */
        @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"R", "Landroidx/paging/b5;", "", "<anonymous>", "(Landroidx/paging/b5;)V", "androidx/paging/n0$a"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "androidx.paging.PageFetcher$injectRemoteEvents$1$invokeSuspend$$inlined$combineWithoutBatching$1", f = "PageFetcher.kt", i = {}, l = {org.objectweb.asm.w.G2}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        @SourceDebugExtension({"SMAP\nFlowExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FlowExt.kt\nandroidx/paging/FlowExtKt$combineWithoutBatching$2\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,208:1\n13537#2,3:209\n*S KotlinDebug\n*F\n+ 1 FlowExt.kt\nandroidx/paging/FlowExtKt$combineWithoutBatching$2\n*L\n129#1:209,3\n*E\n"})
        public static final class b extends SuspendLambda implements Function2<b5<b2<Value>>, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f59793a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private /* synthetic */ Object f59794b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ kotlinx.coroutines.flow.i f59795c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ kotlinx.coroutines.flow.i f59796d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ z1 f59797e;

            /* JADX INFO: compiled from: FlowExt.kt */
            @Metadata(d1 = {"\u0000\u0012\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0006\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001a\u00028\u00002\u0006\u0010\u0003\u001a\u00028\u00012\u0006\u0010\u0005\u001a\u00020\u0004H\n¨\u0006\u0007"}, d2 = {"T1", "T2", "t1", "t2", "Landroidx/paging/s;", "updateFrom", "", "androidx/paging/n0$a$c", "<anonymous>"}, k = 3, mv = {2, 1, 0})
            @DebugMetadata(c = "androidx.paging.PageFetcher$injectRemoteEvents$1$invokeSuspend$$inlined$combineWithoutBatching$1$1", f = "PageFetcher.kt", i = {}, l = {126}, m = "invokeSuspend", n = {}, s = {}, v = 1)
            @SourceDebugExtension({"SMAP\nFlowExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FlowExt.kt\nandroidx/paging/FlowExtKt$combineWithoutBatching$2$unbatchedFlowCombiner$1\n+ 2 PageFetcher.kt\nandroidx/paging/PageFetcher$injectRemoteEvents$1\n*L\n1#1,127:1\n279#2,35:128\n*E\n"})
            public static final class a extends SuspendLambda implements Function4<q1, b2<Value>, s, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                int f59798a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                /* synthetic */ Object f59799b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                /* synthetic */ Object f59800c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                /* synthetic */ Object f59801d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                final /* synthetic */ b5<b2<Value>> f59802e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                final /* synthetic */ z1 f59803f;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(b5 b5Var, Continuation continuation, z1 z1Var) {
                    super(4, continuation);
                    this.f59803f = z1Var;
                    this.f59802e = b5Var;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i10 = this.f59798a;
                    if (i10 == 0) {
                        ResultKt.n(obj);
                        Object obj2 = this.f59799b;
                        Object obj3 = this.f59800c;
                        s sVar = (s) this.f59801d;
                        b5<b2<Value>> b5Var = this.f59802e;
                        Object cVar = (b2) obj3;
                        q1 q1Var = (q1) obj2;
                        if (sVar == s.RECEIVER) {
                            cVar = new b2.c(this.f59803f.j(), q1Var);
                        } else if (cVar instanceof b2.b) {
                            b2.b bVar = (b2.b) cVar;
                            this.f59803f.e(bVar.t());
                            cVar = b2.b.n(bVar, null, null, 0, 0, bVar.t(), q1Var, 15, null);
                        } else if (cVar instanceof b2.a) {
                            z1 z1Var = this.f59803f;
                            r1 r1VarM = ((b2.a) cVar).m();
                            o1.c.f60530b.getClass();
                            z1Var.f(r1VarM, o1.c.f60532d);
                        } else {
                            if (!(cVar instanceof b2.c)) {
                                if (cVar instanceof b2.d) {
                                    throw new IllegalStateException("Paging generated an event to display a static list that\n originated from a paginated source. If you see this\n exception, it is most likely a bug in the library.\n Please file a bug so we can fix it at:\n https://issuetracker.google.com/issues/new?component=413106");
                                }
                                throw new NoWhenBranchMatchedException();
                            }
                            b2.c cVar2 = (b2.c) cVar;
                            this.f59803f.e(cVar2.l());
                            cVar = new b2.c(cVar2.l(), q1Var);
                        }
                        this.f59798a = 1;
                        if (b5Var.r0(cVar, this) == coroutineSingletons) {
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

                @Override // kotlin.jvm.functions.Function4
                /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
                public final Object H(q1 q1Var, b2<Value> b2Var, s sVar, Continuation<? super Unit> continuation) {
                    a aVar = new a(this.f59802e, continuation, this.f59803f);
                    aVar.f59799b = q1Var;
                    aVar.f59800c = b2Var;
                    aVar.f59801d = sVar;
                    return aVar.invokeSuspend(Unit.f107790a);
                }
            }

            /* JADX INFO: renamed from: androidx.paging.c2$k$b$b, reason: collision with other inner class name */
            /* JADX INFO: compiled from: FlowExt.kt */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V", "androidx/paging/n0$a$a"}, k = 3, mv = {2, 1, 0})
            @DebugMetadata(c = "androidx.paging.FlowExtKt$combineWithoutBatching$2$1$1", f = "FlowExt.kt", i = {}, l = {132}, m = "invokeSuspend", n = {}, s = {}, v = 1)
            @SourceDebugExtension({"SMAP\nFlowExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FlowExt.kt\nandroidx/paging/FlowExtKt$combineWithoutBatching$2$1$1\n*L\n1#1,143:1\n*E\n"})
            public static final class C0501b extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                int f59804a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ b5<b2<Value>> f59805b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final /* synthetic */ kotlinx.coroutines.flow.i f59806c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                final /* synthetic */ AtomicInteger f59807d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                final /* synthetic */ j5 f59808e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                final /* synthetic */ int f59809f;

                /* JADX INFO: renamed from: androidx.paging.c2$k$b$b$a */
                /* JADX INFO: compiled from: FlowExt.kt */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                @SourceDebugExtension({"SMAP\nFlowExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FlowExt.kt\nandroidx/paging/FlowExtKt$combineWithoutBatching$2$1$1$1\n*L\n1#1,137:1\n*E\n"})
                public static final class a<T> implements kotlinx.coroutines.flow.j {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    final /* synthetic */ j5 f59810a;

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    final /* synthetic */ int f59811b;

                    /* JADX INFO: renamed from: androidx.paging.c2$k$b$b$a$a, reason: collision with other inner class name */
                    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                    static final class C0502a extends ContinuationImpl {

                        /* JADX INFO: renamed from: a, reason: collision with root package name */
                        /* synthetic */ Object f59812a;

                        /* JADX INFO: renamed from: b, reason: collision with root package name */
                        int f59813b;

                        C0502a(Continuation continuation) {
                            super(continuation);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object obj) {
                            this.f59812a = obj;
                            this.f59813b |= Integer.MIN_VALUE;
                            return a.this.emit(null, this);
                        }
                    }

                    public a(j5 j5Var, int i10) {
                        this.f59810a = j5Var;
                        this.f59811b = i10;
                    }

                    /* JADX WARN: Code restructure failed: missing block: B:20:0x004c, code lost:
                    
                        if (kotlinx.coroutines.c4.a(r0) == r1) goto L21;
                     */
                    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                    @Override // kotlinx.coroutines.flow.j
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final Object emit(Object obj, Continuation<? super Unit> continuation) {
                        C0502a c0502a;
                        if (continuation instanceof C0502a) {
                            c0502a = (C0502a) continuation;
                            int i10 = c0502a.f59813b;
                            if ((i10 & Integer.MIN_VALUE) != 0) {
                                c0502a.f59813b = i10 - Integer.MIN_VALUE;
                            } else {
                                c0502a = new C0502a(continuation);
                            }
                        }
                        Object obj2 = c0502a.f59812a;
                        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                        int i11 = c0502a.f59813b;
                        if (i11 == 0) {
                            ResultKt.n(obj2);
                            j5 j5Var = this.f59810a;
                            int i12 = this.f59811b;
                            c0502a.f59813b = 1;
                            if (j5Var.a(i12, obj, c0502a) != coroutineSingletons) {
                            }
                            return coroutineSingletons;
                        }
                        if (i11 != 1) {
                            if (i11 != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.n(obj2);
                            return Unit.f107790a;
                        }
                        ResultKt.n(obj2);
                        c0502a.f59813b = 2;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0501b(kotlinx.coroutines.flow.i iVar, AtomicInteger atomicInteger, b5 b5Var, j5 j5Var, int i10, Continuation continuation) {
                    super(2, continuation);
                    this.f59806c = iVar;
                    this.f59807d = atomicInteger;
                    this.f59808e = j5Var;
                    this.f59809f = i10;
                    this.f59805b = b5Var;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C0501b(this.f59806c, this.f59807d, this.f59805b, this.f59808e, this.f59809f, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    AtomicInteger atomicInteger;
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i10 = this.f59804a;
                    try {
                        if (i10 == 0) {
                            ResultKt.n(obj);
                            kotlinx.coroutines.flow.i iVar = this.f59806c;
                            a aVar = new a(this.f59808e, this.f59809f);
                            this.f59804a = 1;
                            if (iVar.collect(aVar, this) == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                        } else {
                            if (i10 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.n(obj);
                        }
                        if (atomicInteger.decrementAndGet() == 0) {
                            m0.a.a(this.f59805b, null, 1, null);
                        }
                        return Unit.f107790a;
                    } finally {
                        if (this.f59807d.decrementAndGet() == 0) {
                            m0.a.a(this.f59805b, null, 1, null);
                        }
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
                public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
                    return ((C0501b) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
                }
            }

            /* JADX INFO: compiled from: FlowExt.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            @SourceDebugExtension({"SMAP\nFlowExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FlowExt.kt\nandroidx/paging/FlowExtKt$combineWithoutBatching$2$2\n*L\n1#1,146:1\n*E\n"})
            public static final class c implements Function0<Unit> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ kotlinx.coroutines.a0 f59815a;

                public c(kotlinx.coroutines.a0 a0Var) {
                    this.f59815a = a0Var;
                }

                public final void d() {
                    m2.a.b(this.f59815a, null, 1, null);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    d();
                    return Unit.f107790a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(kotlinx.coroutines.flow.i iVar, kotlinx.coroutines.flow.i iVar2, Continuation continuation, z1 z1Var) {
                super(2, continuation);
                this.f59795c = iVar;
                this.f59796d = iVar2;
                this.f59797e = z1Var;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                b bVar = new b(this.f59795c, this.f59796d, continuation, this.f59797e);
                bVar.f59794b = obj;
                return bVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                int i10 = 0;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i11 = this.f59793a;
                if (i11 == 0) {
                    ResultKt.n(obj);
                    b5 b5Var = (b5) this.f59794b;
                    AtomicInteger atomicInteger = new AtomicInteger(2);
                    j5 j5Var = new j5(new a(b5Var, null, this.f59797e));
                    kotlinx.coroutines.a0 a0VarC = kotlinx.coroutines.q2.c(null, 1, null);
                    kotlinx.coroutines.flow.i[] iVarArr = {this.f59795c, this.f59796d};
                    int i12 = 0;
                    while (i10 < 2) {
                        b5 b5Var2 = b5Var;
                        b5Var = b5Var2;
                        kotlinx.coroutines.k.f(b5Var, a0VarC, null, new C0501b(iVarArr[i10], atomicInteger, b5Var2, j5Var, i12, null), 2, null);
                        i10++;
                        atomicInteger = atomicInteger;
                        i12++;
                        j5Var = j5Var;
                    }
                    c cVar = new c(a0VarC);
                    this.f59793a = 1;
                    if (b5Var.l0(cVar, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.n(obj);
                }
                return Unit.f107790a;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(b5<b2<Value>> b5Var, Continuation<? super Unit> continuation) {
                return ((b) create(b5Var, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        k(u4<Key, Value> u4Var, e2<Key, Value> e2Var, z1 z1Var, Continuation<? super k> continuation) {
            super(2, continuation);
            this.f59789c = u4Var;
            this.f59790d = e2Var;
            this.f59791e = z1Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            k kVar = new k(this.f59789c, this.f59790d, this.f59791e, continuation);
            kVar.f59788b = obj;
            return kVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f59787a;
            if (i10 == 0) {
                ResultKt.n(obj);
                b5 b5Var = (b5) this.f59788b;
                kotlinx.coroutines.flow.i iVarA = a5.a(new b(this.f59789c.getState(), this.f59790d.z(), null, this.f59791e));
                a aVar = new a(b5Var);
                this.f59787a = 1;
                if (iVarA.collect(aVar, this) == coroutineSingletons) {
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
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(b5<b2<Value>> b5Var, Continuation<? super Unit> continuation) {
            return ((k) create(b5Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public c2(@qd.l Function1<? super Continuation<? super w3<Key, Value>>, ? extends Object> pagingSourceFactory, @qd.m Key key, @qd.l c3 config, @qd.m h4<Key, Value> h4Var) {
        Intrinsics.p(pagingSourceFactory, "pagingSourceFactory");
        Intrinsics.p(config, "config");
        this.f59737a = pagingSourceFactory;
        this.f59738b = key;
        this.f59739c = config;
        DefaultConstructorMarker defaultConstructorMarker = null;
        int i10 = 1;
        this.f59740d = new w<>(defaultConstructorMarker, i10, defaultConstructorMarker);
        this.f59741e = new w<>(defaultConstructorMarker, i10, defaultConstructorMarker);
        this.f59742f = a5.a(new g(h4Var, this, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(w3<Key, Value> w3Var, Continuation<? super w3<Key, Value>> continuation) {
        h hVar;
        if (continuation instanceof h) {
            hVar = (h) continuation;
            int i10 = hVar.f59786d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                hVar.f59786d = i10 - Integer.MIN_VALUE;
            } else {
                hVar = new h(this, continuation);
            }
        }
        Object objInvoke = hVar.f59784b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = hVar.f59786d;
        if (i11 == 0) {
            ResultKt.n(objInvoke);
            Function1<Continuation<? super w3<Key, Value>>, Object> function1 = this.f59737a;
            hVar.f59783a = w3Var;
            hVar.f59786d = 1;
            objInvoke = function1.invoke(hVar);
            if (objInvoke == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            w3Var = (w3) hVar.f59783a;
            ResultKt.n(objInvoke);
        }
        w3 w3Var2 = (w3) objInvoke;
        if (w3Var2 instanceof v) {
            ((v) w3Var2).a(this.f59739c.f59819a);
        }
        if (w3Var2 == w3Var) {
            throw new IllegalStateException("An instance of PagingSource was re-used when Pager expected to create a new\ninstance. Ensure that the pagingSourceFactory passed to Pager always returns a\nnew instance of PagingSource.");
        }
        w3Var2.k(new i(this));
        if (w3Var != null) {
            w3Var.l(new j(this));
        }
        if (w3Var != null) {
            w3Var.h();
        }
        if (t3.f60761a.a(3)) {
            String message = "Generated new PagingSource " + w3Var2;
            Intrinsics.p(message, "message");
        }
        return w3Var2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final kotlinx.coroutines.flow.i<b2<Value>> j(e2<Key, Value> e2Var, kotlinx.coroutines.m2 m2Var, u4<Key, Value> u4Var) {
        return u4Var == null ? e2Var.z() : q.a(m2Var, new k(u4Var, e2Var, new z1(), null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void k() {
        this.f59740d.b(new b.c(false, e.b.f59756a));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void n(c2 c2Var, Object obj, int i10, Object obj2) {
        if ((i10 & 1) != 0) {
            obj = null;
        }
        c2Var.m(obj);
    }

    @qd.l
    public final kotlinx.coroutines.flow.i<d3<Value>> i() {
        return this.f59742f;
    }

    public final void l(@qd.l r1 loadType) {
        b bVar;
        Intrinsics.p(loadType, "loadType");
        int i10 = f.f59759a[loadType.ordinal()];
        if (i10 == 1) {
            bVar = b.a.f59747b;
        } else {
            if (i10 != 2) {
                if (i10 == 3) {
                    throw new IllegalArgumentException("Load only applies to APPEND or PREPEND");
                }
                throw new NoWhenBranchMatchedException();
            }
            bVar = b.C0499b.f59748b;
        }
        this.f59740d.b(bVar);
    }

    public final void m(@qd.m Value value) {
        this.f59740d.b(new b.c(true, value == null ? e.b.f59756a : new e.d(value)));
    }

    public final void o() {
        this.f59740d.b(new b.c(true, e.a.f59755a));
    }

    public final void p() {
        this.f59741e.b(Unit.f107790a);
    }

    public /* synthetic */ c2(Function1 function1, Object obj, c3 c3Var, h4 h4Var, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(function1, obj, c3Var, (i10 & 8) != 0 ? null : h4Var);
    }
}