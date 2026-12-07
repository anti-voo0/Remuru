package f9;

import androidx.compose.foundation.text.modifiers.k0;
import androidx.compose.runtime.internal.y0;
import androidx.constraintlayout.core.parser.b;
import androidx.fragment.app.c;
import com.google.gson.annotations.SerializedName;
import com.sand.common.Jsonable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: PrivacyUrlConfig.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\nJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\nJ8\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\nJ\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0019\u001a\u0004\b\u001b\u0010\nR\u001a\u0010\u0005\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0019\u001a\u0004\b\u001c\u0010\nR\u001a\u0010\u0006\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0019\u001a\u0004\b\u001d\u0010\n¨\u0006\u001e"}, d2 = {"Lf9/a;", "Lcom/sand/common/Jsonable;", "", "userTerms", "privacyPolicy", "kidPrivacyPolicy", "aiAnalysisAgreement", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lf9/a;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getUserTerms", "getPrivacyPolicy", "getKidPrivacyPolicy", "getAiAnalysisAgreement", "common_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@y0(parameters = 0)
public final class a extends Jsonable {
    public static final int $stable = 8;

    @SerializedName("ai_analysis_agreement")
    @l
    private final String aiAnalysisAgreement;

    @SerializedName("kid_privacy_policy")
    @l
    private final String kidPrivacyPolicy;

    @SerializedName("privacy_policy")
    @l
    private final String privacyPolicy;

    @SerializedName("user_terms")
    @l
    private final String userTerms;

    public a() {
        this(null, null, null, null, 15, null);
    }

    public static /* synthetic */ a copy$default(a aVar, String str, String str2, String str3, String str4, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = aVar.userTerms;
        }
        if ((i10 & 2) != 0) {
            str2 = aVar.privacyPolicy;
        }
        if ((i10 & 4) != 0) {
            str3 = aVar.kidPrivacyPolicy;
        }
        if ((i10 & 8) != 0) {
            str4 = aVar.aiAnalysisAgreement;
        }
        return aVar.copy(str, str2, str3, str4);
    }

    @l
    public final String component1() {
        return this.userTerms;
    }

    @l
    public final String component2() {
        return this.privacyPolicy;
    }

    @l
    public final String component3() {
        return this.kidPrivacyPolicy;
    }

    @l
    public final String component4() {
        return this.aiAnalysisAgreement;
    }

    @l
    public final a copy(@l String userTerms, @l String privacyPolicy, @l String kidPrivacyPolicy, @l String aiAnalysisAgreement) {
        Intrinsics.p(userTerms, "userTerms");
        Intrinsics.p(privacyPolicy, "privacyPolicy");
        Intrinsics.p(kidPrivacyPolicy, "kidPrivacyPolicy");
        Intrinsics.p(aiAnalysisAgreement, "aiAnalysisAgreement");
        return new a(userTerms, privacyPolicy, kidPrivacyPolicy, aiAnalysisAgreement);
    }

    public boolean equals(@m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.g(this.userTerms, aVar.userTerms) && Intrinsics.g(this.privacyPolicy, aVar.privacyPolicy) && Intrinsics.g(this.kidPrivacyPolicy, aVar.kidPrivacyPolicy) && Intrinsics.g(this.aiAnalysisAgreement, aVar.aiAnalysisAgreement);
    }

    @l
    public final String getAiAnalysisAgreement() {
        return this.aiAnalysisAgreement;
    }

    @l
    public final String getKidPrivacyPolicy() {
        return this.kidPrivacyPolicy;
    }

    @l
    public final String getPrivacyPolicy() {
        return this.privacyPolicy;
    }

    @l
    public final String getUserTerms() {
        return this.userTerms;
    }

    public int hashCode() {
        return this.aiAnalysisAgreement.hashCode() + k0.a(this.kidPrivacyPolicy, k0.a(this.privacyPolicy, this.userTerms.hashCode() * 31, 31), 31);
    }

    @l
    public String toString() {
        String str = this.userTerms;
        String str2 = this.privacyPolicy;
        return c.a(b.a("PrivacyUrlConfig(userTerms=", str, ", privacyPolicy=", str2, ", kidPrivacyPolicy="), this.kidPrivacyPolicy, ", aiAnalysisAgreement=", this.aiAnalysisAgreement, ")");
    }

    public a(@l String userTerms, @l String privacyPolicy, @l String kidPrivacyPolicy, @l String aiAnalysisAgreement) {
        Intrinsics.p(userTerms, "userTerms");
        Intrinsics.p(privacyPolicy, "privacyPolicy");
        Intrinsics.p(kidPrivacyPolicy, "kidPrivacyPolicy");
        Intrinsics.p(aiAnalysisAgreement, "aiAnalysisAgreement");
        this.userTerms = userTerms;
        this.privacyPolicy = privacyPolicy;
        this.kidPrivacyPolicy = kidPrivacyPolicy;
        this.aiAnalysisAgreement = aiAnalysisAgreement;
    }

    public /* synthetic */ a(String str, String str2, String str3, String str4, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? "" : str2, (i10 & 4) != 0 ? "" : str3, (i10 & 8) != 0 ? "" : str4);
    }
}