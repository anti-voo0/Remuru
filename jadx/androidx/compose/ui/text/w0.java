package androidx.compose.ui.text;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Placeholder.kt */
/* JADX INFO: loaded from: classes2.dex */
@androidx.compose.runtime.z2
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ+\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0015\u001a\u0004\b\u0019\u0010\u0017R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u0011¨\u0006\u001c"}, d2 = {"Landroidx/compose/ui/text/w0;", "", "Landroidx/compose/ui/unit/a0;", "width", "height", "Landroidx/compose/ui/text/x0;", "placeholderVerticalAlign", "<init>", "(JJILkotlin/jvm/internal/DefaultConstructorMarker;)V", "a", "(JJI)Landroidx/compose/ui/text/w0;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "J", "e", "()J", "b", "c", "I", "d", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPlaceholder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Placeholder.kt\nandroidx/compose/ui/text/Placeholder\n+ 2 TextUnit.kt\nandroidx/compose/ui/unit/TextUnitKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/text/internal/InlineClassHelperKt\n*L\n1#1,139:1\n252#2:140\n252#2:145\n118#3,4:141\n118#3,4:146\n*S KotlinDebug\n*F\n+ 1 Placeholder.kt\nandroidx/compose/ui/text/Placeholder\n*L\n44#1:140\n45#1:145\n44#1:141,4\n45#1:146,4\n*E\n"})
public final class w0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f37138d = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f37139a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f37140b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f37141c;

    public /* synthetic */ w0(long j10, long j11, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, j11, i10);
    }

    public static w0 b(w0 w0Var, long j10, long j11, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            j10 = w0Var.f37139a;
        }
        long j12 = j10;
        if ((i11 & 2) != 0) {
            j11 = w0Var.f37140b;
        }
        long j13 = j11;
        if ((i11 & 4) != 0) {
            i10 = w0Var.f37141c;
        }
        w0Var.getClass();
        return new w0(j12, j13, i10);
    }

    @qd.l
    public final w0 a(long j10, long j11, int i10) {
        return new w0(j10, j11, i10);
    }

    public final long c() {
        return this.f37140b;
    }

    public final int d() {
        return this.f37141c;
    }

    public final long e() {
        return this.f37139a;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w0)) {
            return false;
        }
        w0 w0Var = (w0) obj;
        return androidx.compose.ui.unit.a0.j(this.f37139a, w0Var.f37139a) && androidx.compose.ui.unit.a0.j(this.f37140b, w0Var.f37140b) && this.f37141c == w0Var.f37141c;
    }

    public int hashCode() {
        return Integer.hashCode(this.f37141c) + androidx.compose.foundation.h4.a(this.f37140b, androidx.compose.ui.unit.a0.o(this.f37139a) * 31, 31);
    }

    @qd.l
    public String toString() {
        return "Placeholder(width=" + ((Object) androidx.compose.ui.unit.a0.u(this.f37139a)) + ", height=" + ((Object) androidx.compose.ui.unit.a0.u(this.f37140b)) + ", placeholderVerticalAlign=" + ((Object) x0.m(this.f37141c)) + ')';
    }

    private w0(long j10, long j11, int i10) {
        this.f37139a = j10;
        this.f37140b = j11;
        this.f37141c = i10;
        if (androidx.compose.ui.unit.a0.l(j10) == 0) {
            z0.a.e("width cannot be TextUnit.Unspecified");
        }
        if ((j11 & 1095216660480L) == 0) {
            z0.a.e("height cannot be TextUnit.Unspecified");
        }
    }
}