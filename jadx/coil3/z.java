package coil3;

import android.content.Context;
import coil3.h;
import coil3.j;
import coil3.memory.e;
import coil3.request.NullRequestDataException;
import coil3.request.f;
import coil3.t;
import coil3.util.w;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.j1;
import kotlinx.coroutines.o2;
import kotlinx.coroutines.r0;
import kotlinx.coroutines.s0;
import kotlinx.coroutines.z0;

/* JADX INFO: compiled from: RealImageLoader.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001:\u0001&B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J \u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0082@¢\u0006\u0004\b\u000b\u0010\fJ)\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J)\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u00162\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0019\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0018\u0010\u001f\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0013H\u0016¢\u0006\u0004\b!\u0010\"J\u000f\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b$\u0010%R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u0014\u0010-\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u00100\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010/R\u0014\u00103\u001a\u0002018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u00102R\u001a\u00108\u001a\u0002048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001f\u00105\u001a\u0004\b6\u00107R\u0014\u0010;\u001a\u0002098VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b+\u0010:R\u001d\u0010A\u001a\u0004\u0018\u00010<8VX\u0096\u0084\u0002¢\u0006\f\u001a\u0004\b=\u0010>*\u0004\b?\u0010@R\u001d\u0010E\u001a\u0004\u0018\u00010B8VX\u0096\u0084\u0002¢\u0006\f\u001a\u0004\b&\u0010C*\u0004\bD\u0010@R\u000b\u0010!\u001a\u00020F8\u0002X\u0082\u0004¨\u0006G"}, d2 = {"Lcoil3/z;", "Lcoil3/t;", "Lcoil3/z$a;", "options", "<init>", "(Lcoil3/z$a;)V", "Lcoil3/request/f;", "initialRequest", "", "type", "Lcoil3/request/l;", "h", "(Lcoil3/request/f;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcoil3/request/t;", "result", "Lcoil3/target/c;", "target", "Lcoil3/j;", "eventListener", "", "p", "(Lcoil3/request/t;Lcoil3/target/c;Lcoil3/j;)V", "Lcoil3/request/e;", "o", "(Lcoil3/request/e;Lcoil3/target/c;Lcoil3/j;)V", "request", "n", "(Lcoil3/request/f;Lcoil3/j;)V", "Lcoil3/request/d;", "d", "(Lcoil3/request/f;)Lcoil3/request/d;", "e", "(Lcoil3/request/f;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "shutdown", "()V", "Lcoil3/t$a;", "c", "()Lcoil3/t$a;", "a", "Lcoil3/z$a;", "k", "()Lcoil3/z$a;", "Lkotlinx/coroutines/r0;", "b", "Lkotlinx/coroutines/r0;", "scope", "Lcoil3/util/f0;", "Lcoil3/util/f0;", "systemCallbacks", "Lcoil3/request/r;", "Lcoil3/request/r;", "requestService", "Lcoil3/h;", "Lcoil3/h;", "getComponents", "()Lcoil3/h;", "components", "Lcoil3/request/f$b;", "()Lcoil3/request/f$b;", "defaults", "Lcoil3/memory/e;", "f", "()Lcoil3/memory/e;", "getMemoryCache$delegate", "(Lcoil3/z;)Ljava/lang/Object;", "memoryCache", "Lcoil3/disk/a;", "()Lcoil3/disk/a;", "getDiskCache$delegate", "diskCache", "Lkotlinx/atomicfu/AtomicBoolean;", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRealImageLoader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RealImageLoader.kt\ncoil3/RealImageLoader\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 logging.kt\ncoil3/util/LoggingKt\n+ 4 RealImageLoader.android.kt\ncoil3/RealImageLoader_androidKt\n*L\n1#1,313:1\n1#2:314\n63#3,4:315\n63#3,4:334\n63#3,4:353\n54#4,15:319\n54#4,15:338\n*S KotlinDebug\n*F\n+ 1 RealImageLoader.kt\ncoil3/RealImageLoader\n*L\n187#1:315,4\n203#1:334,4\n217#1:353,4\n190#1:319,15\n206#1:338,15\n*E\n"})
public final class z implements t {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f69677g = AtomicIntegerFieldUpdater.newUpdater(z.class, "f");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final a f69678a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final r0 f69679b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final coil3.util.f0 f69680c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final coil3.request.r f69681d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final h f69682e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private volatile /* synthetic */ int f69683f;

    /* JADX INFO: compiled from: RealImageLoader.kt */
    @Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0086\b\u0018\u00002\u00020\u0001BU\u0012\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u000e\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007\u0012\u000e\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0007\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0014\u0010\u0014\u001a\u00060\u0002j\u0002`\u0003HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0018\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0018\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0007HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\fHÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u000eHÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0004\b\u001f\u0010 Jl\u0010!\u001a\u00020\u00002\f\b\u0002\u0010\u0004\u001a\u00060\u0002j\u0002`\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0010\b\u0002\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00072\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00072\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÆ\u0001¢\u0006\u0004\b!\u0010\"J\u0010\u0010$\u001a\u00020#HÖ\u0001¢\u0006\u0004\b$\u0010%J\u0010\u0010'\u001a\u00020&HÖ\u0001¢\u0006\u0004\b'\u0010(J\u001a\u0010+\u001a\u00020*2\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b+\u0010,R\u001b\u0010\u0004\u001a\u00060\u0002j\u0002`\u00038\u0006¢\u0006\f\n\u0004\b\u0014\u0010-\u001a\u0004\b.\u0010\u0015R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0016\u0010/\u001a\u0004\b0\u0010\u0017R\u001f\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00078\u0006¢\u0006\f\n\u0004\b\u0018\u00101\u001a\u0004\b2\u0010\u0019R\u001f\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00078\u0006¢\u0006\f\n\u0004\b\u001a\u00101\u001a\u0004\b3\u0010\u0019R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\u001b\u00104\u001a\u0004\b5\u0010\u001cR\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u001d\u00106\u001a\u0004\b7\u0010\u001eR\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b\u001f\u00108\u001a\u0004\b9\u0010 ¨\u0006:"}, d2 = {"Lcoil3/z$a;", "", "Landroid/content/Context;", "Lcoil3/PlatformContext;", "application", "Lcoil3/request/f$b;", "defaults", "Lkotlin/Lazy;", "Lcoil3/memory/e;", "memoryCacheLazy", "Lcoil3/disk/a;", "diskCacheLazy", "Lcoil3/j$c;", "eventListenerFactory", "Lcoil3/h;", "componentRegistry", "Lcoil3/util/w;", "logger", "<init>", "(Landroid/content/Context;Lcoil3/request/f$b;Lkotlin/Lazy;Lkotlin/Lazy;Lcoil3/j$c;Lcoil3/h;Lcoil3/util/w;)V", "a", "()Landroid/content/Context;", "b", "()Lcoil3/request/f$b;", "c", "()Lkotlin/Lazy;", "d", "e", "()Lcoil3/j$c;", "f", "()Lcoil3/h;", "g", "()Lcoil3/util/w;", "h", "(Landroid/content/Context;Lcoil3/request/f$b;Lkotlin/Lazy;Lkotlin/Lazy;Lcoil3/j$c;Lcoil3/h;Lcoil3/util/w;)Lcoil3/z$a;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Landroid/content/Context;", "j", "Lcoil3/request/f$b;", "l", "Lkotlin/Lazy;", "p", "m", "Lcoil3/j$c;", "n", "Lcoil3/h;", "k", "Lcoil3/util/w;", "o", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final Context f69684a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        private final f.b f69685b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @qd.l
        private final Lazy<coil3.memory.e> f69686c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @qd.l
        private final Lazy<coil3.disk.a> f69687d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @qd.l
        private final j.c f69688e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @qd.l
        private final h f69689f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @qd.m
        private final coil3.util.w f69690g;

        /* JADX WARN: Multi-variable type inference failed */
        public a(@qd.l Context context, @qd.l f.b bVar, @qd.l Lazy<? extends coil3.memory.e> lazy, @qd.l Lazy<? extends coil3.disk.a> lazy2, @qd.l j.c cVar, @qd.l h hVar, @qd.m coil3.util.w wVar) {
            this.f69684a = context;
            this.f69685b = bVar;
            this.f69686c = lazy;
            this.f69687d = lazy2;
            this.f69688e = cVar;
            this.f69689f = hVar;
            this.f69690g = wVar;
        }

        public static a i(a aVar, Context context, f.b bVar, Lazy lazy, Lazy lazy2, j.c cVar, h hVar, coil3.util.w wVar, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                context = aVar.f69684a;
            }
            if ((i10 & 2) != 0) {
                bVar = aVar.f69685b;
            }
            if ((i10 & 4) != 0) {
                lazy = aVar.f69686c;
            }
            if ((i10 & 8) != 0) {
                lazy2 = aVar.f69687d;
            }
            if ((i10 & 16) != 0) {
                cVar = aVar.f69688e;
            }
            if ((i10 & 32) != 0) {
                hVar = aVar.f69689f;
            }
            if ((i10 & 64) != 0) {
                wVar = aVar.f69690g;
            }
            coil3.util.w wVar2 = wVar;
            aVar.getClass();
            h hVar2 = hVar;
            j.c cVar2 = cVar;
            Lazy lazy3 = lazy;
            return new a(context, bVar, lazy3, lazy2, cVar2, hVar2, wVar2);
        }

        @qd.l
        public final Context a() {
            return this.f69684a;
        }

        @qd.l
        public final f.b b() {
            return this.f69685b;
        }

        @qd.l
        public final Lazy<coil3.memory.e> c() {
            return this.f69686c;
        }

        @qd.l
        public final Lazy<coil3.disk.a> d() {
            return this.f69687d;
        }

        @qd.l
        public final j.c e() {
            return this.f69688e;
        }

        public boolean equals(@qd.m Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.g(this.f69684a, aVar.f69684a) && Intrinsics.g(this.f69685b, aVar.f69685b) && Intrinsics.g(this.f69686c, aVar.f69686c) && Intrinsics.g(this.f69687d, aVar.f69687d) && Intrinsics.g(this.f69688e, aVar.f69688e) && Intrinsics.g(this.f69689f, aVar.f69689f) && Intrinsics.g(this.f69690g, aVar.f69690g);
        }

        @qd.l
        public final h f() {
            return this.f69689f;
        }

        @qd.m
        public final coil3.util.w g() {
            return this.f69690g;
        }

        @qd.l
        public final a h(@qd.l Context context, @qd.l f.b bVar, @qd.l Lazy<? extends coil3.memory.e> lazy, @qd.l Lazy<? extends coil3.disk.a> lazy2, @qd.l j.c cVar, @qd.l h hVar, @qd.m coil3.util.w wVar) {
            return new a(context, bVar, lazy, lazy2, cVar, hVar, wVar);
        }

        public int hashCode() {
            int iHashCode = (this.f69689f.hashCode() + ((this.f69688e.hashCode() + ((this.f69687d.hashCode() + ((this.f69686c.hashCode() + ((this.f69685b.hashCode() + (this.f69684a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31)) * 31;
            coil3.util.w wVar = this.f69690g;
            return iHashCode + (wVar == null ? 0 : wVar.hashCode());
        }

        @qd.l
        public final Context j() {
            return this.f69684a;
        }

        @qd.l
        public final h k() {
            return this.f69689f;
        }

        @qd.l
        public final f.b l() {
            return this.f69685b;
        }

        @qd.l
        public final Lazy<coil3.disk.a> m() {
            return this.f69687d;
        }

        @qd.l
        public final j.c n() {
            return this.f69688e;
        }

        @qd.m
        public final coil3.util.w o() {
            return this.f69690g;
        }

        @qd.l
        public final Lazy<coil3.memory.e> p() {
            return this.f69686c;
        }

        @qd.l
        public String toString() {
            return "Options(application=" + this.f69684a + ", defaults=" + this.f69685b + ", memoryCacheLazy=" + this.f69686c + ", diskCacheLazy=" + this.f69687d + ", eventListenerFactory=" + this.f69688e + ", componentRegistry=" + this.f69689f + ", logger=" + this.f69690g + ')';
        }
    }

    /* JADX INFO: compiled from: RealImageLoader.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "Lcoil3/request/l;", "<anonymous>", "(Lkotlinx/coroutines/r0;)Lcoil3/request/l;"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "coil3.RealImageLoader$enqueue$job$1", f = "RealImageLoader.kt", i = {}, l = {66}, m = "invokeSuspend", n = {}, s = {})
    static final class b extends SuspendLambda implements Function2<r0, Continuation<? super coil3.request.l>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f69691a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ coil3.request.f f69693c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(coil3.request.f fVar, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f69693c = fVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return z.this.new b(this.f69693c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            coil3.util.w wVarO;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f69691a;
            if (i10 == 0) {
                ResultKt.n(obj);
                z zVar = z.this;
                coil3.request.f fVar = this.f69693c;
                this.f69691a = 1;
                obj = zVar.h(fVar, 0, this);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
            }
            z zVar2 = z.this;
            coil3.request.l lVar = (coil3.request.l) obj;
            if ((lVar instanceof coil3.request.e) && (wVarO = zVar2.k().o()) != null) {
                coil3.util.x.b(wVarO, "RealImageLoader", ((coil3.request.e) lVar).c());
            }
            return obj;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(r0 r0Var, Continuation<? super coil3.request.l> continuation) {
            return ((b) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: RealImageLoader.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "Lcoil3/request/l;", "<anonymous>", "(Lkotlinx/coroutines/r0;)Lcoil3/request/l;"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "coil3.RealImageLoader$execute$2", f = "RealImageLoader.kt", i = {}, l = {org.objectweb.asm.w.f117759y1}, m = "invokeSuspend", n = {}, s = {})
    static final class c extends SuspendLambda implements Function2<r0, Continuation<? super coil3.request.l>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f69694a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f69695b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ coil3.request.f f69696c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ z f69697d;

        /* JADX INFO: compiled from: RealImageLoader.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "Lcoil3/request/l;", "<anonymous>", "(Lkotlinx/coroutines/r0;)Lcoil3/request/l;"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "coil3.RealImageLoader$execute$2$job$1", f = "RealImageLoader.kt", i = {}, l = {org.objectweb.asm.w.f117739u1}, m = "invokeSuspend", n = {}, s = {})
        static final class a extends SuspendLambda implements Function2<r0, Continuation<? super coil3.request.l>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f69698a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ z f69699b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ coil3.request.f f69700c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(z zVar, coil3.request.f fVar, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f69699b = zVar;
                this.f69700c = fVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f69699b, this.f69700c, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.f69698a;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.n(obj);
                    return obj;
                }
                ResultKt.n(obj);
                z zVar = this.f69699b;
                coil3.request.f fVar = this.f69700c;
                this.f69698a = 1;
                Object objH = zVar.h(fVar, 1, this);
                return objH == coroutineSingletons ? coroutineSingletons : objH;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(r0 r0Var, Continuation<? super coil3.request.l> continuation) {
                return ((a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(coil3.request.f fVar, z zVar, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f69696c = fVar;
            this.f69697d = zVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            c cVar = new c(this.f69696c, this.f69697d, continuation);
            cVar.f69695b = obj;
            return cVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f69694a;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
                return obj;
            }
            ResultKt.n(obj);
            z0<coil3.request.l> z0VarA = d0.c(this.f69696c, kotlinx.coroutines.k.b((r0) this.f69695b, j1.e().U0(), null, new a(this.f69697d, this.f69696c, null), 2, null)).a();
            this.f69694a = 1;
            Object objF = z0VarA.f(this);
            return objF == coroutineSingletons ? coroutineSingletons : objF;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(r0 r0Var, Continuation<? super coil3.request.l> continuation) {
            return ((c) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: RealImageLoader.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "coil3.RealImageLoader", f = "RealImageLoader.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2}, l = {org.objectweb.asm.w.f117675h2, 133, org.objectweb.asm.w.f117755x2}, m = "execute", n = {"this", "requestDelegate", "request", "eventListener", "this", "requestDelegate", "request", "eventListener", "cachedPlaceholder", "sizeResolver", "this", "requestDelegate", "request", "eventListener"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2", "L$3"})
    static final class d extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f69701a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f69702b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f69703c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f69704d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Object f69705e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        Object f69706f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        /* synthetic */ Object f69707g;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        int f69709i;

        d(Continuation<? super d> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f69707g = obj;
            this.f69709i |= Integer.MIN_VALUE;
            return z.this.h(null, 0, this);
        }
    }

    /* JADX INFO: compiled from: RealImageLoader.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "Lcoil3/request/l;", "<anonymous>", "(Lkotlinx/coroutines/r0;)Lcoil3/request/l;"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "coil3.RealImageLoader$execute$result$1", f = "RealImageLoader.kt", i = {}, l = {org.objectweb.asm.w.H2}, m = "invokeSuspend", n = {}, s = {})
    static final class e extends SuspendLambda implements Function2<r0, Continuation<? super coil3.request.l>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f69710a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ coil3.request.f f69711b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ z f69712c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ coil3.size.i f69713d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ coil3.size.k f69714e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ j f69715f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ n f69716g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(coil3.request.f fVar, z zVar, coil3.size.i iVar, coil3.size.k kVar, j jVar, n nVar, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f69711b = fVar;
            this.f69712c = zVar;
            this.f69713d = iVar;
            this.f69714e = kVar;
            this.f69715f = jVar;
            this.f69716g = nVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(this.f69711b, this.f69712c, this.f69713d, this.f69714e, this.f69715f, this.f69716g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f69710a;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
                return obj;
            }
            ResultKt.n(obj);
            coil3.intercept.d dVar = new coil3.intercept.d(this.f69711b, this.f69712c.getComponents().g(), 0, this.f69711b, this.f69713d, this.f69714e, this.f69715f, this.f69716g != null);
            this.f69710a = 1;
            Object objA = dVar.a(this);
            return objA == coroutineSingletons ? coroutineSingletons : objA;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(r0 r0Var, Continuation<? super coil3.request.l> continuation) {
            return ((e) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    public z(@qd.l a aVar) {
        this.f69678a = aVar;
        this.f69679b = c0.d(aVar.o());
        coil3.util.a aVar2 = new coil3.util.a(this);
        this.f69680c = aVar2;
        coil3.request.a aVar3 = new coil3.request.a(this, aVar2, aVar.o());
        this.f69681d = aVar3;
        aVar.getClass();
        aVar.getClass();
        h hVarK = aVar.k();
        hVarK.getClass();
        h.a aVar4 = new h.a(hVarK);
        c0.f(aVar4, aVar);
        d0.a(aVar4, aVar);
        e0.a(aVar4, aVar);
        c0.e(aVar4);
        aVar4.j(new coil3.intercept.a(this, aVar2, aVar3, aVar.o()));
        this.f69682e = aVar4.s();
        this.f69683f = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't wrap try/catch for region: R(16:0|2|(2:4|(1:6)(1:7))(0)|8|(6:(1:(1:(7:13|116|14|79|(1:81)(2:82|(1:84)(2:87|88))|85|86)(2:18|19))(12:20|113|21|22|23|117|73|74|106|75|(5:78|79|(0)(0)|85|86)|77))(4:28|111|29|46)|26|27|115|95|(3:97|98|99)(2:102|103))(6:33|(1:35)(1:36)|37|108|38|(2:40|(3:42|(2:45|46)|77)(1:49))(2:93|94))|109|50|(1:59)(1:56)|60|(2:(1:63)(1:64)|65)|66|(1:68)|69|(8:72|23|117|73|74|106|75|(0))|77|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0118, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0119, code lost:
    
        r6 = r2;
        r4 = r5;
        r5 = r8;
     */
    /* JADX WARN: Removed duplicated region for block: B:102:0x01db A[Catch: all -> 0x01d9, TRY_ENTER, TryCatch #5 {all -> 0x01d9, blocks: (B:95:0x01c6, B:97:0x01ca, B:102:0x01db, B:103:0x01de), top: B:115:0x01c6 }] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0193 A[Catch: all -> 0x0049, TryCatch #6 {all -> 0x0049, blocks: (B:14:0x0044, B:79:0x018d, B:81:0x0193, B:82:0x019e, B:84:0x01a2, B:87:0x01b0, B:88:0x01b5), top: B:116:0x0044 }] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x019e A[Catch: all -> 0x0049, TryCatch #6 {all -> 0x0049, blocks: (B:14:0x0044, B:79:0x018d, B:81:0x0193, B:82:0x019e, B:84:0x01a2, B:87:0x01b0, B:88:0x01b5), top: B:116:0x0044 }] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01ca A[Catch: all -> 0x01d9, TRY_LEAVE, TryCatch #5 {all -> 0x01d9, blocks: (B:95:0x01c6, B:97:0x01ca, B:102:0x01db, B:103:0x01de), top: B:115:0x01c6 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(coil3.request.f fVar, int i10, Continuation<? super coil3.request.l> continuation) {
        d dVar;
        coil3.request.q qVarC;
        coil3.request.f fVarD;
        z zVar;
        coil3.request.q qVar;
        j jVar;
        z zVar2;
        coil3.request.f fVar2;
        j jVar2;
        coil3.request.q qVar2;
        n nVar;
        j jVar3;
        coil3.size.k kVar;
        coil3.memory.e eVarF;
        e.c cVarC;
        coil3.request.f fVar3;
        z zVar3;
        j jVar4;
        coil3.request.l lVar;
        if (continuation instanceof d) {
            dVar = (d) continuation;
            int i11 = dVar.f69709i;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                dVar.f69709i = i11 - Integer.MIN_VALUE;
            } else {
                dVar = new d(continuation);
            }
        }
        Object objH = dVar.f69707g;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i12 = dVar.f69709i;
        if (i12 != 0) {
            if (i12 == 1) {
                jVar2 = (j) dVar.f69704d;
                fVar2 = (coil3.request.f) dVar.f69703c;
                qVar2 = (coil3.request.q) dVar.f69702b;
                zVar2 = (z) dVar.f69701a;
                try {
                    ResultKt.n(objH);
                    qVarC = qVar2;
                } catch (Throwable th) {
                    th = th;
                    jVar = jVar2;
                    fVarD = fVar2;
                    qVar = qVar2;
                }
            } else if (i12 == 2) {
                coil3.size.k kVar2 = (coil3.size.k) dVar.f69706f;
                n nVar2 = (n) dVar.f69705e;
                j jVar5 = (j) dVar.f69704d;
                fVar2 = (coil3.request.f) dVar.f69703c;
                qVar2 = (coil3.request.q) dVar.f69702b;
                zVar2 = (z) dVar.f69701a;
                try {
                    ResultKt.n(objH);
                    kVar = kVar2;
                    nVar = nVar2;
                    jVar3 = jVar5;
                    fVar3 = fVar2;
                    zVar3 = zVar2;
                    try {
                        jVar3.getClass();
                        CoroutineContext coroutineContextQ = fVar3.q();
                        e eVar = new e(fVar3, zVar3, (coil3.size.i) objH, kVar, jVar3, nVar, null);
                        jVar4 = jVar3;
                        try {
                            dVar.f69701a = zVar3;
                            dVar.f69702b = qVar2;
                            dVar.f69703c = fVar3;
                            dVar.f69704d = jVar4;
                            dVar.f69705e = null;
                            dVar.f69706f = null;
                            dVar.f69709i = 3;
                            objH = kotlinx.coroutines.i.h(coroutineContextQ, eVar, dVar);
                            if (objH != coroutineSingletons) {
                                jVar = jVar4;
                                qVar = qVar2;
                                fVarD = fVar3;
                                zVar = zVar3;
                                lVar = (coil3.request.l) objH;
                                if (!(lVar instanceof coil3.request.t)) {
                                }
                                return lVar;
                            }
                            return coroutineSingletons;
                        } catch (Throwable th2) {
                            th = th2;
                            jVar = jVar4;
                            qVar = qVar2;
                            fVarD = fVar3;
                            zVar = zVar3;
                            if (!(th instanceof CancellationException)) {
                            }
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        jVar4 = jVar3;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    jVar = jVar5;
                    fVarD = fVar2;
                    qVar = qVar2;
                    zVar = zVar2;
                }
            } else {
                if (i12 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                jVar = (j) dVar.f69704d;
                fVarD = (coil3.request.f) dVar.f69703c;
                qVar = (coil3.request.q) dVar.f69702b;
                zVar = (z) dVar.f69701a;
                try {
                    ResultKt.n(objH);
                    lVar = (coil3.request.l) objH;
                    if (!(lVar instanceof coil3.request.t)) {
                        zVar.p((coil3.request.t) lVar, fVarD.B(), jVar);
                    } else {
                        if (!(lVar instanceof coil3.request.e)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        zVar.o((coil3.request.e) lVar, fVarD.B(), jVar);
                    }
                    return lVar;
                } catch (Throwable th5) {
                    th = th5;
                }
            }
            fVarD = fVar2;
            qVar = qVar2;
            zVar = zVar2;
            try {
                if (!(th instanceof CancellationException)) {
                    zVar.n(fVarD, jVar);
                    throw th;
                }
                coil3.request.e eVarC = coil3.util.j0.c(fVarD, th);
                zVar.o(eVarC, fVarD.B(), jVar);
                return eVarC;
            } finally {
                qVar.b();
            }
        }
        ResultKt.n(objH);
        qVarC = this.f69681d.c(fVar, o2.A(dVar.getContext()), i10 == 0);
        qVarC.c();
        f.a aVarE = coil3.request.f.E(fVar, null, 1, null);
        aVarE.i(this.f69678a.l());
        fVarD = aVarE.d();
        j jVarC = this.f69678a.n().c(fVarD);
        try {
            if (Intrinsics.g(fVarD.d(), coil3.request.n.f69518a)) {
                throw new NullRequestDataException();
            }
            qVarC.start();
            if (i10 == 0) {
                dVar.f69701a = this;
                dVar.f69702b = qVarC;
                dVar.f69703c = fVarD;
                dVar.f69704d = jVarC;
                dVar.f69709i = 1;
                if (qVarC.a(dVar) != coroutineSingletons) {
                    zVar2 = this;
                    fVar2 = fVarD;
                    jVar2 = jVarC;
                    qVar2 = qVarC;
                    qVarC = qVar2;
                }
                return coroutineSingletons;
            }
            zVar2 = this;
            fVar2 = fVarD;
            jVar2 = jVarC;
        } catch (Throwable th6) {
            th = th6;
            zVar = this;
            qVar = qVarC;
            jVar = jVarC;
        }
        e.b bVarX = fVar2.x();
        n nVarD = (bVarX == null || (eVarF = zVar2.f()) == null || (cVarC = eVarF.c(bVarX)) == null) ? null : cVarC.d();
        coil3.target.c cVarB = fVar2.B();
        if (cVarB != null) {
            cVarB.a(nVarD == null ? fVar2.F() : nVarD);
        }
        jVar2.getClass();
        f.d dVarR = fVar2.r();
        if (dVarR != null) {
            dVarR.c(fVar2);
        }
        coil3.size.k kVarD = zVar2.f69681d.d(fVar2);
        dVar.f69701a = zVar2;
        dVar.f69702b = qVarC;
        dVar.f69703c = fVar2;
        dVar.f69704d = jVar2;
        dVar.f69705e = nVarD;
        dVar.f69706f = kVarD;
        dVar.f69709i = 2;
        Object objA = kVarD.a(dVar);
        if (objA != coroutineSingletons) {
            nVar = nVarD;
            jVar3 = jVar2;
            kVar = kVarD;
            qVar2 = qVarC;
            objH = objA;
            fVar3 = fVar2;
            zVar3 = zVar2;
            jVar3.getClass();
            CoroutineContext coroutineContextQ2 = fVar3.q();
            e eVar2 = new e(fVar3, zVar3, (coil3.size.i) objH, kVar, jVar3, nVar, null);
            jVar4 = jVar3;
            dVar.f69701a = zVar3;
            dVar.f69702b = qVar2;
            dVar.f69703c = fVar3;
            dVar.f69704d = jVar4;
            dVar.f69705e = null;
            dVar.f69706f = null;
            dVar.f69709i = 3;
            objH = kotlinx.coroutines.i.h(coroutineContextQ2, eVar2, dVar);
            if (objH != coroutineSingletons) {
            }
        }
        return coroutineSingletons;
    }

    private static Object i(z zVar) {
        return zVar.f69678a.m();
    }

    private static Object j(z zVar) {
        return zVar.f69678a.p();
    }

    private final /* synthetic */ int l() {
        return this.f69683f;
    }

    private final void n(coil3.request.f fVar, j jVar) {
        coil3.util.w wVarO = this.f69678a.o();
        if (wVarO != null) {
            w.a aVar = w.a.Info;
            if (wVarO.b().compareTo(aVar) <= 0) {
                wVarO.c("RealImageLoader", aVar, "🏗 Cancelled - " + fVar.d(), null);
            }
        }
        jVar.getClass();
        f.d dVarR = fVar.r();
        if (dVarR != null) {
            dVarR.d(fVar);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0056  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void o(coil3.request.e eVar, coil3.target.c cVar, j jVar) {
        coil3.request.f request = eVar.getRequest();
        coil3.util.w wVarO = this.f69678a.o();
        if (wVarO != null) {
            w.a aVar = w.a.Info;
            if (wVarO.b().compareTo(aVar) <= 0) {
                wVarO.c("RealImageLoader", aVar, "🚨 Failed - " + request.d() + " - " + eVar.c(), null);
            }
        }
        if (cVar instanceof coil3.transition.e) {
            coil3.transition.d dVarA = coil3.request.k.V(eVar.getRequest()).a((coil3.transition.e) cVar, eVar);
            if (!(dVarA instanceof coil3.transition.c)) {
                jVar.getClass();
                dVarA.a();
            }
        } else if (cVar != null) {
            cVar.d(eVar.i0());
        }
        jVar.getClass();
        f.d dVarR = request.r();
        if (dVarR != null) {
            dVarR.a(request, eVar);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0064  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void p(coil3.request.t tVar, coil3.target.c cVar, j jVar) {
        coil3.request.f request = tVar.getRequest();
        coil3.decode.h hVarC = tVar.c();
        coil3.util.w wVarO = this.f69678a.o();
        if (wVarO != null) {
            w.a aVar = w.a.Info;
            if (wVarO.b().compareTo(aVar) <= 0) {
                wVarO.c("RealImageLoader", aVar, coil3.util.j0.k(hVarC) + " Successful (" + hVarC.name() + ") - " + request.d(), null);
            }
        }
        if (cVar instanceof coil3.transition.e) {
            coil3.transition.d dVarA = coil3.request.k.V(tVar.getRequest()).a((coil3.transition.e) cVar, tVar);
            if (!(dVarA instanceof coil3.transition.c)) {
                jVar.getClass();
                dVarA.a();
            }
        } else if (cVar != null) {
            cVar.c(tVar.i0());
        }
        jVar.getClass();
        f.d dVarR = request.r();
        if (dVarR != null) {
            dVarR.b(request, tVar);
        }
    }

    private final /* synthetic */ void q(int i10) {
        this.f69683f = i10;
    }

    @Override // coil3.t
    @qd.m
    public coil3.disk.a a() {
        return this.f69678a.m().getValue();
    }

    @Override // coil3.t
    @qd.l
    public f.b b() {
        return this.f69678a.l();
    }

    @Override // coil3.t
    @qd.l
    public t.a c() {
        return new t.a(this.f69678a);
    }

    @Override // coil3.t
    @qd.l
    public coil3.request.d d(@qd.l coil3.request.f fVar) {
        return d0.c(fVar, kotlinx.coroutines.k.b(this.f69679b, null, null, new b(fVar, null), 3, null));
    }

    @Override // coil3.t
    @qd.m
    public Object e(@qd.l coil3.request.f fVar, @qd.l Continuation<? super coil3.request.l> continuation) {
        return d0.d(fVar) ? s0.g(new c(fVar, this, null), continuation) : h(fVar, 1, continuation);
    }

    @Override // coil3.t
    @qd.m
    public coil3.memory.e f() {
        return this.f69678a.p().getValue();
    }

    @Override // coil3.t
    @qd.l
    public h getComponents() {
        return this.f69682e;
    }

    @qd.l
    public final a k() {
        return this.f69678a;
    }

    @Override // coil3.t
    public void shutdown() {
        if (f69677g.getAndSet(this, 1) != 0) {
            return;
        }
        s0.f(this.f69679b, null, 1, null);
        this.f69680c.shutdown();
        coil3.memory.e eVarF = f();
        if (eVarF != null) {
            eVarF.clear();
        }
    }
}