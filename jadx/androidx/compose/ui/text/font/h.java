package androidx.compose.ui.text.font;

import kotlin.Metadata;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: AndroidFontResolveInterceptor.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0081\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÂ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0007J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0017¨\u0006\u0018"}, d2 = {"Landroidx/compose/ui/text/font/h;", "Landroidx/compose/ui/text/font/g1;", "", "fontWeightAdjustment", "<init>", "(I)V", "e", "()I", "Landroidx/compose/ui/text/font/v0;", "fontWeight", "b", "(Landroidx/compose/ui/text/font/v0;)Landroidx/compose/ui/text/font/v0;", "f", "(I)Landroidx/compose/ui/text/font/h;", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
public final class h implements g1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f36416c = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f36417b;

    public h(int i10) {
        this.f36417b = i10;
    }

    private final int e() {
        return this.f36417b;
    }

    public static h g(h hVar, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = hVar.f36417b;
        }
        hVar.getClass();
        return new h(i10);
    }

    @Override // androidx.compose.ui.text.font.g1
    @qd.l
    public v0 b(@qd.l v0 v0Var) {
        int i10 = this.f36417b;
        return (i10 == 0 || i10 == Integer.MAX_VALUE) ? v0Var : new v0(RangesKt.I(v0Var.u() + this.f36417b, 1, 1000));
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof h) && this.f36417b == ((h) obj).f36417b;
    }

    @qd.l
    public final h f(int i10) {
        return new h(i10);
    }

    public int hashCode() {
        return Integer.hashCode(this.f36417b);
    }

    @qd.l
    public String toString() {
        return androidx.collection.j0.a(new StringBuilder("AndroidFontResolveInterceptor(fontWeightAdjustment="), this.f36417b, ')');
    }
}