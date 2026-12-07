package androidx.compose.ui.text.android;

import android.text.Layout;
import android.text.TextUtils;
import androidx.camera.core.impl.r3;
import androidx.compose.animation.core.r1;
import java.text.Bidi;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: LayoutHelper.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\f\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010!\n\u0000\n\u0002\u0010\u0018\n\u0002\b\u0002\n\u0002\u0010\u0019\n\u0002\b\u0007\b\u0001\u0018\u00002\u00020\u0001:\u0001\u0013B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0011\u001a\u00020\u0006¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0016\u001a\u00020\u00062\b\b\u0001\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u0015\u001a\u00020\b¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\u00062\b\b\u0001\u0010\u0011\u001a\u00020\u0006¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u00062\b\b\u0001\u0010\u0011\u001a\u00020\u0006¢\u0006\u0004\b\u001a\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\b2\b\b\u0001\u0010\u0011\u001a\u00020\u0006¢\u0006\u0004\b\u001b\u0010\u001cJ%\u0010\u001e\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\b¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010!\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u0006¢\u0006\u0004\b!\u0010\u0019J\u001d\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\"2\u0006\u0010 \u001a\u00020\u0006H\u0000¢\u0006\u0004\b$\u0010%J\u0015\u0010'\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020&¢\u0006\u0004\b'\u0010(R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010)\u001a\u0004\b*\u0010+R\u001a\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00060,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010-R\u001c\u00100\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010-R\u0014\u00103\u001a\u0002018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u00102R\u0018\u00106\u001a\u0004\u0018\u0001048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u00105R\u0017\u0010:\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b!\u00107\u001a\u0004\b8\u00109¨\u0006;"}, d2 = {"Landroidx/compose/ui/text/android/j0;", "", "Landroid/text/Layout;", "layout", "<init>", "(Landroid/text/Layout;)V", "", "offset", "", "primary", "", "b", "(IZ)F", "lineEnd", "lineStart", "n", "(II)I", "paragraphIndex", "Ljava/text/Bidi;", "a", "(I)Ljava/text/Bidi;", "upstream", "i", "(IZ)I", "k", "(I)I", "h", "m", "(I)Z", "usePrimaryDirection", "c", "(IZZ)F", "lineIndex", "f", "", "Landroidx/compose/ui/text/android/j0$a;", "e", "(I)[Landroidx/compose/ui/text/android/j0$a;", "", "l", "(C)Z", "Landroid/text/Layout;", "d", "()Landroid/text/Layout;", "", "Ljava/util/List;", "paragraphEnds", "", "paragraphBidi", "", "[Z", "bidiProcessedParagraphs", "", "[C", "tmpBuffer", "I", "g", "()I", "paragraphCount", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nLayoutHelper.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LayoutHelper.android.kt\nandroidx/compose/ui/text/android/LayoutHelper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,433:1\n1#2:434\n1682#3,6:435\n1682#3,6:441\n*S KotlinDebug\n*F\n+ 1 LayoutHelper.android.kt\nandroidx/compose/ui/text/android/LayoutHelper\n*L\n283#1:435,6\n324#1:441,6\n*E\n"})
public final class j0 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f36194g = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final Layout f36195a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final List<Integer> f36196b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final List<Bidi> f36197c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final boolean[] f36198d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.m
    private char[] f36199e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f36200f;

    /* JADX INFO: compiled from: LayoutHelper.android.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\f\b\u0081\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0010\u0010\f\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ.\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\nJ\u001a\u0010\u0015\u001a\u00020\u00052\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0017\u001a\u0004\b\u0018\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0017\u001a\u0004\b\u0019\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\f\u0010\u001a\u001a\u0004\b\u001b\u0010\r¨\u0006\u001c"}, d2 = {"Landroidx/compose/ui/text/android/j0$a;", "", "", "start", "end", "", "isRtl", "<init>", "(IIZ)V", "a", "()I", "b", "c", "()Z", "d", "(IIZ)Landroidx/compose/ui/text/android/j0$a;", "", "toString", "()Ljava/lang/String;", "hashCode", "other", "equals", "(Ljava/lang/Object;)Z", "I", "g", "f", "Z", "h", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @androidx.compose.runtime.internal.y0(parameters = 1)
    public static final class a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final int f36201d = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f36202a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f36203b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f36204c;

        public a(int i10, int i11, boolean z10) {
            this.f36202a = i10;
            this.f36203b = i11;
            this.f36204c = z10;
        }

        public static a e(a aVar, int i10, int i11, boolean z10, int i12, Object obj) {
            if ((i12 & 1) != 0) {
                i10 = aVar.f36202a;
            }
            if ((i12 & 2) != 0) {
                i11 = aVar.f36203b;
            }
            if ((i12 & 4) != 0) {
                z10 = aVar.f36204c;
            }
            aVar.getClass();
            return new a(i10, i11, z10);
        }

        public final int a() {
            return this.f36202a;
        }

        public final int b() {
            return this.f36203b;
        }

        public final boolean c() {
            return this.f36204c;
        }

        @qd.l
        public final a d(int i10, int i11, boolean z10) {
            return new a(i10, i11, z10);
        }

        public boolean equals(@qd.m Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f36202a == aVar.f36202a && this.f36203b == aVar.f36203b && this.f36204c == aVar.f36204c;
        }

        public final int f() {
            return this.f36203b;
        }

        public final int g() {
            return this.f36202a;
        }

        public final boolean h() {
            return this.f36204c;
        }

        public int hashCode() {
            return Boolean.hashCode(this.f36204c) + r1.a(this.f36203b, Integer.hashCode(this.f36202a) * 31, 31);
        }

        @qd.l
        public String toString() {
            StringBuilder sb2 = new StringBuilder("BidiRun(start=");
            sb2.append(this.f36202a);
            sb2.append(", end=");
            sb2.append(this.f36203b);
            sb2.append(", isRtl=");
            return r3.a(sb2, this.f36204c, ')');
        }
    }

    public j0(@qd.l Layout layout) {
        this.f36195a = layout;
        ArrayList arrayList = new ArrayList();
        int length = 0;
        do {
            int iI3 = StringsKt.I3(this.f36195a.getText(), '\n', length, false, 4, null);
            length = iI3 < 0 ? this.f36195a.getText().length() : iI3 + 1;
            arrayList.add(Integer.valueOf(length));
        } while (length < this.f36195a.getText().length());
        this.f36196b = arrayList;
        int size = arrayList.size();
        ArrayList arrayList2 = new ArrayList(size);
        for (int i10 = 0; i10 < size; i10++) {
            arrayList2.add(null);
        }
        this.f36197c = arrayList2;
        this.f36198d = new boolean[this.f36196b.size()];
        this.f36200f = this.f36196b.size();
    }

    private final float b(int i10, boolean z10) {
        int lineEnd = this.f36195a.getLineEnd(this.f36195a.getLineForOffset(i10));
        if (i10 > lineEnd) {
            i10 = lineEnd;
        }
        return z10 ? this.f36195a.getPrimaryHorizontal(i10) : this.f36195a.getSecondaryHorizontal(i10);
    }

    public static /* synthetic */ int j(j0 j0Var, int i10, boolean z10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z10 = false;
        }
        return j0Var.i(i10, z10);
    }

    private final int n(int i10, int i11) {
        while (i10 > i11 && l(this.f36195a.getText().charAt(i10 - 1))) {
            i10--;
        }
        return i10;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0060  */
    @qd.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Bidi a(int i10) {
        Bidi bidi;
        if (this.f36198d[i10]) {
            return this.f36197c.get(i10);
        }
        int iIntValue = i10 == 0 ? 0 : this.f36196b.get(i10 - 1).intValue();
        int iIntValue2 = this.f36196b.get(i10).intValue();
        int i11 = iIntValue2 - iIntValue;
        char[] cArr = this.f36199e;
        if (cArr == null || cArr.length < i11) {
            cArr = new char[i11];
        }
        char[] cArr2 = cArr;
        TextUtils.getChars(this.f36195a.getText(), iIntValue, iIntValue2, cArr2, 0);
        if (Bidi.requiresBidi(cArr2, 0, i11)) {
            bidi = new Bidi(cArr2, 0, null, 0, i11, m(i10) ? 1 : 0);
            if (bidi.getRunCount() == 1) {
                bidi = null;
            }
        }
        this.f36197c.set(i10, bidi);
        this.f36198d[i10] = true;
        if (bidi != null) {
            char[] cArr3 = this.f36199e;
            cArr2 = cArr2 == cArr3 ? null : cArr3;
        }
        this.f36199e = cArr2;
        return bidi;
    }

    public final float c(int i10, boolean z10, boolean z11) {
        int iN = i10;
        if (!z11) {
            return b(i10, z10);
        }
        int iA = i0.a(this.f36195a, iN, z11);
        int lineStart = this.f36195a.getLineStart(iA);
        int lineEnd = this.f36195a.getLineEnd(iA);
        if (iN != lineStart && iN != lineEnd) {
            return b(i10, z10);
        }
        if (iN == 0 || iN == this.f36195a.getText().length()) {
            return b(i10, z10);
        }
        int i11 = i(iN, z11);
        boolean zM = m(i11);
        int iN2 = n(lineEnd, lineStart);
        int iK = k(i11);
        int i12 = lineStart - iK;
        int i13 = iN2 - iK;
        Bidi bidiA = a(i11);
        Bidi bidiCreateLineBidi = bidiA != null ? bidiA.createLineBidi(i12, i13) : null;
        boolean z12 = false;
        if (bidiCreateLineBidi == null || bidiCreateLineBidi.getRunCount() == 1) {
            boolean zIsRtlCharAt = this.f36195a.isRtlCharAt(lineStart);
            if (z10 || zM == zIsRtlCharAt) {
                zM = !zM;
            }
            if (iN == lineStart) {
                z12 = zM;
            } else if (!zM) {
                z12 = true;
            }
            Layout layout = this.f36195a;
            return z12 ? layout.getLineLeft(iA) : layout.getLineRight(iA);
        }
        int runCount = bidiCreateLineBidi.getRunCount();
        a[] aVarArr = new a[runCount];
        for (int i14 = 0; i14 < runCount; i14++) {
            aVarArr[i14] = new a(bidiCreateLineBidi.getRunStart(i14) + lineStart, bidiCreateLineBidi.getRunLimit(i14) + lineStart, bidiCreateLineBidi.getRunLevel(i14) % 2 == 1);
        }
        int runCount2 = bidiCreateLineBidi.getRunCount();
        byte[] bArr = new byte[runCount2];
        for (int i15 = 0; i15 < runCount2; i15++) {
            bArr[i15] = (byte) bidiCreateLineBidi.getRunLevel(i15);
        }
        Bidi.reorderVisually(bArr, 0, aVarArr, 0, runCount);
        int i16 = -1;
        if (iN == lineStart) {
            int i17 = 0;
            while (true) {
                if (i17 >= runCount) {
                    break;
                }
                if (aVarArr[i17].g() == iN) {
                    i16 = i17;
                    break;
                }
                i17++;
            }
            a aVar = aVarArr[i16];
            if (z10 || zM == aVar.h()) {
                zM = !zM;
            }
            return (i16 == 0 && zM) ? this.f36195a.getLineLeft(iA) : (i16 != ArraysKt.Oe(aVarArr) || zM) ? zM ? this.f36195a.getPrimaryHorizontal(aVarArr[i16 - 1].g()) : this.f36195a.getPrimaryHorizontal(aVarArr[i16 + 1].g()) : this.f36195a.getLineRight(iA);
        }
        if (iN > iN2) {
            iN = n(iN, lineStart);
        }
        int i18 = 0;
        while (true) {
            if (i18 >= runCount) {
                break;
            }
            if (aVarArr[i18].f() == iN) {
                i16 = i18;
                break;
            }
            i18++;
        }
        a aVar2 = aVarArr[i16];
        if (!z10 && zM != aVar2.h()) {
            zM = !zM;
        }
        return (i16 == 0 && zM) ? this.f36195a.getLineLeft(iA) : (i16 != ArraysKt.Oe(aVarArr) || zM) ? zM ? this.f36195a.getPrimaryHorizontal(aVarArr[i16 - 1].f()) : this.f36195a.getPrimaryHorizontal(aVarArr[i16 + 1].f()) : this.f36195a.getLineRight(iA);
    }

    @qd.l
    public final Layout d() {
        return this.f36195a;
    }

    @qd.l
    public final a[] e(int i10) {
        Bidi bidiCreateLineBidi;
        int lineStart = this.f36195a.getLineStart(i10);
        int lineEnd = this.f36195a.getLineEnd(i10);
        int iJ = j(this, lineStart, false, 2, null);
        int iK = k(iJ);
        int i11 = lineStart - iK;
        int i12 = lineEnd - iK;
        Bidi bidiA = a(iJ);
        if (bidiA == null || (bidiCreateLineBidi = bidiA.createLineBidi(i11, i12)) == null) {
            return new a[]{new a(lineStart, lineEnd, this.f36195a.isRtlCharAt(lineStart))};
        }
        int runCount = bidiCreateLineBidi.getRunCount();
        a[] aVarArr = new a[runCount];
        for (int i13 = 0; i13 < runCount; i13++) {
            int runStart = bidiCreateLineBidi.getRunStart(i13) + lineStart;
            int runLimit = bidiCreateLineBidi.getRunLimit(i13) + lineStart;
            boolean z10 = true;
            if (bidiCreateLineBidi.getRunLevel(i13) % 2 != 1) {
                z10 = false;
            }
            aVarArr[i13] = new a(runStart, runLimit, z10);
        }
        return aVarArr;
    }

    public final int f(int i10) {
        return n(this.f36195a.getLineEnd(i10), this.f36195a.getLineStart(i10));
    }

    public final int g() {
        return this.f36200f;
    }

    public final int h(@androidx.annotation.g0(from = 0) int i10) {
        return this.f36196b.get(i10).intValue();
    }

    public final int i(@androidx.annotation.g0(from = 0) int i10, boolean z10) {
        int iA = CollectionsKt.A(this.f36196b, Integer.valueOf(i10), 0, 0, 6, null);
        int i11 = iA < 0 ? -(iA + 1) : iA + 1;
        if (z10 && i11 > 0) {
            int i12 = i11 - 1;
            if (i10 == this.f36196b.get(i12).intValue()) {
                return i12;
            }
        }
        return i11;
    }

    public final int k(@androidx.annotation.g0(from = 0) int i10) {
        if (i10 == 0) {
            return 0;
        }
        return this.f36196b.get(i10 - 1).intValue();
    }

    public final boolean l(char c10) {
        if (c10 == ' ' || c10 == '\n' || c10 == 5760) {
            return true;
        }
        return (Intrinsics.t(c10, 8192) >= 0 && Intrinsics.t(c10, 8202) <= 0 && c10 != 8199) || c10 == 8287 || c10 == 12288;
    }

    public final boolean m(@androidx.annotation.g0(from = 0) int i10) {
        return this.f36195a.getParagraphDirection(this.f36195a.getLineForOffset(k(i10))) == -1;
    }
}