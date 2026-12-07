package androidx.lifecycle;

import androidx.lifecycle.d0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: SavedStateHandleController.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u00012\u00060\u0002j\u0002`\u0003B\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0019R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u001cR$\u0010\"\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001d8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001f\u0010!¨\u0006#"}, d2 = {"Landroidx/lifecycle/o1;", "Landroidx/lifecycle/j0;", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "", "key", "Landroidx/lifecycle/m1;", "handle", "<init>", "(Ljava/lang/String;Landroidx/lifecycle/m1;)V", "Landroidx/savedstate/j;", "registry", "Landroidx/lifecycle/d0;", "lifecycle", "", "a", "(Landroidx/savedstate/j;Landroidx/lifecycle/d0;)V", "Landroidx/lifecycle/o0;", "source", "Landroidx/lifecycle/d0$a;", "event", "k", "(Landroidx/lifecycle/o0;Landroidx/lifecycle/d0$a;)V", "close", "()V", "Ljava/lang/String;", "b", "Landroidx/lifecycle/m1;", "()Landroidx/lifecycle/m1;", "", "value", "c", "Z", "()Z", "isAttached", "lifecycle-viewmodel-savedstate_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSavedStateHandleController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SavedStateHandleController.kt\nandroidx/lifecycle/SavedStateHandleController\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,48:1\n1#2:49\n*E\n"})
public final class o1 implements j0, AutoCloseable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final String f46889a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final m1 f46890b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f46891c;

    public o1(@qd.l String key, @qd.l m1 handle) {
        Intrinsics.p(key, "key");
        Intrinsics.p(handle, "handle");
        this.f46889a = key;
        this.f46890b = handle;
    }

    public final void a(@qd.l androidx.savedstate.j registry, @qd.l d0 lifecycle) {
        Intrinsics.p(registry, "registry");
        Intrinsics.p(lifecycle, "lifecycle");
        if (this.f46891c) {
            throw new IllegalStateException("Already attached to lifecycleOwner");
        }
        this.f46891c = true;
        lifecycle.c(this);
        registry.d(this.f46889a, this.f46890b.m());
    }

    @qd.l
    public final m1 b() {
        return this.f46890b;
    }

    public final boolean c() {
        return this.f46891c;
    }

    @Override // java.lang.AutoCloseable
    public void close() {
    }

    @Override // androidx.lifecycle.j0
    public void k(@qd.l o0 source, @qd.l d0.a event) {
        Intrinsics.p(source, "source");
        Intrinsics.p(event, "event");
        if (event == d0.a.ON_DESTROY) {
            this.f46891c = false;
            source.getLifecycle().g(this);
        }
    }
}