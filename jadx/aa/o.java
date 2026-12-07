package aa;

import androidx.camera.camera2.internal.i1;
import androidx.compose.animation.core.r1;
import androidx.compose.foundation.text.modifiers.k0;
import androidx.compose.runtime.internal.y0;
import androidx.room.c1;
import androidx.room.w;
import com.sand.airdroidkid.common.base.i5;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SnapshotDataEntity.kt */
/* JADX INFO: loaded from: classes6.dex */
@w(tableName = "SnapshotData")
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001BW\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0010J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0010J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0014J\u0010\u0010\u0017\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJd\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000bHÆ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u0018J\u0010\u0010\u001e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u0010J\u001a\u0010!\u001a\u00020 2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b!\u0010\"R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010#\u001a\u0004\b$\u0010\u0010R\u001a\u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010#\u001a\u0004\b%\u0010\u0010R\u001a\u0010\u0005\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010#\u001a\u0004\b&\u0010\u0010R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010'\u001a\u0004\b(\u0010\u0014R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010#\u001a\u0004\b)\u0010\u0010R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010'\u001a\u0004\b*\u0010\u0014R\u001a\u0010\n\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010+\u001a\u0004\b,\u0010\u0018R\u001a\u0010\f\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010-\u001a\u0004\b.\u0010\u001a¨\u0006/"}, d2 = {"Laa/o;", "", "", "id", "snapshotType", "timingType", "cameraType", "status", "failReason", "", "snapshotId", "", "triggerAt", "<init>", "(IIILjava/lang/Integer;ILjava/lang/Integer;Ljava/lang/String;J)V", "a", "()I", "b", "c", "d", "()Ljava/lang/Integer;", "e", "f", "g", "()Ljava/lang/String;", "h", "()J", "i", "(IIILjava/lang/Integer;ILjava/lang/Integer;Ljava/lang/String;J)Laa/o;", "toString", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "m", "o", "q", "Ljava/lang/Integer;", "k", "p", "l", "Ljava/lang/String;", "n", "J", "r", "AirDroid_Kids_1.8.7.0_intlRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
@y0(parameters = 1)
public final class o {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f228i = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @c1(autoGenerate = true)
    private final int f229a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @androidx.room.j(name = "SnapshotType")
    private final int f230b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @androidx.room.j(name = "TimingType")
    private final int f231c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.m
    @androidx.room.j(name = "CameraType")
    private final Integer f232d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @androidx.room.j(name = "Status")
    private final int f233e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.m
    @androidx.room.j(name = "FailReason")
    private final Integer f234f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    @androidx.room.j(name = "SnapshotId")
    private final String f235g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @androidx.room.j(name = "TriggerAt")
    private final long f236h;

    public o(int i10, int i11, int i12, @qd.m Integer num, int i13, @qd.m Integer num2, @qd.l String snapshotId, long j10) {
        Intrinsics.p(snapshotId, "snapshotId");
        this.f229a = i10;
        this.f230b = i11;
        this.f231c = i12;
        this.f232d = num;
        this.f233e = i13;
        this.f234f = num2;
        this.f235g = snapshotId;
        this.f236h = j10;
    }

    public static /* synthetic */ o j(o oVar, int i10, int i11, int i12, Integer num, int i13, Integer num2, String str, long j10, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            i10 = oVar.f229a;
        }
        if ((i14 & 2) != 0) {
            i11 = oVar.f230b;
        }
        if ((i14 & 4) != 0) {
            i12 = oVar.f231c;
        }
        if ((i14 & 8) != 0) {
            num = oVar.f232d;
        }
        if ((i14 & 16) != 0) {
            i13 = oVar.f233e;
        }
        if ((i14 & 32) != 0) {
            num2 = oVar.f234f;
        }
        if ((i14 & 64) != 0) {
            str = oVar.f235g;
        }
        if ((i14 & 128) != 0) {
            j10 = oVar.f236h;
        }
        long j11 = j10;
        Integer num3 = num2;
        String str2 = str;
        int i15 = i13;
        int i16 = i12;
        return oVar.i(i10, i11, i16, num, i15, num3, str2, j11);
    }

    public final int a() {
        return this.f229a;
    }

    public final int b() {
        return this.f230b;
    }

    public final int c() {
        return this.f231c;
    }

    @qd.m
    public final Integer d() {
        return this.f232d;
    }

    public final int e() {
        return this.f233e;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return this.f229a == oVar.f229a && this.f230b == oVar.f230b && this.f231c == oVar.f231c && Intrinsics.g(this.f232d, oVar.f232d) && this.f233e == oVar.f233e && Intrinsics.g(this.f234f, oVar.f234f) && Intrinsics.g(this.f235g, oVar.f235g) && this.f236h == oVar.f236h;
    }

    @qd.m
    public final Integer f() {
        return this.f234f;
    }

    @qd.l
    public final String g() {
        return this.f235g;
    }

    public final long h() {
        return this.f236h;
    }

    public int hashCode() {
        int iA = r1.a(this.f231c, r1.a(this.f230b, Integer.hashCode(this.f229a) * 31, 31), 31);
        Integer num = this.f232d;
        int iA2 = r1.a(this.f233e, (iA + (num == null ? 0 : num.hashCode())) * 31, 31);
        Integer num2 = this.f234f;
        return Long.hashCode(this.f236h) + k0.a(this.f235g, (iA2 + (num2 != null ? num2.hashCode() : 0)) * 31, 31);
    }

    @qd.l
    public final o i(int i10, int i11, int i12, @qd.m Integer num, int i13, @qd.m Integer num2, @qd.l String snapshotId, long j10) {
        Intrinsics.p(snapshotId, "snapshotId");
        return new o(i10, i11, i12, num, i13, num2, snapshotId, j10);
    }

    @qd.m
    public final Integer k() {
        return this.f232d;
    }

    @qd.m
    public final Integer l() {
        return this.f234f;
    }

    public final int m() {
        return this.f229a;
    }

    @qd.l
    public final String n() {
        return this.f235g;
    }

    public final int o() {
        return this.f230b;
    }

    public final int p() {
        return this.f233e;
    }

    public final int q() {
        return this.f231c;
    }

    public final long r() {
        return this.f236h;
    }

    @qd.l
    public String toString() {
        int i10 = this.f229a;
        int i11 = this.f230b;
        int i12 = this.f231c;
        Integer num = this.f232d;
        int i13 = this.f233e;
        Integer num2 = this.f234f;
        String str = this.f235g;
        long j10 = this.f236h;
        StringBuilder sbA = i1.a("SnapshotDataEntity(id=", i10, ", snapshotType=", i11, ", timingType=");
        sbA.append(i12);
        sbA.append(", cameraType=");
        sbA.append(num);
        sbA.append(", status=");
        sbA.append(i13);
        sbA.append(", failReason=");
        sbA.append(num2);
        sbA.append(", snapshotId=");
        sbA.append(str);
        sbA.append(", triggerAt=");
        sbA.append(j10);
        sbA.append(")");
        return sbA.toString();
    }

    public /* synthetic */ o(int i10, int i11, int i12, Integer num, int i13, Integer num2, String str, long j10, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? 0 : i10, i11, i12, (i14 & 8) != 0 ? null : num, (i14 & 16) != 0 ? r.Init.c() : i13, (i14 & 32) != 0 ? null : num2, (i14 & 64) != 0 ? "" : str, (i14 & 128) != 0 ? i5.d.e() : j10);
    }
}