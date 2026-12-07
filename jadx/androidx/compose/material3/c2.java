package androidx.compose.material3;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: AppBarDsl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J@\u0010\u000e\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0011\u0010\t\u001a\r\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\b\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJN\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\f2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00060\u00112\u0011\u0010\t\u001a\r\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\b\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J;\u0010\u0018\u001a\u00020\u00062\u0011\u0010\u0015\u001a\r\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\b\b2\u0017\u0010\u0017\u001a\u0013\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00060\u0011¢\u0006\u0002\b\bH\u0016¢\u0006\u0004\b\u0018\u0010\u0019R \u0010 \u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0014\u0010#\u001a\u00020!8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\"¨\u0006$"}, d2 = {"Landroidx/compose/material3/c2;", "Landroidx/compose/material3/b2;", "Landroidx/compose/material3/d0;", "<init>", "()V", "Lkotlin/Function0;", "", "onClick", "Landroidx/compose/runtime/q;", "icon", "", "label", "", "enabled", "f", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Ljava/lang/String;Z)V", "checked", "Lkotlin/Function1;", "onCheckedChange", "c", "(ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Ljava/lang/String;Z)V", "appbarContent", "Landroidx/compose/material3/q1;", "menuContent", "g", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;)V", "", "Landroidx/compose/material3/c0;", "a", "Ljava/util/List;", "d", "()Ljava/util/List;", "items", "", "()I", "itemsCount", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
public final class c2 implements b2, d0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f20717b = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final List<c0> f20718a = new ArrayList();

    @Override // androidx.compose.material3.d0
    public int a() {
        return this.f20718a.size();
    }

    @Override // androidx.compose.material3.b2
    public void c(boolean z10, @qd.l Function1<? super Boolean, Unit> function1, @qd.l Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.l String str, boolean z11) {
        this.f20718a.add(new q80(z10, function1, function2, z11, str));
    }

    @Override // androidx.compose.material3.d0
    @qd.l
    public List<c0> d() {
        return this.f20718a;
    }

    @Override // androidx.compose.material3.b2
    public void f(@qd.l Function0<Unit> function0, @qd.l Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.l String str, boolean z10) {
        this.f20718a.add(new e6(function0, function2, z10, str));
    }

    @Override // androidx.compose.material3.b2
    public void g(@qd.l Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.l Function3<? super q1, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3) {
        this.f20718a.add(new i7(function2, function3));
    }
}