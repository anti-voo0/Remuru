package androidx.compose.material3.internal;

import androidx.compose.material3.internal.a3;
import androidx.compose.ui.e;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MenuPosition.kt */
/* JADX INFO: loaded from: classes.dex */
@androidx.compose.runtime.z2
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\bÁ\u0002\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006"}, d2 = {"Landroidx/compose/material3/internal/p;", "", "<init>", "()V", "a", "b", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final p f23364a = new p();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f23365b = 0;

    /* JADX INFO: compiled from: MenuPosition.kt */
    @androidx.compose.runtime.z2
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÂ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÂ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0010\u0010\f\u001a\u00020\u0005HÂ\u0003¢\u0006\u0004\b\f\u0010\rJ/\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J.\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u001c\u0010\rJ\u001a\u0010 \u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dHÖ\u0003¢\u0006\u0004\b \u0010!R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\"R\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\"R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010#¨\u0006$"}, d2 = {"Landroidx/compose/material3/internal/p$a;", "Landroidx/compose/material3/internal/a3$a;", "Landroidx/compose/ui/e$b;", "menuAlignment", "anchorAlignment", "", "offset", "<init>", "(Landroidx/compose/ui/e$b;Landroidx/compose/ui/e$b;I)V", "b", "()Landroidx/compose/ui/e$b;", "c", "d", "()I", "Landroidx/compose/ui/unit/t;", "anchorBounds", "Landroidx/compose/ui/unit/v;", "windowSize", "menuWidth", "Landroidx/compose/ui/unit/x;", "layoutDirection", "a", "(Landroidx/compose/ui/unit/t;JILandroidx/compose/ui/unit/x;)I", "e", "(Landroidx/compose/ui/e$b;Landroidx/compose/ui/e$b;I)Landroidx/compose/material3/internal/p$a;", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Landroidx/compose/ui/e$b;", "I", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a implements a3.a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final int f23366d = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final e.b f23367a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        private final e.b f23368b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f23369c;

        public a(@qd.l e.b bVar, @qd.l e.b bVar2, int i10) {
            this.f23367a = bVar;
            this.f23368b = bVar2;
            this.f23369c = i10;
        }

        private final e.b b() {
            return this.f23367a;
        }

        private final e.b c() {
            return this.f23368b;
        }

        private final int d() {
            return this.f23369c;
        }

        public static a f(a aVar, e.b bVar, e.b bVar2, int i10, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                bVar = aVar.f23367a;
            }
            if ((i11 & 2) != 0) {
                bVar2 = aVar.f23368b;
            }
            if ((i11 & 4) != 0) {
                i10 = aVar.f23369c;
            }
            aVar.getClass();
            return new a(bVar, bVar2, i10);
        }

        @Override // androidx.compose.material3.internal.a3.a
        public int a(@qd.l androidx.compose.ui.unit.t tVar, long j10, int i10, @qd.l androidx.compose.ui.unit.x xVar) {
            int iA = this.f23368b.a(0, tVar.G(), xVar);
            return tVar.t() + iA + (-this.f23367a.a(0, i10, xVar)) + (xVar == androidx.compose.ui.unit.x.Ltr ? this.f23369c : -this.f23369c);
        }

        @qd.l
        public final a e(@qd.l e.b bVar, @qd.l e.b bVar2, int i10) {
            return new a(bVar, bVar2, i10);
        }

        public boolean equals(@qd.m Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.g(this.f23367a, aVar.f23367a) && Intrinsics.g(this.f23368b, aVar.f23368b) && this.f23369c == aVar.f23369c;
        }

        public int hashCode() {
            return Integer.hashCode(this.f23369c) + ((this.f23368b.hashCode() + (this.f23367a.hashCode() * 31)) * 31);
        }

        @qd.l
        public String toString() {
            StringBuilder sb2 = new StringBuilder("Horizontal(menuAlignment=");
            sb2.append(this.f23367a);
            sb2.append(", anchorAlignment=");
            sb2.append(this.f23368b);
            sb2.append(", offset=");
            return androidx.collection.j0.a(sb2, this.f23369c, ')');
        }
    }

    /* JADX INFO: compiled from: MenuPosition.kt */
    @androidx.compose.runtime.z2
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÂ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÂ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0010\u0010\f\u001a\u00020\u0005HÂ\u0003¢\u0006\u0004\b\f\u0010\rJ'\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J.\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u001a\u0010\rJ\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bHÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010 R\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010 R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010!¨\u0006\""}, d2 = {"Landroidx/compose/material3/internal/p$b;", "Landroidx/compose/material3/internal/a3$b;", "Landroidx/compose/ui/e$c;", "menuAlignment", "anchorAlignment", "", "offset", "<init>", "(Landroidx/compose/ui/e$c;Landroidx/compose/ui/e$c;I)V", "b", "()Landroidx/compose/ui/e$c;", "c", "d", "()I", "Landroidx/compose/ui/unit/t;", "anchorBounds", "Landroidx/compose/ui/unit/v;", "windowSize", "menuHeight", "a", "(Landroidx/compose/ui/unit/t;JI)I", "e", "(Landroidx/compose/ui/e$c;Landroidx/compose/ui/e$c;I)Landroidx/compose/material3/internal/p$b;", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Landroidx/compose/ui/e$c;", "I", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class b implements a3.b {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final int f23370d = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final e.c f23371a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        private final e.c f23372b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f23373c;

        public b(@qd.l e.c cVar, @qd.l e.c cVar2, int i10) {
            this.f23371a = cVar;
            this.f23372b = cVar2;
            this.f23373c = i10;
        }

        private final e.c b() {
            return this.f23371a;
        }

        private final e.c c() {
            return this.f23372b;
        }

        private final int d() {
            return this.f23373c;
        }

        public static b f(b bVar, e.c cVar, e.c cVar2, int i10, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                cVar = bVar.f23371a;
            }
            if ((i11 & 2) != 0) {
                cVar2 = bVar.f23372b;
            }
            if ((i11 & 4) != 0) {
                i10 = bVar.f23373c;
            }
            bVar.getClass();
            return new b(cVar, cVar2, i10);
        }

        @Override // androidx.compose.material3.internal.a3.b
        public int a(@qd.l androidx.compose.ui.unit.t tVar, long j10, int i10) {
            int iA = this.f23372b.a(0, tVar.r());
            return tVar.B() + iA + (-this.f23371a.a(0, i10)) + this.f23373c;
        }

        @qd.l
        public final b e(@qd.l e.c cVar, @qd.l e.c cVar2, int i10) {
            return new b(cVar, cVar2, i10);
        }

        public boolean equals(@qd.m Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return Intrinsics.g(this.f23371a, bVar.f23371a) && Intrinsics.g(this.f23372b, bVar.f23372b) && this.f23373c == bVar.f23373c;
        }

        public int hashCode() {
            return Integer.hashCode(this.f23373c) + ((this.f23372b.hashCode() + (this.f23371a.hashCode() * 31)) * 31);
        }

        @qd.l
        public String toString() {
            StringBuilder sb2 = new StringBuilder("Vertical(menuAlignment=");
            sb2.append(this.f23371a);
            sb2.append(", anchorAlignment=");
            sb2.append(this.f23372b);
            sb2.append(", offset=");
            return androidx.collection.j0.a(sb2, this.f23373c, ')');
        }
    }

    private p() {
    }
}