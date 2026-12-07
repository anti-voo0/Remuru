package com.bumptech.glide.load.data.mediastore;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.provider.MediaStore;
import android.util.Log;
import androidx.annotation.m1;
import androidx.annotation.o0;
import com.bumptech.glide.h;
import com.bumptech.glide.load.data.d;
import com.bumptech.glide.load.data.g;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: ThumbFetcher.java */
/* JADX INFO: loaded from: classes3.dex */
public class c implements com.bumptech.glide.load.data.d<InputStream> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f75053d = "MediaStoreThumbFetcher";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Uri f75054a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e f75055b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private InputStream f75056c;

    /* JADX INFO: compiled from: ThumbFetcher.java */
    static class a implements d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ContentResolver f75059a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final String f75058c = "kind = 1 AND image_id = ?";

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final String[] f75057b = {"_data"};

        a(ContentResolver contentResolver) {
            this.f75059a = contentResolver;
        }

        @Override // com.bumptech.glide.load.data.mediastore.d
        public Cursor a(Uri uri) {
            return this.f75059a.query(MediaStore.Images.Thumbnails.EXTERNAL_CONTENT_URI, f75057b, "kind = 1 AND image_id = ?", new String[]{uri.getLastPathSegment()}, null);
        }
    }

    /* JADX INFO: compiled from: ThumbFetcher.java */
    static class b implements d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ContentResolver f75062a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final String f75061c = "kind = 1 AND video_id = ?";

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final String[] f75060b = {"_data"};

        b(ContentResolver contentResolver) {
            this.f75062a = contentResolver;
        }

        @Override // com.bumptech.glide.load.data.mediastore.d
        public Cursor a(Uri uri) {
            return this.f75062a.query(MediaStore.Video.Thumbnails.EXTERNAL_CONTENT_URI, f75060b, "kind = 1 AND video_id = ?", new String[]{uri.getLastPathSegment()}, null);
        }
    }

    @m1
    c(Uri uri, e eVar) {
        this.f75054a = uri;
        this.f75055b = eVar;
    }

    private static c e(Context context, Uri uri, d dVar) {
        return new c(uri, new e(com.bumptech.glide.b.d(context).m().g(), dVar, com.bumptech.glide.b.d(context).f(), context.getContentResolver()));
    }

    public static c f(Context context, Uri uri) {
        return e(context, uri, new a(context.getContentResolver()));
    }

    public static c g(Context context, Uri uri) {
        return e(context, uri, new b(context.getContentResolver()));
    }

    private InputStream h() throws Throwable {
        InputStream inputStreamD = this.f75055b.d(this.f75054a);
        int iA = inputStreamD != null ? this.f75055b.a(this.f75054a) : -1;
        return iA != -1 ? new g(inputStreamD, iA) : inputStreamD;
    }

    @Override // com.bumptech.glide.load.data.d
    @o0
    public Class<InputStream> a() {
        return InputStream.class;
    }

    @Override // com.bumptech.glide.load.data.d
    public void b() {
        InputStream inputStream = this.f75056c;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
        }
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
    public void d(@o0 h hVar, @o0 d.a<? super InputStream> aVar) throws Throwable {
        try {
            InputStream inputStreamH = h();
            this.f75056c = inputStreamH;
            aVar.e(inputStreamH);
        } catch (FileNotFoundException e10) {
            Log.isLoggable("MediaStoreThumbFetcher", 3);
            aVar.f(e10);
        }
    }
}