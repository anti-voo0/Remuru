package com.qiniu.android.common;

import com.qiniu.android.common.f;
import com.qiniu.android.storage.t;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: FixedZone.java */
/* JADX INFO: loaded from: classes5.dex */
public final class e extends f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Deprecated
    public static final f f93533b = new e(new String[]{"upload.qiniup.com", "up.qiniup.com"}, new String[]{"upload.qbox.me", "up.qbox.me"}, "z0");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Deprecated
    public static final f f93534c = new e(new String[]{"upload-cn-east-2.qiniup.com", "up-cn-east-2.qiniup.com"}, null, "cn-east-2");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Deprecated
    public static final f f93535d = new e(new String[]{"upload-z1.qiniup.com", "up-z1.qiniup.com"}, new String[]{"upload-z1.qbox.me", "up-z1.qbox.me"}, "z1");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Deprecated
    public static final f f93536e = new e(new String[]{"upload-z2.qiniup.com", "up-z2.qiniup.com"}, new String[]{"upload-z2.qbox.me", "up-z2.qbox.me"}, "z2");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Deprecated
    public static final f f93537f = new e(new String[]{"upload-na0.qiniup.com", "up-na0.qiniup.com"}, new String[]{"upload-na0.qbox.me", "up-na0.qbox.me"}, "na0");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Deprecated
    public static final f f93538g = new e(new String[]{"upload-as0.qiniup.com", "up-as0.qiniup.com"}, new String[]{"upload-as0.qbox.me", "up-as0.qbox.me"}, "as0");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private h f93539a;

    public e(g gVar) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(gVar);
        this.f93539a = new h(arrayList, false);
    }

    public static e d(e[] eVarArr) {
        ArrayList<g> arrayList;
        if (eVarArr == null || eVarArr.length == 0) {
            return null;
        }
        ArrayList arrayList2 = new ArrayList();
        for (e eVar : eVarArr) {
            h hVar = eVar.f93539a;
            if (hVar != null && (arrayList = hVar.f93558b) != null) {
                arrayList2.addAll(arrayList);
            }
        }
        return new e(new h(arrayList2, true));
    }

    public static e e(String str) {
        return new e(new String[]{android.support.v4.media.d.a("upload-", str, ".qiniup.com"), android.support.v4.media.d.a("up-", str, ".qiniup.com")}, new String[0], str);
    }

    private h f(String[] strArr, String[] strArr2, String str) {
        return g(null, strArr, strArr2, str);
    }

    private h g(String[] strArr, String[] strArr2, String[] strArr3, String str) {
        if ((strArr == null || strArr.length == 0) && (strArr2 == null || strArr2.length == 0)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        if (strArr != null && strArr.length > 0) {
            arrayList = new ArrayList(Arrays.asList(strArr));
        }
        if (strArr2 != null && strArr2.length > 0) {
            arrayList2 = new ArrayList(Arrays.asList(strArr2));
        }
        if (strArr3 != null && strArr3.length > 0) {
            arrayList3 = new ArrayList(Arrays.asList(strArr3));
        }
        g gVarD = g.d(arrayList, arrayList2, arrayList3, str);
        if (gVarD == null) {
            return null;
        }
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add(gVarD);
        return new h(arrayList4, false);
    }

    @Deprecated
    public static e h() {
        e eVarD = d(new e[]{(e) f93533b, (e) f93534c, (e) f93535d, (e) f93536e, (e) f93537f, (e) f93538g});
        if (eVarD != null) {
            eVarD.f93539a.f();
        }
        return eVarD;
    }

    @Override // com.qiniu.android.common.f
    public h a(t tVar) {
        return this.f93539a;
    }

    @Override // com.qiniu.android.common.f
    public void b(t tVar, f.a aVar) {
        if (aVar != null) {
            aVar.a(0, null, null);
        }
    }

    @Override // com.qiniu.android.common.f
    public void c(com.qiniu.android.storage.c cVar, t tVar, f.b bVar) {
        if (bVar != null) {
            bVar.a(com.qiniu.android.http.e.G(), null, this.f93539a);
        }
    }

    public e(h hVar) {
        this.f93539a = hVar;
    }

    private e(String[] strArr, String[] strArr2, String str) {
        this.f93539a = g(null, strArr, strArr2, str);
    }

    public e(String[] strArr, String[] strArr2, String[] strArr3, String str) {
        this.f93539a = g(strArr, strArr2, strArr3, str);
    }

    public e(String[] strArr) {
        this(strArr, null, null);
    }

    public e(String[] strArr, String str) {
        this(strArr, null, str);
    }
}