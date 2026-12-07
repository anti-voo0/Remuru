package kotlinx.coroutines;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: CancellableContinuationImpl.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0082\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0084\u0001\u0012\u0006\u0010\u0003\u001a\u00028\u0000\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012O\b\u0002\u0010\u000f\u001aI\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u000b\u0012\u0013\u0012\u00110\f¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0016\u001a\u00020\u000e2\n\u0010\u0015\u001a\u0006\u0012\u0002\b\u00030\u00142\u0006\u0010\n\u001a\u00020\u0007¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00028\u0000HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJW\u0010\u001c\u001aI\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u000b\u0012\u0013\u0012\u00110\f¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u0019J\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0095\u0001\u0010!\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u0010\u0003\u001a\u00028\u00002\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042O\b\u0002\u0010\u000f\u001aI\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u000b\u0012\u0013\u0012\u00110\f¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u00062\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0004\b!\u0010\"J\u0010\u0010$\u001a\u00020#HÖ\u0001¢\u0006\u0004\b$\u0010%J\u0010\u0010'\u001a\u00020&HÖ\u0001¢\u0006\u0004\b'\u0010(J\u001a\u0010+\u001a\u00020*2\b\u0010)\u001a\u0004\u0018\u00010\u0002HÖ\u0003¢\u0006\u0004\b+\u0010,R\u0014\u0010\u0003\u001a\u00028\u00008\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010-R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010.R[\u0010\u000f\u001aI\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u000b\u0012\u0013\u0012\u00110\f¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010/R\u0016\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010-R\u0016\u0010\u0011\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001f\u00100R\u0011\u00103\u001a\u00020*8F¢\u0006\u0006\u001a\u0004\b1\u00102¨\u00064"}, d2 = {"Lkotlinx/coroutines/b0;", "R", "", "result", "Lkotlinx/coroutines/m;", "cancelHandler", "Lkotlin/Function3;", "", "Lkotlin/ParameterName;", "name", "cause", "value", "Lkotlin/coroutines/CoroutineContext;", "context", "", "onCancellation", "idempotentResume", "cancelCause", "<init>", "(Ljava/lang/Object;Lkotlinx/coroutines/m;Lkotlin/jvm/functions/Function3;Ljava/lang/Object;Ljava/lang/Throwable;)V", "Lkotlinx/coroutines/p;", "cont", "i", "(Lkotlinx/coroutines/p;Ljava/lang/Throwable;)V", "a", "()Ljava/lang/Object;", "b", "()Lkotlinx/coroutines/m;", "c", "()Lkotlin/jvm/functions/Function3;", "d", "e", "()Ljava/lang/Throwable;", "f", "(Ljava/lang/Object;Lkotlinx/coroutines/m;Lkotlin/jvm/functions/Function3;Ljava/lang/Object;Ljava/lang/Throwable;)Lkotlinx/coroutines/b0;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Object;", "Lkotlinx/coroutines/m;", "Lkotlin/jvm/functions/Function3;", "Ljava/lang/Throwable;", "h", "()Z", "cancelled", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCancellableContinuationImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CancellableContinuationImpl.kt\nkotlinx/coroutines/CompletedContinuation\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,701:1\n1#2:702\n*E\n"})
final class b0<R> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @JvmField
    public final R f108946a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    @JvmField
    public final m f108947b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.m
    @JvmField
    public final Function3<Throwable, R, CoroutineContext, Unit> f108948c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.m
    @JvmField
    public final Object f108949d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.m
    @JvmField
    public final Throwable f108950e;

    /* JADX WARN: Multi-variable type inference failed */
    public b0(R r10, @qd.m m mVar, @qd.m Function3<? super Throwable, ? super R, ? super CoroutineContext, Unit> function3, @qd.m Object obj, @qd.m Throwable th) {
        this.f108946a = r10;
        this.f108947b = mVar;
        this.f108948c = function3;
        this.f108949d = obj;
        this.f108950e = th;
    }

    public static b0 g(b0 b0Var, Object obj, m mVar, Function3 function3, Object obj2, Throwable th, int i10, Object obj3) {
        if ((i10 & 1) != 0) {
            obj = b0Var.f108946a;
        }
        if ((i10 & 2) != 0) {
            mVar = b0Var.f108947b;
        }
        if ((i10 & 4) != 0) {
            function3 = b0Var.f108948c;
        }
        if ((i10 & 8) != 0) {
            obj2 = b0Var.f108949d;
        }
        if ((i10 & 16) != 0) {
            th = b0Var.f108950e;
        }
        Throwable th2 = th;
        b0Var.getClass();
        Function3 function32 = function3;
        return new b0(obj, mVar, function32, obj2, th2);
    }

    public final R a() {
        return this.f108946a;
    }

    @qd.m
    public final m b() {
        return this.f108947b;
    }

    @qd.m
    public final Function3<Throwable, R, CoroutineContext, Unit> c() {
        return this.f108948c;
    }

    @qd.m
    public final Object d() {
        return this.f108949d;
    }

    @qd.m
    public final Throwable e() {
        return this.f108950e;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b0)) {
            return false;
        }
        b0 b0Var = (b0) obj;
        return Intrinsics.g(this.f108946a, b0Var.f108946a) && Intrinsics.g(this.f108947b, b0Var.f108947b) && Intrinsics.g(this.f108948c, b0Var.f108948c) && Intrinsics.g(this.f108949d, b0Var.f108949d) && Intrinsics.g(this.f108950e, b0Var.f108950e);
    }

    @qd.l
    public final b0<R> f(R r10, @qd.m m mVar, @qd.m Function3<? super Throwable, ? super R, ? super CoroutineContext, Unit> function3, @qd.m Object obj, @qd.m Throwable th) {
        return new b0<>(r10, mVar, function3, obj, th);
    }

    public final boolean h() {
        return this.f108950e != null;
    }

    public int hashCode() {
        R r10 = this.f108946a;
        int iHashCode = (r10 == null ? 0 : r10.hashCode()) * 31;
        m mVar = this.f108947b;
        int iHashCode2 = (iHashCode + (mVar == null ? 0 : mVar.hashCode())) * 31;
        Function3<Throwable, R, CoroutineContext, Unit> function3 = this.f108948c;
        int iHashCode3 = (iHashCode2 + (function3 == null ? 0 : function3.hashCode())) * 31;
        Object obj = this.f108949d;
        int iHashCode4 = (iHashCode3 + (obj == null ? 0 : obj.hashCode())) * 31;
        Throwable th = this.f108950e;
        return iHashCode4 + (th != null ? th.hashCode() : 0);
    }

    public final void i(@qd.l p<?> pVar, @qd.l Throwable th) {
        m mVar = this.f108947b;
        if (mVar != null) {
            pVar.k(mVar, th);
        }
        Function3<Throwable, R, CoroutineContext, Unit> function3 = this.f108948c;
        if (function3 != null) {
            pVar.m(function3, th, this.f108946a);
        }
    }

    @qd.l
    public String toString() {
        return "CompletedContinuation(result=" + this.f108946a + ", cancelHandler=" + this.f108947b + ", onCancellation=" + this.f108948c + ", idempotentResume=" + this.f108949d + ", cancelCause=" + this.f108950e + ')';
    }

    public /* synthetic */ b0(Object obj, m mVar, Function3 function3, Object obj2, Throwable th, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(obj, (i10 & 2) != 0 ? null : mVar, (i10 & 4) != 0 ? null : function3, (i10 & 8) != 0 ? null : obj2, (i10 & 16) != 0 ? null : th);
    }
}