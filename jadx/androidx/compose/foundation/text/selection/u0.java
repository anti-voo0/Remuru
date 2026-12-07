package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.text.selection.w0;
import com.hivemq.client.internal.shaded.io.netty.util.internal.StringUtil;
import kotlin.Metadata;

/* JADX INFO: compiled from: SelectionLayout.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0004¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0004¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b$\u0010!\u001a\u0004\b%\u0010#R\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b&\u0010!\u001a\u0004\b'\u0010#R\u0017\u0010\b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b'\u0010!\u001a\u0004\b(\u0010#R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u0014\u0010/\u001a\u00020,8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b-\u0010.R\u0014\u00100\u001a\u00020,8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b \u0010.R\u0011\u00101\u001a\u00020\u001a8F¢\u0006\u0006\u001a\u0004\b$\u0010\u001cR\u0011\u00103\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b2\u0010#R\u0011\u00106\u001a\u0002048F¢\u0006\u0006\u001a\u0004\b&\u00105¨\u00067"}, d2 = {"Landroidx/compose/foundation/text/selection/u0;", "", "", "selectableId", "", "slot", "rawStartHandleOffset", "rawEndHandleOffset", "rawPreviousHandleOffset", "Landroidx/compose/ui/text/m4;", "textLayoutResult", "<init>", "(JIIIILandroidx/compose/ui/text/m4;)V", "other", "", "n", "(Landroidx/compose/foundation/text/selection/u0;)Z", "offset", "Landroidx/compose/foundation/text/selection/w0$a;", "a", "(I)Landroidx/compose/foundation/text/selection/w0$a;", "start", "end", "Landroidx/compose/foundation/text/selection/w0;", "m", "(II)Landroidx/compose/foundation/text/selection/w0;", "", "toString", "()Ljava/lang/String;", "J", "h", "()J", "b", "I", "i", "()I", "c", "g", "d", "e", "f", "Landroidx/compose/ui/text/m4;", "k", "()Landroidx/compose/ui/text/m4;", "Landroidx/compose/ui/text/style/k;", "j", "()Landroidx/compose/ui/text/style/k;", "startRunDirection", "endRunDirection", "inputText", "l", "textLength", "Landroidx/compose/foundation/text/selection/p;", "()Landroidx/compose/foundation/text/selection/p;", "rawCrossStatus", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
public final class u0 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f15710g = androidx.compose.ui.text.m4.f36832g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f15711a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f15712b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f15713c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f15714d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f15715e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.text.m4 f15716f;

    public u0(long j10, int i10, int i11, int i12, int i13, @qd.l androidx.compose.ui.text.m4 m4Var) {
        this.f15711a = j10;
        this.f15712b = i10;
        this.f15713c = i11;
        this.f15714d = i12;
        this.f15715e = i13;
        this.f15716f = m4Var;
    }

    private final androidx.compose.ui.text.style.k b() {
        return e2.a(this.f15716f, this.f15714d);
    }

    private final androidx.compose.ui.text.style.k j() {
        return e2.a(this.f15716f, this.f15713c);
    }

    @qd.l
    public final w0.a a(int i10) {
        return new w0.a(e2.a(this.f15716f, i10), i10, this.f15711a);
    }

    @qd.l
    public final String c() {
        return this.f15716f.l().n().m();
    }

    @qd.l
    public final p d() {
        int i10 = this.f15713c;
        int i11 = this.f15714d;
        return i10 < i11 ? p.NOT_CROSSED : i10 > i11 ? p.CROSSED : p.COLLAPSED;
    }

    public final int e() {
        return this.f15714d;
    }

    public final int f() {
        return this.f15715e;
    }

    public final int g() {
        return this.f15713c;
    }

    public final long h() {
        return this.f15711a;
    }

    public final int i() {
        return this.f15712b;
    }

    @qd.l
    public final androidx.compose.ui.text.m4 k() {
        return this.f15716f;
    }

    public final int l() {
        return c().length();
    }

    @qd.l
    public final w0 m(int i10, int i11) {
        return new w0(a(i10), a(i11), i10 > i11);
    }

    public final boolean n(@qd.l u0 u0Var) {
        return (this.f15711a == u0Var.f15711a && this.f15713c == u0Var.f15713c && this.f15714d == u0Var.f15714d) ? false : true;
    }

    @qd.l
    public String toString() {
        StringBuilder sb2 = new StringBuilder("SelectionInfo(id=");
        sb2.append(this.f15711a);
        sb2.append(", range=(");
        sb2.append(this.f15713c);
        sb2.append(org.objectweb.asm.signature.b.f117578c);
        sb2.append(j());
        sb2.append(StringUtil.COMMA);
        sb2.append(this.f15714d);
        sb2.append(org.objectweb.asm.signature.b.f117578c);
        sb2.append(b());
        sb2.append("), prevOffset=");
        return androidx.collection.j0.a(sb2, this.f15715e, ')');
    }
}