package aa;

import androidx.compose.foundation.text.modifiers.k0;
import androidx.compose.runtime.internal.y0;
import androidx.room.c1;
import androidx.room.w;
import com.sand.airdroidkids.viewmodel.x0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: KidAskUseAppWithPinCodeAlertDbEntity.kt */
/* JADX INFO: loaded from: classes6.dex */
@w(tableName = "AskUseAppWithPinCodeAlert")
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J8\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\bHÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u000fJ\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\rJ\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u001c\u001a\u0004\b\u001d\u0010\rR\u001a\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u001e\u001a\u0004\b\u001f\u0010\u000fR\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010 \u001a\u0004\b!\u0010\u0011R\u001a\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\"\u001a\u0004\b#\u0010\u0013¨\u0006$"}, d2 = {"Laa/d;", "", "", "id", "", "packageName", "Lcom/sand/airdroidkids/viewmodel/x0$e;", "type", "", "alertTime", "<init>", "(ILjava/lang/String;Lcom/sand/airdroidkids/viewmodel/x0$e;J)V", "a", "()I", "b", "()Ljava/lang/String;", "c", "()Lcom/sand/airdroidkids/viewmodel/x0$e;", "d", "()J", "e", "(ILjava/lang/String;Lcom/sand/airdroidkids/viewmodel/x0$e;J)Laa/d;", "toString", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "h", "Ljava/lang/String;", "i", "Lcom/sand/airdroidkids/viewmodel/x0$e;", "j", "J", "g", "AirDroid_Kids_1.8.7.0_intlRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
@y0(parameters = 1)
public final class d {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f147e = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @c1(autoGenerate = true)
    private final int f148a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    @androidx.room.j(name = "PackageName")
    private final String f149b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    @androidx.room.j(name = "SelectAllowUseTimeType")
    private final x0.e f150c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @androidx.room.j(name = "AlertTime")
    private final long f151d;

    public d(int i10, @qd.l String packageName, @qd.l x0.e type, long j10) {
        Intrinsics.p(packageName, "packageName");
        Intrinsics.p(type, "type");
        this.f148a = i10;
        this.f149b = packageName;
        this.f150c = type;
        this.f151d = j10;
    }

    public static /* synthetic */ d f(d dVar, int i10, String str, x0.e eVar, long j10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = dVar.f148a;
        }
        if ((i11 & 2) != 0) {
            str = dVar.f149b;
        }
        if ((i11 & 4) != 0) {
            eVar = dVar.f150c;
        }
        if ((i11 & 8) != 0) {
            j10 = dVar.f151d;
        }
        x0.e eVar2 = eVar;
        return dVar.e(i10, str, eVar2, j10);
    }

    public final int a() {
        return this.f148a;
    }

    @qd.l
    public final String b() {
        return this.f149b;
    }

    @qd.l
    public final x0.e c() {
        return this.f150c;
    }

    public final long d() {
        return this.f151d;
    }

    @qd.l
    public final d e(int i10, @qd.l String packageName, @qd.l x0.e type, long j10) {
        Intrinsics.p(packageName, "packageName");
        Intrinsics.p(type, "type");
        return new d(i10, packageName, type, j10);
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f148a == dVar.f148a && Intrinsics.g(this.f149b, dVar.f149b) && this.f150c == dVar.f150c && this.f151d == dVar.f151d;
    }

    public final long g() {
        return this.f151d;
    }

    public final int h() {
        return this.f148a;
    }

    public int hashCode() {
        return Long.hashCode(this.f151d) + ((this.f150c.hashCode() + k0.a(this.f149b, Integer.hashCode(this.f148a) * 31, 31)) * 31);
    }

    @qd.l
    public final String i() {
        return this.f149b;
    }

    @qd.l
    public final x0.e j() {
        return this.f150c;
    }

    @qd.l
    public String toString() {
        int i10 = this.f148a;
        String str = this.f149b;
        x0.e eVar = this.f150c;
        long j10 = this.f151d;
        StringBuilder sbA = androidx.work.impl.background.systemjob.d.a("KidAskUseAppWithPinCodeAlertDbEntity(id=", i10, ", packageName=", str, ", type=");
        sbA.append(eVar);
        sbA.append(", alertTime=");
        sbA.append(j10);
        sbA.append(")");
        return sbA.toString();
    }

    public /* synthetic */ d(int i10, String str, x0.e eVar, long j10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? 0 : i10, str, eVar, j10);
    }
}