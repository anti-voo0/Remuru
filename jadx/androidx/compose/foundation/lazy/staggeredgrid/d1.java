package androidx.compose.foundation.lazy.staggeredgrid;

import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: LazyStaggeredGridMeasure.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0081@\u0018\u00002\u00020\u0001B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006B\u0011\b\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0012\u0010\u001a\u001a\u00020\u00028Æ\u0002¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u0012\u0010\u001c\u001a\u00020\u00028Æ\u0002¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0019R\u0012\u0010\u001e\u001a\u00020\u00028Æ\u0002¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u0019\u0088\u0001\b\u0092\u0001\u00020\u0007¨\u0006\u001f"}, d2 = {"Landroidx/compose/foundation/lazy/staggeredgrid/d1;", "", "", "lane", "span", "b", "(II)J", "", "packedValue", "c", "(J)J", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "g", "()J", "i", "(J)I", "start", "f", "end", "h", "size", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@JvmInline
@SourceDebugExtension({"SMAP\nLazyStaggeredGridMeasure.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyStaggeredGridMeasure.kt\nandroidx/compose/foundation/lazy/staggeredgrid/SpanRange\n+ 2 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,1485:1\n1132#1:1489\n1129#1:1491\n80#2:1486\n85#2:1487\n90#2:1488\n90#2:1490\n85#2:1492\n*S KotlinDebug\n*F\n+ 1 LazyStaggeredGridMeasure.kt\nandroidx/compose/foundation/lazy/staggeredgrid/SpanRange\n*L\n1135#1:1489\n1135#1:1491\n1126#1:1486\n1129#1:1487\n1132#1:1488\n1135#1:1490\n1135#1:1492\n*E\n"})
public final class d1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f11940a;

    private /* synthetic */ d1(long j10) {
        this.f11940a = j10;
    }

    public static final /* synthetic */ d1 a(long j10) {
        return new d1(j10);
    }

    public static long b(int i10, int i11) {
        return (((long) (i11 + i10)) & 4294967295L) | (((long) i10) << 32);
    }

    private static long c(long j10) {
        return j10;
    }

    public static boolean d(long j10, Object obj) {
        return (obj instanceof d1) && j10 == ((d1) obj).f11940a;
    }

    public static final boolean e(long j10, long j11) {
        return j10 == j11;
    }

    public static final int f(long j10) {
        return (int) (j10 & 4294967295L);
    }

    public static final int h(long j10) {
        return ((int) (4294967295L & j10)) - ((int) (j10 >> 32));
    }

    public static final int i(long j10) {
        return (int) (j10 >> 32);
    }

    public static int j(long j10) {
        return Long.hashCode(j10);
    }

    public static String k(long j10) {
        return "SpanRange(packedValue=" + j10 + ')';
    }

    public boolean equals(Object obj) {
        return d(this.f11940a, obj);
    }

    public final long g() {
        return this.f11940a;
    }

    public int hashCode() {
        return Long.hashCode(this.f11940a);
    }

    public final /* synthetic */ long l() {
        return this.f11940a;
    }

    public String toString() {
        return k(this.f11940a);
    }
}