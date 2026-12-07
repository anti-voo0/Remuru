package androidx.compose.foundation.text.selection;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: SelectionLayout.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\f\b\u0002\u0018\u0000 \u00132\u00020\u0001:\u0001\u001cB1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u0010\u001a\u00020\u000e2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000e0\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0013\u001a\u00020\u00022\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00070\u00162\u0006\u0010\u0015\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\u001eR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u001a\u0010\u0006\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b#\u0010 \u001a\u0004\b$\u0010\"R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010)R\u0014\u0010+\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b*\u0010\"R\u0014\u0010.\u001a\u00020,8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b%\u0010-R\u0014\u00101\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b/\u00100R\u0014\u00103\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b2\u00100R\u0014\u00104\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b#\u00100R\u0014\u00106\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b5\u00100R\u0014\u00107\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u00100¨\u00068"}, d2 = {"Landroidx/compose/foundation/text/selection/i4;", "Landroidx/compose/foundation/text/selection/f2;", "", "isStartHandle", "", "startSlot", "endSlot", "Landroidx/compose/foundation/text/selection/w0;", "previousSelection", "Landroidx/compose/foundation/text/selection/u0;", "info", "<init>", "(ZIILandroidx/compose/foundation/text/selection/w0;Landroidx/compose/foundation/text/selection/u0;)V", "Lkotlin/Function1;", "", "block", "l", "(Lkotlin/jvm/functions/Function1;)V", "other", "f", "(Landroidx/compose/foundation/text/selection/f2;)Z", "selection", "Landroidx/collection/e1;", "n", "(Landroidx/compose/foundation/text/selection/w0;)Landroidx/collection/e1;", "", "toString", "()Ljava/lang/String;", "a", "Z", "()Z", "b", "I", "i", "()I", "c", "k", "d", "Landroidx/compose/foundation/text/selection/w0;", "e", "()Landroidx/compose/foundation/text/selection/w0;", "Landroidx/compose/foundation/text/selection/u0;", "m", "size", "Landroidx/compose/foundation/text/selection/p;", "()Landroidx/compose/foundation/text/selection/p;", "crossStatus", "h", "()Landroidx/compose/foundation/text/selection/u0;", "startInfo", "g", "endInfo", "currentInfo", "j", "firstInfo", "lastInfo", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class i4 implements f2 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    public static final a f15496f = new a();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f15497g = 1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final long f15498h = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f15499a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f15500b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f15501c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.m
    private final w0 f15502d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final u0 f15503e;

    /* JADX INFO: compiled from: SelectionLayout.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Landroidx/compose/foundation/text/selection/i4$a;", "", "<init>", "()V", "", "DEFAULT_SLOT", "I", "", "DEFAULT_SELECTABLE_ID", "J", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public i4(boolean z10, int i10, int i11, @qd.m w0 w0Var, @qd.l u0 u0Var) {
        this.f15499a = z10;
        this.f15500b = i10;
        this.f15501c = i11;
        this.f15502d = w0Var;
        this.f15503e = u0Var;
    }

    @Override // androidx.compose.foundation.text.selection.f2
    public boolean a() {
        return this.f15499a;
    }

    @Override // androidx.compose.foundation.text.selection.f2
    @qd.l
    public u0 b() {
        return this.f15503e;
    }

    @Override // androidx.compose.foundation.text.selection.f2
    @qd.l
    public u0 c() {
        return this.f15503e;
    }

    @Override // androidx.compose.foundation.text.selection.f2
    @qd.l
    public p d() {
        int i10 = this.f15500b;
        int i11 = this.f15501c;
        return i10 < i11 ? p.NOT_CROSSED : i10 > i11 ? p.CROSSED : this.f15503e.d();
    }

    @Override // androidx.compose.foundation.text.selection.f2
    @qd.m
    public w0 e() {
        return this.f15502d;
    }

    @Override // androidx.compose.foundation.text.selection.f2
    public boolean f(@qd.m f2 f2Var) {
        if (this.f15502d == null || f2Var == null || !(f2Var instanceof i4)) {
            return true;
        }
        i4 i4Var = (i4) f2Var;
        return (this.f15500b == i4Var.f15500b && this.f15501c == i4Var.f15501c && this.f15499a == i4Var.f15499a && !this.f15503e.n(i4Var.f15503e)) ? false : true;
    }

    @Override // androidx.compose.foundation.text.selection.f2
    @qd.l
    public u0 g() {
        return this.f15503e;
    }

    @Override // androidx.compose.foundation.text.selection.f2
    @qd.l
    public u0 h() {
        return this.f15503e;
    }

    @Override // androidx.compose.foundation.text.selection.f2
    public int i() {
        return this.f15500b;
    }

    @Override // androidx.compose.foundation.text.selection.f2
    @qd.l
    public u0 j() {
        return this.f15503e;
    }

    @Override // androidx.compose.foundation.text.selection.f2
    public int k() {
        return this.f15501c;
    }

    @Override // androidx.compose.foundation.text.selection.f2
    public void l(@qd.l Function1<? super u0, Unit> function1) {
    }

    @Override // androidx.compose.foundation.text.selection.f2
    public int m() {
        return 1;
    }

    @Override // androidx.compose.foundation.text.selection.f2
    @qd.l
    public androidx.collection.e1<w0> n(@qd.l w0 w0Var) {
        return androidx.collection.f1.e(this.f15503e.h(), ((w0Var.g() || w0Var.h().g() <= w0Var.f().g()) && (!w0Var.g() || w0Var.h().g() > w0Var.f().g())) ? w0Var : w0.e(w0Var, null, null, !w0Var.g(), 3, null));
    }

    @qd.l
    public String toString() {
        return "SingleSelectionLayout(isStartHandle=" + this.f15499a + ", crossed=" + d() + ", info=\n\t" + this.f15503e + ')';
    }
}