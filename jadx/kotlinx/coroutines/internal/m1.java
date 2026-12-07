package kotlinx.coroutines.internal;

import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n3;

/* JADX INFO: compiled from: ThreadContext.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\f\u001a\u00020\u000b2\n\u0010\t\u001a\u0006\u0012\u0002\b\u00030\b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0010R\u001c\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0012R$\u0010\u0016\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\b0\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0019\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"Lkotlinx/coroutines/internal/m1;", "", "Lkotlin/coroutines/CoroutineContext;", "context", "", "n", "<init>", "(Lkotlin/coroutines/CoroutineContext;I)V", "Lkotlinx/coroutines/n3;", "element", "value", "", "a", "(Lkotlinx/coroutines/n3;Ljava/lang/Object;)V", "b", "(Lkotlin/coroutines/CoroutineContext;)V", "Lkotlin/coroutines/CoroutineContext;", "", "[Ljava/lang/Object;", "values", "c", "[Lkotlinx/coroutines/n3;", "elements", "d", "I", "i", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class m1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    @JvmField
    public final CoroutineContext f110468a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final Object[] f110469b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final n3<Object>[] f110470c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f110471d;

    public m1(@qd.l CoroutineContext coroutineContext, int i10) {
        this.f110468a = coroutineContext;
        this.f110469b = new Object[i10];
        this.f110470c = new n3[i10];
    }

    public final void a(@qd.l n3<?> n3Var, @qd.m Object obj) {
        Object[] objArr = this.f110469b;
        int i10 = this.f110471d;
        objArr[i10] = obj;
        n3<Object>[] n3VarArr = this.f110470c;
        this.f110471d = i10 + 1;
        Intrinsics.n(n3Var, "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
        n3VarArr[i10] = n3Var;
    }

    public final void b(@qd.l CoroutineContext coroutineContext) {
        int length = this.f110470c.length - 1;
        if (length < 0) {
            return;
        }
        while (true) {
            int i10 = length - 1;
            n3<Object> n3Var = this.f110470c[length];
            Intrinsics.m(n3Var);
            n3Var.D(coroutineContext, this.f110469b[length]);
            if (i10 < 0) {
                return;
            } else {
                length = i10;
            }
        }
    }
}