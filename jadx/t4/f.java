package t4;

import com.amap.api.services.core.AMapException;
import com.amap.api.services.geocoder.GeocodeAddress;
import com.amap.api.services.geocoder.RegeocodeAddress;
import com.amap.api.services.geocoder.c;
import java.util.List;

/* JADX INFO: compiled from: IGeocodeSearch.java */
/* JADX INFO: loaded from: classes3.dex */
public interface f {
    RegeocodeAddress a(com.amap.api.services.geocoder.d dVar) throws AMapException;

    List<GeocodeAddress> b(com.amap.api.services.geocoder.a aVar) throws AMapException;

    void c(com.amap.api.services.geocoder.a aVar);

    void d(com.amap.api.services.geocoder.d dVar);

    void e(c.a aVar);
}