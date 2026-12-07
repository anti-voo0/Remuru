package t4;

import com.amap.api.services.core.AMapException;
import com.amap.api.services.district.DistrictResult;
import com.amap.api.services.district.DistrictSearchQuery;
import com.amap.api.services.district.a;

/* JADX INFO: compiled from: IDistrictSearch.java */
/* JADX INFO: loaded from: classes3.dex */
public interface e {
    DistrictSearchQuery a();

    void b(a.InterfaceC0716a interfaceC0716a);

    void c(DistrictSearchQuery districtSearchQuery);

    DistrictResult d() throws AMapException;

    void e();

    void f();
}