package androidx.media;

import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.Context;
import android.content.pm.PackageManager;
import android.provider.Settings;
import android.text.TextUtils;
import androidx.annotation.o0;
import androidx.media.g;
import java.util.Objects;

/* JADX INFO: compiled from: MediaSessionManagerImplBase.java */
/* JADX INFO: loaded from: classes2.dex */
class p implements g.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Context f47352a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    ContentResolver f47353b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f47347c = "MediaSessionManager";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f47349e = "android.permission.STATUS_BAR_SERVICE";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f47350f = "android.permission.MEDIA_CONTENT_CONTROL";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f47351g = "enabled_notification_listeners";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final boolean f47348d = g.f47339c;

    /* JADX INFO: compiled from: MediaSessionManagerImplBase.java */
    static class a implements g.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f47354a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f47355b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f47356c;

        a(String str, int i10, int i11) {
            this.f47354a = str;
            this.f47355b = i10;
            this.f47356c = i11;
        }

        @Override // androidx.media.g.c
        public int a() {
            return this.f47356c;
        }

        @Override // androidx.media.g.c
        public int b() {
            return this.f47355b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return TextUtils.equals(this.f47354a, aVar.f47354a) && this.f47355b == aVar.f47355b && this.f47356c == aVar.f47356c;
        }

        @Override // androidx.media.g.c
        public String getPackageName() {
            return this.f47354a;
        }

        public int hashCode() {
            return Objects.hash(this.f47354a, Integer.valueOf(this.f47355b), Integer.valueOf(this.f47356c));
        }
    }

    p(Context context) {
        this.f47352a = context;
        this.f47353b = context.getContentResolver();
    }

    private boolean c(g.c cVar, String str) {
        return cVar.b() < 0 ? this.f47352a.getPackageManager().checkPermission(str, cVar.getPackageName()) == 0 : this.f47352a.checkPermission(str, cVar.b(), cVar.a()) == 0;
    }

    @Override // androidx.media.g.a
    public boolean a(@o0 g.c cVar) {
        try {
            if (this.f47352a.getPackageManager().getApplicationInfo(cVar.getPackageName(), 0).uid == cVar.a()) {
                return c(cVar, "android.permission.STATUS_BAR_SERVICE") || c(cVar, "android.permission.MEDIA_CONTENT_CONTROL") || cVar.a() == 1000 || b(cVar);
            }
            if (f47348d) {
                cVar.getPackageName();
                cVar.a();
            }
            return false;
        } catch (PackageManager.NameNotFoundException unused) {
            if (f47348d) {
                cVar.getPackageName();
            }
            return false;
        }
    }

    boolean b(@o0 g.c cVar) {
        String string = Settings.Secure.getString(this.f47353b, "enabled_notification_listeners");
        if (string != null) {
            for (String str : string.split(":")) {
                ComponentName componentNameUnflattenFromString = ComponentName.unflattenFromString(str);
                if (componentNameUnflattenFromString != null && componentNameUnflattenFromString.getPackageName().equals(cVar.getPackageName())) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // androidx.media.g.a
    public Context getContext() {
        return this.f47352a;
    }
}