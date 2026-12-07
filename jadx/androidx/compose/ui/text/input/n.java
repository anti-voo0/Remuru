package androidx.compose.ui.text.input;

import androidx.camera.camera2.internal.o3;
import androidx.compose.ui.text.t4;
import androidx.compose.ui.text.u4;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: EditingBuffer.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\f\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u001b\b\u0007\u0018\u0000 42\u00020\u0001:\u0001\u001dB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\u0019\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\b\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0000¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0080\u0002¢\u0006\u0004\b\u0010\u0010\u0011J'\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0015\u0010\u0016J'\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\bH\u0000¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\rH\u0000¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\rH\u0000¢\u0006\u0004\b\u001b\u0010\u001aJ\u001f\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\rH\u0000¢\u0006\u0004\b\u001c\u0010\u001aJ\u000f\u0010\u001d\u001a\u00020\u0014H\u0000¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0014H\u0000¢\u0006\u0004\b\u001f\u0010\u001eJ\u000f\u0010 \u001a\u00020\bH\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\"\u0010#R\u0014\u0010&\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010%R*\u0010-\u001a\u00020\r2\u0006\u0010'\u001a\u00020\r8\u0000@BX\u0080\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R*\u00100\u001a\u00020\r2\u0006\u0010'\u001a\u00020\r8\u0000@BX\u0080\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010(\u001a\u0004\b.\u0010*\"\u0004\b/\u0010,R$\u00102\u001a\u00020\r2\u0006\u0010'\u001a\u00020\r8\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b\u0010\u0010(\u001a\u0004\b1\u0010*R$\u00105\u001a\u00020\r2\u0006\u0010'\u001a\u00020\r8\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b3\u0010(\u001a\u0004\b4\u0010*R\u0016\u00107\u001a\u0004\u0018\u00010\u00048@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b3\u00106R\u0014\u0010\u0005\u001a\u00020\u00048@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b8\u00109R$\u0010:\u001a\u00020\r2\u0006\u0010:\u001a\u00020\r8@@@X\u0080\u000e¢\u0006\f\u001a\u0004\b;\u0010*\"\u0004\b<\u0010,R\u0014\u0010>\u001a\u00020\r8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b=\u0010*¨\u0006?"}, d2 = {"Landroidx/compose/ui/text/input/n;", "", "Landroidx/compose/ui/text/f;", "text", "Landroidx/compose/ui/text/t4;", "selection", "<init>", "(Landroidx/compose/ui/text/f;JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "(Ljava/lang/String;JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "m", "()Z", "", "index", "", "d", "(I)C", "start", "end", "", "n", "(IILandroidx/compose/ui/text/f;)V", "o", "(IILjava/lang/String;)V", "c", "(II)V", "r", "p", "a", "()V", "b", "toString", "()Ljava/lang/String;", "u", "()Landroidx/compose/ui/text/f;", "Landroidx/compose/ui/text/input/n0;", "Landroidx/compose/ui/text/input/n0;", "gapBuffer", "value", "I", "l", "()I", "t", "(I)V", "selectionStart", "k", "s", "selectionEnd", "g", "compositionStart", "e", "f", "compositionEnd", "()Landroidx/compose/ui/text/t4;", "composition", "j", "()J", "cursor", "h", "q", "i", "length", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nEditingBuffer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EditingBuffer.kt\nandroidx/compose/ui/text/input/EditingBuffer\n+ 2 InlineClassHelper.kt\nandroidx/compose/ui/text/internal/InlineClassHelperKt\n*L\n1#1,382:1\n118#2,4:383\n118#2,4:387\n*S KotlinDebug\n*F\n+ 1 EditingBuffer.kt\nandroidx/compose/ui/text/input/EditingBuffer\n*L\n50#1:383,4\n59#1:387,4\n*E\n"})
public final class n {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    public static final a f36720f = new a();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f36721g = 8;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f36722h = -1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final n0 f36723a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f36724b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f36725c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f36726d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f36727e;

    /* JADX INFO: compiled from: EditingBuffer.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/ui/text/input/n$a;", "", "<init>", "()V", "", "NOWHERE", "I", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public /* synthetic */ n(androidx.compose.ui.text.f fVar, long j10, DefaultConstructorMarker defaultConstructorMarker) {
        this(fVar, j10);
    }

    private final void s(int i10) {
        if (!(i10 >= 0)) {
            z0.a.e("Cannot set selectionEnd to a negative value: " + i10);
        }
        this.f36725c = i10;
    }

    private final void t(int i10) {
        if (!(i10 >= 0)) {
            z0.a.e("Cannot set selectionStart to a negative value: " + i10);
        }
        this.f36724b = i10;
    }

    public final void a() {
        o(this.f36726d, this.f36727e, "");
        this.f36726d = -1;
        this.f36727e = -1;
    }

    public final void b() {
        this.f36726d = -1;
        this.f36727e = -1;
    }

    public final void c(int i10, int i11) {
        long jB = u4.b(i10, i11);
        this.f36723a.d(i10, i11, "");
        long jA = o.a(u4.b(this.f36724b, this.f36725c), jB);
        t(t4.l(jA));
        s(t4.k(jA));
        if (m()) {
            long jA2 = o.a(u4.b(this.f36726d, this.f36727e), jB);
            if (t4.h(jA2)) {
                b();
            } else {
                this.f36726d = t4.l(jA2);
                this.f36727e = t4.k(jA2);
            }
        }
    }

    public final char d(int i10) {
        return this.f36723a.a(i10);
    }

    @qd.m
    public final t4 e() {
        if (m()) {
            return t4.b(u4.b(this.f36726d, this.f36727e));
        }
        return null;
    }

    public final int f() {
        return this.f36727e;
    }

    public final int g() {
        return this.f36726d;
    }

    public final int h() {
        int i10 = this.f36724b;
        int i11 = this.f36725c;
        if (i10 == i11) {
            return i11;
        }
        return -1;
    }

    public final int i() {
        return this.f36723a.b();
    }

    public final long j() {
        return u4.b(this.f36724b, this.f36725c);
    }

    public final int k() {
        return this.f36725c;
    }

    public final int l() {
        return this.f36724b;
    }

    public final boolean m() {
        return this.f36726d != -1;
    }

    public final void n(int i10, int i11, @qd.l androidx.compose.ui.text.f fVar) {
        o(i10, i11, fVar.m());
    }

    public final void o(int i10, int i11, @qd.l String str) {
        if (i10 < 0 || i10 > this.f36723a.b()) {
            StringBuilder sbA = o3.a("start (", i10, ") offset is outside of text region ");
            sbA.append(this.f36723a.b());
            throw new IndexOutOfBoundsException(sbA.toString());
        }
        if (i11 < 0 || i11 > this.f36723a.b()) {
            StringBuilder sbA2 = o3.a("end (", i11, ") offset is outside of text region ");
            sbA2.append(this.f36723a.b());
            throw new IndexOutOfBoundsException(sbA2.toString());
        }
        if (i10 > i11) {
            throw new IllegalArgumentException(androidx.compose.foundation.text.input.j.a("Do not set reversed range: ", i10, " > ", i11));
        }
        this.f36723a.d(i10, i11, str);
        t(str.length() + i10);
        s(str.length() + i10);
        this.f36726d = -1;
        this.f36727e = -1;
    }

    public final void p(int i10, int i11) {
        if (i10 < 0 || i10 > this.f36723a.b()) {
            StringBuilder sbA = o3.a("start (", i10, ") offset is outside of text region ");
            sbA.append(this.f36723a.b());
            throw new IndexOutOfBoundsException(sbA.toString());
        }
        if (i11 < 0 || i11 > this.f36723a.b()) {
            StringBuilder sbA2 = o3.a("end (", i11, ") offset is outside of text region ");
            sbA2.append(this.f36723a.b());
            throw new IndexOutOfBoundsException(sbA2.toString());
        }
        if (i10 >= i11) {
            throw new IllegalArgumentException(androidx.compose.foundation.text.input.j.a("Do not set reversed or empty range: ", i10, " > ", i11));
        }
        this.f36726d = i10;
        this.f36727e = i11;
    }

    public final void q(int i10) {
        r(i10, i10);
    }

    public final void r(int i10, int i11) {
        if (i10 < 0 || i10 > this.f36723a.b()) {
            StringBuilder sbA = o3.a("start (", i10, ") offset is outside of text region ");
            sbA.append(this.f36723a.b());
            throw new IndexOutOfBoundsException(sbA.toString());
        }
        if (i11 < 0 || i11 > this.f36723a.b()) {
            StringBuilder sbA2 = o3.a("end (", i11, ") offset is outside of text region ");
            sbA2.append(this.f36723a.b());
            throw new IndexOutOfBoundsException(sbA2.toString());
        }
        if (i10 > i11) {
            throw new IllegalArgumentException(androidx.compose.foundation.text.input.j.a("Do not set reversed range: ", i10, " > ", i11));
        }
        t(i10);
        s(i11);
    }

    @qd.l
    public String toString() {
        return this.f36723a.toString();
    }

    @qd.l
    public final androidx.compose.ui.text.f u() {
        return new androidx.compose.ui.text.f(this.f36723a.toString(), null, 2, null);
    }

    public /* synthetic */ n(String str, long j10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, j10);
    }

    private n(androidx.compose.ui.text.f fVar, long j10) {
        this.f36723a = new n0(fVar.m());
        this.f36724b = t4.l(j10);
        this.f36725c = t4.k(j10);
        this.f36726d = -1;
        this.f36727e = -1;
        int iL = t4.l(j10);
        int iK = t4.k(j10);
        if (iL >= 0 && iL <= fVar.length()) {
            if (iK < 0 || iK > fVar.length()) {
                StringBuilder sbA = o3.a("end (", iK, ") offset is outside of text region ");
                sbA.append(fVar.length());
                throw new IndexOutOfBoundsException(sbA.toString());
            }
            if (iL > iK) {
                throw new IllegalArgumentException(androidx.compose.foundation.text.input.j.a("Do not set reversed range: ", iL, " > ", iK));
            }
            return;
        }
        StringBuilder sbA2 = o3.a("start (", iL, ") offset is outside of text region ");
        sbA2.append(fVar.length());
        throw new IndexOutOfBoundsException(sbA2.toString());
    }

    private n(String str, long j10) {
        this(new androidx.compose.ui.text.f(str, null, 2, null), j10);
    }
}