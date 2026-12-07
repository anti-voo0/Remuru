package androidx.compose.ui;

import androidx.compose.runtime.a9;
import androidx.compose.ui.platform.n2;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ComposedModifier.kt */
/* JADX INFO: loaded from: classes2.dex */
@a9
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0003\u0018\u00002\u00020\u0001BX\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0010\u0010\u0006\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00050\u0004\u0012\u0017\u0010\u000b\u001a\u0013\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0002\b\n\u0012\u001c\u0010\u000e\u001a\u0018\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u0007¢\u0006\u0002\b\r¢\u0006\u0002\b\n¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0005H\u0096\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR!\u0010\u0006\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u001d¨\u0006\u001e"}, d2 = {"Landroidx/compose/ui/e0;", "Landroidx/compose/ui/m;", "", "fqName", "", "", "keys", "Lkotlin/Function1;", "Landroidx/compose/ui/platform/n2;", "", "Lkotlin/ExtensionFunctionType;", "inspectorInfo", "Landroidx/compose/ui/g0;", "Landroidx/compose/runtime/q;", "factory", "<init>", "(Ljava/lang/String;[Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "e", "Ljava/lang/String;", "()Ljava/lang/String;", "f", "[Ljava/lang/Object;", "()[Ljava/lang/Object;", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class e0 extends m {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final String f32007e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final Object[] f32008f;

    public e0(@qd.l String str, @qd.l Object[] objArr, @qd.l Function1<? super n2, Unit> function1, @qd.l Function3<? super g0, ? super androidx.compose.runtime.h0, ? super Integer, ? extends g0> function3) {
        super(function1, function3);
        this.f32007e = str;
        this.f32008f = objArr;
    }

    @qd.l
    public final String e() {
        return this.f32007e;
    }

    public boolean equals(@qd.m Object obj) {
        if (!(obj instanceof e0)) {
            return false;
        }
        e0 e0Var = (e0) obj;
        return Intrinsics.g(this.f32007e, e0Var.f32007e) && Arrays.equals(this.f32008f, e0Var.f32008f);
    }

    @qd.l
    public final Object[] f() {
        return this.f32008f;
    }

    public int hashCode() {
        return Arrays.hashCode(this.f32008f) + (this.f32007e.hashCode() * 31);
    }
}