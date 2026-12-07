package androidx.compose.runtime.tooling;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: SourceInformation.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\f\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0016\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0002¢\u0006\u0004\b\u001a\u0010\u0005J\u0017\u0010\u001c\u001a\u00020\b2\b\b\u0002\u0010\u001b\u001a\u00020\u0013¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\u0006¢\u0006\u0004\b\u001e\u0010\u001fJ\r\u0010 \u001a\u00020\u000f¢\u0006\u0004\b \u0010!R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\"\u001a\u0004\b#\u0010\u0019R\"\u0010(\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010\u001d¨\u0006)"}, d2 = {"Landroidx/compose/runtime/tooling/g0;", "", "", "data", "<init>", "(Ljava/lang/String;)V", "", "char", "", "e", "(C)V", "message", "", "n", "(Ljava/lang/String;)Ljava/lang/Void;", "", "h", "(C)Z", "separator", "", "k", "(Ljava/lang/String;)I", "l", "(Ljava/lang/String;)Ljava/lang/String;", "m", "()Ljava/lang/String;", "j", "count", "a", "(I)V", "d", "()C", "c", "()Z", "Ljava/lang/String;", "f", "b", "I", "g", "()I", "i", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final String f31396a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f31397b;

    public g0(@qd.l String str) {
        this.f31396a = str;
    }

    public static /* synthetic */ void b(g0 g0Var, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = 1;
        }
        g0Var.a(i10);
    }

    public final void a(int i10) {
        this.f31397b += i10;
    }

    public final boolean c() {
        return this.f31397b >= this.f31396a.length();
    }

    public final char d() {
        return this.f31396a.charAt(this.f31397b);
    }

    public final void e(char c10) throws d0 {
        if (h(c10)) {
            return;
        }
        n(f0.a("expected ", c10));
        throw null;
    }

    @qd.l
    public final String f() {
        return this.f31396a;
    }

    public final int g() {
        return this.f31397b;
    }

    public final boolean h(char c10) {
        return this.f31397b < this.f31396a.length() && this.f31396a.charAt(this.f31397b) == c10;
    }

    public final void i(int i10) {
        this.f31397b = i10;
    }

    public final void j(@qd.l String str) {
        while (this.f31397b < this.f31396a.length() && !StringsKt.m3(str, this.f31396a.charAt(this.f31397b), false, 2, null)) {
            this.f31397b++;
        }
    }

    public final int k(@qd.l String str) throws d0 {
        Integer numP1 = StringsKt.p1(l(str));
        if (numP1 != null) {
            return numP1.intValue();
        }
        n("expected int");
        throw null;
    }

    @qd.l
    public final String l(@qd.l String str) {
        int i10 = this.f31397b;
        j(str);
        int i11 = this.f31397b;
        if (i11 <= i10) {
            return "";
        }
        String strSubstring = this.f31396a.substring(i10, i11);
        Intrinsics.o(strSubstring, "substring(...)");
        return strSubstring;
    }

    @qd.l
    public final String m() {
        String str = this.f31396a;
        String strSubstring = str.substring(this.f31397b, str.length());
        Intrinsics.o(strSubstring, "substring(...)");
        return strSubstring;
    }

    @qd.l
    public final Void n(@qd.l String str) throws d0 {
        int iMin = Math.min(this.f31397b, this.f31396a.length());
        StringBuilder sbA = androidx.appcompat.view.g.a("Error while parsing source information: ", str, " at ");
        String strSubstring = this.f31396a.substring(0, iMin);
        Intrinsics.o(strSubstring, "substring(...)");
        sbA.append(strSubstring);
        sbA.append('|');
        String strSubstring2 = this.f31396a.substring(iMin);
        Intrinsics.o(strSubstring2, "substring(...)");
        sbA.append(strSubstring2);
        throw new d0(sbA.toString());
    }
}