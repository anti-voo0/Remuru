package androidx.media;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Binder;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.service.media.MediaBrowserService;
import android.support.v4.media.MediaBrowserCompat;
import android.support.v4.media.session.IMediaSession;
import android.support.v4.media.session.MediaSessionCompat;
import android.support.v4.os.ResultReceiver;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.c1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.annotation.x0;
import androidx.camera.camera2.internal.q2;
import androidx.fragment.app.v0;
import androidx.media.d;
import androidx.media.e;
import androidx.media.f;
import androidx.media.g;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public abstract class MediaBrowserServiceCompat extends Service {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final float f47175h = 1.0E-5f;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    static final int f47179l = 1;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    static final int f47180m = 2;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    static final int f47181n = 4;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @c1({c1.a.LIBRARY})
    public static final int f47182o = -1;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @c1({c1.a.LIBRARY})
    public static final int f47183p = 0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @c1({c1.a.LIBRARY})
    public static final int f47184q = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private g f47185a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    f f47187c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    MediaSessionCompat.Token f47189e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final String f47173f = "MBServiceCompat";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final String f47176i = "android.media.browse.MediaBrowserService";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @c1({c1.a.LIBRARY})
    public static final String f47177j = "media_item";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @c1({c1.a.LIBRARY})
    public static final String f47178k = "search_results";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final boolean f47174g = Log.isLoggable("MBServiceCompat", 3);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final androidx.collection.a<IBinder, f> f47186b = new androidx.collection.a<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final q f47188d = new q();

    class a extends m<List<MediaBrowserCompat.MediaItem>> {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ f f47190g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ String f47191h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ Bundle f47192i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ Bundle f47193j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Object obj, f fVar, String str, Bundle bundle, Bundle bundle2) {
            super(obj);
            this.f47190g = fVar;
            this.f47191h = str;
            this.f47192i = bundle;
            this.f47193j = bundle2;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.media.MediaBrowserServiceCompat.m
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public void g(List<MediaBrowserCompat.MediaItem> list) {
            Object obj = MediaBrowserServiceCompat.this.f47186b.get(this.f47190g.f47212f.asBinder());
            f fVar = this.f47190g;
            if (obj != fVar) {
                if (MediaBrowserServiceCompat.f47174g) {
                    String str = fVar.f47207a;
                }
            } else {
                if ((c() & 1) != 0) {
                    list = MediaBrowserServiceCompat.this.b(list, this.f47192i);
                }
                try {
                    this.f47190g.f47212f.a(this.f47191h, list, this.f47192i, this.f47193j);
                } catch (RemoteException unused) {
                    String str2 = this.f47190g.f47207a;
                }
            }
        }
    }

    class b extends m<MediaBrowserCompat.MediaItem> {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ ResultReceiver f47195g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Object obj, ResultReceiver resultReceiver) {
            super(obj);
            this.f47195g = resultReceiver;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.media.MediaBrowserServiceCompat.m
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public void g(MediaBrowserCompat.MediaItem mediaItem) {
            if ((c() & 2) != 0) {
                this.f47195g.send(-1, null);
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putParcelable("media_item", mediaItem);
            this.f47195g.send(0, bundle);
        }
    }

    class c extends m<List<MediaBrowserCompat.MediaItem>> {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ ResultReceiver f47197g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(Object obj, ResultReceiver resultReceiver) {
            super(obj);
            this.f47197g = resultReceiver;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.media.MediaBrowserServiceCompat.m
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public void g(List<MediaBrowserCompat.MediaItem> list) {
            if ((c() & 4) != 0 || list == null) {
                this.f47197g.send(-1, null);
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putParcelableArray("search_results", (Parcelable[]) list.toArray(new MediaBrowserCompat.MediaItem[0]));
            this.f47197g.send(0, bundle);
        }
    }

    class d extends m<Bundle> {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ ResultReceiver f47199g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(Object obj, ResultReceiver resultReceiver) {
            super(obj);
            this.f47199g = resultReceiver;
        }

        @Override // androidx.media.MediaBrowserServiceCompat.m
        void e(Bundle bundle) {
            this.f47199g.send(-1, bundle);
        }

        @Override // androidx.media.MediaBrowserServiceCompat.m
        void f(Bundle bundle) {
            this.f47199g.send(1, bundle);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.media.MediaBrowserServiceCompat.m
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public void g(Bundle bundle) {
            this.f47199g.send(0, bundle);
        }
    }

    public static final class e {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final String f47201c = "android.service.media.extra.RECENT";

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final String f47202d = "android.service.media.extra.OFFLINE";

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final String f47203e = "android.service.media.extra.SUGGESTED";

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @Deprecated
        public static final String f47204f = "android.service.media.extra.SUGGESTION_KEYWORDS";

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f47205a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Bundle f47206b;

        public e(@o0 String str, @q0 Bundle bundle) {
            if (str == null) {
                throw new IllegalArgumentException("The root id in BrowserRoot cannot be null. Use null for BrowserRoot instead.");
            }
            this.f47205a = str;
            this.f47206b = bundle;
        }

        public Bundle a() {
            return this.f47206b;
        }

        public String b() {
            return this.f47205a;
        }
    }

    private class f implements IBinder.DeathRecipient {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f47207a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f47208b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f47209c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final g.b f47210d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final Bundle f47211e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final o f47212f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final HashMap<String, List<androidx.core.util.p<IBinder, Bundle>>> f47213g = new HashMap<>();

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public e f47214h;

        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                f fVar = f.this;
                MediaBrowserServiceCompat.this.f47186b.remove(fVar.f47212f.asBinder());
            }
        }

        f(String str, int i10, int i11, Bundle bundle, o oVar) {
            this.f47207a = str;
            this.f47208b = i10;
            this.f47209c = i11;
            this.f47210d = new g.b(str, i10, i11);
            this.f47211e = bundle;
            this.f47212f = oVar;
        }

        @Override // android.os.IBinder.DeathRecipient
        public void binderDied() {
            MediaBrowserServiceCompat.this.f47188d.post(new a());
        }
    }

    interface g {
        g.b a();

        Bundle d();

        void g(String str, Bundle bundle);

        void h(MediaSessionCompat.Token token);

        void i(g.b bVar, String str, Bundle bundle);

        IBinder onBind(Intent intent);

        void onCreate();
    }

    @x0(21)
    class h implements g, d.InterfaceC0425d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final List<Bundle> f47217a = new ArrayList();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f47218b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Messenger f47219c;

        class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ MediaSessionCompat.Token f47221a;

            a(MediaSessionCompat.Token token) {
                this.f47221a = token;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (!h.this.f47217a.isEmpty()) {
                    IMediaSession extraBinder = this.f47221a.getExtraBinder();
                    if (extraBinder != null) {
                        Iterator<Bundle> it = h.this.f47217a.iterator();
                        while (it.hasNext()) {
                            it.next().putBinder("extra_session_binder", extraBinder.asBinder());
                        }
                    }
                    h.this.f47217a.clear();
                }
                androidx.media.d.e(h.this.f47218b, this.f47221a.getToken());
            }
        }

        class b extends m<List<MediaBrowserCompat.MediaItem>> {

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            final /* synthetic */ d.c f47223g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(Object obj, d.c cVar) {
                super(obj);
                this.f47223g = cVar;
            }

            @Override // androidx.media.MediaBrowserServiceCompat.m
            public void b() {
                this.f47223g.a();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            @Override // androidx.media.MediaBrowserServiceCompat.m
            /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
            public void g(List<MediaBrowserCompat.MediaItem> list) {
                ArrayList arrayList;
                if (list != null) {
                    arrayList = new ArrayList();
                    for (MediaBrowserCompat.MediaItem mediaItem : list) {
                        Parcel parcelObtain = Parcel.obtain();
                        mediaItem.writeToParcel(parcelObtain, 0);
                        arrayList.add(parcelObtain);
                    }
                } else {
                    arrayList = null;
                }
                this.f47223g.c(arrayList);
            }
        }

        class c implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ String f47225a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Bundle f47226b;

            c(String str, Bundle bundle) {
                this.f47225a = str;
                this.f47226b = bundle;
            }

            @Override // java.lang.Runnable
            public void run() {
                Iterator it = MediaBrowserServiceCompat.this.f47186b.keySet().iterator();
                while (it.hasNext()) {
                    h.this.l((f) MediaBrowserServiceCompat.this.f47186b.get((IBinder) it.next()), this.f47225a, this.f47226b);
                }
            }
        }

        class d implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ g.b f47228a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ String f47229b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ Bundle f47230c;

            d(g.b bVar, String str, Bundle bundle) {
                this.f47228a = bVar;
                this.f47229b = str;
                this.f47230c = bundle;
            }

            @Override // java.lang.Runnable
            public void run() {
                for (int i10 = 0; i10 < MediaBrowserServiceCompat.this.f47186b.size(); i10++) {
                    f fVar = (f) MediaBrowserServiceCompat.this.f47186b.l(i10);
                    if (fVar.f47210d.equals(this.f47228a)) {
                        h.this.l(fVar, this.f47229b, this.f47230c);
                    }
                }
            }
        }

        h() {
        }

        @Override // androidx.media.MediaBrowserServiceCompat.g
        public g.b a() {
            f fVar = MediaBrowserServiceCompat.this.f47187c;
            if (fVar != null) {
                return fVar.f47210d;
            }
            throw new IllegalStateException("This should be called inside of onGetRoot, onLoadChildren, onLoadItem, onSearch, or onCustomAction methods");
        }

        @Override // androidx.media.d.InterfaceC0425d
        public d.a c(String str, int i10, Bundle bundle) {
            Bundle bundleA;
            if (bundle == null || bundle.getInt("extra_client_version", 0) == 0) {
                bundleA = null;
            } else {
                bundle.remove("extra_client_version");
                this.f47219c = new Messenger(MediaBrowserServiceCompat.this.f47188d);
                bundleA = new Bundle();
                bundleA.putInt("extra_service_version", 2);
                bundleA.putBinder("extra_messenger", this.f47219c.getBinder());
                MediaSessionCompat.Token token = MediaBrowserServiceCompat.this.f47189e;
                if (token != null) {
                    IMediaSession extraBinder = token.getExtraBinder();
                    bundleA.putBinder("extra_session_binder", extraBinder == null ? null : extraBinder.asBinder());
                } else {
                    this.f47217a.add(bundleA);
                }
            }
            MediaBrowserServiceCompat mediaBrowserServiceCompat = MediaBrowserServiceCompat.this;
            mediaBrowserServiceCompat.f47187c = mediaBrowserServiceCompat.new f(str, -1, i10, bundle, null);
            e eVarL = MediaBrowserServiceCompat.this.l(str, i10, bundle);
            MediaBrowserServiceCompat.this.f47187c = null;
            if (eVarL == null) {
                return null;
            }
            if (bundleA == null) {
                bundleA = eVarL.a();
            } else if (eVarL.a() != null) {
                bundleA.putAll(eVarL.a());
            }
            return new d.a(eVarL.b(), bundleA);
        }

        @Override // androidx.media.MediaBrowserServiceCompat.g
        public Bundle d() {
            if (this.f47219c == null) {
                return null;
            }
            f fVar = MediaBrowserServiceCompat.this.f47187c;
            if (fVar == null) {
                throw new IllegalStateException("This should be called inside of onGetRoot, onLoadChildren, onLoadItem, onSearch, or onCustomAction methods");
            }
            if (fVar.f47211e == null) {
                return null;
            }
            return new Bundle(MediaBrowserServiceCompat.this.f47187c.f47211e);
        }

        @Override // androidx.media.d.InterfaceC0425d
        public void e(String str, d.c<List<Parcel>> cVar) {
            MediaBrowserServiceCompat.this.m(str, new b(str, cVar));
        }

        @Override // androidx.media.MediaBrowserServiceCompat.g
        public void g(String str, Bundle bundle) {
            m(str, bundle);
            k(str, bundle);
        }

        @Override // androidx.media.MediaBrowserServiceCompat.g
        public void h(MediaSessionCompat.Token token) {
            MediaBrowserServiceCompat.this.f47188d.a(new a(token));
        }

        @Override // androidx.media.MediaBrowserServiceCompat.g
        public void i(g.b bVar, String str, Bundle bundle) {
            j(bVar, str, bundle);
        }

        void j(g.b bVar, String str, Bundle bundle) {
            MediaBrowserServiceCompat.this.f47188d.post(new d(bVar, str, bundle));
        }

        void k(String str, Bundle bundle) {
            MediaBrowserServiceCompat.this.f47188d.post(new c(str, bundle));
        }

        void l(f fVar, String str, Bundle bundle) {
            List<androidx.core.util.p<IBinder, Bundle>> list = fVar.f47213g.get(str);
            if (list != null) {
                for (androidx.core.util.p<IBinder, Bundle> pVar : list) {
                    if (androidx.media.a.b(bundle, (Bundle) pVar.f43662b)) {
                        MediaBrowserServiceCompat.this.t(str, fVar, (Bundle) pVar.f43662b, bundle);
                    }
                }
            }
        }

        void m(String str, Bundle bundle) {
            androidx.media.d.b(this.f47218b, str);
        }

        @Override // androidx.media.MediaBrowserServiceCompat.g
        public IBinder onBind(Intent intent) {
            return ((MediaBrowserService) this.f47218b).onBind(intent);
        }

        @Override // androidx.media.MediaBrowserServiceCompat.g
        public void onCreate() {
            d.b bVar = new d.b(MediaBrowserServiceCompat.this, this);
            this.f47218b = bVar;
            androidx.media.d.d(bVar);
        }
    }

    @x0(23)
    class i extends h implements e.b {

        class a extends m<MediaBrowserCompat.MediaItem> {

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            final /* synthetic */ d.c f47233g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(Object obj, d.c cVar) {
                super(obj);
                this.f47233g = cVar;
            }

            @Override // androidx.media.MediaBrowserServiceCompat.m
            public void b() {
                this.f47233g.a();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            @Override // androidx.media.MediaBrowserServiceCompat.m
            /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
            public void g(MediaBrowserCompat.MediaItem mediaItem) {
                if (mediaItem == null) {
                    this.f47233g.c(null);
                    return;
                }
                Parcel parcelObtain = Parcel.obtain();
                mediaItem.writeToParcel(parcelObtain, 0);
                this.f47233g.c(parcelObtain);
            }
        }

        i() {
            super();
        }

        @Override // androidx.media.e.b
        public void f(String str, d.c<Parcel> cVar) {
            MediaBrowserServiceCompat.this.o(str, new a(str, cVar));
        }

        @Override // androidx.media.MediaBrowserServiceCompat.h, androidx.media.MediaBrowserServiceCompat.g
        public void onCreate() {
            e.a aVar = new e.a((Context) MediaBrowserServiceCompat.this, (d.InterfaceC0425d) this);
            this.f47218b = aVar;
            androidx.media.d.d(aVar);
        }
    }

    @x0(26)
    class j extends i implements f.c {

        class a extends m<List<MediaBrowserCompat.MediaItem>> {

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            final /* synthetic */ f.b f47236g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(Object obj, f.b bVar) {
                super(obj);
                this.f47236g = bVar;
            }

            @Override // androidx.media.MediaBrowserServiceCompat.m
            public void b() {
                this.f47236g.a();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            @Override // androidx.media.MediaBrowserServiceCompat.m
            /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
            public void g(List<MediaBrowserCompat.MediaItem> list) {
                ArrayList arrayList;
                if (list != null) {
                    arrayList = new ArrayList();
                    for (MediaBrowserCompat.MediaItem mediaItem : list) {
                        Parcel parcelObtain = Parcel.obtain();
                        mediaItem.writeToParcel(parcelObtain, 0);
                        arrayList.add(parcelObtain);
                    }
                } else {
                    arrayList = null;
                }
                this.f47236g.c(arrayList, c());
            }
        }

        j() {
            super();
        }

        @Override // androidx.media.f.c
        public void b(String str, f.b bVar, Bundle bundle) {
            MediaBrowserServiceCompat.this.n(str, new a(str, bVar), bundle);
        }

        @Override // androidx.media.MediaBrowserServiceCompat.h, androidx.media.MediaBrowserServiceCompat.g
        public Bundle d() {
            f fVar = MediaBrowserServiceCompat.this.f47187c;
            if (fVar == null) {
                return androidx.media.f.b(this.f47218b);
            }
            if (fVar.f47211e == null) {
                return null;
            }
            return new Bundle(MediaBrowserServiceCompat.this.f47187c.f47211e);
        }

        @Override // androidx.media.MediaBrowserServiceCompat.h
        void m(String str, Bundle bundle) {
            if (bundle != null) {
                androidx.media.f.c(this.f47218b, str, bundle);
            } else {
                super.m(str, bundle);
            }
        }

        @Override // androidx.media.MediaBrowserServiceCompat.i, androidx.media.MediaBrowserServiceCompat.h, androidx.media.MediaBrowserServiceCompat.g
        public void onCreate() {
            Object objA = androidx.media.f.a(MediaBrowserServiceCompat.this, this);
            this.f47218b = objA;
            androidx.media.d.d(objA);
        }
    }

    @x0(28)
    class k extends j {
        k() {
            super();
        }

        @Override // androidx.media.MediaBrowserServiceCompat.h, androidx.media.MediaBrowserServiceCompat.g
        public g.b a() {
            f fVar = MediaBrowserServiceCompat.this.f47187c;
            return fVar != null ? fVar.f47210d : new g.b(((MediaBrowserService) this.f47218b).getCurrentBrowserInfo());
        }
    }

    class l implements g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Messenger f47239a;

        class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ MediaSessionCompat.Token f47241a;

            a(MediaSessionCompat.Token token) {
                this.f47241a = token;
            }

            @Override // java.lang.Runnable
            public void run() {
                Iterator it = MediaBrowserServiceCompat.this.f47186b.values().iterator();
                while (it.hasNext()) {
                    f fVar = (f) it.next();
                    try {
                        fVar.f47212f.c(fVar.f47214h.b(), this.f47241a, fVar.f47214h.a());
                    } catch (RemoteException unused) {
                        String str = fVar.f47207a;
                        it.remove();
                    }
                }
            }
        }

        class b implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ String f47243a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Bundle f47244b;

            b(String str, Bundle bundle) {
                this.f47243a = str;
                this.f47244b = bundle;
            }

            @Override // java.lang.Runnable
            public void run() {
                Iterator it = MediaBrowserServiceCompat.this.f47186b.keySet().iterator();
                while (it.hasNext()) {
                    l.this.b((f) MediaBrowserServiceCompat.this.f47186b.get((IBinder) it.next()), this.f47243a, this.f47244b);
                }
            }
        }

        class c implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ g.b f47246a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ String f47247b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ Bundle f47248c;

            c(g.b bVar, String str, Bundle bundle) {
                this.f47246a = bVar;
                this.f47247b = str;
                this.f47248c = bundle;
            }

            @Override // java.lang.Runnable
            public void run() {
                for (int i10 = 0; i10 < MediaBrowserServiceCompat.this.f47186b.size(); i10++) {
                    f fVar = (f) MediaBrowserServiceCompat.this.f47186b.l(i10);
                    if (fVar.f47210d.equals(this.f47246a)) {
                        l.this.b(fVar, this.f47247b, this.f47248c);
                        return;
                    }
                }
            }
        }

        l() {
        }

        @Override // androidx.media.MediaBrowserServiceCompat.g
        public g.b a() {
            f fVar = MediaBrowserServiceCompat.this.f47187c;
            if (fVar != null) {
                return fVar.f47210d;
            }
            throw new IllegalStateException("This should be called inside of onLoadChildren, onLoadItem, onSearch, or onCustomAction methods");
        }

        void b(f fVar, String str, Bundle bundle) {
            List<androidx.core.util.p<IBinder, Bundle>> list = fVar.f47213g.get(str);
            if (list != null) {
                for (androidx.core.util.p<IBinder, Bundle> pVar : list) {
                    if (androidx.media.a.b(bundle, (Bundle) pVar.f43662b)) {
                        MediaBrowserServiceCompat.this.t(str, fVar, (Bundle) pVar.f43662b, bundle);
                    }
                }
            }
        }

        @Override // androidx.media.MediaBrowserServiceCompat.g
        public Bundle d() {
            f fVar = MediaBrowserServiceCompat.this.f47187c;
            if (fVar == null) {
                throw new IllegalStateException("This should be called inside of onLoadChildren, onLoadItem, onSearch, or onCustomAction methods");
            }
            if (fVar.f47211e == null) {
                return null;
            }
            return new Bundle(MediaBrowserServiceCompat.this.f47187c.f47211e);
        }

        @Override // androidx.media.MediaBrowserServiceCompat.g
        public void g(@o0 String str, Bundle bundle) {
            MediaBrowserServiceCompat.this.f47188d.post(new b(str, bundle));
        }

        @Override // androidx.media.MediaBrowserServiceCompat.g
        public void h(MediaSessionCompat.Token token) {
            MediaBrowserServiceCompat.this.f47188d.post(new a(token));
        }

        @Override // androidx.media.MediaBrowserServiceCompat.g
        public void i(@o0 g.b bVar, @o0 String str, Bundle bundle) {
            MediaBrowserServiceCompat.this.f47188d.post(new c(bVar, str, bundle));
        }

        @Override // androidx.media.MediaBrowserServiceCompat.g
        public IBinder onBind(Intent intent) {
            if ("android.media.browse.MediaBrowserService".equals(intent.getAction())) {
                return this.f47239a.getBinder();
            }
            return null;
        }

        @Override // androidx.media.MediaBrowserServiceCompat.g
        public void onCreate() {
            this.f47239a = new Messenger(MediaBrowserServiceCompat.this.f47188d);
        }
    }

    public static class m<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f47250a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f47251b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f47252c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f47253d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f47254e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f47255f;

        m(Object obj) {
            this.f47250a = obj;
        }

        private void a(Bundle bundle) {
            if (bundle != null && bundle.containsKey("android.media.browse.extra.DOWNLOAD_PROGRESS")) {
                float f10 = bundle.getFloat("android.media.browse.extra.DOWNLOAD_PROGRESS");
                if (f10 < -1.0E-5f || f10 > 1.00001f) {
                    throw new IllegalArgumentException("The value of the EXTRA_DOWNLOAD_PROGRESS field must be a float number within [0.0, 1.0].");
                }
            }
        }

        public void b() {
            if (this.f47251b) {
                throw new IllegalStateException("detach() called when detach() had already been called for: " + this.f47250a);
            }
            if (this.f47252c) {
                throw new IllegalStateException("detach() called when sendResult() had already been called for: " + this.f47250a);
            }
            if (!this.f47254e) {
                this.f47251b = true;
            } else {
                throw new IllegalStateException("detach() called when sendError() had already been called for: " + this.f47250a);
            }
        }

        int c() {
            return this.f47255f;
        }

        boolean d() {
            return this.f47251b || this.f47252c || this.f47254e;
        }

        void e(Bundle bundle) {
            throw new UnsupportedOperationException("It is not supported to send an error for " + this.f47250a);
        }

        void f(Bundle bundle) {
            throw new UnsupportedOperationException("It is not supported to send an interim update for " + this.f47250a);
        }

        void g(T t10) {
        }

        public void h(Bundle bundle) {
            if (this.f47252c || this.f47254e) {
                throw new IllegalStateException("sendError() called when either sendResult() or sendError() had already been called for: " + this.f47250a);
            }
            this.f47254e = true;
            e(bundle);
        }

        public void i(Bundle bundle) {
            if (this.f47252c || this.f47254e) {
                throw new IllegalStateException("sendProgressUpdate() called when either sendResult() or sendError() had already been called for: " + this.f47250a);
            }
            a(bundle);
            this.f47253d = true;
            f(bundle);
        }

        public void j(T t10) {
            if (this.f47252c || this.f47254e) {
                throw new IllegalStateException("sendResult() called when either sendResult() or sendError() had already been called for: " + this.f47250a);
            }
            this.f47252c = true;
            g(t10);
        }

        void k(int i10) {
            this.f47255f = i10;
        }
    }

    private class n {

        class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ o f47257a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ String f47258b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ int f47259c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ int f47260d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ Bundle f47261e;

            a(o oVar, String str, int i10, int i11, Bundle bundle) {
                this.f47257a = oVar;
                this.f47258b = str;
                this.f47259c = i10;
                this.f47260d = i11;
                this.f47261e = bundle;
            }

            @Override // java.lang.Runnable
            public void run() {
                IBinder iBinderAsBinder = this.f47257a.asBinder();
                MediaBrowserServiceCompat.this.f47186b.remove(iBinderAsBinder);
                f fVar = MediaBrowserServiceCompat.this.new f(this.f47258b, this.f47259c, this.f47260d, this.f47261e, this.f47257a);
                MediaBrowserServiceCompat mediaBrowserServiceCompat = MediaBrowserServiceCompat.this;
                mediaBrowserServiceCompat.f47187c = fVar;
                e eVarL = mediaBrowserServiceCompat.l(this.f47258b, this.f47260d, this.f47261e);
                fVar.f47214h = eVarL;
                MediaBrowserServiceCompat mediaBrowserServiceCompat2 = MediaBrowserServiceCompat.this;
                mediaBrowserServiceCompat2.f47187c = null;
                if (eVarL == null) {
                    try {
                        this.f47257a.b();
                        return;
                    } catch (RemoteException unused) {
                        return;
                    }
                }
                try {
                    mediaBrowserServiceCompat2.f47186b.put(iBinderAsBinder, fVar);
                    iBinderAsBinder.linkToDeath(fVar, 0);
                    if (MediaBrowserServiceCompat.this.f47189e != null) {
                        this.f47257a.c(fVar.f47214h.b(), MediaBrowserServiceCompat.this.f47189e, fVar.f47214h.a());
                    }
                } catch (RemoteException unused2) {
                    MediaBrowserServiceCompat.this.f47186b.remove(iBinderAsBinder);
                }
            }
        }

        class b implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ o f47263a;

            b(o oVar) {
                this.f47263a = oVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                f fVar = (f) MediaBrowserServiceCompat.this.f47186b.remove(this.f47263a.asBinder());
                if (fVar != null) {
                    fVar.f47212f.asBinder().unlinkToDeath(fVar, 0);
                }
            }
        }

        class c implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ o f47265a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ String f47266b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ IBinder f47267c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ Bundle f47268d;

            c(o oVar, String str, IBinder iBinder, Bundle bundle) {
                this.f47265a = oVar;
                this.f47266b = str;
                this.f47267c = iBinder;
                this.f47268d = bundle;
            }

            @Override // java.lang.Runnable
            public void run() {
                f fVar = (f) MediaBrowserServiceCompat.this.f47186b.get(this.f47265a.asBinder());
                if (fVar == null) {
                    return;
                }
                MediaBrowserServiceCompat.this.a(this.f47266b, fVar, this.f47267c, this.f47268d);
            }
        }

        class d implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ o f47270a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ String f47271b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ IBinder f47272c;

            d(o oVar, String str, IBinder iBinder) {
                this.f47270a = oVar;
                this.f47271b = str;
                this.f47272c = iBinder;
            }

            @Override // java.lang.Runnable
            public void run() {
                f fVar = (f) MediaBrowserServiceCompat.this.f47186b.get(this.f47270a.asBinder());
                if (fVar == null) {
                    return;
                }
                MediaBrowserServiceCompat.this.w(this.f47271b, fVar, this.f47272c);
            }
        }

        class e implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ o f47274a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ String f47275b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ ResultReceiver f47276c;

            e(o oVar, String str, ResultReceiver resultReceiver) {
                this.f47274a = oVar;
                this.f47275b = str;
                this.f47276c = resultReceiver;
            }

            @Override // java.lang.Runnable
            public void run() {
                f fVar = (f) MediaBrowserServiceCompat.this.f47186b.get(this.f47274a.asBinder());
                if (fVar == null) {
                    return;
                }
                MediaBrowserServiceCompat.this.u(this.f47275b, fVar, this.f47276c);
            }
        }

        class f implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ o f47278a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ String f47279b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ int f47280c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ int f47281d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ Bundle f47282e;

            f(o oVar, String str, int i10, int i11, Bundle bundle) {
                this.f47278a = oVar;
                this.f47279b = str;
                this.f47280c = i10;
                this.f47281d = i11;
                this.f47282e = bundle;
            }

            @Override // java.lang.Runnable
            public void run() {
                IBinder iBinderAsBinder = this.f47278a.asBinder();
                MediaBrowserServiceCompat.this.f47186b.remove(iBinderAsBinder);
                f fVar = MediaBrowserServiceCompat.this.new f(this.f47279b, this.f47280c, this.f47281d, this.f47282e, this.f47278a);
                MediaBrowserServiceCompat.this.f47186b.put(iBinderAsBinder, fVar);
                try {
                    iBinderAsBinder.linkToDeath(fVar, 0);
                } catch (RemoteException unused) {
                }
            }
        }

        class g implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ o f47284a;

            g(o oVar) {
                this.f47284a = oVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                IBinder iBinderAsBinder = this.f47284a.asBinder();
                f fVar = (f) MediaBrowserServiceCompat.this.f47186b.remove(iBinderAsBinder);
                if (fVar != null) {
                    iBinderAsBinder.unlinkToDeath(fVar, 0);
                }
            }
        }

        class h implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ o f47286a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ String f47287b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ Bundle f47288c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ ResultReceiver f47289d;

            h(o oVar, String str, Bundle bundle, ResultReceiver resultReceiver) {
                this.f47286a = oVar;
                this.f47287b = str;
                this.f47288c = bundle;
                this.f47289d = resultReceiver;
            }

            @Override // java.lang.Runnable
            public void run() {
                f fVar = (f) MediaBrowserServiceCompat.this.f47186b.get(this.f47286a.asBinder());
                if (fVar == null) {
                    return;
                }
                MediaBrowserServiceCompat.this.v(this.f47287b, this.f47288c, fVar, this.f47289d);
            }
        }

        class i implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ o f47291a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ String f47292b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ Bundle f47293c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ ResultReceiver f47294d;

            i(o oVar, String str, Bundle bundle, ResultReceiver resultReceiver) {
                this.f47291a = oVar;
                this.f47292b = str;
                this.f47293c = bundle;
                this.f47294d = resultReceiver;
            }

            @Override // java.lang.Runnable
            public void run() {
                f fVar = (f) MediaBrowserServiceCompat.this.f47186b.get(this.f47291a.asBinder());
                if (fVar == null) {
                    Objects.toString(this.f47293c);
                } else {
                    MediaBrowserServiceCompat.this.s(this.f47292b, this.f47293c, fVar, this.f47294d);
                }
            }
        }

        n() {
        }

        public void a(String str, IBinder iBinder, Bundle bundle, o oVar) {
            MediaBrowserServiceCompat.this.f47188d.a(new c(oVar, str, iBinder, bundle));
        }

        public void b(String str, int i10, int i11, Bundle bundle, o oVar) {
            if (MediaBrowserServiceCompat.this.g(str, i11)) {
                MediaBrowserServiceCompat.this.f47188d.a(new a(oVar, str, i10, i11, bundle));
                return;
            }
            throw new IllegalArgumentException("Package/uid mismatch: uid=" + i11 + " package=" + str);
        }

        public void c(o oVar) {
            MediaBrowserServiceCompat.this.f47188d.a(new b(oVar));
        }

        public void d(String str, ResultReceiver resultReceiver, o oVar) {
            if (TextUtils.isEmpty(str) || resultReceiver == null) {
                return;
            }
            MediaBrowserServiceCompat.this.f47188d.a(new e(oVar, str, resultReceiver));
        }

        public void e(o oVar, String str, int i10, int i11, Bundle bundle) {
            MediaBrowserServiceCompat.this.f47188d.a(new f(oVar, str, i10, i11, bundle));
        }

        public void f(String str, IBinder iBinder, o oVar) {
            MediaBrowserServiceCompat.this.f47188d.a(new d(oVar, str, iBinder));
        }

        public void g(String str, Bundle bundle, ResultReceiver resultReceiver, o oVar) {
            if (TextUtils.isEmpty(str) || resultReceiver == null) {
                return;
            }
            MediaBrowserServiceCompat.this.f47188d.a(new h(oVar, str, bundle, resultReceiver));
        }

        public void h(String str, Bundle bundle, ResultReceiver resultReceiver, o oVar) {
            if (TextUtils.isEmpty(str) || resultReceiver == null) {
                return;
            }
            MediaBrowserServiceCompat.this.f47188d.a(new i(oVar, str, bundle, resultReceiver));
        }

        public void i(o oVar) {
            MediaBrowserServiceCompat.this.f47188d.a(new g(oVar));
        }
    }

    private interface o {
        void a(String str, List<MediaBrowserCompat.MediaItem> list, Bundle bundle, Bundle bundle2) throws RemoteException;

        IBinder asBinder();

        void b() throws RemoteException;

        void c(String str, MediaSessionCompat.Token token, Bundle bundle) throws RemoteException;
    }

    private static class p implements o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Messenger f47296a;

        p(Messenger messenger) {
            this.f47296a = messenger;
        }

        private void d(int i10, Bundle bundle) throws RemoteException {
            Message messageObtain = Message.obtain();
            messageObtain.what = i10;
            messageObtain.arg1 = 2;
            messageObtain.setData(bundle);
            this.f47296a.send(messageObtain);
        }

        @Override // androidx.media.MediaBrowserServiceCompat.o
        public void a(String str, List<MediaBrowserCompat.MediaItem> list, Bundle bundle, Bundle bundle2) throws RemoteException {
            Bundle bundle3 = new Bundle();
            bundle3.putString("data_media_item_id", str);
            bundle3.putBundle("data_options", bundle);
            bundle3.putBundle("data_notify_children_changed_options", bundle2);
            if (list != null) {
                bundle3.putParcelableArrayList("data_media_item_list", list instanceof ArrayList ? (ArrayList) list : new ArrayList<>(list));
            }
            d(3, bundle3);
        }

        @Override // androidx.media.MediaBrowserServiceCompat.o
        public IBinder asBinder() {
            return this.f47296a.getBinder();
        }

        @Override // androidx.media.MediaBrowserServiceCompat.o
        public void b() throws RemoteException {
            d(2, null);
        }

        @Override // androidx.media.MediaBrowserServiceCompat.o
        public void c(String str, MediaSessionCompat.Token token, Bundle bundle) throws RemoteException {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putInt("extra_service_version", 2);
            Bundle bundle2 = new Bundle();
            bundle2.putString("data_media_item_id", str);
            bundle2.putParcelable("data_media_session_token", token);
            bundle2.putBundle("data_root_hints", bundle);
            d(1, bundle2);
        }
    }

    private final class q extends Handler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final n f47297a;

        q() {
            this.f47297a = MediaBrowserServiceCompat.this.new n();
        }

        public void a(Runnable runnable) {
            if (Thread.currentThread() == getLooper().getThread()) {
                runnable.run();
            } else {
                post(runnable);
            }
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            Bundle data = message.getData();
            switch (message.what) {
                case 1:
                    Bundle bundle = data.getBundle("data_root_hints");
                    MediaSessionCompat.ensureClassLoader(bundle);
                    this.f47297a.b(data.getString("data_package_name"), data.getInt("data_calling_pid"), data.getInt("data_calling_uid"), bundle, new p(message.replyTo));
                    break;
                case 2:
                    this.f47297a.c(new p(message.replyTo));
                    break;
                case 3:
                    Bundle bundle2 = data.getBundle("data_options");
                    MediaSessionCompat.ensureClassLoader(bundle2);
                    this.f47297a.a(data.getString("data_media_item_id"), data.getBinder("data_callback_token"), bundle2, new p(message.replyTo));
                    break;
                case 4:
                    this.f47297a.f(data.getString("data_media_item_id"), data.getBinder("data_callback_token"), new p(message.replyTo));
                    break;
                case 5:
                    this.f47297a.d(data.getString("data_media_item_id"), (ResultReceiver) data.getParcelable("data_result_receiver"), new p(message.replyTo));
                    break;
                case 6:
                    Bundle bundle3 = data.getBundle("data_root_hints");
                    MediaSessionCompat.ensureClassLoader(bundle3);
                    this.f47297a.e(new p(message.replyTo), data.getString("data_package_name"), data.getInt("data_calling_pid"), data.getInt("data_calling_uid"), bundle3);
                    break;
                case 7:
                    this.f47297a.i(new p(message.replyTo));
                    break;
                case 8:
                    Bundle bundle4 = data.getBundle("data_search_extras");
                    MediaSessionCompat.ensureClassLoader(bundle4);
                    this.f47297a.g(data.getString("data_search_query"), bundle4, (ResultReceiver) data.getParcelable("data_result_receiver"), new p(message.replyTo));
                    break;
                case 9:
                    Bundle bundle5 = data.getBundle("data_custom_action_extras");
                    MediaSessionCompat.ensureClassLoader(bundle5);
                    this.f47297a.h(data.getString("data_custom_action"), bundle5, (ResultReceiver) data.getParcelable("data_result_receiver"), new p(message.replyTo));
                    break;
                default:
                    message.toString();
                    break;
            }
        }

        @Override // android.os.Handler
        public boolean sendMessageAtTime(Message message, long j10) {
            Bundle data = message.getData();
            data.setClassLoader(MediaBrowserCompat.class.getClassLoader());
            data.putInt("data_calling_uid", Binder.getCallingUid());
            data.putInt("data_calling_pid", Binder.getCallingPid());
            return super.sendMessageAtTime(message, j10);
        }
    }

    void a(String str, f fVar, IBinder iBinder, Bundle bundle) {
        List<androidx.core.util.p<IBinder, Bundle>> arrayList = fVar.f47213g.get(str);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
        }
        for (androidx.core.util.p<IBinder, Bundle> pVar : arrayList) {
            if (iBinder == pVar.f43661a && androidx.media.a.a(bundle, (Bundle) pVar.f43662b)) {
                return;
            }
        }
        arrayList.add(new androidx.core.util.p<>(iBinder, bundle));
        fVar.f47213g.put(str, arrayList);
        t(str, fVar, bundle, null);
        this.f47187c = null;
    }

    List<MediaBrowserCompat.MediaItem> b(List<MediaBrowserCompat.MediaItem> list, Bundle bundle) {
        if (list == null) {
            return null;
        }
        int i10 = bundle.getInt("android.media.browse.extra.PAGE", -1);
        int i11 = bundle.getInt("android.media.browse.extra.PAGE_SIZE", -1);
        if (i10 == -1 && i11 == -1) {
            return list;
        }
        int i12 = i11 * i10;
        int size = i12 + i11;
        if (i10 < 0 || i11 < 1 || i12 >= list.size()) {
            return Collections.EMPTY_LIST;
        }
        if (size > list.size()) {
            size = list.size();
        }
        return list.subList(i12, size);
    }

    @c1({c1.a.LIBRARY})
    public void c(Context context) {
        attachBaseContext(context);
    }

    public final Bundle d() {
        return this.f47185a.d();
    }

    @Override // android.app.Service
    public void dump(FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
    }

    @o0
    public final g.b e() {
        return this.f47185a.a();
    }

    @q0
    public MediaSessionCompat.Token f() {
        return this.f47189e;
    }

    boolean g(String str, int i10) {
        if (str == null) {
            return false;
        }
        for (String str2 : getPackageManager().getPackagesForUid(i10)) {
            if (str2.equals(str)) {
                return true;
            }
        }
        return false;
    }

    @c1({c1.a.LIBRARY_GROUP})
    public void h(@o0 g.b bVar, @o0 String str, @o0 Bundle bundle) {
        if (bVar == null) {
            throw new IllegalArgumentException("remoteUserInfo cannot be null in notifyChildrenChanged");
        }
        if (str == null) {
            throw new IllegalArgumentException("parentId cannot be null in notifyChildrenChanged");
        }
        if (bundle == null) {
            throw new IllegalArgumentException("options cannot be null in notifyChildrenChanged");
        }
        this.f47185a.i(bVar, str, bundle);
    }

    public void i(@o0 String str) {
        if (str == null) {
            throw new IllegalArgumentException("parentId cannot be null in notifyChildrenChanged");
        }
        this.f47185a.g(str, null);
    }

    public void j(@o0 String str, @o0 Bundle bundle) {
        if (str == null) {
            throw new IllegalArgumentException("parentId cannot be null in notifyChildrenChanged");
        }
        if (bundle == null) {
            throw new IllegalArgumentException("options cannot be null in notifyChildrenChanged");
        }
        this.f47185a.g(str, bundle);
    }

    public void k(@o0 String str, Bundle bundle, @o0 m<Bundle> mVar) {
        mVar.h(null);
    }

    @q0
    public abstract e l(@o0 String str, int i10, @q0 Bundle bundle);

    public abstract void m(@o0 String str, @o0 m<List<MediaBrowserCompat.MediaItem>> mVar);

    public void n(@o0 String str, @o0 m<List<MediaBrowserCompat.MediaItem>> mVar, @o0 Bundle bundle) {
        mVar.k(1);
        m(str, mVar);
    }

    public void o(String str, @o0 m<MediaBrowserCompat.MediaItem> mVar) {
        mVar.k(2);
        mVar.j(null);
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return this.f47185a.onBind(intent);
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        if (Build.VERSION.SDK_INT >= 28) {
            this.f47185a = new k();
        } else {
            this.f47185a = new j();
        }
        this.f47185a.onCreate();
    }

    public void p(@o0 String str, Bundle bundle, @o0 m<List<MediaBrowserCompat.MediaItem>> mVar) {
        mVar.k(4);
        mVar.j(null);
    }

    @c1({c1.a.LIBRARY_GROUP})
    public void q(String str, Bundle bundle) {
    }

    @c1({c1.a.LIBRARY_GROUP})
    public void r(String str) {
    }

    void s(String str, Bundle bundle, f fVar, ResultReceiver resultReceiver) {
        d dVar = new d(str, resultReceiver);
        this.f47187c = fVar;
        k(str, bundle, dVar);
        this.f47187c = null;
        if (dVar.d()) {
            return;
        }
        throw new IllegalStateException("onCustomAction must call detach() or sendResult() or sendError() before returning for action=" + str + " extras=" + bundle);
    }

    void t(String str, f fVar, Bundle bundle, Bundle bundle2) {
        a aVar = new a(str, fVar, str, bundle, bundle2);
        this.f47187c = fVar;
        if (bundle == null) {
            m(str, aVar);
        } else {
            n(str, aVar, bundle);
        }
        this.f47187c = null;
        if (!aVar.d()) {
            throw new IllegalStateException(v0.a(new StringBuilder("onLoadChildren must call detach() or sendResult() before returning for package="), fVar.f47207a, " id=", str));
        }
    }

    void u(String str, f fVar, ResultReceiver resultReceiver) {
        b bVar = new b(str, resultReceiver);
        this.f47187c = fVar;
        o(str, bVar);
        this.f47187c = null;
        if (!bVar.d()) {
            throw new IllegalStateException(q2.a("onLoadItem must call detach() or sendResult() before returning for id=", str));
        }
    }

    void v(String str, Bundle bundle, f fVar, ResultReceiver resultReceiver) {
        c cVar = new c(str, resultReceiver);
        this.f47187c = fVar;
        p(str, bundle, cVar);
        this.f47187c = null;
        if (!cVar.d()) {
            throw new IllegalStateException(q2.a("onSearch must call detach() or sendResult() before returning for query=", str));
        }
    }

    boolean w(String str, f fVar, IBinder iBinder) {
        try {
            if (iBinder == null) {
                return fVar.f47213g.remove(str) != null;
            }
            List<androidx.core.util.p<IBinder, Bundle>> list = fVar.f47213g.get(str);
            if (list != null) {
                Iterator<androidx.core.util.p<IBinder, Bundle>> it = list.iterator();
                while (it.hasNext()) {
                    if (iBinder == it.next().f43661a) {
                        it.remove();
                        z = true;
                    }
                }
                if (list.size() == 0) {
                    fVar.f47213g.remove(str);
                }
            }
            return z;
        } finally {
            this.f47187c = null;
        }
    }

    public void x(MediaSessionCompat.Token token) {
        if (token == null) {
            throw new IllegalArgumentException("Session token may not be null.");
        }
        if (this.f47189e != null) {
            throw new IllegalStateException("The session token has already been set.");
        }
        this.f47189e = token;
        this.f47185a.h(token);
    }
}