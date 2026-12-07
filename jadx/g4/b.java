package g4;

import androidx.collection.j0;
import androidx.compose.animation.core.z;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.apache.commons.io.j;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: WindowSizeClass.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001bB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006B\u0019\b\u0016\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\u0005\u0010\nJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u0002¢\u0006\u0004\b\u0010\u0010\u000eJ\u001d\u0010\u0011\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0014\u001a\u00020\f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u0017R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001c\u001a\u0004\b\u001e\u0010\u0017R\u001a\u0010$\u001a\u00020\u001f8FX\u0087\u0004¢\u0006\f\u0012\u0004\b\"\u0010#\u001a\u0004\b \u0010!R\u001a\u0010)\u001a\u00020%8FX\u0087\u0004¢\u0006\f\u0012\u0004\b(\u0010#\u001a\u0004\b&\u0010'¨\u0006*"}, d2 = {"Lg4/b;", "", "", "minWidthDp", "minHeightDp", "<init>", "(II)V", "", "widthDp", "heightDp", "(FF)V", "widthDpBreakpoint", "", "j", "(I)Z", "heightDpBreakpoint", "i", "h", "(II)Z", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "a", "I", "c", "b", "Lg4/d;", "f", "()Lg4/d;", "g", "()V", "windowWidthSizeClass", "Lg4/a;", "d", "()Lg4/a;", "e", "windowHeightSizeClass", "window-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @l
    public static final a f96920c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f96921d = 600;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f96922e = 840;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f96923f = 1200;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f96924g = 1600;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f96925h = 480;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f96926i = 900;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @l
    private static final List<Integer> f96927j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @l
    private static final List<Integer> f96928k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @l
    private static final List<Integer> f96929l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @l
    private static final List<Integer> f96930m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @l
    @JvmField
    public static final Set<b> f96931n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @l
    @JvmField
    public static final Set<b> f96932o;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f96933a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f96934b;

    /* JADX INFO: compiled from: WindowSizeClass.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0014\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J1\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\fH\u0007¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u00058\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\u00058\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0012R\u0014\u0010\u0014\u001a\u00020\u00058\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0012R\u0014\u0010\u0015\u001a\u00020\u00058\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00058\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0012R\u0014\u0010\u0017\u001a\u00020\u00058\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0017\u0010\u0012R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0019R\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0019R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u0019R\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u001e¨\u0006 "}, d2 = {"Lg4/b$a;", "", "<init>", "()V", "", "", "widthBreakpoints", "heightBreakpoints", "", "Lg4/b;", "c", "(Ljava/util/List;Ljava/util/List;)Ljava/util/Set;", "", "dpWidth", "dpHeight", "b", "(FF)Lg4/b;", "WIDTH_DP_MEDIUM_LOWER_BOUND", "I", "WIDTH_DP_EXPANDED_LOWER_BOUND", "WIDTH_DP_LARGE_LOWER_BOUND", "WIDTH_DP_EXTRA_LARGE_LOWER_BOUND", "HEIGHT_DP_MEDIUM_LOWER_BOUND", "HEIGHT_DP_EXPANDED_LOWER_BOUND", "WIDTH_DP_BREAKPOINTS_V1", "Ljava/util/List;", "WIDTH_DP_BREAKPOINTS_V2", "HEIGHT_DP_BREAKPOINTS_V1", "HEIGHT_DP_BREAKPOINTS_V2", "BREAKPOINTS_V1", "Ljava/util/Set;", "BREAKPOINTS_V2", "window-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nWindowSizeClass.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WindowSizeClass.kt\nandroidx/window/core/layout/WindowSizeClass$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,241:1\n1368#2:242\n1454#2,2:243\n1557#2:245\n1628#2,3:246\n1456#2,3:249\n*S KotlinDebug\n*F\n+ 1 WindowSizeClass.kt\nandroidx/window/core/layout/WindowSizeClass$Companion\n*L\n180#1:242\n180#1:243,2\n181#1:245\n181#1:246,3\n180#1:249,3\n*E\n"})
    public static final class a {
        private a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Set<b> c(List<Integer> list, List<Integer> list2) {
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Number) it.next()).intValue();
                List<Integer> list3 = list2;
                ArrayList arrayList2 = new ArrayList(CollectionsKt.d0(list3, 10));
                Iterator<T> it2 = list3.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(new b(iIntValue, ((Number) it2.next()).intValue()));
                }
                CollectionsKt.s0(arrayList, arrayList2);
            }
            return CollectionsKt.f6(arrayList);
        }

        @Deprecated(message = "Use computeWindowSizeClass instead.", replaceWith = @ReplaceWith(expression = "BREAKPOINTS_V1.computeWindowSizeClass(widthDp = dpWidth, heightDp = dpHeight)", imports = {"androidx.window.core.layout.computeWindowSizeClass"}))
        @JvmStatic
        @l
        public final b b(float f10, float f11) {
            int i10 = 0;
            int i11 = f10 >= 840.0f ? b.f96922e : f10 >= 600.0f ? 600 : 0;
            if (f11 >= 900.0f) {
                i10 = 900;
            } else if (f11 >= 480.0f) {
                i10 = b.f96925h;
            }
            return new b(i11, i10);
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    static {
        a aVar = new a();
        f96920c = aVar;
        List<Integer> listQ = CollectionsKt.Q(0, 600, Integer.valueOf(f96922e));
        f96927j = listQ;
        List<Integer> listI4 = CollectionsKt.I4(listQ, CollectionsKt.Q(1200, Integer.valueOf(f96924g)));
        f96928k = listI4;
        List<Integer> listQ2 = CollectionsKt.Q(0, Integer.valueOf(f96925h), 900);
        f96929l = listQ2;
        f96930m = listQ2;
        f96931n = aVar.c(listQ, listQ2);
        f96932o = aVar.c(listI4, listQ2);
    }

    public b(int i10, int i11) {
        this.f96933a = i10;
        this.f96934b = i11;
        if (i10 < 0) {
            throw new IllegalArgumentException(z.a("Expected minWidthDp to be at least 0, minWidthDp: ", i10, j.f116242a).toString());
        }
        if (i11 < 0) {
            throw new IllegalArgumentException(z.a("Expected minHeightDp to be at least 0, minHeightDp: ", i11, j.f116242a).toString());
        }
    }

    @Deprecated(message = "Use computeWindowSizeClass instead.", replaceWith = @ReplaceWith(expression = "BREAKPOINTS_V1.computeWindowSizeClass(widthDp = dpWidth, heightDp = dpHeight)", imports = {"androidx.window.core.layout.computeWindowSizeClass"}))
    @JvmStatic
    @l
    public static final b a(float f10, float f11) {
        return f96920c.b(f10, f11);
    }

    @Deprecated(message = "Use either isHeightAtLeastBreakpoint or isAtLeastBreakpoint to check matching bounds.")
    public static /* synthetic */ void e() {
    }

    @Deprecated(message = "Use either isWidthAtLeastBreakpoint or isAtLeastBreakpoint to check matching bounds.")
    public static /* synthetic */ void g() {
    }

    public final int b() {
        return this.f96934b;
    }

    public final int c() {
        return this.f96933a;
    }

    @l
    public final g4.a d() {
        return g4.a.f96915b.a(this.f96934b);
    }

    public boolean equals(@m Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || b.class != obj.getClass()) {
            return false;
        }
        b bVar = (b) obj;
        return this.f96933a == bVar.f96933a && this.f96934b == bVar.f96934b;
    }

    @l
    public final d f() {
        return d.f96935b.a(this.f96933a);
    }

    public final boolean h(int i10, int i11) {
        return j(i10) && i(i11);
    }

    public int hashCode() {
        return (this.f96933a * 31) + this.f96934b;
    }

    public final boolean i(int i10) {
        return this.f96934b >= i10;
    }

    public final boolean j(int i10) {
        return this.f96933a >= i10;
    }

    @l
    public String toString() {
        StringBuilder sb2 = new StringBuilder("WindowSizeClass(minWidthDp=");
        sb2.append(this.f96933a);
        sb2.append(", minHeightDp=");
        return j0.a(sb2, this.f96934b, ')');
    }

    public b(float f10, float f11) {
        this((int) f10, (int) f11);
    }
}