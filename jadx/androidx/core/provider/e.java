package androidx.core.provider;

import android.content.ContentProviderClient;
import android.content.ContentUris;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.Signature;
import android.content.res.Resources;
import android.database.Cursor;
import android.net.Uri;
import android.os.CancellationSignal;
import android.os.RemoteException;
import android.os.Trace;
import androidx.annotation.m1;
import androidx.annotation.x0;
import androidx.collection.k1;
import androidx.core.provider.h;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: FontProvider.java */
/* JADX INFO: loaded from: classes2.dex */
class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final k1<d, ProviderInfo> f43286a = new k1<>(2);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Comparator<byte[]> f43287b = new androidx.core.provider.d();

    /* JADX INFO: compiled from: FontProvider.java */
    private interface a {
        static a a(Context context, Uri uri) {
            return new c(context, uri);
        }

        Cursor b(Uri uri, String[] strArr, String str, String[] strArr2, String str2, CancellationSignal cancellationSignal);

        void close();
    }

    /* JADX INFO: compiled from: FontProvider.java */
    private static class b implements a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ContentProviderClient f43288a;

        b(Context context, Uri uri) {
            this.f43288a = context.getContentResolver().acquireUnstableContentProviderClient(uri);
        }

        @Override // androidx.core.provider.e.a
        public Cursor b(Uri uri, String[] strArr, String str, String[] strArr2, String str2, CancellationSignal cancellationSignal) {
            ContentProviderClient contentProviderClient = this.f43288a;
            if (contentProviderClient == null) {
                return null;
            }
            try {
                return contentProviderClient.query(uri, strArr, str, strArr2, str2, cancellationSignal);
            } catch (RemoteException unused) {
                return null;
            }
        }

        @Override // androidx.core.provider.e.a
        public void close() {
            ContentProviderClient contentProviderClient = this.f43288a;
            if (contentProviderClient != null) {
                contentProviderClient.release();
            }
        }
    }

    /* JADX INFO: compiled from: FontProvider.java */
    @x0(24)
    private static class c implements a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ContentProviderClient f43289a;

        c(Context context, Uri uri) {
            this.f43289a = context.getContentResolver().acquireUnstableContentProviderClient(uri);
        }

        @Override // androidx.core.provider.e.a
        public Cursor b(Uri uri, String[] strArr, String str, String[] strArr2, String str2, CancellationSignal cancellationSignal) {
            ContentProviderClient contentProviderClient = this.f43289a;
            if (contentProviderClient == null) {
                return null;
            }
            try {
                return contentProviderClient.query(uri, strArr, str, strArr2, str2, cancellationSignal);
            } catch (RemoteException unused) {
                return null;
            }
        }

        @Override // androidx.core.provider.e.a
        public void close() {
            ContentProviderClient contentProviderClient = this.f43289a;
            if (contentProviderClient != null) {
                contentProviderClient.close();
            }
        }
    }

    /* JADX INFO: compiled from: FontProvider.java */
    private static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        String f43290a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        String f43291b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        List<List<byte[]>> f43292c;

        d(String str, String str2, List<List<byte[]>> list) {
            this.f43290a = str;
            this.f43291b = str2;
            this.f43292c = list;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            return Objects.equals(this.f43290a, dVar.f43290a) && Objects.equals(this.f43291b, dVar.f43291b) && Objects.equals(this.f43292c, dVar.f43292c);
        }

        public int hashCode() {
            return Objects.hash(this.f43290a, this.f43291b, this.f43292c);
        }
    }

    private e() {
    }

    public static /* synthetic */ int a(byte[] bArr, byte[] bArr2) {
        if (bArr.length != bArr2.length) {
            return bArr.length - bArr2.length;
        }
        for (int i10 = 0; i10 < bArr.length; i10++) {
            byte b10 = bArr[i10];
            byte b11 = bArr2[i10];
            if (b10 != b11) {
                return b10 - b11;
            }
        }
        return 0;
    }

    @m1
    static void b() {
        f43286a.evictAll();
    }

    private static List<byte[]> c(Signature[] signatureArr) {
        ArrayList arrayList = new ArrayList();
        for (Signature signature : signatureArr) {
            arrayList.add(signature.toByteArray());
        }
        return arrayList;
    }

    private static boolean d(List<byte[]> list, List<byte[]> list2) {
        if (list.size() != list2.size()) {
            return false;
        }
        for (int i10 = 0; i10 < list.size(); i10++) {
            if (!Arrays.equals(list.get(i10), list2.get(i10))) {
                return false;
            }
        }
        return true;
    }

    private static List<List<byte[]>> e(f fVar, Resources resources) {
        return fVar.b() != null ? fVar.b() : androidx.core.content.res.f.c(resources, fVar.c());
    }

    static h.b f(Context context, List<f> list, CancellationSignal cancellationSignal) throws PackageManager.NameNotFoundException {
        androidx.tracing.b.c("FontProvider.getFontFamilyResult");
        try {
            ArrayList arrayList = new ArrayList();
            for (int i10 = 0; i10 < list.size(); i10++) {
                f fVar = list.get(i10);
                ProviderInfo providerInfoG = g(context.getPackageManager(), fVar, context.getResources());
                if (providerInfoG == null) {
                    return new h.b(1, (h.c[]) null);
                }
                arrayList.add(h(context, fVar, providerInfoG.authority, cancellationSignal));
            }
            return new h.b(0, arrayList);
        } finally {
            Trace.endSection();
        }
    }

    @m1
    static ProviderInfo g(PackageManager packageManager, f fVar, Resources resources) throws PackageManager.NameNotFoundException {
        androidx.tracing.b.c("FontProvider.getProvider");
        try {
            List<List<byte[]>> listE = e(fVar, resources);
            d dVar = new d(fVar.f(), fVar.g(), listE);
            ProviderInfo providerInfo = (ProviderInfo) f43286a.get(dVar);
            if (providerInfo != null) {
                return providerInfo;
            }
            String strF = fVar.f();
            ProviderInfo providerInfoResolveContentProvider = packageManager.resolveContentProvider(strF, 0);
            if (providerInfoResolveContentProvider == null) {
                throw new PackageManager.NameNotFoundException("No package found for authority: " + strF);
            }
            if (!providerInfoResolveContentProvider.packageName.equals(fVar.g())) {
                throw new PackageManager.NameNotFoundException("Found content provider " + strF + ", but package was not " + fVar.g());
            }
            List<byte[]> listC = c(packageManager.getPackageInfo(providerInfoResolveContentProvider.packageName, 64).signatures);
            Collections.sort(listC, f43287b);
            for (int i10 = 0; i10 < listE.size(); i10++) {
                ArrayList arrayList = new ArrayList(listE.get(i10));
                Collections.sort(arrayList, f43287b);
                if (d(listC, arrayList)) {
                    f43286a.put(dVar, providerInfoResolveContentProvider);
                    return providerInfoResolveContentProvider;
                }
            }
            Trace.endSection();
            return null;
        } finally {
            Trace.endSection();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r18v1 */
    /* JADX WARN: Type inference failed for: r18v10 */
    /* JADX WARN: Type inference failed for: r18v2, types: [androidx.core.provider.e$c] */
    @m1
    static h.c[] h(Context context, f fVar, String str, CancellationSignal cancellationSignal) {
        ?? r18;
        c cVar;
        c cVar2;
        Uri uriWithAppendedId;
        androidx.tracing.b.c("FontProvider.query");
        try {
            ArrayList arrayList = new ArrayList();
            Uri uriBuild = new Uri.Builder().scheme("content").authority(str).build();
            Uri uriBuild2 = new Uri.Builder().scheme("content").authority(str).appendPath("file").build();
            c cVar3 = new c(context, uriBuild);
            Cursor cursorB = null;
            try {
                String[] strArr = {"_id", "file_id", "font_ttc_index", "font_variation_settings", "font_weight", "font_italic", "result_code"};
                androidx.tracing.b.c("ContentQueryWrapper.query");
                try {
                    try {
                        cursorB = cVar3.b(uriBuild, strArr, "query = ?", new String[]{fVar.h()}, null, cancellationSignal);
                        if (cursorB == null || cursorB.getCount() <= 0) {
                            cVar = cVar3;
                        } else {
                            int columnIndex = cursorB.getColumnIndex("result_code");
                            ArrayList arrayList2 = new ArrayList();
                            int columnIndex2 = cursorB.getColumnIndex("_id");
                            int columnIndex3 = cursorB.getColumnIndex("file_id");
                            int columnIndex4 = cursorB.getColumnIndex("font_ttc_index");
                            int columnIndex5 = cursorB.getColumnIndex("font_weight");
                            int columnIndex6 = cursorB.getColumnIndex("font_italic");
                            while (cursorB.moveToNext()) {
                                int i10 = columnIndex != -1 ? cursorB.getInt(columnIndex) : 0;
                                int i11 = columnIndex4 != -1 ? cursorB.getInt(columnIndex4) : 0;
                                if (columnIndex3 == -1) {
                                    cVar2 = cVar3;
                                    uriWithAppendedId = ContentUris.withAppendedId(uriBuild, cursorB.getLong(columnIndex2));
                                } else {
                                    cVar2 = cVar3;
                                    uriWithAppendedId = ContentUris.withAppendedId(uriBuild2, cursorB.getLong(columnIndex3));
                                }
                                arrayList2.add(new h.c(uriWithAppendedId, i11, columnIndex5 != -1 ? cursorB.getInt(columnIndex5) : 400, columnIndex6 != -1 && cursorB.getInt(columnIndex6) == 1, i10));
                                cVar3 = cVar2;
                            }
                            cVar = cVar3;
                            arrayList = arrayList2;
                        }
                        if (cursorB != null) {
                            cursorB.close();
                        }
                        cVar.close();
                        return (h.c[]) arrayList.toArray(new h.c[0]);
                    } finally {
                    }
                } catch (Throwable th) {
                    th = th;
                    r18 = context;
                    if (cursorB != null) {
                        cursorB.close();
                    }
                    r18.close();
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                r18 = cVar3;
            }
        } finally {
            Trace.endSection();
        }
    }
}