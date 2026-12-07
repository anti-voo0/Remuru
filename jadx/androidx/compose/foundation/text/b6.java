package androidx.compose.foundation.text;

import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: CommonContextMenuArea.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0012\b\u0081@\u0018\u0000 \u001f2\u00020\u0001:\u0001\u0016B1\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tB\u0011\b\u0002\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0014\u001a\u00020\u00022\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0012R\u0011\u0010\u0003\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u0004\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001aR\u0011\u0010\u0005\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001aR\u0011\u0010\u0006\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001aR\u0011\u0010\u0007\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001a\u0088\u0001\u000b\u0092\u0001\u00020\n¨\u0006 "}, d2 = {"Landroidx/compose/foundation/text/b6;", "", "", "canCopy", "canPaste", "canCut", "canSelectAll", "canAutofill", "d", "(ZZZZZ)I", "", "value", "c", "(I)I", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "I", "l", "h", "(I)Z", "j", "i", "k", "g", "b", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@JvmInline
public final class b6 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    public static final a f13177b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f13178c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f13179d = 2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f13180e = 4;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f13181f = 8;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f13182g = 16;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f13183h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int f13184i = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f13185a;

    /* JADX INFO: compiled from: CommonContextMenuArea.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\u0006R\u0014\u0010\f\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\u0006R\u0014\u0010\r\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u0006R\u0014\u0010\u000e\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\u0006R\u0014\u0010\u000f\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0006¨\u0006\u0010"}, d2 = {"Landroidx/compose/foundation/text/b6$a;", "", "<init>", "()V", "Landroidx/compose/foundation/text/b6;", "None", "I", "a", "()I", "", "COPY", "PASTE", "CUT", "SELECT_ALL", "AUTO_FILL", "NONE", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public final int a() {
            return b6.f13184i;
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    private /* synthetic */ b6(int i10) {
        this.f13185a = i10;
    }

    public static final /* synthetic */ b6 b(int i10) {
        return new b6(i10);
    }

    private static int c(int i10) {
        return i10;
    }

    public static int d(boolean z10, boolean z11, boolean z12, boolean z13, boolean z14) {
        return (z10 ? 1 : 0) | (z11 ? 2 : 0) | (z12 ? 4 : 0) | (z13 ? 8 : 0) | (z14 ? 16 : 0);
    }

    public static boolean e(int i10, Object obj) {
        return (obj instanceof b6) && i10 == ((b6) obj).f13185a;
    }

    public static final boolean f(int i10, int i11) {
        return i10 == i11;
    }

    public static final boolean g(int i10) {
        return (i10 & 16) == 16;
    }

    public static final boolean h(int i10) {
        return (i10 & 1) == 1;
    }

    public static final boolean i(int i10) {
        return (i10 & 4) == 4;
    }

    public static final boolean j(int i10) {
        return (i10 & 2) == 2;
    }

    public static final boolean k(int i10) {
        return (i10 & 8) == 8;
    }

    public static int m(int i10) {
        return Integer.hashCode(i10);
    }

    public static String n(int i10) {
        return androidx.compose.animation.core.z.a("MenuItemsAvailability(value=", i10, ')');
    }

    public boolean equals(Object obj) {
        return e(this.f13185a, obj);
    }

    public int hashCode() {
        return Integer.hashCode(this.f13185a);
    }

    public final int l() {
        return this.f13185a;
    }

    public final /* synthetic */ int o() {
        return this.f13185a;
    }

    public String toString() {
        return n(this.f13185a);
    }
}