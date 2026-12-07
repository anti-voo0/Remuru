package androidx.compose.material3;

import kotlin.Metadata;
import kotlin.ULong;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Button.kt */
/* JADX INFO: loaded from: classes.dex */
@androidx.compose.runtime.z2
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ5\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0001¢\u0006\u0004\b\u000f\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u000b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0016\u001a\u0004\b\u0019\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0016\u001a\u0004\b\u001a\u0010\u0018R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0016\u001a\u0004\b\u001c\u0010\u0018¨\u0006\u001d"}, d2 = {"Landroidx/compose/material3/s3;", "", "Landroidx/compose/ui/graphics/h2;", "containerColor", "contentColor", "disabledContainerColor", "disabledContentColor", "<init>", "(JJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "c", "(JJJJ)Landroidx/compose/material3/s3;", "", "enabled", "a", "(Z)J", "b", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "J", "e", "()J", "f", "g", "d", "h", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nButton.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Button.kt\nandroidx/compose/material3/ButtonColors\n+ 2 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n*L\n1#1,1117:1\n646#2:1118\n635#2:1119\n646#2:1120\n635#2:1121\n646#2:1122\n635#2:1123\n646#2:1124\n635#2:1125\n*S KotlinDebug\n*F\n+ 1 Button.kt\nandroidx/compose/material3/ButtonColors\n*L\n1073#1:1118\n1073#1:1119\n1074#1:1120\n1074#1:1121\n1075#1:1122\n1075#1:1123\n1076#1:1124\n1076#1:1125\n*E\n"})
public final class s3 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f26950e = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f26951a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f26952b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f26953c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f26954d;

    public /* synthetic */ s3(long j10, long j11, long j12, long j13, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, j11, j12, j13);
    }

    public static /* synthetic */ s3 d(s3 s3Var, long j10, long j11, long j12, long j13, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = s3Var.f26951a;
        }
        long j14 = j10;
        if ((i10 & 2) != 0) {
            j11 = s3Var.f26952b;
        }
        long j15 = j11;
        if ((i10 & 4) != 0) {
            j12 = s3Var.f26953c;
        }
        return s3Var.c(j14, j15, j12, (i10 & 8) != 0 ? s3Var.f26954d : j13);
    }

    @androidx.compose.runtime.a9
    public final long a(boolean z10) {
        return z10 ? this.f26951a : this.f26953c;
    }

    @androidx.compose.runtime.a9
    public final long b(boolean z10) {
        return z10 ? this.f26952b : this.f26954d;
    }

    @qd.l
    public final s3 c(long j10, long j11, long j12, long j13) {
        if (j10 == 16) {
            j10 = this.f26951a;
        }
        return new s3(j10, j11 != 16 ? j11 : this.f26952b, j12 != 16 ? j12 : this.f26953c, j13 != 16 ? j13 : this.f26954d);
    }

    public final long e() {
        return this.f26951a;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof s3)) {
            return false;
        }
        s3 s3Var = (s3) obj;
        return androidx.compose.ui.graphics.h2.y(this.f26951a, s3Var.f26951a) && ULong.o(this.f26952b, s3Var.f26952b) && ULong.o(this.f26953c, s3Var.f26953c) && ULong.o(this.f26954d, s3Var.f26954d);
    }

    public final long f() {
        return this.f26952b;
    }

    public final long g() {
        return this.f26953c;
    }

    public final long h() {
        return this.f26954d;
    }

    public int hashCode() {
        return ULong.u(this.f26954d) + androidx.compose.animation.d1.a(this.f26953c, androidx.compose.animation.d1.a(this.f26952b, androidx.compose.ui.graphics.h2.K(this.f26951a) * 31, 31), 31);
    }

    private s3(long j10, long j11, long j12, long j13) {
        this.f26951a = j10;
        this.f26952b = j11;
        this.f26953c = j12;
        this.f26954d = j13;
    }
}