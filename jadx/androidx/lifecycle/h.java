package androidx.lifecycle;

import androidx.lifecycle.d0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CompositeGeneratedAdaptersObserver.jvm.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Landroidx/lifecycle/h;", "Landroidx/lifecycle/j0;", "", "Landroidx/lifecycle/y;", "generatedAdapters", "<init>", "([Landroidx/lifecycle/y;)V", "Landroidx/lifecycle/o0;", "source", "Landroidx/lifecycle/d0$a;", "event", "", "k", "(Landroidx/lifecycle/o0;Landroidx/lifecycle/d0$a;)V", "a", "[Landroidx/lifecycle/y;", "lifecycle-common"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class h implements j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final y[] f46775a;

    public h(@qd.l y[] generatedAdapters) {
        Intrinsics.p(generatedAdapters, "generatedAdapters");
        this.f46775a = generatedAdapters;
    }

    @Override // androidx.lifecycle.j0
    public void k(@qd.l o0 source, @qd.l d0.a event) {
        Intrinsics.p(source, "source");
        Intrinsics.p(event, "event");
        a1 a1Var = new a1();
        for (y yVar : this.f46775a) {
            yVar.a(source, event, false, a1Var);
        }
        for (y yVar2 : this.f46775a) {
            yVar2.a(source, event, true, a1Var);
        }
    }
}