package z8;

import androidx.compose.animation.core.r1;
import androidx.compose.foundation.text.modifiers.k0;
import androidx.compose.runtime.internal.y0;
import androidx.constraintlayout.core.dsl.p;
import androidx.room.c1;
import androidx.room.w;
import com.sand.airdroidkid.common.base.t1;
import com.sand.airdroidkid.common.configs.log.e;
import com.sand.airdroidkid.common.requests.UserRelationHttpHandlerData;
import com.sand.common.Jsoner;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: IMGroup.kt */
/* JADX INFO: loaded from: classes6.dex */
@w(tableName = "im_group")
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001Bm\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0013\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0014J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0014J\u0010\u0010\u0017\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0014J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0014J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0014J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0014J\u0010\u0010\u001b\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u0014Jv\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b \u0010\u0014J\u0010\u0010!\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b!\u0010\u001cJ\u001a\u0010$\u001a\u00020#2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b$\u0010%R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010&\u001a\u0004\b'\u0010\u0014R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010&\u001a\u0004\b(\u0010\u0014R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010&\u001a\u0004\b)\u0010\u0014R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010&\u001a\u0004\b*\u0010\u0014R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010&\u001a\u0004\b+\u0010\u0014R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010&\u001a\u0004\b,\u0010\u0014R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010&\u001a\u0004\b-\u0010\u0014R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u001b\u0010.\u001a\u0004\b/\u0010\u001cR\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010&\u001a\u0004\b0\u0010\u0014¨\u00061"}, d2 = {"Lz8/a;", "", "", "chatId", "chatType", "groupId", "nickName", "avatar", "ownerId", "customData", "", "memberCount", "groupFriendListInfoJsonString", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)V", "", "Lcom/sand/airdroidkid/common/requests/UserRelationHttpHandlerData$Friend;", "p", "()Ljava/util/List;", "a", "()Ljava/lang/String;", "b", "c", "d", "e", "f", "g", "h", "()I", "i", "j", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lz8/a;", "toString", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "m", "n", "r", "t", "l", "u", "o", "I", "s", "q", "common_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@y0(parameters = 1)
public final class a {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f119906j = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    @c1
    private final String f119907a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @m
    private final String f119908b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @m
    private final String f119909c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @l
    private final String f119910d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @m
    private final String f119911e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @m
    private final String f119912f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @m
    private final String f119913g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f119914h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @m
    private final String f119915i;

    public a() {
        this(null, null, null, null, null, null, null, 0, null, 511, null);
    }

    public static /* synthetic */ a k(a aVar, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i10, String str8, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = aVar.f119907a;
        }
        if ((i11 & 2) != 0) {
            str2 = aVar.f119908b;
        }
        if ((i11 & 4) != 0) {
            str3 = aVar.f119909c;
        }
        if ((i11 & 8) != 0) {
            str4 = aVar.f119910d;
        }
        if ((i11 & 16) != 0) {
            str5 = aVar.f119911e;
        }
        if ((i11 & 32) != 0) {
            str6 = aVar.f119912f;
        }
        if ((i11 & 64) != 0) {
            str7 = aVar.f119913g;
        }
        if ((i11 & 128) != 0) {
            i10 = aVar.f119914h;
        }
        if ((i11 & 256) != 0) {
            str8 = aVar.f119915i;
        }
        int i12 = i10;
        String str9 = str8;
        String str10 = str6;
        String str11 = str7;
        String str12 = str5;
        String str13 = str3;
        return aVar.j(str, str2, str13, str4, str12, str10, str11, i12, str9);
    }

    @l
    public final String a() {
        return this.f119907a;
    }

    @m
    public final String b() {
        return this.f119908b;
    }

    @m
    public final String c() {
        return this.f119909c;
    }

    @l
    public final String d() {
        return this.f119910d;
    }

    @m
    public final String e() {
        return this.f119911e;
    }

    public boolean equals(@m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.g(this.f119907a, aVar.f119907a) && Intrinsics.g(this.f119908b, aVar.f119908b) && Intrinsics.g(this.f119909c, aVar.f119909c) && Intrinsics.g(this.f119910d, aVar.f119910d) && Intrinsics.g(this.f119911e, aVar.f119911e) && Intrinsics.g(this.f119912f, aVar.f119912f) && Intrinsics.g(this.f119913g, aVar.f119913g) && this.f119914h == aVar.f119914h && Intrinsics.g(this.f119915i, aVar.f119915i);
    }

    @m
    public final String f() {
        return this.f119912f;
    }

    @m
    public final String g() {
        return this.f119913g;
    }

    public final int h() {
        return this.f119914h;
    }

    public int hashCode() {
        int iHashCode = this.f119907a.hashCode() * 31;
        String str = this.f119908b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f119909c;
        int iA = k0.a(this.f119910d, (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31, 31);
        String str3 = this.f119911e;
        int iHashCode3 = (iA + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f119912f;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f119913g;
        int iA2 = r1.a(this.f119914h, (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31, 31);
        String str6 = this.f119915i;
        return iA2 + (str6 != null ? str6.hashCode() : 0);
    }

    @m
    public final String i() {
        return this.f119915i;
    }

    @l
    public final a j(@l String chatId, @m String str, @m String str2, @l String nickName, @m String str3, @m String str4, @m String str5, int i10, @m String str6) {
        Intrinsics.p(chatId, "chatId");
        Intrinsics.p(nickName, "nickName");
        return new a(chatId, str, str2, nickName, str3, str4, str5, i10, str6);
    }

    @m
    public final String l() {
        return this.f119911e;
    }

    @l
    public final String m() {
        return this.f119907a;
    }

    @m
    public final String n() {
        return this.f119908b;
    }

    @m
    public final String o() {
        return this.f119913g;
    }

    @l
    public final List<UserRelationHttpHandlerData.Friend> p() {
        try {
            return ((com.sand.airdroidkid.common.im.k0) Jsoner.getInstance().fromJson(this.f119915i, com.sand.airdroidkid.common.im.k0.class)).d();
        } catch (Exception e10) {
            t1.a("getGroupFriendListInfo(), json parse error. return empty group friend info, ", e10, e.c.f("IMGroup"));
            return EmptyList.f107855a;
        }
    }

    @m
    public final String q() {
        return this.f119915i;
    }

    @m
    public final String r() {
        return this.f119909c;
    }

    public final int s() {
        return this.f119914h;
    }

    @l
    public final String t() {
        return this.f119910d;
    }

    @l
    public String toString() {
        String str = this.f119907a;
        String str2 = this.f119908b;
        String str3 = this.f119909c;
        String str4 = this.f119910d;
        String str5 = this.f119911e;
        String str6 = this.f119912f;
        String str7 = this.f119913g;
        int i10 = this.f119914h;
        String str8 = this.f119915i;
        StringBuilder sbA = androidx.constraintlayout.core.parser.b.a("IMGroup(chatId=", str, ", chatType=", str2, ", groupId=");
        p.a(sbA, str3, ", nickName=", str4, ", avatar=");
        p.a(sbA, str5, ", ownerId=", str6, ", customData=");
        androidx.compose.runtime.composer.gapbuffer.changelist.l.a(sbA, str7, ", memberCount=", i10, ", groupFriendListInfoJsonString=");
        return android.support.v4.media.c.a(sbA, str8, ")");
    }

    @m
    public final String u() {
        return this.f119912f;
    }

    public a(@l String chatId, @m String str, @m String str2, @l String nickName, @m String str3, @m String str4, @m String str5, int i10, @m String str6) {
        Intrinsics.p(chatId, "chatId");
        Intrinsics.p(nickName, "nickName");
        this.f119907a = chatId;
        this.f119908b = str;
        this.f119909c = str2;
        this.f119910d = nickName;
        this.f119911e = str3;
        this.f119912f = str4;
        this.f119913g = str5;
        this.f119914h = i10;
        this.f119915i = str6;
    }

    public /* synthetic */ a(String str, String str2, String str3, String str4, String str5, String str6, String str7, int i10, String str8, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? "" : str, (i11 & 2) != 0 ? null : str2, (i11 & 4) != 0 ? null : str3, (i11 & 8) != 0 ? "" : str4, (i11 & 16) != 0 ? null : str5, (i11 & 32) != 0 ? null : str6, (i11 & 64) != 0 ? null : str7, (i11 & 128) != 0 ? 0 : i10, (i11 & 256) != 0 ? null : str8);
    }
}