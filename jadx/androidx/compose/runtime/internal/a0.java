package androidx.compose.runtime.internal;

import androidx.compose.runtime.k6;
import androidx.compose.runtime.m6;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ComposableLambda.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\u001a\u001f\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0017\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0017\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0007\u0010\u0006\u001a\u001d\u0010\u000b\u001a\u00020\n*\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\bH\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a/\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0014\u0010\u0015\u001a'\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0016\u0010\u0017\u001a'\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0018\u0010\u0019\"\u0014\u0010\u001b\u001a\u00020\u00008\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0003\u0010\u001a\"\u0014\u0010\u001c\u001a\u00020\u00008\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0014\u0010\u001a\"\u0014\u0010\u001e\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u001d¨\u0006\u001f"}, d2 = {"", "bits", "slot", "a", "(II)I", "g", "(I)I", "d", "Landroidx/compose/runtime/k6;", "other", "", "f", "(Landroidx/compose/runtime/k6;Landroidx/compose/runtime/k6;)Z", "Landroidx/compose/runtime/h0;", "composer", "key", "tracked", "", "block", "Landroidx/compose/runtime/internal/g;", "b", "(Landroidx/compose/runtime/h0;IZLjava/lang/Object;)Landroidx/compose/runtime/internal/g;", "c", "(IZLjava/lang/Object;)Landroidx/compose/runtime/internal/g;", "e", "(IZLjava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/internal/g;", "I", "SLOTS_PER_INT", "BITS_PER_SLOT", "Ljava/lang/Object;", "lambdaKey", "runtime"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nComposableLambda.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ComposableLambda.kt\nandroidx/compose/runtime/internal/ComposableLambdaKt\n+ 2 BitwiseOperators.kt\nandroidx/compose/runtime/BitwiseOperatorsKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1374:1\n31#2:1375\n1047#3,6:1376\n1#4:1382\n*S KotlinDebug\n*F\n+ 1 ComposableLambda.kt\nandroidx/compose/runtime/internal/ComposableLambdaKt\n*L\n1346#1:1375\n1373#1:1376,6\n*E\n"})
public final class a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f30497a = 10;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f30498b = 3;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private static final Object f30499c = new Object();

    public static final int a(int i10, int i11) {
        return i10 << (((i11 % 10) * 3) + 1);
    }

    @qd.l
    @androidx.compose.runtime.b0
    public static final g b(@qd.l androidx.compose.runtime.h0 h0Var, int i10, boolean z10, @qd.l Object obj) {
        z zVar;
        h0Var.v0(Integer.rotateLeft(i10, 1), f30499c);
        Object objR0 = h0Var.r0();
        if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
            zVar = new z(i10, z10, obj);
            h0Var.h0(zVar);
        } else {
            Intrinsics.n(objR0, "null cannot be cast to non-null type androidx.compose.runtime.internal.ComposableLambdaImpl");
            zVar = (z) objR0;
            zVar.H0(obj);
        }
        h0Var.E0();
        return zVar;
    }

    @qd.l
    @androidx.compose.runtime.b0
    public static final g c(int i10, boolean z10, @qd.l Object obj) {
        return new z(i10, z10, obj);
    }

    public static final int d(int i10) {
        return a(2, i10);
    }

    @k0(endOffset = 35456, key = -1573003438, startOffset = 35283)
    @qd.l
    @androidx.compose.runtime.b0
    @androidx.compose.runtime.q
    public static final g e(int i10, boolean z10, @qd.l Object obj, @qd.m androidx.compose.runtime.h0 h0Var, int i11) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-1573003438, i11, -1, "androidx.compose.runtime.internal.rememberComposableLambda (ComposableLambda.kt:1372)");
        }
        Object objR0 = h0Var.r0();
        if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
            objR0 = new z(i10, z10, obj);
            h0Var.h0(objR0);
        }
        z zVar = (z) objR0;
        zVar.H0(obj);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return zVar;
    }

    public static final boolean f(@qd.m k6 k6Var, @qd.l k6 k6Var2) {
        if (k6Var == null) {
            return true;
        }
        if (!(k6Var instanceof m6) || !(k6Var2 instanceof m6)) {
            return false;
        }
        m6 m6Var = (m6) k6Var;
        return !m6Var.y() || k6Var.equals(k6Var2) || Intrinsics.g(m6Var.i(), ((m6) k6Var2).i());
    }

    public static final int g(int i10) {
        return a(1, i10);
    }
}