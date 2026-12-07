package androidx.compose.foundation.text.input.internal;

import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: GapBuffer.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0019\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\f\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0011\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0018\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0004H\u0086\u0002¢\u0006\u0004\b\u0015\u0010\u0016J9\u0010\u001b\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u00172\b\b\u0002\u0010\u0019\u001a\u00020\u00042\b\b\u0002\u0010\u001a\u001a\u00020\u0004¢\u0006\u0004\b\u001b\u0010\u001cJ\u0019\u0010 \u001a\u00020\f2\n\u0010\u001f\u001a\u00060\u001dj\u0002`\u001e¢\u0006\u0004\b \u0010!J\r\u0010\"\u001a\u00020\u0004¢\u0006\u0004\b\"\u0010\nJ\u000f\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b$\u0010%R\u0016\u0010'\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010&R\u0016\u0010)\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010(R\u0016\u0010*\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010&R\u0016\u0010+\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010&¨\u0006,"}, d2 = {"Landroidx/compose/foundation/text/input/internal/w1;", "", "", "initBuffer", "", "initGapStart", "initGapEnd", "<init>", "([CII)V", "c", "()I", "requestSize", "", "f", "(I)V", "start", "end", "b", "(II)V", "index", "", "d", "(I)C", "", "text", "textStart", "textEnd", "g", "(IILjava/lang/CharSequence;II)V", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "builder", "a", "(Ljava/lang/StringBuilder;)V", "e", "", "toString", "()Ljava/lang/String;", "I", "capacity", "[C", "buffer", "gapStart", "gapEnd", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGapBuffer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GapBuffer.kt\nandroidx/compose/foundation/text/input/internal/GapBuffer\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,316:1\n1#2:317\n*E\n"})
final class w1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f14531a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private char[] f14532b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f14533c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f14534d;

    public w1(@qd.l char[] cArr, int i10, int i11) {
        this.f14531a = cArr.length;
        this.f14532b = cArr;
        this.f14533c = i10;
        this.f14534d = i11;
    }

    private final void b(int i10, int i11) {
        int i12 = this.f14533c;
        if (i10 < i12 && i11 <= i12) {
            int i13 = i12 - i11;
            char[] cArr = this.f14532b;
            ArraysKt.w0(cArr, cArr, this.f14534d - i13, i11, i12);
            this.f14533c = i10;
            this.f14534d -= i13;
            return;
        }
        if (i10 < i12 && i11 >= i12) {
            this.f14534d = i11 + c();
            this.f14533c = i10;
            return;
        }
        int iC = i10 + c();
        int iC2 = i11 + c();
        int i14 = this.f14534d;
        char[] cArr2 = this.f14532b;
        ArraysKt.w0(cArr2, cArr2, this.f14533c, i14, iC);
        this.f14533c += iC - i14;
        this.f14534d = iC2;
    }

    private final int c() {
        return this.f14534d - this.f14533c;
    }

    private final void f(int i10) {
        if (i10 <= c()) {
            return;
        }
        int iC = i10 - c();
        int i11 = this.f14531a;
        do {
            i11 *= 2;
        } while (i11 - this.f14531a < iC);
        char[] cArr = new char[i11];
        ArraysKt.w0(this.f14532b, cArr, 0, 0, this.f14533c);
        int i12 = this.f14531a;
        int i13 = this.f14534d;
        int i14 = i12 - i13;
        int i15 = i11 - i14;
        ArraysKt.w0(this.f14532b, cArr, i15, i13, i14 + i13);
        this.f14532b = cArr;
        this.f14531a = i11;
        this.f14534d = i15;
    }

    public static /* synthetic */ void h(w1 w1Var, int i10, int i11, CharSequence charSequence, int i12, int i13, int i14, Object obj) {
        if ((i14 & 8) != 0) {
            i12 = 0;
        }
        int i15 = i12;
        if ((i14 & 16) != 0) {
            i13 = charSequence.length();
        }
        w1Var.g(i10, i11, charSequence, i15, i13);
    }

    public final void a(@qd.l StringBuilder sb2) {
        sb2.append(this.f14532b, 0, this.f14533c);
        char[] cArr = this.f14532b;
        int i10 = this.f14534d;
        sb2.append(cArr, i10, this.f14531a - i10);
    }

    public final char d(int i10) {
        int i11 = this.f14533c;
        return i10 < i11 ? this.f14532b[i10] : this.f14532b[(i10 - i11) + this.f14534d];
    }

    public final int e() {
        return this.f14531a - c();
    }

    public final void g(int i10, int i11, @qd.l CharSequence charSequence, int i12, int i13) {
        int i14 = i13 - i12;
        f(i14 - (i11 - i10));
        b(i10, i11);
        j7.a(charSequence, this.f14532b, this.f14533c, i12, i13);
        this.f14533c += i14;
    }

    @qd.l
    public String toString() {
        return "";
    }
}