package androidx.compose.foundation.shape;

import androidx.compose.runtime.internal.y0;
import androidx.compose.ui.graphics.c1;
import androidx.compose.ui.graphics.d4;
import androidx.compose.ui.graphics.j5;
import androidx.compose.ui.graphics.v0;
import androidx.compose.ui.graphics.y3;
import androidx.compose.ui.unit.x;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: GenericShape.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001BJ\u0012A\u0010\f\u001a=\u0012\u0004\u0012\u00020\u0003\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u0002¢\u0006\u0002\b\u000b¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0096\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bRO\u0010\f\u001a=\u0012\u0004\u0012\u00020\u0003\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u0002¢\u0006\u0002\b\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Landroidx/compose/foundation/shape/k;", "Landroidx/compose/ui/graphics/j5;", "Lkotlin/Function3;", "Landroidx/compose/ui/graphics/d4;", "Lo0/n;", "Lkotlin/ParameterName;", "name", "size", "Landroidx/compose/ui/unit/x;", "layoutDirection", "", "Lkotlin/ExtensionFunctionType;", "builder", "<init>", "(Lkotlin/jvm/functions/Function3;)V", "Landroidx/compose/ui/unit/e;", "density", "Landroidx/compose/ui/graphics/y3;", "a", "(JLandroidx/compose/ui/unit/x;Landroidx/compose/ui/unit/e;)Landroidx/compose/ui/graphics/y3;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "b", "Lkotlin/jvm/functions/Function3;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 1)
public final class k implements j5 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f12859c = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final Function3<d4, o0.n, x, Unit> f12860b;

    /* JADX WARN: Multi-variable type inference failed */
    public k(@qd.l Function3<? super d4, ? super o0.n, ? super x, Unit> function3) {
        this.f12860b = function3;
    }

    @Override // androidx.compose.ui.graphics.j5
    @qd.l
    public y3 a(long j10, @qd.l x xVar, @qd.l androidx.compose.ui.unit.e eVar) {
        d4 d4VarA = c1.a();
        this.f12860b.r(d4VarA, o0.n.c(j10), xVar);
        ((v0) d4VarA).close();
        return new y3.a(d4VarA);
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        k kVar = obj instanceof k ? (k) obj : null;
        return (kVar != null ? kVar.f12860b : null) == this.f12860b;
    }

    public int hashCode() {
        return this.f12860b.hashCode();
    }
}