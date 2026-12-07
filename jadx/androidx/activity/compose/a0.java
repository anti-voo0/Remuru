package androidx.activity.compose;

import androidx.compose.runtime.d9;
import androidx.compose.runtime.internal.y0;
import kotlin.Deprecated;
import kotlin.Metadata;

/* JADX INFO: compiled from: ActivityResultRegistry.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003B1\b\u0000\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0018\u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0017¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00028\u00002\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R&\u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R \u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0017¨\u0006\u0019"}, d2 = {"Landroidx/activity/compose/a0;", "I", "O", "Landroidx/activity/result/i;", "Landroidx/activity/compose/b;", "launcher", "Landroidx/compose/runtime/d9;", "Lb/a;", "currentContract", "<init>", "(Landroidx/activity/compose/b;Landroidx/compose/runtime/d9;)V", "", "d", "()V", "input", "Landroidx/core/app/g;", "options", "c", "(Ljava/lang/Object;Landroidx/core/app/g;)V", "a", "Landroidx/activity/compose/b;", "b", "Landroidx/compose/runtime/d9;", "()Lb/a;", "contract", "activity-compose"}, k = 1, mv = {2, 0, 0}, xi = 48)
@y0(parameters = 0)
public final class a0<I, O> extends androidx.activity.result.i<I> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f1247c = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final b<I> f1248a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final d9<b.a<I, O>> f1249b;

    /* JADX WARN: Multi-variable type inference failed */
    public a0(@qd.l b<I> bVar, @qd.l d9<? extends b.a<I, O>> d9Var) {
        this.f1248a = bVar;
        this.f1249b = d9Var;
    }

    @Override // androidx.activity.result.i
    @qd.l
    public b.a<I, O> a() {
        return this.f1249b.getValue();
    }

    @Override // androidx.activity.result.i
    public void c(I i10, @qd.m androidx.core.app.g gVar) {
        this.f1248a.b(i10, gVar);
    }

    @Override // androidx.activity.result.i
    @Deprecated(message = "Registration is automatically handled by rememberLauncherForActivityResult")
    public void d() {
        throw new UnsupportedOperationException("Registration is automatically handled by rememberLauncherForActivityResult");
    }
}