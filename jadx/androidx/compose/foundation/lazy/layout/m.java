package androidx.compose.foundation.lazy.layout;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: LazyLayoutCacheWindow.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001b\u0010\n\u001a\u00020\b*\u00020\u00072\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001b\u0010\f\u001a\u00020\b*\u00020\u00072\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\u000bJ\u000f\u0010\r\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0096\u0002¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u0014\u001a\u0004\b\u0017\u0010\u0016¨\u0006\u0018"}, d2 = {"Landroidx/compose/foundation/lazy/layout/m;", "Landroidx/compose/foundation/lazy/layout/b0;", "Landroidx/compose/ui/unit/i;", "ahead", "behind", "<init>", "(FFLkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/ui/unit/e;", "", "viewport", "b", "(Landroidx/compose/ui/unit/e;I)I", "a", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "F", "c", "()F", "d", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class m implements b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f11558a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f11559b;

    public /* synthetic */ m(float f10, float f11, DefaultConstructorMarker defaultConstructorMarker) {
        this(f10, f11);
    }

    @Override // androidx.compose.foundation.lazy.layout.b0
    public int a(@qd.l androidx.compose.ui.unit.e eVar, int i10) {
        return eVar.f8(this.f11559b);
    }

    @Override // androidx.compose.foundation.lazy.layout.b0
    public int b(@qd.l androidx.compose.ui.unit.e eVar, int i10) {
        return eVar.f8(this.f11558a);
    }

    public final float c() {
        return this.f11558a;
    }

    public final float d() {
        return this.f11559b;
    }

    public boolean equals(@qd.m Object obj) {
        if (obj instanceof m) {
            m mVar = (m) obj;
            if (androidx.compose.ui.unit.i.l(mVar.f11558a, this.f11558a) && androidx.compose.ui.unit.i.l(mVar.f11559b, this.f11559b)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return Float.hashCode(this.f11559b) + (Float.hashCode(this.f11558a) * 31);
    }

    private m(float f10, float f11) {
        this.f11558a = f10;
        this.f11559b = f11;
    }
}