package androidx.compose.ui.text;

import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: EmojiSupportMatch.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087@\u0018\u0000 \u00102\u00020\u0001:\u0001\u000eB\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\u0005J\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\u0011"}, d2 = {"Landroidx/compose/ui/text/w;", "", "", "value", "e", "(I)I", "", "i", "(I)Ljava/lang/String;", "h", "other", "", "f", "(ILjava/lang/Object;)Z", "a", "I", "b", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
@JvmInline
public final class w {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    public static final a f37133b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f37134c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f37135d = 1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f37136e = 2;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f37137a;

    /* JADX INFO: compiled from: EmojiSupportMatch.android.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u0017\u0010\u000b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\b¨\u0006\r"}, d2 = {"Landroidx/compose/ui/text/w$a;", "", "<init>", "()V", "Landroidx/compose/ui/text/w;", "Default", "I", "b", "()I", "None", "c", "All", "a", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public final int a() {
            return w.f37136e;
        }

        public final int b() {
            return w.f37134c;
        }

        public final int c() {
            return w.f37135d;
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    private /* synthetic */ w(int i10) {
        this.f37137a = i10;
    }

    public static final /* synthetic */ w d(int i10) {
        return new w(i10);
    }

    public static int e(int i10) {
        return i10;
    }

    public static boolean f(int i10, Object obj) {
        return (obj instanceof w) && i10 == ((w) obj).f37137a;
    }

    public static final boolean g(int i10, int i11) {
        return i10 == i11;
    }

    public static int h(int i10) {
        return Integer.hashCode(i10);
    }

    @qd.l
    public static String i(int i10) {
        return i10 == f37134c ? "EmojiSupportMatch.Default" : i10 == f37135d ? "EmojiSupportMatch.None" : i10 == f37136e ? "EmojiSupportMatch.All" : androidx.compose.animation.core.z.a("Invalid(value=", i10, ')');
    }

    public boolean equals(Object obj) {
        return f(this.f37137a, obj);
    }

    public int hashCode() {
        return Integer.hashCode(this.f37137a);
    }

    public final /* synthetic */ int j() {
        return this.f37137a;
    }

    @qd.l
    public String toString() {
        return i(this.f37137a);
    }
}