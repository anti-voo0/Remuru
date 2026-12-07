package u9;

import androidx.compose.animation.y2;
import androidx.compose.runtime.h0;
import androidx.compose.runtime.internal.y0;
import androidx.compose.ui.g0;
import androidx.compose.ui.graphics.h2;
import androidx.compose.ui.graphics.j5;
import kotlin.Metadata;
import kotlin.ULong;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MainAppDialogConfig.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0015\b\u0087\b\u0018\u00002\u00020\u0001B\u009b\u0001\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\u0013\b\u0002\u0010\b\u001a\r\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0002\b\u0007\u0012\u0013\b\u0002\u0010\t\u001a\r\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0002\b\u0007\u0012\u0015\b\u0002\u0010\n\u001a\u000f\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002¢\u0006\u0002\b\u0007\u0012\u0015\b\u0002\u0010\u000b\u001a\u000f\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002¢\u0006\u0002\b\u0007\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0016\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u001b\u0010\u0018\u001a\r\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0002\b\u0007HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u001b\u0010\u001a\u001a\r\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0002\b\u0007HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0019J\u001d\u0010\u001b\u001a\u000f\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002¢\u0006\u0002\b\u0007HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0019J\u001d\u0010\u001c\u001a\u000f\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002¢\u0006\u0002\b\u0007HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u0019J\u0012\u0010\u001d\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0012\u0010!\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0004\b!\u0010\"J¦\u0001\u0010#\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0013\b\u0002\u0010\b\u001a\r\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0002\b\u00072\u0013\b\u0002\u0010\t\u001a\r\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0002\b\u00072\u0015\b\u0002\u0010\n\u001a\u000f\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002¢\u0006\u0002\b\u00072\u0015\b\u0002\u0010\u000b\u001a\u000f\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002¢\u0006\u0002\b\u00072\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÆ\u0001¢\u0006\u0004\b#\u0010$J\u0010\u0010&\u001a\u00020%HÖ\u0001¢\u0006\u0004\b&\u0010'J\u0010\u0010)\u001a\u00020(HÖ\u0001¢\u0006\u0004\b)\u0010*J\u001a\u0010,\u001a\u00020\u00052\b\u0010+\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b,\u0010-R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010.\u001a\u0004\b/\u0010\u0015R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0016\u00100\u001a\u0004\b1\u0010\u0017R\"\u0010\b\u001a\r\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0002\b\u00078\u0006¢\u0006\f\n\u0004\b\u0018\u00102\u001a\u0004\b3\u0010\u0019R\"\u0010\t\u001a\r\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0002\b\u00078\u0006¢\u0006\f\n\u0004\b\u001a\u00102\u001a\u0004\b4\u0010\u0019R$\u0010\n\u001a\u000f\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002¢\u0006\u0002\b\u00078\u0006¢\u0006\f\n\u0004\b\u001b\u00102\u001a\u0004\b5\u0010\u0019R$\u0010\u000b\u001a\u000f\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002¢\u0006\u0002\b\u00078\u0006¢\u0006\f\n\u0004\b\u001c\u00102\u001a\u0004\b6\u0010\u0019R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\u001d\u00107\u001a\u0004\b8\u0010\u001eR\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b\u001f\u00109\u001a\u0004\b:\u0010 R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b!\u0010;\u001a\u0004\b<\u0010\"¨\u0006="}, d2 = {"Lu9/g;", "", "Lkotlin/Function0;", "", "onDismissRequest", "", "cancelable", "Landroidx/compose/runtime/q;", "title", "content", "dismissButton", "confirmButton", "Landroidx/compose/ui/g0;", "modifier", "Landroidx/compose/ui/graphics/h2;", "containerColor", "Landroidx/compose/ui/graphics/j5;", "shape", "<init>", "(Lkotlin/jvm/functions/Function0;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/g0;Landroidx/compose/ui/graphics/h2;Landroidx/compose/ui/graphics/j5;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "a", "()Lkotlin/jvm/functions/Function0;", "b", "()Z", "c", "()Lkotlin/jvm/functions/Function2;", "d", "e", "f", "g", "()Landroidx/compose/ui/g0;", "h", "()Landroidx/compose/ui/graphics/h2;", "i", "()Landroidx/compose/ui/graphics/j5;", "j", "(Lkotlin/jvm/functions/Function0;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/g0;Landroidx/compose/ui/graphics/h2;Landroidx/compose/ui/graphics/j5;)Lu9/g;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Lkotlin/jvm/functions/Function0;", "r", "Z", "l", "Lkotlin/jvm/functions/Function2;", "t", "o", "p", "m", "Landroidx/compose/ui/g0;", "q", "Landroidx/compose/ui/graphics/h2;", "n", "Landroidx/compose/ui/graphics/j5;", "s", "common_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@y0(parameters = 1)
public final class g {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f118969j = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final Function0<Unit> f118970a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f118971b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final Function2<h0, Integer, Unit> f118972c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final Function2<h0, Integer, Unit> f118973d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.m
    private final Function2<h0, Integer, Unit> f118974e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.m
    private final Function2<h0, Integer, Unit> f118975f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.m
    private final g0 f118976g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.m
    private final h2 f118977h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.m
    private final j5 f118978i;

    public /* synthetic */ g(Function0 function0, boolean z10, Function2 function2, Function2 function22, Function2 function23, Function2 function24, g0 g0Var, h2 h2Var, j5 j5Var, DefaultConstructorMarker defaultConstructorMarker) {
        this(function0, z10, function2, function22, function23, function24, g0Var, h2Var, j5Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ g k(g gVar, Function0 function0, boolean z10, Function2 function2, Function2 function22, Function2 function23, Function2 function24, g0 g0Var, h2 h2Var, j5 j5Var, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            function0 = gVar.f118970a;
        }
        if ((i10 & 2) != 0) {
            z10 = gVar.f118971b;
        }
        if ((i10 & 4) != 0) {
            function2 = gVar.f118972c;
        }
        if ((i10 & 8) != 0) {
            function22 = gVar.f118973d;
        }
        if ((i10 & 16) != 0) {
            function23 = gVar.f118974e;
        }
        if ((i10 & 32) != 0) {
            function24 = gVar.f118975f;
        }
        if ((i10 & 64) != 0) {
            g0Var = gVar.f118976g;
        }
        if ((i10 & 128) != 0) {
            h2Var = gVar.f118977h;
        }
        if ((i10 & 256) != 0) {
            j5Var = gVar.f118978i;
        }
        h2 h2Var2 = h2Var;
        j5 j5Var2 = j5Var;
        Function2 function25 = function24;
        g0 g0Var2 = g0Var;
        Function2 function26 = function23;
        Function2 function27 = function2;
        return gVar.j(function0, z10, function27, function22, function26, function25, g0Var2, h2Var2, j5Var2);
    }

    @qd.l
    public final Function0<Unit> a() {
        return this.f118970a;
    }

    public final boolean b() {
        return this.f118971b;
    }

    @qd.l
    public final Function2<h0, Integer, Unit> c() {
        return this.f118972c;
    }

    @qd.l
    public final Function2<h0, Integer, Unit> d() {
        return this.f118973d;
    }

    @qd.m
    public final Function2<h0, Integer, Unit> e() {
        return this.f118974e;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return Intrinsics.g(this.f118970a, gVar.f118970a) && this.f118971b == gVar.f118971b && Intrinsics.g(this.f118972c, gVar.f118972c) && Intrinsics.g(this.f118973d, gVar.f118973d) && Intrinsics.g(this.f118974e, gVar.f118974e) && Intrinsics.g(this.f118975f, gVar.f118975f) && Intrinsics.g(this.f118976g, gVar.f118976g) && Intrinsics.g(this.f118977h, gVar.f118977h) && Intrinsics.g(this.f118978i, gVar.f118978i);
    }

    @qd.m
    public final Function2<h0, Integer, Unit> f() {
        return this.f118975f;
    }

    @qd.m
    public final g0 g() {
        return this.f118976g;
    }

    @qd.m
    public final h2 h() {
        return this.f118977h;
    }

    public int hashCode() {
        int iHashCode = (this.f118973d.hashCode() + ((this.f118972c.hashCode() + y2.a(this.f118971b, this.f118970a.hashCode() * 31, 31)) * 31)) * 31;
        Function2<h0, Integer, Unit> function2 = this.f118974e;
        int iHashCode2 = (iHashCode + (function2 == null ? 0 : function2.hashCode())) * 31;
        Function2<h0, Integer, Unit> function22 = this.f118975f;
        int iHashCode3 = (iHashCode2 + (function22 == null ? 0 : function22.hashCode())) * 31;
        g0 g0Var = this.f118976g;
        int iHashCode4 = (iHashCode3 + (g0Var == null ? 0 : g0Var.hashCode())) * 31;
        h2 h2Var = this.f118977h;
        int iU = (iHashCode4 + (h2Var == null ? 0 : ULong.u(h2Var.M()))) * 31;
        j5 j5Var = this.f118978i;
        return iU + (j5Var != null ? j5Var.hashCode() : 0);
    }

    @qd.m
    public final j5 i() {
        return this.f118978i;
    }

    @qd.l
    public final g j(@qd.l Function0<Unit> onDismissRequest, boolean z10, @qd.l Function2<? super h0, ? super Integer, Unit> title, @qd.l Function2<? super h0, ? super Integer, Unit> content, @qd.m Function2<? super h0, ? super Integer, Unit> function2, @qd.m Function2<? super h0, ? super Integer, Unit> function22, @qd.m g0 g0Var, @qd.m h2 h2Var, @qd.m j5 j5Var) {
        Intrinsics.p(onDismissRequest, "onDismissRequest");
        Intrinsics.p(title, "title");
        Intrinsics.p(content, "content");
        return new g(onDismissRequest, z10, title, content, function2, function22, g0Var, h2Var, j5Var);
    }

    public final boolean l() {
        return this.f118971b;
    }

    @qd.m
    public final Function2<h0, Integer, Unit> m() {
        return this.f118975f;
    }

    @qd.m
    public final h2 n() {
        return this.f118977h;
    }

    @qd.l
    public final Function2<h0, Integer, Unit> o() {
        return this.f118973d;
    }

    @qd.m
    public final Function2<h0, Integer, Unit> p() {
        return this.f118974e;
    }

    @qd.m
    public final g0 q() {
        return this.f118976g;
    }

    @qd.l
    public final Function0<Unit> r() {
        return this.f118970a;
    }

    @qd.m
    public final j5 s() {
        return this.f118978i;
    }

    @qd.l
    public final Function2<h0, Integer, Unit> t() {
        return this.f118972c;
    }

    @qd.l
    public String toString() {
        return "MainAppDialogConfig(onDismissRequest=" + this.f118970a + ", cancelable=" + this.f118971b + ", title=" + this.f118972c + ", content=" + this.f118973d + ", dismissButton=" + this.f118974e + ", confirmButton=" + this.f118975f + ", modifier=" + this.f118976g + ", containerColor=" + this.f118977h + ", shape=" + this.f118978i + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    private g(Function0<Unit> onDismissRequest, boolean z10, Function2<? super h0, ? super Integer, Unit> title, Function2<? super h0, ? super Integer, Unit> content, Function2<? super h0, ? super Integer, Unit> function2, Function2<? super h0, ? super Integer, Unit> function22, g0 g0Var, h2 h2Var, j5 j5Var) {
        Intrinsics.p(onDismissRequest, "onDismissRequest");
        Intrinsics.p(title, "title");
        Intrinsics.p(content, "content");
        this.f118970a = onDismissRequest;
        this.f118971b = z10;
        this.f118972c = title;
        this.f118973d = content;
        this.f118974e = function2;
        this.f118975f = function22;
        this.f118976g = g0Var;
        this.f118977h = h2Var;
        this.f118978i = j5Var;
    }

    public /* synthetic */ g(Function0 function0, boolean z10, Function2 function2, Function2 function22, Function2 function23, Function2 function24, g0 g0Var, h2 h2Var, j5 j5Var, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(function0, (i10 & 2) != 0 ? true : z10, (i10 & 4) != 0 ? c.f118950a.d() : function2, (i10 & 8) != 0 ? c.f118950a.c() : function22, (i10 & 16) != 0 ? null : function23, (i10 & 32) != 0 ? null : function24, (i10 & 64) != 0 ? null : g0Var, (i10 & 128) != 0 ? null : h2Var, (i10 & 256) != 0 ? null : j5Var);
    }
}