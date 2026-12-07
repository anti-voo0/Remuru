package androidx.savedstate;

import android.os.Bundle;
import androidx.annotation.l0;
import androidx.savedstate.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SavedStateRegistry.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0002\u0011\nB\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\n\u0018\u00010\bj\u0004\u0018\u0001`\t2\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0018\u001a\u00020\u000e2\u000e\u0010\u0017\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00160\u0015H\u0007¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u001aR\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u001cR\u0011\u0010!\u001a\u00020\u001e8G¢\u0006\u0006\u001a\u0004\b\u001f\u0010 ¨\u0006\""}, d2 = {"Landroidx/savedstate/j;", "", "Landroidx/savedstate/internal/d;", "impl", "<init>", "(Landroidx/savedstate/internal/d;)V", "", "key", "Landroid/os/Bundle;", "Landroidx/savedstate/SavedState;", "a", "(Ljava/lang/String;)Landroid/os/Bundle;", "Landroidx/savedstate/j$b;", "provider", "", "d", "(Ljava/lang/String;Landroidx/savedstate/j$b;)V", "b", "(Ljava/lang/String;)Landroidx/savedstate/j$b;", "f", "(Ljava/lang/String;)V", "Ljava/lang/Class;", "Landroidx/savedstate/j$a;", "clazz", "e", "(Ljava/lang/Class;)V", "Landroidx/savedstate/internal/d;", "Landroidx/savedstate/b$b;", "Landroidx/savedstate/b$b;", "recreatorProvider", "", "c", "()Z", "isRestored", "savedstate_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final androidx.savedstate.internal.d f63056a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private b.C0600b f63057b;

    /* JADX INFO: compiled from: SavedStateRegistry.android.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0007À\u0006\u0001"}, d2 = {"Landroidx/savedstate/j$a;", "", "Landroidx/savedstate/m;", "owner", "", "a", "(Landroidx/savedstate/m;)V", "savedstate_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface a {
        void a(@qd.l m mVar);
    }

    /* JADX INFO: compiled from: SavedStateRegistry.android.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003H&¢\u0006\u0004\b\u0004\u0010\u0005ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0006À\u0006\u0001"}, d2 = {"Landroidx/savedstate/j$b;", "", "Landroid/os/Bundle;", "Landroidx/savedstate/SavedState;", "saveState", "()Landroid/os/Bundle;", "savedstate_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface b {
        @qd.l
        Bundle saveState();
    }

    public j(@qd.l androidx.savedstate.internal.d impl) {
        Intrinsics.p(impl, "impl");
        this.f63056a = impl;
    }

    @qd.m
    @l0
    public final Bundle a(@qd.l String key) {
        Intrinsics.p(key, "key");
        return this.f63056a.e(key);
    }

    @qd.m
    public final b b(@qd.l String key) {
        Intrinsics.p(key, "key");
        return this.f63056a.g(key);
    }

    @l0
    public final boolean c() {
        return this.f63056a.i();
    }

    @l0
    public final void d(@qd.l String key, @qd.l b provider) {
        Intrinsics.p(key, "key");
        Intrinsics.p(provider, "provider");
        this.f63056a.n(key, provider);
    }

    @l0
    public final void e(@qd.l Class<? extends a> clazz) {
        Intrinsics.p(clazz, "clazz");
        if (!this.f63056a.h()) {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
        }
        b.C0600b c0600b = this.f63057b;
        if (c0600b == null) {
            c0600b = new b.C0600b(this);
        }
        this.f63057b = c0600b;
        try {
            clazz.getDeclaredConstructor(null);
            b.C0600b c0600b2 = this.f63057b;
            if (c0600b2 != null) {
                c0600b2.a(clazz.getName());
            }
        } catch (NoSuchMethodException e10) {
            throw new IllegalArgumentException("Class " + clazz.getSimpleName() + " must have default constructor in order to be automatically recreated", e10);
        }
    }

    @l0
    public final void f(@qd.l String key) {
        Intrinsics.p(key, "key");
        this.f63056a.p(key);
    }
}