package androidx.compose.foundation.text.input.internal.selection;

import androidx.compose.foundation.text.input.internal.p7;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: TextPreparedSelection.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0081@\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tB\u000f\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002H\u0086\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0006H\u0086\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0011\u0010\u0003\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u000fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u00068F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u0011\u0088\u0001\u000b\u0092\u0001\u00020\n¨\u0006\u001f"}, d2 = {"Landroidx/compose/foundation/text/input/internal/selection/c;", "", "", "cursor", "d", "(I)J", "Landroidx/compose/foundation/text/input/internal/p7;", "wedgeAffinity", "e", "(ILandroidx/compose/foundation/text/input/internal/p7;)J", "", "value", "f", "(J)J", "b", "(J)I", "c", "(J)Landroidx/compose/foundation/text/input/internal/p7;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "i", "j", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@JvmInline
@SourceDebugExtension({"SMAP\nTextPreparedSelection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextPreparedSelection.kt\nandroidx/compose/foundation/text/input/internal/selection/CursorAndWedgeAffinity\n+ 2 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,587:1\n80#2:588\n80#2:589\n85#2:590\n90#2:591\n*S KotlinDebug\n*F\n+ 1 TextPreparedSelection.kt\nandroidx/compose/foundation/text/input/internal/selection/CursorAndWedgeAffinity\n*L\n554#1:588\n560#1:589\n571#1:590\n575#1:591\n*E\n"})
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f14318a;

    /* JADX INFO: compiled from: TextPreparedSelection.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f14319a;

        static {
            int[] iArr = new int[p7.values().length];
            try {
                iArr[p7.Start.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[p7.End.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f14319a = iArr;
        }
    }

    private /* synthetic */ c(long j10) {
        this.f14318a = j10;
    }

    public static final /* synthetic */ c a(long j10) {
        return new c(j10);
    }

    public static final int b(long j10) {
        return (int) (j10 >> 32);
    }

    @qd.m
    public static final p7 c(long j10) {
        return j(j10);
    }

    public static long d(int i10) {
        return (((long) i10) << 32) | (((long) (-1)) & 4294967295L);
    }

    public static long e(int i10, @qd.m p7 p7Var) {
        int i11 = -1;
        int i12 = p7Var == null ? -1 : a.f14319a[p7Var.ordinal()];
        if (i12 != -1) {
            i11 = 1;
            if (i12 == 1) {
                i11 = 0;
            } else if (i12 != 2) {
                throw new NoWhenBranchMatchedException();
            }
        }
        return (((long) i10) << 32) | (((long) i11) & 4294967295L);
    }

    public static long f(long j10) {
        return j10;
    }

    public static boolean g(long j10, Object obj) {
        return (obj instanceof c) && j10 == ((c) obj).f14318a;
    }

    public static final boolean h(long j10, long j11) {
        return j10 == j11;
    }

    public static final int i(long j10) {
        return (int) (j10 >> 32);
    }

    @qd.m
    public static final p7 j(long j10) {
        int i10 = (int) (j10 & 4294967295L);
        if (i10 < 0) {
            return null;
        }
        return i10 == 0 ? p7.Start : p7.End;
    }

    public static int k(long j10) {
        return Long.hashCode(j10);
    }

    public static String l(long j10) {
        return "CursorAndWedgeAffinity(value=" + j10 + ')';
    }

    public boolean equals(Object obj) {
        return g(this.f14318a, obj);
    }

    public int hashCode() {
        return Long.hashCode(this.f14318a);
    }

    public final /* synthetic */ long m() {
        return this.f14318a;
    }

    public String toString() {
        return l(this.f14318a);
    }
}