package androidx.room.coroutines;

import androidx.annotation.c1;
import androidx.room.u1;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: FlowBuilder.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aM\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00028\u00000\bH\u0007¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"R", "Landroidx/room/u1;", "db", "", "inTransaction", "", "", "tableNames", "Lkotlin/Function1;", "Lu3/c;", "block", "Lkotlinx/coroutines/flow/i;", "a", "(Landroidx/room/u1;Z[Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Lkotlinx/coroutines/flow/i;", "room-runtime"}, k = 2, mv = {2, 1, 0}, xi = 48)
@JvmName(name = "FlowUtil")
@SourceDebugExtension({"SMAP\nFlowBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FlowBuilder.kt\nandroidx/room/coroutines/FlowUtil\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 4 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n*L\n1#1,40:1\n49#2:41\n51#2:45\n46#3:42\n51#3:44\n105#4:43\n*S KotlinDebug\n*F\n+ 1 FlowBuilder.kt\nandroidx/room/coroutines/FlowUtil\n*L\n37#1:41\n37#1:45\n37#1:42\n37#1:44\n37#1:43\n*E\n"})
public final class l {

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: compiled from: SafeCollector.common.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b¸\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lkotlinx/coroutines/flow/i;", "Lkotlinx/coroutines/flow/j;", "collector", "", "collect", "(Lkotlinx/coroutines/flow/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/e0$h", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n*L\n1#1,111:1\n47#2,5:112\n*E\n"})
    public static final class a<R> implements kotlinx.coroutines.flow.i<R> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ kotlinx.coroutines.flow.i f62084a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ u1 f62085b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f62086c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Function1 f62087d;

        /* JADX INFO: renamed from: androidx.room.coroutines.l$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Emitters.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\u0010\u0007\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"T", "R", "value", "", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/e0$h$b", "<anonymous>"}, k = 3, mv = {2, 1, 0})
        @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 FlowBuilder.kt\nandroidx/room/coroutines/FlowUtil\n*L\n1#1,218:1\n50#2:219\n38#3:220\n*E\n"})
        public static final class C0577a<T> implements kotlinx.coroutines.flow.j {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ kotlinx.coroutines.flow.j f62088a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ u1 f62089b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ boolean f62090c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ Function1 f62091d;

            /* JADX INFO: renamed from: androidx.room.coroutines.l$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            @DebugMetadata(c = "androidx.room.coroutines.FlowUtil$createFlow$$inlined$map$1$2", f = "FlowBuilder.kt", i = {}, l = {220, 219}, m = "emit", n = {}, s = {})
            @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1$emit$1\n*L\n1#1,218:1\n*E\n"})
            public static final class C0578a extends ContinuationImpl {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                /* synthetic */ Object f62092a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                int f62093b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                Object f62094c;

                public C0578a(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @qd.m
                public final Object invokeSuspend(@qd.l Object obj) {
                    this.f62092a = obj;
                    this.f62093b |= Integer.MIN_VALUE;
                    return C0577a.this.emit(null, this);
                }
            }

            public C0577a(kotlinx.coroutines.flow.j jVar, u1 u1Var, boolean z10, Function1 function1) {
                this.f62088a = jVar;
                this.f62089b = u1Var;
                this.f62090c = z10;
                this.f62091d = function1;
            }

            /* JADX WARN: Code restructure failed: missing block: B:21:0x005e, code lost:
            
                if (r8.emit(r9, r0) == r1) goto L22;
             */
            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            @Override // kotlinx.coroutines.flow.j
            @qd.m
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object emit(Object obj, @qd.l Continuation continuation) {
                C0578a c0578a;
                kotlinx.coroutines.flow.j jVar;
                if (continuation instanceof C0578a) {
                    c0578a = (C0578a) continuation;
                    int i10 = c0578a.f62093b;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        c0578a.f62093b = i10 - Integer.MIN_VALUE;
                    } else {
                        c0578a = new C0578a(continuation);
                    }
                }
                Object obj2 = c0578a.f62092a;
                Object obj3 = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i11 = c0578a.f62093b;
                if (i11 == 0) {
                    ResultKt.n(obj2);
                    kotlinx.coroutines.flow.j jVar2 = this.f62088a;
                    u1 u1Var = this.f62089b;
                    boolean z10 = this.f62090c;
                    Function1 function1 = this.f62091d;
                    c0578a.f62094c = jVar2;
                    c0578a.f62093b = 1;
                    Object objJ = androidx.room.util.c.j(u1Var, true, z10, function1, c0578a);
                    if (objJ != obj3) {
                        obj2 = objJ;
                        jVar = jVar2;
                    }
                    return obj3;
                }
                if (i11 != 1) {
                    if (i11 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.n(obj2);
                    return Unit.f107790a;
                }
                kotlinx.coroutines.flow.j jVar3 = (kotlinx.coroutines.flow.j) c0578a.f62094c;
                ResultKt.n(obj2);
                jVar = jVar3;
                c0578a.f62094c = null;
                c0578a.f62093b = 2;
            }
        }

        public a(kotlinx.coroutines.flow.i iVar, u1 u1Var, boolean z10, Function1 function1) {
            this.f62084a = iVar;
            this.f62085b = u1Var;
            this.f62086c = z10;
            this.f62087d = function1;
        }

        @Override // kotlinx.coroutines.flow.i
        @qd.m
        public Object collect(@qd.l kotlinx.coroutines.flow.j jVar, @qd.l Continuation continuation) {
            Object objCollect = this.f62084a.collect(new C0577a(jVar, this.f62085b, this.f62086c, this.f62087d), continuation);
            return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : Unit.f107790a;
        }
    }

    @qd.l
    @c1({c1.a.LIBRARY_GROUP_PREFIX})
    public static final <R> kotlinx.coroutines.flow.i<R> a(@qd.l u1 db2, boolean z10, @qd.l String[] tableNames, @qd.l Function1<? super u3.c, ? extends R> block) {
        Intrinsics.p(db2, "db");
        Intrinsics.p(tableNames, "tableNames");
        Intrinsics.p(block, "block");
        return new a(kotlinx.coroutines.flow.k.W(db2.y().o((String[]) Arrays.copyOf(tableNames, tableNames.length), true)), db2, z10, block);
    }
}