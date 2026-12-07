package u9;

import androidx.compose.foundation.h4;
import androidx.compose.runtime.h0;
import androidx.compose.runtime.internal.y0;
import androidx.compose.ui.g0;
import androidx.compose.ui.graphics.h2;
import java.util.List;
import kotlin.Metadata;
import kotlin.ULong;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: MainAppDropdownConfig.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001Bp\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0015\b\u0002\u0010\b\u001a\u000f\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0002\b\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0011\u001a\u00020\r\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0013\u0010\u0014J\u0016\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u0017\u001a\u000f\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0002\b\u0007HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\rHÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u000fHÆ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\rHÆ\u0003¢\u0006\u0004\b!\u0010\u001eJ\u0012\u0010\"\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\"\u0010\u001aJy\u0010#\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0015\b\u0002\u0010\b\u001a\u000f\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0002\b\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\r2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0004\b#\u0010$J\u0010\u0010%\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b%\u0010\u001cJ\u0010\u0010'\u001a\u00020&HÖ\u0001¢\u0006\u0004\b'\u0010(J\u001a\u0010+\u001a\u00020*2\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b+\u0010,R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010-\u001a\u0004\b.\u0010\u0016R$\u0010\b\u001a\u000f\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0002\b\u00078\u0006¢\u0006\f\n\u0004\b\u0017\u0010/\u001a\u0004\b0\u0010\u0018R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u0019\u00101\u001a\u0004\b2\u0010\u001aR\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\u001b\u00103\u001a\u0004\b4\u0010\u001cR\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u001d\u00105\u001a\u0004\b6\u0010\u001eR\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u001f\u00107\u001a\u0004\b8\u0010 R\u0017\u0010\u0011\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b!\u00105\u001a\u0004\b9\u0010\u001eR\u0019\u0010\u0012\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\"\u00101\u001a\u0004\b:\u0010\u001a¨\u0006;"}, d2 = {"Lu9/s;", "", "", "Lu9/c0;", "items", "Lkotlin/Function0;", "", "Landroidx/compose/runtime/q;", "anchor", "Landroidx/compose/ui/graphics/h2;", "contentColor", "", "contentDescription", "Landroidx/compose/ui/g0;", "menuModifier", "Landroidx/compose/ui/unit/k;", "offset", "dividerModifier", "dividerColor", "<init>", "(Ljava/util/List;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/graphics/h2;Ljava/lang/String;Landroidx/compose/ui/g0;JLandroidx/compose/ui/g0;Landroidx/compose/ui/graphics/h2;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "a", "()Ljava/util/List;", "b", "()Lkotlin/jvm/functions/Function2;", "c", "()Landroidx/compose/ui/graphics/h2;", "d", "()Ljava/lang/String;", "e", "()Landroidx/compose/ui/g0;", "f", "()J", "g", "h", "i", "(Ljava/util/List;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/graphics/h2;Ljava/lang/String;Landroidx/compose/ui/g0;JLandroidx/compose/ui/g0;Landroidx/compose/ui/graphics/h2;)Lu9/s;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "p", "Lkotlin/jvm/functions/Function2;", "k", "Landroidx/compose/ui/graphics/h2;", "l", "Ljava/lang/String;", "m", "Landroidx/compose/ui/g0;", "q", "J", "r", "o", "n", "common_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@y0(parameters = 0)
@SourceDebugExtension({"SMAP\nMainAppDropdownConfig.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MainAppDropdownConfig.kt\ncom/sand/airdroidkid/common/ui/chatui/component/MainAppDropdownConfig\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,142:1\n118#2:143\n193#2:144\n53#3,3:145\n*S KotlinDebug\n*F\n+ 1 MainAppDropdownConfig.kt\ncom/sand/airdroidkid/common/ui/chatui/component/MainAppDropdownConfig\n*L\n47#1:143\n47#1:144\n47#1:145,3\n*E\n"})
public final class s {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f119003i = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final List<c0> f119004a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private final Function2<h0, Integer, Unit> f119005b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.m
    private final h2 f119006c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.m
    private final String f119007d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final g0 f119008e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f119009f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private final g0 f119010g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.m
    private final h2 f119011h;

    public /* synthetic */ s(List list, Function2 function2, h2 h2Var, String str, g0 g0Var, long j10, g0 g0Var2, h2 h2Var2, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, function2, h2Var, str, g0Var, j10, g0Var2, h2Var2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ s j(s sVar, List list, Function2 function2, h2 h2Var, String str, g0 g0Var, long j10, g0 g0Var2, h2 h2Var2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = sVar.f119004a;
        }
        if ((i10 & 2) != 0) {
            function2 = sVar.f119005b;
        }
        if ((i10 & 4) != 0) {
            h2Var = sVar.f119006c;
        }
        if ((i10 & 8) != 0) {
            str = sVar.f119007d;
        }
        if ((i10 & 16) != 0) {
            g0Var = sVar.f119008e;
        }
        if ((i10 & 32) != 0) {
            j10 = sVar.f119009f;
        }
        if ((i10 & 64) != 0) {
            g0Var2 = sVar.f119010g;
        }
        if ((i10 & 128) != 0) {
            h2Var2 = sVar.f119011h;
        }
        long j11 = j10;
        String str2 = str;
        g0 g0Var3 = g0Var;
        h2 h2Var3 = h2Var;
        return sVar.i(list, function2, h2Var3, str2, g0Var3, j11, g0Var2, h2Var2);
    }

    @qd.l
    public final List<c0> a() {
        return this.f119004a;
    }

    @qd.m
    public final Function2<h0, Integer, Unit> b() {
        return this.f119005b;
    }

    @qd.m
    public final h2 c() {
        return this.f119006c;
    }

    @qd.m
    public final String d() {
        return this.f119007d;
    }

    @qd.l
    public final g0 e() {
        return this.f119008e;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return Intrinsics.g(this.f119004a, sVar.f119004a) && Intrinsics.g(this.f119005b, sVar.f119005b) && Intrinsics.g(this.f119006c, sVar.f119006c) && Intrinsics.g(this.f119007d, sVar.f119007d) && Intrinsics.g(this.f119008e, sVar.f119008e) && androidx.compose.ui.unit.k.h(this.f119009f, sVar.f119009f) && Intrinsics.g(this.f119010g, sVar.f119010g) && Intrinsics.g(this.f119011h, sVar.f119011h);
    }

    public final long f() {
        return this.f119009f;
    }

    @qd.l
    public final g0 g() {
        return this.f119010g;
    }

    @qd.m
    public final h2 h() {
        return this.f119011h;
    }

    public int hashCode() {
        int iHashCode = this.f119004a.hashCode() * 31;
        Function2<h0, Integer, Unit> function2 = this.f119005b;
        int iHashCode2 = (iHashCode + (function2 == null ? 0 : function2.hashCode())) * 31;
        h2 h2Var = this.f119006c;
        int iU = (iHashCode2 + (h2Var == null ? 0 : ULong.u(h2Var.M()))) * 31;
        String str = this.f119007d;
        int iHashCode3 = (this.f119010g.hashCode() + h4.a(this.f119009f, (this.f119008e.hashCode() + ((iU + (str == null ? 0 : str.hashCode())) * 31)) * 31, 31)) * 31;
        h2 h2Var2 = this.f119011h;
        return iHashCode3 + (h2Var2 != null ? ULong.u(h2Var2.M()) : 0);
    }

    @qd.l
    public final s i(@qd.l List<c0> items, @qd.m Function2<? super h0, ? super Integer, Unit> function2, @qd.m h2 h2Var, @qd.m String str, @qd.l g0 menuModifier, long j10, @qd.l g0 dividerModifier, @qd.m h2 h2Var2) {
        Intrinsics.p(items, "items");
        Intrinsics.p(menuModifier, "menuModifier");
        Intrinsics.p(dividerModifier, "dividerModifier");
        return new s(items, function2, h2Var, str, menuModifier, j10, dividerModifier, h2Var2);
    }

    @qd.m
    public final Function2<h0, Integer, Unit> k() {
        return this.f119005b;
    }

    @qd.m
    public final h2 l() {
        return this.f119006c;
    }

    @qd.m
    public final String m() {
        return this.f119007d;
    }

    @qd.m
    public final h2 n() {
        return this.f119011h;
    }

    @qd.l
    public final g0 o() {
        return this.f119010g;
    }

    @qd.l
    public final List<c0> p() {
        return this.f119004a;
    }

    @qd.l
    public final g0 q() {
        return this.f119008e;
    }

    public final long r() {
        return this.f119009f;
    }

    @qd.l
    public String toString() {
        return "MainAppDropdownConfig(items=" + this.f119004a + ", anchor=" + this.f119005b + ", contentColor=" + this.f119006c + ", contentDescription=" + this.f119007d + ", menuModifier=" + this.f119008e + ", offset=" + androidx.compose.ui.unit.k.q(this.f119009f) + ", dividerModifier=" + this.f119010g + ", dividerColor=" + this.f119011h + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    private s(List<c0> items, Function2<? super h0, ? super Integer, Unit> function2, h2 h2Var, String str, g0 menuModifier, long j10, g0 dividerModifier, h2 h2Var2) {
        Intrinsics.p(items, "items");
        Intrinsics.p(menuModifier, "menuModifier");
        Intrinsics.p(dividerModifier, "dividerModifier");
        this.f119004a = items;
        this.f119005b = function2;
        this.f119006c = h2Var;
        this.f119007d = str;
        this.f119008e = menuModifier;
        this.f119009f = j10;
        this.f119010g = dividerModifier;
        this.f119011h = h2Var2;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public s(List list, Function2 function2, h2 h2Var, String str, g0 g0Var, long j10, g0 g0Var2, h2 h2Var2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        long jFloatToRawIntBits;
        list = (i10 & 1) != 0 ? EmptyList.f107855a : list;
        Function2 function22 = (i10 & 2) != 0 ? null : function2;
        h2 h2Var3 = (i10 & 4) != 0 ? null : h2Var;
        String str2 = (i10 & 8) != 0 ? null : str;
        g0 g0Var3 = (i10 & 16) != 0 ? g0.O : g0Var;
        if ((i10 & 32) != 0) {
            float f10 = 0;
            jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f10)) << 32) | (((long) Float.floatToRawIntBits(f10)) & 4294967295L);
        } else {
            jFloatToRawIntBits = j10;
        }
        this(list, function22, h2Var3, str2, g0Var3, jFloatToRawIntBits, (i10 & 64) != 0 ? g0.O : g0Var2, (i10 & 128) != 0 ? null : h2Var2);
    }
}