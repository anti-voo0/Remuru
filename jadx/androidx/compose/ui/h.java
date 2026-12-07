package androidx.compose.ui;

import androidx.compose.runtime.z2;
import androidx.compose.ui.e;
import androidx.compose.ui.i;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Alignment.kt */
/* JADX INFO: loaded from: classes2.dex */
@z2
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\rB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J'\u0010\r\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0010J$\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aHÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u001f\u001a\u0004\b \u0010\u0010R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u001f\u001a\u0004\b!\u0010\u0010¨\u0006\""}, d2 = {"Landroidx/compose/ui/h;", "Landroidx/compose/ui/e;", "", "horizontalBias", "verticalBias", "<init>", "(FF)V", "Landroidx/compose/ui/unit/v;", "size", "space", "Landroidx/compose/ui/unit/x;", "layoutDirection", "Landroidx/compose/ui/unit/r;", "a", "(JJLandroidx/compose/ui/unit/x;)J", "b", "()F", "c", "d", "(FF)Landroidx/compose/ui/h;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "F", "f", "g", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAlignment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Alignment.kt\nandroidx/compose/ui/BiasAbsoluteAlignment\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 5 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 6 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n*L\n1#1,284:1\n54#2:285\n59#2:287\n54#2:291\n59#2:293\n85#3:286\n90#3:288\n80#3:290\n85#3:292\n90#3:294\n80#3:297\n30#4:289\n27#5:295\n32#6:296\n*S KotlinDebug\n*F\n+ 1 Alignment.kt\nandroidx/compose/ui/BiasAbsoluteAlignment\n*L\n244#1:285\n244#1:287\n245#1:291\n246#1:293\n244#1:286\n244#1:288\n244#1:290\n245#1:292\n246#1:294\n250#1:297\n244#1:289\n250#1:295\n250#1:296\n*E\n"})
public final class h implements e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f33496d = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f33497b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f33498c;

    /* JADX INFO: compiled from: Alignment.kt */
    @z2
    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0096\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u000e\u001a\u0004\u0018\u00010\u001bHÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u001f\u001a\u0004\b \u0010\u0013¨\u0006!"}, d2 = {"Landroidx/compose/ui/h$a;", "Landroidx/compose/ui/e$b;", "", "bias", "<init>", "(F)V", "", "size", "space", "Landroidx/compose/ui/unit/x;", "layoutDirection", "a", "(IILandroidx/compose/ui/unit/x;)I", "Landroidx/compose/ui/e$c;", "other", "Landroidx/compose/ui/e;", "b", "(Landroidx/compose/ui/e$c;)Landroidx/compose/ui/e;", "c", "()F", "d", "(F)Landroidx/compose/ui/h$a;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "", "equals", "(Ljava/lang/Object;)Z", "F", "f", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nAlignment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Alignment.kt\nandroidx/compose/ui/BiasAbsoluteAlignment$Horizontal\n+ 2 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,284:1\n27#2:285\n*S KotlinDebug\n*F\n+ 1 Alignment.kt\nandroidx/compose/ui/BiasAbsoluteAlignment$Horizontal\n*L\n273#1:285\n*E\n"})
    public static final class a implements e.b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final int f33499b = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final float f33500a;

        public a(float f10) {
            this.f33500a = f10;
        }

        public static a e(a aVar, float f10, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                f10 = aVar.f33500a;
            }
            aVar.getClass();
            return new a(f10);
        }

        @Override // androidx.compose.ui.e.b
        public int a(int i10, int i11, @qd.l androidx.compose.ui.unit.x xVar) {
            return Math.round((1 + this.f33500a) * ((i11 - i10) / 2.0f));
        }

        @Override // androidx.compose.ui.e.b
        @qd.l
        public e b(@qd.l e.c cVar) {
            return cVar instanceof i.b ? new h(this.f33500a, ((i.b) cVar).f()) : new j(this, cVar);
        }

        public final float c() {
            return this.f33500a;
        }

        @qd.l
        public final a d(float f10) {
            return new a(f10);
        }

        public boolean equals(@qd.m Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && Float.compare(this.f33500a, ((a) obj).f33500a) == 0;
        }

        public final float f() {
            return this.f33500a;
        }

        public int hashCode() {
            return Float.hashCode(this.f33500a);
        }

        @qd.l
        public String toString() {
            return androidx.compose.animation.e.a(new StringBuilder("Horizontal(bias="), this.f33500a, ')');
        }
    }

    public h(float f10, float f11) {
        this.f33497b = f10;
        this.f33498c = f11;
    }

    public static h e(h hVar, float f10, float f11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = hVar.f33497b;
        }
        if ((i10 & 2) != 0) {
            f11 = hVar.f33498c;
        }
        hVar.getClass();
        return new h(f10, f11);
    }

    @Override // androidx.compose.ui.e
    public long a(long j10, long j11, @qd.l androidx.compose.ui.unit.x xVar) {
        long j12 = (((long) (((int) (j11 >> 32)) - ((int) (j10 >> 32)))) << 32) | (((long) (((int) (j11 & 4294967295L)) - ((int) (j10 & 4294967295L)))) & 4294967295L);
        float f10 = 1;
        float f11 = (this.f33497b + f10) * (((int) (j12 >> 32)) / 2.0f);
        return (((long) Math.round((f10 + this.f33498c) * (((int) (j12 & 4294967295L)) / 2.0f))) & 4294967295L) | (((long) Math.round(f11)) << 32);
    }

    public final float b() {
        return this.f33497b;
    }

    public final float c() {
        return this.f33498c;
    }

    @qd.l
    public final h d(float f10, float f11) {
        return new h(f10, f11);
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return Float.compare(this.f33497b, hVar.f33497b) == 0 && Float.compare(this.f33498c, hVar.f33498c) == 0;
    }

    public final float f() {
        return this.f33497b;
    }

    public final float g() {
        return this.f33498c;
    }

    public int hashCode() {
        return Float.hashCode(this.f33498c) + (Float.hashCode(this.f33497b) * 31);
    }

    @qd.l
    public String toString() {
        StringBuilder sb2 = new StringBuilder("BiasAbsoluteAlignment(horizontalBias=");
        sb2.append(this.f33497b);
        sb2.append(", verticalBias=");
        return androidx.compose.animation.e.a(sb2, this.f33498c, ')');
    }
}