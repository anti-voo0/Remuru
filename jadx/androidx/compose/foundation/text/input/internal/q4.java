package androidx.compose.foundation.text.input.internal;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: GapBuffer.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\f\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b\u0001\u0018\u0000 &2\u00020\u0001:\u0001\u001aB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J9\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0005H\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0013\u001a\u00020\u00012\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0001¢\u0006\u0004\b\u001a\u0010\u001bR\u0016\u0010\u0002\u001a\u00020\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001cR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u001eR\u0016\u0010\"\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0016\u0010#\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010!R\u0014\u0010%\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b \u0010$¨\u0006'"}, d2 = {"Landroidx/compose/foundation/text/input/internal/q4;", "", "text", "<init>", "(Ljava/lang/CharSequence;)V", "", "start", "end", "textStart", "textEnd", "", "d", "(IILjava/lang/CharSequence;II)V", "index", "", "b", "(I)C", "startIndex", "endIndex", "subSequence", "(II)Ljava/lang/CharSequence;", "", "toString", "()Ljava/lang/String;", "other", "", "a", "(Ljava/lang/CharSequence;)Z", "Ljava/lang/CharSequence;", "Landroidx/compose/foundation/text/input/internal/w1;", "Landroidx/compose/foundation/text/input/internal/w1;", "buffer", "c", "I", "bufStart", "bufEnd", "()I", "length", "e", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nGapBuffer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GapBuffer.kt\nandroidx/compose/foundation/text/input/internal/PartialGapBuffer\n+ 2 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n*L\n1#1,316:1\n97#2,4:317\n97#2,4:321\n97#2,4:325\n97#2,4:329\n*S KotlinDebug\n*F\n+ 1 GapBuffer.kt\nandroidx/compose/foundation/text/input/internal/PartialGapBuffer\n*L\n231#1:317,4\n232#1:321,4\n233#1:325,4\n234#1:329,4\n*E\n"})
public final class q4 implements CharSequence {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    public static final a f14162e = new a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f14163f = 8;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f14164g = 255;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f14165h = 64;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f14166i = -1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private CharSequence f14167a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private w1 f14168b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f14169c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f14170d = -1;

    /* JADX INFO: compiled from: GapBuffer.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\u0006¨\u0006\t"}, d2 = {"Landroidx/compose/foundation/text/input/internal/q4$a;", "", "<init>", "()V", "", "BUF_SIZE", "I", "SURROUNDING_SIZE", "NOWHERE", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public q4(@qd.l CharSequence charSequence) {
        this.f14167a = charSequence;
    }

    public static /* synthetic */ void e(q4 q4Var, int i10, int i11, CharSequence charSequence, int i12, int i13, int i14, Object obj) {
        if ((i14 & 8) != 0) {
            i12 = 0;
        }
        int i15 = i12;
        if ((i14 & 16) != 0) {
            i13 = charSequence.length();
        }
        q4Var.d(i10, i11, charSequence, i15, i13);
    }

    public final boolean a(@qd.l CharSequence charSequence) {
        return Intrinsics.g(toString(), charSequence.toString());
    }

    public char b(int i10) {
        w1 w1Var = this.f14168b;
        if (w1Var == null) {
            return this.f14167a.charAt(i10);
        }
        if (i10 < this.f14169c) {
            return this.f14167a.charAt(i10);
        }
        int iE = w1Var.e();
        int i11 = this.f14169c;
        return i10 < iE + i11 ? w1Var.d(i10 - i11) : this.f14167a.charAt(i10 - ((iE - this.f14170d) + i11));
    }

    public int c() {
        w1 w1Var = this.f14168b;
        return w1Var == null ? this.f14167a.length() : (this.f14167a.length() - (this.f14170d - this.f14169c)) + w1Var.e();
    }

    @Override // java.lang.CharSequence
    public final /* bridge */ char charAt(int i10) {
        return b(i10);
    }

    public final void d(int i10, int i11, @qd.l CharSequence charSequence, int i12, int i13) {
        if (!(i10 <= i11)) {
            androidx.compose.foundation.internal.g.g("start=" + i10 + " > end=" + i11);
        }
        if (!(i12 <= i13)) {
            androidx.compose.foundation.internal.g.g("textStart=" + i12 + " > textEnd=" + i13);
        }
        if (!(i10 >= 0)) {
            androidx.compose.foundation.internal.g.g("start must be non-negative, but was " + i10);
        }
        if (!(i12 >= 0)) {
            androidx.compose.foundation.internal.g.g("textStart must be non-negative, but was " + i12);
        }
        w1 w1Var = this.f14168b;
        int i14 = i13 - i12;
        if (w1Var != null) {
            int i15 = this.f14169c;
            int i16 = i10 - i15;
            int i17 = i11 - i15;
            if (i16 >= 0 && i17 <= w1Var.e()) {
                w1Var.g(i16, i17, charSequence, i12, i13);
                return;
            }
            this.f14167a = toString();
            this.f14168b = null;
            this.f14169c = -1;
            this.f14170d = -1;
            d(i10, i11, charSequence, i12, i13);
            return;
        }
        int iMax = Math.max(255, i14 + 128);
        char[] cArr = new char[iMax];
        int iMin = Math.min(i10, 64);
        int iMin2 = Math.min(this.f14167a.length() - i11, 64);
        int i18 = i10 - iMin;
        j7.a(this.f14167a, cArr, 0, i18, i10);
        int i19 = iMax - iMin2;
        int i20 = iMin2 + i11;
        j7.a(this.f14167a, cArr, i19, i11, i20);
        j7.a(charSequence, cArr, iMin, i12, i13);
        this.f14168b = new w1(cArr, iMin + i14, i19);
        this.f14169c = i18;
        this.f14170d = i20;
    }

    @Override // java.lang.CharSequence
    public final /* bridge */ int length() {
        return c();
    }

    @Override // java.lang.CharSequence
    @qd.l
    public CharSequence subSequence(int i10, int i11) {
        return toString().subSequence(i10, i11);
    }

    @Override // java.lang.CharSequence
    @qd.l
    public String toString() {
        w1 w1Var = this.f14168b;
        if (w1Var == null) {
            return this.f14167a.toString();
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f14167a, 0, this.f14169c);
        w1Var.a(sb2);
        CharSequence charSequence = this.f14167a;
        sb2.append(charSequence, this.f14170d, charSequence.length());
        return sb2.toString();
    }
}