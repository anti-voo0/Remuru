package com.nostra13.universalimageloader.core.decode;

import android.annotation.TargetApi;
import android.graphics.BitmapFactory;
import com.nostra13.universalimageloader.core.assist.d;
import com.nostra13.universalimageloader.core.assist.e;
import com.nostra13.universalimageloader.core.assist.h;

/* JADX INFO: compiled from: ImageDecodingInfo.java */
/* JADX INFO: loaded from: classes5.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f93212a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f93213b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f93214c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final e f93215d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final d f93216e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final h f93217f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final com.nostra13.universalimageloader.core.download.b f93218g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Object f93219h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final boolean f93220i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final BitmapFactory.Options f93221j;

    public c(String str, String str2, String str3, e eVar, h hVar, com.nostra13.universalimageloader.core.download.b bVar, com.nostra13.universalimageloader.core.c cVar) {
        this.f93212a = str;
        this.f93213b = str2;
        this.f93214c = str3;
        this.f93215d = eVar;
        this.f93216e = cVar.C();
        this.f93217f = hVar;
        this.f93218g = bVar;
        this.f93219h = cVar.x();
        this.f93220i = cVar.H();
        BitmapFactory.Options options = new BitmapFactory.Options();
        this.f93221j = options;
        a(cVar.u(), options);
    }

    private void a(BitmapFactory.Options options, BitmapFactory.Options options2) {
        options2.inDensity = options.inDensity;
        options2.inDither = options.inDither;
        options2.inInputShareable = options.inInputShareable;
        options2.inJustDecodeBounds = options.inJustDecodeBounds;
        options2.inPreferredConfig = options.inPreferredConfig;
        options2.inPurgeable = options.inPurgeable;
        options2.inSampleSize = options.inSampleSize;
        options2.inScaled = options.inScaled;
        options2.inScreenDensity = options.inScreenDensity;
        options2.inTargetDensity = options.inTargetDensity;
        options2.inTempStorage = options.inTempStorage;
        options2.inPreferQualityOverSpeed = options.inPreferQualityOverSpeed;
        options2.inBitmap = options.inBitmap;
        options2.inMutable = options.inMutable;
    }

    @TargetApi(10)
    private void b(BitmapFactory.Options options, BitmapFactory.Options options2) {
        options2.inPreferQualityOverSpeed = options.inPreferQualityOverSpeed;
    }

    @TargetApi(11)
    private void c(BitmapFactory.Options options, BitmapFactory.Options options2) {
        options2.inBitmap = options.inBitmap;
        options2.inMutable = options.inMutable;
    }

    public BitmapFactory.Options d() {
        return this.f93221j;
    }

    public com.nostra13.universalimageloader.core.download.b e() {
        return this.f93218g;
    }

    public Object f() {
        return this.f93219h;
    }

    public String g() {
        return this.f93212a;
    }

    public d h() {
        return this.f93216e;
    }

    public String i() {
        return this.f93213b;
    }

    public String j() {
        return this.f93214c;
    }

    public e k() {
        return this.f93215d;
    }

    public h l() {
        return this.f93217f;
    }

    public boolean m() {
        return this.f93220i;
    }
}