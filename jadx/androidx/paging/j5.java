package androidx.paging;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: FlowExt.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0007\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u00020\u0003Bd\u0012[\u0010\r\u001aW\b\u0001\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00118\u0001¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\b\u0012\u0013\u0012\u00110\t¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0004¢\u0006\u0004\b\u000e\u0010\u000fJ\"\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\u0003H\u0086@¢\u0006\u0004\b\u0013\u0010\u0014Ri\u0010\r\u001aW\b\u0001\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00118\u0001¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\b\u0012\u0013\u0012\u00110\t¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0015R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\f0\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001d\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR \u0010!\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u00160\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u001c\u0010$\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006%"}, d2 = {"Landroidx/paging/j5;", "T1", "T2", "", "Lkotlin/Function4;", "Lkotlin/ParameterName;", "name", "t1", "t2", "Landroidx/paging/s;", "updateFrom", "Lkotlin/coroutines/Continuation;", "", "send", "<init>", "(Lkotlin/jvm/functions/Function4;)V", "", "index", "value", "a", "(ILjava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/jvm/functions/Function4;", "Lkotlinx/coroutines/x;", "b", "Lkotlinx/coroutines/x;", "initialDispatched", "Lkotlinx/coroutines/sync/a;", "c", "Lkotlinx/coroutines/sync/a;", "lock", "", "d", "[Lkotlinx/coroutines/x;", "valueReceived", "e", "[Ljava/lang/Object;", "values", "paging-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFlowExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FlowExt.kt\nandroidx/paging/UnbatchedFlowCombiner\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,208:1\n116#2,8:209\n125#2,2:221\n12637#3,2:217\n19652#3,2:219\n*S KotlinDebug\n*F\n+ 1 FlowExt.kt\nandroidx/paging/UnbatchedFlowCombiner\n*L\n179#1:209,8\n179#1:221,2\n180#1:217,2\n183#1:219,2\n*E\n"})
public final class j5<T1, T2> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final Function4<T1, T2, s, Continuation<? super Unit>, Object> f60216a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final kotlinx.coroutines.x<Unit> f60217b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final kotlinx.coroutines.sync.a f60218c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final kotlinx.coroutines.x<Unit>[] f60219d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final Object[] f60220e;

    /* JADX INFO: compiled from: FlowExt.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.paging.UnbatchedFlowCombiner", f = "FlowExt.kt", i = {0, 0, 1, 1, 1, 2}, l = {org.objectweb.asm.w.f117681i3, 214, org.objectweb.asm.w.f117766z3}, m = "onNext", n = {"value", "index", "value", "$this$withLock_u24default$iv", "index", "$this$withLock_u24default$iv"}, s = {"L$0", "I$0", "L$0", "L$1", "I$0", "L$0"}, v = 1)
    static final class a extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f60221a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f60222b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f60223c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        /* synthetic */ Object f60224d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ j5<T1, T2> f60225e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f60226f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(j5<T1, T2> j5Var, Continuation<? super a> continuation) {
            super(continuation);
            this.f60225e = j5Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f60224d = obj;
            this.f60226f |= Integer.MIN_VALUE;
            return this.f60225e.a(0, null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public j5(@qd.l Function4<? super T1, ? super T2, ? super s, ? super Continuation<? super Unit>, ? extends Object> send) {
        Intrinsics.p(send, "send");
        this.f60216a = send;
        this.f60217b = kotlinx.coroutines.z.c(null, 1, null);
        this.f60218c = kotlinx.coroutines.sync.g.b(false, 1, null);
        kotlinx.coroutines.x<Unit>[] xVarArr = new kotlinx.coroutines.x[2];
        for (int i10 = 0; i10 < 2; i10++) {
            xVarArr[i10] = kotlinx.coroutines.z.c(null, 1, null);
        }
        this.f60219d = xVarArr;
        Object[] objArr = new Object[2];
        for (int i11 = 0; i11 < 2; i11++) {
            objArr[i11] = n0.f60410a;
        }
        this.f60220e = objArr;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0092 A[Catch: all -> 0x009f, TryCatch #1 {all -> 0x009f, blocks: (B:32:0x008b, B:34:0x0092, B:41:0x00a5, B:43:0x00ad, B:46:0x00b7, B:48:0x00bc, B:52:0x00c6, B:50:0x00c1, B:51:0x00c4, B:37:0x009c), top: B:64:0x008b }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00ad A[Catch: all -> 0x009f, TryCatch #1 {all -> 0x009f, blocks: (B:32:0x008b, B:34:0x0092, B:41:0x00a5, B:43:0x00ad, B:46:0x00b7, B:48:0x00bc, B:52:0x00c6, B:50:0x00c1, B:51:0x00c4, B:37:0x009c), top: B:64:0x008b }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00bc A[Catch: all -> 0x009f, TryCatch #1 {all -> 0x009f, blocks: (B:32:0x008b, B:34:0x0092, B:41:0x00a5, B:43:0x00ad, B:46:0x00b7, B:48:0x00bc, B:52:0x00c6, B:50:0x00c1, B:51:0x00c4, B:37:0x009c), top: B:64:0x008b }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00a4 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @qd.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(int i10, @qd.m Object obj, @qd.l Continuation<? super Unit> continuation) throws Throwable {
        a aVar;
        Object obj2;
        kotlinx.coroutines.sync.a aVar2;
        Throwable th;
        kotlinx.coroutines.sync.a aVar3;
        int length;
        int i11;
        boolean z10;
        s sVar;
        Function4<T1, T2, s, Continuation<? super Unit>, Object> function4;
        Object obj3;
        Object obj4;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i12 = aVar.f60226f;
            if ((i12 & Integer.MIN_VALUE) != 0) {
                aVar.f60226f = i12 - Integer.MIN_VALUE;
            } else {
                aVar = new a(this, continuation);
            }
        }
        Object obj5 = aVar.f60224d;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i13 = aVar.f60226f;
        if (i13 == 0) {
            ResultKt.n(obj5);
            if (this.f60219d[i10].o()) {
                kotlinx.coroutines.x<Unit> xVar = this.f60217b;
                aVar.f60222b = obj;
                aVar.f60221a = i10;
                aVar.f60226f = 1;
                if (xVar.f(aVar) != coroutineSingletons) {
                }
                return coroutineSingletons;
            }
            this.f60219d[i10].h(Unit.f107790a);
        } else {
            if (i13 != 1) {
                if (i13 != 2) {
                    if (i13 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    aVar3 = (kotlinx.coroutines.sync.a) aVar.f60222b;
                    try {
                        ResultKt.n(obj5);
                        this.f60217b.h(Unit.f107790a);
                        Unit unit = Unit.f107790a;
                        aVar3.i(null);
                        return unit;
                    } catch (Throwable th2) {
                        th = th2;
                        aVar3.i(null);
                        throw th;
                    }
                }
                i10 = aVar.f60221a;
                aVar2 = (kotlinx.coroutines.sync.a) aVar.f60223c;
                obj2 = aVar.f60222b;
                ResultKt.n(obj5);
                try {
                    Object[] objArr = this.f60220e;
                    length = objArr.length;
                    i11 = 0;
                    while (true) {
                        if (i11 < length) {
                            z10 = false;
                            break;
                        }
                        if (objArr[i11] == n0.f60410a) {
                            z10 = true;
                            break;
                        }
                        i11++;
                    }
                    Object[] objArr2 = this.f60220e;
                    objArr2[i10] = obj2;
                    for (Object obj6 : objArr2) {
                        if (obj6 == n0.f60410a) {
                            aVar3 = aVar2;
                            break;
                        }
                    }
                    sVar = !z10 ? s.INITIAL : i10 == 0 ? s.RECEIVER : s.OTHER;
                    function4 = this.f60216a;
                    Object[] objArr3 = this.f60220e;
                    obj3 = objArr3[0];
                    obj4 = objArr3[1];
                    aVar.f60222b = aVar2;
                    aVar.f60223c = null;
                    aVar.f60226f = 3;
                    if (function4.H((T1) obj3, (T2) obj4, sVar, aVar) != coroutineSingletons) {
                        aVar3 = aVar2;
                        this.f60217b.h(Unit.f107790a);
                        Unit unit2 = Unit.f107790a;
                        aVar3.i(null);
                        return unit2;
                    }
                    return coroutineSingletons;
                } catch (Throwable th3) {
                    kotlinx.coroutines.sync.a aVar4 = aVar2;
                    th = th3;
                    aVar3 = aVar4;
                    aVar3.i(null);
                    throw th;
                }
            }
            i10 = aVar.f60221a;
            obj = aVar.f60222b;
            ResultKt.n(obj5);
        }
        kotlinx.coroutines.sync.a aVar5 = this.f60218c;
        aVar.f60222b = obj;
        aVar.f60223c = aVar5;
        aVar.f60221a = i10;
        aVar.f60226f = 2;
        if (aVar5.h(null, aVar) != coroutineSingletons) {
            obj2 = obj;
            aVar2 = aVar5;
            Object[] objArr4 = this.f60220e;
            length = objArr4.length;
            i11 = 0;
            while (true) {
                if (i11 < length) {
                }
                i11++;
            }
            Object[] objArr22 = this.f60220e;
            objArr22[i10] = obj2;
            while (i < r2) {
            }
            if (!z10) {
            }
            function4 = this.f60216a;
            Object[] objArr32 = this.f60220e;
            obj3 = objArr32[0];
            obj4 = objArr32[1];
            aVar.f60222b = aVar2;
            aVar.f60223c = null;
            aVar.f60226f = 3;
            if (function4.H((T1) obj3, (T2) obj4, sVar, aVar) != coroutineSingletons) {
            }
        }
        return coroutineSingletons;
    }
}