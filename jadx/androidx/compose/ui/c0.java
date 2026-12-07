package androidx.compose.ui;

import androidx.compose.runtime.a9;
import androidx.compose.ui.platform.n2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ComposedModifier.kt */
/* JADX INFO: loaded from: classes2.dex */
@a9
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\b\u0003\u0018\u00002\u00020\u0001BZ\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\u0017\u0010\u000b\u001a\u0013\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0002\b\n\u0012\u001c\u0010\u000e\u001a\u0018\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u0007¢\u0006\u0002\b\r¢\u0006\u0002\b\n¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0004H\u0096\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u001dR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001c\u001a\u0004\b\u001e\u0010\u001d¨\u0006\u001f"}, d2 = {"Landroidx/compose/ui/c0;", "Landroidx/compose/ui/m;", "", "fqName", "", "key1", "key2", "Lkotlin/Function1;", "Landroidx/compose/ui/platform/n2;", "", "Lkotlin/ExtensionFunctionType;", "inspectorInfo", "Landroidx/compose/ui/g0;", "Landroidx/compose/runtime/q;", "factory", "<init>", "(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "e", "Ljava/lang/String;", "()Ljava/lang/String;", "f", "Ljava/lang/Object;", "()Ljava/lang/Object;", "g", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class c0 extends m {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final String f31790e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.m
    private final Object f31791f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.m
    private final Object f31792g;

    public c0(@qd.l String str, @qd.m Object obj, @qd.m Object obj2, @qd.l Function1<? super n2, Unit> function1, @qd.l Function3<? super g0, ? super androidx.compose.runtime.h0, ? super Integer, ? extends g0> function3) {
        super(function1, function3);
        this.f31790e = str;
        this.f31791f = obj;
        this.f31792g = obj2;
    }

    @qd.l
    public final String e() {
        return this.f31790e;
    }

    public boolean equals(@qd.m Object obj) {
        if (!(obj instanceof c0)) {
            return false;
        }
        c0 c0Var = (c0) obj;
        return Intrinsics.g(this.f31790e, c0Var.f31790e) && Intrinsics.g(this.f31791f, c0Var.f31791f) && Intrinsics.g(this.f31792g, c0Var.f31792g);
    }

    @qd.m
    public final Object f() {
        return this.f31791f;
    }

    @qd.m
    public final Object g() {
        return this.f31792g;
    }

    public int hashCode() {
        int iHashCode = this.f31790e.hashCode() * 31;
        Object obj = this.f31791f;
        int iHashCode2 = (iHashCode + (obj != null ? obj.hashCode() : 0)) * 31;
        Object obj2 = this.f31792g;
        return iHashCode2 + (obj2 != null ? obj2.hashCode() : 0);
    }
}