package androidx.compose.runtime.internal;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* JADX INFO: compiled from: Expect.jvmAndAndroid.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a*\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0011\u0010\u0005\u001a\r\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0002\b\u0004H\u0000¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Landroidx/compose/runtime/h0;", "composer", "Lkotlin/Function0;", "", "Landroidx/compose/runtime/q;", "composable", "a", "(Landroidx/compose/runtime/h0;Lkotlin/jvm/functions/Function2;)V", "runtime"}, k = 2, mv = {2, 1, 0}, xi = 48)
@JvmName(name = "Expect_jvmKt")
public final class j0 {
    public static final void a(@qd.l androidx.compose.runtime.h0 h0Var, @qd.l Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2) {
        Intrinsics.n(function2, "null cannot be cast to non-null type kotlin.Function2<androidx.compose.runtime.Composer, kotlin.Int, kotlin.Unit>");
        TypeIntrinsics.q(function2, 2);
        function2.invoke(h0Var, 1);
    }
}