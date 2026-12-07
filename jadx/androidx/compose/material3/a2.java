package androidx.compose.material3;

import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: AppBarRow.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007JA\u0010\u0011\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0011\u0010\f\u001a\r\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0002\b\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0096\u0001¢\u0006\u0004\b\u0011\u0010\u0012JO\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u000f2\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\t0\u00142\u0011\u0010\f\u001a\r\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0002\b\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0096\u0001¢\u0006\u0004\b\u0016\u0010\u0017J<\u0010\u001b\u001a\u00020\t2\u0011\u0010\u0018\u001a\r\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0002\b\u000b2\u0017\u0010\u001a\u001a\u0013\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\t0\u0014¢\u0006\u0002\b\u000bH\u0096\u0001¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0014\u0010#\u001a\u00020!8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u001d\u0010\"R\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020%0$8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b&\u0010'¨\u0006)"}, d2 = {"Landroidx/compose/material3/a2;", "Landroidx/compose/material3/z1;", "Landroidx/compose/material3/b2;", "Landroidx/compose/material3/d0;", "Landroidx/compose/material3/c2;", "impl", "<init>", "(Landroidx/compose/material3/c2;)V", "Lkotlin/Function0;", "", "onClick", "Landroidx/compose/runtime/q;", "icon", "", "label", "", "enabled", "f", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Ljava/lang/String;Z)V", "checked", "Lkotlin/Function1;", "onCheckedChange", "c", "(ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Ljava/lang/String;Z)V", "appbarContent", "Landroidx/compose/material3/q1;", "menuContent", "g", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;)V", "a", "Landroidx/compose/material3/c2;", "h", "()Landroidx/compose/material3/c2;", "", "()I", "itemsCount", "", "Landroidx/compose/material3/c0;", "d", "()Ljava/util/List;", "items", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class a2 implements z1, b2, d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final c2 f20143a;

    public a2(@qd.l c2 c2Var) {
        this.f20143a = c2Var;
    }

    @Override // androidx.compose.material3.d0
    public int a() {
        return this.f20143a.a();
    }

    @Override // androidx.compose.material3.b2
    public void c(boolean z10, @qd.l Function1<? super Boolean, Unit> function1, @qd.l Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.l String str, boolean z11) {
        this.f20143a.c(z10, function1, function2, str, z11);
    }

    @Override // androidx.compose.material3.d0
    @qd.l
    public List<c0> d() {
        return this.f20143a.d();
    }

    @Override // androidx.compose.material3.b2
    public void f(@qd.l Function0<Unit> function0, @qd.l Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.l String str, boolean z10) {
        this.f20143a.f(function0, function2, str, z10);
    }

    @Override // androidx.compose.material3.b2
    public void g(@qd.l Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.l Function3<? super q1, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3) {
        this.f20143a.g(function2, function3);
    }

    @qd.l
    public final c2 h() {
        return this.f20143a;
    }
}