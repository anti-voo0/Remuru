package androidx.compose.ui.semantics;

import androidx.compose.runtime.internal.y0;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SemanticsProperties.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\n\b\u0007\u0018\u0000*\u000e\b\u0000\u0010\u0003*\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0004B\u001b\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\u000b\u001a\u00020\u00022\b\u0010\n\u001a\u0004\u0018\u00010\u0004H\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0011R\u0019\u0010\u0007\u001a\u0004\u0018\u00018\u00008\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0016¨\u0006\u0017"}, d2 = {"Landroidx/compose/ui/semantics/a;", "Lkotlin/Function;", "", "T", "", "", "label", "action", "<init>", "(Ljava/lang/String;Lkotlin/Function;)V", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "a", "Ljava/lang/String;", "b", "Lkotlin/Function;", "()Lkotlin/Function;", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 1)
public final class a<T extends Function<? extends Boolean>> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f35882c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.m
    private final String f35883a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private final T f35884b;

    public a(@qd.m String str, @qd.m T t10) {
        this.f35883a = str;
        this.f35884b = t10;
    }

    @qd.m
    public final T a() {
        return this.f35884b;
    }

    @qd.m
    public final String b() {
        return this.f35883a;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.g(this.f35883a, aVar.f35883a) && Intrinsics.g(this.f35884b, aVar.f35884b);
    }

    public int hashCode() {
        String str = this.f35883a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        T t10 = this.f35884b;
        return iHashCode + (t10 != null ? t10.hashCode() : 0);
    }

    @qd.l
    public String toString() {
        return "AccessibilityAction(label=" + this.f35883a + ", action=" + this.f35884b + ')';
    }
}