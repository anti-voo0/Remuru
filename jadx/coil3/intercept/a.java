package coil3.intercept;

import androidx.compose.animation.y2;
import androidx.compose.foundation.gestures.i3;
import androidx.compose.foundation.layout.bc;
import androidx.compose.runtime.d0;
import coil3.decode.k;
import coil3.decode.u;
import coil3.fetch.i;
import coil3.fetch.o;
import coil3.h;
import coil3.intercept.c;
import coil3.j;
import coil3.memory.e;
import coil3.n;
import coil3.request.p;
import coil3.request.r;
import coil3.t;
import coil3.util.f0;
import coil3.util.j0;
import coil3.util.w;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.r0;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: EngineInterceptor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 02\u00020\u0001:\u0002&#B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ0\u0010\u0015\u001a\u00020\u00142\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0082@¢\u0006\u0004\b\u0015\u0010\u0016J8\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0082@¢\u0006\u0004\b\u001a\u0010\u001bJ@\u0010\u001e\u001a\u00020\u00142\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0082@¢\u0006\u0004\b\u001e\u0010\u001fJ\u0018\u0010#\u001a\u00020\"2\u0006\u0010!\u001a\u00020 H\u0096@¢\u0006\u0004\b#\u0010$R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010%R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010\t\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010/\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.¨\u00061"}, d2 = {"Lcoil3/intercept/a;", "Lcoil3/intercept/c;", "Lcoil3/t;", "imageLoader", "Lcoil3/util/f0;", "systemCallbacks", "Lcoil3/request/r;", "requestService", "Lcoil3/util/w;", "logger", "<init>", "(Lcoil3/t;Lcoil3/util/f0;Lcoil3/request/r;Lcoil3/util/w;)V", "Lcoil3/request/f;", "request", "", "mappedData", "Lcoil3/request/p;", "options", "Lcoil3/j;", "eventListener", "Lcoil3/intercept/a$b;", "h", "(Lcoil3/request/f;Ljava/lang/Object;Lcoil3/request/p;Lcoil3/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcoil3/h;", "components", "Lcoil3/fetch/i;", "i", "(Lcoil3/h;Lcoil3/request/f;Ljava/lang/Object;Lcoil3/request/p;Lcoil3/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcoil3/fetch/o;", "fetchResult", "g", "(Lcoil3/fetch/o;Lcoil3/h;Lcoil3/request/f;Ljava/lang/Object;Lcoil3/request/p;Lcoil3/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcoil3/intercept/c$a;", "chain", "Lcoil3/request/l;", "a", "(Lcoil3/intercept/c$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcoil3/t;", "b", "Lcoil3/util/f0;", "c", "Lcoil3/request/r;", "d", "Lcoil3/util/w;", "Lcoil3/memory/f;", "e", "Lcoil3/memory/f;", "memoryCacheService", "f", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nEngineInterceptor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EngineInterceptor.kt\ncoil3/intercept/EngineInterceptor\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,232:1\n1#2:233\n*E\n"})
public final class a implements coil3.intercept.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    private final t f69144a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @l
    private final f0 f69145b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @l
    private final r f69146c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @m
    private final w f69147d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @l
    private final coil3.memory.f f69148e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @l
    public static final String f69143g = "EngineInterceptor";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @l
    public static final C0694a f69142f = new C0694a();

    /* JADX INFO: renamed from: coil3.intercept.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: EngineInterceptor.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcoil3/intercept/a$a;", "", "<init>", "()V", "", "TAG", "Ljava/lang/String;", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class C0694a {
        private C0694a() {
        }

        public C0694a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: compiled from: EngineInterceptor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J:\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0013J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001b\u001a\u00020\u00042\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\u001d\u001a\u0004\b\u001e\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u001f\u001a\u0004\b \u0010\u000fR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0010\u0010!\u001a\u0004\b\"\u0010\u0011R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u0012\u0010#\u001a\u0004\b$\u0010\u0013¨\u0006%"}, d2 = {"Lcoil3/intercept/a$b;", "", "Lcoil3/n;", "image", "", "isSampled", "Lcoil3/decode/h;", "dataSource", "", "diskCacheKey", "<init>", "(Lcoil3/n;ZLcoil3/decode/h;Ljava/lang/String;)V", "a", "()Lcoil3/n;", "b", "()Z", "c", "()Lcoil3/decode/h;", "d", "()Ljava/lang/String;", "e", "(Lcoil3/n;ZLcoil3/decode/h;Ljava/lang/String;)Lcoil3/intercept/a$b;", "toString", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Lcoil3/n;", "i", "Z", "j", "Lcoil3/decode/h;", "g", "Ljava/lang/String;", "h", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @l
        private final n f69149a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f69150b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @l
        private final coil3.decode.h f69151c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @m
        private final String f69152d;

        public b(@l n nVar, boolean z10, @l coil3.decode.h hVar, @m String str) {
            this.f69149a = nVar;
            this.f69150b = z10;
            this.f69151c = hVar;
            this.f69152d = str;
        }

        public static b f(b bVar, n nVar, boolean z10, coil3.decode.h hVar, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                nVar = bVar.f69149a;
            }
            if ((i10 & 2) != 0) {
                z10 = bVar.f69150b;
            }
            if ((i10 & 4) != 0) {
                hVar = bVar.f69151c;
            }
            if ((i10 & 8) != 0) {
                str = bVar.f69152d;
            }
            bVar.getClass();
            return new b(nVar, z10, hVar, str);
        }

        @l
        public final n a() {
            return this.f69149a;
        }

        public final boolean b() {
            return this.f69150b;
        }

        @l
        public final coil3.decode.h c() {
            return this.f69151c;
        }

        @m
        public final String d() {
            return this.f69152d;
        }

        @l
        public final b e(@l n nVar, boolean z10, @l coil3.decode.h hVar, @m String str) {
            return new b(nVar, z10, hVar, str);
        }

        public boolean equals(@m Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return Intrinsics.g(this.f69149a, bVar.f69149a) && this.f69150b == bVar.f69150b && this.f69151c == bVar.f69151c && Intrinsics.g(this.f69152d, bVar.f69152d);
        }

        @l
        public final coil3.decode.h g() {
            return this.f69151c;
        }

        @m
        public final String h() {
            return this.f69152d;
        }

        public int hashCode() {
            int iHashCode = (this.f69151c.hashCode() + y2.a(this.f69150b, this.f69149a.hashCode() * 31, 31)) * 31;
            String str = this.f69152d;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        @l
        public final n i() {
            return this.f69149a;
        }

        public final boolean j() {
            return this.f69150b;
        }

        @l
        public String toString() {
            StringBuilder sb2 = new StringBuilder("ExecuteResult(image=");
            sb2.append(this.f69149a);
            sb2.append(", isSampled=");
            sb2.append(this.f69150b);
            sb2.append(", dataSource=");
            sb2.append(this.f69151c);
            sb2.append(", diskCacheKey=");
            return bc.a(sb2, this.f69152d, ')');
        }
    }

    /* JADX INFO: compiled from: EngineInterceptor.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "coil3.intercept.EngineInterceptor", f = "EngineInterceptor.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0}, l = {org.objectweb.asm.w.f117766z3}, m = "decode", n = {"this", "fetchResult", "components", "request", "mappedData", "options", "eventListener", "decoder", "searchIndex"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "I$0"})
    static final class c extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f69153a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f69154b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f69155c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f69156d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Object f69157e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        Object f69158f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        Object f69159g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        Object f69160h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        int f69161i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        /* synthetic */ Object f69162j;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        int f69164l;

        c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @m
        public final Object invokeSuspend(@l Object obj) {
            this.f69162j = obj;
            this.f69164l |= Integer.MIN_VALUE;
            return a.this.g(null, null, null, null, null, null, this);
        }
    }

    /* JADX INFO: compiled from: EngineInterceptor.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "coil3.intercept.EngineInterceptor", f = "EngineInterceptor.kt", i = {0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1}, l = {116, 120, 138}, m = "execute", n = {"this", "request", "mappedData", "eventListener", "options", "components", "fetchResult", "this", "request", "eventListener", "options", "fetchResult"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$0", "L$1", "L$2", "L$3", "L$4"})
    static final class d extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f69165a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f69166b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f69167c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f69168d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Object f69169e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        Object f69170f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        Object f69171g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        Object f69172h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        /* synthetic */ Object f69173i;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        int f69175k;

        d(Continuation<? super d> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @m
        public final Object invokeSuspend(@l Object obj) {
            this.f69173i = obj;
            this.f69175k |= Integer.MIN_VALUE;
            return a.this.h(null, null, null, null, this);
        }
    }

    /* JADX INFO: compiled from: EngineInterceptor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "Lcoil3/intercept/a$b;", "<anonymous>", "(Lkotlinx/coroutines/r0;)Lcoil3/intercept/a$b;"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "coil3.intercept.EngineInterceptor$execute$executeResult$1", f = "EngineInterceptor.kt", i = {}, l = {org.objectweb.asm.w.f117675h2}, m = "invokeSuspend", n = {}, s = {})
    static final class e extends SuspendLambda implements Function2<r0, Continuation<? super b>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f69176a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Ref.ObjectRef<i> f69178c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Ref.ObjectRef<coil3.h> f69179d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ coil3.request.f f69180e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ Object f69181f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ Ref.ObjectRef<p> f69182g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ j f69183h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(Ref.ObjectRef<i> objectRef, Ref.ObjectRef<coil3.h> objectRef2, coil3.request.f fVar, Object obj, Ref.ObjectRef<p> objectRef3, j jVar, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f69178c = objectRef;
            this.f69179d = objectRef2;
            this.f69180e = fVar;
            this.f69181f = obj;
            this.f69182g = objectRef3;
            this.f69183h = jVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return a.this.new e(this.f69178c, this.f69179d, this.f69180e, this.f69181f, this.f69182g, this.f69183h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f69176a;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
                return obj;
            }
            ResultKt.n(obj);
            a aVar = a.this;
            o oVar = (o) this.f69178c.f108336a;
            coil3.h hVar = this.f69179d.f108336a;
            coil3.request.f fVar = this.f69180e;
            Object obj2 = this.f69181f;
            p pVar = this.f69182g.f108336a;
            j jVar = this.f69183h;
            this.f69176a = 1;
            Object objG = aVar.g(oVar, hVar, fVar, obj2, pVar, jVar, this);
            return objG == coroutineSingletons ? coroutineSingletons : objG;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(r0 r0Var, Continuation<? super b> continuation) {
            return ((e) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: EngineInterceptor.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "coil3.intercept.EngineInterceptor", f = "EngineInterceptor.kt", i = {0, 0, 0, 0, 0, 0, 0, 0}, l = {org.objectweb.asm.w.R2}, m = "fetch", n = {"this", "components", "request", "mappedData", "options", "eventListener", "fetcher", "searchIndex"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "I$0"})
    static final class f extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f69184a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f69185b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f69186c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f69187d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Object f69188e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        Object f69189f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        Object f69190g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f69191h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        /* synthetic */ Object f69192i;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        int f69194k;

        f(Continuation<? super f> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @m
        public final Object invokeSuspend(@l Object obj) {
            this.f69192i = obj;
            this.f69194k |= Integer.MIN_VALUE;
            return a.this.i(null, null, null, null, null, this);
        }
    }

    /* JADX INFO: compiled from: EngineInterceptor.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "coil3.intercept.EngineInterceptor", f = "EngineInterceptor.kt", i = {0}, l = {65}, m = "intercept", n = {"chain"}, s = {"L$0"})
    static final class g extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f69195a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f69196b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f69198d;

        g(Continuation<? super g> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @m
        public final Object invokeSuspend(@l Object obj) {
            this.f69196b = obj;
            this.f69198d |= Integer.MIN_VALUE;
            return a.this.a(null, this);
        }
    }

    /* JADX INFO: compiled from: EngineInterceptor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "Lcoil3/request/t;", "<anonymous>", "(Lkotlinx/coroutines/r0;)Lcoil3/request/t;"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "coil3.intercept.EngineInterceptor$intercept$2", f = "EngineInterceptor.kt", i = {}, l = {67}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nEngineInterceptor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EngineInterceptor.kt\ncoil3/intercept/EngineInterceptor$intercept$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,232:1\n1#2:233\n*E\n"})
    static final class h extends SuspendLambda implements Function2<r0, Continuation<? super coil3.request.t>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f69199a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ coil3.request.f f69201c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Object f69202d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ p f69203e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ j f69204f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ e.b f69205g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ c.a f69206h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(coil3.request.f fVar, Object obj, p pVar, j jVar, e.b bVar, c.a aVar, Continuation<? super h> continuation) {
            super(2, continuation);
            this.f69201c = fVar;
            this.f69202d = obj;
            this.f69203e = pVar;
            this.f69204f = jVar;
            this.f69205g = bVar;
            this.f69206h = aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return a.this.new h(this.f69201c, this.f69202d, this.f69203e, this.f69204f, this.f69205g, this.f69206h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objH;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f69199a;
            if (i10 == 0) {
                ResultKt.n(obj);
                a aVar = a.this;
                coil3.request.f fVar = this.f69201c;
                Object obj2 = this.f69202d;
                p pVar = this.f69203e;
                j jVar = this.f69204f;
                this.f69199a = 1;
                objH = aVar.h(fVar, obj2, pVar, jVar, this);
                if (objH == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
                objH = obj;
            }
            b bVar = (b) objH;
            a.this.f69145b.a();
            boolean zH = a.this.f69148e.h(this.f69205g, this.f69201c, bVar);
            n nVarI = bVar.i();
            coil3.request.f fVar2 = this.f69201c;
            coil3.decode.h hVarG = bVar.g();
            e.b bVar2 = this.f69205g;
            if (!zH) {
                bVar2 = null;
            }
            return new coil3.request.t(nVarI, fVar2, hVarG, bVar2, bVar.h(), bVar.j(), j0.p(this.f69206h));
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(r0 r0Var, Continuation<? super coil3.request.t> continuation) {
            return ((h) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    public a(@l t tVar, @l f0 f0Var, @l r rVar, @m w wVar) {
        this.f69144a = tVar;
        this.f69145b = f0Var;
        this.f69146c = rVar;
        this.f69147d = wVar;
        this.f69148e = new coil3.memory.f(tVar, rVar, wVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0095 -> B:21:0x0099). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(o oVar, coil3.h hVar, coil3.request.f fVar, Object obj, p pVar, j jVar, Continuation<? super b> continuation) {
        c cVar;
        int i10;
        a aVar;
        Pair pairN;
        if (continuation instanceof c) {
            cVar = (c) continuation;
            int i11 = cVar.f69164l;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                cVar.f69164l = i11 - Integer.MIN_VALUE;
            } else {
                cVar = new c(continuation);
            }
        }
        Object obj2 = cVar.f69162j;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i12 = cVar.f69164l;
        if (i12 == 0) {
            ResultKt.n(obj2);
            i10 = 0;
            aVar = this;
            pairN = hVar.n(oVar, pVar, aVar.f69144a, i10);
            if (pairN != null) {
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i13 = cVar.f69161i;
            j jVar2 = (j) cVar.f69159g;
            p pVar2 = (p) cVar.f69158f;
            obj = cVar.f69157e;
            coil3.request.f fVar2 = (coil3.request.f) cVar.f69156d;
            coil3.h hVar2 = (coil3.h) cVar.f69155c;
            o oVar2 = (o) cVar.f69154b;
            aVar = (a) cVar.f69153a;
            ResultKt.n(obj2);
            c cVar2 = cVar;
            int i14 = i13;
            oVar = oVar2;
            c cVar3 = cVar2;
            jVar = jVar2;
            hVar = hVar2;
            pVar = pVar2;
            fVar = fVar2;
            coil3.decode.i iVar = (coil3.decode.i) obj2;
            jVar.getClass();
            if (iVar == null) {
                n nVarA = iVar.a();
                boolean zB = iVar.b();
                coil3.decode.h hVarA = oVar.a();
                u uVarC = oVar.c();
                coil3.decode.t tVar = uVarC instanceof coil3.decode.t ? (coil3.decode.t) uVarC : null;
                return new b(nVarA, zB, hVarA, tVar != null ? tVar.b() : null);
            }
            i10 = i14;
            cVar = cVar3;
            pairN = hVar.n(oVar, pVar, aVar.f69144a, i10);
            if (pairN != null) {
                throw new IllegalStateException(d0.a("Unable to create a decoder that supports: ", obj).toString());
            }
            k kVar = (k) pairN.e();
            int iIntValue = ((Number) pairN.f()).intValue() + 1;
            jVar.getClass();
            cVar.f69153a = aVar;
            cVar.f69154b = oVar;
            cVar.f69155c = hVar;
            cVar.f69156d = fVar;
            cVar.f69157e = obj;
            cVar.f69158f = pVar;
            cVar.f69159g = jVar;
            cVar.f69160h = kVar;
            cVar.f69161i = iIntValue;
            cVar.f69164l = 1;
            Object objA = kVar.a(cVar);
            if (objA == coroutineSingletons) {
                return coroutineSingletons;
            }
            c cVar4 = cVar;
            i14 = iIntValue;
            obj2 = objA;
            cVar3 = cVar4;
            coil3.decode.i iVar2 = (coil3.decode.i) obj2;
            jVar.getClass();
            if (iVar2 == null) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01c4 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01c5 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /* JADX WARN: Type inference failed for: r2v11, types: [T, coil3.request.p] */
    /* JADX WARN: Type inference failed for: r2v17, types: [T, coil3.h] */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v27 */
    /* JADX WARN: Type inference failed for: r2v3, types: [int] */
    /* JADX WARN: Type inference failed for: r2v8, types: [T, coil3.h] */
    /* JADX WARN: Type inference failed for: r2v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(coil3.request.f fVar, Object obj, p pVar, j jVar, Continuation<? super b> continuation) throws Throwable {
        d dVar;
        o oVar;
        u uVarC;
        a aVar;
        coil3.request.f fVar2;
        Object obj2;
        j jVar2;
        Ref.ObjectRef objectRef;
        T t10;
        Ref.ObjectRef objectRef2;
        Ref.ObjectRef objectRef3;
        Ref.ObjectRef objectRef4;
        Ref.ObjectRef objectRef5;
        coil3.request.f fVar3;
        j jVar3;
        Ref.ObjectRef objectRef6;
        b bVar;
        Ref.ObjectRef objectRef7;
        a aVar2;
        o oVar2;
        u uVarC2;
        Object obj3;
        if (continuation instanceof d) {
            dVar = (d) continuation;
            int i10 = dVar.f69175k;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                dVar.f69175k = i10 - Integer.MIN_VALUE;
            } else {
                dVar = new d(continuation);
            }
        }
        d dVar2 = dVar;
        Object obj4 = dVar2.f69173i;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        Ref.ObjectRef objectRef8 = dVar2.f69175k;
        try {
            if (objectRef8 == 0) {
                Ref.ObjectRef objectRefA = i3.a(obj4);
                objectRefA.f108336a = pVar;
                Ref.ObjectRef objectRef9 = new Ref.ObjectRef();
                objectRef9.f108336a = this.f69144a.getComponents();
                Ref.ObjectRef objectRef10 = new Ref.ObjectRef();
                try {
                    objectRefA.f108336a = this.f69146c.a((p) objectRefA.f108336a);
                    if (fVar.o() != null || fVar.f() != null) {
                        coil3.h hVar = (coil3.h) objectRef9.f108336a;
                        hVar.getClass();
                        h.a aVar3 = new h.a(hVar);
                        j0.e(aVar3, fVar.o());
                        j0.d(aVar3, fVar.f());
                        objectRef9.f108336a = aVar3.s();
                    }
                    coil3.h hVar2 = (coil3.h) objectRef9.f108336a;
                    p pVar2 = (p) objectRefA.f108336a;
                    dVar2.f69165a = this;
                    dVar2.f69166b = fVar;
                    dVar2.f69167c = obj;
                    dVar2.f69168d = jVar;
                    dVar2.f69169e = objectRefA;
                    dVar2.f69170f = objectRef9;
                    dVar2.f69171g = objectRef10;
                    dVar2.f69172h = objectRef10;
                    dVar2.f69175k = 1;
                    Object objI = i(hVar2, fVar, obj, pVar2, jVar, dVar2);
                    if (objI != coroutineSingletons) {
                        aVar = this;
                        fVar2 = fVar;
                        obj2 = obj;
                        jVar2 = jVar;
                        objectRef = objectRefA;
                        t10 = objI;
                        objectRef2 = objectRef9;
                        objectRef3 = objectRef10;
                        objectRef4 = objectRef3;
                    }
                } catch (Throwable th) {
                    th = th;
                    objectRef8 = objectRef10;
                    T t11 = objectRef8.f108336a;
                    if (t11 instanceof o) {
                    }
                    if (oVar != null) {
                    }
                    throw th;
                }
            }
            if (objectRef8 != 1) {
                if (objectRef8 != 2) {
                    if (objectRef8 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.n(obj4);
                    return obj4;
                }
                objectRef5 = (Ref.ObjectRef) dVar2.f69169e;
                objectRef7 = (Ref.ObjectRef) dVar2.f69168d;
                jVar3 = (j) dVar2.f69167c;
                fVar3 = (coil3.request.f) dVar2.f69166b;
                aVar2 = (a) dVar2.f69165a;
                ResultKt.n(obj4);
                obj3 = obj4;
                Ref.ObjectRef objectRef11 = objectRef7;
                bVar = (b) obj3;
                objectRef6 = objectRef11;
                aVar = aVar2;
                j jVar4 = jVar3;
                coil3.request.f fVar4 = fVar3;
                T t12 = objectRef5.f108336a;
                oVar2 = t12 instanceof o ? (o) t12 : null;
                if (oVar2 != null && (uVarC2 = oVar2.c()) != null) {
                    j0.i(uVarC2);
                }
                p pVar3 = (p) objectRef6.f108336a;
                w wVar = aVar.f69147d;
                dVar2.f69165a = null;
                dVar2.f69166b = null;
                dVar2.f69167c = null;
                dVar2.f69168d = null;
                dVar2.f69169e = null;
                dVar2.f69170f = null;
                dVar2.f69171g = null;
                dVar2.f69172h = null;
                dVar2.f69175k = 3;
                Object objC = coil3.intercept.b.c(bVar, fVar4, pVar3, jVar4, wVar, dVar2);
                return objC == coroutineSingletons ? coroutineSingletons : objC;
            }
            objectRef3 = (Ref.ObjectRef) dVar2.f69172h;
            objectRef4 = (Ref.ObjectRef) dVar2.f69171g;
            Ref.ObjectRef objectRef12 = (Ref.ObjectRef) dVar2.f69170f;
            Ref.ObjectRef objectRef13 = (Ref.ObjectRef) dVar2.f69169e;
            j jVar5 = (j) dVar2.f69168d;
            Object obj5 = dVar2.f69167c;
            coil3.request.f fVar5 = (coil3.request.f) dVar2.f69166b;
            a aVar4 = (a) dVar2.f69165a;
            try {
                ResultKt.n(obj4);
                objectRef2 = objectRef12;
                objectRef = objectRef13;
                jVar2 = jVar5;
                obj2 = obj5;
                fVar2 = fVar5;
                aVar = aVar4;
                t10 = obj4;
            } catch (Throwable th2) {
                th = th2;
                objectRef8 = objectRef4;
                T t112 = objectRef8.f108336a;
                if (t112 instanceof o) {
                }
                if (oVar != null) {
                    j0.i(uVarC);
                }
                throw th;
            }
            objectRef3.f108336a = t10;
            T t13 = objectRef4.f108336a;
            i iVar = (i) t13;
            if (iVar instanceof o) {
                CoroutineContext coroutineContextE = fVar2.e();
                Ref.ObjectRef objectRef14 = objectRef4;
                try {
                    e eVar = aVar.new e(objectRef14, objectRef2, fVar2, obj2, objectRef, jVar2, null);
                    objectRef5 = objectRef14;
                    fVar3 = fVar2;
                    objectRef7 = objectRef;
                    jVar3 = jVar2;
                    dVar2.f69165a = aVar;
                    dVar2.f69166b = fVar3;
                    dVar2.f69167c = jVar3;
                    dVar2.f69168d = objectRef7;
                    dVar2.f69169e = objectRef5;
                    dVar2.f69170f = null;
                    dVar2.f69171g = null;
                    dVar2.f69172h = null;
                    dVar2.f69175k = 2;
                    Object objH = kotlinx.coroutines.i.h(coroutineContextE, eVar, dVar2);
                    if (objH != coroutineSingletons) {
                        aVar2 = aVar;
                        obj3 = objH;
                        Ref.ObjectRef objectRef112 = objectRef7;
                        bVar = (b) obj3;
                        objectRef6 = objectRef112;
                        aVar = aVar2;
                        j jVar42 = jVar3;
                        coil3.request.f fVar42 = fVar3;
                        T t122 = objectRef5.f108336a;
                        if (t122 instanceof o) {
                        }
                        if (oVar2 != null) {
                            j0.i(uVarC2);
                        }
                        p pVar32 = (p) objectRef6.f108336a;
                        w wVar2 = aVar.f69147d;
                        dVar2.f69165a = null;
                        dVar2.f69166b = null;
                        dVar2.f69167c = null;
                        dVar2.f69168d = null;
                        dVar2.f69169e = null;
                        dVar2.f69170f = null;
                        dVar2.f69171g = null;
                        dVar2.f69172h = null;
                        dVar2.f69175k = 3;
                        Object objC2 = coil3.intercept.b.c(bVar, fVar42, pVar32, jVar42, wVar2, dVar2);
                        if (objC2 == coroutineSingletons) {
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    objectRef8 = objectRef14;
                    T t1122 = objectRef8.f108336a;
                    oVar = t1122 instanceof o ? (o) t1122 : null;
                    if (oVar != null && (uVarC = oVar.c()) != null) {
                        j0.i(uVarC);
                    }
                    throw th;
                }
            } else {
                objectRef5 = objectRef4;
                fVar3 = fVar2;
                Ref.ObjectRef objectRef15 = objectRef;
                jVar3 = jVar2;
                if (!(iVar instanceof coil3.fetch.l)) {
                    throw new NoWhenBranchMatchedException();
                }
                b bVar2 = new b(((coil3.fetch.l) t13).b(), ((coil3.fetch.l) objectRef5.f108336a).c(), ((coil3.fetch.l) objectRef5.f108336a).a(), null);
                objectRef6 = objectRef15;
                bVar = bVar2;
                j jVar422 = jVar3;
                coil3.request.f fVar422 = fVar3;
                T t1222 = objectRef5.f108336a;
                if (t1222 instanceof o) {
                }
                if (oVar2 != null) {
                }
                p pVar322 = (p) objectRef6.f108336a;
                w wVar22 = aVar.f69147d;
                dVar2.f69165a = null;
                dVar2.f69166b = null;
                dVar2.f69167c = null;
                dVar2.f69168d = null;
                dVar2.f69169e = null;
                dVar2.f69170f = null;
                dVar2.f69171g = null;
                dVar2.f69172h = null;
                dVar2.f69175k = 3;
                Object objC22 = coil3.intercept.b.c(bVar, fVar422, pVar322, jVar422, wVar22, dVar2);
                if (objC22 == coroutineSingletons) {
                }
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x009a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x008f -> B:21:0x0093). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(coil3.h hVar, coil3.request.f fVar, Object obj, p pVar, j jVar, Continuation<? super i> continuation) {
        f fVar2;
        int i10;
        a aVar;
        Pair pairQ;
        u uVarC;
        if (continuation instanceof f) {
            fVar2 = (f) continuation;
            int i11 = fVar2.f69194k;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                fVar2.f69194k = i11 - Integer.MIN_VALUE;
            } else {
                fVar2 = new f(continuation);
            }
        }
        Object obj2 = fVar2.f69192i;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i12 = fVar2.f69194k;
        if (i12 == 0) {
            ResultKt.n(obj2);
            i10 = 0;
            aVar = this;
            pairQ = hVar.q(obj, pVar, aVar.f69144a, i10);
            if (pairQ != null) {
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i13 = fVar2.f69191h;
            j jVar2 = (j) fVar2.f69189f;
            p pVar2 = (p) fVar2.f69188e;
            Object obj3 = fVar2.f69187d;
            coil3.request.f fVar3 = (coil3.request.f) fVar2.f69186c;
            coil3.h hVar2 = (coil3.h) fVar2.f69185b;
            aVar = (a) fVar2.f69184a;
            ResultKt.n(obj2);
            f fVar4 = fVar2;
            int i14 = i13;
            hVar = hVar2;
            f fVar5 = fVar4;
            jVar = jVar2;
            fVar = fVar3;
            pVar = pVar2;
            obj = obj3;
            i iVar = (i) obj2;
            try {
                jVar.getClass();
                if (iVar == null) {
                    return iVar;
                }
                i10 = i14;
                fVar2 = fVar5;
                pairQ = hVar.q(obj, pVar, aVar.f69144a, i10);
                if (pairQ != null) {
                    throw new IllegalStateException(d0.a("Unable to create a fetcher that supports: ", obj).toString());
                }
                coil3.fetch.j jVar3 = (coil3.fetch.j) pairQ.e();
                int iIntValue = ((Number) pairQ.f()).intValue() + 1;
                jVar.getClass();
                fVar2.f69184a = aVar;
                fVar2.f69185b = hVar;
                fVar2.f69186c = fVar;
                fVar2.f69187d = obj;
                fVar2.f69188e = pVar;
                fVar2.f69189f = jVar;
                fVar2.f69190g = jVar3;
                fVar2.f69191h = iIntValue;
                fVar2.f69194k = 1;
                Object objA = jVar3.a(fVar2);
                if (objA == coroutineSingletons) {
                    return coroutineSingletons;
                }
                f fVar6 = fVar2;
                i14 = iIntValue;
                obj2 = objA;
                fVar5 = fVar6;
                i iVar2 = (i) obj2;
                jVar.getClass();
                if (iVar2 == null) {
                }
            } catch (Throwable th) {
                o oVar = iVar2 instanceof o ? (o) iVar2 : null;
                if (oVar != null && (uVarC = oVar.c()) != null) {
                    j0.i(uVarC);
                }
                throw th;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // coil3.intercept.c
    @m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object a(@l c.a aVar, @l Continuation<? super coil3.request.l> continuation) throws Throwable {
        g gVar;
        Throwable th;
        if (continuation instanceof g) {
            gVar = (g) continuation;
            int i10 = gVar.f69198d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                gVar.f69198d = i10 - Integer.MIN_VALUE;
            } else {
                gVar = new g(continuation);
            }
        }
        Object obj = gVar.f69196b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = gVar.f69198d;
        try {
        } catch (Throwable th2) {
            th = th2;
        }
        if (i11 != 0) {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(obj);
            return obj;
        }
        ResultKt.n(obj);
        try {
            coil3.request.f request = aVar.getRequest();
            Object objD = request.d();
            coil3.size.i iVarM = aVar.m();
            coil3.size.k kVarM = j0.m(aVar);
            j jVarL = j0.l(aVar);
            p pVarB = this.f69146c.b(request, kVarM, iVarM);
            coil3.size.f fVarK = pVarB.k();
            jVarL.getClass();
            Object objK = this.f69144a.getComponents().k(objD, pVarB);
            e.b bVarF = this.f69148e.f(request, objK, pVarB, jVarL);
            e.c cVarA = bVarF != null ? this.f69148e.a(request, bVarF, iVarM, fVarK) : null;
            if (cVarA != null) {
                return this.f69148e.g(aVar, request, bVarF, cVarA);
            }
            CoroutineContext coroutineContextN = request.n();
            try {
                h hVar = new h(request, objK, pVarB, jVarL, bVarF, aVar, null);
                gVar.f69195a = aVar;
                gVar.f69198d = 1;
                Object objH = kotlinx.coroutines.i.h(coroutineContextN, hVar, gVar);
                return objH == coroutineSingletons ? coroutineSingletons : objH;
            } catch (Throwable th3) {
                th = th3;
                aVar = aVar;
            }
        } catch (Throwable th4) {
            th = th4;
            th = th;
        }
        if (th instanceof CancellationException) {
            throw th;
        }
        return j0.c(aVar.getRequest(), th);
    }
}