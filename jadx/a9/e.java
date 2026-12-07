package a9;

import androidx.compose.animation.y2;
import androidx.compose.foundation.h4;
import androidx.compose.runtime.internal.y0;
import androidx.constraintlayout.core.dsl.p;
import androidx.fragment.app.v0;
import androidx.room.c1;
import androidx.room.l0;
import androidx.room.w;
import com.sand.airdroidkid.common.base.i5;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: MessageEntity.kt */
/* JADX INFO: loaded from: classes6.dex */
@w(tableName = "Message")
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\b\n\u0002\b+\b\u0087\b\u0018\u00002\u00020\u0001B§\u0001\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\t\u001a\u00020\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0019J\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0019J\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u0019J\u0010\u0010\u001d\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u0017J\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u0019J\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u0019J\u0012\u0010 \u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b \u0010!J\u0012\u0010\"\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\"\u0010\u0019J\u0010\u0010#\u001a\u00020\u000eHÆ\u0003¢\u0006\u0004\b#\u0010$J\u0010\u0010%\u001a\u00020\u000eHÆ\u0003¢\u0006\u0004\b%\u0010$J\u0012\u0010&\u001a\u0004\u0018\u00010\u0011HÆ\u0003¢\u0006\u0004\b&\u0010'J\u0012\u0010(\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b(\u0010\u0019J°\u0001\u0010)\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\t\u001a\u00020\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u000e2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b)\u0010*J\u0010\u0010+\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b+\u0010\u0019J\u0010\u0010-\u001a\u00020,HÖ\u0001¢\u0006\u0004\b-\u0010.J\u001a\u00100\u001a\u00020\u000e2\b\u0010/\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b0\u00101R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0016\u00102\u001a\u0004\b3\u0010\u0017\"\u0004\b4\u00105R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u00106\u001a\u0004\b7\u0010\u0019\"\u0004\b8\u00109R$\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u00106\u001a\u0004\b:\u0010\u0019\"\u0004\b;\u00109R$\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u00106\u001a\u0004\b<\u0010\u0019\"\u0004\b=\u00109R$\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u00106\u001a\u0004\b>\u0010\u0019\"\u0004\b?\u00109R\"\u0010\t\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u00102\u001a\u0004\b@\u0010\u0017\"\u0004\bA\u00105R$\u0010\n\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u00106\u001a\u0004\bB\u0010\u0019\"\u0004\bC\u00109R$\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u00106\u001a\u0004\bD\u0010\u0019\"\u0004\bE\u00109R$\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010F\u001a\u0004\bG\u0010!\"\u0004\bH\u0010IR$\u0010\r\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u00106\u001a\u0004\bJ\u0010\u0019\"\u0004\bK\u00109R\"\u0010\u000f\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010L\u001a\u0004\bM\u0010$\"\u0004\b2\u0010NR\"\u0010\u0010\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010L\u001a\u0004\bO\u0010$\"\u0004\bP\u0010NR$\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010Q\u001a\u0004\bR\u0010'\"\u0004\bS\u0010TR$\u0010\u0013\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b \u00106\u001a\u0004\bU\u0010\u0019\"\u0004\bV\u00109¨\u0006W"}, d2 = {"La9/e;", "", "", "id", "", "type", "to", "from", "chatId", "createdTime", "chatType", "uuid", "seq", "msgId", "", "ignoreInHistory", "ignoreInUnread", "La9/g;", "payload", "messageTimeStampHeader", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;ZZLa9/g;Ljava/lang/String;)V", "a", "()J", "g", "()Ljava/lang/String;", "h", "i", "j", "k", "l", "m", "n", "()Ljava/lang/Long;", "b", "c", "()Z", "d", "e", "()La9/g;", "f", "o", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;ZZLa9/g;Ljava/lang/String;)La9/e;", "toString", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "J", "u", "I", "(J)V", "Ljava/lang/String;", "C", "Q", "(Ljava/lang/String;)V", "B", "P", "t", "H", "q", "E", "s", "G", "r", "F", "D", "R", "Ljava/lang/Long;", "A", "O", "(Ljava/lang/Long;)V", "y", "M", "Z", "v", "(Z)V", "w", "K", "La9/g;", "z", "N", "(La9/g;)V", "x", "L", "common_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@y0(parameters = 0)
public final class e {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int f92o = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @c1(autoGenerate = true)
    private long f93a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @m
    private String f94b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @m
    private String f95c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @m
    private String f96d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @m
    private String f97e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f98f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @m
    private String f99g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @m
    private String f100h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @m
    private Long f101i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @m
    private String f102j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f103k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f104l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @l0
    @m
    private g f105m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @l0
    @m
    private String f106n;

    public e() {
        this(0L, null, null, null, null, 0L, null, null, null, null, false, false, null, null, 16383, null);
    }

    public static e p(e eVar, long j10, String str, String str2, String str3, String str4, long j11, String str5, String str6, Long l10, String str7, boolean z10, boolean z11, g gVar, String str8, int i10, Object obj) {
        long j12 = (i10 & 1) != 0 ? eVar.f93a : j10;
        String str9 = (i10 & 2) != 0 ? eVar.f94b : str;
        String str10 = (i10 & 4) != 0 ? eVar.f95c : str2;
        String str11 = (i10 & 8) != 0 ? eVar.f96d : str3;
        String str12 = (i10 & 16) != 0 ? eVar.f97e : str4;
        long j13 = (i10 & 32) != 0 ? eVar.f98f : j11;
        String str13 = (i10 & 64) != 0 ? eVar.f99g : str5;
        String str14 = (i10 & 128) != 0 ? eVar.f100h : str6;
        Long l11 = (i10 & 256) != 0 ? eVar.f101i : l10;
        String str15 = (i10 & 512) != 0 ? eVar.f102j : str7;
        boolean z12 = (i10 & 1024) != 0 ? eVar.f103k : z10;
        boolean z13 = (i10 & 2048) != 0 ? eVar.f104l : z11;
        long j14 = j12;
        g gVar2 = (i10 & 4096) != 0 ? eVar.f105m : gVar;
        String str16 = (i10 & 8192) != 0 ? eVar.f106n : str8;
        eVar.getClass();
        return new e(j14, str9, str10, str11, str12, j13, str13, str14, l11, str15, z12, z13, gVar2, str16);
    }

    @m
    public final Long A() {
        return this.f101i;
    }

    @m
    public final String B() {
        return this.f95c;
    }

    @m
    public final String C() {
        return this.f94b;
    }

    @m
    public final String D() {
        return this.f100h;
    }

    public final void E(@m String str) {
        this.f97e = str;
    }

    public final void F(@m String str) {
        this.f99g = str;
    }

    public final void G(long j10) {
        this.f98f = j10;
    }

    public final void H(@m String str) {
        this.f96d = str;
    }

    public final void I(long j10) {
        this.f93a = j10;
    }

    public final void J(boolean z10) {
        this.f103k = z10;
    }

    public final void K(boolean z10) {
        this.f104l = z10;
    }

    public final void L(@m String str) {
        this.f106n = str;
    }

    public final void M(@m String str) {
        this.f102j = str;
    }

    public final void N(@m g gVar) {
        this.f105m = gVar;
    }

    public final void O(@m Long l10) {
        this.f101i = l10;
    }

    public final void P(@m String str) {
        this.f95c = str;
    }

    public final void Q(@m String str) {
        this.f94b = str;
    }

    public final void R(@m String str) {
        this.f100h = str;
    }

    public final long a() {
        return this.f93a;
    }

    @m
    public final String b() {
        return this.f102j;
    }

    public final boolean c() {
        return this.f103k;
    }

    public final boolean d() {
        return this.f104l;
    }

    @m
    public final g e() {
        return this.f105m;
    }

    public boolean equals(@m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f93a == eVar.f93a && Intrinsics.g(this.f94b, eVar.f94b) && Intrinsics.g(this.f95c, eVar.f95c) && Intrinsics.g(this.f96d, eVar.f96d) && Intrinsics.g(this.f97e, eVar.f97e) && this.f98f == eVar.f98f && Intrinsics.g(this.f99g, eVar.f99g) && Intrinsics.g(this.f100h, eVar.f100h) && Intrinsics.g(this.f101i, eVar.f101i) && Intrinsics.g(this.f102j, eVar.f102j) && this.f103k == eVar.f103k && this.f104l == eVar.f104l && Intrinsics.g(this.f105m, eVar.f105m) && Intrinsics.g(this.f106n, eVar.f106n);
    }

    @m
    public final String f() {
        return this.f106n;
    }

    @m
    public final String g() {
        return this.f94b;
    }

    @m
    public final String h() {
        return this.f95c;
    }

    public int hashCode() {
        int iHashCode = Long.hashCode(this.f93a) * 31;
        String str = this.f94b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f95c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f96d;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f97e;
        int iA = h4.a(this.f98f, (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31, 31);
        String str5 = this.f99g;
        int iHashCode5 = (iA + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.f100h;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Long l10 = this.f101i;
        int iHashCode7 = (iHashCode6 + (l10 == null ? 0 : l10.hashCode())) * 31;
        String str7 = this.f102j;
        int iA2 = y2.a(this.f104l, y2.a(this.f103k, (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31, 31), 31);
        g gVar = this.f105m;
        int iHashCode8 = (iA2 + (gVar == null ? 0 : gVar.hashCode())) * 31;
        String str8 = this.f106n;
        return iHashCode8 + (str8 != null ? str8.hashCode() : 0);
    }

    @m
    public final String i() {
        return this.f96d;
    }

    @m
    public final String j() {
        return this.f97e;
    }

    public final long k() {
        return this.f98f;
    }

    @m
    public final String l() {
        return this.f99g;
    }

    @m
    public final String m() {
        return this.f100h;
    }

    @m
    public final Long n() {
        return this.f101i;
    }

    @l
    public final e o(long j10, @m String str, @m String str2, @m String str3, @m String str4, long j11, @m String str5, @m String str6, @m Long l10, @m String str7, boolean z10, boolean z11, @m g gVar, @m String str8) {
        return new e(j10, str, str2, str3, str4, j11, str5, str6, l10, str7, z10, z11, gVar, str8);
    }

    @m
    public final String q() {
        return this.f97e;
    }

    @m
    public final String r() {
        return this.f99g;
    }

    public final long s() {
        return this.f98f;
    }

    @m
    public final String t() {
        return this.f96d;
    }

    @l
    public String toString() {
        long j10 = this.f93a;
        String str = this.f94b;
        String str2 = this.f95c;
        String str3 = this.f96d;
        String str4 = this.f97e;
        long j11 = this.f98f;
        String str5 = this.f99g;
        String str6 = this.f100h;
        Long l10 = this.f101i;
        String str7 = this.f102j;
        boolean z10 = this.f103k;
        boolean z11 = this.f104l;
        g gVar = this.f105m;
        String str8 = this.f106n;
        StringBuilder sb2 = new StringBuilder("MessageEntity(id=");
        sb2.append(j10);
        sb2.append(", type=");
        sb2.append(str);
        p.a(sb2, ", to=", str2, ", from=", str3);
        androidx.concurrent.futures.a.a(sb2, ", chatId=", str4, ", createdTime=");
        androidx.constraintlayout.core.parser.d.a(sb2, j11, ", chatType=", str5);
        sb2.append(", uuid=");
        sb2.append(str6);
        sb2.append(", seq=");
        sb2.append(l10);
        sb2.append(", msgId=");
        sb2.append(str7);
        sb2.append(", ignoreInHistory=");
        sb2.append(z10);
        sb2.append(", ignoreInUnread=");
        sb2.append(z11);
        sb2.append(", payload=");
        sb2.append(gVar);
        return v0.a(sb2, ", messageTimeStampHeader=", str8, ")");
    }

    public final long u() {
        return this.f93a;
    }

    public final boolean v() {
        return this.f103k;
    }

    public final boolean w() {
        return this.f104l;
    }

    @m
    public final String x() {
        return this.f106n;
    }

    @m
    public final String y() {
        return this.f102j;
    }

    @m
    public final g z() {
        return this.f105m;
    }

    public e(long j10, @m String str, @m String str2, @m String str3, @m String str4, long j11, @m String str5, @m String str6, @m Long l10, @m String str7, boolean z10, boolean z11, @m g gVar, @m String str8) {
        this.f93a = j10;
        this.f94b = str;
        this.f95c = str2;
        this.f96d = str3;
        this.f97e = str4;
        this.f98f = j11;
        this.f99g = str5;
        this.f100h = str6;
        this.f101i = l10;
        this.f102j = str7;
        this.f103k = z10;
        this.f104l = z11;
        this.f105m = gVar;
        this.f106n = str8;
    }

    public /* synthetic */ e(long j10, String str, String str2, String str3, String str4, long j11, String str5, String str6, Long l10, String str7, boolean z10, boolean z11, g gVar, String str8, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? 0L : j10, (i10 & 2) != 0 ? null : str, (i10 & 4) != 0 ? null : str2, (i10 & 8) != 0 ? null : str3, (i10 & 16) != 0 ? null : str4, (i10 & 32) != 0 ? i5.d.d() : j11, (i10 & 64) != 0 ? null : str5, (i10 & 128) != 0 ? null : str6, (i10 & 256) != 0 ? null : l10, (i10 & 512) != 0 ? null : str7, (i10 & 1024) != 0 ? false : z10, (i10 & 2048) == 0 ? z11 : false, (i10 & 4096) != 0 ? null : gVar, (i10 & 8192) != 0 ? null : str8);
    }
}