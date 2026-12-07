package a9;

import androidx.compose.foundation.h4;
import androidx.compose.runtime.internal.y0;
import androidx.compose.runtime.snapshots.p0;
import androidx.fragment.app.v0;
import androidx.room.c1;
import androidx.room.w;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: TextMessage.kt */
/* JADX INFO: loaded from: classes6.dex */
@w(tableName = "text_messages")
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\u000bJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ<\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u000eJ\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u001a\u001a\u0004\b\u001b\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\u001a\u001a\u0004\b\u001c\u0010\u000bR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\r\u0010\u001d\u001a\u0004\b\u001e\u0010\u000eR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u001d\u001a\u0004\b\u001f\u0010\u000e¨\u0006 "}, d2 = {"La9/h;", "", "", "id", "messageId", "", "text", "originalMessage", "<init>", "(JJLjava/lang/String;Ljava/lang/String;)V", "a", "()J", "b", "c", "()Ljava/lang/String;", "d", "e", "(JJLjava/lang/String;Ljava/lang/String;)La9/h;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "J", "g", "h", "Ljava/lang/String;", "j", "i", "common_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@y0(parameters = 1)
public final class h {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f116e = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @c1(autoGenerate = true)
    private final long f117a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f118b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @m
    private final String f119c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @m
    private final String f120d;

    public h() {
        this(0L, 0L, null, null, 15, null);
    }

    public static h f(h hVar, long j10, long j11, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = hVar.f117a;
        }
        long j12 = j10;
        if ((i10 & 2) != 0) {
            j11 = hVar.f118b;
        }
        long j13 = j11;
        if ((i10 & 4) != 0) {
            str = hVar.f119c;
        }
        String str3 = str;
        if ((i10 & 8) != 0) {
            str2 = hVar.f120d;
        }
        hVar.getClass();
        return new h(j12, j13, str3, str2);
    }

    public final long a() {
        return this.f117a;
    }

    public final long b() {
        return this.f118b;
    }

    @m
    public final String c() {
        return this.f119c;
    }

    @m
    public final String d() {
        return this.f120d;
    }

    @l
    public final h e(long j10, long j11, @m String str, @m String str2) {
        return new h(j10, j11, str, str2);
    }

    public boolean equals(@m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.f117a == hVar.f117a && this.f118b == hVar.f118b && Intrinsics.g(this.f119c, hVar.f119c) && Intrinsics.g(this.f120d, hVar.f120d);
    }

    public final long g() {
        return this.f117a;
    }

    public final long h() {
        return this.f118b;
    }

    public int hashCode() {
        int iA = h4.a(this.f118b, Long.hashCode(this.f117a) * 31, 31);
        String str = this.f119c;
        int iHashCode = (iA + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f120d;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    @m
    public final String i() {
        return this.f120d;
    }

    @m
    public final String j() {
        return this.f119c;
    }

    @l
    public String toString() {
        long j10 = this.f117a;
        long j11 = this.f118b;
        String str = this.f119c;
        String str2 = this.f120d;
        StringBuilder sbA = p0.a("TextMessage(id=", j10, ", messageId=");
        androidx.constraintlayout.core.parser.d.a(sbA, j11, ", text=", str);
        return v0.a(sbA, ", originalMessage=", str2, ")");
    }

    public h(long j10, long j11, @m String str, @m String str2) {
        this.f117a = j10;
        this.f118b = j11;
        this.f119c = str;
        this.f120d = str2;
    }

    public /* synthetic */ h(long j10, long j11, String str, String str2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? 0L : j10, (i10 & 2) != 0 ? 0L : j11, (i10 & 4) != 0 ? null : str, (i10 & 8) != 0 ? null : str2);
    }
}