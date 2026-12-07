package com.nostra13.universalimageloader.core.imageaware;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import com.nostra13.universalimageloader.core.assist.e;
import com.nostra13.universalimageloader.core.assist.h;

/* JADX INFO: compiled from: NonViewAware.java */
/* JADX INFO: loaded from: classes5.dex */
public class c implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final String f93363a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final e f93364b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final h f93365c;

    public c(e eVar, h hVar) {
        this(null, eVar, hVar);
    }

    @Override // com.nostra13.universalimageloader.core.imageaware.a
    public h a() {
        return this.f93365c;
    }

    @Override // com.nostra13.universalimageloader.core.imageaware.a
    public boolean b(Bitmap bitmap) {
        return true;
    }

    @Override // com.nostra13.universalimageloader.core.imageaware.a
    public View c() {
        return null;
    }

    @Override // com.nostra13.universalimageloader.core.imageaware.a
    public boolean d(Drawable drawable) {
        return true;
    }

    @Override // com.nostra13.universalimageloader.core.imageaware.a
    public boolean e() {
        return false;
    }

    @Override // com.nostra13.universalimageloader.core.imageaware.a
    public int getHeight() {
        return this.f93364b.a();
    }

    @Override // com.nostra13.universalimageloader.core.imageaware.a
    public int getId() {
        return TextUtils.isEmpty(this.f93363a) ? super.hashCode() : this.f93363a.hashCode();
    }

    @Override // com.nostra13.universalimageloader.core.imageaware.a
    public int getWidth() {
        return this.f93364b.b();
    }

    public c(String str, e eVar, h hVar) {
        if (eVar == null) {
            throw new IllegalArgumentException("imageSize must not be null");
        }
        if (hVar == null) {
            throw new IllegalArgumentException("scaleType must not be null");
        }
        this.f93363a = str;
        this.f93364b = eVar;
        this.f93365c = hVar;
    }
}