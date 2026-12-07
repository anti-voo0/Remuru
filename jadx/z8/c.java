package z8;

import androidx.compose.foundation.text.modifiers.k0;
import androidx.compose.runtime.internal.y0;
import androidx.room.c1;
import androidx.room.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: IMUserInfoCache.kt */
/* JADX INFO: loaded from: classes6.dex */
@w(tableName = "im_user_info_cache")
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\tJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\tJ.\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\tJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0016\u001a\u0004\b\u0017\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u0016\u001a\u0004\b\u0018\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0016\u001a\u0004\b\u0019\u0010\t¨\u0006\u001a"}, d2 = {"Lz8/c;", "", "", "userId", "nickName", "avatar", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "a", "()Ljava/lang/String;", "b", "c", "d", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lz8/c;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "h", "g", "f", "common_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@y0(parameters = 1)
public final class c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f119924d = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    @c1
    private final String f119925a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @l
    private final String f119926b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @l
    private final String f119927c;

    public c(@l String userId, @l String nickName, @l String avatar) {
        Intrinsics.p(userId, "userId");
        Intrinsics.p(nickName, "nickName");
        Intrinsics.p(avatar, "avatar");
        this.f119925a = userId;
        this.f119926b = nickName;
        this.f119927c = avatar;
    }

    public static /* synthetic */ c e(c cVar, String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = cVar.f119925a;
        }
        if ((i10 & 2) != 0) {
            str2 = cVar.f119926b;
        }
        if ((i10 & 4) != 0) {
            str3 = cVar.f119927c;
        }
        return cVar.d(str, str2, str3);
    }

    @l
    public final String a() {
        return this.f119925a;
    }

    @l
    public final String b() {
        return this.f119926b;
    }

    @l
    public final String c() {
        return this.f119927c;
    }

    @l
    public final c d(@l String userId, @l String nickName, @l String avatar) {
        Intrinsics.p(userId, "userId");
        Intrinsics.p(nickName, "nickName");
        Intrinsics.p(avatar, "avatar");
        return new c(userId, nickName, avatar);
    }

    public boolean equals(@m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.g(this.f119925a, cVar.f119925a) && Intrinsics.g(this.f119926b, cVar.f119926b) && Intrinsics.g(this.f119927c, cVar.f119927c);
    }

    @l
    public final String f() {
        return this.f119927c;
    }

    @l
    public final String g() {
        return this.f119926b;
    }

    @l
    public final String h() {
        return this.f119925a;
    }

    public int hashCode() {
        return this.f119927c.hashCode() + k0.a(this.f119926b, this.f119925a.hashCode() * 31, 31);
    }

    @l
    public String toString() {
        String str = this.f119925a;
        String str2 = this.f119926b;
        return android.support.v4.media.c.a(androidx.constraintlayout.core.parser.b.a("IMUserInfoCache(userId=", str, ", nickName=", str2, ", avatar="), this.f119927c, ")");
    }
}