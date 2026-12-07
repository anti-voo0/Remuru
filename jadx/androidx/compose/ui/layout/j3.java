package androidx.compose.ui.layout;

import androidx.compose.ui.layout.t2;
import kotlin.Metadata;

/* JADX INFO: compiled from: MeasureScope.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0013\b\u0002\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0003\u001a\u00020\u00028\u0014X\u0094\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0005\u001a\u00020\u00048\u0014X\u0094\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0007\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\b\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0018\u0010\u0016¨\u0006\u0019"}, d2 = {"Landroidx/compose/ui/layout/j3;", "Landroidx/compose/ui/layout/t2$a;", "", "parentWidth", "Landroidx/compose/ui/unit/x;", "parentLayoutDirection", "", "density", "fontScale", "<init>", "(ILandroidx/compose/ui/unit/x;FF)V", "c", "I", "L", "()I", "d", "Landroidx/compose/ui/unit/x;", "G", "()Landroidx/compose/ui/unit/x;", "e", "F", "a", "()F", "f", "s0", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class j3 extends t2.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f34174c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.unit.x f34175d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final float f34176e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final float f34177f;

    public j3(int i10, @qd.l androidx.compose.ui.unit.x xVar, float f10, float f11) {
        this.f34174c = i10;
        this.f34175d = xVar;
        this.f34176e = f10;
        this.f34177f = f11;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.compose.ui.layout.t2.a
    @qd.l
    public androidx.compose.ui.unit.x G() {
        return this.f34175d;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.compose.ui.layout.t2.a
    public int L() {
        return this.f34174c;
    }

    @Override // androidx.compose.ui.layout.t2.a, androidx.compose.ui.unit.e
    public float a() {
        return this.f34176e;
    }

    @Override // androidx.compose.ui.layout.t2.a, androidx.compose.ui.unit.o
    public float s0() {
        return this.f34177f;
    }
}