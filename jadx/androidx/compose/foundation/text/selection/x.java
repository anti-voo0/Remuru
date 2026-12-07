package androidx.compose.foundation.text.selection;

import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: SelectionLayout.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\f\b\u0002\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J9\u0010\u0019\u001a\u00020\u0018*\b\u0012\u0004\u0012\u00020\f0\u00132\u0006\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010 \u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\nH\u0002¢\u0006\u0004\b \u0010\u001eJ\u0017\u0010#\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b#\u0010$J#\u0010'\u001a\u00020\u00182\u0012\u0010&\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00180%H\u0016¢\u0006\u0004\b'\u0010(J\u0019\u0010)\u001a\u00020\n2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u0016¢\u0006\u0004\b)\u0010*J\u001d\u0010,\u001a\b\u0012\u0004\u0012\u00020\f0+2\u0006\u0010\u0014\u001a\u00020\fH\u0016¢\u0006\u0004\b,\u0010-J\u000f\u0010/\u001a\u00020.H\u0016¢\u0006\u0004\b/\u00100R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108R\u001a\u0010\b\u001a\u00020\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<R\u001a\u0010\t\u001a\u00020\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b=\u0010:\u001a\u0004\b>\u0010<R\u001a\u0010\u000b\u001a\u00020\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\b1\u0010AR\u001c\u0010\r\u001a\u0004\u0018\u00010\f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b)\u0010B\u001a\u0004\b?\u0010CR\u0014\u0010E\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bD\u0010<R\u0014\u0010H\u001a\u00020F8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b=\u0010GR\u0014\u0010K\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bI\u0010JR\u0014\u0010M\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bL\u0010JR\u0014\u0010N\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b9\u0010JR\u0014\u0010P\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bO\u0010JR\u0014\u0010Q\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b5\u0010J¨\u0006R"}, d2 = {"Landroidx/compose/foundation/text/selection/x;", "Landroidx/compose/foundation/text/selection/f2;", "Landroidx/collection/x0;", "selectableIdToInfoListIndex", "", "Landroidx/compose/foundation/text/selection/u0;", "infoList", "", "startSlot", "endSlot", "", "isStartHandle", "Landroidx/compose/foundation/text/selection/w0;", "previousSelection", "<init>", "(Landroidx/collection/x0;Ljava/util/List;IIZLandroidx/compose/foundation/text/selection/w0;)V", "other", "u", "(Landroidx/compose/foundation/text/selection/x;)Z", "Landroidx/collection/h2;", "selection", "info", "minOffset", "maxOffset", "", "p", "(Landroidx/collection/h2;Landroidx/compose/foundation/text/selection/w0;Landroidx/compose/foundation/text/selection/u0;II)V", "slot", "isStartSlot", "w", "(IZ)I", "isMinimumSlot", "v", "", "id", "s", "(J)I", "Lkotlin/Function1;", "block", "l", "(Lkotlin/jvm/functions/Function1;)V", "f", "(Landroidx/compose/foundation/text/selection/f2;)Z", "Landroidx/collection/e1;", "n", "(Landroidx/compose/foundation/text/selection/w0;)Landroidx/collection/e1;", "", "toString", "()Ljava/lang/String;", "a", "Landroidx/collection/x0;", "t", "()Landroidx/collection/x0;", "b", "Ljava/util/List;", "r", "()Ljava/util/List;", "c", "I", "i", "()I", "d", "k", "e", "Z", "()Z", "Landroidx/compose/foundation/text/selection/w0;", "()Landroidx/compose/foundation/text/selection/w0;", "m", "size", "Landroidx/compose/foundation/text/selection/p;", "()Landroidx/compose/foundation/text/selection/p;", "crossStatus", "h", "()Landroidx/compose/foundation/text/selection/u0;", "startInfo", "g", "endInfo", "currentInfo", "j", "firstInfo", "lastInfo", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSelectionLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SelectionLayout.kt\nandroidx/compose/foundation/text/selection/MultiSelectionLayout\n+ 2 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,739:1\n51#2,4:740\n51#2,4:744\n51#2,4:749\n1#3:748\n71#4,5:753\n*S KotlinDebug\n*F\n+ 1 SelectionLayout.kt\nandroidx/compose/foundation/text/selection/MultiSelectionLayout\n*L\n147#1:740,4\n224#1:744,4\n264#1:749,4\n281#1:753,5\n*E\n"})
final class x implements f2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final androidx.collection.x0 f15749a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final List<u0> f15750b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f15751c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f15752d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f15753e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.m
    private final w0 f15754f;

    /* JADX INFO: compiled from: SelectionLayout.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f15755a;

        static {
            int[] iArr = new int[p.values().length];
            try {
                iArr[p.COLLAPSED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[p.NOT_CROSSED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[p.CROSSED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f15755a = iArr;
        }
    }

    public x(@qd.l androidx.collection.x0 x0Var, @qd.l List<u0> list, int i10, int i11, boolean z10, @qd.m w0 w0Var) {
        this.f15749a = x0Var;
        this.f15750b = list;
        this.f15751c = i10;
        this.f15752d = i11;
        this.f15753e = z10;
        this.f15754f = w0Var;
        if (list.size() > 1) {
            return;
        }
        androidx.compose.foundation.internal.g.i("MultiSelectionLayout requires an infoList size greater than 1, was " + list.size() + org.apache.commons.io.j.f116242a);
    }

    private final void p(androidx.collection.h2<w0> h2Var, w0 w0Var, u0 u0Var, int i10, int i11) {
        w0 w0VarM = w0Var.g() ? u0Var.m(i11, i10) : u0Var.m(i10, i11);
        if (!(i10 <= i11)) {
            androidx.compose.foundation.internal.g.i("minOffset should be less than or equal to maxOffset: " + w0VarM);
        }
        h2Var.c0(u0Var.h(), w0VarM);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit q(x xVar, androidx.collection.h2 h2Var, w0 w0Var, u0 u0Var) {
        xVar.p(h2Var, w0Var, u0Var, 0, u0Var.l());
        return Unit.f107790a;
    }

    private final int s(long j10) {
        try {
            return this.f15749a.n(j10);
        } catch (NoSuchElementException e10) {
            throw new IllegalStateException(androidx.camera.camera2.internal.u.a("Invalid selectableId: ", j10), e10);
        }
    }

    private final boolean u(x xVar) {
        if (this.f15750b.size() != xVar.f15750b.size()) {
            return true;
        }
        int size = this.f15750b.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (this.f15750b.get(i10).n(xVar.f15750b.get(i10))) {
                return true;
            }
        }
        return false;
    }

    private final int v(int i10, boolean z10) {
        return (i10 - (!z10 ? 1 : 0)) / 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final int w(int i10, boolean z10) {
        int i11 = a.f15755a[d().ordinal()];
        if (i11 == 1) {
            z10 = true;
        } else if (i11 != 2) {
            if (i11 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            if (z10) {
                z10 = false;
            }
        }
        return v(i10, z10);
    }

    @Override // androidx.compose.foundation.text.selection.f2
    public boolean a() {
        return this.f15753e;
    }

    @Override // androidx.compose.foundation.text.selection.f2
    @qd.l
    public u0 b() {
        return d() == p.CROSSED ? h() : g();
    }

    @Override // androidx.compose.foundation.text.selection.f2
    @qd.l
    public u0 c() {
        return this.f15753e ? h() : g();
    }

    @Override // androidx.compose.foundation.text.selection.f2
    @qd.l
    public p d() {
        int i10 = this.f15751c;
        int i11 = this.f15752d;
        return i10 < i11 ? p.NOT_CROSSED : i10 > i11 ? p.CROSSED : this.f15750b.get(i10 / 2).d();
    }

    @Override // androidx.compose.foundation.text.selection.f2
    @qd.m
    public w0 e() {
        return this.f15754f;
    }

    @Override // androidx.compose.foundation.text.selection.f2
    public boolean f(@qd.m f2 f2Var) {
        if (this.f15754f == null || f2Var == null || !(f2Var instanceof x)) {
            return true;
        }
        x xVar = (x) f2Var;
        return (this.f15753e == xVar.f15753e && this.f15751c == xVar.f15751c && this.f15752d == xVar.f15752d && !u(xVar)) ? false : true;
    }

    @Override // androidx.compose.foundation.text.selection.f2
    @qd.l
    public u0 g() {
        return this.f15750b.get(w(this.f15752d, false));
    }

    @Override // androidx.compose.foundation.text.selection.f2
    @qd.l
    public u0 h() {
        return this.f15750b.get(w(this.f15751c, true));
    }

    @Override // androidx.compose.foundation.text.selection.f2
    public int i() {
        return this.f15751c;
    }

    @Override // androidx.compose.foundation.text.selection.f2
    @qd.l
    public u0 j() {
        return d() == p.CROSSED ? g() : h();
    }

    @Override // androidx.compose.foundation.text.selection.f2
    public int k() {
        return this.f15752d;
    }

    @Override // androidx.compose.foundation.text.selection.f2
    public void l(@qd.l Function1<? super u0, Unit> function1) {
        int iS = s(j().h());
        int iS2 = s(b().h());
        int i10 = iS + 1;
        if (i10 >= iS2) {
            return;
        }
        while (i10 < iS2) {
            function1.invoke(this.f15750b.get(i10));
            i10++;
        }
    }

    @Override // androidx.compose.foundation.text.selection.f2
    public int m() {
        return this.f15750b.size();
    }

    @Override // androidx.compose.foundation.text.selection.f2
    @qd.l
    public androidx.collection.e1<w0> n(@qd.l final w0 w0Var) {
        if (w0Var.h().h() == w0Var.f().h()) {
            if (!((w0Var.g() && w0Var.h().g() >= w0Var.f().g()) || (!w0Var.g() && w0Var.h().g() <= w0Var.f().g()))) {
                androidx.compose.foundation.internal.g.i("unexpectedly miss-crossed selection: " + w0Var);
            }
            return androidx.collection.f1.e(w0Var.h().h(), w0Var);
        }
        final androidx.collection.h2<w0> h2VarJ = androidx.collection.f1.j();
        p(h2VarJ, w0Var, j(), (w0Var.g() ? w0Var.f() : w0Var.h()).g(), j().l());
        l(new Function1() { // from class: androidx.compose.foundation.text.selection.w
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return x.q(this.f15731a, h2VarJ, w0Var, (u0) obj);
            }
        });
        p(h2VarJ, w0Var, b(), 0, (w0Var.g() ? w0Var.h() : w0Var.f()).g());
        return h2VarJ;
    }

    @qd.l
    public final List<u0> r() {
        return this.f15750b;
    }

    @qd.l
    public final androidx.collection.x0 t() {
        return this.f15749a;
    }

    @qd.l
    public String toString() {
        StringBuilder sb2 = new StringBuilder("MultiSelectionLayout(isStartHandle=");
        sb2.append(this.f15753e);
        sb2.append(", startPosition=");
        boolean z10 = true;
        float f10 = 2;
        sb2.append((this.f15751c + 1) / f10);
        sb2.append(", endPosition=");
        sb2.append((this.f15752d + 1) / f10);
        sb2.append(", crossed=");
        sb2.append(d());
        sb2.append(", infos=");
        StringBuilder sb3 = new StringBuilder("[\n\t");
        List<u0> list = this.f15750b;
        int size = list.size();
        int i10 = 0;
        while (i10 < size) {
            u0 u0Var = list.get(i10);
            if (z10) {
                z10 = false;
            } else {
                sb3.append(",\n\t");
            }
            StringBuilder sb4 = new StringBuilder();
            i10++;
            sb4.append(i10);
            sb4.append(" -> ");
            sb4.append(u0Var);
            sb3.append(sb4.toString());
        }
        sb3.append("\n]");
        sb2.append(sb3.toString());
        sb2.append(')');
        return sb2.toString();
    }
}