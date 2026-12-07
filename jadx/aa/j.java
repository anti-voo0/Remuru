package aa;

import com.sand.airdroidkids.requests.response.KidGetHotDomainsHttpData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: KidDomainCategoryMapEntity.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/sand/airdroidkids/requests/response/KidGetHotDomainsHttpData$HotDomain;", "Laa/i;", "a", "(Lcom/sand/airdroidkids/requests/response/KidGetHotDomainsHttpData$HotDomain;)Laa/i;", "AirDroid_Kids_1.8.7.0_intlRelease"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class j {
    @qd.l
    public static final i a(@qd.l KidGetHotDomainsHttpData.HotDomain hotDomain) {
        Intrinsics.p(hotDomain, "<this>");
        String hash = hotDomain.getHash();
        if (hash == null) {
            hash = "";
        }
        String domain = hotDomain.getDomain();
        if (domain == null) {
            domain = "";
        }
        String category = hotDomain.getCategory();
        if (category == null) {
            category = "";
        }
        String categoryIn = hotDomain.getCategoryIn();
        return new i(hash, domain, category, categoryIn != null ? categoryIn : "");
    }
}