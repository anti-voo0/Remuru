package t4;

import com.amap.api.services.core.AMapException;
import com.amap.api.services.route.DistanceResult;
import com.amap.api.services.route.DistanceSearch;

/* JADX INFO: compiled from: IDistanceSearch.java */
/* JADX INFO: loaded from: classes3.dex */
public interface d {
    void a(DistanceSearch.DistanceQuery distanceQuery);

    DistanceResult b(DistanceSearch.DistanceQuery distanceQuery) throws AMapException;

    void c(DistanceSearch.a aVar);
}