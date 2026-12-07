package androidx.emoji2.text;

import android.text.Editable;
import android.text.Selection;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.method.MetaKeyKeyListener;
import android.view.KeyEvent;
import android.view.inputmethod.InputConnection;
import androidx.annotation.c1;
import androidx.annotation.g0;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.annotation.x0;
import androidx.emoji2.text.g;
import androidx.emoji2.text.q;
import java.util.Arrays;
import java.util.Set;

/* JADX INFO: compiled from: EmojiProcessor.java */
/* JADX INFO: loaded from: classes2.dex */
@androidx.annotation.d
@c1({c1.a.LIBRARY})
@x0(19)
final class k {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f45627f = 1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f45628g = 2;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f45629h = 3;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int f45630i = 16;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @o0
    private final g.m f45631a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @o0
    private final q f45632b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @o0
    private g.f f45633c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f45634d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @q0
    private final int[] f45635e;

    /* JADX INFO: compiled from: EmojiProcessor.java */
    @x0(19)
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final int f45636a = -1;

        private a() {
        }

        static int a(CharSequence charSequence, int i10, int i11) {
            int length = charSequence.length();
            if (i10 < 0 || length < i10 || i11 < 0) {
                return -1;
            }
            while (true) {
                boolean z10 = false;
                while (i11 != 0) {
                    i10--;
                    if (i10 < 0) {
                        return z10 ? -1 : 0;
                    }
                    char cCharAt = charSequence.charAt(i10);
                    if (z10) {
                        if (!Character.isHighSurrogate(cCharAt)) {
                            return -1;
                        }
                        i11--;
                    } else if (!Character.isSurrogate(cCharAt)) {
                        i11--;
                    } else {
                        if (Character.isHighSurrogate(cCharAt)) {
                            return -1;
                        }
                        z10 = true;
                    }
                }
                return i10;
            }
        }

        static int b(CharSequence charSequence, int i10, int i11) {
            int length = charSequence.length();
            if (i10 < 0 || length < i10 || i11 < 0) {
                return -1;
            }
            while (true) {
                boolean z10 = false;
                while (i11 != 0) {
                    if (i10 >= length) {
                        if (z10) {
                            return -1;
                        }
                        return length;
                    }
                    char cCharAt = charSequence.charAt(i10);
                    if (z10) {
                        if (!Character.isLowSurrogate(cCharAt)) {
                            return -1;
                        }
                        i11--;
                        i10++;
                    } else if (!Character.isSurrogate(cCharAt)) {
                        i11--;
                        i10++;
                    } else {
                        if (Character.isLowSurrogate(cCharAt)) {
                            return -1;
                        }
                        i10++;
                        z10 = true;
                    }
                }
                return i10;
            }
        }
    }

    /* JADX INFO: compiled from: EmojiProcessor.java */
    private static class b implements c<u> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @q0
        public u f45637a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final g.m f45638b;

        b(@q0 u uVar, g.m mVar) {
            this.f45637a = uVar;
            this.f45638b = mVar;
        }

        @Override // androidx.emoji2.text.k.c
        public boolean b(@o0 CharSequence charSequence, int i10, int i11, s sVar) {
            if (sVar.m()) {
                return true;
            }
            if (this.f45637a == null) {
                this.f45637a = new u(charSequence instanceof Spannable ? (Spannable) charSequence : new SpannableString(charSequence));
            }
            this.f45637a.setSpan(this.f45638b.a(sVar), i10, i11, 33);
            return true;
        }

        @Override // androidx.emoji2.text.k.c
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public u a() {
            return this.f45637a;
        }
    }

    /* JADX INFO: compiled from: EmojiProcessor.java */
    private interface c<T> {
        T a();

        boolean b(@o0 CharSequence charSequence, int i10, int i11, s sVar);
    }

    /* JADX INFO: compiled from: EmojiProcessor.java */
    private static class d implements c<d> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f45639a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f45640b = -1;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f45641c = -1;

        d(int i10) {
            this.f45639a = i10;
        }

        @Override // androidx.emoji2.text.k.c
        public boolean b(@o0 CharSequence charSequence, int i10, int i11, s sVar) {
            int i12 = this.f45639a;
            if (i10 > i12 || i12 >= i11) {
                return i11 <= i12;
            }
            this.f45640b = i10;
            this.f45641c = i11;
            return false;
        }

        @Override // androidx.emoji2.text.k.c
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public d a() {
            return this;
        }
    }

    /* JADX INFO: compiled from: EmojiProcessor.java */
    private static class e implements c<e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f45642a;

        e(String str) {
            this.f45642a = str;
        }

        @Override // androidx.emoji2.text.k.c
        public boolean b(@o0 CharSequence charSequence, int i10, int i11, s sVar) {
            if (!TextUtils.equals(charSequence.subSequence(i10, i11), this.f45642a)) {
                return true;
            }
            sVar.o(true);
            return false;
        }

        @Override // androidx.emoji2.text.k.c
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public e a() {
            return this;
        }
    }

    /* JADX INFO: compiled from: EmojiProcessor.java */
    static final class f {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final int f45643i = 1;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final int f45644j = 2;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f45645a = 1;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final q.a f45646b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private q.a f45647c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private q.a f45648d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f45649e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f45650f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final boolean f45651g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final int[] f45652h;

        f(q.a aVar, boolean z10, int[] iArr) {
            this.f45646b = aVar;
            this.f45647c = aVar;
            this.f45651g = z10;
            this.f45652h = iArr;
        }

        private static boolean d(int i10) {
            return i10 == 65039;
        }

        private static boolean f(int i10) {
            return i10 == 65038;
        }

        private int g() {
            this.f45645a = 1;
            this.f45647c = this.f45646b;
            this.f45650f = 0;
            return 1;
        }

        private boolean h() {
            if (this.f45647c.b().l() || d(this.f45649e)) {
                return true;
            }
            if (this.f45651g) {
                if (this.f45652h == null) {
                    return true;
                }
                if (Arrays.binarySearch(this.f45652h, this.f45647c.b().b(0)) < 0) {
                    return true;
                }
            }
            return false;
        }

        int a(int i10) {
            q.a aVarA = this.f45647c.a(i10);
            int i11 = 1;
            if (this.f45645a == 2) {
                if (aVarA != null) {
                    this.f45647c = aVarA;
                    this.f45650f++;
                } else if (f(i10)) {
                    g();
                } else if (!d(i10)) {
                    if (this.f45647c.b() == null) {
                        g();
                    } else if (this.f45650f != 1 || h()) {
                        this.f45648d = this.f45647c;
                        g();
                        i11 = 3;
                    } else {
                        g();
                    }
                }
                i11 = 2;
            } else if (aVarA == null) {
                g();
            } else {
                this.f45645a = 2;
                this.f45647c = aVarA;
                this.f45650f = 1;
                i11 = 2;
            }
            this.f45649e = i10;
            return i11;
        }

        s b() {
            return this.f45647c.b();
        }

        s c() {
            return this.f45648d.b();
        }

        boolean e() {
            if (this.f45645a != 2 || this.f45647c.b() == null) {
                return false;
            }
            return this.f45650f > 1 || h();
        }
    }

    k(@o0 q qVar, @o0 g.m mVar, @o0 g.f fVar, boolean z10, @q0 int[] iArr, @o0 Set<int[]> set) {
        this.f45631a = mVar;
        this.f45632b = qVar;
        this.f45633c = fVar;
        this.f45634d = z10;
        this.f45635e = iArr;
        k(set);
    }

    private static boolean a(@o0 Editable editable, @o0 KeyEvent keyEvent, boolean z10) {
        l[] lVarArr;
        if (j(keyEvent)) {
            return false;
        }
        int selectionStart = Selection.getSelectionStart(editable);
        int selectionEnd = Selection.getSelectionEnd(editable);
        if (!i(selectionStart, selectionEnd) && (lVarArr = (l[]) editable.getSpans(selectionStart, selectionEnd, l.class)) != null && lVarArr.length > 0) {
            for (l lVar : lVarArr) {
                int spanStart = editable.getSpanStart(lVar);
                int spanEnd = editable.getSpanEnd(lVar);
                if ((z10 && spanStart == selectionStart) || ((!z10 && spanEnd == selectionStart) || (selectionStart > spanStart && selectionStart < spanEnd))) {
                    editable.delete(spanStart, spanEnd);
                    return true;
                }
            }
        }
        return false;
    }

    static boolean f(@o0 InputConnection inputConnection, @o0 Editable editable, @g0(from = 0) int i10, @g0(from = 0) int i11, boolean z10) {
        int iMax;
        int iMin;
        if (editable != null && inputConnection != null && i10 >= 0 && i11 >= 0) {
            int selectionStart = Selection.getSelectionStart(editable);
            int selectionEnd = Selection.getSelectionEnd(editable);
            if (i(selectionStart, selectionEnd)) {
                return false;
            }
            if (z10) {
                iMax = a.a(editable, selectionStart, Math.max(i10, 0));
                iMin = a.b(editable, selectionEnd, Math.max(i11, 0));
                if (iMax == -1 || iMin == -1) {
                    return false;
                }
            } else {
                iMax = Math.max(selectionStart - i10, 0);
                iMin = Math.min(selectionEnd + i11, editable.length());
            }
            l[] lVarArr = (l[]) editable.getSpans(iMax, iMin, l.class);
            if (lVarArr != null && lVarArr.length > 0) {
                for (l lVar : lVarArr) {
                    int spanStart = editable.getSpanStart(lVar);
                    int spanEnd = editable.getSpanEnd(lVar);
                    iMax = Math.min(spanStart, iMax);
                    iMin = Math.max(spanEnd, iMin);
                }
                int iMax2 = Math.max(iMax, 0);
                int iMin2 = Math.min(iMin, editable.length());
                inputConnection.beginBatchEdit();
                editable.delete(iMax2, iMin2);
                inputConnection.endBatchEdit();
                return true;
            }
        }
        return false;
    }

    static boolean g(@o0 Editable editable, int i10, @o0 KeyEvent keyEvent) {
        if (!(i10 != 67 ? i10 != 112 ? false : a(editable, keyEvent, true) : a(editable, keyEvent, false))) {
            return false;
        }
        MetaKeyKeyListener.adjustMetaAfterKeypress(editable);
        return true;
    }

    private boolean h(CharSequence charSequence, int i10, int i11, s sVar) {
        if (sVar.e() == 0) {
            sVar.p(this.f45633c.a(charSequence, i10, i11, sVar.i()));
        }
        return sVar.e() == 2;
    }

    private static boolean i(int i10, int i11) {
        return i10 == -1 || i11 == -1 || i10 != i11;
    }

    private static boolean j(@o0 KeyEvent keyEvent) {
        return !KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState());
    }

    private void k(@o0 Set<int[]> set) {
        if (set.isEmpty()) {
            return;
        }
        for (int[] iArr : set) {
            String str = new String(iArr, 0, iArr.length);
            m(str, 0, str.length(), 1, true, new e(str));
        }
    }

    private <T> T m(@o0 CharSequence charSequence, @g0(from = 0) int i10, @g0(from = 0) int i11, @g0(from = 0) int i12, boolean z10, c<T> cVar) {
        int i13;
        f fVar = new f(this.f45632b.i(), this.f45634d, this.f45635e);
        int iCodePointAt = Character.codePointAt(charSequence, i10);
        int i14 = 0;
        boolean zB = true;
        loop0: while (true) {
            int iCodePointAt2 = iCodePointAt;
            while (true) {
                i13 = i10;
                while (i10 < i11 && i14 < i12 && zB) {
                    int iA = fVar.a(iCodePointAt2);
                    if (iA == 1) {
                        i10 = Character.charCount(Character.codePointAt(charSequence, i13)) + i13;
                        if (i10 < i11) {
                            break;
                        }
                    } else if (iA == 2) {
                        int iCharCount = Character.charCount(iCodePointAt2) + i10;
                        if (iCharCount < i11) {
                            iCodePointAt2 = Character.codePointAt(charSequence, iCharCount);
                        }
                        i10 = iCharCount;
                    } else if (iA == 3) {
                        if (z10 || !h(charSequence, i13, i10, fVar.c())) {
                            zB = cVar.b(charSequence, i13, i10, fVar.c());
                            i14++;
                        }
                    }
                }
                break loop0;
            }
            iCodePointAt = Character.codePointAt(charSequence, i10);
        }
        if (fVar.e() && i14 < i12 && zB && (z10 || !h(charSequence, i13, i10, fVar.b()))) {
            cVar.b(charSequence, i13, i10, fVar.b());
        }
        return cVar.a();
    }

    int b(@o0 CharSequence charSequence, @g0(from = 0) int i10) {
        if (i10 < 0 || i10 >= charSequence.length()) {
            return -1;
        }
        if (charSequence instanceof Spanned) {
            Spanned spanned = (Spanned) charSequence;
            l[] lVarArr = (l[]) spanned.getSpans(i10, i10 + 1, l.class);
            if (lVarArr.length > 0) {
                return spanned.getSpanEnd(lVarArr[0]);
            }
        }
        return ((d) m(charSequence, Math.max(0, i10 - 16), Math.min(charSequence.length(), i10 + 16), Integer.MAX_VALUE, true, new d(i10))).f45641c;
    }

    int c(@o0 CharSequence charSequence) {
        return d(charSequence, this.f45632b.h());
    }

    int d(@o0 CharSequence charSequence, int i10) {
        f fVar = new f(this.f45632b.i(), this.f45634d, this.f45635e);
        int length = charSequence.length();
        int iCharCount = 0;
        int i11 = 0;
        int i12 = 0;
        while (iCharCount < length) {
            int iCodePointAt = Character.codePointAt(charSequence, iCharCount);
            int iA = fVar.a(iCodePointAt);
            s sVarB = fVar.b();
            if (iA == 1) {
                iCharCount += Character.charCount(iCodePointAt);
                i12 = 0;
            } else if (iA == 2) {
                iCharCount += Character.charCount(iCodePointAt);
            } else if (iA == 3) {
                sVarB = fVar.c();
                if (sVarB.d() <= i10) {
                    i11++;
                }
            }
            if (sVarB != null && sVarB.d() <= i10) {
                i12++;
            }
        }
        if (i11 != 0) {
            return 2;
        }
        if (!fVar.e() || fVar.b().d() > i10) {
            return i12 == 0 ? 0 : 2;
        }
        return 1;
    }

    int e(@o0 CharSequence charSequence, @g0(from = 0) int i10) {
        if (i10 < 0 || i10 >= charSequence.length()) {
            return -1;
        }
        if (charSequence instanceof Spanned) {
            Spanned spanned = (Spanned) charSequence;
            l[] lVarArr = (l[]) spanned.getSpans(i10, i10 + 1, l.class);
            if (lVarArr.length > 0) {
                return spanned.getSpanStart(lVarArr[0]);
            }
        }
        return ((d) m(charSequence, Math.max(0, i10 - 16), Math.min(charSequence.length(), i10 + 16), Integer.MAX_VALUE, true, new d(i10))).f45640b;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x003c A[Catch: all -> 0x002a, TRY_ENTER, TryCatch #2 {all -> 0x002a, blocks: (B:7:0x000e, B:10:0x0013, B:12:0x0017, B:14:0x0024, B:22:0x003c, B:24:0x0044, B:26:0x0047, B:28:0x004b, B:30:0x0057, B:31:0x005a, B:41:0x0078), top: B:69:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004b A[Catch: all -> 0x002a, TryCatch #2 {all -> 0x002a, blocks: (B:7:0x000e, B:10:0x0013, B:12:0x0017, B:14:0x0024, B:22:0x003c, B:24:0x0044, B:26:0x0047, B:28:0x004b, B:30:0x0057, B:31:0x005a, B:41:0x0078), top: B:69:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0069 A[Catch: all -> 0x00b0, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x00b0, blocks: (B:35:0x0069, B:44:0x0085, B:19:0x0031), top: B:65:0x0031 }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00b6 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:72:? A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    CharSequence l(@o0 CharSequence charSequence, @g0(from = 0) int i10, @g0(from = 0) int i11, @g0(from = 0) int i12, boolean z10) throws Throwable {
        u uVar;
        CharSequence charSequence2;
        Throwable th;
        int i13;
        int i14;
        l[] lVarArr;
        boolean z11 = charSequence instanceof r;
        if (z11) {
            ((r) charSequence).a();
        }
        if (z11) {
            uVar = new u((Spannable) charSequence);
            if (uVar != null) {
            }
            i13 = i10;
            i14 = i11;
            if (i13 == i14) {
            }
            return charSequence2;
        }
        try {
            if (!(charSequence instanceof Spannable)) {
                uVar = (!(charSequence instanceof Spanned) || ((Spanned) charSequence).nextSpanTransition(i10 + (-1), i11 + 1, l.class) > i11) ? null : new u(charSequence);
                if (uVar != null) {
                    while (i < r5) {
                    }
                }
                i13 = i10;
                i14 = i11;
                if (i13 == i14) {
                    charSequence2 = charSequence;
                    if (!z11) {
                    }
                    ((r) charSequence2).d();
                }
                return charSequence2;
            }
            try {
                uVar = new u((Spannable) charSequence);
                if (uVar != null && (lVarArr = (l[]) uVar.getSpans(i10, i11, l.class)) != null && lVarArr.length > 0) {
                    for (l lVar : lVarArr) {
                        int spanStart = uVar.getSpanStart(lVar);
                        int spanEnd = uVar.getSpanEnd(lVar);
                        if (spanStart != i11) {
                            uVar.removeSpan(lVar);
                        }
                        i10 = Math.min(spanStart, i10);
                        i11 = Math.max(spanEnd, i11);
                    }
                }
                i13 = i10;
                i14 = i11;
                if (i13 == i14 || i13 >= charSequence.length()) {
                    charSequence2 = charSequence;
                    if (!z11) {
                        return charSequence2;
                    }
                } else {
                    if (i12 != Integer.MAX_VALUE && uVar != null) {
                        i12 -= ((l[]) uVar.getSpans(0, uVar.length(), l.class)).length;
                    }
                    charSequence2 = charSequence;
                    try {
                        u uVar2 = (u) m(charSequence2, i13, i14, i12, z10, new b(uVar, this.f45631a));
                        if (uVar2 == null) {
                            if (z11) {
                            }
                            return charSequence2;
                        }
                        Spannable spannableB = uVar2.b();
                        if (z11) {
                            ((r) charSequence2).d();
                        }
                        return spannableB;
                    } catch (Throwable th2) {
                        th = th2;
                        th = th;
                        if (!z11) {
                        }
                    }
                }
                ((r) charSequence2).d();
                return charSequence2;
            } catch (Throwable th3) {
                th = th3;
                charSequence2 = charSequence;
                th = th;
                if (!z11) {
                }
            }
        } catch (Throwable th4) {
            th = th4;
            charSequence2 = charSequence;
        }
        if (!z11) {
            throw th;
        }
        ((r) charSequence2).d();
        throw th;
    }
}