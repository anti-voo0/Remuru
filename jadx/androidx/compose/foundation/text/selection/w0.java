package androidx.compose.foundation.text.selection;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Selection.kt */
/* JADX INFO: loaded from: classes.dex */
@androidx.compose.runtime.z2
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\b\u0081\b\u0018\u00002\u00020\u0001:\u0001\u000fB!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\u00002\b\u0010\t\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J.\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001c\u001a\u00020\u00052\b\u0010\t\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u001e\u001a\u0004\b\u001f\u0010\u0010R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u001e\u001a\u0004\b \u0010\u0010R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0012\u0010!\u001a\u0004\b\"\u0010\u0013¨\u0006#"}, d2 = {"Landroidx/compose/foundation/text/selection/w0;", "", "Landroidx/compose/foundation/text/selection/w0$a;", "start", "end", "", "handlesCrossed", "<init>", "(Landroidx/compose/foundation/text/selection/w0$a;Landroidx/compose/foundation/text/selection/w0$a;Z)V", "other", "i", "(Landroidx/compose/foundation/text/selection/w0;)Landroidx/compose/foundation/text/selection/w0;", "Landroidx/compose/ui/text/t4;", "j", "()J", "a", "()Landroidx/compose/foundation/text/selection/w0$a;", "b", "c", "()Z", "d", "(Landroidx/compose/foundation/text/selection/w0$a;Landroidx/compose/foundation/text/selection/w0$a;Z)Landroidx/compose/foundation/text/selection/w0;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "equals", "(Ljava/lang/Object;)Z", "Landroidx/compose/foundation/text/selection/w0$a;", "h", "f", "Z", "g", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class w0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f15734d = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final a f15735a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final a f15736b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f15737c;

    /* JADX INFO: compiled from: Selection.kt */
    @androidx.compose.runtime.z2
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\t\b\u0081\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ.\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0015\u0010\rJ\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u001a\u001a\u0004\b\u001b\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\u001c\u001a\u0004\b\u001d\u0010\rR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u001e\u001a\u0004\b\u001f\u0010\u000f¨\u0006 "}, d2 = {"Landroidx/compose/foundation/text/selection/w0$a;", "", "Landroidx/compose/ui/text/style/k;", "direction", "", "offset", "", "selectableId", "<init>", "(Landroidx/compose/ui/text/style/k;IJ)V", "a", "()Landroidx/compose/ui/text/style/k;", "b", "()I", "c", "()J", "d", "(Landroidx/compose/ui/text/style/k;IJ)Landroidx/compose/foundation/text/selection/w0$a;", "", "toString", "()Ljava/lang/String;", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "Landroidx/compose/ui/text/style/k;", "f", "I", "g", "J", "h", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final int f15738d = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final androidx.compose.ui.text.style.k f15739a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f15740b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long f15741c;

        public a(@qd.l androidx.compose.ui.text.style.k kVar, int i10, long j10) {
            this.f15739a = kVar;
            this.f15740b = i10;
            this.f15741c = j10;
        }

        public static a e(a aVar, androidx.compose.ui.text.style.k kVar, int i10, long j10, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                kVar = aVar.f15739a;
            }
            if ((i11 & 2) != 0) {
                i10 = aVar.f15740b;
            }
            if ((i11 & 4) != 0) {
                j10 = aVar.f15741c;
            }
            aVar.getClass();
            return new a(kVar, i10, j10);
        }

        @qd.l
        public final androidx.compose.ui.text.style.k a() {
            return this.f15739a;
        }

        public final int b() {
            return this.f15740b;
        }

        public final long c() {
            return this.f15741c;
        }

        @qd.l
        public final a d(@qd.l androidx.compose.ui.text.style.k kVar, int i10, long j10) {
            return new a(kVar, i10, j10);
        }

        public boolean equals(@qd.m Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f15739a == aVar.f15739a && this.f15740b == aVar.f15740b && this.f15741c == aVar.f15741c;
        }

        @qd.l
        public final androidx.compose.ui.text.style.k f() {
            return this.f15739a;
        }

        public final int g() {
            return this.f15740b;
        }

        public final long h() {
            return this.f15741c;
        }

        public int hashCode() {
            return Long.hashCode(this.f15741c) + androidx.compose.animation.core.r1.a(this.f15740b, this.f15739a.hashCode() * 31, 31);
        }

        @qd.l
        public String toString() {
            StringBuilder sb2 = new StringBuilder("AnchorInfo(direction=");
            sb2.append(this.f15739a);
            sb2.append(", offset=");
            sb2.append(this.f15740b);
            sb2.append(", selectableId=");
            return androidx.activity.l.a(sb2, this.f15741c, ')');
        }
    }

    public w0(@qd.l a aVar, @qd.l a aVar2, boolean z10) {
        this.f15735a = aVar;
        this.f15736b = aVar2;
        this.f15737c = z10;
    }

    public static w0 e(w0 w0Var, a aVar, a aVar2, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            aVar = w0Var.f15735a;
        }
        if ((i10 & 2) != 0) {
            aVar2 = w0Var.f15736b;
        }
        if ((i10 & 4) != 0) {
            z10 = w0Var.f15737c;
        }
        w0Var.getClass();
        return new w0(aVar, aVar2, z10);
    }

    @qd.l
    public final a a() {
        return this.f15735a;
    }

    @qd.l
    public final a b() {
        return this.f15736b;
    }

    public final boolean c() {
        return this.f15737c;
    }

    @qd.l
    public final w0 d(@qd.l a aVar, @qd.l a aVar2, boolean z10) {
        return new w0(aVar, aVar2, z10);
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w0)) {
            return false;
        }
        w0 w0Var = (w0) obj;
        return Intrinsics.g(this.f15735a, w0Var.f15735a) && Intrinsics.g(this.f15736b, w0Var.f15736b) && this.f15737c == w0Var.f15737c;
    }

    @qd.l
    public final a f() {
        return this.f15736b;
    }

    public final boolean g() {
        return this.f15737c;
    }

    @qd.l
    public final a h() {
        return this.f15735a;
    }

    public int hashCode() {
        return Boolean.hashCode(this.f15737c) + ((this.f15736b.hashCode() + (this.f15735a.hashCode() * 31)) * 31);
    }

    @qd.l
    public final w0 i(@qd.m w0 w0Var) {
        if (w0Var == null) {
            return this;
        }
        boolean z10 = this.f15737c;
        if (z10 || w0Var.f15737c) {
            return new w0(w0Var.f15737c ? w0Var.f15735a : w0Var.f15736b, z10 ? this.f15736b : this.f15735a, true);
        }
        return e(this, null, w0Var.f15736b, false, 5, null);
    }

    public final long j() {
        return androidx.compose.ui.text.u4.b(this.f15735a.g(), this.f15736b.g());
    }

    @qd.l
    public String toString() {
        StringBuilder sb2 = new StringBuilder("Selection(start=");
        sb2.append(this.f15735a);
        sb2.append(", end=");
        sb2.append(this.f15736b);
        sb2.append(", handlesCrossed=");
        return androidx.camera.core.impl.r3.a(sb2, this.f15737c, ')');
    }

    public /* synthetic */ w0(a aVar, a aVar2, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(aVar, aVar2, (i10 & 4) != 0 ? false : z10);
    }
}