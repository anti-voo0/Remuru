package kotlinx.coroutines.flow;

import java.util.List;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.m2;
import kotlinx.coroutines.o2;
import org.apache.http.HttpStatus;

/* JADX INFO: compiled from: StateFlow.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00020\u00030\u00022\b\u0012\u0004\u0012\u00028\u00000\u00042\b\u0012\u0004\u0012\u00028\u00000\u00052\b\u0012\u0004\u0012\u00028\u00000\u0006B\u000f\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ!\u0010\u000e\u001a\u00020\r2\b\u0010\u000b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00028\u00002\u0006\u0010\u0011\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0012\u0010\u000fJ\u0017\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0018\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00028\u0000H\u0096@¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u001e\u0010\u001e\u001a\u00020\u001d2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00028\u00000\u001bH\u0096@¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0003H\u0014¢\u0006\u0004\b \u0010!J\u001f\u0010%\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030$2\u0006\u0010#\u001a\u00020\"H\u0014¢\u0006\u0004\b%\u0010&J-\u0010-\u001a\b\u0012\u0004\u0012\u00028\u00000,2\u0006\u0010(\u001a\u00020'2\u0006\u0010)\u001a\u00020\"2\u0006\u0010+\u001a\u00020*H\u0016¢\u0006\u0004\b-\u0010.R\u0016\u00100\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010/R$\u0010\u0013\u001a\u00028\u00002\u0006\u0010\u0013\u001a\u00028\u00008V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b1\u00102\"\u0004\b3\u0010\nR\u001a\u00107\u001a\b\u0012\u0004\u0012\u00028\u0000048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b5\u00106R\u0011\u00109\u001a\b\u0012\u0004\u0012\u00020\u0007088\u0002X\u0082\u0004¨\u0006:"}, d2 = {"Lkotlinx/coroutines/flow/y0;", "T", "Lkotlinx/coroutines/flow/internal/a;", "Lkotlinx/coroutines/flow/a1;", "Lkotlinx/coroutines/flow/i0;", "Lkotlinx/coroutines/flow/c;", "Lkotlinx/coroutines/flow/internal/p;", "", "initialState", "<init>", "(Ljava/lang/Object;)V", "expectedState", "newState", "", "t", "(Ljava/lang/Object;Ljava/lang/Object;)Z", "expect", "update", "compareAndSet", "value", "e", "(Ljava/lang/Object;)Z", "", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "d", "()V", "Lkotlinx/coroutines/flow/j;", "collector", "", "collect", "(Lkotlinx/coroutines/flow/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "o", "()Lkotlinx/coroutines/flow/a1;", "", "size", "", "p", "(I)[Lkotlinx/coroutines/flow/a1;", "Lkotlin/coroutines/CoroutineContext;", "context", "capacity", "Lkotlinx/coroutines/channels/j;", "onBufferOverflow", "Lkotlinx/coroutines/flow/i;", "b", "(Lkotlin/coroutines/CoroutineContext;ILkotlinx/coroutines/channels/j;)Lkotlinx/coroutines/flow/i;", "I", "sequence", "getValue", "()Ljava/lang/Object;", "setValue", "", "a", "()Ljava/util/List;", "replayCache", "Lkotlinx/atomicfu/AtomicRef;", "_state", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStateFlow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowImpl\n+ 2 Symbol.kt\nkotlinx/coroutines/internal/Symbol\n+ 3 Synchronized.common.kt\nkotlinx/coroutines/internal/Synchronized_commonKt\n+ 4 Synchronized.kt\nkotlinx/coroutines/internal/SynchronizedKt\n+ 5 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 6 CoroutineScope.kt\nkotlinx/coroutines/CoroutineScopeKt\n*L\n1#1,433:1\n14#2:434\n14#2:442\n27#3:435\n27#3:439\n16#4:436\n16#4:440\n13346#5,2:437\n326#6:441\n*S KotlinDebug\n*F\n+ 1 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowImpl\n*L\n320#1:434\n401#1:442\n329#1:435\n357#1:439\n329#1:436\n357#1:440\n353#1:437,2\n390#1:441\n*E\n"})
final class y0<T> extends kotlinx.coroutines.flow.internal.a<a1> implements i0<T>, c<T>, kotlinx.coroutines.flow.internal.p<T> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f110332f = AtomicReferenceFieldUpdater.newUpdater(y0.class, Object.class, "_state$volatile");
    private volatile /* synthetic */ Object _state$volatile;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f110333e;

    /* JADX INFO: compiled from: StateFlow.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "kotlinx.coroutines.flow.StateFlowImpl", f = "StateFlow.kt", i = {0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2}, l = {389, 401, HttpStatus.SC_NOT_ACCEPTABLE}, m = "collect", n = {"this", "collector", "slot", "this", "collector", "slot", "collectorJob", "newState", "this", "collector", "slot", "collectorJob", "oldState"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4"})
    static final class a extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f110334a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f110335b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f110336c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f110337d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Object f110338e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        /* synthetic */ Object f110339f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ y0<T> f110340g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f110341h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(y0<T> y0Var, Continuation<? super a> continuation) {
            super(continuation);
            this.f110340g = y0Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f110339f = obj;
            this.f110341h |= Integer.MIN_VALUE;
            return this.f110340g.collect(null, this);
        }
    }

    public y0(@qd.l Object obj) {
        this._state$volatile = obj;
    }

    private final /* synthetic */ Object q() {
        return this._state$volatile;
    }

    private final /* synthetic */ void s(Object obj) {
        this._state$volatile = obj;
    }

    private final boolean t(Object obj, Object obj2) {
        int i10;
        a1[] a1VarArrN;
        synchronized (this) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f110332f;
            Object obj3 = atomicReferenceFieldUpdater.get(this);
            if (obj != null && !Intrinsics.g(obj3, obj)) {
                return false;
            }
            if (Intrinsics.g(obj3, obj2)) {
                return true;
            }
            atomicReferenceFieldUpdater.set(this, obj2);
            int i11 = this.f110333e;
            if ((i11 & 1) != 0) {
                this.f110333e = i11 + 2;
                return true;
            }
            int i12 = i11 + 1;
            this.f110333e = i12;
            a1[] a1VarArrN2 = n();
            Unit unit = Unit.f107790a;
            while (true) {
                a1[] a1VarArr = a1VarArrN2;
                if (a1VarArr != null) {
                    for (a1 a1Var : a1VarArr) {
                        if (a1Var != null) {
                            a1Var.g();
                        }
                    }
                }
                synchronized (this) {
                    i10 = this.f110333e;
                    if (i10 == i12) {
                        this.f110333e = i12 + 1;
                        return true;
                    }
                    a1VarArrN = n();
                    Unit unit2 = Unit.f107790a;
                }
                a1VarArrN2 = a1VarArrN;
                i12 = i10;
            }
        }
    }

    @Override // kotlinx.coroutines.flow.m0
    @qd.l
    public List<T> a() {
        return CollectionsKt.l(getValue());
    }

    @Override // kotlinx.coroutines.flow.internal.p
    @qd.l
    public i<T> b(@qd.l CoroutineContext coroutineContext, int i10, @qd.l kotlinx.coroutines.channels.j jVar) {
        return z0.d(this, coroutineContext, i10, jVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x0091, code lost:
    
        if (((kotlinx.coroutines.flow.b1) r11).a(r0) == r1) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00ba, code lost:
    
        if (r11.equals(r12) == false) goto L42;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:36:0x00a9, B:52:0x00dd], limit reached: 56 */
    /* JADX WARN: Path cross not found for [B:40:0x00b6, B:42:0x00bc], limit reached: 56 */
    /* JADX WARN: Path cross not found for [B:42:0x00bc, B:40:0x00b6], limit reached: 56 */
    /* JADX WARN: Path cross not found for [B:42:0x00bc, B:50:0x00d7], limit reached: 56 */
    /* JADX WARN: Path cross not found for [B:52:0x00dd, B:36:0x00a9], limit reached: 56 */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00b1 A[Catch: all -> 0x0041, TryCatch #0 {all -> 0x0041, blocks: (B:14:0x003c, B:36:0x00a9, B:38:0x00b1, B:40:0x00b6, B:50:0x00d7, B:52:0x00dd, B:42:0x00bc, B:46:0x00c3, B:21:0x005e, B:24:0x0071, B:35:0x009a), top: B:57:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00b6 A[Catch: all -> 0x0041, TryCatch #0 {all -> 0x0041, blocks: (B:14:0x003c, B:36:0x00a9, B:38:0x00b1, B:40:0x00b6, B:50:0x00d7, B:52:0x00dd, B:42:0x00bc, B:46:0x00c3, B:21:0x005e, B:24:0x0071, B:35:0x009a), top: B:57:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00dd A[Catch: all -> 0x0041, TRY_LEAVE, TryCatch #0 {all -> 0x0041, blocks: (B:14:0x003c, B:36:0x00a9, B:38:0x00b1, B:40:0x00b6, B:50:0x00d7, B:52:0x00dd, B:42:0x00bc, B:46:0x00c3, B:21:0x005e, B:24:0x0071, B:35:0x009a), top: B:57:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r6v19 */
    /* JADX WARN: Type inference failed for: r6v2, types: [kotlinx.coroutines.flow.internal.c] */
    /* JADX WARN: Type inference failed for: r6v20 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v6, types: [java.lang.Object, kotlinx.coroutines.flow.a1] */
    /* JADX WARN: Type inference failed for: r6v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.lang.Object, kotlinx.coroutines.flow.j] */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:51:0x00db -> B:36:0x00a9). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:53:0x00ed -> B:36:0x00a9). Please report as a decompilation issue!!! */
    @Override // kotlinx.coroutines.flow.m0, kotlinx.coroutines.flow.i
    @qd.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object collect(@qd.l j<? super T> jVar, @qd.l Continuation<?> continuation) throws Throwable {
        a aVar;
        y0<T> y0Var;
        a1 a1Var;
        ?? r72;
        m2 m2Var;
        Object obj;
        ?? r73;
        ?? r62;
        boolean zH;
        Object obj2;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i10 = aVar.f110341h;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f110341h = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(this, continuation);
            }
        }
        Object obj3 = aVar.f110339f;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = aVar.f110341h;
        ?? r63 = 1;
        try {
            if (i11 == 0) {
                ResultKt.n(obj3);
                a1 a1VarG = g();
                try {
                    if (jVar instanceof b1) {
                        aVar.f110334a = this;
                        aVar.f110335b = jVar;
                        aVar.f110336c = a1VarG;
                        aVar.f110341h = 1;
                    }
                    y0Var = this;
                    a1Var = a1VarG;
                } catch (Throwable th) {
                    th = th;
                    y0Var = this;
                    r63 = a1VarG;
                    y0Var.l(r63);
                    throw th;
                }
            } else if (i11 == 1) {
                a1 a1Var2 = (a1) aVar.f110336c;
                jVar = (j) aVar.f110335b;
                y0Var = (y0) aVar.f110334a;
                ResultKt.n(obj3);
                a1Var = a1Var2;
            } else if (i11 == 2) {
                obj = aVar.f110338e;
                m2Var = (m2) aVar.f110337d;
                a1 a1Var3 = (a1) aVar.f110336c;
                j jVar2 = (j) aVar.f110335b;
                y0Var = (y0) aVar.f110334a;
                ResultKt.n(obj3);
                r62 = a1Var3;
                r73 = jVar2;
                zH = r62.h();
                r63 = r62;
                r72 = r73;
                if (!zH) {
                }
                Object obj4 = f110332f.get(y0Var);
                if (m2Var != null) {
                }
                if (obj != null) {
                }
                if (obj4 != kotlinx.coroutines.flow.internal.s.f109950a) {
                }
                aVar.f110334a = y0Var;
                aVar.f110335b = r72;
                aVar.f110336c = r63;
                aVar.f110337d = m2Var;
                aVar.f110338e = obj4;
                aVar.f110341h = 2;
                if (r72.emit(obj2, aVar) != coroutineSingletons) {
                }
            } else {
                if (i11 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                obj = aVar.f110338e;
                m2Var = (m2) aVar.f110337d;
                a1 a1Var4 = (a1) aVar.f110336c;
                j jVar3 = (j) aVar.f110335b;
                y0Var = (y0) aVar.f110334a;
                ResultKt.n(obj3);
                r63 = a1Var4;
                r72 = jVar3;
                Object obj42 = f110332f.get(y0Var);
                if (m2Var != null) {
                    o2.z(m2Var);
                }
                if (obj != null) {
                    r62 = r63;
                    r73 = r72;
                }
                obj2 = obj42 != kotlinx.coroutines.flow.internal.s.f109950a ? null : obj42;
                aVar.f110334a = y0Var;
                aVar.f110335b = r72;
                aVar.f110336c = r63;
                aVar.f110337d = m2Var;
                aVar.f110338e = obj42;
                aVar.f110341h = 2;
                if (r72.emit(obj2, aVar) != coroutineSingletons) {
                    return coroutineSingletons;
                }
                obj = obj42;
                r62 = r63;
                r73 = r72;
                zH = r62.h();
                r63 = r62;
                r72 = r73;
                if (!zH) {
                    aVar.f110334a = y0Var;
                    aVar.f110335b = r73;
                    aVar.f110336c = r62;
                    aVar.f110337d = m2Var;
                    aVar.f110338e = obj;
                    aVar.f110341h = 3;
                    Object objE = r62.e(aVar);
                    r63 = r62;
                    r72 = r73;
                    if (objE != coroutineSingletons) {
                    }
                    return coroutineSingletons;
                }
                Object obj422 = f110332f.get(y0Var);
                if (m2Var != null) {
                }
                if (obj != null) {
                }
                if (obj422 != kotlinx.coroutines.flow.internal.s.f109950a) {
                }
                aVar.f110334a = y0Var;
                aVar.f110335b = r72;
                aVar.f110336c = r63;
                aVar.f110337d = m2Var;
                aVar.f110338e = obj422;
                aVar.f110341h = 2;
                if (r72.emit(obj2, aVar) != coroutineSingletons) {
                }
            }
            r72 = jVar;
            m2Var = (m2) aVar.getContext().e(m2.Z1);
            obj = null;
            r63 = a1Var;
            Object obj4222 = f110332f.get(y0Var);
            if (m2Var != null) {
            }
            if (obj != null) {
            }
            if (obj4222 != kotlinx.coroutines.flow.internal.s.f109950a) {
            }
            aVar.f110334a = y0Var;
            aVar.f110335b = r72;
            aVar.f110336c = r63;
            aVar.f110337d = m2Var;
            aVar.f110338e = obj4222;
            aVar.f110341h = 2;
            if (r72.emit(obj2, aVar) != coroutineSingletons) {
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    @Override // kotlinx.coroutines.flow.i0
    public boolean compareAndSet(T t10, T t11) {
        if (t10 == null) {
            t10 = (T) kotlinx.coroutines.flow.internal.s.f109950a;
        }
        if (t11 == null) {
            t11 = (T) kotlinx.coroutines.flow.internal.s.f109950a;
        }
        return t(t10, t11);
    }

    @Override // kotlinx.coroutines.flow.h0
    public void d() {
        throw new UnsupportedOperationException("MutableStateFlow.resetReplayCache is not supported");
    }

    @Override // kotlinx.coroutines.flow.h0
    public boolean e(T t10) {
        setValue(t10);
        return true;
    }

    @Override // kotlinx.coroutines.flow.h0, kotlinx.coroutines.flow.j
    @qd.m
    public Object emit(T t10, @qd.l Continuation<? super Unit> continuation) {
        setValue(t10);
        return Unit.f107790a;
    }

    @Override // kotlinx.coroutines.flow.i0, kotlinx.coroutines.flow.x0
    public T getValue() {
        kotlinx.coroutines.internal.x0 x0Var = kotlinx.coroutines.flow.internal.s.f109950a;
        T t10 = (T) f110332f.get(this);
        if (t10 == x0Var) {
            return null;
        }
        return t10;
    }

    @Override // kotlinx.coroutines.flow.internal.a
    public kotlinx.coroutines.flow.internal.c i() {
        return new a1();
    }

    @Override // kotlinx.coroutines.flow.internal.a
    public kotlinx.coroutines.flow.internal.c[] j(int i10) {
        return new a1[i10];
    }

    @qd.l
    protected a1 o() {
        return new a1();
    }

    @qd.l
    protected a1[] p(int i10) {
        return new a1[i10];
    }

    @Override // kotlinx.coroutines.flow.i0
    public void setValue(T t10) {
        if (t10 == null) {
            t10 = (T) kotlinx.coroutines.flow.internal.s.f109950a;
        }
        t(null, t10);
    }
}