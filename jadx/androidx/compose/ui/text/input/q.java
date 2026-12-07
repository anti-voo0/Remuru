package androidx.compose.ui.text.input;

import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: GapBuffer.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0019\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\f\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0011\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0018\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0004H\u0086\u0002¢\u0006\u0004\b\u0015\u0010\u0016J%\u0010\u0019\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001e\u001a\u00020\f2\n\u0010\u001d\u001a\u00060\u001bj\u0002`\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\r\u0010 \u001a\u00020\u0004¢\u0006\u0004\b \u0010\nJ\u000f\u0010!\u001a\u00020\u0017H\u0016¢\u0006\u0004\b!\u0010\"R\u0016\u0010$\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010#R\u0016\u0010&\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010%R\u0016\u0010'\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010#R\u0016\u0010(\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010#¨\u0006)"}, d2 = {"Landroidx/compose/ui/text/input/q;", "", "", "initBuffer", "", "initGapStart", "initGapEnd", "<init>", "([CII)V", "c", "()I", "requestSize", "", "f", "(I)V", "start", "end", "b", "(II)V", "index", "", "d", "(I)C", "", "text", "g", "(IILjava/lang/String;)V", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "builder", "a", "(Ljava/lang/StringBuilder;)V", "e", "toString", "()Ljava/lang/String;", "I", "capacity", "[C", "buffer", "gapStart", "gapEnd", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGapBuffer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GapBuffer.kt\nandroidx/compose/ui/text/input/GapBuffer\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,318:1\n1#2:319\n*E\n"})
final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f36742a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private char[] f36743b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f36744c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f36745d;

    public q(@qd.l char[] cArr, int i10, int i11) {
        this.f36742a = cArr.length;
        this.f36743b = cArr;
        this.f36744c = i10;
        this.f36745d = i11;
    }

    private final void b(int i10, int i11) {
        int i12 = this.f36744c;
        if (i10 < i12 && i11 <= i12) {
            int i13 = i12 - i11;
            char[] cArr = this.f36743b;
            ArraysKt.w0(cArr, cArr, this.f36745d - i13, i11, i12);
            this.f36744c = i10;
            this.f36745d -= i13;
            return;
        }
        if (i10 < i12 && i11 >= i12) {
            this.f36745d = i11 + c();
            this.f36744c = i10;
            return;
        }
        int iC = i10 + c();
        int iC2 = i11 + c();
        int i14 = this.f36745d;
        char[] cArr2 = this.f36743b;
        ArraysKt.w0(cArr2, cArr2, this.f36744c, i14, iC);
        this.f36744c += iC - i14;
        this.f36745d = iC2;
    }

    private final int c() {
        return this.f36745d - this.f36744c;
    }

    private final void f(int i10) {
        if (i10 <= c()) {
            return;
        }
        int iC = i10 - c();
        int i11 = this.f36742a;
        do {
            i11 *= 2;
        } while (i11 - this.f36742a < iC);
        char[] cArr = new char[i11];
        ArraysKt.w0(this.f36743b, cArr, 0, 0, this.f36744c);
        int i12 = this.f36742a;
        int i13 = this.f36745d;
        int i14 = i12 - i13;
        int i15 = i11 - i14;
        ArraysKt.w0(this.f36743b, cArr, i15, i13, i14 + i13);
        this.f36743b = cArr;
        this.f36742a = i11;
        this.f36745d = i15;
    }

    public final void a(@qd.l StringBuilder sb2) {
        sb2.append(this.f36743b, 0, this.f36744c);
        char[] cArr = this.f36743b;
        int i10 = this.f36745d;
        sb2.append(cArr, i10, this.f36742a - i10);
    }

    public final char d(int i10) {
        int i11 = this.f36744c;
        return i10 < i11 ? this.f36743b[i10] : this.f36743b[(i10 - i11) + this.f36745d];
    }

    public final int e() {
        return this.f36742a - c();
    }

    public final void g(int i10, int i11, @qd.l String str) {
        f(str.length() - (i11 - i10));
        b(i10, i11);
        r.b(str, this.f36743b, this.f36744c);
        this.f36744c = str.length() + this.f36744c;
    }

    @qd.l
    public String toString() {
        return "";
    }
}