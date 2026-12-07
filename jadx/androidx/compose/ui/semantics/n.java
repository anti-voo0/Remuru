package androidx.compose.ui.semantics;

import androidx.compose.runtime.z2;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: SemanticsProperties.kt */
/* JADX INFO: loaded from: classes2.dex */
@z2
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087@\u0018\u0000 \u00112\u00020\u0001:\u0001\u000fB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\u0012"}, d2 = {"Landroidx/compose/ui/semantics/n;", "", "", "value", "k", "(I)I", "", "o", "(I)Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "b", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@JvmInline
public final class n {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    public static final a f35988b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f35989c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f35990d = 1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f35991e = 2;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f35992f = 3;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f35993g = 4;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f35994h = 5;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int f35995i = 6;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final int f35996j = 7;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final int f35997k = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f35998a;

    /* JADX INFO: compiled from: SemanticsProperties.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u0017\u0010\u000b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\bR\u0017\u0010\r\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\u000e\u0010\bR\u0017\u0010\u000f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0006\u001a\u0004\b\u0010\u0010\bR\u0017\u0010\u0011\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0006\u001a\u0004\b\u0012\u0010\bR\u0017\u0010\u0013\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0006\u001a\u0004\b\u0014\u0010\bR\u0017\u0010\u0015\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0006\u001a\u0004\b\u0016\u0010\bR\u0017\u0010\u0017\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0006\u001a\u0004\b\u0018\u0010\b¨\u0006\u0019"}, d2 = {"Landroidx/compose/ui/semantics/n$a;", "", "<init>", "()V", "Landroidx/compose/ui/semantics/n;", "Button", "I", "a", "()I", "Checkbox", "c", "Switch", "g", "RadioButton", "f", "Tab", "h", "Image", "e", "DropdownList", "d", "ValuePicker", "i", "Carousel", "b", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public final int a() {
            return n.f35989c;
        }

        public final int b() {
            return n.f35997k;
        }

        public final int c() {
            return n.f35990d;
        }

        public final int d() {
            return n.f35995i;
        }

        public final int e() {
            return n.f35994h;
        }

        public final int f() {
            return n.f35992f;
        }

        public final int g() {
            return n.f35991e;
        }

        public final int h() {
            return n.f35993g;
        }

        public final int i() {
            return n.f35996j;
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    private /* synthetic */ n(int i10) {
        this.f35998a = i10;
    }

    public static final /* synthetic */ n j(int i10) {
        return new n(i10);
    }

    private static int k(int i10) {
        return i10;
    }

    public static boolean l(int i10, Object obj) {
        return (obj instanceof n) && i10 == ((n) obj).f35998a;
    }

    public static final boolean m(int i10, int i11) {
        return i10 == i11;
    }

    public static int n(int i10) {
        return Integer.hashCode(i10);
    }

    @qd.l
    public static String o(int i10) {
        return i10 == f35989c ? "Button" : i10 == f35990d ? "Checkbox" : i10 == f35991e ? "Switch" : i10 == f35992f ? "RadioButton" : i10 == f35993g ? "Tab" : i10 == f35994h ? "Image" : i10 == f35995i ? "DropdownList" : i10 == f35996j ? "Picker" : i10 == f35997k ? "Carousel" : "Unknown";
    }

    public boolean equals(Object obj) {
        return l(this.f35998a, obj);
    }

    public int hashCode() {
        return Integer.hashCode(this.f35998a);
    }

    public final /* synthetic */ int p() {
        return this.f35998a;
    }

    @qd.l
    public String toString() {
        return o(this.f35998a);
    }
}