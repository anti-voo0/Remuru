package androidx.compose.ui.modifier;

import androidx.compose.runtime.a9;
import androidx.compose.ui.platform.n2;
import androidx.compose.ui.platform.o2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: ModifierLocalConsumer.kt */
/* JADX INFO: loaded from: classes2.dex */
@a9
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B9\u0012\u0017\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006\u0012\u0017\u0010\t\u001a\u0013\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0096\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R(\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u00068\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019¨\u0006\u001a"}, d2 = {"Landroidx/compose/ui/modifier/e;", "Landroidx/compose/ui/modifier/d;", "Landroidx/compose/ui/platform/o2;", "Lkotlin/Function1;", "Landroidx/compose/ui/modifier/n;", "", "Lkotlin/ExtensionFunctionType;", "consumer", "Landroidx/compose/ui/platform/n2;", "debugInspectorInfo", "<init>", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "scope", "x9", "(Landroidx/compose/ui/modifier/n;)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "d", "Lkotlin/jvm/functions/Function1;", "()Lkotlin/jvm/functions/Function1;", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class e extends o2 implements d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final Function1<n, Unit> f34462d;

    /* JADX WARN: Multi-variable type inference failed */
    public e(@qd.l Function1<? super n, Unit> function1, @qd.l Function1<? super n2, Unit> function12) {
        super(function12);
        this.f34462d = function1;
    }

    @qd.l
    public final Function1<n, Unit> d() {
        return this.f34462d;
    }

    public boolean equals(@qd.m Object obj) {
        return (obj instanceof e) && ((e) obj).f34462d == this.f34462d;
    }

    public int hashCode() {
        return this.f34462d.hashCode();
    }

    @Override // androidx.compose.ui.modifier.d
    public void x9(@qd.l n nVar) {
        this.f34462d.invoke(nVar);
    }
}