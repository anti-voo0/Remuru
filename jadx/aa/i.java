package aa;

import androidx.compose.foundation.text.modifiers.k0;
import androidx.compose.runtime.internal.y0;
import androidx.room.c1;
import androidx.room.w;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: KidDomainCategoryMapEntity.kt */
/* JADX INFO: loaded from: classes6.dex */
@w(tableName = "DomainCategoryMap")
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0013\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0013\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00020\t¢\u0006\u0004\b\f\u0010\u000bJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000eJ\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u000eJ8\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u000eJ\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u001c\u001a\u0004\b\u001d\u0010\u000eR\u001a\u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u001c\u001a\u0004\b\u001e\u0010\u000eR\u001a\u0010\u0005\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u001c\u001a\u0004\b\u001f\u0010\u000eR\u001a\u0010\u0006\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u001c\u001a\u0004\b \u0010\u000e¨\u0006!"}, d2 = {"Laa/i;", "", "", "hash", "domain", "category", "categoryIn", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "j", "()Ljava/util/List;", "i", "a", "()Ljava/lang/String;", "b", "c", "d", "e", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Laa/i;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "l", "k", "g", "h", "AirDroid_Kids_1.8.7.0_intlRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
@y0(parameters = 1)
@SourceDebugExtension({"SMAP\nKidDomainCategoryMapEntity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KidDomainCategoryMapEntity.kt\ncom/sand/airdroidkid/database/room/entity/KidDomainCategoryMapEntity\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,43:1\n1#2:44\n*E\n"})
public final class i {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f186e = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    @c1
    @androidx.room.j(name = "Hash")
    private final String f187a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    @androidx.room.j(name = "Domain")
    private final String f188b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    @androidx.room.j(name = "Category")
    private final String f189c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    @androidx.room.j(name = "CategoryIn")
    private final String f190d;

    public i(@qd.l String hash, @qd.l String domain, @qd.l String category, @qd.l String categoryIn) {
        Intrinsics.p(hash, "hash");
        Intrinsics.p(domain, "domain");
        Intrinsics.p(category, "category");
        Intrinsics.p(categoryIn, "categoryIn");
        this.f187a = hash;
        this.f188b = domain;
        this.f189c = category;
        this.f190d = categoryIn;
    }

    public static /* synthetic */ i f(i iVar, String str, String str2, String str3, String str4, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = iVar.f187a;
        }
        if ((i10 & 2) != 0) {
            str2 = iVar.f188b;
        }
        if ((i10 & 4) != 0) {
            str3 = iVar.f189c;
        }
        if ((i10 & 8) != 0) {
            str4 = iVar.f190d;
        }
        return iVar.e(str, str2, str3, str4);
    }

    @qd.l
    public final String a() {
        return this.f187a;
    }

    @qd.l
    public final String b() {
        return this.f188b;
    }

    @qd.l
    public final String c() {
        return this.f189c;
    }

    @qd.l
    public final String d() {
        return this.f190d;
    }

    @qd.l
    public final i e(@qd.l String hash, @qd.l String domain, @qd.l String category, @qd.l String categoryIn) {
        Intrinsics.p(hash, "hash");
        Intrinsics.p(domain, "domain");
        Intrinsics.p(category, "category");
        Intrinsics.p(categoryIn, "categoryIn");
        return new i(hash, domain, category, categoryIn);
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return Intrinsics.g(this.f187a, iVar.f187a) && Intrinsics.g(this.f188b, iVar.f188b) && Intrinsics.g(this.f189c, iVar.f189c) && Intrinsics.g(this.f190d, iVar.f190d);
    }

    @qd.l
    public final String g() {
        return this.f189c;
    }

    @qd.l
    public final String h() {
        return this.f190d;
    }

    public int hashCode() {
        return this.f190d.hashCode() + k0.a(this.f189c, k0.a(this.f188b, this.f187a.hashCode() * 31, 31), 31);
    }

    @qd.l
    public final List<String> i() {
        try {
            String str = this.f190d;
            if (str.length() <= 0) {
                str = null;
            }
            String str2 = str;
            return str2 != null ? StringsKt.o5(str2, new String[]{","}, false, 0, 6, null) : EmptyList.f107855a;
        } catch (Exception unused) {
            return EmptyList.f107855a;
        }
    }

    @qd.l
    public final List<String> j() {
        try {
            String str = this.f189c;
            if (str.length() <= 0) {
                str = null;
            }
            String str2 = str;
            return str2 != null ? StringsKt.o5(str2, new String[]{","}, false, 0, 6, null) : EmptyList.f107855a;
        } catch (Exception unused) {
            return EmptyList.f107855a;
        }
    }

    @qd.l
    public final String k() {
        return this.f188b;
    }

    @qd.l
    public final String l() {
        return this.f187a;
    }

    @qd.l
    public String toString() {
        String str = this.f187a;
        String str2 = this.f188b;
        return androidx.fragment.app.c.a(androidx.constraintlayout.core.parser.b.a("KidDomainCategoryMapEntity(hash=", str, ", domain=", str2, ", category="), this.f189c, ", categoryIn=", this.f190d, ")");
    }
}