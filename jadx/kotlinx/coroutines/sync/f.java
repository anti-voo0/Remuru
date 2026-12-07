package kotlinx.coroutines.sync;

import androidx.compose.runtime.c6;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlinx.coroutines.a2;
import kotlinx.coroutines.a4;
import kotlinx.coroutines.h2;
import kotlinx.coroutines.internal.u0;
import kotlinx.coroutines.m0;
import kotlinx.coroutines.m1;
import kotlinx.coroutines.n;
import kotlinx.coroutines.p;
import kotlinx.coroutines.r;
import kotlinx.coroutines.sync.f;
import kotlinx.coroutines.w0;

/* JADX INFO: compiled from: Mutex.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0010\u0018\u00002\u00020\u00012\u00020\u0002:\u00024\u0013B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0082@¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u000f\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\u000f\u0010\u000bJ\u0017\u0010\u0010\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0012\u001a\u00020\f2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0096@¢\u0006\u0004\b\u0012\u0010\u000eJ\u0019\u0010\u0013\u001a\u00020\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\u0013\u0010\u0011J\u0019\u0010\u0014\u001a\u00020\f2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J%\u0010\u0018\u001a\u00020\f2\n\u0010\u0017\u001a\u0006\u0012\u0002\b\u00030\u00162\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014¢\u0006\u0004\b\u0018\u0010\u0019J%\u0010\u001b\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\u001a\u001a\u0004\u0018\u00010\u0007H\u0014¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fR\u007f\u0010)\u001am\u0012\u0017\u0012\u0015\u0012\u0002\b\u00030\u0016¢\u0006\f\b!\u0012\b\b\"\u0012\u0004\b\b(\u0017\u0012\u0015\u0012\u0013\u0018\u00010\u0007¢\u0006\f\b!\u0012\b\b\"\u0012\u0004\b\b(#\u0012\u0015\u0012\u0013\u0018\u00010\u0007¢\u0006\f\b!\u0012\b\b\"\u0012\u0004\b\b($\u0012\u001e\u0012\u001c\u0012\u0004\u0012\u00020%\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020\f0 0 j\u0002`'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010(R(\u0010/\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0004\u0012\u00020\u00020*8VX\u0096\u0004¢\u0006\f\u0012\u0004\b-\u0010.\u001a\u0004\b+\u0010,R\u0014\u00102\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b0\u00101R\u0013\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u0007038\u0002X\u0082\u0004¨\u00065"}, d2 = {"Lkotlinx/coroutines/sync/f;", "Lkotlinx/coroutines/sync/j;", "Lkotlinx/coroutines/sync/a;", "", "locked", "<init>", "(Z)V", "", "owner", "", "S", "(Ljava/lang/Object;)I", "", "U", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a0", "d", "(Ljava/lang/Object;)Z", "h", "b", "i", "(Ljava/lang/Object;)V", "Lkotlinx/coroutines/selects/m;", "select", "W", "(Lkotlinx/coroutines/selects/m;Ljava/lang/Object;)V", "result", "V", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "", "toString", "()Ljava/lang/String;", "Lkotlin/Function3;", "Lkotlin/ParameterName;", "name", "param", "internalResult", "", "Lkotlin/coroutines/CoroutineContext;", "Lkotlinx/coroutines/selects/OnCancellationConstructor;", "Lkotlin/jvm/functions/Function3;", "onSelectCancellationUnlockConstructor", "Lkotlinx/coroutines/selects/i;", "e", "()Lkotlinx/coroutines/selects/i;", "P", "()V", "onLock", "c", "()Z", "isLocked", "Lkotlinx/atomicfu/AtomicRef;", "a", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMutex.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Mutex.kt\nkotlinx/coroutines/sync/MutexImpl\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,314:1\n369#2,12:315\n1#3:327\n*S KotlinDebug\n*F\n+ 1 Mutex.kt\nkotlinx/coroutines/sync/MutexImpl\n*L\n171#1:315,12\n*E\n"})
public class f extends j implements kotlinx.coroutines.sync.a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f110744i = AtomicReferenceFieldUpdater.newUpdater(f.class, Object.class, "owner$volatile");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private final Function3<kotlinx.coroutines.selects.m<?>, Object, Object, Function3<Throwable, Object, CoroutineContext, Unit>> f110745h;
    private volatile /* synthetic */ Object owner$volatile;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: Mutex.kt */
    @Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\f\b\u0082\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u001f\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\f\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0097\u0001¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u0006H\u0097\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002H\u0097\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\nH\u0096\u0001¢\u0006\u0004\b\u0015\u0010\u0016J9\u0010\u001c\u001a\u00020\u00022'\u0010\u001b\u001a#\u0012\u0015\u0012\u0013\u0018\u00010\n¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\u00020\u0017j\u0002`\u001aH\u0096\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u001c\u0010\u001f\u001a\u00020\u0002*\u00020\u001e2\u0006\u0010\u000b\u001a\u00020\nH\u0097\u0001¢\u0006\u0004\b\u001f\u0010 J$\u0010%\u001a\u00020\u00022\n\u0010\"\u001a\u0006\u0012\u0002\b\u00030!2\u0006\u0010$\u001a\u00020#H\u0096\u0001¢\u0006\u0004\b%\u0010&J|\u0010.\u001a\u0004\u0018\u00010\u0006\"\b\b\u0000\u0010'*\u00020\u00022\u0006\u0010(\u001a\u00028\u00002\b\u0010)\u001a\u0004\u0018\u00010\u00062M\u0010-\u001aI\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(\u0013\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b((\u0012\u0013\u0012\u00110+¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(,\u0012\u0004\u0012\u00020\u0002\u0018\u00010*H\u0016¢\u0006\u0004\b.\u0010/Jp\u00100\u001a\u00020\u0002\"\b\b\u0000\u0010'*\u00020\u00022\u0006\u0010(\u001a\u00028\u00002M\u0010-\u001aI\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(\u0013\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b((\u0012\u0013\u0012\u00110+¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(,\u0012\u0004\u0012\u00020\u0002\u0018\u00010*H\u0016¢\u0006\u0004\b0\u00101J=\u00102\u001a\u00020\u00022\u0006\u0010(\u001a\u00020\u00022#\u0010-\u001a\u001f\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0017H\u0097\u0001¢\u0006\u0004\b2\u00103J\u001c\u00104\u001a\u00020\u0002*\u00020\u001e2\u0006\u0010(\u001a\u00020\u0002H\u0097\u0001¢\u0006\u0004\b4\u00105J\u001e\u00108\u001a\u00020\u00022\f\u00107\u001a\b\u0012\u0004\u0012\u00020\u000206H\u0096\u0001¢\u0006\u0004\b8\u00109J$\u0010:\u001a\u0004\u0018\u00010\u00062\u0006\u0010(\u001a\u00020\u00022\b\u0010)\u001a\u0004\u0018\u00010\u0006H\u0097\u0001¢\u0006\u0004\b:\u0010;R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b%\u0010>R\u000b\u0010,\u001a\u00020+8\u0016X\u0096\u0005R\u000b\u0010?\u001a\u00020\u00148\u0016X\u0096\u0005R\u000b\u0010@\u001a\u00020\u00148\u0016X\u0096\u0005R\u000b\u0010A\u001a\u00020\u00148\u0016X\u0096\u0005¨\u0006B"}, d2 = {"Lkotlinx/coroutines/sync/f$a;", "Lkotlinx/coroutines/n;", "", "Lkotlinx/coroutines/a4;", "Lkotlinx/coroutines/p;", "cont", "", "owner", "<init>", "(Lkotlinx/coroutines/sync/f;Lkotlinx/coroutines/p;Ljava/lang/Object;)V", "", "exception", "c0", "(Ljava/lang/Throwable;)Ljava/lang/Object;", "token", "O", "(Ljava/lang/Object;)V", "j0", "()V", "cause", "", "i", "(Ljava/lang/Throwable;)Z", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "Lkotlinx/coroutines/CompletionHandler;", "handler", "Y", "(Lkotlin/jvm/functions/Function1;)V", "Lkotlinx/coroutines/m0;", "w", "(Lkotlinx/coroutines/m0;Ljava/lang/Throwable;)V", "Lkotlinx/coroutines/internal/u0;", "segment", "", "index", "b", "(Lkotlinx/coroutines/internal/u0;I)V", "R", "value", "idempotent", "Lkotlin/Function3;", "Lkotlin/coroutines/CoroutineContext;", "context", "onCancellation", "j", "(Lkotlin/Unit;Ljava/lang/Object;Lkotlin/jvm/functions/Function3;)Ljava/lang/Object;", "e", "(Lkotlin/Unit;Lkotlin/jvm/functions/Function3;)V", "resume", "(VLkotlin/jvm/functions/Function1;)V", "resumeUndispatched", "(Lkotlinx/coroutines/CoroutineDispatcher;V)V", "Lkotlin/Result;", "result", "resumeWith", "(Lkotlin/Result;)V", "tryResume", "(VLjava/lang/Object;)Ljava/lang/Object;", "a", "Lkotlinx/coroutines/p;", "Ljava/lang/Object;", "isActive", "isCancelled", "isCompleted", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nMutex.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Mutex.kt\nkotlinx/coroutines/sync/MutexImpl$CancellableContinuationWithOwner\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,314:1\n1#2:315\n*E\n"})
    final class a implements n<Unit>, a4 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        @JvmField
        public final p<Unit> f110746a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.m
        @JvmField
        public final Object f110747b;

        /* JADX WARN: Multi-variable type inference failed */
        public a(@qd.l p<? super Unit> pVar, @qd.m Object obj) {
            this.f110746a = pVar;
            this.f110747b = obj;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit f(f fVar, a aVar, Throwable th) {
            fVar.i(aVar.f110747b);
            return Unit.f107790a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit k(f fVar, a aVar, Throwable th, Unit unit, CoroutineContext coroutineContext) {
            f.f110744i.set(fVar, aVar.f110747b);
            fVar.i(aVar.f110747b);
            return Unit.f107790a;
        }

        @Override // kotlinx.coroutines.n
        @h2
        public void O(@qd.l Object obj) {
            this.f110746a.O(obj);
        }

        @Override // kotlinx.coroutines.n
        public Object S(Unit unit, Object obj) {
            return this.f110746a.S(unit, obj);
        }

        @Override // kotlinx.coroutines.n
        public void Y(@qd.l Function1<? super Throwable, Unit> function1) {
            this.f110746a.Y(function1);
        }

        @Override // kotlinx.coroutines.a4
        public void b(@qd.l u0<?> u0Var, int i10) {
            this.f110746a.b(u0Var, i10);
        }

        @Override // kotlinx.coroutines.n
        @h2
        @qd.m
        public Object c0(@qd.l Throwable th) {
            return this.f110746a.c0(th);
        }

        @Override // kotlinx.coroutines.n
        @Deprecated(level = DeprecationLevel.WARNING, message = "Use the overload that also accepts the `value` and the coroutine context in lambda", replaceWith = @ReplaceWith(expression = "resume(value) { cause, _, _ -> onCancellation(cause) }", imports = {}))
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void G(@qd.l Unit unit, @qd.m Function1<? super Throwable, Unit> function1) {
            this.f110746a.G(unit, function1);
        }

        @Override // kotlinx.coroutines.n
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public <R extends Unit> void M(@qd.l R r10, @qd.m Function3<? super Throwable, ? super R, ? super CoroutineContext, Unit> function3) {
            f.f110744i.set(f.this, this.f110747b);
            p<Unit> pVar = this.f110746a;
            final f fVar = f.this;
            pVar.G(r10, new Function1() { // from class: kotlinx.coroutines.sync.e
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return f.a.f(fVar, this, (Throwable) obj);
                }
            });
        }

        @Override // kotlinx.coroutines.n
        @a2
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public void h0(@qd.l m0 m0Var, @qd.l Unit unit) {
            this.f110746a.h0(m0Var, unit);
        }

        @Override // kotlin.coroutines.Continuation
        @qd.l
        public CoroutineContext getContext() {
            return this.f110746a.getContext();
        }

        @h2
        @qd.m
        public Object h(@qd.l Unit unit, @qd.m Object obj) {
            return this.f110746a.S(unit, obj);
        }

        @Override // kotlinx.coroutines.n
        public boolean i(@qd.m Throwable th) {
            return this.f110746a.i(th);
        }

        @Override // kotlinx.coroutines.n
        public boolean isActive() {
            return this.f110746a.isActive();
        }

        @Override // kotlinx.coroutines.n
        public boolean isCancelled() {
            return this.f110746a.isCancelled();
        }

        @Override // kotlinx.coroutines.n
        @qd.m
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public <R extends Unit> Object q0(@qd.l R r10, @qd.m Object obj, @qd.m Function3<? super Throwable, ? super R, ? super CoroutineContext, Unit> function3) {
            final f fVar = f.this;
            Object objQ0 = this.f110746a.q0(r10, obj, new Function3() { // from class: kotlinx.coroutines.sync.d
                @Override // kotlin.jvm.functions.Function3
                public final Object r(Object obj2, Object obj3, Object obj4) {
                    return f.a.k(fVar, this, (Throwable) obj2, (Unit) obj3, (CoroutineContext) obj4);
                }
            });
            if (objQ0 != null) {
                f.f110744i.set(f.this, this.f110747b);
            }
            return objQ0;
        }

        @Override // kotlinx.coroutines.n
        @h2
        public void j0() {
            this.f110746a.j0();
        }

        @Override // kotlinx.coroutines.n
        public boolean o() {
            return this.f110746a.o();
        }

        @Override // kotlin.coroutines.Continuation
        public void resumeWith(@qd.l Object obj) {
            this.f110746a.resumeWith(obj);
        }

        @Override // kotlinx.coroutines.n
        @a2
        public void w(@qd.l m0 m0Var, @qd.l Throwable th) {
            this.f110746a.w(m0Var, th);
        }
    }

    /* JADX INFO: compiled from: Mutex.kt */
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0082\u0004\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u001f\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0096\u0001¢\u0006\u0004\b\u000b\u0010\fJ$\u0010\u0011\u001a\u00020\n2\n\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0096\u0001¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0013\u001a\u00020\u00042\b\u0010\u0014\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u0019\u001a\u00020\n2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u001dR\u000b\u0010\u001f\u001a\u00020\u001e8\u0016X\u0096\u0005¨\u0006 "}, d2 = {"Lkotlinx/coroutines/sync/f$b;", "Q", "Lkotlinx/coroutines/selects/n;", "select", "", "owner", "<init>", "(Lkotlinx/coroutines/sync/f;Lkotlinx/coroutines/selects/n;Ljava/lang/Object;)V", "Lkotlinx/coroutines/m1;", "disposableHandle", "", "g", "(Lkotlinx/coroutines/m1;)V", "Lkotlinx/coroutines/internal/u0;", "segment", "", "index", "b", "(Lkotlinx/coroutines/internal/u0;I)V", "clauseObject", "result", "", "i", "(Ljava/lang/Object;Ljava/lang/Object;)Z", "internalResult", "f", "(Ljava/lang/Object;)V", "a", "Lkotlinx/coroutines/selects/n;", "Ljava/lang/Object;", "Lkotlin/coroutines/CoroutineContext;", "context", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nMutex.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Mutex.kt\nkotlinx/coroutines/sync/MutexImpl$SelectInstanceWithOwner\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,314:1\n1#2:315\n*E\n"})
    private final class b<Q> implements kotlinx.coroutines.selects.n<Q> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        @JvmField
        public final kotlinx.coroutines.selects.n<Q> f110749a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.m
        @JvmField
        public final Object f110750b;

        public b(@qd.l kotlinx.coroutines.selects.n<Q> nVar, @qd.m Object obj) {
            this.f110749a = nVar;
            this.f110750b = obj;
        }

        @Override // kotlinx.coroutines.a4
        public void b(@qd.l u0<?> u0Var, int i10) {
            this.f110749a.b(u0Var, i10);
        }

        @Override // kotlinx.coroutines.selects.m
        public void f(@qd.m Object obj) {
            f.f110744i.set(f.this, this.f110750b);
            this.f110749a.f(obj);
        }

        @Override // kotlinx.coroutines.selects.m
        public void g(@qd.l m1 m1Var) {
            this.f110749a.g(m1Var);
        }

        @Override // kotlinx.coroutines.selects.m
        @qd.l
        public CoroutineContext getContext() {
            return this.f110749a.getContext();
        }

        @Override // kotlinx.coroutines.selects.m
        public boolean i(@qd.l Object obj, @qd.m Object obj2) {
            boolean zI = this.f110749a.i(obj, obj2);
            f fVar = f.this;
            if (zI) {
                f.f110744i.set(fVar, this.f110750b);
            }
            return zI;
        }
    }

    /* JADX INFO: compiled from: Mutex.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    /* synthetic */ class c extends FunctionReferenceImpl implements Function3<f, kotlinx.coroutines.selects.m<?>, Object, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f110752a = new c();

        c() {
            super(3, f.class, "onLockRegFunction", "onLockRegFunction(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);
        }

        public final void i(f fVar, kotlinx.coroutines.selects.m<?> mVar, Object obj) {
            fVar.W(mVar, obj);
        }

        @Override // kotlin.jvm.functions.Function3
        public Unit r(f fVar, kotlinx.coroutines.selects.m<?> mVar, Object obj) {
            fVar.W(mVar, obj);
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: Mutex.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    /* synthetic */ class d extends FunctionReferenceImpl implements Function3<f, Object, Object, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final d f110753a = new d();

        d() {
            super(3, f.class, "onLockProcessResult", "onLockProcessResult(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", 0);
        }

        public final Object i(f fVar, Object obj, Object obj2) {
            return fVar.V(obj, obj2);
        }

        @Override // kotlin.jvm.functions.Function3
        public Object r(f fVar, Object obj, Object obj2) {
            return fVar.V(obj, obj2);
        }
    }

    public f(boolean z10) {
        super(1, z10 ? 1 : 0);
        this.owner$volatile = z10 ? null : g.f110754a;
        this.f110745h = new Function3() { // from class: kotlinx.coroutines.sync.c
            @Override // kotlin.jvm.functions.Function3
            public final Object r(Object obj, Object obj2, Object obj3) {
                return f.M(this.f110739a, (kotlinx.coroutines.selects.m) obj, obj2, obj3);
            }
        };
    }

    public static Unit L(f fVar, Object obj, Throwable th, Object obj2, CoroutineContext coroutineContext) {
        fVar.i(obj);
        return Unit.f107790a;
    }

    public static Function3 M(f fVar, kotlinx.coroutines.selects.m mVar, Object obj, Object obj2) {
        return new kotlinx.coroutines.sync.b(fVar, obj);
    }

    public static /* synthetic */ void P() {
    }

    private final /* synthetic */ Object Q() {
        return this.owner$volatile;
    }

    private final int S(Object obj) {
        while (c()) {
            Object obj2 = f110744i.get(this);
            if (obj2 != g.f110754a) {
                return obj2 == obj ? 1 : 2;
            }
        }
        return 0;
    }

    static Object T(f fVar, Object obj, Continuation<? super Unit> continuation) {
        if (fVar.b(obj)) {
            return Unit.f107790a;
        }
        Object objU = fVar.U(obj, continuation);
        return objU == CoroutineSingletons.COROUTINE_SUSPENDED ? objU : Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object U(Object obj, Continuation<? super Unit> continuation) {
        p pVarB = r.b(IntrinsicsKt.e(continuation));
        try {
            n(new a(pVarB, obj));
            Object objX = pVarB.x();
            return objX == CoroutineSingletons.COROUTINE_SUSPENDED ? objX : Unit.f107790a;
        } catch (Throwable th) {
            pVarB.a0();
            throw th;
        }
    }

    private static final Function3 X(f fVar, kotlinx.coroutines.selects.m mVar, Object obj, Object obj2) {
        return new kotlinx.coroutines.sync.b(fVar, obj);
    }

    private static final Unit Y(f fVar, Object obj, Throwable th, Object obj2, CoroutineContext coroutineContext) {
        fVar.i(obj);
        return Unit.f107790a;
    }

    private final /* synthetic */ void Z(Object obj) {
        this.owner$volatile = obj;
    }

    private final int a0(Object obj) {
        while (!a()) {
            if (obj == null) {
                return 1;
            }
            int iS = S(obj);
            if (iS == 1) {
                return 2;
            }
            if (iS == 2) {
                return 1;
            }
        }
        f110744i.set(this, obj);
        return 0;
    }

    @qd.m
    protected Object V(@qd.m Object obj, @qd.m Object obj2) {
        if (Intrinsics.g(obj2, g.f110755b)) {
            throw new IllegalStateException(c6.a("This mutex is already locked by the specified owner: ", obj));
        }
        return this;
    }

    protected void W(@qd.l kotlinx.coroutines.selects.m<?> mVar, @qd.m Object obj) {
        if (obj != null && d(obj)) {
            mVar.f(g.f110755b);
        } else {
            Intrinsics.n(mVar, "null cannot be cast to non-null type kotlinx.coroutines.selects.SelectInstanceInternal<*>");
            C(new b((kotlinx.coroutines.selects.n) mVar, obj), obj);
        }
    }

    @Override // kotlinx.coroutines.sync.a
    public boolean b(@qd.m Object obj) {
        int iA0 = a0(obj);
        if (iA0 == 0) {
            return true;
        }
        if (iA0 == 1) {
            return false;
        }
        if (iA0 != 2) {
            throw new IllegalStateException("unexpected");
        }
        throw new IllegalStateException(c6.a("This mutex is already locked by the specified owner: ", obj));
    }

    @Override // kotlinx.coroutines.sync.a
    public boolean c() {
        return f() == 0;
    }

    @Override // kotlinx.coroutines.sync.a
    public boolean d(@qd.l Object obj) {
        return S(obj) == 1;
    }

    @Override // kotlinx.coroutines.sync.a
    @qd.l
    public kotlinx.coroutines.selects.i<Object, kotlinx.coroutines.sync.a> e() {
        c cVar = c.f110752a;
        Intrinsics.n(cVar, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = \"clauseObject\")] kotlin.Any, @[ParameterName(name = \"select\")] kotlinx.coroutines.selects.SelectInstance<*>, @[ParameterName(name = \"param\")] kotlin.Any?, kotlin.Unit>");
        TypeIntrinsics.q(cVar, 3);
        d dVar = d.f110753a;
        Intrinsics.n(dVar, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = \"clauseObject\")] kotlin.Any, @[ParameterName(name = \"param\")] kotlin.Any?, @[ParameterName(name = \"clauseResult\")] kotlin.Any?, kotlin.Any?>");
        TypeIntrinsics.q(dVar, 3);
        return new kotlinx.coroutines.selects.j(this, cVar, dVar, this.f110745h);
    }

    @Override // kotlinx.coroutines.sync.a
    @qd.m
    public Object h(@qd.m Object obj, @qd.l Continuation<? super Unit> continuation) {
        return T(this, obj, continuation);
    }

    @Override // kotlinx.coroutines.sync.a
    public void i(@qd.m Object obj) {
        while (c()) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f110744i;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (obj2 != g.f110754a) {
                if (obj2 != obj && obj != null) {
                    throw new IllegalStateException(("This mutex is locked by " + obj2 + ", but " + obj + " is expected").toString());
                }
                if (androidx.concurrent.futures.c.a(atomicReferenceFieldUpdater, this, obj2, g.f110754a)) {
                    release();
                    return;
                }
            }
        }
        throw new IllegalStateException("This mutex is not locked");
    }

    @qd.l
    public String toString() {
        return "Mutex@" + w0.b(this) + "[isLocked=" + c() + ",owner=" + f110744i.get(this) + ']';
    }
}