package aa;

import androidx.compose.foundation.h4;
import androidx.compose.foundation.text.modifiers.k0;
import androidx.compose.runtime.internal.y0;
import androidx.room.c1;
import androidx.room.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TripUploadStateEntity.kt */
/* JADX INFO: loaded from: classes6.dex */
@w(tableName = "TripUploadState")
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000bJ\u0010\u0010\u000f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\rJ8\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u000bJ\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u001a\u001a\u0004\b\u001b\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\u001c\u001a\u0004\b\u001d\u0010\rR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u001a\u001a\u0004\b\u001e\u0010\u000bR\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u001c\u001a\u0004\b\u001f\u0010\r¨\u0006 "}, d2 = {"Laa/u;", "", "", "TripSessionId", "", "TripId", "TripStatus", "LastLocationTime", "<init>", "(Ljava/lang/String;JLjava/lang/String;J)V", "a", "()Ljava/lang/String;", "b", "()J", "c", "d", "e", "(Ljava/lang/String;JLjava/lang/String;J)Laa/u;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "i", "J", "h", "j", "g", "AirDroid_Kids_1.8.7.0_intlRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
@y0(parameters = 1)
public final class u {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f237e = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    @c1
    private final String f238a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f239b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final String f240c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f241d;

    public u(@qd.l String TripSessionId, long j10, @qd.l String TripStatus, long j11) {
        Intrinsics.p(TripSessionId, "TripSessionId");
        Intrinsics.p(TripStatus, "TripStatus");
        this.f238a = TripSessionId;
        this.f239b = j10;
        this.f240c = TripStatus;
        this.f241d = j11;
    }

    public static /* synthetic */ u f(u uVar, String str, long j10, String str2, long j11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = uVar.f238a;
        }
        if ((i10 & 2) != 0) {
            j10 = uVar.f239b;
        }
        if ((i10 & 4) != 0) {
            str2 = uVar.f240c;
        }
        if ((i10 & 8) != 0) {
            j11 = uVar.f241d;
        }
        String str3 = str2;
        return uVar.e(str, j10, str3, j11);
    }

    @qd.l
    public final String a() {
        return this.f238a;
    }

    public final long b() {
        return this.f239b;
    }

    @qd.l
    public final String c() {
        return this.f240c;
    }

    public final long d() {
        return this.f241d;
    }

    @qd.l
    public final u e(@qd.l String TripSessionId, long j10, @qd.l String TripStatus, long j11) {
        Intrinsics.p(TripSessionId, "TripSessionId");
        Intrinsics.p(TripStatus, "TripStatus");
        return new u(TripSessionId, j10, TripStatus, j11);
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u)) {
            return false;
        }
        u uVar = (u) obj;
        return Intrinsics.g(this.f238a, uVar.f238a) && this.f239b == uVar.f239b && Intrinsics.g(this.f240c, uVar.f240c) && this.f241d == uVar.f241d;
    }

    public final long g() {
        return this.f241d;
    }

    public final long h() {
        return this.f239b;
    }

    public int hashCode() {
        return Long.hashCode(this.f241d) + k0.a(this.f240c, h4.a(this.f239b, this.f238a.hashCode() * 31, 31), 31);
    }

    @qd.l
    public final String i() {
        return this.f238a;
    }

    @qd.l
    public final String j() {
        return this.f240c;
    }

    @qd.l
    public String toString() {
        String str = this.f238a;
        long j10 = this.f239b;
        String str2 = this.f240c;
        long j11 = this.f241d;
        StringBuilder sbA = com.google.android.gms.internal.measurement.a.a("TripUploadStateEntity(TripSessionId=", str, ", TripId=", j10);
        androidx.concurrent.futures.a.a(sbA, ", TripStatus=", str2, ", LastLocationTime=");
        return android.support.v4.media.session.b.a(sbA, j11, ")");
    }
}