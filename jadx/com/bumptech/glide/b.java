package com.bumptech.glide;

import android.app.Activity;
import android.app.Fragment;
import android.content.ComponentCallbacks2;
import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import android.view.View;
import androidx.annotation.b0;
import androidx.annotation.m1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.fragment.app.FragmentActivity;
import b5.a;
import com.bumptech.glide.load.data.k;
import com.bumptech.glide.load.data.m;
import com.bumptech.glide.load.engine.prefill.d;
import com.bumptech.glide.load.model.a;
import com.bumptech.glide.load.model.b;
import com.bumptech.glide.load.model.d;
import com.bumptech.glide.load.model.e;
import com.bumptech.glide.load.model.f;
import com.bumptech.glide.load.model.k;
import com.bumptech.glide.load.model.s;
import com.bumptech.glide.load.model.stream.b;
import com.bumptech.glide.load.model.stream.c;
import com.bumptech.glide.load.model.stream.d;
import com.bumptech.glide.load.model.stream.e;
import com.bumptech.glide.load.model.stream.f;
import com.bumptech.glide.load.model.stream.i;
import com.bumptech.glide.load.model.t;
import com.bumptech.glide.load.model.u;
import com.bumptech.glide.load.model.v;
import com.bumptech.glide.load.model.w;
import com.bumptech.glide.load.model.x;
import com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser;
import com.bumptech.glide.load.resource.bitmap.e0;
import com.bumptech.glide.load.resource.bitmap.g0;
import com.bumptech.glide.load.resource.bitmap.i0;
import com.bumptech.glide.load.resource.bitmap.p;
import com.bumptech.glide.load.resource.bitmap.s;
import com.bumptech.glide.load.resource.bitmap.x;
import com.bumptech.glide.load.resource.bitmap.z;
import java.io.File;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.net.URL;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: Glide.java */
/* JADX INFO: loaded from: classes3.dex */
public class b implements ComponentCallbacks2 {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final String f74666m = "image_manager_disk_cache";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final String f74667n = "Glide";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static volatile b f74668o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static volatile boolean f74669p;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.bumptech.glide.load.engine.k f74670a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.bumptech.glide.load.engine.bitmap_recycle.e f74671b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.bumptech.glide.load.engine.cache.j f74672c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final d f74673d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Registry f74674e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.bumptech.glide.load.engine.bitmap_recycle.b f74675f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final com.bumptech.glide.manager.l f74676g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final com.bumptech.glide.manager.d f74677h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final a f74679j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @q0
    @b0("this")
    private com.bumptech.glide.load.engine.prefill.b f74681l;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final List<k> f74678i = new ArrayList();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private f f74680k = f.NORMAL;

    /* JADX INFO: compiled from: Glide.java */
    public interface a {
        @o0
        com.bumptech.glide.request.h build();
    }

    b(@o0 Context context, @o0 com.bumptech.glide.load.engine.k kVar, @o0 com.bumptech.glide.load.engine.cache.j jVar, @o0 com.bumptech.glide.load.engine.bitmap_recycle.e eVar, @o0 com.bumptech.glide.load.engine.bitmap_recycle.b bVar, @o0 com.bumptech.glide.manager.l lVar, @o0 com.bumptech.glide.manager.d dVar, int i10, @o0 a aVar, @o0 Map<Class<?>, l<?, ?>> map, @o0 List<com.bumptech.glide.request.g<Object>> list, boolean z10, boolean z11) {
        com.bumptech.glide.load.k jVar2;
        com.bumptech.glide.load.k e0Var;
        this.f74670a = kVar;
        this.f74671b = eVar;
        this.f74675f = bVar;
        this.f74672c = jVar;
        this.f74676g = lVar;
        this.f74677h = dVar;
        this.f74679j = aVar;
        Resources resources = context.getResources();
        Registry registry = new Registry();
        this.f74674e = registry;
        registry.t(new DefaultImageHeaderParser());
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 27) {
            registry.t(new s());
        }
        List listG = registry.g();
        com.bumptech.glide.load.resource.gif.a aVar2 = new com.bumptech.glide.load.resource.gif.a(context, listG, eVar, bVar);
        com.bumptech.glide.load.k<ParcelFileDescriptor, Bitmap> kVarH = i0.h(eVar);
        p pVar = new p(registry.g(), resources.getDisplayMetrics(), eVar, bVar);
        if (!z11 || i11 < 28) {
            jVar2 = new com.bumptech.glide.load.resource.bitmap.j(pVar);
            e0Var = new e0(pVar, bVar);
        } else {
            e0Var = new x();
            jVar2 = new com.bumptech.glide.load.resource.bitmap.k();
        }
        com.bumptech.glide.load.resource.drawable.e eVar2 = new com.bumptech.glide.load.resource.drawable.e(context);
        s.c cVar = new s.c(resources);
        s.d dVar2 = new s.d(resources);
        s.b bVar2 = new s.b(resources);
        s.a aVar3 = new s.a(resources);
        com.bumptech.glide.load.resource.bitmap.e eVar3 = new com.bumptech.glide.load.resource.bitmap.e(bVar);
        com.bumptech.glide.load.resource.transcode.a aVar4 = new com.bumptech.glide.load.resource.transcode.a();
        com.bumptech.glide.load.resource.transcode.d dVar3 = new com.bumptech.glide.load.resource.transcode.d();
        ContentResolver contentResolver = context.getContentResolver();
        registry.a(ByteBuffer.class, new com.bumptech.glide.load.model.c());
        registry.a(InputStream.class, new t(bVar));
        registry.e("Bitmap", ByteBuffer.class, Bitmap.class, jVar2);
        registry.e("Bitmap", InputStream.class, Bitmap.class, e0Var);
        registry.e("Bitmap", ParcelFileDescriptor.class, Bitmap.class, new z(pVar));
        registry.e("Bitmap", ParcelFileDescriptor.class, Bitmap.class, kVarH);
        registry.e("Bitmap", AssetFileDescriptor.class, Bitmap.class, i0.c(eVar));
        registry.d(Bitmap.class, Bitmap.class, v.a.a());
        registry.e("Bitmap", Bitmap.class, Bitmap.class, new g0());
        registry.b(Bitmap.class, eVar3);
        registry.e("BitmapDrawable", ByteBuffer.class, BitmapDrawable.class, new com.bumptech.glide.load.resource.bitmap.a(resources, jVar2));
        registry.e("BitmapDrawable", InputStream.class, BitmapDrawable.class, new com.bumptech.glide.load.resource.bitmap.a(resources, e0Var));
        registry.e("BitmapDrawable", ParcelFileDescriptor.class, BitmapDrawable.class, new com.bumptech.glide.load.resource.bitmap.a(resources, kVarH));
        registry.b(BitmapDrawable.class, new com.bumptech.glide.load.resource.bitmap.b(eVar, eVar3));
        registry.e("Gif", InputStream.class, com.bumptech.glide.load.resource.gif.c.class, new com.bumptech.glide.load.resource.gif.j(listG, aVar2, bVar));
        registry.e("Gif", ByteBuffer.class, com.bumptech.glide.load.resource.gif.c.class, aVar2);
        registry.b(com.bumptech.glide.load.resource.gif.c.class, new com.bumptech.glide.load.resource.gif.d());
        registry.d(com.bumptech.glide.gifdecoder.a.class, com.bumptech.glide.gifdecoder.a.class, v.a.a());
        registry.e("Bitmap", com.bumptech.glide.gifdecoder.a.class, Bitmap.class, new com.bumptech.glide.load.resource.gif.h(eVar));
        registry.c(Uri.class, Drawable.class, eVar2);
        registry.c(Uri.class, Bitmap.class, new com.bumptech.glide.load.resource.bitmap.b0(eVar2, eVar));
        registry.u(new a.C0679a());
        registry.d(File.class, ByteBuffer.class, new d.b());
        registry.d(File.class, InputStream.class, new f.e());
        registry.c(File.class, File.class, new c5.a());
        registry.d(File.class, ParcelFileDescriptor.class, new f.b());
        registry.d(File.class, File.class, v.a.a());
        registry.u(new k.a(bVar));
        registry.u(new m.a());
        Class cls = Integer.TYPE;
        registry.d(cls, InputStream.class, cVar);
        registry.d(cls, ParcelFileDescriptor.class, bVar2);
        registry.d(Integer.class, InputStream.class, cVar);
        registry.d(Integer.class, ParcelFileDescriptor.class, bVar2);
        registry.d(Integer.class, Uri.class, dVar2);
        registry.d(cls, AssetFileDescriptor.class, aVar3);
        registry.d(Integer.class, AssetFileDescriptor.class, aVar3);
        registry.d(cls, Uri.class, dVar2);
        registry.d(String.class, InputStream.class, new e.c());
        registry.d(Uri.class, InputStream.class, new e.c());
        registry.d(String.class, InputStream.class, new u.c());
        registry.d(String.class, ParcelFileDescriptor.class, new u.b());
        registry.d(String.class, AssetFileDescriptor.class, new u.a());
        registry.d(Uri.class, InputStream.class, new c.a());
        registry.d(Uri.class, InputStream.class, new a.c(context.getAssets()));
        registry.d(Uri.class, ParcelFileDescriptor.class, new a.b(context.getAssets()));
        registry.d(Uri.class, InputStream.class, new d.a(context));
        registry.d(Uri.class, InputStream.class, new e.a(context));
        if (i11 >= 29) {
            registry.d(Uri.class, InputStream.class, new f.c(context));
            registry.d(Uri.class, ParcelFileDescriptor.class, new f.b(context));
        }
        registry.d(Uri.class, InputStream.class, new w.d(contentResolver));
        registry.d(Uri.class, ParcelFileDescriptor.class, new w.b(contentResolver));
        registry.d(Uri.class, AssetFileDescriptor.class, new w.a(contentResolver));
        registry.d(Uri.class, InputStream.class, new x.a());
        registry.d(URL.class, InputStream.class, new i.a());
        registry.d(Uri.class, File.class, new k.a(context));
        registry.d(com.bumptech.glide.load.model.g.class, InputStream.class, new b.a());
        registry.d(byte[].class, ByteBuffer.class, new b.a());
        registry.d(byte[].class, InputStream.class, new b.d());
        registry.d(Uri.class, Uri.class, v.a.a());
        registry.d(Drawable.class, Drawable.class, v.a.a());
        registry.c(Drawable.class, Drawable.class, new com.bumptech.glide.load.resource.drawable.f());
        registry.x(Bitmap.class, BitmapDrawable.class, new com.bumptech.glide.load.resource.transcode.b(resources));
        registry.x(Bitmap.class, byte[].class, aVar4);
        registry.x(Drawable.class, byte[].class, new com.bumptech.glide.load.resource.transcode.c(eVar, aVar4, dVar3));
        registry.x(com.bumptech.glide.load.resource.gif.c.class, byte[].class, dVar3);
        com.bumptech.glide.load.k<ByteBuffer, Bitmap> kVarD = i0.d(eVar);
        registry.c(ByteBuffer.class, Bitmap.class, kVarD);
        registry.c(ByteBuffer.class, BitmapDrawable.class, new com.bumptech.glide.load.resource.bitmap.a(resources, kVarD));
        this.f74673d = new d(context, bVar, registry, new com.bumptech.glide.request.target.k(), aVar, map, list, kVar, z10, i10);
    }

    @o0
    public static k B(@o0 Activity activity) {
        return o(activity).i(activity);
    }

    @o0
    @Deprecated
    public static k C(@o0 Fragment fragment) {
        return o(fragment.getActivity()).j(fragment);
    }

    @o0
    public static k D(@o0 Context context) {
        return o(context).k(context);
    }

    @o0
    public static k E(@o0 View view) {
        return o(view.getContext()).l(view);
    }

    @o0
    public static k F(@o0 androidx.fragment.app.Fragment fragment) {
        return o(fragment.getContext()).m(fragment);
    }

    @o0
    public static k G(@o0 FragmentActivity fragmentActivity) {
        return o(fragmentActivity).n(fragmentActivity);
    }

    @b0("Glide.class")
    private static void a(@o0 Context context, @q0 GeneratedAppGlideModule generatedAppGlideModule) {
        if (f74669p) {
            throw new IllegalStateException("You cannot call Glide.get() in registerComponents(), use the provided Glide instance instead");
        }
        f74669p = true;
        r(context, generatedAppGlideModule);
        f74669p = false;
    }

    @o0
    public static b d(@o0 Context context) {
        if (f74668o == null) {
            GeneratedAppGlideModule generatedAppGlideModuleE = e(context.getApplicationContext());
            synchronized (b.class) {
                try {
                    if (f74668o == null) {
                        a(context, generatedAppGlideModuleE);
                    }
                } finally {
                }
            }
        }
        return f74668o;
    }

    @q0
    private static GeneratedAppGlideModule e(Context context) {
        try {
            return (GeneratedAppGlideModule) Class.forName("com.bumptech.glide.GeneratedAppGlideModuleImpl").getDeclaredConstructor(Context.class).newInstance(context.getApplicationContext());
        } catch (ClassNotFoundException unused) {
            Log.isLoggable("Glide", 5);
            return null;
        } catch (IllegalAccessException e10) {
            y(e10);
            throw null;
        } catch (InstantiationException e11) {
            y(e11);
            throw null;
        } catch (NoSuchMethodException e12) {
            y(e12);
            throw null;
        } catch (InvocationTargetException e13) {
            y(e13);
            throw null;
        }
    }

    @q0
    public static File k(@o0 Context context) {
        return l(context, "image_manager_disk_cache");
    }

    @q0
    public static File l(@o0 Context context, @o0 String str) {
        File cacheDir = context.getCacheDir();
        if (cacheDir == null) {
            Log.isLoggable("Glide", 6);
            return null;
        }
        File file = new File(cacheDir, str);
        if (file.mkdirs() || (file.exists() && file.isDirectory())) {
            return file;
        }
        return null;
    }

    @o0
    private static com.bumptech.glide.manager.l o(@q0 Context context) {
        com.bumptech.glide.util.k.e(context, "You cannot start a load on a not yet attached View or a Fragment where getActivity() returns null (which usually occurs when getActivity() is called before the Fragment is attached or after the Fragment is destroyed).");
        return d(context).n();
    }

    @m1
    public static void p(@o0 Context context, @o0 c cVar) {
        GeneratedAppGlideModule generatedAppGlideModuleE = e(context);
        synchronized (b.class) {
            try {
                if (f74668o != null) {
                    x();
                }
                s(context, cVar, generatedAppGlideModuleE);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @m1
    @Deprecated
    public static synchronized void q(b bVar) {
        try {
            if (f74668o != null) {
                x();
            }
            f74668o = bVar;
        } catch (Throwable th) {
            throw th;
        }
    }

    @b0("Glide.class")
    private static void r(@o0 Context context, @q0 GeneratedAppGlideModule generatedAppGlideModule) {
        s(context, new c(), generatedAppGlideModule);
    }

    @b0("Glide.class")
    private static void s(@o0 Context context, @o0 c cVar, @q0 GeneratedAppGlideModule generatedAppGlideModule) {
        Context applicationContext = context.getApplicationContext();
        List list = Collections.EMPTY_LIST;
        List<com.bumptech.glide.module.c> listA = new com.bumptech.glide.module.e(applicationContext).a();
        if (generatedAppGlideModule != null && !generatedAppGlideModule.d().isEmpty()) {
            Set setD = generatedAppGlideModule.d();
            Iterator<com.bumptech.glide.module.c> it = listA.iterator();
            while (it.hasNext()) {
                com.bumptech.glide.module.c next = it.next();
                if (setD.contains(next.getClass())) {
                    if (Log.isLoggable("Glide", 3)) {
                        next.toString();
                    }
                    it.remove();
                }
            }
        }
        if (Log.isLoggable("Glide", 3)) {
            Iterator<com.bumptech.glide.module.c> it2 = listA.iterator();
            while (it2.hasNext()) {
                it2.next().getClass().toString();
            }
        }
        cVar.t(null);
        Iterator<com.bumptech.glide.module.c> it3 = listA.iterator();
        while (it3.hasNext()) {
            it3.next().a(applicationContext, cVar);
        }
        b bVarB = cVar.b(applicationContext);
        for (com.bumptech.glide.module.c cVar2 : listA) {
            try {
                cVar2.b(applicationContext, bVarB, bVarB.f74674e);
            } catch (AbstractMethodError e10) {
                throw new IllegalStateException("Attempting to register a Glide v3 module. If you see this, you or one of your dependencies may be including Glide v3 even though you're using Glide v4. You'll need to find and remove (or update) the offending dependency. The v3 module name is: ".concat(cVar2.getClass().getName()), e10);
            }
        }
        applicationContext.registerComponentCallbacks(bVarB);
        f74668o = bVarB;
    }

    @m1
    public static synchronized void x() {
        try {
            if (f74668o != null) {
                f74668o.i().getApplicationContext().unregisterComponentCallbacks(f74668o);
                f74668o.f74670a.m();
            }
            f74668o = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    private static void y(Exception exc) {
        throw new IllegalStateException("GeneratedAppGlideModuleImpl is implemented incorrectly. If you've manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation.", exc);
    }

    void A(k kVar) {
        synchronized (this.f74678i) {
            try {
                if (!this.f74678i.contains(kVar)) {
                    throw new IllegalStateException("Cannot unregister not yet registered manager");
                }
                this.f74678i.remove(kVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void b() {
        com.bumptech.glide.util.m.a();
        this.f74670a.e();
    }

    public void c() {
        com.bumptech.glide.util.m.b();
        this.f74672c.c();
        this.f74671b.c();
        this.f74675f.c();
    }

    @o0
    public com.bumptech.glide.load.engine.bitmap_recycle.b f() {
        return this.f74675f;
    }

    @o0
    public com.bumptech.glide.load.engine.bitmap_recycle.e g() {
        return this.f74671b;
    }

    com.bumptech.glide.manager.d h() {
        return this.f74677h;
    }

    @o0
    public Context i() {
        return this.f74673d.getBaseContext();
    }

    @o0
    d j() {
        return this.f74673d;
    }

    @o0
    public Registry m() {
        return this.f74674e;
    }

    @o0
    public com.bumptech.glide.manager.l n() {
        return this.f74676g;
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
        c();
    }

    @Override // android.content.ComponentCallbacks2
    public void onTrimMemory(int i10) {
        z(i10);
    }

    public synchronized void t(@o0 d.a... aVarArr) {
        try {
            if (this.f74681l == null) {
                this.f74681l = new com.bumptech.glide.load.engine.prefill.b(this.f74672c, this.f74671b, (com.bumptech.glide.load.b) this.f74679j.build().M().a(p.f75739g));
            }
            this.f74681l.c(aVarArr);
        } catch (Throwable th) {
            throw th;
        }
    }

    void u(k kVar) {
        synchronized (this.f74678i) {
            try {
                if (this.f74678i.contains(kVar)) {
                    throw new IllegalStateException("Cannot register already registered manager");
                }
                this.f74678i.add(kVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    boolean v(@o0 com.bumptech.glide.request.target.p<?> pVar) {
        synchronized (this.f74678i) {
            try {
                Iterator<k> it = this.f74678i.iterator();
                while (it.hasNext()) {
                    if (it.next().Q(pVar)) {
                        return true;
                    }
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @o0
    public f w(@o0 f fVar) {
        com.bumptech.glide.util.m.b();
        this.f74672c.d(fVar.a());
        this.f74671b.d(fVar.a());
        f fVar2 = this.f74680k;
        this.f74680k = fVar;
        return fVar2;
    }

    public void z(int i10) {
        com.bumptech.glide.util.m.b();
        Iterator<k> it = this.f74678i.iterator();
        while (it.hasNext()) {
            it.next().onTrimMemory(i10);
        }
        this.f74672c.b(i10);
        this.f74671b.b(i10);
        this.f74675f.b(i10);
    }
}