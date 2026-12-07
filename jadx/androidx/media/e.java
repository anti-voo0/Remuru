package androidx.media;

import android.content.Context;
import android.media.browse.MediaBrowser;
import android.os.Parcel;
import android.service.media.MediaBrowserService;
import androidx.annotation.x0;
import androidx.media.d;

/* JADX INFO: compiled from: MediaBrowserServiceCompatApi23.java */
/* JADX INFO: loaded from: classes2.dex */
@x0(23)
class e {

    /* JADX INFO: compiled from: MediaBrowserServiceCompatApi23.java */
    static class a extends d.b {
        a(Context context, b bVar) {
            super(context, bVar);
        }

        @Override // android.service.media.MediaBrowserService
        public void onLoadItem(String str, MediaBrowserService.Result<MediaBrowser.MediaItem> result) {
            ((b) this.f47333a).f(str, new d.c<>(result));
        }
    }

    /* JADX INFO: compiled from: MediaBrowserServiceCompatApi23.java */
    public interface b extends d.InterfaceC0425d {
        void f(String str, d.c<Parcel> cVar);
    }

    private e() {
    }

    public static Object a(Context context, b bVar) {
        return new a(context, (d.InterfaceC0425d) bVar);
    }
}