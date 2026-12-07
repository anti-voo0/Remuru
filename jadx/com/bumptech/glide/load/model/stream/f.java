package com.bumptech.glide.load.model.stream;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.ParcelFileDescriptor;
import android.provider.MediaStore;
import android.text.TextUtils;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.annotation.x0;
import com.bumptech.glide.load.data.d;
import com.bumptech.glide.load.model.n;
import com.bumptech.glide.load.model.o;
import com.bumptech.glide.load.model.r;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.InputStream;

/* JADX INFO: compiled from: QMediaStoreUriLoader.java */
/* JADX INFO: loaded from: classes3.dex */
@x0(29)
public final class f<DataT> implements n<Uri, DataT> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f75602a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final n<File, DataT> f75603b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final n<Uri, DataT> f75604c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Class<DataT> f75605d;

    /* JADX INFO: compiled from: QMediaStoreUriLoader.java */
    private static abstract class a<DataT> implements o<Uri, DataT> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f75606a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Class<DataT> f75607b;

        a(Context context, Class<DataT> cls) {
            this.f75606a = context;
            this.f75607b = cls;
        }

        @Override // com.bumptech.glide.load.model.o
        public final void b() {
        }

        @Override // com.bumptech.glide.load.model.o
        @o0
        public final n<Uri, DataT> c(@o0 r rVar) {
            return new f(this.f75606a, rVar.d(File.class, this.f75607b), rVar.d(Uri.class, this.f75607b), this.f75607b);
        }
    }

    /* JADX INFO: compiled from: QMediaStoreUriLoader.java */
    @x0(29)
    public static final class b extends a<ParcelFileDescriptor> {
        public b(Context context) {
            super(context, ParcelFileDescriptor.class);
        }
    }

    /* JADX INFO: compiled from: QMediaStoreUriLoader.java */
    @x0(29)
    public static final class c extends a<InputStream> {
        public c(Context context) {
            super(context, InputStream.class);
        }
    }

    /* JADX INFO: compiled from: QMediaStoreUriLoader.java */
    private static final class d<DataT> implements com.bumptech.glide.load.data.d<DataT> {

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static final String[] f75608k = {"_data"};

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f75609a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final n<File, DataT> f75610b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final n<Uri, DataT> f75611c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Uri f75612d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int f75613e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final int f75614f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final com.bumptech.glide.load.i f75615g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final Class<DataT> f75616h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private volatile boolean f75617i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        @q0
        private volatile com.bumptech.glide.load.data.d<DataT> f75618j;

        d(Context context, n<File, DataT> nVar, n<Uri, DataT> nVar2, Uri uri, int i10, int i11, com.bumptech.glide.load.i iVar, Class<DataT> cls) {
            this.f75609a = context.getApplicationContext();
            this.f75610b = nVar;
            this.f75611c = nVar2;
            this.f75612d = uri;
            this.f75613e = i10;
            this.f75614f = i11;
            this.f75615g = iVar;
            this.f75616h = cls;
        }

        @q0
        private n.a<DataT> e() throws FileNotFoundException {
            if (Environment.isExternalStorageLegacy()) {
                return this.f75610b.a(h(this.f75612d), this.f75613e, this.f75614f, this.f75615g);
            }
            return this.f75611c.a(g() ? MediaStore.setRequireOriginal(this.f75612d) : this.f75612d, this.f75613e, this.f75614f, this.f75615g);
        }

        @q0
        private com.bumptech.glide.load.data.d<DataT> f() throws FileNotFoundException {
            n.a<DataT> aVarE = e();
            if (aVarE != null) {
                return aVarE.f75561c;
            }
            return null;
        }

        private boolean g() {
            return this.f75609a.checkSelfPermission("android.permission.ACCESS_MEDIA_LOCATION") == 0;
        }

        @o0
        private File h(Uri uri) throws FileNotFoundException {
            try {
                Cursor cursorQuery = this.f75609a.getContentResolver().query(uri, f75608k, null, null, null);
                if (cursorQuery == null || !cursorQuery.moveToFirst()) {
                    throw new FileNotFoundException("Failed to media store entry for: " + uri);
                }
                String string = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_data"));
                if (TextUtils.isEmpty(string)) {
                    throw new FileNotFoundException("File path was empty in media store for: " + uri);
                }
                File file = new File(string);
                cursorQuery.close();
                return file;
            } finally {
            }
        }

        @Override // com.bumptech.glide.load.data.d
        @o0
        public Class<DataT> a() {
            return this.f75616h;
        }

        @Override // com.bumptech.glide.load.data.d
        public void b() {
            com.bumptech.glide.load.data.d<DataT> dVar = this.f75618j;
            if (dVar != null) {
                dVar.b();
            }
        }

        @Override // com.bumptech.glide.load.data.d
        @o0
        public com.bumptech.glide.load.a c() {
            return com.bumptech.glide.load.a.LOCAL;
        }

        @Override // com.bumptech.glide.load.data.d
        public void cancel() {
            this.f75617i = true;
            com.bumptech.glide.load.data.d<DataT> dVar = this.f75618j;
            if (dVar != null) {
                dVar.cancel();
            }
        }

        @Override // com.bumptech.glide.load.data.d
        public void d(@o0 com.bumptech.glide.h hVar, @o0 d.a<? super DataT> aVar) {
            try {
                com.bumptech.glide.load.data.d<DataT> dVarF = f();
                if (dVarF == null) {
                    aVar.f(new IllegalArgumentException("Failed to build fetcher for: " + this.f75612d));
                } else {
                    this.f75618j = dVarF;
                    if (this.f75617i) {
                        cancel();
                    } else {
                        dVarF.d(hVar, aVar);
                    }
                }
            } catch (FileNotFoundException e10) {
                aVar.f(e10);
            }
        }
    }

    f(Context context, n<File, DataT> nVar, n<Uri, DataT> nVar2, Class<DataT> cls) {
        this.f75602a = context.getApplicationContext();
        this.f75603b = nVar;
        this.f75604c = nVar2;
        this.f75605d = cls;
    }

    @Override // com.bumptech.glide.load.model.n
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public n.a<DataT> a(@o0 Uri uri, int i10, int i11, @o0 com.bumptech.glide.load.i iVar) {
        return new n.a<>(new com.bumptech.glide.signature.e(uri), new d(this.f75602a, this.f75603b, this.f75604c, uri, i10, i11, iVar, this.f75605d));
    }

    @Override // com.bumptech.glide.load.model.n
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean b(@o0 Uri uri) {
        return Build.VERSION.SDK_INT >= 29 && com.bumptech.glide.load.data.mediastore.b.b(uri);
    }
}