package u9;

import androidx.compose.animation.y2;
import androidx.compose.runtime.h0;
import androidx.compose.runtime.internal.y0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MainAppDropdownConfig.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001BB\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0015\b\u0002\u0010\u0007\u001a\u000f\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0002\b\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u000f\u001a\u000f\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0002\b\u0006HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0016\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014JM\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0015\b\u0002\u0010\u0007\u001a\u000f\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0002\b\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u000eJ\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001c\u001a\u00020\b2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u001e\u001a\u0004\b\u001f\u0010\u000eR$\u0010\u0007\u001a\u000f\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0002\b\u00068\u0006¢\u0006\f\n\u0004\b\u000f\u0010 \u001a\u0004\b!\u0010\u0010R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0011\u0010\"\u001a\u0004\b#\u0010\u0012R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010$\u001a\u0004\b%\u0010\u0014¨\u0006&"}, d2 = {"Lu9/c0;", "", "", "text", "Lkotlin/Function0;", "", "Landroidx/compose/runtime/q;", "content", "", "dividerAfter", "onClick", "<init>", "(Ljava/lang/String;Lkotlin/jvm/functions/Function2;ZLkotlin/jvm/functions/Function0;)V", "a", "()Ljava/lang/String;", "b", "()Lkotlin/jvm/functions/Function2;", "c", "()Z", "d", "()Lkotlin/jvm/functions/Function0;", "e", "(Ljava/lang/String;Lkotlin/jvm/functions/Function2;ZLkotlin/jvm/functions/Function0;)Lu9/c0;", "toString", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "j", "Lkotlin/jvm/functions/Function2;", "g", "Z", "h", "Lkotlin/jvm/functions/Function0;", "i", "common_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@y0(parameters = 1)
public final class c0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f118953e = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.m
    private final String f118954a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private final Function2<h0, Integer, Unit> f118955b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f118956c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final Function0<Unit> f118957d;

    /* JADX WARN: Multi-variable type inference failed */
    public c0(@qd.m String str, @qd.m Function2<? super h0, ? super Integer, Unit> function2, boolean z10, @qd.l Function0<Unit> onClick) {
        Intrinsics.p(onClick, "onClick");
        this.f118954a = str;
        this.f118955b = function2;
        this.f118956c = z10;
        this.f118957d = onClick;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ c0 f(c0 c0Var, String str, Function2 function2, boolean z10, Function0 function0, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = c0Var.f118954a;
        }
        if ((i10 & 2) != 0) {
            function2 = c0Var.f118955b;
        }
        if ((i10 & 4) != 0) {
            z10 = c0Var.f118956c;
        }
        if ((i10 & 8) != 0) {
            function0 = c0Var.f118957d;
        }
        return c0Var.e(str, function2, z10, function0);
    }

    @qd.m
    public final String a() {
        return this.f118954a;
    }

    @qd.m
    public final Function2<h0, Integer, Unit> b() {
        return this.f118955b;
    }

    public final boolean c() {
        return this.f118956c;
    }

    @qd.l
    public final Function0<Unit> d() {
        return this.f118957d;
    }

    @qd.l
    public final c0 e(@qd.m String str, @qd.m Function2<? super h0, ? super Integer, Unit> function2, boolean z10, @qd.l Function0<Unit> onClick) {
        Intrinsics.p(onClick, "onClick");
        return new c0(str, function2, z10, onClick);
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c0)) {
            return false;
        }
        c0 c0Var = (c0) obj;
        return Intrinsics.g(this.f118954a, c0Var.f118954a) && Intrinsics.g(this.f118955b, c0Var.f118955b) && this.f118956c == c0Var.f118956c && Intrinsics.g(this.f118957d, c0Var.f118957d);
    }

    @qd.m
    public final Function2<h0, Integer, Unit> g() {
        return this.f118955b;
    }

    public final boolean h() {
        return this.f118956c;
    }

    public int hashCode() {
        String str = this.f118954a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Function2<h0, Integer, Unit> function2 = this.f118955b;
        return this.f118957d.hashCode() + y2.a(this.f118956c, (iHashCode + (function2 != null ? function2.hashCode() : 0)) * 31, 31);
    }

    @qd.l
    public final Function0<Unit> i() {
        return this.f118957d;
    }

    @qd.m
    public final String j() {
        return this.f118954a;
    }

    @qd.l
    public String toString() {
        return "MainAppDropdownItem(text=" + this.f118954a + ", content=" + this.f118955b + ", dividerAfter=" + this.f118956c + ", onClick=" + this.f118957d + ")";
    }

    public /* synthetic */ c0(String str, Function2 function2, boolean z10, Function0 function0, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : function2, (i10 & 4) != 0 ? false : z10, function0);
    }
}