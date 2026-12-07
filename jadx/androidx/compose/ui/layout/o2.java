package androidx.compose.ui.layout;

import androidx.compose.ui.layout.u3;
import androidx.compose.ui.layout.v;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;

/* JADX INFO: compiled from: RectRulers.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\u0010\u0003\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u001c\u0010\u0003\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR\u001a\u0010\u0010\u001a\u00020\u000b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0016\u001a\u00020\u00118\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0018\u001a\u00020\u000b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0014\u0010\r\u001a\u0004\b\u0017\u0010\u000fR\u001a\u0010\u001a\u001a\u00020\u00118\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u0013\u001a\u0004\b\t\u0010\u0015¨\u0006\u001b"}, d2 = {"Landroidx/compose/ui/layout/o2;", "Landroidx/compose/ui/layout/x2;", "", "rulers", "<init>", "([Landroidx/compose/ui/layout/x2;)V", "", "toString", "()Ljava/lang/String;", "b", "[Landroidx/compose/ui/layout/x2;", "Landroidx/compose/ui/layout/u3;", "c", "Landroidx/compose/ui/layout/u3;", "H", "()Landroidx/compose/ui/layout/u3;", "left", "Landroidx/compose/ui/layout/v;", "d", "Landroidx/compose/ui/layout/v;", "e", "()Landroidx/compose/ui/layout/v;", "top", "G", "right", "f", "bottom", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class o2 implements x2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final x2[] f34250b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final u3 f34251c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final v f34252d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final u3 f34253e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final v f34254f;

    public o2(@qd.l x2[] x2VarArr) {
        this.f34250b = x2VarArr;
        u3.a aVar = u3.f34323c;
        int length = x2VarArr.length;
        u3[] u3VarArr = new u3[length];
        for (int i10 = 0; i10 < length; i10++) {
            u3VarArr[i10] = this.f34250b[i10].H();
        }
        this.f34251c = aVar.c(u3VarArr);
        v.a aVar2 = v.f34327c;
        int length2 = this.f34250b.length;
        v[] vVarArr = new v[length2];
        for (int i11 = 0; i11 < length2; i11++) {
            vVarArr[i11] = this.f34250b[i11].e();
        }
        this.f34252d = aVar2.c(vVarArr);
        u3.a aVar3 = u3.f34323c;
        int length3 = this.f34250b.length;
        u3[] u3VarArr2 = new u3[length3];
        for (int i12 = 0; i12 < length3; i12++) {
            u3VarArr2[i12] = this.f34250b[i12].G();
        }
        this.f34253e = aVar3.b(u3VarArr2);
        v.a aVar4 = v.f34327c;
        int length4 = this.f34250b.length;
        v[] vVarArr2 = new v[length4];
        for (int i13 = 0; i13 < length4; i13++) {
            vVarArr2[i13] = this.f34250b[i13].b();
        }
        this.f34254f = aVar4.b(vVarArr2);
    }

    @Override // androidx.compose.ui.layout.x2
    @qd.l
    public u3 G() {
        return this.f34253e;
    }

    @Override // androidx.compose.ui.layout.x2
    @qd.l
    public u3 H() {
        return this.f34251c;
    }

    @Override // androidx.compose.ui.layout.x2
    @qd.l
    public v b() {
        return this.f34254f;
    }

    @Override // androidx.compose.ui.layout.x2
    @qd.l
    public v e() {
        return this.f34252d;
    }

    @qd.l
    public String toString() {
        return ArraysKt.Dh(this.f34250b, null, "outermostOf(", ")", 0, null, null, 57, null);
    }
}