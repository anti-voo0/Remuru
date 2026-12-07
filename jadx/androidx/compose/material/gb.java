package androidx.compose.material;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: SnackbarHost.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004R$\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0005\u0010\u0007\"\u0004\b\b\u0010\tR.\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\f0\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\r\u0010\u000f\"\u0004\b\u0010\u0010\u0011R$\u0010\u0019\u001a\u0004\u0018\u00010\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"Landroidx/compose/material/gb;", "T", "", "<init>", "()V", "a", "Ljava/lang/Object;", "()Ljava/lang/Object;", "d", "(Ljava/lang/Object;)V", "current", "", "Landroidx/compose/material/fb;", "b", "Ljava/util/List;", "()Ljava/util/List;", "e", "(Ljava/util/List;)V", "items", "Landroidx/compose/runtime/k6;", "c", "Landroidx/compose/runtime/k6;", "()Landroidx/compose/runtime/k6;", "f", "(Landroidx/compose/runtime/k6;)V", "scope", "material"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class gb<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.m
    private Object f17293a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private List<fb<T>> f17294b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.m
    private androidx.compose.runtime.k6 f17295c;

    @qd.m
    public final Object a() {
        return this.f17293a;
    }

    @qd.l
    public final List<fb<T>> b() {
        return this.f17294b;
    }

    @qd.m
    public final androidx.compose.runtime.k6 c() {
        return this.f17295c;
    }

    public final void d(@qd.m Object obj) {
        this.f17293a = obj;
    }

    public final void e(@qd.l List<fb<T>> list) {
        this.f17294b = list;
    }

    public final void f(@qd.m androidx.compose.runtime.k6 k6Var) {
        this.f17295c = k6Var;
    }
}