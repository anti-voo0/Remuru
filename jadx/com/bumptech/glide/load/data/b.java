package com.bumptech.glide.load.data;

import android.content.res.AssetManager;
import android.util.Log;
import androidx.annotation.o0;
import com.bumptech.glide.load.data.d;
import java.io.IOException;

/* JADX INFO: compiled from: AssetPathFetcher.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class b<T> implements d<T> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f75015d = "AssetPathFetcher";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f75016a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AssetManager f75017b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private T f75018c;

    public b(AssetManager assetManager, String str) {
        this.f75017b = assetManager;
        this.f75016a = str;
    }

    @Override // com.bumptech.glide.load.data.d
    public void b() {
        T t10 = this.f75018c;
        if (t10 == null) {
            return;
        }
        try {
            e(t10);
        } catch (IOException unused) {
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
    public void d(@o0 com.bumptech.glide.h hVar, @o0 d.a<? super T> aVar) {
        try {
            T tF = f(this.f75017b, this.f75016a);
            this.f75018c = tF;
            aVar.e(tF);
        } catch (IOException e10) {
            Log.isLoggable("AssetPathFetcher", 3);
            aVar.f(e10);
        }
    }

    protected abstract void e(T t10) throws IOException;

    protected abstract T f(AssetManager assetManager, String str) throws IOException;
}