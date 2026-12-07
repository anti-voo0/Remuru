package androidx.compose.ui.text;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AndroidTextStyle.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u001d\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\u0013\b\u0016\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0006\u0010\nB\u0011\b\u0016\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u0006\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0012\u001a\u00020\b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001b\u001a\u0004\b\u0017\u0010\u001c¨\u0006\u001d"}, d2 = {"Landroidx/compose/ui/text/b1;", "", "Landroidx/compose/ui/text/z0;", "spanStyle", "Landroidx/compose/ui/text/y0;", "paragraphStyle", "<init>", "(Landroidx/compose/ui/text/z0;Landroidx/compose/ui/text/y0;)V", "", "includeFontPadding", "(Z)V", "Landroidx/compose/ui/text/w;", "emojiSupportMatch", "(ILkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "", "toString", "()Ljava/lang/String;", "a", "Landroidx/compose/ui/text/z0;", "b", "()Landroidx/compose/ui/text/z0;", "Landroidx/compose/ui/text/y0;", "()Landroidx/compose/ui/text/y0;", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
public final class b1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f36303c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.m
    private final z0 f36304a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private final y0 f36305b;

    public /* synthetic */ b1(int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10);
    }

    @qd.m
    public final y0 a() {
        return this.f36305b;
    }

    @qd.m
    public final z0 b() {
        return this.f36304a;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b1)) {
            return false;
        }
        b1 b1Var = (b1) obj;
        return Intrinsics.g(this.f36305b, b1Var.f36305b) && Intrinsics.g(this.f36304a, b1Var.f36304a);
    }

    public int hashCode() {
        z0 z0Var = this.f36304a;
        int iHashCode = (z0Var != null ? z0Var.hashCode() : 0) * 31;
        y0 y0Var = this.f36305b;
        return iHashCode + (y0Var != null ? y0Var.hashCode() : 0);
    }

    @qd.l
    public String toString() {
        return "PlatformTextStyle(spanStyle=" + this.f36304a + ", paragraphSyle=" + this.f36305b + ')';
    }

    public b1(@qd.m z0 z0Var, @qd.m y0 y0Var) {
        this.f36304a = z0Var;
        this.f36305b = y0Var;
    }

    public /* synthetic */ b1(boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? false : z10);
    }

    public b1(boolean z10) {
        this((z0) null, new y0(z10));
    }

    private b1(int i10) {
        this((z0) null, new y0(i10, (DefaultConstructorMarker) null));
    }
}