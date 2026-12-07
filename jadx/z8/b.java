package z8;

import androidx.compose.animation.y2;
import androidx.compose.foundation.text.modifiers.k0;
import androidx.compose.runtime.internal.y0;
import androidx.constraintlayout.core.dsl.p;
import androidx.room.c1;
import androidx.room.w;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: IMPrivateChat.kt */
/* JADX INFO: loaded from: classes6.dex */
@w(tableName = "im_private_chat")
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001BS\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000eJ\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u000eJ\u0010\u0010\u0012\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u000eJ\u0010\u0010\u0013\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u000eJ\\\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u000eJ\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001d\u001a\u00020\b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u001f\u001a\u0004\b \u0010\u000eR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u001f\u001a\u0004\b!\u0010\u000eR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u001f\u001a\u0004\b\"\u0010\u000eR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u001f\u001a\u0004\b#\u0010\u000eR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u001f\u001a\u0004\b$\u0010\u000eR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0013\u0010%\u001a\u0004\b&\u0010\u0014R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u001f\u001a\u0004\b'\u0010\u000e¨\u0006("}, d2 = {"Lz8/b;", "", "", "chatId", "chatType", "userId", "nickName", "avatar", "", "systemPushEnable", "customData", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V", "a", "()Ljava/lang/String;", "b", "c", "d", "e", "f", "()Z", "g", "h", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)Lz8/b;", "toString", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "k", "l", "p", "n", "j", "Z", "o", "m", "common_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@y0(parameters = 1)
public final class b {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f119916h = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    @c1
    private final String f119917a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @m
    private final String f119918b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @m
    private final String f119919c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @l
    private final String f119920d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @l
    private final String f119921e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f119922f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @m
    private final String f119923g;

    public b() {
        this(null, null, null, null, null, false, null, 127, null);
    }

    public static /* synthetic */ b i(b bVar, String str, String str2, String str3, String str4, String str5, boolean z10, String str6, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = bVar.f119917a;
        }
        if ((i10 & 2) != 0) {
            str2 = bVar.f119918b;
        }
        if ((i10 & 4) != 0) {
            str3 = bVar.f119919c;
        }
        if ((i10 & 8) != 0) {
            str4 = bVar.f119920d;
        }
        if ((i10 & 16) != 0) {
            str5 = bVar.f119921e;
        }
        if ((i10 & 32) != 0) {
            z10 = bVar.f119922f;
        }
        if ((i10 & 64) != 0) {
            str6 = bVar.f119923g;
        }
        boolean z11 = z10;
        String str7 = str6;
        String str8 = str5;
        String str9 = str3;
        return bVar.h(str, str2, str9, str4, str8, z11, str7);
    }

    @l
    public final String a() {
        return this.f119917a;
    }

    @m
    public final String b() {
        return this.f119918b;
    }

    @m
    public final String c() {
        return this.f119919c;
    }

    @l
    public final String d() {
        return this.f119920d;
    }

    @l
    public final String e() {
        return this.f119921e;
    }

    public boolean equals(@m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.g(this.f119917a, bVar.f119917a) && Intrinsics.g(this.f119918b, bVar.f119918b) && Intrinsics.g(this.f119919c, bVar.f119919c) && Intrinsics.g(this.f119920d, bVar.f119920d) && Intrinsics.g(this.f119921e, bVar.f119921e) && this.f119922f == bVar.f119922f && Intrinsics.g(this.f119923g, bVar.f119923g);
    }

    public final boolean f() {
        return this.f119922f;
    }

    @m
    public final String g() {
        return this.f119923g;
    }

    @l
    public final b h(@l String chatId, @m String str, @m String str2, @l String nickName, @l String avatar, boolean z10, @m String str3) {
        Intrinsics.p(chatId, "chatId");
        Intrinsics.p(nickName, "nickName");
        Intrinsics.p(avatar, "avatar");
        return new b(chatId, str, str2, nickName, avatar, z10, str3);
    }

    public int hashCode() {
        int iHashCode = this.f119917a.hashCode() * 31;
        String str = this.f119918b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f119919c;
        int iA = y2.a(this.f119922f, k0.a(this.f119921e, k0.a(this.f119920d, (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31, 31), 31), 31);
        String str3 = this.f119923g;
        return iA + (str3 != null ? str3.hashCode() : 0);
    }

    @l
    public final String j() {
        return this.f119921e;
    }

    @l
    public final String k() {
        return this.f119917a;
    }

    @m
    public final String l() {
        return this.f119918b;
    }

    @m
    public final String m() {
        return this.f119923g;
    }

    @l
    public final String n() {
        return this.f119920d;
    }

    public final boolean o() {
        return this.f119922f;
    }

    @m
    public final String p() {
        return this.f119919c;
    }

    @l
    public String toString() {
        String str = this.f119917a;
        String str2 = this.f119918b;
        String str3 = this.f119919c;
        String str4 = this.f119920d;
        String str5 = this.f119921e;
        boolean z10 = this.f119922f;
        String str6 = this.f119923g;
        StringBuilder sbA = androidx.constraintlayout.core.parser.b.a("IMPrivateChat(chatId=", str, ", chatType=", str2, ", userId=");
        p.a(sbA, str3, ", nickName=", str4, ", avatar=");
        sbA.append(str5);
        sbA.append(", systemPushEnable=");
        sbA.append(z10);
        sbA.append(", customData=");
        return android.support.v4.media.c.a(sbA, str6, ")");
    }

    public b(@l String chatId, @m String str, @m String str2, @l String nickName, @l String avatar, boolean z10, @m String str3) {
        Intrinsics.p(chatId, "chatId");
        Intrinsics.p(nickName, "nickName");
        Intrinsics.p(avatar, "avatar");
        this.f119917a = chatId;
        this.f119918b = str;
        this.f119919c = str2;
        this.f119920d = nickName;
        this.f119921e = avatar;
        this.f119922f = z10;
        this.f119923g = str3;
    }

    public /* synthetic */ b(String str, String str2, String str3, String str4, String str5, boolean z10, String str6, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? "" : str4, (i10 & 16) != 0 ? "" : str5, (i10 & 32) != 0 ? false : z10, (i10 & 64) != 0 ? null : str6);
    }
}