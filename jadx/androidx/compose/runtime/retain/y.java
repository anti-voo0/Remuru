package androidx.compose.runtime.retain;

import androidx.compose.runtime.f7;
import androidx.compose.runtime.internal.y0;
import kotlin.Metadata;

/* JADX INFO: compiled from: RetainedValueHolder.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u000f\b\u0001\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00012\u00020\u0002B)\b\u0000\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00028\u0000\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0012\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0013\u0010\u0011R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R\u0017\u0010\u0005\u001a\u00028\u00008\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0015\u001a\u0004\b\u0018\u0010\u0016R\u0016\u0010\t\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R$\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u000e\u0010\u001a\u001a\u0004\b\u0017\u0010\u001b¨\u0006\u001c"}, d2 = {"Landroidx/compose/runtime/retain/y;", "T", "Landroidx/compose/runtime/f7;", "", "key", "value", "Landroidx/compose/runtime/retain/z;", "owner", "", "isNewlyRetained", "<init>", "(Ljava/lang/Object;Ljava/lang/Object;Landroidx/compose/runtime/retain/z;Z)V", "newStore", "", "d", "(Landroidx/compose/runtime/retain/z;)V", "j", "()V", "w", "q", "a", "Ljava/lang/Object;", "()Ljava/lang/Object;", "b", "c", "Z", "Landroidx/compose/runtime/retain/z;", "()Landroidx/compose/runtime/retain/z;", "runtime-retain"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
public final class y<T> implements f7 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f31087e = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final Object f31088a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final T f31089b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f31090c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private z f31091d;

    public y(@qd.l Object obj, T t10, @qd.l z zVar, boolean z10) {
        this.f31088a = obj;
        this.f31089b = t10;
        this.f31090c = z10;
        this.f31091d = zVar;
        if (!(t10 instanceof f7) || (t10 instanceof p)) {
            return;
        }
        throw new IllegalArgumentException("Retained a value that implements RememberObserver but not RetainObserver. To receive the correct callbacks, the retained value '" + t10 + "' must also implement RetainObserver.");
    }

    @qd.l
    public final Object a() {
        return this.f31088a;
    }

    @qd.l
    public final z b() {
        return this.f31091d;
    }

    public final T c() {
        return this.f31089b;
    }

    public final void d(@qd.l z zVar) {
        this.f31091d = zVar;
    }

    @Override // androidx.compose.runtime.f7
    public void j() {
        T t10 = this.f31089b;
        if (t10 instanceof p) {
            if (this.f31090c) {
                this.f31090c = false;
                ((p) t10).c();
            }
            ((p) this.f31089b).getClass();
        }
    }

    @Override // androidx.compose.runtime.f7
    public void q() {
        T t10 = this.f31089b;
        if (t10 instanceof p) {
            ((p) t10).e();
        }
    }

    @Override // androidx.compose.runtime.f7
    public void w() {
        T t10 = this.f31089b;
        if (t10 instanceof p) {
            ((p) t10).getClass();
        }
        this.f31091d.d(this.f31088a, this.f31089b);
    }
}