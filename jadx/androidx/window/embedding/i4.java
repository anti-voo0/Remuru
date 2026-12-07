package androidx.window.embedding;

import androidx.window.embedding.z3;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: SplitPinRule.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\r\u0018\u00002\u00020\u0001:\u0001\u001dBW\b\u0000\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0003\u0010\t\u001a\u00020\b\u0012\b\b\u0003\u0010\n\u001a\u00020\b\u0012\b\b\u0003\u0010\u000b\u001a\u00020\b\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u000e\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0096\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Landroidx/window/embedding/i4;", "Landroidx/window/embedding/k4;", "", "tag", "Landroidx/window/embedding/z3;", "defaultSplitAttributes", "", "isSticky", "", "minWidthDp", "minHeightDp", "minSmallestWidthDp", "Landroidx/window/embedding/g0;", "maxAspectRatioInPortrait", "maxAspectRatioInLandscape", "<init>", "(Ljava/lang/String;Landroidx/window/embedding/z3;ZIIILandroidx/window/embedding/g0;Landroidx/window/embedding/g0;)V", "", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "()Ljava/lang/String;", "m", "Z", "k", "()Z", "a", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class i4 extends k4 {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final boolean f64467m;

    /* JADX INFO: compiled from: SplitPinRule.kt */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00002\b\b\u0001\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\t\u001a\u00020\u00002\b\b\u0001\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\u00002\b\b\u0001\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\u0007J\u0015\u0010\u000e\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0010\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0010\u0010\u000fJ\u0015\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00002\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001b\u001a\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001e\u0010\u001fR\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010 R\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010!R\u0016\u0010\b\u001a\u00020\u00048\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010!R\u0016\u0010\n\u001a\u00020\u00048\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010!R\u0016\u0010#\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\"R\u0016\u0010$\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\"R\u0016\u0010\u0012\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010%R\u0016\u0010\u001a\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010&¨\u0006'"}, d2 = {"Landroidx/window/embedding/i4$a;", "", "<init>", "()V", "", "minWidthDp", "g", "(I)Landroidx/window/embedding/i4$a;", "minHeightDp", "e", "minSmallestWidthDp", "f", "Landroidx/window/embedding/g0;", "aspectRatio", "d", "(Landroidx/window/embedding/g0;)Landroidx/window/embedding/i4$a;", "c", "Landroidx/window/embedding/z3;", "defaultSplitAttributes", "b", "(Landroidx/window/embedding/z3;)Landroidx/window/embedding/i4$a;", "", "tag", "i", "(Ljava/lang/String;)Landroidx/window/embedding/i4$a;", "", "isSticky", "h", "(Z)Landroidx/window/embedding/i4$a;", "Landroidx/window/embedding/i4;", "a", "()Landroidx/window/embedding/i4;", "Ljava/lang/String;", "I", "Landroidx/window/embedding/g0;", "maxAspectRatioInPortrait", "maxAspectRatioInLandscape", "Landroidx/window/embedding/z3;", "Z", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSplitPinRule.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SplitPinRule.kt\nandroidx/window/embedding/SplitPinRule$Builder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,238:1\n1#2:239\n*E\n"})
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.m
        private String f64468a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @androidx.annotation.g0(from = 0)
        private int f64469b = 600;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @androidx.annotation.g0(from = 0)
        private int f64470c = 600;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @androidx.annotation.g0(from = 0)
        private int f64471d = 600;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @qd.l
        private g0 f64472e = k4.f64515k;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @qd.l
        private g0 f64473f = k4.f64516l;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @qd.l
        private z3 f64474g = new z3.a().a();

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f64475h;

        @qd.l
        public final i4 a() {
            return new i4(this.f64468a, this.f64474g, this.f64475h, this.f64469b, this.f64470c, this.f64471d, this.f64472e, this.f64473f);
        }

        @qd.l
        public final a b(@qd.l z3 defaultSplitAttributes) {
            Intrinsics.p(defaultSplitAttributes, "defaultSplitAttributes");
            this.f64474g = defaultSplitAttributes;
            return this;
        }

        @qd.l
        public final a c(@qd.l g0 aspectRatio) {
            Intrinsics.p(aspectRatio, "aspectRatio");
            this.f64473f = aspectRatio;
            return this;
        }

        @qd.l
        public final a d(@qd.l g0 aspectRatio) {
            Intrinsics.p(aspectRatio, "aspectRatio");
            this.f64472e = aspectRatio;
            return this;
        }

        @qd.l
        public final a e(@androidx.annotation.g0(from = 0) int i10) {
            this.f64470c = i10;
            return this;
        }

        @qd.l
        public final a f(@androidx.annotation.g0(from = 0) int i10) {
            this.f64471d = i10;
            return this;
        }

        @qd.l
        public final a g(@androidx.annotation.g0(from = 0) int i10) {
            this.f64469b = i10;
            return this;
        }

        @qd.l
        public final a h(boolean z10) {
            this.f64475h = z10;
            return this;
        }

        @qd.l
        public final a i(@qd.m String str) {
            this.f64468a = str;
            return this;
        }
    }

    public /* synthetic */ i4(String str, z3 z3Var, boolean z10, int i10, int i11, int i12, g0 g0Var, g0 g0Var2, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this((i13 & 1) != 0 ? null : str, z3Var, z10, (i13 & 8) != 0 ? 600 : i10, (i13 & 16) != 0 ? 600 : i11, (i13 & 32) != 0 ? 600 : i12, (i13 & 64) != 0 ? k4.f64515k : g0Var, (i13 & 128) != 0 ? k4.f64516l : g0Var2);
    }

    @Override // androidx.window.embedding.k4, androidx.window.embedding.t0
    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof i4) && super.equals(obj) && this.f64467m == ((i4) obj).f64467m;
    }

    @Override // androidx.window.embedding.k4, androidx.window.embedding.t0
    public int hashCode() {
        return Boolean.hashCode(this.f64467m) + (super.hashCode() * 31);
    }

    public final boolean k() {
        return this.f64467m;
    }

    @Override // androidx.window.embedding.k4
    @qd.l
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(i4.class.getSimpleName());
        sb2.append("{tag=");
        sb2.append(a());
        sb2.append(", defaultSplitAttributes=");
        sb2.append(e());
        sb2.append(", isSticky=");
        return androidx.camera.core.impl.r3.a(sb2, this.f64467m, '}');
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i4(@qd.m String str, @qd.l z3 defaultSplitAttributes, boolean z10, @androidx.annotation.g0(from = 0) int i10, @androidx.annotation.g0(from = 0) int i11, @androidx.annotation.g0(from = 0) int i12, @qd.l g0 maxAspectRatioInPortrait, @qd.l g0 maxAspectRatioInLandscape) {
        super(str, i10, i11, i12, maxAspectRatioInPortrait, maxAspectRatioInLandscape, defaultSplitAttributes);
        Intrinsics.p(defaultSplitAttributes, "defaultSplitAttributes");
        Intrinsics.p(maxAspectRatioInPortrait, "maxAspectRatioInPortrait");
        Intrinsics.p(maxAspectRatioInLandscape, "maxAspectRatioInLandscape");
        this.f64467m = z10;
    }
}