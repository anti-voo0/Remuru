package androidx.core.service.quicksettings;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.core.app.i0;

/* JADX INFO: compiled from: PendingIntentActivityWrapper.java */
/* JADX INFO: loaded from: classes2.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f43380a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f43381b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Intent f43382c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f43383d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Bundle f43384e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final PendingIntent f43385f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f43386g;

    public a(Context context, int i10, Intent intent, int i11, boolean z10) {
        this(context, i10, intent, i11, null, z10);
    }

    private PendingIntent a() {
        Bundle bundle = this.f43384e;
        return bundle == null ? i0.e(this.f43380a, this.f43381b, this.f43382c, this.f43383d, this.f43386g) : i0.d(this.f43380a, this.f43381b, this.f43382c, this.f43383d, bundle, this.f43386g);
    }

    public Context b() {
        return this.f43380a;
    }

    public int c() {
        return this.f43383d;
    }

    public Intent d() {
        return this.f43382c;
    }

    public Bundle e() {
        return this.f43384e;
    }

    public PendingIntent f() {
        return this.f43385f;
    }

    public int g() {
        return this.f43381b;
    }

    public boolean h() {
        return this.f43386g;
    }

    public a(Context context, int i10, Intent intent, int i11, Bundle bundle, boolean z10) {
        this.f43380a = context;
        this.f43381b = i10;
        this.f43382c = intent;
        this.f43383d = i11;
        this.f43384e = bundle;
        this.f43386g = z10;
        this.f43385f = a();
    }
}