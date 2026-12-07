package androidx.compose.runtime.internal;

import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ComposableLambdaN.jvmAndAndroid.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a7\u0010\n\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a/\u0010\f\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\f\u0010\r\u001a/\u0010\u000e\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Landroidx/compose/runtime/h0;", "composer", "", "key", "", "tracked", "arity", "", "block", "Landroidx/compose/runtime/internal/b0;", "a", "(Landroidx/compose/runtime/h0;IZILjava/lang/Object;)Landroidx/compose/runtime/internal/b0;", "c", "(IZILjava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/internal/b0;", "b", "(IZILjava/lang/Object;)Landroidx/compose/runtime/internal/b0;", "runtime"}, k = 2, mv = {2, 1, 0}, xi = 48)
@JvmName(name = "ComposableLambdaN_jvmKt")
@SourceDebugExtension({"SMAP\nComposableLambdaN.jvmAndAndroid.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ComposableLambdaN.jvmAndAndroid.kt\nandroidx/compose/runtime/internal/ComposableLambdaN_jvmKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,182:1\n1047#2,6:183\n1#3:189\n*S KotlinDebug\n*F\n+ 1 ComposableLambdaN.jvmAndAndroid.kt\nandroidx/compose/runtime/internal/ComposableLambdaN_jvmKt\n*L\n172#1:183,6\n*E\n"})
public final class e0 {
    @qd.l
    @androidx.compose.runtime.b0
    public static final b0 a(@qd.l androidx.compose.runtime.h0 h0Var, int i10, boolean z10, int i11, @qd.l Object obj) {
        d0 d0Var;
        h0Var.q0(i10);
        Object objR0 = h0Var.r0();
        if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
            d0Var = new d0(i10, z10, i11);
            h0Var.h0(d0Var);
        } else {
            Intrinsics.n(objR0, "null cannot be cast to non-null type androidx.compose.runtime.internal.ComposableLambdaNImpl");
            d0Var = (d0) objR0;
        }
        d0Var.n(obj);
        h0Var.F0();
        return d0Var;
    }

    @qd.l
    @androidx.compose.runtime.b0
    public static final b0 b(int i10, boolean z10, int i11, @qd.l Object obj) {
        d0 d0Var = new d0(i10, z10, i11);
        d0Var.n(obj);
        return d0Var;
    }

    @k0(endOffset = 5798, key = -1441426514, startOffset = 5591)
    @qd.l
    @androidx.compose.runtime.b0
    @androidx.compose.runtime.q
    public static final b0 c(int i10, boolean z10, int i11, @qd.l Object obj, @qd.m androidx.compose.runtime.h0 h0Var, int i12) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-1441426514, i12, -1, "androidx.compose.runtime.internal.rememberComposableLambdaN (ComposableLambdaN.jvmAndAndroid.kt:171)");
        }
        Object objR0 = h0Var.r0();
        if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
            objR0 = new d0(i10, z10, i11);
            h0Var.h0(objR0);
        }
        d0 d0Var = (d0) objR0;
        d0Var.n(obj);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return d0Var;
    }
}