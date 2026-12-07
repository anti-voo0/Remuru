package androidx.room;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.RemoteException;
import androidx.room.j0;
import androidx.room.k0;
import androidx.room.s0;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.SetsKt;
import kotlin.collections.builders.SetBuilder;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: MultiInstanceInvalidationClient.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000}\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u00017\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\n¢\u0006\u0004\b\u0011\u0010\fJ)\u0010\u0016\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00150\u00142\u000e\u0010\u0013\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0012¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001c\u0010#\u001a\n  *\u0004\u0018\u00010\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010'\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010+\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010/\u001a\u00020,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0018\u00103\u001a\u0004\u0018\u0001008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R \u00106\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0015048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u00105R\u0014\u00109\u001a\u0002078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u00108R\u0014\u0010<\u001a\u00020:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010;R\u0014\u0010?\u001a\u00020=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010>¨\u0006@"}, d2 = {"Landroidx/room/w0;", "", "Landroid/content/Context;", "context", "", "name", "Landroidx/room/s0;", "invalidationTracker", "<init>", "(Landroid/content/Context;Ljava/lang/String;Landroidx/room/s0;)V", "", "k", "()V", "Landroid/content/Intent;", "serviceIntent", "l", "(Landroid/content/Intent;)V", "m", "", "resolvedTableNames", "Lkotlinx/coroutines/flow/i;", "", "h", "([Ljava/lang/String;)Lkotlinx/coroutines/flow/i;", "a", "Ljava/lang/String;", "j", "()Ljava/lang/String;", "b", "Landroidx/room/s0;", "i", "()Landroidx/room/s0;", "kotlin.jvm.PlatformType", "c", "Landroid/content/Context;", "appContext", "Lkotlinx/coroutines/r0;", "d", "Lkotlinx/coroutines/r0;", "coroutineScope", "Ljava/util/concurrent/atomic/AtomicBoolean;", "e", "Ljava/util/concurrent/atomic/AtomicBoolean;", "stopped", "", "f", "I", "clientId", "Landroidx/room/k0;", "g", "Landroidx/room/k0;", "invalidationService", "Lkotlinx/coroutines/flow/h0;", "Lkotlinx/coroutines/flow/h0;", "invalidatedTables", "androidx/room/w0$c", "Landroidx/room/w0$c;", "observer", "Landroidx/room/j0;", "Landroidx/room/j0;", "invalidationCallback", "Landroid/content/ServiceConnection;", "Landroid/content/ServiceConnection;", "serviceConnection", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMultiInstanceInvalidationClient.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MultiInstanceInvalidationClient.android.kt\nandroidx/room/MultiInstanceInvalidationClient\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 4 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 5 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n*L\n1#1,146:1\n1#2:147\n56#3:148\n59#3:152\n46#4:149\n51#4:151\n105#5:150\n*S KotlinDebug\n*F\n+ 1 MultiInstanceInvalidationClient.android.kt\nandroidx/room/MultiInstanceInvalidationClient\n*L\n133#1:148\n133#1:152\n133#1:149\n133#1:151\n133#1:150\n*E\n"})
public final class w0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final String f62967a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final s0 f62968b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Context f62969c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final kotlinx.coroutines.r0 f62970d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final AtomicBoolean f62971e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f62972f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.m
    private k0 f62973g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private final kotlinx.coroutines.flow.h0<Set<String>> f62974h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private final c f62975i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.l
    private final j0 f62976j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.l
    private final ServiceConnection f62977k;

    /* JADX INFO: compiled from: SafeCollector.common.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b¸\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lkotlinx/coroutines/flow/i;", "Lkotlinx/coroutines/flow/j;", "collector", "", "collect", "(Lkotlinx/coroutines/flow/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/e0$i", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n*L\n1#1,111:1\n47#2,5:112\n*E\n"})
    public static final class a implements kotlinx.coroutines.flow.i<Set<? extends String>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ kotlinx.coroutines.flow.i f62978a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String[] f62979b;

        /* JADX INFO: renamed from: androidx.room.w0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Emitters.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\u0010\u0007\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"T", "R", "value", "", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/e0$i$b", "<anonymous>"}, k = 3, mv = {2, 1, 0})
        @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 MultiInstanceInvalidationClient.android.kt\nandroidx/room/MultiInstanceInvalidationClient\n+ 4 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,218:1\n57#2:219\n58#2:235\n134#3,2:220\n136#3:223\n137#3,4:225\n141#3:230\n142#3,2:232\n13472#4:222\n13473#4:231\n1869#5:224\n1870#5:229\n1#6:234\n*S KotlinDebug\n*F\n+ 1 MultiInstanceInvalidationClient.android.kt\nandroidx/room/MultiInstanceInvalidationClient\n*L\n135#1:222\n135#1:231\n136#1:224\n136#1:229\n*E\n"})
        public static final class C0596a<T> implements kotlinx.coroutines.flow.j {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ kotlinx.coroutines.flow.j f62980a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ String[] f62981b;

            /* JADX INFO: renamed from: androidx.room.w0$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            @DebugMetadata(c = "androidx.room.MultiInstanceInvalidationClient$createFlow$$inlined$mapNotNull$1$2", f = "MultiInstanceInvalidationClient.android.kt", i = {}, l = {235}, m = "emit", n = {}, s = {})
            @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1$emit$1\n*L\n1#1,218:1\n*E\n"})
            public static final class C0597a extends ContinuationImpl {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                /* synthetic */ Object f62982a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                int f62983b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                Object f62984c;

                public C0597a(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @qd.m
                public final Object invokeSuspend(@qd.l Object obj) {
                    this.f62982a = obj;
                    this.f62983b |= Integer.MIN_VALUE;
                    return C0596a.this.emit(null, this);
                }
            }

            public C0596a(kotlinx.coroutines.flow.j jVar, String[] strArr) {
                this.f62980a = jVar;
                this.f62981b = strArr;
            }

            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            @Override // kotlinx.coroutines.flow.j
            @qd.m
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object emit(Object obj, @qd.l Continuation continuation) {
                C0597a c0597a;
                if (continuation instanceof C0597a) {
                    c0597a = (C0597a) continuation;
                    int i10 = c0597a.f62983b;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        c0597a.f62983b = i10 - Integer.MIN_VALUE;
                    } else {
                        c0597a = new C0597a(continuation);
                    }
                }
                Object obj2 = c0597a.f62982a;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i11 = c0597a.f62983b;
                if (i11 == 0) {
                    ResultKt.n(obj2);
                    kotlinx.coroutines.flow.j jVar = this.f62980a;
                    Set set = (Set) obj;
                    SetBuilder setBuilder = new SetBuilder();
                    for (String str : this.f62981b) {
                        Iterator<T> it = set.iterator();
                        while (it.hasNext()) {
                            if (StringsKt.c2(str, (String) it.next(), true)) {
                                setBuilder.add(str);
                            }
                        }
                    }
                    Set setA = SetsKt.a(setBuilder);
                    if (setA.isEmpty()) {
                        setA = null;
                    }
                    if (setA != null) {
                        c0597a.f62983b = 1;
                        if (jVar.emit(setA, c0597a) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.n(obj2);
                }
                return Unit.f107790a;
            }
        }

        public a(kotlinx.coroutines.flow.i iVar, String[] strArr) {
            this.f62978a = iVar;
            this.f62979b = strArr;
        }

        @Override // kotlinx.coroutines.flow.i
        @qd.m
        public Object collect(@qd.l kotlinx.coroutines.flow.j<? super Set<? extends String>> jVar, @qd.l Continuation continuation) {
            Object objCollect = this.f62978a.collect(new C0596a(jVar, this.f62979b), continuation);
            return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: MultiInstanceInvalidationClient.android.kt */
    @Metadata(d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00052\u000e\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"androidx/room/w0$b", "Landroidx/room/j0$b;", "", "", "tables", "", "c", "([Ljava/lang/String;)V", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b extends j0.b {

        /* JADX INFO: compiled from: MultiInstanceInvalidationClient.android.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "androidx.room.MultiInstanceInvalidationClient$invalidationCallback$1$onInvalidation$1", f = "MultiInstanceInvalidationClient.android.kt", i = {0}, l = {org.objectweb.asm.w.f117764z1}, m = "invokeSuspend", n = {"invalidatedTablesSet"}, s = {"L$0"})
        static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            Object f62987a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            int f62988b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ String[] f62989c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ w0 f62990d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(String[] strArr, w0 w0Var, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f62989c = strArr;
                this.f62990d = w0Var;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f62989c, this.f62990d, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Set<String> set;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.f62988b;
                if (i10 == 0) {
                    ResultKt.n(obj);
                    String[] strArr = this.f62989c;
                    Set<String> setU = SetsKt.u(Arrays.copyOf(strArr, strArr.length));
                    kotlinx.coroutines.flow.h0 h0Var = this.f62990d.f62974h;
                    this.f62987a = setU;
                    this.f62988b = 1;
                    if (h0Var.emit(setU, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    set = setU;
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    set = (Set) this.f62987a;
                    ResultKt.n(obj);
                }
                this.f62990d.i().z(set);
                return Unit.f107790a;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
                return ((a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        b() {
        }

        @Override // androidx.room.j0
        public void c(String[] tables) {
            Intrinsics.p(tables, "tables");
            kotlinx.coroutines.k.f(w0.this.f62970d, null, null, new a(tables, w0.this, null), 3, null);
        }
    }

    /* JADX INFO: compiled from: MultiInstanceInvalidationClient.android.kt */
    @Metadata(d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001d\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"androidx/room/w0$c", "Landroidx/room/s0$c;", "", "", "tables", "", "c", "(Ljava/util/Set;)V", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nMultiInstanceInvalidationClient.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MultiInstanceInvalidationClient.android.kt\nandroidx/room/MultiInstanceInvalidationClient$observer$1\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,146:1\n37#2:147\n36#2,3:148\n*S KotlinDebug\n*F\n+ 1 MultiInstanceInvalidationClient.android.kt\nandroidx/room/MultiInstanceInvalidationClient$observer$1\n*L\n72#1:147\n72#1:148,3\n*E\n"})
    public static final class c extends s0.c {
        c(String[] strArr) {
            super(strArr);
        }

        @Override // androidx.room.s0.c
        public void c(Set<String> tables) {
            Intrinsics.p(tables, "tables");
            if (w0.this.f62971e.get()) {
                return;
            }
            try {
                k0 k0Var = w0.this.f62973g;
                if (k0Var != null) {
                    k0Var.v(w0.this.f62972f, (String[]) tables.toArray(new String[0]));
                }
            } catch (RemoteException unused) {
            }
        }
    }

    /* JADX INFO: compiled from: MultiInstanceInvalidationClient.android.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"androidx/room/w0$d", "Landroid/content/ServiceConnection;", "Landroid/content/ComponentName;", "name", "Landroid/os/IBinder;", "service", "", "onServiceConnected", "(Landroid/content/ComponentName;Landroid/os/IBinder;)V", "onServiceDisconnected", "(Landroid/content/ComponentName;)V", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class d implements ServiceConnection {
        d() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName name, IBinder service) {
            Intrinsics.p(name, "name");
            Intrinsics.p(service, "service");
            w0.this.f62973g = k0.b.F(service);
            w0.this.k();
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName name) {
            Intrinsics.p(name, "name");
            w0.this.f62973g = null;
        }
    }

    public w0(@qd.l Context context, @qd.l String name, @qd.l s0 invalidationTracker) {
        Intrinsics.p(context, "context");
        Intrinsics.p(name, "name");
        Intrinsics.p(invalidationTracker, "invalidationTracker");
        this.f62967a = name;
        this.f62968b = invalidationTracker;
        this.f62969c = context.getApplicationContext();
        this.f62970d = invalidationTracker.u().w();
        this.f62971e = new AtomicBoolean(true);
        this.f62974h = kotlinx.coroutines.flow.o0.a(0, 0, kotlinx.coroutines.channels.j.SUSPEND);
        this.f62975i = new c(invalidationTracker.v());
        this.f62976j = new b();
        this.f62977k = new d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void k() {
        try {
            k0 k0Var = this.f62973g;
            if (k0Var != null) {
                this.f62972f = k0Var.w(this.f62976j, this.f62967a);
            }
        } catch (RemoteException unused) {
        }
    }

    @qd.l
    public final kotlinx.coroutines.flow.i<Set<String>> h(@qd.l String[] resolvedTableNames) {
        Intrinsics.p(resolvedTableNames, "resolvedTableNames");
        return new a(this.f62974h, resolvedTableNames);
    }

    @qd.l
    public final s0 i() {
        return this.f62968b;
    }

    @qd.l
    public final String j() {
        return this.f62967a;
    }

    public final void l(@qd.l Intent serviceIntent) {
        Intrinsics.p(serviceIntent, "serviceIntent");
        if (this.f62971e.compareAndSet(true, false)) {
            this.f62969c.bindService(serviceIntent, this.f62977k, 1);
            this.f62968b.l(this.f62975i);
        }
    }

    public final void m() {
        if (this.f62971e.compareAndSet(false, true)) {
            this.f62968b.H(this.f62975i);
            try {
                k0 k0Var = this.f62973g;
                if (k0Var != null) {
                    k0Var.E(this.f62976j, this.f62972f);
                }
            } catch (RemoteException unused) {
            }
            this.f62969c.unbindService(this.f62977k);
        }
    }
}