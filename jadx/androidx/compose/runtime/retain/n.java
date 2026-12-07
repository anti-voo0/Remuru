package androidx.compose.runtime.retain;

import androidx.compose.runtime.h0;
import androidx.compose.runtime.internal.k0;
import androidx.compose.runtime.j0;
import androidx.compose.runtime.y1;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Retain.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a(\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u00012\u000e\b\b\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0087\b¢\u0006\u0004\b\u0003\u0010\u0004\u001a@\u0010\b\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u00012\u0016\u0010\u0007\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00060\u0005\"\u0004\u0018\u00010\u00062\u000e\b\b\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0087\b¢\u0006\u0004\b\b\u0010\t\u001a+\u0010\f\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u000b\u001a\u00020\n2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0001¢\u0006\u0004\b\f\u0010\r\u001aC\u0010\u000e\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u000b\u001a\u00020\n2\u0016\u0010\u0007\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00060\u0005\"\u0004\u0018\u00010\u00062\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0001¢\u0006\u0004\b\u000e\u0010\u000f\u001a+\u0010\u0012\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0011\u001a\u00020\u00102\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0003¢\u0006\u0004\b\u0012\u0010\u0013\"\u0014\u0010\u0016\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"T", "Lkotlin/Function0;", "calculation", "d", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/h0;I)Ljava/lang/Object;", "", "", "keys", "e", "([Ljava/lang/Object;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/h0;I)Ljava/lang/Object;", "", "typeHash", "b", "(ILkotlin/jvm/functions/Function0;Landroidx/compose/runtime/h0;I)Ljava/lang/Object;", "c", "(I[Ljava/lang/Object;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/h0;I)Ljava/lang/Object;", "Landroidx/compose/runtime/retain/l;", "key", "f", "(Landroidx/compose/runtime/retain/l;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/h0;I)Ljava/lang/Object;", "a", "Ljava/lang/Object;", "RetainedValuesStoreMissingValue", "runtime-retain"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRetain.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Retain.kt\nandroidx/compose/runtime/retain/RetainKt\n+ 2 ClassHash.jvmAndAndroid.kt\nandroidx/compose/runtime/retain/ClassHash_jvmKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,285:1\n23#2:286\n23#2:287\n75#3:288\n1047#4,6:289\n1047#4,6:295\n*S KotlinDebug\n*F\n+ 1 Retain.kt\nandroidx/compose/runtime/retain/RetainKt\n*L\n100#1:286\n191#1:287\n224#1:288\n226#1:289,6\n251#1:295,6\n*E\n"})
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final Object f31075a = new Object();

    public static Unit a(y yVar, z zVar) {
        yVar.d(zVar);
        return Unit.f107790a;
    }

    @k0(endOffset = 11462, key = 663053747, startOffset = 11160)
    @androidx.compose.runtime.q
    @PublishedApi
    public static final <T> T b(int i10, @qd.l Function0<? extends T> function0, @qd.m h0 h0Var, int i11) {
        if (j0.G()) {
            j0.Q(663053747, i11, -1, "androidx.compose.runtime.retain.retain (Retain.kt:195)");
        }
        T t10 = (T) f(new l(null, androidx.compose.runtime.a0.l(h0Var, 0), i10), function0, h0Var, i11 & org.objectweb.asm.w.Y1);
        if (j0.G()) {
            j0.P();
        }
        return t10;
    }

    @k0(endOffset = 11820, key = 2119413254, startOffset = 11499)
    @androidx.compose.runtime.q
    @PublishedApi
    public static final <T> T c(int i10, @qd.l Object[] objArr, @qd.l Function0<? extends T> function0, @qd.m h0 h0Var, int i11) {
        if (j0.G()) {
            j0.Q(2119413254, i11, -1, "androidx.compose.runtime.retain.retain (Retain.kt:209)");
        }
        T t10 = (T) f(new l(objArr, androidx.compose.runtime.a0.l(h0Var, 0), i10), function0, h0Var, (i11 >> 3) & org.objectweb.asm.w.Y1);
        if (j0.G()) {
            j0.P();
        }
        return t10;
    }

    @k0(endOffset = 5469, key = -1709446474, startOffset = 5337)
    @androidx.compose.runtime.q
    public static final <T> T d(Function0<? extends T> function0, h0 h0Var, int i10) {
        Intrinsics.P();
        throw null;
    }

    @k0(endOffset = 11123, key = 1675961545, startOffset = 10959)
    @androidx.compose.runtime.q
    public static final <T> T e(Object[] objArr, Function0<? extends T> function0, h0 h0Var, int i10) {
        Intrinsics.P();
        throw null;
    }

    @k0(endOffset = 12962, key = 583113279, startOffset = 11842)
    @androidx.compose.runtime.q
    private static final <T> T f(l lVar, Function0<? extends T> function0, h0 h0Var, int i10) {
        if (j0.G()) {
            j0.Q(583113279, i10, -1, "androidx.compose.runtime.retain.retainImpl (Retain.kt:222)");
        }
        final z zVar = (z) h0Var.f0(e.f());
        boolean z10 = (((i10 & 14) ^ 6) > 4 && h0Var.M(lVar)) || (i10 & 6) == 4;
        Object objR0 = h0Var.r0();
        if (z10 || objR0 == h0.f30440a.a()) {
            Object obj = f31075a;
            Object objC = zVar.c(lVar, obj);
            objR0 = objC != obj ? new y(lVar, objC, zVar, false) : new y(lVar, function0.invoke(), zVar, true);
            h0Var.h0(objR0);
        }
        final y yVar = (y) objR0;
        if (yVar.b() != zVar) {
            h0Var.N(-1614000612);
            boolean zT0 = h0Var.t0(yVar) | h0Var.t0(zVar);
            Object objR02 = h0Var.r0();
            if (zT0 || objR02 == h0.f30440a.a()) {
                objR02 = new Function0() { // from class: androidx.compose.runtime.retain.m
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        yVar.d(zVar);
                        return Unit.f107790a;
                    }
                };
                h0Var.h0(objR02);
            }
            y1.m((Function0) objR02, h0Var, 0);
            h0Var.J();
        } else {
            h0Var.N(-1613932381);
            h0Var.J();
        }
        T t10 = (T) yVar.c();
        if (j0.G()) {
            j0.P();
        }
        return t10;
    }

    private static final Unit g(y yVar, z zVar) {
        yVar.d(zVar);
        return Unit.f107790a;
    }
}