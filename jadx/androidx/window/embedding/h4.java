package androidx.window.embedding;

import androidx.window.embedding.k4;
import androidx.window.embedding.z3;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: SplitPairRule.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\u0014\u0018\u00002\u00020\u0001:\u0001-B{\b\u0000\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\t\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\b\b\u0003\u0010\u000f\u001a\u00020\u000e\u0012\b\b\u0003\u0010\u0010\u001a\u00020\u000e\u0012\b\b\u0003\u0010\u0011\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0012\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0012¢\u0006\u0004\b\u0015\u0010\u0016J\u0018\u0010\u0018\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u0003H\u0080\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001c\u001a\u00020\f2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0096\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0007H\u0016¢\u0006\u0004\b \u0010!R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b\"\u0010(R\u0017\u0010\u000b\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0018\u0010'\u001a\u0004\b&\u0010(R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,¨\u0006."}, d2 = {"Landroidx/window/embedding/h4;", "Landroidx/window/embedding/k4;", "", "Landroidx/window/embedding/g4;", "filters", "Landroidx/window/embedding/z3;", "defaultSplitAttributes", "", "tag", "Landroidx/window/embedding/k4$d;", "finishPrimaryWithSecondary", "finishSecondaryWithPrimary", "", "clearTop", "", "minWidthDp", "minHeightDp", "minSmallestWidthDp", "Landroidx/window/embedding/g0;", "maxAspectRatioInPortrait", "maxAspectRatioInLandscape", "<init>", "(Ljava/util/Set;Landroidx/window/embedding/z3;Ljava/lang/String;Landroidx/window/embedding/k4$d;Landroidx/window/embedding/k4$d;ZIIILandroidx/window/embedding/g0;Landroidx/window/embedding/g0;)V", "filter", "o", "(Landroidx/window/embedding/g4;)Landroidx/window/embedding/h4;", "", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "()Ljava/lang/String;", "m", "Ljava/util/Set;", "l", "()Ljava/util/Set;", "n", "Landroidx/window/embedding/k4$d;", "()Landroidx/window/embedding/k4$d;", "p", "Z", "k", "()Z", "a", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class h4 extends k4 {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @qd.l
    private final Set<g4> f64444m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @qd.l
    private final k4.d f64445n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @qd.l
    private final k4.d f64446o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final boolean f64447p;

    public /* synthetic */ h4(Set set, z3 z3Var, String str, k4.d dVar, k4.d dVar2, boolean z10, int i10, int i11, int i12, g0 g0Var, g0 g0Var2, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this(set, z3Var, (i13 & 4) != 0 ? null : str, (i13 & 8) != 0 ? k4.d.f64526d : dVar, (i13 & 16) != 0 ? k4.d.f64527e : dVar2, (i13 & 32) != 0 ? false : z10, (i13 & 64) != 0 ? 600 : i10, (i13 & 128) != 0 ? 600 : i11, (i13 & 256) != 0 ? 600 : i12, (i13 & 512) != 0 ? k4.f64515k : g0Var, (i13 & 1024) != 0 ? k4.f64516l : g0Var2);
    }

    @Override // androidx.window.embedding.k4, androidx.window.embedding.t0
    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h4) || !super.equals(obj)) {
            return false;
        }
        h4 h4Var = (h4) obj;
        return Intrinsics.g(this.f64444m, h4Var.f64444m) && Intrinsics.g(this.f64445n, h4Var.f64445n) && Intrinsics.g(this.f64446o, h4Var.f64446o) && this.f64447p == h4Var.f64447p;
    }

    @Override // androidx.window.embedding.k4, androidx.window.embedding.t0
    public int hashCode() {
        return Boolean.hashCode(this.f64447p) + ((this.f64446o.hashCode() + ((this.f64445n.hashCode() + ((this.f64444m.hashCode() + (super.hashCode() * 31)) * 31)) * 31)) * 31);
    }

    public final boolean k() {
        return this.f64447p;
    }

    @qd.l
    public final Set<g4> l() {
        return this.f64444m;
    }

    @qd.l
    public final k4.d m() {
        return this.f64445n;
    }

    @qd.l
    public final k4.d n() {
        return this.f64446o;
    }

    @qd.l
    public final h4 o(@qd.l g4 filter) {
        Intrinsics.p(filter, "filter");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.addAll(this.f64444m);
        linkedHashSet.add(filter);
        a aVar = new a((Set<g4>) CollectionsKt.f6(linkedHashSet));
        aVar.k(a());
        aVar.j(j());
        aVar.h(h());
        aVar.i(i());
        aVar.g(g());
        aVar.f(f());
        aVar.d(this.f64445n);
        aVar.e(this.f64446o);
        aVar.b(this.f64447p);
        aVar.c(e());
        return aVar.a();
    }

    @Override // androidx.window.embedding.k4
    @qd.l
    public String toString() {
        return h4.class.getSimpleName() + "{tag=" + a() + ", defaultSplitAttributes=" + e() + ", minWidthDp=" + j() + ", minHeightDp=" + h() + ", minSmallestWidthDp=" + i() + ", maxAspectRatioInPortrait=" + g() + ", maxAspectRatioInLandscape=" + f() + ", clearTop=" + this.f64447p + ", finishPrimaryWithSecondary=" + this.f64445n + ", finishSecondaryWithPrimary=" + this.f64446o + ", filters=" + this.f64444m + '}';
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h4(@qd.l Set<g4> filters, @qd.l z3 defaultSplitAttributes, @qd.m String str, @qd.l k4.d finishPrimaryWithSecondary, @qd.l k4.d finishSecondaryWithPrimary, boolean z10, @androidx.annotation.g0(from = 0) int i10, @androidx.annotation.g0(from = 0) int i11, @androidx.annotation.g0(from = 0) int i12, @qd.l g0 maxAspectRatioInPortrait, @qd.l g0 maxAspectRatioInLandscape) {
        super(str, i10, i11, i12, maxAspectRatioInPortrait, maxAspectRatioInLandscape, defaultSplitAttributes);
        Intrinsics.p(filters, "filters");
        Intrinsics.p(defaultSplitAttributes, "defaultSplitAttributes");
        Intrinsics.p(finishPrimaryWithSecondary, "finishPrimaryWithSecondary");
        Intrinsics.p(finishSecondaryWithPrimary, "finishSecondaryWithPrimary");
        Intrinsics.p(maxAspectRatioInPortrait, "maxAspectRatioInPortrait");
        Intrinsics.p(maxAspectRatioInLandscape, "maxAspectRatioInLandscape");
        this.f64444m = filters;
        this.f64445n = finishPrimaryWithSecondary;
        this.f64446o = finishSecondaryWithPrimary;
        this.f64447p = z10;
    }

    /* JADX INFO: compiled from: SplitPairRule.kt */
    @Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000f\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006B\u0011\b\u0010\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0005\u0010\tJ\u0017\u0010\f\u001a\u00020\u00002\b\b\u0001\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u00002\b\b\u0001\u0010\u000e\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00002\b\b\u0001\u0010\u0010\u001a\u00020\n¢\u0006\u0004\b\u0011\u0010\rJ\u0015\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0016\u0010\u0015J\u0015\u0010\u0019\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001c\u001a\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u0017¢\u0006\u0004\b\u001c\u0010\u001aJ\u0015\u0010\u001f\u001a\u00020\u00002\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010#\u001a\u00020\u00002\u0006\u0010\"\u001a\u00020!¢\u0006\u0004\b#\u0010$J\u0017\u0010'\u001a\u00020\u00002\b\u0010&\u001a\u0004\u0018\u00010%¢\u0006\u0004\b'\u0010(J\r\u0010)\u001a\u00020\u0007¢\u0006\u0004\b)\u0010*R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010+R\u0018\u0010&\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010,R\u0016\u0010\u000b\u001a\u00020\n8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b#\u0010-R\u0016\u0010\u000e\u001a\u00020\n8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010-R\u0016\u0010\u0010\u001a\u00020\n8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010-R\u0016\u0010/\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010.R\u0016\u00100\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010.R\u0016\u0010\u0018\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u00101R\u0016\u0010\u001b\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u00101R\u0016\u0010\u001e\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u00102R\u0016\u0010\"\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u00103¨\u00064"}, d2 = {"Landroidx/window/embedding/h4$a;", "", "", "Landroidx/window/embedding/g4;", "filters", "<init>", "(Ljava/util/Set;)V", "Landroidx/window/embedding/h4;", "original", "(Landroidx/window/embedding/h4;)V", "", "minWidthDp", "j", "(I)Landroidx/window/embedding/h4$a;", "minHeightDp", "h", "minSmallestWidthDp", "i", "Landroidx/window/embedding/g0;", "aspectRatio", "g", "(Landroidx/window/embedding/g0;)Landroidx/window/embedding/h4$a;", "f", "Landroidx/window/embedding/k4$d;", "finishPrimaryWithSecondary", "d", "(Landroidx/window/embedding/k4$d;)Landroidx/window/embedding/h4$a;", "finishSecondaryWithPrimary", "e", "", "clearTop", "b", "(Z)Landroidx/window/embedding/h4$a;", "Landroidx/window/embedding/z3;", "defaultSplitAttributes", "c", "(Landroidx/window/embedding/z3;)Landroidx/window/embedding/h4$a;", "", "tag", "k", "(Ljava/lang/String;)Landroidx/window/embedding/h4$a;", "a", "()Landroidx/window/embedding/h4;", "Ljava/util/Set;", "Ljava/lang/String;", "I", "Landroidx/window/embedding/g0;", "maxAspectRatioInPortrait", "maxAspectRatioInLandscape", "Landroidx/window/embedding/k4$d;", "Z", "Landroidx/window/embedding/z3;", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSplitPairRule.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SplitPairRule.kt\nandroidx/window/embedding/SplitPairRule$Builder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,356:1\n1#2:357\n*E\n"})
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final Set<g4> f64448a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.m
        private String f64449b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @androidx.annotation.g0(from = 0)
        private int f64450c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @androidx.annotation.g0(from = 0)
        private int f64451d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @androidx.annotation.g0(from = 0)
        private int f64452e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @qd.l
        private g0 f64453f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @qd.l
        private g0 f64454g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        @qd.l
        private k4.d f64455h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        @qd.l
        private k4.d f64456i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private boolean f64457j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        @qd.l
        private z3 f64458k;

        public a(@qd.l Set<g4> filters) {
            Intrinsics.p(filters, "filters");
            this.f64448a = filters;
            this.f64450c = 600;
            this.f64451d = 600;
            this.f64452e = 600;
            this.f64453f = k4.f64515k;
            this.f64454g = k4.f64516l;
            this.f64455h = k4.d.f64526d;
            this.f64456i = k4.d.f64527e;
            this.f64458k = new z3.a().a();
        }

        @qd.l
        public final h4 a() {
            return new h4(this.f64448a, this.f64458k, this.f64449b, this.f64455h, this.f64456i, this.f64457j, this.f64450c, this.f64451d, this.f64452e, this.f64453f, this.f64454g);
        }

        @qd.l
        public final a b(boolean z10) {
            this.f64457j = z10;
            return this;
        }

        @qd.l
        public final a c(@qd.l z3 defaultSplitAttributes) {
            Intrinsics.p(defaultSplitAttributes, "defaultSplitAttributes");
            this.f64458k = defaultSplitAttributes;
            return this;
        }

        @qd.l
        public final a d(@qd.l k4.d finishPrimaryWithSecondary) {
            Intrinsics.p(finishPrimaryWithSecondary, "finishPrimaryWithSecondary");
            this.f64455h = finishPrimaryWithSecondary;
            return this;
        }

        @qd.l
        public final a e(@qd.l k4.d finishSecondaryWithPrimary) {
            Intrinsics.p(finishSecondaryWithPrimary, "finishSecondaryWithPrimary");
            this.f64456i = finishSecondaryWithPrimary;
            return this;
        }

        @qd.l
        public final a f(@qd.l g0 aspectRatio) {
            Intrinsics.p(aspectRatio, "aspectRatio");
            this.f64454g = aspectRatio;
            return this;
        }

        @qd.l
        public final a g(@qd.l g0 aspectRatio) {
            Intrinsics.p(aspectRatio, "aspectRatio");
            this.f64453f = aspectRatio;
            return this;
        }

        @qd.l
        public final a h(@androidx.annotation.g0(from = 0) int i10) {
            this.f64451d = i10;
            return this;
        }

        @qd.l
        public final a i(@androidx.annotation.g0(from = 0) int i10) {
            this.f64452e = i10;
            return this;
        }

        @qd.l
        public final a j(@androidx.annotation.g0(from = 0) int i10) {
            this.f64450c = i10;
            return this;
        }

        @qd.l
        public final a k(@qd.m String str) {
            this.f64449b = str;
            return this;
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public a(@qd.l h4 original) {
            this(original.l());
            Intrinsics.p(original, "original");
            this.f64449b = original.a();
            this.f64450c = original.j();
            this.f64451d = original.h();
            this.f64452e = original.i();
            g(original.g());
            f(original.f());
            d(original.m());
            e(original.n());
            this.f64457j = original.k();
            c(original.e());
        }
    }
}