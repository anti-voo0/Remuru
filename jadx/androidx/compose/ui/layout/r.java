package androidx.compose.ui.layout;

import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ContentScale.kt */
/* JADX INFO: loaded from: classes2.dex */
@androidx.compose.runtime.z2
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\u001b\u001a\u0004\b\u001c\u0010\r¨\u0006\u001d"}, d2 = {"Landroidx/compose/ui/layout/r;", "Landroidx/compose/ui/layout/n;", "", "value", "<init>", "(F)V", "Lo0/n;", "srcSize", "dstSize", "Landroidx/compose/ui/layout/h3;", "a", "(JJ)J", "b", "()F", "c", "(F)Landroidx/compose/ui/layout/r;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "F", "e", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nContentScale.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ContentScale.kt\nandroidx/compose/ui/layout/FixedScale\n+ 2 ScaleFactor.kt\nandroidx/compose/ui/layout/ScaleFactorKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,163:1\n31#2:164\n53#3,3:165\n*S KotlinDebug\n*F\n+ 1 ContentScale.kt\nandroidx/compose/ui/layout/FixedScale\n*L\n143#1:164\n143#1:165,3\n*E\n"})
public final class r implements n {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f34272c = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f34273b;

    public r(float f10) {
        this.f34273b = f10;
    }

    public static r d(r rVar, float f10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = rVar.f34273b;
        }
        rVar.getClass();
        return new r(f10);
    }

    @Override // androidx.compose.ui.layout.n
    public long a(long j10, long j11) {
        float f10 = this.f34273b;
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f10)) << 32) | (4294967295L & ((long) Float.floatToRawIntBits(f10)));
        h3.e(jFloatToRawIntBits);
        return jFloatToRawIntBits;
    }

    public final float b() {
        return this.f34273b;
    }

    @qd.l
    public final r c(float f10) {
        return new r(f10);
    }

    public final float e() {
        return this.f34273b;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof r) && Float.compare(this.f34273b, ((r) obj).f34273b) == 0;
    }

    public int hashCode() {
        return Float.hashCode(this.f34273b);
    }

    @qd.l
    public String toString() {
        return androidx.compose.animation.e.a(new StringBuilder("FixedScale(value="), this.f34273b, ')');
    }
}