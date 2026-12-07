package androidx.window.embedding;

import android.content.Intent;
import androidx.window.embedding.k4;
import androidx.window.embedding.z3;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: SplitPlaceholderRule.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b\u0016\u0018\u00002\u00020\u0001:\u00010Bw\b\u0010\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0003\u0010\u000e\u001a\u00020\r\u0012\b\b\u0003\u0010\u000f\u001a\u00020\r\u0012\b\b\u0003\u0010\u0010\u001a\u00020\r\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0011\u0012\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0018\u0010\u0019\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u0005H\u0080\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001d\u001a\u00020\t2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0096\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0002H\u0016¢\u0006\u0004\b!\u0010\"R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b#\u0010)R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0019\u0010*\u001a\u0004\b'\u0010+R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/¨\u00061"}, d2 = {"Landroidx/window/embedding/j4;", "Landroidx/window/embedding/k4;", "", "tag", "", "Landroidx/window/embedding/f;", "filters", "Landroid/content/Intent;", "placeholderIntent", "", "isSticky", "Landroidx/window/embedding/k4$d;", "finishPrimaryWithPlaceholder", "", "minWidthDp", "minHeightDp", "minSmallestWidthDp", "Landroidx/window/embedding/g0;", "maxAspectRatioInPortrait", "maxAspectRatioInLandscape", "Landroidx/window/embedding/z3;", "defaultSplitAttributes", "<init>", "(Ljava/lang/String;Ljava/util/Set;Landroid/content/Intent;ZLandroidx/window/embedding/k4$d;IIILandroidx/window/embedding/g0;Landroidx/window/embedding/g0;Landroidx/window/embedding/z3;)V", "filter", "o", "(Landroidx/window/embedding/f;)Landroidx/window/embedding/j4;", "", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "()Ljava/lang/String;", "m", "Ljava/util/Set;", "k", "()Ljava/util/Set;", "n", "Landroid/content/Intent;", "()Landroid/content/Intent;", "Z", "()Z", "p", "Landroidx/window/embedding/k4$d;", "l", "()Landroidx/window/embedding/k4$d;", "a", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class j4 extends k4 {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @qd.l
    private final Set<f> f64484m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @qd.l
    private final Intent f64485n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final boolean f64486o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @qd.l
    private final k4.d f64487p;

    public /* synthetic */ j4(String str, Set set, Intent intent, boolean z10, k4.d dVar, int i10, int i11, int i12, g0 g0Var, g0 g0Var2, z3 z3Var, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this((i13 & 1) != 0 ? null : str, set, intent, z10, (i13 & 16) != 0 ? k4.d.f64527e : dVar, (i13 & 32) != 0 ? 600 : i10, (i13 & 64) != 0 ? 600 : i11, (i13 & 128) != 0 ? 600 : i12, (i13 & 256) != 0 ? k4.f64515k : g0Var, (i13 & 512) != 0 ? k4.f64516l : g0Var2, z3Var);
    }

    @Override // androidx.window.embedding.k4, androidx.window.embedding.t0
    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j4) || !super.equals(obj)) {
            return false;
        }
        j4 j4Var = (j4) obj;
        return this.f64485n.filterEquals(j4Var.f64485n) && this.f64486o == j4Var.f64486o && Intrinsics.g(this.f64487p, j4Var.f64487p) && Intrinsics.g(this.f64484m, j4Var.f64484m);
    }

    @Override // androidx.window.embedding.k4, androidx.window.embedding.t0
    public int hashCode() {
        return this.f64484m.hashCode() + ((this.f64487p.hashCode() + androidx.compose.animation.y2.a(this.f64486o, (this.f64485n.filterHashCode() + (super.hashCode() * 31)) * 31, 31)) * 31);
    }

    @qd.l
    public final Set<f> k() {
        return this.f64484m;
    }

    @qd.l
    public final k4.d l() {
        return this.f64487p;
    }

    @qd.l
    public final Intent m() {
        return this.f64485n;
    }

    public final boolean n() {
        return this.f64486o;
    }

    @qd.l
    public final j4 o(@qd.l f filter) {
        Intrinsics.p(filter, "filter");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.addAll(this.f64484m);
        linkedHashSet.add(filter);
        a aVar = new a(CollectionsKt.f6(linkedHashSet), this.f64485n);
        aVar.j(a());
        aVar.h(j());
        aVar.f(h());
        aVar.g(i());
        aVar.e(g());
        aVar.d(f());
        aVar.i(this.f64486o);
        aVar.c(this.f64487p);
        aVar.b(e());
        return aVar.a();
    }

    @Override // androidx.window.embedding.k4
    @qd.l
    public String toString() {
        return "SplitPlaceholderRule{tag=" + a() + ", defaultSplitAttributes=" + e() + ", minWidthDp=" + j() + ", minHeightDp=" + h() + ", minSmallestWidthDp=" + i() + ", maxAspectRatioInPortrait=" + g() + ", maxAspectRatioInLandscape=" + f() + ", placeholderIntent=" + this.f64485n + ", isSticky=" + this.f64486o + ", finishPrimaryWithPlaceholder=" + this.f64487p + ", filters=" + this.f64484m + '}';
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j4(@qd.m String str, @qd.l Set<f> filters, @qd.l Intent placeholderIntent, boolean z10, @qd.l k4.d finishPrimaryWithPlaceholder, @androidx.annotation.g0(from = 0) int i10, @androidx.annotation.g0(from = 0) int i11, @androidx.annotation.g0(from = 0) int i12, @qd.l g0 maxAspectRatioInPortrait, @qd.l g0 maxAspectRatioInLandscape, @qd.l z3 defaultSplitAttributes) {
        super(str, i10, i11, i12, maxAspectRatioInPortrait, maxAspectRatioInLandscape, defaultSplitAttributes);
        Intrinsics.p(filters, "filters");
        Intrinsics.p(placeholderIntent, "placeholderIntent");
        Intrinsics.p(finishPrimaryWithPlaceholder, "finishPrimaryWithPlaceholder");
        Intrinsics.p(maxAspectRatioInPortrait, "maxAspectRatioInPortrait");
        Intrinsics.p(maxAspectRatioInLandscape, "maxAspectRatioInLandscape");
        Intrinsics.p(defaultSplitAttributes, "defaultSplitAttributes");
        androidx.core.util.t.c(!finishPrimaryWithPlaceholder.equals(k4.d.f64526d), "NEVER is not a valid configuration for SplitPlaceholderRule. Please use FINISH_ALWAYS or FINISH_ADJACENT instead or refer to the current API.", new Object[0]);
        this.f64484m = CollectionsKt.f6(filters);
        this.f64485n = placeholderIntent;
        this.f64486o = z10;
        this.f64487p = finishPrimaryWithPlaceholder;
    }

    /* JADX INFO: compiled from: SplitPlaceholderRule.kt */
    @Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0011\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bB\u0011\b\u0010\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0007\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\u00002\b\b\u0001\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00002\b\b\u0001\u0010\u0010\u001a\u00020\f¢\u0006\u0004\b\u0011\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00002\b\b\u0001\u0010\u0012\u001a\u00020\f¢\u0006\u0004\b\u0013\u0010\u000fJ\u0015\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0018\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0018\u0010\u0017J\u0015\u0010\u001b\u001a\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001f\u001a\u00020\u00002\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010#\u001a\u00020\u00002\u0006\u0010\"\u001a\u00020!¢\u0006\u0004\b#\u0010$J\u0017\u0010'\u001a\u00020\u00002\b\u0010&\u001a\u0004\u0018\u00010%¢\u0006\u0004\b'\u0010(J\r\u0010)\u001a\u00020\t¢\u0006\u0004\b)\u0010*R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010+R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010,R\u0018\u0010&\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010-R\u0016\u0010\r\u001a\u00020\f8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010.R\u0016\u0010\u0010\u001a\u00020\f8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010.R\u0016\u0010\u0012\u001a\u00020\f8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010.R\u0016\u00100\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010/R\u0016\u00101\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010/R\u0016\u0010\u001a\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u00102R\u0016\u0010\u001e\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u00103R\u0016\u0010\"\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105¨\u00066"}, d2 = {"Landroidx/window/embedding/j4$a;", "", "", "Landroidx/window/embedding/f;", "filters", "Landroid/content/Intent;", "placeholderIntent", "<init>", "(Ljava/util/Set;Landroid/content/Intent;)V", "Landroidx/window/embedding/j4;", "original", "(Landroidx/window/embedding/j4;)V", "", "minWidthDp", "h", "(I)Landroidx/window/embedding/j4$a;", "minHeightDp", "f", "minSmallestWidthDp", "g", "Landroidx/window/embedding/g0;", "aspectRatio", "e", "(Landroidx/window/embedding/g0;)Landroidx/window/embedding/j4$a;", "d", "Landroidx/window/embedding/k4$d;", "finishPrimaryWithPlaceholder", "c", "(Landroidx/window/embedding/k4$d;)Landroidx/window/embedding/j4$a;", "", "isSticky", "i", "(Z)Landroidx/window/embedding/j4$a;", "Landroidx/window/embedding/z3;", "defaultSplitAttributes", "b", "(Landroidx/window/embedding/z3;)Landroidx/window/embedding/j4$a;", "", "tag", "j", "(Ljava/lang/String;)Landroidx/window/embedding/j4$a;", "a", "()Landroidx/window/embedding/j4;", "Ljava/util/Set;", "Landroid/content/Intent;", "Ljava/lang/String;", "I", "Landroidx/window/embedding/g0;", "maxAspectRatioInPortrait", "maxAspectRatioInLandscape", "Landroidx/window/embedding/k4$d;", "Z", "k", "Landroidx/window/embedding/z3;", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSplitPlaceholderRule.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SplitPlaceholderRule.kt\nandroidx/window/embedding/SplitPlaceholderRule$Builder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,366:1\n1#2:367\n*E\n"})
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final Set<f> f64488a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        private final Intent f64489b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @qd.m
        private String f64490c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @androidx.annotation.g0(from = 0)
        private int f64491d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @androidx.annotation.g0(from = 0)
        private int f64492e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @androidx.annotation.g0(from = 0)
        private int f64493f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @qd.l
        private g0 f64494g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        @qd.l
        private g0 f64495h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        @qd.l
        private k4.d f64496i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private boolean f64497j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        @qd.l
        private z3 f64498k;

        public a(@qd.l Set<f> filters, @qd.l Intent placeholderIntent) {
            Intrinsics.p(filters, "filters");
            Intrinsics.p(placeholderIntent, "placeholderIntent");
            this.f64488a = filters;
            this.f64489b = placeholderIntent;
            this.f64491d = 600;
            this.f64492e = 600;
            this.f64493f = 600;
            this.f64494g = k4.f64515k;
            this.f64495h = k4.f64516l;
            this.f64496i = k4.d.f64527e;
            this.f64498k = new z3.a().a();
        }

        @qd.l
        public final j4 a() {
            return new j4(this.f64490c, this.f64488a, this.f64489b, this.f64497j, this.f64496i, this.f64491d, this.f64492e, this.f64493f, this.f64494g, this.f64495h, this.f64498k);
        }

        @qd.l
        public final a b(@qd.l z3 defaultSplitAttributes) {
            Intrinsics.p(defaultSplitAttributes, "defaultSplitAttributes");
            this.f64498k = defaultSplitAttributes;
            return this;
        }

        @qd.l
        public final a c(@qd.l k4.d finishPrimaryWithPlaceholder) {
            Intrinsics.p(finishPrimaryWithPlaceholder, "finishPrimaryWithPlaceholder");
            this.f64496i = finishPrimaryWithPlaceholder;
            return this;
        }

        @qd.l
        public final a d(@qd.l g0 aspectRatio) {
            Intrinsics.p(aspectRatio, "aspectRatio");
            this.f64495h = aspectRatio;
            return this;
        }

        @qd.l
        public final a e(@qd.l g0 aspectRatio) {
            Intrinsics.p(aspectRatio, "aspectRatio");
            this.f64494g = aspectRatio;
            return this;
        }

        @qd.l
        public final a f(@androidx.annotation.g0(from = 0) int i10) {
            this.f64492e = i10;
            return this;
        }

        @qd.l
        public final a g(@androidx.annotation.g0(from = 0) int i10) {
            this.f64493f = i10;
            return this;
        }

        @qd.l
        public final a h(@androidx.annotation.g0(from = 0) int i10) {
            this.f64491d = i10;
            return this;
        }

        @qd.l
        public final a i(boolean z10) {
            this.f64497j = z10;
            return this;
        }

        @qd.l
        public final a j(@qd.m String str) {
            this.f64490c = str;
            return this;
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public a(@qd.l j4 original) {
            this(original.k(), original.m());
            Intrinsics.p(original, "original");
            this.f64490c = original.a();
            this.f64491d = original.j();
            this.f64492e = original.h();
            this.f64493f = original.i();
            e(original.g());
            d(original.f());
            c(original.l());
            this.f64497j = original.n();
            b(original.e());
        }
    }
}