package androidx.compose.foundation.text.input;

import androidx.compose.foundation.text.input.internal.j7;
import androidx.compose.runtime.internal.y0;
import androidx.compose.ui.text.f;
import androidx.compose.ui.text.t4;
import androidx.compose.ui.text.u4;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: TextFieldCharSequence.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\f\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0019\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0017\b\u0001\u0018\u00002\u00020\u0001Bw\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0001\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0016\b\u0002\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006\u0012\u001a\b\u0002\u0010\r\u001a\u0014\u0012\u000e\u0012\f\u0012\u0004\u0012\u00020\u000b0\nj\u0002`\f\u0018\u00010\t\u0012\u001a\b\u0002\u0010\u000e\u001a\u0014\u0012\u000e\u0012\f\u0012\u0004\u0012\u00020\u000b0\nj\u0002`\f\u0018\u00010\t¢\u0006\u0004\b\u000f\u0010\u0010J\u0018\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0096\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0018\u001a\u00020\u00012\u0006\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u0001¢\u0006\u0004\b\u001f\u0010 J-\u0010'\u001a\u00020&2\u0006\u0010\"\u001a\u00020!2\u0006\u0010#\u001a\u00020\u00112\u0006\u0010$\u001a\u00020\u00112\u0006\u0010%\u001a\u00020\u0011¢\u0006\u0004\b'\u0010(J\r\u0010)\u001a\u00020\u001e¢\u0006\u0004\b)\u0010*J\u001a\u0010,\u001a\u00020\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010+H\u0096\u0002¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\u0011H\u0016¢\u0006\u0004\b.\u0010/R)\u0010\r\u001a\u0014\u0012\u000e\u0012\f\u0012\u0004\u0012\u00020\u000b0\nj\u0002`\f\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u001f\u00100\u001a\u0004\b1\u00102R)\u0010\u000e\u001a\u0014\u0012\u000e\u0012\f\u0012\u0004\u0012\u00020\u000b0\nj\u0002`\f\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u0014\u00100\u001a\u0004\b3\u00102R\u0017\u0010\u0002\u001a\u00020\u00018\u0006¢\u0006\f\n\u0004\b1\u00104\u001a\u0004\b5\u00106R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b7\u0010=R%\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b;\u0010@R\u0014\u0010A\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b>\u0010/¨\u0006B"}, d2 = {"Landroidx/compose/foundation/text/input/m;", "", "text", "Landroidx/compose/ui/text/t4;", "selection", "composition", "Lkotlin/Pair;", "Landroidx/compose/foundation/text/input/t;", "highlight", "", "Landroidx/compose/ui/text/f$e;", "Landroidx/compose/ui/text/f$a;", "Landroidx/compose/foundation/text/input/PlacedAnnotation;", "composingAnnotations", "outputAnnotations", "<init>", "(Ljava/lang/CharSequence;JLandroidx/compose/ui/text/t4;Lkotlin/Pair;Ljava/util/List;Ljava/util/List;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "index", "", "b", "(I)C", "startIndex", "endIndex", "subSequence", "(II)Ljava/lang/CharSequence;", "", "toString", "()Ljava/lang/String;", "other", "", "a", "(Ljava/lang/CharSequence;)Z", "", "destination", "destinationOffset", "sourceStartIndex", "sourceEndIndex", "", "k", "([CIII)V", "j", "()Z", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "Ljava/util/List;", "c", "()Ljava/util/List;", "g", "Ljava/lang/CharSequence;", "i", "()Ljava/lang/CharSequence;", "d", "J", "h", "()J", "e", "Landroidx/compose/ui/text/t4;", "()Landroidx/compose/ui/text/t4;", "f", "Lkotlin/Pair;", "()Lkotlin/Pair;", "length", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
public final class m implements CharSequence {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f14617g = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.m
    private final List<f.e<f.a>> f14618a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private final List<f.e<f.a>> f14619b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final CharSequence f14620c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f14621d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.m
    private final t4 f14622e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.m
    private final Pair<t, t4> f14623f;

    public /* synthetic */ m(CharSequence charSequence, long j10, t4 t4Var, Pair pair, List list, List list2, DefaultConstructorMarker defaultConstructorMarker) {
        this(charSequence, j10, t4Var, pair, list, list2);
    }

    public final boolean a(@qd.l CharSequence charSequence) {
        return StringsKt.O1(this.f14620c, charSequence);
    }

    public char b(int i10) {
        return this.f14620c.charAt(i10);
    }

    @qd.m
    public final List<f.e<f.a>> c() {
        return this.f14618a;
    }

    @Override // java.lang.CharSequence
    public final char charAt(int i10) {
        return this.f14620c.charAt(i10);
    }

    @qd.m
    public final t4 d() {
        return this.f14622e;
    }

    @qd.m
    public final Pair<t, t4> e() {
        return this.f14623f;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || m.class != obj.getClass()) {
            return false;
        }
        m mVar = (m) obj;
        if (t4.g(this.f14621d, mVar.f14621d) && Intrinsics.g(this.f14622e, mVar.f14622e) && Intrinsics.g(this.f14623f, mVar.f14623f) && Intrinsics.g(this.f14618a, mVar.f14618a)) {
            return StringsKt.O1(this.f14620c, mVar.f14620c);
        }
        return false;
    }

    public int f() {
        return this.f14620c.length();
    }

    @qd.m
    public final List<f.e<f.a>> g() {
        return this.f14619b;
    }

    public final long h() {
        return this.f14621d;
    }

    public int hashCode() {
        int iO = (t4.o(this.f14621d) + (this.f14620c.hashCode() * 31)) * 31;
        t4 t4Var = this.f14622e;
        int iHashCode = (iO + (t4Var != null ? Long.hashCode(t4Var.r()) : 0)) * 31;
        Pair<t, t4> pair = this.f14623f;
        int iHashCode2 = (iHashCode + (pair != null ? pair.hashCode() : 0)) * 31;
        List<f.e<f.a>> list = this.f14618a;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    @qd.l
    public final CharSequence i() {
        return this.f14620c;
    }

    public final boolean j() {
        return this.f14623f == null;
    }

    public final void k(@qd.l char[] cArr, int i10, int i11, int i12) {
        j7.a(this.f14620c, cArr, i10, i11, i12);
    }

    @Override // java.lang.CharSequence
    public final int length() {
        return this.f14620c.length();
    }

    @Override // java.lang.CharSequence
    @qd.l
    public CharSequence subSequence(int i10, int i11) {
        return this.f14620c.subSequence(i10, i11);
    }

    @Override // java.lang.CharSequence
    @qd.l
    public String toString() {
        return this.f14620c.toString();
    }

    private m(CharSequence charSequence, long j10, t4 t4Var, Pair<t, t4> pair, List<f.e<f.a>> list, List<f.e<f.a>> list2) {
        this.f14618a = list;
        this.f14619b = list2;
        this.f14620c = charSequence instanceof m ? ((m) charSequence).f14620c : charSequence;
        this.f14621d = u4.c(j10, 0, charSequence.length());
        this.f14622e = t4Var != null ? t4.b(u4.c(t4Var.r(), 0, charSequence.length())) : null;
        this.f14623f = pair != null ? Pair.d(pair, null, t4.b(u4.c(pair.f().r(), 0, charSequence.length())), 1, null) : null;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public m(CharSequence charSequence, long j10, t4 t4Var, Pair pair, List list, List list2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        List list3;
        List list4;
        t4 t4Var2;
        Pair pair2;
        charSequence = (i10 & 1) != 0 ? "" : charSequence;
        if ((i10 & 2) != 0) {
            t4.f37106b.getClass();
            j10 = t4.f37107c;
        }
        t4Var = (i10 & 4) != 0 ? null : t4Var;
        pair = (i10 & 8) != 0 ? null : pair;
        list = (i10 & 16) != 0 ? null : list;
        if ((i10 & 32) != 0) {
            list3 = null;
            pair2 = pair;
            list4 = list;
            t4Var2 = t4Var;
        } else {
            list3 = list2;
            list4 = list;
            t4Var2 = t4Var;
            pair2 = pair;
        }
        this(charSequence, j10, t4Var2, pair2, list4, list3);
    }
}