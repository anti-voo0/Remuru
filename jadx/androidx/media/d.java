package androidx.media;

import android.content.Context;
import android.content.Intent;
import android.media.browse.MediaBrowser;
import android.media.session.MediaSession;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.service.media.MediaBrowserService;
import android.support.v4.media.session.MediaSessionCompat;
import androidx.annotation.x0;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: MediaBrowserServiceCompatApi21.java */
/* JADX INFO: loaded from: classes2.dex */
@x0(21)
class d {

    /* JADX INFO: compiled from: MediaBrowserServiceCompatApi21.java */
    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final String f47331a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Bundle f47332b;

        a(String str, Bundle bundle) {
            this.f47331a = str;
            this.f47332b = bundle;
        }
    }

    /* JADX INFO: compiled from: MediaBrowserServiceCompatApi21.java */
    static class b extends MediaBrowserService {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final InterfaceC0425d f47333a;

        b(Context context, InterfaceC0425d interfaceC0425d) {
            attachBaseContext(context);
            this.f47333a = interfaceC0425d;
        }

        @Override // android.service.media.MediaBrowserService
        public MediaBrowserService.BrowserRoot onGetRoot(String str, int i10, Bundle bundle) {
            MediaSessionCompat.ensureClassLoader(bundle);
            a aVarC = this.f47333a.c(str, i10, bundle == null ? null : new Bundle(bundle));
            if (aVarC == null) {
                return null;
            }
            return new MediaBrowserService.BrowserRoot(aVarC.f47331a, aVarC.f47332b);
        }

        @Override // android.service.media.MediaBrowserService
        public void onLoadChildren(String str, MediaBrowserService.Result<List<MediaBrowser.MediaItem>> result) {
            this.f47333a.e(str, new c<>(result));
        }
    }

    /* JADX INFO: compiled from: MediaBrowserServiceCompatApi21.java */
    static class c<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        MediaBrowserService.Result f47334a;

        c(MediaBrowserService.Result result) {
            this.f47334a = result;
        }

        public void a() {
            this.f47334a.detach();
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

        /* JADX WARN: Multi-variable type inference failed */
        public void c(T t10) {
            if (t10 instanceof List) {
                this.f47334a.sendResult(b((List) t10));
                return;
            }
            if (!(t10 instanceof Parcel)) {
                this.f47334a.sendResult(null);
                return;
            }
            Parcel parcel = (Parcel) t10;
            parcel.setDataPosition(0);
            this.f47334a.sendResult(MediaBrowser.MediaItem.CREATOR.createFromParcel(parcel));
            parcel.recycle();
        }
    }

    /* JADX INFO: renamed from: androidx.media.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MediaBrowserServiceCompatApi21.java */
    public interface InterfaceC0425d {
        a c(String str, int i10, Bundle bundle);

        void e(String str, c<List<Parcel>> cVar);
    }

    private d() {
    }

    public static Object a(Context context, InterfaceC0425d interfaceC0425d) {
        return new b(context, interfaceC0425d);
    }

    public static void b(Object obj, String str) {
        ((MediaBrowserService) obj).notifyChildrenChanged(str);
    }

    public static IBinder c(Object obj, Intent intent) {
        return ((MediaBrowserService) obj).onBind(intent);
    }

    public static void d(Object obj) {
        ((MediaBrowserService) obj).onCreate();
    }

    public static void e(Object obj, Object obj2) {
        ((MediaBrowserService) obj).setSessionToken((MediaSession.Token) obj2);
    }
}