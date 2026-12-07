package androidx.compose.ui.node;

import androidx.collection.y2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: DepthSortedSet.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0010\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0007¢\u0006\u0004\b\u0010\u0010\fJ\r\u0010\u0011\u001a\u00020\u0007¢\u0006\u0004\b\u0011\u0010\u0012J&\u0010\u0015\u001a\u00020\r2\u0014\b\u0004\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\r0\u0013H\u0086\b¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002H\u0086\b¢\u0006\u0004\b\u0019\u0010\u0018J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u001dR\u001e\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u001eR\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00070 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010!¨\u0006#"}, d2 = {"Landroidx/compose/ui/node/n;", "", "", "extraAssertions", "<init>", "(Z)V", "Landroidx/collection/m2;", "Landroidx/compose/ui/node/l0;", "h", "()Landroidx/collection/m2;", "node", "b", "(Landroidx/compose/ui/node/l0;)Z", "", "a", "(Landroidx/compose/ui/node/l0;)V", "g", "e", "()Landroidx/compose/ui/node/l0;", "Lkotlin/Function1;", "block", "f", "(Lkotlin/jvm/functions/Function1;)V", "c", "()Z", "d", "", "toString", "()Ljava/lang/String;", "Z", "Landroidx/collection/m2;", "mapOfOriginalDepth", "Landroidx/compose/ui/node/n2;", "Landroidx/compose/ui/node/n2;", "set", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nDepthSortedSet.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DepthSortedSet.kt\nandroidx/compose/ui/node/DepthSortedSet\n+ 2 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n+ 3 ObjectIntMap.kt\nandroidx/collection/ObjectIntMap\n*L\n1#1,265:1\n107#1:287\n57#2,4:266\n57#2,4:270\n57#2,4:274\n57#2,4:278\n57#2,4:283\n438#3:282\n*S KotlinDebug\n*F\n+ 1 DepthSortedSet.kt\nandroidx/compose/ui/node/DepthSortedSet\n*L\n99#1:287\n55#1:266,4\n63#1:270,4\n70#1:274,4\n77#1:278,4\n84#1:283,4\n81#1:282\n*E\n"})
public final class n {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f34727d = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f34728a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private androidx.collection.m2<l0> f34729b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final n2<l0> f34730c = new n2<>(o.f34738a);

    public n(boolean z10) {
        this.f34728a = z10;
    }

    private final androidx.collection.m2<l0> h() {
        if (this.f34729b == null) {
            this.f34729b = y2.d();
        }
        androidx.collection.m2<l0> m2Var = this.f34729b;
        Intrinsics.m(m2Var);
        return m2Var;
    }

    public final void a(@qd.l l0 l0Var) {
        if (!l0Var.z()) {
            u0.a.i("DepthSortedSet.add called on an unattached node");
        }
        if (this.f34728a) {
            androidx.collection.m2<l0> m2VarH = h();
            int iR = m2VarH.r(l0Var, Integer.MAX_VALUE);
            if (iR == Integer.MAX_VALUE) {
                m2VarH.l0(l0Var, l0Var.d0());
            } else {
                if (!(iR == l0Var.d0())) {
                    u0.a.i("invalid node depth");
                }
            }
        }
        this.f34730c.add(l0Var);
    }

    public final boolean b(@qd.l l0 l0Var) {
        boolean zContains = this.f34730c.contains(l0Var);
        if (this.f34728a) {
            if (!(zContains == h().e(l0Var))) {
                u0.a.i("inconsistency in TreeSet");
            }
        }
        return zContains;
    }

    public final boolean c() {
        return this.f34730c.isEmpty();
    }

    public final boolean d() {
        return !this.f34730c.isEmpty();
    }

    @qd.l
    public final l0 e() {
        l0 l0VarFirst = this.f34730c.first();
        g(l0VarFirst);
        return l0VarFirst;
    }

    public final void f(@qd.l Function1<? super l0, Unit> function1) {
        while (!this.f34730c.isEmpty()) {
            function1.invoke(e());
        }
    }

    public final boolean g(@qd.l l0 l0Var) {
        if (!l0Var.z()) {
            u0.a.i("DepthSortedSet.remove called on an unattached node");
        }
        boolean zRemove = this.f34730c.remove(l0Var);
        if (this.f34728a) {
            androidx.collection.m2<l0> m2VarH = h();
            if (m2VarH.e(l0Var)) {
                int iN = m2VarH.n(l0Var);
                m2VarH.g0(l0Var);
                if (!(iN == (zRemove ? l0Var.d0() : Integer.MAX_VALUE))) {
                    u0.a.i("invalid node depth");
                }
            }
        }
        return zRemove;
    }

    @qd.l
    public String toString() {
        return this.f34730c.toString();
    }
}