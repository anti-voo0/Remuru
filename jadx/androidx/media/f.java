package androidx.media;

import android.content.Context;
import android.media.browse.MediaBrowser;
import android.os.Bundle;
import android.os.Parcel;
import android.service.media.MediaBrowserService;
import android.support.v4.media.session.MediaSessionCompat;
import androidx.annotation.x0;
import androidx.media.d;
import androidx.media.e;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: MediaBrowserServiceCompatApi26.java */
/* JADX INFO: loaded from: classes2.dex */
@x0(26)
class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f47335a = "MBSCompatApi26";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static Field f47336b;

    /* JADX INFO: compiled from: MediaBrowserServiceCompatApi26.java */
    static class a extends e.a {
        a(Context context, c cVar) {
            super(context, (d.InterfaceC0425d) cVar);
        }

        @Override // android.service.media.MediaBrowserService
        public void onLoadChildren(String str, MediaBrowserService.Result<List<MediaBrowser.MediaItem>> result, Bundle bundle) {
            MediaSessionCompat.ensureClassLoader(bundle);
            ((c) this.f47333a).b(str, new b(result), bundle);
        }
    }

    /* JADX INFO: compiled from: MediaBrowserServiceCompatApi26.java */
    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        MediaBrowserService.Result f47337a;

        b(MediaBrowserService.Result result) {
            this.f47337a = result;
        }

        public void a() {
            this.f47337a.detach();
        }

        List<MediaBrowser.MediaItem> b(List<Parcel> list) {
            if (list == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            for (Parcel parcel : list) {
                parcel.setDataPosition(0);
                arrayList.add(MediaBrowser.MediaItem.CREATOR.createFromParcel(parcel));
                parcel.recycle();
            }
            return arrayList;
        }

        public void c(List<Parcel> list, int i10) {
            try {
                f.f47336b.setInt(this.f47337a, i10);
            } catch (IllegalAccessException unused) {
            }
            this.f47337a.sendResult(b(list));
        }
    }

    /* JADX INFO: compiled from: MediaBrowserServiceCompatApi26.java */
    public interface c extends e.b {
        void b(String str, b bVar, Bundle bundle);
    }

    static {
        try {
            Field declaredField = MediaBrowserService.Result.class.getDeclaredField("mFlags");
            f47336b = declaredField;
            declaredField.setAccessible(true);
        } catch (NoSuchFieldException unused) {
        }
    }

    private f() {
    }

    public static Object a(Context context, c cVar) {
        return new a(context, (d.InterfaceC0425d) cVar);
    }

    public static Bundle b(Object obj) {
        return ((MediaBrowserService) obj).getBrowserRootHints();
    }

    public static void c(Object obj, String str, Bundle bundle) {
        ((MediaBrowserService) obj).notifyChildrenChanged(str, bundle);
    }
}