package androidx.activity.compose;

import androidx.compose.runtime.internal.y0;
import kotlin.Metadata;

/* JADX INFO: compiled from: ActivityResultRegistry.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0001\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00028\u00002\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\u0004R*\u0010\u0012\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\r\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Landroidx/activity/compose/b;", "I", "", "<init>", "()V", "input", "Landroidx/core/app/g;", "options", "", "b", "(Ljava/lang/Object;Landroidx/core/app/g;)V", "d", "Landroidx/activity/result/i;", "a", "Landroidx/activity/result/i;", "()Landroidx/activity/result/i;", "c", "(Landroidx/activity/result/i;)V", "launcher", "activity-compose"}, k = 1, mv = {2, 0, 0}, xi = 48)
@y0(parameters = 0)
public final class b<I> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f1250b = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.m
    private androidx.activity.result.i<I> f1251a;

    @qd.m
    public final androidx.activity.result.i<I> a() {
        return this.f1251a;
    }

    public final void b(I i10, @qd.m androidx.core.app.g gVar) {
        androidx.activity.result.i<I> iVar = this.f1251a;
        if (iVar == null) {
            throw new IllegalStateException("Launcher has not been initialized");
        }
        iVar.c(i10, gVar);
    }

    public final void c(@qd.m androidx.activity.result.i<I> iVar) {
        this.f1251a = iVar;
    }

    public final void d() {
        androidx.activity.result.i<I> iVar = this.f1251a;
        if (iVar == null) {
            throw new IllegalStateException("Launcher has not been initialized");
        }
        iVar.d();
    }
}