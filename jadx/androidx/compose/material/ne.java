package androidx.compose.material;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: MutableWindowInsets.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\r\b\u0001\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000e\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000e\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000f\u0010\rR+\u0010\u0015\u001a\u00020\u00012\u0006\u0010\u0010\u001a\u00020\u00018F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u000e\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0004¨\u0006\u0016"}, d2 = {"Landroidx/compose/material/ne;", "Landroidx/compose/foundation/layout/qa;", "initialInsets", "<init>", "(Landroidx/compose/foundation/layout/qa;)V", "Landroidx/compose/ui/unit/e;", "density", "Landroidx/compose/ui/unit/x;", "layoutDirection", "", "d", "(Landroidx/compose/ui/unit/e;Landroidx/compose/ui/unit/x;)I", "a", "(Landroidx/compose/ui/unit/e;)I", "b", "c", "<set-?>", "Landroidx/compose/runtime/e5;", "e", "()Landroidx/compose/foundation/layout/qa;", "f", "insets", "material"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
@SourceDebugExtension({"SMAP\nMutableWindowInsets.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MutableWindowInsets.kt\nandroidx/compose/material/MutableWindowInsets\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,51:1\n85#2:52\n117#2,2:53\n*S KotlinDebug\n*F\n+ 1 MutableWindowInsets.kt\nandroidx/compose/material/MutableWindowInsets\n*L\n39#1:52\n39#1:53,2\n*E\n"})
public final class ne implements androidx.compose.foundation.layout.qa {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f18277c = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.e5 f18278b;

    /* JADX WARN: Multi-variable type inference failed */
    public ne() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    @Override // androidx.compose.foundation.layout.qa
    public int a(@qd.l androidx.compose.ui.unit.e eVar) {
        return e().a(eVar);
    }

    @Override // androidx.compose.foundation.layout.qa
    public int b(@qd.l androidx.compose.ui.unit.e eVar, @qd.l androidx.compose.ui.unit.x xVar) {
        return e().b(eVar, xVar);
    }

    @Override // androidx.compose.foundation.layout.qa
    public int c(@qd.l androidx.compose.ui.unit.e eVar) {
        return e().c(eVar);
    }

    @Override // androidx.compose.foundation.layout.qa
    public int d(@qd.l androidx.compose.ui.unit.e eVar, @qd.l androidx.compose.ui.unit.x xVar) {
        return e().d(eVar, xVar);
    }

    @qd.l
    public final androidx.compose.foundation.layout.qa e() {
        return (androidx.compose.foundation.layout.qa) this.f18278b.getValue();
    }

    public final void f(@qd.l androidx.compose.foundation.layout.qa qaVar) {
        this.f18278b.setValue(qaVar);
    }

    public ne(@qd.l androidx.compose.foundation.layout.qa qaVar) {
        this.f18278b = androidx.compose.runtime.y8.g(qaVar, null, 2, null);
    }

    public /* synthetic */ ne(androidx.compose.foundation.layout.qa qaVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? androidx.compose.foundation.layout.ya.b(0, 0, 0, 0) : qaVar);
    }
}