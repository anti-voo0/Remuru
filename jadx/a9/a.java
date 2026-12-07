package a9;

import androidx.compose.foundation.h4;
import androidx.compose.runtime.internal.y0;
import androidx.compose.runtime.snapshots.p0;
import androidx.constraintlayout.core.dsl.p;
import androidx.room.c1;
import androidx.room.w;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: CustomMessage.kt */
/* JADX INFO: loaded from: classes6.dex */
@w(tableName = "custom_messages")
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000fJ\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u000fJH\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u000fJ\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u001c\u001a\u0004\b\u001d\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u001c\u001a\u0004\b\u001e\u0010\fR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u001f\u001a\u0004\b \u0010\u000fR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u001f\u001a\u0004\b!\u0010\u000fR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u001f\u001a\u0004\b\"\u0010\u000f¨\u0006#"}, d2 = {"La9/a;", "", "", "id", "messageId", "", "data", "description", "extension", "<init>", "(JJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "a", "()J", "b", "c", "()Ljava/lang/String;", "d", "e", "f", "(JJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)La9/a;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "J", "k", "l", "Ljava/lang/String;", "h", "i", "j", "common_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@y0(parameters = 1)
public final class a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f60f = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @c1(autoGenerate = true)
    private final long f61a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f62b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @m
    private final String f63c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @m
    private final String f64d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @m
    private final String f65e;

    public a() {
        this(0L, 0L, null, null, null, 31, null);
    }

    public static a g(a aVar, long j10, long j11, String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = aVar.f61a;
        }
        long j12 = j10;
        if ((i10 & 2) != 0) {
            j11 = aVar.f62b;
        }
        long j13 = j11;
        if ((i10 & 4) != 0) {
            str = aVar.f63c;
        }
        String str4 = str;
        if ((i10 & 8) != 0) {
            str2 = aVar.f64d;
        }
        String str5 = str2;
        if ((i10 & 16) != 0) {
            str3 = aVar.f65e;
        }
        aVar.getClass();
        return new a(j12, j13, str4, str5, str3);
    }

    public final long a() {
        return this.f61a;
    }

    public final long b() {
        return this.f62b;
    }

    @m
    public final String c() {
        return this.f63c;
    }

    @m
    public final String d() {
        return this.f64d;
    }

    @m
    public final String e() {
        return this.f65e;
    }

    public boolean equals(@m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f61a == aVar.f61a && this.f62b == aVar.f62b && Intrinsics.g(this.f63c, aVar.f63c) && Intrinsics.g(this.f64d, aVar.f64d) && Intrinsics.g(this.f65e, aVar.f65e);
    }

    @l
    public final a f(long j10, long j11, @m String str, @m String str2, @m String str3) {
        return new a(j10, j11, str, str2, str3);
    }

    @m
    public final String h() {
        return this.f63c;
    }

    public int hashCode() {
        int iA = h4.a(this.f62b, Long.hashCode(this.f61a) * 31, 31);
        String str = this.f63c;
        int iHashCode = (iA + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f64d;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f65e;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    @m
    public final String i() {
        return this.f64d;
    }

    @m
    public final String j() {
        return this.f65e;
    }

    public final long k() {
        return this.f61a;
    }

    public final long l() {
        return this.f62b;
    }

    @l
    public String toString() {
        long j10 = this.f61a;
        long j11 = this.f62b;
        String str = this.f63c;
        String str2 = this.f64d;
        String str3 = this.f65e;
        StringBuilder sbA = p0.a("CustomMessage(id=", j10, ", messageId=");
        androidx.constraintlayout.core.parser.d.a(sbA, j11, ", data=", str);
        p.a(sbA, ", description=", str2, ", extension=", str3);
        sbA.append(")");
        return sbA.toString();
    }

    public a(long j10, long j11, @m String str, @m String str2, @m String str3) {
        this.f61a = j10;
        this.f62b = j11;
        this.f63c = str;
        this.f64d = str2;
        this.f65e = str3;
    }

    public /* synthetic */ a(long j10, long j11, String str, String str2, String str3, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? 0L : j10, (i10 & 2) != 0 ? 0L : j11, (i10 & 4) != 0 ? null : str, (i10 & 8) != 0 ? null : str2, (i10 & 16) != 0 ? null : str3);
    }
}