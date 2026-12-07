package androidx.paging;

import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PagingLiveData.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a;\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u0002\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u00022\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007\u001a;\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u0002\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u00022\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000b\u001a;\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u0002\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u00022\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000f\"A\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00030\u0002\"\b\b\u0000\u0010\u0010*\u00020\u0000\"\b\b\u0001\u0010\u0011*\u00020\u0000*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00128F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"", "T", "Landroidx/lifecycle/v0;", "Landroidx/paging/d3;", "Landroidx/lifecycle/d0;", "lifecycle", "a", "(Landroidx/lifecycle/v0;Landroidx/lifecycle/d0;)Landroidx/lifecycle/v0;", "Landroidx/lifecycle/g2;", "viewModel", "b", "(Landroidx/lifecycle/v0;Landroidx/lifecycle/g2;)Landroidx/lifecycle/v0;", "Lkotlinx/coroutines/r0;", "scope", "c", "(Landroidx/lifecycle/v0;Lkotlinx/coroutines/r0;)Landroidx/lifecycle/v0;", "Key", "Value", "Landroidx/paging/b3;", "d", "(Landroidx/paging/b3;)Landroidx/lifecycle/v0;", "liveData", "paging-runtime"}, k = 2, mv = {2, 1, 0}, xi = 48)
@JvmName(name = "PagingLiveData")
public final class s3 {
    @qd.l
    public static final <T> androidx.lifecycle.v0<d3<T>> a(@qd.l androidx.lifecycle.v0<d3<T>> v0Var, @qd.l androidx.lifecycle.d0 lifecycle) {
        Intrinsics.p(v0Var, "<this>");
        Intrinsics.p(lifecycle, "lifecycle");
        return androidx.lifecycle.x.g(o.a(androidx.lifecycle.x.a(v0Var), androidx.lifecycle.m0.a(lifecycle)), null, 0L, 3, null);
    }

    @qd.l
    public static final <T> androidx.lifecycle.v0<d3<T>> b(@qd.l androidx.lifecycle.v0<d3<T>> v0Var, @qd.l androidx.lifecycle.g2 viewModel) {
        Intrinsics.p(v0Var, "<this>");
        Intrinsics.p(viewModel, "viewModel");
        return androidx.lifecycle.x.g(o.a(androidx.lifecycle.x.a(v0Var), androidx.lifecycle.h2.a(viewModel)), null, 0L, 3, null);
    }

    @qd.l
    public static final <T> androidx.lifecycle.v0<d3<T>> c(@qd.l androidx.lifecycle.v0<d3<T>> v0Var, @qd.l kotlinx.coroutines.r0 scope) {
        Intrinsics.p(v0Var, "<this>");
        Intrinsics.p(scope, "scope");
        return androidx.lifecycle.x.g(o.a(androidx.lifecycle.x.a(v0Var), scope), null, 0L, 3, null);
    }

    @qd.l
    public static final <Key, Value> androidx.lifecycle.v0<d3<Value>> d(@qd.l b3<Key, Value> b3Var) {
        Intrinsics.p(b3Var, "<this>");
        return androidx.lifecycle.x.g(b3Var.b(), null, 0L, 3, null);
    }
}