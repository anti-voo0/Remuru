package androidx.compose.ui.platform;

import android.graphics.Rect;
import java.text.BreakIterator;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: AccessibilityIterators.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\n\b\u0001\u0018\u00002\u00020\u0001:\u0007\u0004\u0005\u0006\u0007\b\t\nB\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u000b"}, d2 = {"Landroidx/compose/ui/platform/b;", "", "<init>", "()V", "f", "a", "b", "g", "e", "c", "d", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f35119a = 0;

    /* JADX INFO: compiled from: AccessibilityIterators.android.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u000b\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0004¢\u0006\u0004\b\r\u0010\u000eR\"\u0010\u0005\u001a\u00020\u00048\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\bR\u0014\u0010\u0016\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Landroidx/compose/ui/platform/b$a;", "Landroidx/compose/ui/platform/b$f;", "<init>", "()V", "", "text", "", "e", "(Ljava/lang/String;)V", "", "start", "end", "", "c", "(II)[I", "a", "Ljava/lang/String;", "d", "()Ljava/lang/String;", "f", "b", "[I", "segment", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @androidx.compose.runtime.internal.y0(parameters = 0)
    public static abstract class a implements f {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final int f35120c = 8;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected String f35121a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        private final int[] f35122b = new int[2];

        @qd.m
        protected final int[] c(int i10, int i11) {
            if (i10 < 0 || i11 < 0 || i10 == i11) {
                return null;
            }
            int[] iArr = this.f35122b;
            iArr[0] = i10;
            iArr[1] = i11;
            return iArr;
        }

        @qd.l
        protected final String d() {
            String str = this.f35121a;
            if (str != null) {
                return str;
            }
            Intrinsics.S("text");
            throw null;
        }

        public void e(@qd.l String str) {
            this.f35121a = str;
        }

        protected final void f(@qd.l String str) {
            this.f35121a = str;
        }
    }

    /* JADX INFO: renamed from: androidx.compose.ui.platform.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AccessibilityIterators.android.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0017\u0018\u0000 \n2\u00020\u0001:\u0001\u000fB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0011\u0010\u0010R\u0016\u0010\u0015\u001a\u00020\u00128\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Landroidx/compose/ui/platform/b$b;", "Landroidx/compose/ui/platform/b$a;", "Ljava/util/Locale;", "locale", "<init>", "(Ljava/util/Locale;)V", "", "i", "", "text", "e", "(Ljava/lang/String;)V", "", "current", "", "a", "(I)[I", "b", "Ljava/text/BreakIterator;", "d", "Ljava/text/BreakIterator;", "impl", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @androidx.compose.runtime.internal.y0(parameters = 0)
    public static class C0263b extends a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @qd.l
        public static final a f35123e = new a();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final int f35124f = 8;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @qd.m
        private static C0263b f35125g;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private BreakIterator f35126d;

        /* JADX INFO: renamed from: androidx.compose.ui.platform.b$b$a */
        /* JADX INFO: compiled from: AccessibilityIterators.android.kt */
        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0018\u0010\t\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Landroidx/compose/ui/platform/b$b$a;", "", "<init>", "()V", "Ljava/util/Locale;", "locale", "Landroidx/compose/ui/platform/b$b;", "a", "(Ljava/util/Locale;)Landroidx/compose/ui/platform/b$b;", "instance", "Landroidx/compose/ui/platform/b$b;", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class a {
            private a() {
            }

            @qd.l
            public final C0263b a(@qd.l Locale locale) {
                if (C0263b.f35125g == null) {
                    C0263b.f35125g = new C0263b(locale, null);
                }
                C0263b c0263b = C0263b.f35125g;
                Intrinsics.n(c0263b, "null cannot be cast to non-null type androidx.compose.ui.platform.AccessibilityIterators.CharacterTextSegmentIterator");
                return c0263b;
            }

            public a(DefaultConstructorMarker defaultConstructorMarker) {
            }
        }

        public /* synthetic */ C0263b(Locale locale, DefaultConstructorMarker defaultConstructorMarker) {
            this(locale);
        }

        private final void i(Locale locale) {
            this.f35126d = BreakIterator.getCharacterInstance(locale);
        }

        @Override // androidx.compose.ui.platform.b.f
        @qd.m
        public int[] a(int i10) {
            int length = d().length();
            if (length <= 0 || i10 >= length) {
                return null;
            }
            if (i10 < 0) {
                i10 = 0;
            }
            do {
                BreakIterator breakIterator = this.f35126d;
                if (breakIterator == null) {
                    Intrinsics.S("impl");
                    throw null;
                }
                if (breakIterator.isBoundary(i10)) {
                    BreakIterator breakIterator2 = this.f35126d;
                    if (breakIterator2 == null) {
                        Intrinsics.S("impl");
                        throw null;
                    }
                    int iFollowing = breakIterator2.following(i10);
                    if (iFollowing == -1) {
                        return null;
                    }
                    return c(i10, iFollowing);
                }
                BreakIterator breakIterator3 = this.f35126d;
                if (breakIterator3 == null) {
                    Intrinsics.S("impl");
                    throw null;
                }
                i10 = breakIterator3.following(i10);
            } while (i10 != -1);
            return null;
        }

        @Override // androidx.compose.ui.platform.b.f
        @qd.m
        public int[] b(int i10) {
            int length = d().length();
            if (length <= 0 || i10 <= 0) {
                return null;
            }
            if (i10 > length) {
                i10 = length;
            }
            do {
                BreakIterator breakIterator = this.f35126d;
                if (breakIterator == null) {
                    Intrinsics.S("impl");
                    throw null;
                }
                if (breakIterator.isBoundary(i10)) {
                    BreakIterator breakIterator2 = this.f35126d;
                    if (breakIterator2 == null) {
                        Intrinsics.S("impl");
                        throw null;
                    }
                    int iPreceding = breakIterator2.preceding(i10);
                    if (iPreceding == -1) {
                        return null;
                    }
                    return c(iPreceding, i10);
                }
                BreakIterator breakIterator3 = this.f35126d;
                if (breakIterator3 == null) {
                    Intrinsics.S("impl");
                    throw null;
                }
                i10 = breakIterator3.preceding(i10);
            } while (i10 != -1);
            return null;
        }

        @Override // androidx.compose.ui.platform.b.a
        public void e(@qd.l String str) {
            this.f35121a = str;
            BreakIterator breakIterator = this.f35126d;
            if (breakIterator != null) {
                breakIterator.setText(str);
            } else {
                Intrinsics.S("impl");
                throw null;
            }
        }

        private C0263b(Locale locale) {
            i(locale);
        }
    }

    /* JADX INFO: compiled from: AccessibilityIterators.android.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\u0007\b\u0007\u0018\u0000 \u00182\u00020\u0001:\u0001\u0013B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0011\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0011\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0015\u0010\u0014R\u0016\u0010\r\u001a\u00020\f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Landroidx/compose/ui/platform/b$c;", "Landroidx/compose/ui/platform/b$a;", "<init>", "()V", "", "lineNumber", "Landroidx/compose/ui/text/style/k;", "direction", "i", "(ILandroidx/compose/ui/text/style/k;)I", "", "text", "Landroidx/compose/ui/text/m4;", "layoutResult", "", "j", "(Ljava/lang/String;Landroidx/compose/ui/text/m4;)V", "current", "", "a", "(I)[I", "b", "d", "Landroidx/compose/ui/text/m4;", "e", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @androidx.compose.runtime.internal.y0(parameters = 0)
    public static final class c extends a {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final int f35128f = 8;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @qd.m
        private static c f35129g;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private androidx.compose.ui.text.m4 f35132d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @qd.l
        public static final a f35127e = new a();

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        @qd.l
        private static final androidx.compose.ui.text.style.k f35130h = androidx.compose.ui.text.style.k.Rtl;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        @qd.l
        private static final androidx.compose.ui.text.style.k f35131i = androidx.compose.ui.text.style.k.Ltr;

        /* JADX INFO: compiled from: AccessibilityIterators.android.kt */
        @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u000b¨\u0006\r"}, d2 = {"Landroidx/compose/ui/platform/b$c$a;", "", "<init>", "()V", "Landroidx/compose/ui/platform/b$c;", "a", "()Landroidx/compose/ui/platform/b$c;", "lineInstance", "Landroidx/compose/ui/platform/b$c;", "Landroidx/compose/ui/text/style/k;", "DirectionStart", "Landroidx/compose/ui/text/style/k;", "DirectionEnd", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class a {
            private a() {
            }

            @qd.l
            public final c a() {
                if (c.f35129g == null) {
                    c.f35129g = new c(null);
                }
                c cVar = c.f35129g;
                Intrinsics.n(cVar, "null cannot be cast to non-null type androidx.compose.ui.platform.AccessibilityIterators.LineTextSegmentIterator");
                return cVar;
            }

            public a(DefaultConstructorMarker defaultConstructorMarker) {
            }
        }

        public /* synthetic */ c(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final int i(int i10, androidx.compose.ui.text.style.k kVar) {
            androidx.compose.ui.text.m4 m4Var = this.f35132d;
            if (m4Var == null) {
                Intrinsics.S("layoutResult");
                throw null;
            }
            int iV = m4Var.v(i10);
            androidx.compose.ui.text.m4 m4Var2 = this.f35132d;
            if (m4Var2 == null) {
                Intrinsics.S("layoutResult");
                throw null;
            }
            if (kVar != m4Var2.z(iV)) {
                androidx.compose.ui.text.m4 m4Var3 = this.f35132d;
                if (m4Var3 != null) {
                    return m4Var3.v(i10);
                }
                Intrinsics.S("layoutResult");
                throw null;
            }
            if (this.f35132d != null) {
                return androidx.compose.ui.text.m4.q(r6, i10, false, 2, null) - 1;
            }
            Intrinsics.S("layoutResult");
            throw null;
        }

        @Override // androidx.compose.ui.platform.b.f
        @qd.m
        public int[] a(int i10) {
            int iR;
            if (d().length() <= 0 || i10 >= d().length()) {
                return null;
            }
            if (i10 < 0) {
                androidx.compose.ui.text.m4 m4Var = this.f35132d;
                if (m4Var == null) {
                    Intrinsics.S("layoutResult");
                    throw null;
                }
                iR = m4Var.r(0);
            } else {
                androidx.compose.ui.text.m4 m4Var2 = this.f35132d;
                if (m4Var2 == null) {
                    Intrinsics.S("layoutResult");
                    throw null;
                }
                int iR2 = m4Var2.r(i10);
                iR = i(iR2, f35130h) == i10 ? iR2 : iR2 + 1;
            }
            androidx.compose.ui.text.m4 m4Var3 = this.f35132d;
            if (m4Var3 == null) {
                Intrinsics.S("layoutResult");
                throw null;
            }
            if (iR >= m4Var3.o()) {
                return null;
            }
            return c(i(iR, f35130h), i(iR, f35131i) + 1);
        }

        @Override // androidx.compose.ui.platform.b.f
        @qd.m
        public int[] b(int i10) {
            int iR;
            if (d().length() <= 0 || i10 <= 0) {
                return null;
            }
            if (i10 > d().length()) {
                androidx.compose.ui.text.m4 m4Var = this.f35132d;
                if (m4Var == null) {
                    Intrinsics.S("layoutResult");
                    throw null;
                }
                iR = m4Var.r(d().length());
            } else {
                androidx.compose.ui.text.m4 m4Var2 = this.f35132d;
                if (m4Var2 == null) {
                    Intrinsics.S("layoutResult");
                    throw null;
                }
                int iR2 = m4Var2.r(i10);
                iR = i(iR2, f35131i) + 1 == i10 ? iR2 : iR2 - 1;
            }
            if (iR < 0) {
                return null;
            }
            return c(i(iR, f35130h), i(iR, f35131i) + 1);
        }

        public final void j(@qd.l String str, @qd.l androidx.compose.ui.text.m4 m4Var) {
            this.f35121a = str;
            this.f35132d = m4Var;
        }

        private c() {
        }
    }

    /* JADX INFO: compiled from: AccessibilityIterators.android.kt */
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000  2\u00020\u0001:\u0001\u0015B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ%\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0013\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0013\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0017\u0010\u0016R\u0016\u0010\r\u001a\u00020\f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0016\u0010\u000f\u001a\u00020\u000e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0016\u0010\u001f\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006!"}, d2 = {"Landroidx/compose/ui/platform/b$d;", "Landroidx/compose/ui/platform/b$a;", "<init>", "()V", "", "lineNumber", "Landroidx/compose/ui/text/style/k;", "direction", "i", "(ILandroidx/compose/ui/text/style/k;)I", "", "text", "Landroidx/compose/ui/text/m4;", "layoutResult", "Landroidx/compose/ui/semantics/z;", "node", "", "j", "(Ljava/lang/String;Landroidx/compose/ui/text/m4;Landroidx/compose/ui/semantics/z;)V", "current", "", "a", "(I)[I", "b", "d", "Landroidx/compose/ui/text/m4;", "e", "Landroidx/compose/ui/semantics/z;", "Landroid/graphics/Rect;", "f", "Landroid/graphics/Rect;", "tempRect", "g", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @androidx.compose.runtime.internal.y0(parameters = 0)
    @SourceDebugExtension({"SMAP\nAccessibilityIterators.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AccessibilityIterators.android.kt\nandroidx/compose/ui/platform/AccessibilityIterators$PageTextSegmentIterator\n+ 2 Rect.kt\nandroidx/compose/ui/geometry/Rect\n+ 3 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,530:1\n62#2:531\n62#2:533\n27#3:532\n27#3:534\n*S KotlinDebug\n*F\n+ 1 AccessibilityIterators.android.kt\nandroidx/compose/ui/platform/AccessibilityIterators$PageTextSegmentIterator\n*L\n455#1:531\n490#1:533\n455#1:532\n490#1:534\n*E\n"})
    public static final class d extends a {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final int f35134h = 8;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        @qd.m
        private static d f35135i;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private androidx.compose.ui.text.m4 f35138d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private androidx.compose.ui.semantics.z f35139e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @qd.l
        private Rect f35140f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @qd.l
        public static final a f35133g = new a();

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        @qd.l
        private static final androidx.compose.ui.text.style.k f35136j = androidx.compose.ui.text.style.k.Rtl;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        @qd.l
        private static final androidx.compose.ui.text.style.k f35137k = androidx.compose.ui.text.style.k.Ltr;

        /* JADX INFO: compiled from: AccessibilityIterators.android.kt */
        @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u000b¨\u0006\r"}, d2 = {"Landroidx/compose/ui/platform/b$d$a;", "", "<init>", "()V", "Landroidx/compose/ui/platform/b$d;", "a", "()Landroidx/compose/ui/platform/b$d;", "pageInstance", "Landroidx/compose/ui/platform/b$d;", "Landroidx/compose/ui/text/style/k;", "DirectionStart", "Landroidx/compose/ui/text/style/k;", "DirectionEnd", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class a {
            private a() {
            }

            @qd.l
            public final d a() {
                if (d.f35135i == null) {
                    d.f35135i = new d(null);
                }
                d dVar = d.f35135i;
                Intrinsics.n(dVar, "null cannot be cast to non-null type androidx.compose.ui.platform.AccessibilityIterators.PageTextSegmentIterator");
                return dVar;
            }

            public a(DefaultConstructorMarker defaultConstructorMarker) {
            }
        }

        public /* synthetic */ d(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final int i(int i10, androidx.compose.ui.text.style.k kVar) {
            androidx.compose.ui.text.m4 m4Var = this.f35138d;
            if (m4Var == null) {
                Intrinsics.S("layoutResult");
                throw null;
            }
            int iV = m4Var.v(i10);
            androidx.compose.ui.text.m4 m4Var2 = this.f35138d;
            if (m4Var2 == null) {
                Intrinsics.S("layoutResult");
                throw null;
            }
            if (kVar != m4Var2.z(iV)) {
                androidx.compose.ui.text.m4 m4Var3 = this.f35138d;
                if (m4Var3 != null) {
                    return m4Var3.v(i10);
                }
                Intrinsics.S("layoutResult");
                throw null;
            }
            if (this.f35138d != null) {
                return androidx.compose.ui.text.m4.q(r6, i10, false, 2, null) - 1;
            }
            Intrinsics.S("layoutResult");
            throw null;
        }

        @Override // androidx.compose.ui.platform.b.f
        @qd.m
        public int[] a(int i10) {
            int iO;
            if (d().length() <= 0 || i10 >= d().length()) {
                return null;
            }
            try {
                androidx.compose.ui.semantics.z zVar = this.f35139e;
                if (zVar == null) {
                    Intrinsics.S("node");
                    throw null;
                }
                o0.j jVarM = zVar.m();
                int iRound = Math.round(jVarM.j() - jVarM.B());
                if (i10 <= 0) {
                    i10 = 0;
                }
                androidx.compose.ui.text.m4 m4Var = this.f35138d;
                if (m4Var == null) {
                    Intrinsics.S("layoutResult");
                    throw null;
                }
                int iR = m4Var.r(i10);
                androidx.compose.ui.text.m4 m4Var2 = this.f35138d;
                if (m4Var2 == null) {
                    Intrinsics.S("layoutResult");
                    throw null;
                }
                float fW = m4Var2.w(iR) + iRound;
                androidx.compose.ui.text.m4 m4Var3 = this.f35138d;
                if (m4Var3 == null) {
                    Intrinsics.S("layoutResult");
                    throw null;
                }
                if (m4Var3 == null) {
                    Intrinsics.S("layoutResult");
                    throw null;
                }
                if (fW < m4Var3.w(m4Var3.o() - 1)) {
                    androidx.compose.ui.text.m4 m4Var4 = this.f35138d;
                    if (m4Var4 == null) {
                        Intrinsics.S("layoutResult");
                        throw null;
                    }
                    iO = m4Var4.s(fW);
                } else {
                    androidx.compose.ui.text.m4 m4Var5 = this.f35138d;
                    if (m4Var5 == null) {
                        Intrinsics.S("layoutResult");
                        throw null;
                    }
                    iO = m4Var5.o();
                }
                return c(i10, i(iO - 1, f35137k) + 1);
            } catch (IllegalStateException unused) {
                return null;
            }
        }

        @Override // androidx.compose.ui.platform.b.f
        @qd.m
        public int[] b(int i10) {
            int iS;
            if (d().length() <= 0 || i10 <= 0) {
                return null;
            }
            try {
                androidx.compose.ui.semantics.z zVar = this.f35139e;
                if (zVar == null) {
                    Intrinsics.S("node");
                    throw null;
                }
                o0.j jVarM = zVar.m();
                int iRound = Math.round(jVarM.j() - jVarM.B());
                int length = d().length();
                if (length <= i10) {
                    i10 = length;
                }
                androidx.compose.ui.text.m4 m4Var = this.f35138d;
                if (m4Var == null) {
                    Intrinsics.S("layoutResult");
                    throw null;
                }
                int iR = m4Var.r(i10);
                androidx.compose.ui.text.m4 m4Var2 = this.f35138d;
                if (m4Var2 == null) {
                    Intrinsics.S("layoutResult");
                    throw null;
                }
                float fW = m4Var2.w(iR) - iRound;
                if (fW > 0.0f) {
                    androidx.compose.ui.text.m4 m4Var3 = this.f35138d;
                    if (m4Var3 == null) {
                        Intrinsics.S("layoutResult");
                        throw null;
                    }
                    iS = m4Var3.s(fW);
                } else {
                    iS = 0;
                }
                if (i10 == d().length() && iS < iR) {
                    iS++;
                }
                return c(i(iS, f35136j), i10);
            } catch (IllegalStateException unused) {
                return null;
            }
        }

        public final void j(@qd.l String str, @qd.l androidx.compose.ui.text.m4 m4Var, @qd.l androidx.compose.ui.semantics.z zVar) {
            this.f35121a = str;
            this.f35138d = m4Var;
            this.f35139e = zVar;
        }

        private d() {
            this.f35140f = new Rect();
        }
    }

    /* JADX INFO: compiled from: AccessibilityIterators.android.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0015\n\u0002\b\u0005\b\u0007\u0018\u0000 \u000f2\u00020\u0001:\u0001\fB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\bJ\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\n\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\n\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\r¨\u0006\u0010"}, d2 = {"Landroidx/compose/ui/platform/b$e;", "Landroidx/compose/ui/platform/b$a;", "<init>", "()V", "", "index", "", "j", "(I)Z", "i", "current", "", "a", "(I)[I", "b", "d", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @androidx.compose.runtime.internal.y0(parameters = 0)
    public static final class e extends a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @qd.l
        public static final a f35141d = new a();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final int f35142e = 8;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @qd.m
        private static e f35143f;

        /* JADX INFO: compiled from: AccessibilityIterators.android.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/compose/ui/platform/b$e$a;", "", "<init>", "()V", "Landroidx/compose/ui/platform/b$e;", "a", "()Landroidx/compose/ui/platform/b$e;", "instance", "Landroidx/compose/ui/platform/b$e;", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class a {
            private a() {
            }

            @qd.l
            public final e a() {
                if (e.f35143f == null) {
                    e.f35143f = new e();
                }
                e eVar = e.f35143f;
                Intrinsics.n(eVar, "null cannot be cast to non-null type androidx.compose.ui.platform.AccessibilityIterators.ParagraphTextSegmentIterator");
                return eVar;
            }

            public a(DefaultConstructorMarker defaultConstructorMarker) {
            }
        }

        private e() {
        }

        private final boolean i(int i10) {
            if (i10 <= 0 || d().charAt(i10 - 1) == '\n') {
                return false;
            }
            return i10 == d().length() || d().charAt(i10) == '\n';
        }

        private final boolean j(int i10) {
            if (d().charAt(i10) != '\n') {
                return i10 == 0 || d().charAt(i10 - 1) == '\n';
            }
            return false;
        }

        @Override // androidx.compose.ui.platform.b.f
        @qd.m
        public int[] a(int i10) {
            int length = d().length();
            if (length <= 0 || i10 >= length) {
                return null;
            }
            if (i10 < 0) {
                i10 = 0;
            }
            while (i10 < length && d().charAt(i10) == '\n' && !j(i10)) {
                i10++;
            }
            if (i10 >= length) {
                return null;
            }
            int i11 = i10 + 1;
            while (i11 < length && !i(i11)) {
                i11++;
            }
            return c(i10, i11);
        }

        @Override // androidx.compose.ui.platform.b.f
        @qd.m
        public int[] b(int i10) {
            int length = d().length();
            if (length <= 0 || i10 <= 0) {
                return null;
            }
            if (i10 > length) {
                i10 = length;
            }
            while (i10 > 0 && d().charAt(i10 - 1) == '\n' && !i(i10)) {
                i10--;
            }
            if (i10 <= 0) {
                return null;
            }
            int i11 = i10 - 1;
            while (i11 > 0 && !j(i11)) {
                i11--;
            }
            return c(i11, i10);
        }

        public e(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: compiled from: AccessibilityIterators.android.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0007\u0010\u0006ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\bÀ\u0006\u0001"}, d2 = {"Landroidx/compose/ui/platform/b$f;", "", "", "current", "", "a", "(I)[I", "b", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface f {
        @qd.m
        int[] a(int i10);

        @qd.m
        int[] b(int i10);
    }

    /* JADX INFO: compiled from: AccessibilityIterators.android.kt */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00112\u00020\u0001:\u0001\u0015B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\r\u0010\fJ\u0017\u0010\u000e\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000e\u0010\fJ\u0017\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0013\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0013\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0017\u0010\u0016R\u0016\u0010\u001b\u001a\u00020\u00188\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, d2 = {"Landroidx/compose/ui/platform/b$g;", "Landroidx/compose/ui/platform/b$a;", "Ljava/util/Locale;", "locale", "<init>", "(Ljava/util/Locale;)V", "", "l", "", "index", "", "k", "(I)Z", "i", "j", "", "text", "e", "(Ljava/lang/String;)V", "current", "", "a", "(I)[I", "b", "Ljava/text/BreakIterator;", "d", "Ljava/text/BreakIterator;", "impl", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @androidx.compose.runtime.internal.y0(parameters = 0)
    public static final class g extends a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @qd.l
        public static final a f35144e = new a();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final int f35145f = 8;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @qd.m
        private static g f35146g;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private BreakIterator f35147d;

        /* JADX INFO: compiled from: AccessibilityIterators.android.kt */
        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0018\u0010\t\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Landroidx/compose/ui/platform/b$g$a;", "", "<init>", "()V", "Ljava/util/Locale;", "locale", "Landroidx/compose/ui/platform/b$g;", "a", "(Ljava/util/Locale;)Landroidx/compose/ui/platform/b$g;", "instance", "Landroidx/compose/ui/platform/b$g;", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class a {
            private a() {
            }

            @qd.l
            public final g a(@qd.l Locale locale) {
                if (g.f35146g == null) {
                    g.f35146g = new g(locale, null);
                }
                g gVar = g.f35146g;
                Intrinsics.n(gVar, "null cannot be cast to non-null type androidx.compose.ui.platform.AccessibilityIterators.WordTextSegmentIterator");
                return gVar;
            }

            public a(DefaultConstructorMarker defaultConstructorMarker) {
            }
        }

        public /* synthetic */ g(Locale locale, DefaultConstructorMarker defaultConstructorMarker) {
            this(locale);
        }

        private final boolean i(int i10) {
            if (i10 <= 0 || !j(i10 - 1)) {
                return false;
            }
            return i10 == d().length() || !j(i10);
        }

        private final boolean j(int i10) {
            if (i10 < 0 || i10 >= d().length()) {
                return false;
            }
            return Character.isLetterOrDigit(d().codePointAt(i10));
        }

        private final boolean k(int i10) {
            if (j(i10)) {
                return i10 == 0 || !j(i10 - 1);
            }
            return false;
        }

        private final void l(Locale locale) {
            this.f35147d = BreakIterator.getWordInstance(locale);
        }

        @Override // androidx.compose.ui.platform.b.f
        @qd.m
        public int[] a(int i10) {
            if (d().length() <= 0 || i10 >= d().length()) {
                return null;
            }
            if (i10 < 0) {
                i10 = 0;
            }
            while (!j(i10) && !k(i10)) {
                BreakIterator breakIterator = this.f35147d;
                if (breakIterator == null) {
                    Intrinsics.S("impl");
                    throw null;
                }
                i10 = breakIterator.following(i10);
                if (i10 == -1) {
                    return null;
                }
            }
            BreakIterator breakIterator2 = this.f35147d;
            if (breakIterator2 == null) {
                Intrinsics.S("impl");
                throw null;
            }
            int iFollowing = breakIterator2.following(i10);
            if (iFollowing == -1 || !i(iFollowing)) {
                return null;
            }
            return c(i10, iFollowing);
        }

        @Override // androidx.compose.ui.platform.b.f
        @qd.m
        public int[] b(int i10) {
            int length = d().length();
            if (length <= 0 || i10 <= 0) {
                return null;
            }
            if (i10 > length) {
                i10 = length;
            }
            while (i10 > 0 && !j(i10 - 1) && !i(i10)) {
                BreakIterator breakIterator = this.f35147d;
                if (breakIterator == null) {
                    Intrinsics.S("impl");
                    throw null;
                }
                i10 = breakIterator.preceding(i10);
                if (i10 == -1) {
                    return null;
                }
            }
            BreakIterator breakIterator2 = this.f35147d;
            if (breakIterator2 == null) {
                Intrinsics.S("impl");
                throw null;
            }
            int iPreceding = breakIterator2.preceding(i10);
            if (iPreceding == -1 || !k(iPreceding)) {
                return null;
            }
            return c(iPreceding, i10);
        }

        @Override // androidx.compose.ui.platform.b.a
        public void e(@qd.l String str) {
            this.f35121a = str;
            BreakIterator breakIterator = this.f35147d;
            if (breakIterator != null) {
                breakIterator.setText(str);
            } else {
                Intrinsics.S("impl");
                throw null;
            }
        }

        private g(Locale locale) {
            l(locale);
        }
    }
}