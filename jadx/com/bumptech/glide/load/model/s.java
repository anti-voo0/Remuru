package com.bumptech.glide.load.model;

import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import androidx.annotation.o0;
import androidx.annotation.q0;
import com.bumptech.glide.load.model.n;
import java.io.InputStream;

/* JADX INFO: compiled from: ResourceLoader.java */
/* JADX INFO: loaded from: classes3.dex */
public class s<Data> implements n<Integer, Data> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f75584c = "ResourceLoader";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final n<Uri, Data> f75585a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Resources f75586b;

    /* JADX INFO: compiled from: ResourceLoader.java */
    public static final class a implements o<Integer, AssetFileDescriptor> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Resources f75587a;

        public a(Resources resources) {
            this.f75587a = resources;
        }

        @Override // com.bumptech.glide.load.model.o
        public void b() {
        }

        @Override // com.bumptech.glide.load.model.o
        public n<Integer, AssetFileDescriptor> c(r rVar) {
            return new s(this.f75587a, rVar.d(Uri.class, AssetFileDescriptor.class));
        }
    }

    /* JADX INFO: compiled from: ResourceLoader.java */
    public static class b implements o<Integer, ParcelFileDescriptor> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Resources f75588a;

        public b(Resources resources) {
            this.f75588a = resources;
        }

        @Override // com.bumptech.glide.load.model.o
        public void b() {
        }

        @Override // com.bumptech.glide.load.model.o
        @o0
        public n<Integer, ParcelFileDescriptor> c(r rVar) {
            return new s(this.f75588a, rVar.d(Uri.class, ParcelFileDescriptor.class));
        }
    }

    /* JADX INFO: compiled from: ResourceLoader.java */
    public static class c implements o<Integer, InputStream> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Resources f75589a;

        public c(Resources resources) {
            this.f75589a = resources;
        }

        @Override // com.bumptech.glide.load.model.o
        public void b() {
        }

        @Override // com.bumptech.glide.load.model.o
        @o0
        public n<Integer, InputStream> c(r rVar) {
            return new s(this.f75589a, rVar.d(Uri.class, InputStream.class));
        }
    }

    /* JADX INFO: compiled from: ResourceLoader.java */
    public static class d implements o<Integer, Uri> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Resources f75590a;

        public d(Resources resources) {
            this.f75590a = resources;
        }

        @Override // com.bumptech.glide.load.model.o
        public void b() {
        }

        @Override // com.bumptech.glide.load.model.o
        @o0
        public n<Integer, Uri> c(r rVar) {
            return new s(this.f75590a, v.c());
        }
    }

    public s(Resources resources, n<Uri, Data> nVar) {
        this.f75586b = resources;
        this.f75585a = nVar;
    }

    @q0
    private Uri d(Integer num) {
        try {
            return Uri.parse("android.resource://" + this.f75586b.getResourcePackageName(num.intValue()) + '/' + this.f75586b.getResourceTypeName(num.intValue()) + '/' + this.f75586b.getResourceEntryName(num.intValue()));
        } catch (Resources.NotFoundException unused) {
            Log.isLoggable("ResourceLoader", 5);
            return null;
        }
    }

    @Override // com.bumptech.glide.load.model.n
    public /* bridge */ /* synthetic */ boolean b(@o0 Integer num) {
        return true;
    }

    @Override // com.bumptech.glide.load.model.n
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public n.a<Data> a(@o0 Integer num, int i10, int i11, @o0 com.bumptech.glide.load.i iVar) {
        Uri uriD = d(num);
        if (uriD == null) {
            return null;
        }
        return this.f75585a.a(uriD, i10, i11, iVar);
    }

    public boolean e(@o0 Integer num) {
        return true;
    }
}