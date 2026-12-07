package androidx.compose.foundation.text.input.internal;

import androidx.compose.foundation.text.input.k;
import com.hivemq.client.internal.shaded.io.netty.util.internal.StringUtil;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ChangeTracker.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0001\u0018\u00002\u00020\u0001:\u0001\u001eB\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0003\u0010\u0004J1\u0010\f\u001a\u00020\u000b2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\f\u0010\rJ%\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\u000b¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0019\u0010\u0018J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u001c\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00050\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u001c\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00050\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001fR\u0014\u0010#\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\"¨\u0006$"}, d2 = {"Landroidx/compose/foundation/text/input/internal/p;", "Landroidx/compose/foundation/text/input/k$a;", "initialChanges", "<init>", "(Landroidx/compose/foundation/text/input/internal/p;)V", "Landroidx/compose/foundation/text/input/internal/p$a;", "mergedOverlappingChange", "", "preMin", "preMax", "postDelta", "", "d", "(Landroidx/compose/foundation/text/input/internal/p$a;III)V", "preStart", "preEnd", "postLength", "f", "(III)V", "e", "()V", "changeIndex", "Landroidx/compose/ui/text/t4;", "c", "(I)J", "b", "", "toString", "()Ljava/lang/String;", "Landroidx/compose/runtime/collection/d;", "a", "Landroidx/compose/runtime/collection/d;", "_changes", "_changesTemp", "()I", "changeCount", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nChangeTracker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChangeTracker.kt\nandroidx/compose/foundation/text/input/internal/ChangeTracker\n+ 2 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 3 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,198:1\n1107#2:199\n1085#2,2:200\n1107#2:202\n1085#2,2:203\n424#3,5:205\n643#3,2:210\n429#3,3:212\n472#3:215\n643#3,2:216\n472#3:218\n472#3:220\n436#3,8:221\n516#3:229\n643#3,2:230\n1#4:219\n*S KotlinDebug\n*F\n+ 1 ChangeTracker.kt\nandroidx/compose/foundation/text/input/internal/ChangeTracker\n*L\n31#1:199\n31#1:200,2\n32#1:202\n32#1:203,2\n35#1:205,5\n36#1:210,2\n35#1:212,3\n78#1:215\n109#1:216,2\n131#1:218\n134#1:220\n138#1:221,8\n155#1:229\n188#1:230,2\n*E\n"})
public final class p implements k.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f14139c = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private androidx.compose.runtime.collection.d<a> f14140a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private androidx.compose.runtime.collection.d<a> f14141b;

    /* JADX INFO: compiled from: ChangeTracker.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\r\b\u0082\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\nJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\nJ8\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\nJ\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u0018\u001a\u0004\b\u0019\u0010\n\"\u0004\b\u001a\u0010\u001bR\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u0018\u001a\u0004\b\u001c\u0010\n\"\u0004\b\u001d\u0010\u001bR\"\u0010\u0005\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u0018\u001a\u0004\b\u001e\u0010\n\"\u0004\b\u001f\u0010\u001bR\"\u0010\u0006\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u0018\u001a\u0004\b \u0010\n\"\u0004\b!\u0010\u001b¨\u0006\""}, d2 = {"Landroidx/compose/foundation/text/input/internal/p$a;", "", "", "preStart", "preEnd", "originalStart", "originalEnd", "<init>", "(IIII)V", "a", "()I", "b", "c", "d", "e", "(IIII)Landroidx/compose/foundation/text/input/internal/p$a;", "", "toString", "()Ljava/lang/String;", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "j", "n", "(I)V", "i", "m", "h", "l", "g", "k", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f14142a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f14143b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f14144c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f14145d;

        public a(int i10, int i11, int i12, int i13) {
            this.f14142a = i10;
            this.f14143b = i11;
            this.f14144c = i12;
            this.f14145d = i13;
        }

        public static a f(a aVar, int i10, int i11, int i12, int i13, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                i10 = aVar.f14142a;
            }
            if ((i14 & 2) != 0) {
                i11 = aVar.f14143b;
            }
            if ((i14 & 4) != 0) {
                i12 = aVar.f14144c;
            }
            if ((i14 & 8) != 0) {
                i13 = aVar.f14145d;
            }
            aVar.getClass();
            return new a(i10, i11, i12, i13);
        }

        public final int a() {
            return this.f14142a;
        }

        public final int b() {
            return this.f14143b;
        }

        public final int c() {
            return this.f14144c;
        }

        public final int d() {
            return this.f14145d;
        }

        @qd.l
        public final a e(int i10, int i11, int i12, int i13) {
            return new a(i10, i11, i12, i13);
        }

        public boolean equals(@qd.m Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f14142a == aVar.f14142a && this.f14143b == aVar.f14143b && this.f14144c == aVar.f14144c && this.f14145d == aVar.f14145d;
        }

        public final int g() {
            return this.f14145d;
        }

        public final int h() {
            return this.f14144c;
        }

        public int hashCode() {
            return Integer.hashCode(this.f14145d) + androidx.compose.animation.core.r1.a(this.f14144c, androidx.compose.animation.core.r1.a(this.f14143b, Integer.hashCode(this.f14142a) * 31, 31), 31);
        }

        public final int i() {
            return this.f14143b;
        }

        public final int j() {
            return this.f14142a;
        }

        public final void k(int i10) {
            this.f14145d = i10;
        }

        public final void l(int i10) {
            this.f14144c = i10;
        }

        public final void m(int i10) {
            this.f14143b = i10;
        }

        public final void n(int i10) {
            this.f14142a = i10;
        }

        @qd.l
        public String toString() {
            StringBuilder sb2 = new StringBuilder("Change(preStart=");
            sb2.append(this.f14142a);
            sb2.append(", preEnd=");
            sb2.append(this.f14143b);
            sb2.append(", originalStart=");
            sb2.append(this.f14144c);
            sb2.append(", originalEnd=");
            return androidx.collection.j0.a(sb2, this.f14145d, ')');
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public p() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    private final void d(a aVar, int i10, int i11, int i12) {
        int i13;
        if (this.f14141b.J() == 0) {
            i13 = 0;
        } else {
            a aVarQ = this.f14141b.Q();
            i13 = aVarQ.i() - aVarQ.g();
        }
        if (aVar == null) {
            int i14 = i10 - i13;
            aVar = new a(i10, i11 + i12, i14, (i11 - i10) + i14);
        } else {
            if (aVar.j() > i10) {
                aVar.n(i10);
                aVar.l(i10);
            }
            if (i11 > aVar.i()) {
                int i15 = aVar.i() - aVar.g();
                aVar.m(i11);
                aVar.k(i11 - i15);
            }
            aVar.m(aVar.i() + i12);
        }
        this.f14141b.add(aVar);
    }

    @Override // androidx.compose.foundation.text.input.k.a
    public int a() {
        return this.f14140a.J();
    }

    @Override // androidx.compose.foundation.text.input.k.a
    public long b(int i10) {
        a aVar = this.f14140a.f29587a[i10];
        return androidx.compose.ui.text.u4.b(aVar.h(), aVar.g());
    }

    @Override // androidx.compose.foundation.text.input.k.a
    public long c(int i10) {
        a aVar = this.f14140a.f29587a[i10];
        return androidx.compose.ui.text.u4.b(aVar.j(), aVar.i());
    }

    public final void e() {
        this.f14140a.clear();
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(int i10, int i11, int i12) {
        int i13;
        if (i10 == i11 && i12 == 0) {
            return;
        }
        int iMin = Math.min(i10, i11);
        int iMax = Math.max(i10, i11);
        int i14 = i12 - (iMax - iMin);
        a aVar = null;
        boolean z10 = false;
        for (int i15 = 0; i15 < this.f14140a.J(); i15++) {
            a aVar2 = this.f14140a.f29587a[i15];
            int iJ = aVar2.j();
            if ((iMin > iJ || iJ > iMax) && (iMin > (i13 = aVar2.i()) || i13 > iMax)) {
                int iJ2 = aVar2.j();
                if (iMin > aVar2.i() || iJ2 > iMin) {
                    int iJ3 = aVar2.j();
                    if (iMax > aVar2.i() || iJ3 > iMax) {
                        if (aVar2.j() > iMax && !z10) {
                            d(aVar, iMin, iMax, i14);
                            z10 = true;
                        }
                        if (z10) {
                            aVar2.n(aVar2.j() + i14);
                            aVar2.m(aVar2.i() + i14);
                        }
                        this.f14141b.add(aVar2);
                    } else if (aVar == null) {
                        aVar = aVar2;
                    } else {
                        aVar.m(aVar2.i());
                        aVar.k(aVar2.g());
                    }
                }
            }
        }
        if (!z10) {
            d(aVar, iMin, iMax, i14);
        }
        androidx.compose.runtime.collection.d<a> dVar = this.f14140a;
        this.f14140a = this.f14141b;
        this.f14141b = dVar;
        dVar.clear();
    }

    @qd.l
    public String toString() {
        StringBuilder sb2 = new StringBuilder("ChangeList(changes=[");
        androidx.compose.runtime.collection.d<a> dVar = this.f14140a;
        a[] aVarArr = dVar.f29587a;
        int iJ = dVar.J();
        for (int i10 = 0; i10 < iJ; i10++) {
            a aVar = aVarArr[i10];
            sb2.append("(" + aVar.h() + StringUtil.COMMA + aVar.g() + ")->(" + aVar.j() + StringUtil.COMMA + aVar.i() + ')');
            if (i10 < this.f14140a.J() - 1) {
                sb2.append(", ");
            }
        }
        sb2.append("])");
        return sb2.toString();
    }

    public p(@qd.m p pVar) {
        androidx.compose.runtime.collection.d<a> dVar;
        this.f14140a = new androidx.compose.runtime.collection.d<>(new a[16], 0);
        this.f14141b = new androidx.compose.runtime.collection.d<>(new a[16], 0);
        if (pVar == null || (dVar = pVar.f14140a) == null) {
            return;
        }
        a[] aVarArr = dVar.f29587a;
        int iJ = dVar.J();
        for (int i10 = 0; i10 < iJ; i10++) {
            a aVar = aVarArr[i10];
            this.f14140a.add(new a(aVar.j(), aVar.i(), aVar.h(), aVar.g()));
        }
    }

    public /* synthetic */ p(p pVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : pVar);
    }
}