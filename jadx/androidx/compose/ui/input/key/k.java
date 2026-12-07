package androidx.compose.ui.input.key;

import androidx.compose.ui.node.g1;
import androidx.compose.ui.platform.n2;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: SoftwareKeyboardInterceptionModifier.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B3\u0012\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003\u0012\u0014\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0013\u0010\u0011\u001a\u00020\r*\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00052\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0096\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R%\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR%\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001a\u001a\u0004\b\u001e\u0010\u001c¨\u0006\u001f"}, d2 = {"Landroidx/compose/ui/input/key/k;", "Landroidx/compose/ui/node/g1;", "Landroidx/compose/ui/input/key/a;", "Lkotlin/Function1;", "Landroidx/compose/ui/input/key/c;", "", "onKeyEvent", "onPreKeyEvent", "<init>", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "e", "()Landroidx/compose/ui/input/key/a;", "node", "", "h", "(Landroidx/compose/ui/input/key/a;)V", "Landroidx/compose/ui/platform/n2;", "c", "(Landroidx/compose/ui/platform/n2;)V", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "Lkotlin/jvm/functions/Function1;", "f", "()Lkotlin/jvm/functions/Function1;", "d", "g", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class k extends g1<a> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.m
    private final Function1<c, Boolean> f33727c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.m
    private final Function1<c, Boolean> f33728d;

    /* JADX WARN: Multi-variable type inference failed */
    public k(@qd.m Function1<? super c, Boolean> function1, @qd.m Function1<? super c, Boolean> function12) {
        this.f33727c = function1;
        this.f33728d = function12;
    }

    @Override // androidx.compose.ui.node.g1
    public void c(@qd.l n2 n2Var) {
        Function1<c, Boolean> function1 = this.f33727c;
        if (function1 != null) {
            n2Var.d("onKeyToSoftKeyboardInterceptedEvent");
            n2Var.b().c("onKeyToSoftKeyboardInterceptedEvent", function1);
        }
        Function1<c, Boolean> function12 = this.f33728d;
        if (function12 != null) {
            n2Var.d("onPreKeyToSoftKeyboardInterceptedEvent");
            n2Var.b().c("onPreKeyToSoftKeyboardInterceptedEvent", function12);
        }
    }

    @Override // androidx.compose.ui.node.g1
    @qd.l
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public a a() {
        return new a(this.f33727c, this.f33728d);
    }

    @Override // androidx.compose.ui.node.g1
    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return this.f33727c == kVar.f33727c && this.f33728d == kVar.f33728d;
    }

    @qd.m
    public final Function1<c, Boolean> f() {
        return this.f33727c;
    }

    @qd.m
    public final Function1<c, Boolean> g() {
        return this.f33728d;
    }

    @Override // androidx.compose.ui.node.g1
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public void d(@qd.l a aVar) {
        aVar.ic(this.f33727c);
        aVar.jc(this.f33728d);
    }

    @Override // androidx.compose.ui.node.g1
    public int hashCode() {
        Function1<c, Boolean> function1 = this.f33727c;
        int iHashCode = (function1 != null ? function1.hashCode() : 0) * 31;
        Function1<c, Boolean> function12 = this.f33728d;
        return iHashCode + (function12 != null ? function12.hashCode() : 0);
    }
}