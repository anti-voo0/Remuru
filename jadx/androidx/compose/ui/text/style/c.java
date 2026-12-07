package androidx.compose.ui.text.style;

import androidx.compose.ui.graphics.f5;
import androidx.compose.ui.graphics.h2;
import androidx.compose.ui.graphics.x1;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TextForegroundStyle.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u000bR\u0014\u0010\"\u001a\u00020\u001f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b \u0010!R\u0014\u0010&\u001a\u00020#8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b$\u0010%¨\u0006'"}, d2 = {"Landroidx/compose/ui/text/style/c;", "Landroidx/compose/ui/text/style/t;", "Landroidx/compose/ui/graphics/f5;", "value", "", "alpha", "<init>", "(Landroidx/compose/ui/graphics/f5;F)V", "g", "()Landroidx/compose/ui/graphics/f5;", "h", "()F", "i", "(Landroidx/compose/ui/graphics/f5;F)Landroidx/compose/ui/text/style/c;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "b", "Landroidx/compose/ui/graphics/f5;", "k", "c", "F", "getAlpha", "Landroidx/compose/ui/graphics/h2;", "l", "()J", "color", "Landroidx/compose/ui/graphics/x1;", "u0", "()Landroidx/compose/ui/graphics/x1;", "brush", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class c implements t {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final f5 f36990b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f36991c;

    public c(@qd.l f5 f5Var, float f10) {
        this.f36990b = f5Var;
        this.f36991c = f10;
    }

    public static c j(c cVar, f5 f5Var, float f10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f5Var = cVar.f36990b;
        }
        if ((i10 & 2) != 0) {
            f10 = cVar.f36991c;
        }
        cVar.getClass();
        return new c(f5Var, f10);
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.g(this.f36990b, cVar.f36990b) && Float.compare(this.f36991c, cVar.f36991c) == 0;
    }

    @qd.l
    public final f5 g() {
        return this.f36990b;
    }

    @Override // androidx.compose.ui.text.style.t
    public float getAlpha() {
        return this.f36991c;
    }

    public final float h() {
        return this.f36991c;
    }

    public int hashCode() {
        return Float.hashCode(this.f36991c) + (this.f36990b.hashCode() * 31);
    }

    @qd.l
    public final c i(@qd.l f5 f5Var, float f10) {
        return new c(f5Var, f10);
    }

    @qd.l
    public final f5 k() {
        return this.f36990b;
    }

    @Override // androidx.compose.ui.text.style.t
    public long l() {
        h2.f32494b.getClass();
        return h2.k();
    }

    @qd.l
    public String toString() {
        StringBuilder sb2 = new StringBuilder("BrushStyle(value=");
        sb2.append(this.f36990b);
        sb2.append(", alpha=");
        return androidx.compose.animation.e.a(sb2, this.f36991c, ')');
    }

    @Override // androidx.compose.ui.text.style.t
    @qd.l
    public x1 u0() {
        return this.f36990b;
    }
}