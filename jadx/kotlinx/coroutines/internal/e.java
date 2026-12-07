package kotlinx.coroutines.internal;

import com.google.common.util.concurrent.x2;
import java.util.concurrent.atomic.AtomicIntegerArray;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ConcurrentLinkedList.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\u001ai\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\t\"\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0000*\u00028\u00002\u0006\u0010\u0003\u001a\u00020\u000226\u0010\b\u001a2\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0003\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00028\u00000\u0004H\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a#\u0010\u000e\u001a\u00028\u0000\"\u000e\b\u0000\u0010\r*\b\u0012\u0004\u0012\u00028\u00000\f*\u00028\u0000H\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a?\u0010\u0017\u001a\u00020\u0015*\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00112!\u0010\u0016\u001a\u001d\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00020\u00150\u0013H\u0082\b¢\u0006\u0004\b\u0017\u0010\u0018\"\u0014\u0010\u001b\u001a\u00020\u00118\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a\"\u0014\u0010\u001f\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"Lkotlinx/coroutines/internal/u0;", "S", "", "id", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "prev", "createNewSegment", "Lkotlinx/coroutines/internal/v0;", "g", "(Lkotlinx/coroutines/internal/u0;JLkotlin/jvm/functions/Function2;)Ljava/lang/Object;", "Lkotlinx/coroutines/internal/f;", "N", "d", "(Lkotlinx/coroutines/internal/f;)Lkotlinx/coroutines/internal/f;", "Lkotlinx/atomicfu/AtomicInt;", "", "delta", "Lkotlin/Function1;", "cur", "", "condition", "addConditionally", "(Lkotlinx/atomicfu/AtomicInt;ILkotlin/jvm/functions/Function1;)Z", "a", "I", "POINTERS_SHIFT", "Lkotlinx/coroutines/internal/x0;", "b", "Lkotlinx/coroutines/internal/x0;", "CLOSED", "kotlinx-coroutines-core"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nConcurrentLinkedList.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConcurrentLinkedList.kt\nkotlinx/coroutines/internal/ConcurrentLinkedListKt\n+ 2 ConcurrentLinkedList.kt\nkotlinx/coroutines/internal/ConcurrentLinkedListNode\n*L\n1#1,265:1\n42#1,8:280\n103#2,7:266\n103#2,7:273\n*S KotlinDebug\n*F\n+ 1 ConcurrentLinkedList.kt\nkotlinx/coroutines/internal/ConcurrentLinkedListKt\n*L\n70#1:280,8\n23#1:266,7\n81#1:273,7\n*E\n"})
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f110409a = 16;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private static final x0 f110410b = new x0("CLOSED");

    private static final /* synthetic */ boolean b(Object obj, AtomicIntegerFieldUpdater atomicIntegerFieldUpdater, int i10, Function1<? super Integer, Boolean> function1) {
        int i11;
        do {
            i11 = atomicIntegerFieldUpdater.get(obj);
            if (!((Boolean) function1.invoke(Integer.valueOf(i11))).booleanValue()) {
                return false;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(obj, i11, i11 + i10));
        return true;
    }

    private static final /* synthetic */ boolean c(AtomicIntegerArray atomicIntegerArray, int i10, int i11, Function1<? super Integer, Boolean> function1) {
        int i12;
        do {
            i12 = atomicIntegerArray.get(i10);
            if (!((Boolean) function1.invoke(Integer.valueOf(i12))).booleanValue()) {
                return false;
            }
        } while (!atomicIntegerArray.compareAndSet(i10, i12, i12 + i11));
        return true;
    }

    @qd.l
    public static final <N extends f<N>> N d(@qd.l N n10) {
        while (true) {
            Object objA = f.a(n10);
            if (objA == f110410b) {
                return n10;
            }
            f fVar = (f) objA;
            if (fVar != null) {
                n10 = (N) fVar;
            } else if (n10.o()) {
                return n10;
            }
        }
    }

    public static final /* synthetic */ <S extends u0<S>> Object e(Object obj, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, long j10, S s10, Function2<? super Long, ? super S, ? extends S> function2) {
        while (true) {
            Object objG = g(s10, j10, function2);
            if (v0.h(objG)) {
                return objG;
            }
            u0 u0VarF = v0.f(objG);
            while (true) {
                u0 u0Var = (u0) atomicReferenceFieldUpdater.get(obj);
                if (u0Var.f110494c >= u0VarF.f110494c) {
                    return objG;
                }
                if (!u0VarF.C()) {
                    break;
                }
                if (androidx.concurrent.futures.c.a(atomicReferenceFieldUpdater, obj, u0Var, u0VarF)) {
                    if (u0Var.v()) {
                        u0Var.q();
                    }
                    return objG;
                }
                if (u0VarF.v()) {
                    u0VarF.q();
                }
            }
        }
    }

    public static final /* synthetic */ <S extends u0<S>> Object f(AtomicReferenceArray atomicReferenceArray, int i10, long j10, S s10, Function2<? super Long, ? super S, ? extends S> function2) {
        while (true) {
            Object objG = g(s10, j10, function2);
            if (v0.h(objG)) {
                return objG;
            }
            u0 u0VarF = v0.f(objG);
            while (true) {
                u0 u0Var = (u0) atomicReferenceArray.get(i10);
                if (u0Var.f110494c >= u0VarF.f110494c) {
                    return objG;
                }
                if (!u0VarF.C()) {
                    break;
                }
                if (x2.a(atomicReferenceArray, i10, u0Var, u0VarF)) {
                    if (u0Var.v()) {
                        u0Var.q();
                    }
                    return objG;
                }
                if (u0VarF.v()) {
                    u0VarF.q();
                }
            }
        }
    }

    @qd.l
    public static final <S extends u0<S>> Object g(@qd.l S s10, long j10, @qd.l Function2<? super Long, ? super S, ? extends S> function2) {
        while (true) {
            if (s10.f110494c >= j10 && !s10.m()) {
                return s10;
            }
            Object objA = f.a(s10);
            x0 x0Var = f110410b;
            if (objA == x0Var) {
                return x0Var;
            }
            u0 u0Var = (u0) ((f) objA);
            if (u0Var == null) {
                u0Var = (u0) function2.invoke(Long.valueOf(s10.f110494c + 1), s10);
                if (s10.t(u0Var)) {
                    if (s10.m()) {
                        s10.q();
                    }
                }
            }
            s10 = (S) u0Var;
        }
    }

    public static final /* synthetic */ <S extends u0<S>> boolean j(Object obj, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, S s10) {
        while (true) {
            u0 u0Var = (u0) atomicReferenceFieldUpdater.get(obj);
            if (u0Var.f110494c >= s10.f110494c) {
                return true;
            }
            if (!s10.C()) {
                return false;
            }
            if (androidx.concurrent.futures.c.a(atomicReferenceFieldUpdater, obj, u0Var, s10)) {
                if (u0Var.v()) {
                    u0Var.q();
                }
                return true;
            }
            if (s10.v()) {
                s10.q();
            }
        }
    }

    public static final /* synthetic */ <S extends u0<S>> boolean k(AtomicReferenceArray atomicReferenceArray, int i10, S s10) {
        while (true) {
            u0 u0Var = (u0) atomicReferenceArray.get(i10);
            if (u0Var.f110494c >= s10.f110494c) {
                return true;
            }
            if (!s10.C()) {
                return false;
            }
            if (x2.a(atomicReferenceArray, i10, u0Var, s10)) {
                if (u0Var.v()) {
                    u0Var.q();
                }
                return true;
            }
            if (s10.v()) {
                s10.q();
            }
        }
    }
}