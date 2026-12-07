package androidx.compose.ui;

import androidx.compose.runtime.z2;
import androidx.compose.ui.e;
import androidx.compose.ui.h;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Alignment.kt */
/* JADX INFO: loaded from: classes2.dex */
@z2
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001:\u0002\r\u000fB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J'\u0010\r\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0010J$\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aHÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u001f\u001a\u0004\b \u0010\u0010R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u001f\u001a\u0004\b!\u0010\u0010¨\u0006\""}, d2 = {"Landroidx/compose/ui/i;", "Landroidx/compose/ui/e;", "", "horizontalBias", "verticalBias", "<init>", "(FF)V", "Landroidx/compose/ui/unit/v;", "size", "space", "Landroidx/compose/ui/unit/x;", "layoutDirection", "Landroidx/compose/ui/unit/r;", "a", "(JJLandroidx/compose/ui/unit/x;)J", "b", "()F", "c", "d", "(FF)Landroidx/compose/ui/i;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "F", "f", "g", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAlignment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Alignment.kt\nandroidx/compose/ui/BiasAlignment\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 5 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n*L\n1#1,284:1\n54#2:285\n59#2:287\n85#3:286\n90#3:288\n80#3:291\n27#4:289\n32#5:290\n*S KotlinDebug\n*F\n+ 1 Alignment.kt\nandroidx/compose/ui/BiasAlignment\n*L\n152#1:285\n153#1:287\n152#1:286\n153#1:288\n163#1:291\n163#1:289\n163#1:290\n*E\n"})
public final class i implements e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f33502d = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f33503b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f33504c;

    /* JADX INFO: compiled from: Alignment.kt */
    @z2
    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0096\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u000e\u001a\u0004\u0018\u00010\u001bHÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u001f\u001a\u0004\b \u0010\u0013¨\u0006!"}, d2 = {"Landroidx/compose/ui/i$a;", "Landroidx/compose/ui/e$b;", "", "bias", "<init>", "(F)V", "", "size", "space", "Landroidx/compose/ui/unit/x;", "layoutDirection", "a", "(IILandroidx/compose/ui/unit/x;)I", "Landroidx/compose/ui/e$c;", "other", "Landroidx/compose/ui/e;", "b", "(Landroidx/compose/ui/e$c;)Landroidx/compose/ui/e;", "c", "()F", "d", "(F)Landroidx/compose/ui/i$a;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "", "equals", "(Ljava/lang/Object;)Z", "F", "f", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nAlignment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Alignment.kt\nandroidx/compose/ui/BiasAlignment$Horizontal\n+ 2 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,284:1\n27#2:285\n*S KotlinDebug\n*F\n+ 1 Alignment.kt\nandroidx/compose/ui/BiasAlignment$Horizontal\n*L\n184#1:285\n*E\n"})
    public static final class a implements e.b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final int f33505b = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final float f33506a;

        public a(float f10) {
            this.f33506a = f10;
        }

        public static a e(a aVar, float f10, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                f10 = aVar.f33506a;
            }
            aVar.getClass();
            return new a(f10);
        }

        @Override // androidx.compose.ui.e.b
        public int a(int i10, int i11, @qd.l androidx.compose.ui.unit.x xVar) {
            return Math.round((1 + (xVar == androidx.compose.ui.unit.x.Ltr ? this.f33506a : (-1) * this.f33506a)) * ((i11 - i10) / 2.0f));
        }

        @Override // androidx.compose.ui.e.b
        @qd.l
        public e b(@qd.l e.c cVar) {
            return cVar instanceof b ? new i(this.f33506a, ((b) cVar).f()) : new j(this, cVar);
        }

        public final float c() {
            return this.f33506a;
        }

        @qd.l
        public final a d(float f10) {
            return new a(f10);
        }

        public boolean equals(@qd.m Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && Float.compare(this.f33506a, ((a) obj).f33506a) == 0;
        }

        public final float f() {
            return this.f33506a;
        }

        public int hashCode() {
            return Float.hashCode(this.f33506a);
        }

        @qd.l
        public String toString() {
            return androidx.compose.animation.e.a(new StringBuilder("Horizontal(bias="), this.f33506a, ')');
        }
    }

    /* JADX INFO: compiled from: Alignment.kt */
    @z2
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\t\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\f\u001a\u0004\u0018\u00010\u0019HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u001d\u001a\u0004\b\u001e\u0010\u0011¨\u0006\u001f"}, d2 = {"Landroidx/compose/ui/i$b;", "Landroidx/compose/ui/e$c;", "", "bias", "<init>", "(F)V", "", "size", "space", "a", "(II)I", "Landroidx/compose/ui/e$b;", "other", "Landroidx/compose/ui/e;", "b", "(Landroidx/compose/ui/e$b;)Landroidx/compose/ui/e;", "c", "()F", "d", "(F)Landroidx/compose/ui/i$b;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "", "equals", "(Ljava/lang/Object;)Z", "F", "f", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nAlignment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Alignment.kt\nandroidx/compose/ui/BiasAlignment$Vertical\n+ 2 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,284:1\n27#2:285\n*S KotlinDebug\n*F\n+ 1 Alignment.kt\nandroidx/compose/ui/BiasAlignment$Vertical\n*L\n211#1:285\n*E\n"})
    public static final class b implements e.c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final int f33507b = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final float f33508a;

        public b(float f10) {
            this.f33508a = f10;
        }

        public static b e(b bVar, float f10, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                f10 = bVar.f33508a;
            }
            bVar.getClass();
            return new b(f10);
        }

        @Override // androidx.compose.ui.e.c
        public int a(int i10, int i11) {
            return Math.round((1 + this.f33508a) * ((i11 - i10) / 2.0f));
        }

        @Override // androidx.compose.ui.e.c
        @qd.l
        public e b(@qd.l e.b bVar) {
            return bVar instanceof a ? new i(((a) bVar).f(), this.f33508a) : bVar instanceof h.a ? new h(((h.a) bVar).f(), this.f33508a) : new j(bVar, this);
        }

        public final float c() {
            return this.f33508a;
        }

        @qd.l
        public final b d(float f10) {
            return new b(f10);
        }

        public boolean equals(@qd.m Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof b) && Float.compare(this.f33508a, ((b) obj).f33508a) == 0;
        }

        public final float f() {
            return this.f33508a;
        }

        public int hashCode() {
            return Float.hashCode(this.f33508a);
        }

        @qd.l
        public String toString() {
            return androidx.compose.animation.e.a(new StringBuilder("Vertical(bias="), this.f33508a, ')');
        }
    }

    public i(float f10, float f11) {
        this.f33503b = f10;
        this.f33504c = f11;
    }

    public static i e(i iVar, float f10, float f11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = iVar.f33503b;
        }
        if ((i10 & 2) != 0) {
            f11 = iVar.f33504c;
        }
        iVar.getClass();
        return new i(f10, f11);
    }

    @Override // androidx.compose.ui.e
    public long a(long j10, long j11, @qd.l androidx.compose.ui.unit.x xVar) {
        float f10 = (((int) (j11 >> 32)) - ((int) (j10 >> 32))) / 2.0f;
        float f11 = (((int) (j11 & 4294967295L)) - ((int) (j10 & 4294967295L))) / 2.0f;
        float f12 = 1;
        float f13 = ((xVar == androidx.compose.ui.unit.x.Ltr ? this.f33503b : (-1) * this.f33503b) + f12) * f10;
        return (((long) Math.round((f12 + this.f33504c) * f11)) & 4294967295L) | (((long) Math.round(f13)) << 32);
    }

    public final float b() {
        return this.f33503b;
    }

    public final float c() {
        return this.f33504c;
    }

    @qd.l
    public final i d(float f10, float f11) {
        return new i(f10, f11);
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return Float.compare(this.f33503b, iVar.f33503b) == 0 && Float.compare(this.f33504c, iVar.f33504c) == 0;
    }

    public final float f() {
        return this.f33503b;
    }

    public final float g() {
        return this.f33504c;
    }

    public int hashCode() {
        return Float.hashCode(this.f33504c) + (Float.hashCode(this.f33503b) * 31);
    }

    @qd.l
    public String toString() {
        StringBuilder sb2 = new StringBuilder("BiasAlignment(horizontalBias=");
        sb2.append(this.f33503b);
        sb2.append(", verticalBias=");
        return androidx.compose.animation.e.a(sb2, this.f33504c, ')');
    }
}