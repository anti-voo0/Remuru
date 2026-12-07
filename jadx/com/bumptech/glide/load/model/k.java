package com.bumptech.glide.load.model;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.o0;
import com.bumptech.glide.load.data.d;
import com.bumptech.glide.load.model.n;
import java.io.File;
import java.io.FileNotFoundException;

/* JADX INFO: compiled from: MediaStoreFileLoader.java */
/* JADX INFO: loaded from: classes3.dex */
public final class k implements n<Uri, File> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f75547a;

    /* JADX INFO: compiled from: MediaStoreFileLoader.java */
    public static final class a implements o<Uri, File> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f75548a;

        public a(Context context) {
            this.f75548a = context;
        }

        @Override // com.bumptech.glide.load.model.o
        public void b() {
        }

        @Override // com.bumptech.glide.load.model.o
        @o0
        public n<Uri, File> c(r rVar) {
            return new k(this.f75548a);
        }
    }

    /* JADX INFO: compiled from: MediaStoreFileLoader.java */
    private static class b implements com.bumptech.glide.load.data.d<File> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final String[] f75549c = {"_data"};

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f75550a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Uri f75551b;

        b(Context context, Uri uri) {
            this.f75550a = context;
            this.f75551b = uri;
        }

        @Override // com.bumptech.glide.load.data.d
        @o0
        public Class<File> a() {
            return File.class;
        }

        @Override // com.bumptech.glide.load.data.d
        public void b() {
        }

        @Override // com.bumptech.glide.load.data.d
        @o0
        public com.bumptech.glide.load.a c() {
            return com.bumptech.glide.load.a.LOCAL;
        }

        @Override // com.bumptech.glide.load.data.d
        public void cancel() {
        }

        @Override // com.bumptech.glide.load.data.d
        public void d(@o0 com.bumptech.glide.h hVar, @o0 d.a<? super File> aVar) {
            Cursor cursorQuery = this.f75550a.getContentResolver().query(this.f75551b, f75549c, null, null, null);
            if (cursorQuery != null) {
                try {
                    string = cursorQuery.moveToFirst() ? cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_data")) : null;
                    cursorQuery.close();
                } catch (Throwable th) {
                    cursorQuery.close();
                    throw th;
                }
            }
            if (!TextUtils.isEmpty(string)) {
                aVar.e(new File(string));
                return;
            }
            aVar.f(new FileNotFoundException("Failed to find file path for: " + this.f75551b));
        }
    }

    public k(Context context) {
        this.f75547a = context;
    }

    @Override // com.bumptech.glide.load.model.n
    public boolean b(@o0 Uri uri) {
        return com.bumptech.glide.load.data.mediastore.b.b(uri);
    }

    @Override // com.bumptech.glide.load.model.n
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public n.a<File> a(@o0 Uri uri, int i10, int i11, @o0 com.bumptech.glide.load.i iVar) {
        return new n.a<>(new com.bumptech.glide.signature.e(uri), new b(this.f75547a, uri));
    }

    public boolean d(@o0 Uri uri) {
        return com.bumptech.glide.load.data.mediastore.b.b(uri);
    }
}