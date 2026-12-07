package com.bumptech.glide.load.data;

import android.content.ContentResolver;
import android.net.Uri;
import android.util.Log;
import androidx.annotation.o0;
import com.bumptech.glide.load.data.d;
import java.io.FileNotFoundException;
import java.io.IOException;

/* JADX INFO: compiled from: LocalUriFetcher.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class l<T> implements d<T> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f75045d = "LocalUriFetcher";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Uri f75046a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ContentResolver f75047b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private T f75048c;

    public l(ContentResolver contentResolver, Uri uri) {
        this.f75047b = contentResolver;
        this.f75046a = uri;
    }

    @Override // com.bumptech.glide.load.data.d
    public void b() {
        T t10 = this.f75048c;
        if (t10 != null) {
            try {
                e(t10);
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
    public final void d(@o0 com.bumptech.glide.h hVar, @o0 d.a<? super T> aVar) {
        try {
            T tF = f(this.f75046a, this.f75047b);
            this.f75048c = tF;
            aVar.e(tF);
        } catch (FileNotFoundException e10) {
            Log.isLoggable("LocalUriFetcher", 3);
            aVar.f(e10);
        }
    }

    protected abstract void e(T t10) throws IOException;

    protected abstract T f(Uri uri, ContentResolver contentResolver) throws FileNotFoundException;
}