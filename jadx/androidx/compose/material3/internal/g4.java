package androidx.compose.material3.internal;

import androidx.compose.material3.internal.a3;
import androidx.compose.ui.e;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: MenuPosition.kt */
/* JADX INFO: loaded from: classes.dex */
@androidx.compose.runtime.z2
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\bÁ\u0002\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006"}, d2 = {"Landroidx/compose/material3/internal/g4;", "", "<init>", "()V", "a", "b", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class g4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final g4 f23268a = new g4();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f23269b = 0;

    /* JADX INFO: compiled from: MenuPosition.kt */
    @androidx.compose.runtime.z2
    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÂ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÂ\u0003¢\u0006\u0004\b\n\u0010\u000bJ/\u0010\u0013\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J$\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u000bJ\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bHÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010 R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010!¨\u0006\""}, d2 = {"Landroidx/compose/material3/internal/g4$a;", "Landroidx/compose/material3/internal/a3$a;", "Landroidx/compose/ui/e$b;", "alignment", "", "margin", "<init>", "(Landroidx/compose/ui/e$b;I)V", "b", "()Landroidx/compose/ui/e$b;", "c", "()I", "Landroidx/compose/ui/unit/t;", "anchorBounds", "Landroidx/compose/ui/unit/v;", "windowSize", "menuWidth", "Landroidx/compose/ui/unit/x;", "layoutDirection", "a", "(Landroidx/compose/ui/unit/t;JILandroidx/compose/ui/unit/x;)I", "d", "(Landroidx/compose/ui/e$b;I)Landroidx/compose/material3/internal/g4$a;", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Landroidx/compose/ui/e$b;", "I", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nMenuPosition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MenuPosition.kt\nandroidx/compose/material3/internal/WindowAlignmentMarginPosition$Horizontal\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,394:1\n54#2:395\n54#2:397\n54#2:399\n54#2:401\n85#3:396\n85#3:398\n85#3:400\n85#3:402\n*S KotlinDebug\n*F\n+ 1 MenuPosition.kt\nandroidx/compose/material3/internal/WindowAlignmentMarginPosition$Horizontal\n*L\n246#1:395\n249#1:397\n256#1:399\n259#1:401\n246#1:396\n249#1:398\n256#1:400\n259#1:402\n*E\n"})
    public static final class a implements a3.a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final int f23270c = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final e.b f23271a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f23272b;

        public a(@qd.l e.b bVar, int i10) {
            this.f23271a = bVar;
            this.f23272b = i10;
        }

        private final e.b b() {
            return this.f23271a;
        }

        private final int c() {
            return this.f23272b;
        }

        public static a e(a aVar, e.b bVar, int i10, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                bVar = aVar.f23271a;
            }
            if ((i11 & 2) != 0) {
                i10 = aVar.f23272b;
            }
            aVar.getClass();
            return new a(bVar, i10);
        }

        @Override // androidx.compose.material3.internal.a3.a
        public int a(@qd.l androidx.compose.ui.unit.t tVar, long j10, int i10, @qd.l androidx.compose.ui.unit.x xVar) {
            int i11 = (int) (j10 >> 32);
            if (i10 >= i11 - (this.f23272b * 2)) {
                return androidx.compose.ui.e.f31990a.m().a(i10, i11, xVar);
            }
            int iA = this.f23271a.a(i10, i11, xVar);
            int i12 = this.f23272b;
            return RangesKt.I(iA, i12, (i11 - i12) - i10);
        }

        @qd.l
        public final a d(@qd.l e.b bVar, int i10) {
            return new a(bVar, i10);
        }

        public boolean equals(@qd.m Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.g(this.f23271a, aVar.f23271a) && this.f23272b == aVar.f23272b;
        }

        public int hashCode() {
            return Integer.hashCode(this.f23272b) + (this.f23271a.hashCode() * 31);
        }

        @qd.l
        public String toString() {
            StringBuilder sb2 = new StringBuilder("Horizontal(alignment=");
            sb2.append(this.f23271a);
            sb2.append(", margin=");
            return androidx.collection.j0.a(sb2, this.f23272b, ')');
        }
    }

    /* JADX INFO: compiled from: MenuPosition.kt */
    @androidx.compose.runtime.z2
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÂ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÂ\u0003¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\u0011\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J$\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u000bJ\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u001eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u001f¨\u0006 "}, d2 = {"Landroidx/compose/material3/internal/g4$b;", "Landroidx/compose/material3/internal/a3$b;", "Landroidx/compose/ui/e$c;", "alignment", "", "margin", "<init>", "(Landroidx/compose/ui/e$c;I)V", "b", "()Landroidx/compose/ui/e$c;", "c", "()I", "Landroidx/compose/ui/unit/t;", "anchorBounds", "Landroidx/compose/ui/unit/v;", "windowSize", "menuHeight", "a", "(Landroidx/compose/ui/unit/t;JI)I", "d", "(Landroidx/compose/ui/e$c;I)Landroidx/compose/material3/internal/g4$b;", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Landroidx/compose/ui/e$c;", "I", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nMenuPosition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MenuPosition.kt\nandroidx/compose/material3/internal/WindowAlignmentMarginPosition$Vertical\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,394:1\n59#2:395\n59#2:397\n59#2:399\n59#2:401\n90#3:396\n90#3:398\n90#3:400\n90#3:402\n*S KotlinDebug\n*F\n+ 1 MenuPosition.kt\nandroidx/compose/material3/internal/WindowAlignmentMarginPosition$Vertical\n*L\n275#1:395\n278#1:397\n281#1:399\n282#1:401\n275#1:396\n278#1:398\n281#1:400\n282#1:402\n*E\n"})
    public static final class b implements a3.b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final int f23273c = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final e.c f23274a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f23275b;

        public b(@qd.l e.c cVar, int i10) {
            this.f23274a = cVar;
            this.f23275b = i10;
        }

        private final e.c b() {
            return this.f23274a;
        }

        private final int c() {
            return this.f23275b;
        }

        public static b e(b bVar, e.c cVar, int i10, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                cVar = bVar.f23274a;
            }
            if ((i11 & 2) != 0) {
                i10 = bVar.f23275b;
            }
            bVar.getClass();
            return new b(cVar, i10);
        }

        @Override // androidx.compose.material3.internal.a3.b
        public int a(@qd.l androidx.compose.ui.unit.t tVar, long j10, int i10) {
            int i11 = (int) (j10 & 4294967295L);
            if (i10 >= i11 - (this.f23275b * 2)) {
                return androidx.compose.ui.e.f31990a.q().a(i10, i11);
            }
            int iA = this.f23274a.a(i10, i11);
            int i12 = this.f23275b;
            return RangesKt.I(iA, i12, (i11 - i12) - i10);
        }

        @qd.l
        public final b d(@qd.l e.c cVar, int i10) {
            return new b(cVar, i10);
        }

        public boolean equals(@qd.m Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return Intrinsics.g(this.f23274a, bVar.f23274a) && this.f23275b == bVar.f23275b;
        }

        public int hashCode() {
            return Integer.hashCode(this.f23275b) + (this.f23274a.hashCode() * 31);
        }

        @qd.l
        public String toString() {
            StringBuilder sb2 = new StringBuilder("Vertical(alignment=");
            sb2.append(this.f23274a);
            sb2.append(", margin=");
            return androidx.collection.j0.a(sb2, this.f23275b, ')');
        }
    }

    private g4() {
    }
}