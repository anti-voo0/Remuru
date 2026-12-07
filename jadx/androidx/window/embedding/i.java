package androidx.window.embedding;

import androidx.window.embedding.s0;
import androidx.window.extensions.embedding.ActivityStack;
import androidx.window.reflection.Consumer2;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ActivityStackConsumer.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\f\u001a\u00020\u000b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u000eR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Landroidx/window/embedding/i;", "Landroidx/window/reflection/Consumer2;", "", "Landroidx/window/extensions/embedding/ActivityStack;", "Landroidx/window/embedding/s0$a;", "callback", "Landroidx/window/embedding/x;", "adapter", "<init>", "(Landroidx/window/embedding/s0$a;Landroidx/window/embedding/x;)V", "value", "", "a", "(Ljava/util/List;)V", "Landroidx/window/embedding/s0$a;", "b", "Landroidx/window/embedding/x;", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class i implements Consumer2<List<? extends ActivityStack>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final s0.a f64459a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final x f64460b;

    public i(@qd.l s0.a callback, @qd.l x adapter) {
        Intrinsics.p(callback, "callback");
        Intrinsics.p(adapter, "adapter");
        this.f64459a = callback;
        this.f64460b = adapter;
    }

    @Override // androidx.window.reflection.Consumer2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void accept(@qd.l List<? extends ActivityStack> value) {
        Intrinsics.p(value, "value");
        this.f64459a.b(this.f64460b.y(value));
    }
}