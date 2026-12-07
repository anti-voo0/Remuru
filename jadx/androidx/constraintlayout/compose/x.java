package androidx.constraintlayout.compose;

import androidx.compose.foundation.layout.bc;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ConstraintLayoutTag.kt */
/* JADX INFO: loaded from: classes2.dex */
@androidx.compose.runtime.z2
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0003\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B0\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0017\u0010\u000b\u001a\u0013\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0002\b\n¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0011\u001a\u0004\u0018\u00010\u000f*\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u000fH\u0096\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001bR\u001a\u0010\u0006\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001f\u0010\u001d\u001a\u0004\b \u0010\u001b¨\u0006!"}, d2 = {"Landroidx/constraintlayout/compose/x;", "Landroidx/compose/ui/layout/p2;", "Landroidx/constraintlayout/compose/z;", "Landroidx/compose/ui/platform/o2;", "", "constraintLayoutTag", "constraintLayoutId", "Lkotlin/Function1;", "Landroidx/compose/ui/platform/n2;", "", "Lkotlin/ExtensionFunctionType;", "inspectorInfo", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "Landroidx/compose/ui/unit/e;", "", "parentData", "Z", "(Landroidx/compose/ui/unit/e;Ljava/lang/Object;)Ljava/lang/Object;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "toString", "()Ljava/lang/String;", "d", "Ljava/lang/String;", "a", "e", "b", "constraintlayout-compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class x extends androidx.compose.ui.platform.o2 implements androidx.compose.ui.layout.p2, z {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final String f38491d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final String f38492e;

    public x(@qd.l String str, @qd.l String str2, @qd.l Function1<? super androidx.compose.ui.platform.n2, Unit> function1) {
        super(function1);
        this.f38491d = str;
        this.f38492e = str2;
    }

    @Override // androidx.compose.ui.layout.p2
    @qd.m
    public Object Z(@qd.l androidx.compose.ui.unit.e eVar, @qd.m Object obj) {
        return this;
    }

    @Override // androidx.constraintlayout.compose.z
    @qd.l
    public String a() {
        return this.f38491d;
    }

    @Override // androidx.constraintlayout.compose.z
    @qd.l
    public String b() {
        return this.f38492e;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        x xVar = obj instanceof x ? (x) obj : null;
        if (xVar == null) {
            return false;
        }
        return Intrinsics.g(this.f38491d, xVar.f38491d);
    }

    public int hashCode() {
        return this.f38491d.hashCode();
    }

    @qd.l
    public String toString() {
        return bc.a(new StringBuilder("ConstraintLayoutTag(id="), this.f38491d, ')');
    }
}