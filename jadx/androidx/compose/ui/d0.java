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
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\b\u0003\u0018\u00002\u00020\u0001Bd\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\u0017\u0010\f\u001a\u0013\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0002\b\u000b\u0012\u001c\u0010\u000f\u001a\u0018\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\b¢\u0006\u0002\b\u000e¢\u0006\u0002\b\u000b¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0004H\u0096\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\u001eR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001d\u001a\u0004\b\u001f\u0010\u001eR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b \u0010\u001d\u001a\u0004\b \u0010\u001e¨\u0006!"}, d2 = {"Landroidx/compose/ui/d0;", "Landroidx/compose/ui/m;", "", "fqName", "", "key1", "key2", "key3", "Lkotlin/Function1;", "Landroidx/compose/ui/platform/n2;", "", "Lkotlin/ExtensionFunctionType;", "inspectorInfo", "Landroidx/compose/ui/g0;", "Landroidx/compose/runtime/q;", "factory", "<init>", "(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "e", "Ljava/lang/String;", "()Ljava/lang/String;", "f", "Ljava/lang/Object;", "()Ljava/lang/Object;", "g", "h", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class d0 extends m {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final String f31832e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.m
    private final Object f31833f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.m
    private final Object f31834g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.m
    private final Object f31835h;

    public d0(@qd.l String str, @qd.m Object obj, @qd.m Object obj2, @qd.m Object obj3, @qd.l Function1<? super n2, Unit> function1, @qd.l Function3<? super g0, ? super androidx.compose.runtime.h0, ? super Integer, ? extends g0> function3) {
        super(function1, function3);
        this.f31832e = str;
        this.f31833f = obj;
        this.f31834g = obj2;
        this.f31835h = obj3;
    }

    @qd.l
    public final String e() {
        return this.f31832e;
    }

    public boolean equals(@qd.m Object obj) {
        if (!(obj instanceof d0)) {
            return false;
        }
        d0 d0Var = (d0) obj;
        return Intrinsics.g(this.f31832e, d0Var.f31832e) && Intrinsics.g(this.f31833f, d0Var.f31833f) && Intrinsics.g(this.f31834g, d0Var.f31834g) && Intrinsics.g(this.f31835h, d0Var.f31835h);
    }

    @qd.m
    public final Object f() {
        return this.f31833f;
    }

    @qd.m
    public final Object g() {
        return this.f31834g;
    }

    @qd.m
    public final Object h() {
        return this.f31835h;
    }

    public int hashCode() {
        int iHashCode = this.f31832e.hashCode() * 31;
        Object obj = this.f31833f;
        int iHashCode2 = (iHashCode + (obj != null ? obj.hashCode() : 0)) * 31;
        Object obj2 = this.f31834g;
        int iHashCode3 = (iHashCode2 + (obj2 != null ? obj2.hashCode() : 0)) * 31;
        Object obj3 = this.f31835h;
        return iHashCode3 + (obj3 != null ? obj3.hashCode() : 0);
    }
}