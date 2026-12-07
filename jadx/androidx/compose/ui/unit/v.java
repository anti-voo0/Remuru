package androidx.compose.ui.unit;

import androidx.compose.runtime.a9;
import androidx.compose.runtime.z2;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: IntSize.kt */
/* JADX INFO: loaded from: classes2.dex */
@z2
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087@\u0018\u0000 !2\u00020\u0001:\u0001\u0016B\u0011\b\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006H\u0087\n¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0006H\u0087\n¢\u0006\u0004\b\t\u0010\bJ\u0018\u0010\u000b\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u0006H\u0087\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\r\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u0006H\u0087\u0002¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0017¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001b\u0010\u001d\u001a\u00020\u00068Æ\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001a\u0010\bR\u001b\u0010 \u001a\u00020\u00068Æ\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b\u001f\u0010\u001c\u001a\u0004\b\u001e\u0010\b\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\""}, d2 = {"Landroidx/compose/ui/unit/v;", "", "", "packedValue", "e", "(J)J", "", "c", "(J)I", "d", "other", "o", "(JI)J", "f", "", "p", "(J)Ljava/lang/String;", "hashCode", "()I", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "k", "()J", "m", "l", "()V", "width", "j", "i", "height", "b", "ui-unit"}, k = 1, mv = {2, 1, 0}, xi = 48)
@JvmInline
@SourceDebugExtension({"SMAP\nIntSize.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 2 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,122:1\n54#1:125\n59#1:127\n54#1:143\n59#1:145\n85#2:123\n90#2:124\n85#2:126\n90#2:128\n85#2,6:129\n80#2:135\n85#2,6:136\n80#2:142\n85#2:144\n90#2:146\n*S KotlinDebug\n*F\n+ 1 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n*L\n61#1:125\n63#1:127\n75#1:143\n75#1:145\n54#1:123\n59#1:124\n61#1:126\n63#1:128\n68#1:129,6\n68#1:135\n73#1:136,6\n73#1:142\n75#1:144\n75#1:146\n*E\n"})
public final class v {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    public static final a f37266b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final long f37267c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f37268a;

    /* JADX INFO: compiled from: IntSize.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/compose/ui/unit/v$a;", "", "<init>", "()V", "Landroidx/compose/ui/unit/v;", "Zero", "J", "a", "()J", "ui-unit"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public final long a() {
            return v.f37267c;
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    @PublishedApi
    private /* synthetic */ v(long j10) {
        this.f37268a = j10;
    }

    public static final /* synthetic */ v b(long j10) {
        return new v(j10);
    }

    @a9
    public static final int c(long j10) {
        return (int) (j10 >> 32);
    }

    @a9
    public static final int d(long j10) {
        return (int) (j10 & 4294967295L);
    }

    @PublishedApi
    public static long e(long j10) {
        return j10;
    }

    @a9
    public static final long f(long j10, int i10) {
        return (((long) (((int) (j10 >> 32)) / i10)) << 32) | (((long) (((int) (j10 & 4294967295L)) / i10)) & 4294967295L);
    }

    public static boolean g(long j10, Object obj) {
        return (obj instanceof v) && j10 == ((v) obj).f37268a;
    }

    public static final boolean h(long j10, long j11) {
        return j10 == j11;
    }

    @a9
    public static /* synthetic */ void i() {
    }

    public static final int j(long j10) {
        return (int) (j10 & 4294967295L);
    }

    @a9
    public static /* synthetic */ void l() {
    }

    public static final int m(long j10) {
        return (int) (j10 >> 32);
    }

    public static int n(long j10) {
        return Long.hashCode(j10);
    }

    @a9
    public static final long o(long j10, int i10) {
        return (((long) (((int) (j10 >> 32)) * i10)) << 32) | (((long) (((int) (j10 & 4294967295L)) * i10)) & 4294967295L);
    }

    @a9
    @qd.l
    public static String p(long j10) {
        return ((int) (j10 >> 32)) + " x " + ((int) (j10 & 4294967295L));
    }

    public boolean equals(Object obj) {
        return g(this.f37268a, obj);
    }

    public int hashCode() {
        return Long.hashCode(this.f37268a);
    }

    public final long k() {
        return this.f37268a;
    }

    public final /* synthetic */ long q() {
        return this.f37268a;
    }

    @a9
    @qd.l
    public String toString() {
        return p(this.f37268a);
    }
}