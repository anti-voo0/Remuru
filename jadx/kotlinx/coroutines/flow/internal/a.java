package kotlinx.coroutines.flow.internal;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.internal.c;
import kotlinx.coroutines.flow.x0;

/* JADX INFO: compiled from: AbstractSharedFlow.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b \u0018\u0000*\f\b\u0000\u0010\u0002*\u0006\u0012\u0002\b\u00030\u00012\u00060\u0003j\u0002`\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00028\u0000H$¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u000b2\u0006\u0010\n\u001a\u00020\tH$¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00028\u0000H\u0004¢\u0006\u0004\b\u000e\u0010\bJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00028\u0000H\u0004¢\u0006\u0004\b\u0011\u0010\u0012J$\u0010\u0015\u001a\u00020\u00102\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00100\u0013H\u0084\b¢\u0006\u0004\b\u0015\u0010\u0016R8\u0010\u001c\u001a\f\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0018\u00010\u000b2\u0010\u0010\u0017\u001a\f\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0018\u00010\u000b8\u0004@BX\u0084\u000e¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR$\u0010!\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\t8\u0004@BX\u0084\u000e¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0016\u0010#\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010\u001eR\u0018\u0010'\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0017\u0010+\u001a\b\u0012\u0004\u0012\u00020\t0(8F¢\u0006\u0006\u001a\u0004\b)\u0010*¨\u0006,"}, d2 = {"Lkotlinx/coroutines/flow/internal/a;", "Lkotlinx/coroutines/flow/internal/c;", "S", "", "Lkotlinx/coroutines/internal/SynchronizedObject;", "<init>", "()V", "i", "()Lkotlinx/coroutines/flow/internal/c;", "", "size", "", "j", "(I)[Lkotlinx/coroutines/flow/internal/c;", "g", "slot", "", "l", "(Lkotlinx/coroutines/flow/internal/c;)V", "Lkotlin/Function1;", "block", "k", "(Lkotlin/jvm/functions/Function1;)V", "value", "a", "[Lkotlinx/coroutines/flow/internal/c;", "n", "()[Lkotlinx/coroutines/flow/internal/c;", "slots", "b", "I", "m", "()I", "nCollectors", "c", "nextIndex", "Lkotlinx/coroutines/flow/internal/a0;", "d", "Lkotlinx/coroutines/flow/internal/a0;", "_subscriptionCount", "Lkotlinx/coroutines/flow/x0;", "h", "()Lkotlinx/coroutines/flow/x0;", "subscriptionCount", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAbstractSharedFlow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AbstractSharedFlow.kt\nkotlinx/coroutines/flow/internal/AbstractSharedFlow\n+ 2 Synchronized.common.kt\nkotlinx/coroutines/internal/Synchronized_commonKt\n+ 3 Synchronized.kt\nkotlinx/coroutines/internal/SynchronizedKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,130:1\n27#2:131\n27#2:133\n27#2:136\n16#3:132\n16#3:134\n16#3:137\n1#4:135\n13346#5,2:138\n*S KotlinDebug\n*F\n+ 1 AbstractSharedFlow.kt\nkotlinx/coroutines/flow/internal/AbstractSharedFlow\n*L\n27#1:131\n42#1:133\n73#1:136\n27#1:132\n42#1:134\n73#1:137\n92#1:138,2\n*E\n"})
public abstract class a<S extends c<?>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.m
    private S[] f109815a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f109816b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f109817c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.m
    private a0 f109818d;

    @qd.l
    protected final S g() {
        S s10;
        a0 a0Var;
        synchronized (this) {
            try {
                S[] sArr = this.f109815a;
                if (sArr == null) {
                    sArr = (S[]) j(2);
                    this.f109815a = sArr;
                } else if (this.f109816b >= sArr.length) {
                    Object[] objArrCopyOf = Arrays.copyOf(sArr, sArr.length * 2);
                    Intrinsics.o(objArrCopyOf, "copyOf(...)");
                    this.f109815a = (S[]) ((c[]) objArrCopyOf);
                    sArr = (S[]) ((c[]) objArrCopyOf);
                }
                int i10 = this.f109817c;
                do {
                    s10 = sArr[i10];
                    if (s10 == null) {
                        s10 = (S) i();
                        sArr[i10] = s10;
                    }
                    i10++;
                    if (i10 >= sArr.length) {
                        i10 = 0;
                    }
                    Intrinsics.n(s10, "null cannot be cast to non-null type kotlinx.coroutines.flow.internal.AbstractSharedFlowSlot<kotlin.Any>");
                } while (!s10.a(this));
                this.f109817c = i10;
                this.f109816b++;
                a0Var = this.f109818d;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (a0Var != null) {
            a0Var.d0(1);
        }
        return s10;
    }

    @qd.l
    public final x0<Integer> h() {
        a0 a0Var;
        synchronized (this) {
            a0Var = this.f109818d;
            if (a0Var == null) {
                a0Var = new a0(this.f109816b);
                this.f109818d = a0Var;
            }
        }
        return a0Var;
    }

    @qd.l
    protected abstract S i();

    @qd.l
    protected abstract S[] j(int i10);

    protected final void k(@qd.l Function1<? super S, Unit> function1) {
        S[] sArr;
        if (this.f109816b == 0 || (sArr = this.f109815a) == null) {
            return;
        }
        for (S s10 : sArr) {
            if (s10 != null) {
                function1.invoke(s10);
            }
        }
    }

    protected final void l(@qd.l S s10) {
        a0 a0Var;
        int i10;
        Continuation<Unit>[] continuationArrB;
        synchronized (this) {
            try {
                int i11 = this.f109816b - 1;
                this.f109816b = i11;
                a0Var = this.f109818d;
                if (i11 == 0) {
                    this.f109817c = 0;
                }
                Intrinsics.n(s10, "null cannot be cast to non-null type kotlinx.coroutines.flow.internal.AbstractSharedFlowSlot<kotlin.Any>");
                continuationArrB = s10.b(this);
            } catch (Throwable th) {
                throw th;
            }
        }
        for (Continuation<Unit> continuation : continuationArrB) {
            if (continuation != null) {
                Result.Companion companion = Result.f107742b;
                continuation.resumeWith(Unit.f107790a);
            }
        }
        if (a0Var != null) {
            a0Var.d0(-1);
        }
    }

    protected final int m() {
        return this.f109816b;
    }

    @qd.m
    protected final S[] n() {
        return this.f109815a;
    }
}