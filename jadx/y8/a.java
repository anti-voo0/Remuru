package y8;

import androidx.appcompat.app.h;
import androidx.compose.animation.y2;
import androidx.compose.foundation.text.modifiers.k0;
import androidx.compose.runtime.internal.y0;
import androidx.constraintlayout.core.dsl.p;
import androidx.constraintlayout.core.parser.b;
import com.sand.airdroidkid.common.push.api.PushSubConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: AirDroidAccountDao.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0016\n\u0002\u0010\b\n\u0002\b\"\b\u0087\b\u0018\u00002\u00020\u0001Bc\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000e\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000f\u001a\u00020\f¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0013J\u0010\u0010\u0016\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0013J\u0010\u0010\u0017\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0013J\u0010\u0010\u0018\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0013J\u0010\u0010\u0019\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0013J\u0010\u0010\u001a\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\fHÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u0013J\u0010\u0010\u001f\u001a\u00020\fHÆ\u0003¢\u0006\u0004\b\u001f\u0010\u001dJ\u0080\u0001\u0010 \u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\u00022\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\u00022\b\b\u0002\u0010\u000f\u001a\u00020\fHÆ\u0001¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\"\u0010\u0013J\u0010\u0010$\u001a\u00020#HÖ\u0001¢\u0006\u0004\b$\u0010%J\u001a\u0010'\u001a\u00020\f2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b'\u0010(R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010)\u001a\u0004\b*\u0010\u0013\"\u0004\b+\u0010,R\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010)\u001a\u0004\b-\u0010\u0013\"\u0004\b.\u0010,R\"\u0010\u0005\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010)\u001a\u0004\b/\u0010\u0013\"\u0004\b0\u0010,R\"\u0010\u0006\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010)\u001a\u0004\b1\u0010\u0013\"\u0004\b2\u0010,R\"\u0010\u0007\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010)\u001a\u0004\b3\u0010\u0013\"\u0004\b4\u0010,R\"\u0010\b\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010)\u001a\u0004\b5\u0010\u0013\"\u0004\b6\u0010,R\"\u0010\t\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010)\u001a\u0004\b7\u0010\u0013\"\u0004\b8\u0010,R\"\u0010\u000b\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u00109\u001a\u0004\b:\u0010\u001b\"\u0004\b;\u0010<R\"\u0010\r\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010=\u001a\u0004\b>\u0010\u001d\"\u0004\b?\u0010@R\"\u0010\u000e\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010)\u001a\u0004\bA\u0010\u0013\"\u0004\bB\u0010,R\"\u0010\u000f\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010=\u001a\u0004\bC\u0010\u001d\"\u0004\bD\u0010@¨\u0006E"}, d2 = {"Ly8/a;", "", "", "mail", "nickname", "accountId", "deviceId", "channelToken", "logicKey", "dataUrl", "Lcom/sand/airdroidkid/common/push/api/PushSubConfig;", "pushConfig", "", "isAccountBound", "avatarUrl", "hasParentOpenedAfterFirstBind", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/sand/airdroidkid/common/push/api/PushSubConfig;ZLjava/lang/String;Z)V", "a", "()Ljava/lang/String;", "d", "e", "f", "g", "h", "i", "j", "()Lcom/sand/airdroidkid/common/push/api/PushSubConfig;", "k", "()Z", "b", "c", "l", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/sand/airdroidkid/common/push/api/PushSubConfig;ZLjava/lang/String;Z)Ly8/a;", "toString", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "u", "G", "(Ljava/lang/String;)V", "v", "H", "n", "z", "r", "D", "p", "B", "t", "F", "q", "C", "Lcom/sand/airdroidkid/common/push/api/PushSubConfig;", "w", "I", "(Lcom/sand/airdroidkid/common/push/api/PushSubConfig;)V", "Z", "x", "y", "(Z)V", "o", "A", "s", "E", "common_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@y0(parameters = 0)
public final class a {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f119831l = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @m
    private String f119832a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @l
    private String f119833b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @l
    private String f119834c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @l
    private String f119835d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @l
    private String f119836e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @l
    private String f119837f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @l
    private String f119838g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @l
    private PushSubConfig f119839h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f119840i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @l
    private String f119841j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f119842k;

    public a(@m String str, @l String nickname, @l String accountId, @l String deviceId, @l String channelToken, @l String logicKey, @l String dataUrl, @l PushSubConfig pushConfig, boolean z10, @l String avatarUrl, boolean z11) {
        Intrinsics.p(nickname, "nickname");
        Intrinsics.p(accountId, "accountId");
        Intrinsics.p(deviceId, "deviceId");
        Intrinsics.p(channelToken, "channelToken");
        Intrinsics.p(logicKey, "logicKey");
        Intrinsics.p(dataUrl, "dataUrl");
        Intrinsics.p(pushConfig, "pushConfig");
        Intrinsics.p(avatarUrl, "avatarUrl");
        this.f119832a = str;
        this.f119833b = nickname;
        this.f119834c = accountId;
        this.f119835d = deviceId;
        this.f119836e = channelToken;
        this.f119837f = logicKey;
        this.f119838g = dataUrl;
        this.f119839h = pushConfig;
        this.f119840i = z10;
        this.f119841j = avatarUrl;
        this.f119842k = z11;
    }

    public static /* synthetic */ a m(a aVar, String str, String str2, String str3, String str4, String str5, String str6, String str7, PushSubConfig pushSubConfig, boolean z10, String str8, boolean z11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = aVar.f119832a;
        }
        if ((i10 & 2) != 0) {
            str2 = aVar.f119833b;
        }
        if ((i10 & 4) != 0) {
            str3 = aVar.f119834c;
        }
        if ((i10 & 8) != 0) {
            str4 = aVar.f119835d;
        }
        if ((i10 & 16) != 0) {
            str5 = aVar.f119836e;
        }
        if ((i10 & 32) != 0) {
            str6 = aVar.f119837f;
        }
        if ((i10 & 64) != 0) {
            str7 = aVar.f119838g;
        }
        if ((i10 & 128) != 0) {
            pushSubConfig = aVar.f119839h;
        }
        if ((i10 & 256) != 0) {
            z10 = aVar.f119840i;
        }
        if ((i10 & 512) != 0) {
            str8 = aVar.f119841j;
        }
        if ((i10 & 1024) != 0) {
            z11 = aVar.f119842k;
        }
        String str9 = str8;
        boolean z12 = z11;
        PushSubConfig pushSubConfig2 = pushSubConfig;
        boolean z13 = z10;
        String str10 = str6;
        String str11 = str7;
        String str12 = str5;
        String str13 = str3;
        return aVar.l(str, str2, str13, str4, str12, str10, str11, pushSubConfig2, z13, str9, z12);
    }

    public final void A(@l String str) {
        Intrinsics.p(str, "<set-?>");
        this.f119841j = str;
    }

    public final void B(@l String str) {
        Intrinsics.p(str, "<set-?>");
        this.f119836e = str;
    }

    public final void C(@l String str) {
        Intrinsics.p(str, "<set-?>");
        this.f119838g = str;
    }

    public final void D(@l String str) {
        Intrinsics.p(str, "<set-?>");
        this.f119835d = str;
    }

    public final void E(boolean z10) {
        this.f119842k = z10;
    }

    public final void F(@l String str) {
        Intrinsics.p(str, "<set-?>");
        this.f119837f = str;
    }

    public final void G(@m String str) {
        this.f119832a = str;
    }

    public final void H(@l String str) {
        Intrinsics.p(str, "<set-?>");
        this.f119833b = str;
    }

    public final void I(@l PushSubConfig pushSubConfig) {
        Intrinsics.p(pushSubConfig, "<set-?>");
        this.f119839h = pushSubConfig;
    }

    @m
    public final String a() {
        return this.f119832a;
    }

    @l
    public final String b() {
        return this.f119841j;
    }

    public final boolean c() {
        return this.f119842k;
    }

    @l
    public final String d() {
        return this.f119833b;
    }

    @l
    public final String e() {
        return this.f119834c;
    }

    public boolean equals(@m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.g(this.f119832a, aVar.f119832a) && Intrinsics.g(this.f119833b, aVar.f119833b) && Intrinsics.g(this.f119834c, aVar.f119834c) && Intrinsics.g(this.f119835d, aVar.f119835d) && Intrinsics.g(this.f119836e, aVar.f119836e) && Intrinsics.g(this.f119837f, aVar.f119837f) && Intrinsics.g(this.f119838g, aVar.f119838g) && Intrinsics.g(this.f119839h, aVar.f119839h) && this.f119840i == aVar.f119840i && Intrinsics.g(this.f119841j, aVar.f119841j) && this.f119842k == aVar.f119842k;
    }

    @l
    public final String f() {
        return this.f119835d;
    }

    @l
    public final String g() {
        return this.f119836e;
    }

    @l
    public final String h() {
        return this.f119837f;
    }

    public int hashCode() {
        String str = this.f119832a;
        return Boolean.hashCode(this.f119842k) + k0.a(this.f119841j, y2.a(this.f119840i, (this.f119839h.hashCode() + k0.a(this.f119838g, k0.a(this.f119837f, k0.a(this.f119836e, k0.a(this.f119835d, k0.a(this.f119834c, k0.a(this.f119833b, (str == null ? 0 : str.hashCode()) * 31, 31), 31), 31), 31), 31), 31)) * 31, 31), 31);
    }

    @l
    public final String i() {
        return this.f119838g;
    }

    @l
    public final PushSubConfig j() {
        return this.f119839h;
    }

    public final boolean k() {
        return this.f119840i;
    }

    @l
    public final a l(@m String str, @l String nickname, @l String accountId, @l String deviceId, @l String channelToken, @l String logicKey, @l String dataUrl, @l PushSubConfig pushConfig, boolean z10, @l String avatarUrl, boolean z11) {
        Intrinsics.p(nickname, "nickname");
        Intrinsics.p(accountId, "accountId");
        Intrinsics.p(deviceId, "deviceId");
        Intrinsics.p(channelToken, "channelToken");
        Intrinsics.p(logicKey, "logicKey");
        Intrinsics.p(dataUrl, "dataUrl");
        Intrinsics.p(pushConfig, "pushConfig");
        Intrinsics.p(avatarUrl, "avatarUrl");
        return new a(str, nickname, accountId, deviceId, channelToken, logicKey, dataUrl, pushConfig, z10, avatarUrl, z11);
    }

    @l
    public final String n() {
        return this.f119834c;
    }

    @l
    public final String o() {
        return this.f119841j;
    }

    @l
    public final String p() {
        return this.f119836e;
    }

    @l
    public final String q() {
        return this.f119838g;
    }

    @l
    public final String r() {
        return this.f119835d;
    }

    public final boolean s() {
        return this.f119842k;
    }

    @l
    public final String t() {
        return this.f119837f;
    }

    @l
    public String toString() {
        String str = this.f119832a;
        String str2 = this.f119833b;
        String str3 = this.f119834c;
        String str4 = this.f119835d;
        String str5 = this.f119836e;
        String str6 = this.f119837f;
        String str7 = this.f119838g;
        PushSubConfig pushSubConfig = this.f119839h;
        boolean z10 = this.f119840i;
        String str8 = this.f119841j;
        boolean z11 = this.f119842k;
        StringBuilder sbA = b.a("AirDroidAccountDao(mail=", str, ", nickname=", str2, ", accountId=");
        p.a(sbA, str3, ", deviceId=", str4, ", channelToken=");
        p.a(sbA, str5, ", logicKey=", str6, ", dataUrl=");
        sbA.append(str7);
        sbA.append(", pushConfig=");
        sbA.append(pushSubConfig);
        sbA.append(", isAccountBound=");
        sbA.append(z10);
        sbA.append(", avatarUrl=");
        sbA.append(str8);
        sbA.append(", hasParentOpenedAfterFirstBind=");
        return h.a(sbA, z11, ")");
    }

    @m
    public final String u() {
        return this.f119832a;
    }

    @l
    public final String v() {
        return this.f119833b;
    }

    @l
    public final PushSubConfig w() {
        return this.f119839h;
    }

    public final boolean x() {
        return this.f119840i;
    }

    public final void y(boolean z10) {
        this.f119840i = z10;
    }

    public final void z(@l String str) {
        Intrinsics.p(str, "<set-?>");
        this.f119834c = str;
    }

    public /* synthetic */ a(String str, String str2, String str3, String str4, String str5, String str6, String str7, PushSubConfig pushSubConfig, boolean z10, String str8, boolean z11, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, str5, str6, str7, pushSubConfig, z10, str8, (i10 & 1024) != 0 ? false : z11);
    }
}