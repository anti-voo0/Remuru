package androidx.core.app;

import android.annotation.SuppressLint;
import android.app.PendingIntent;
import android.app.RemoteAction;
import android.graphics.drawable.Icon;
import android.os.Build;
import androidx.annotation.c1;
import androidx.annotation.x0;
import androidx.core.graphics.drawable.IconCompat;

/* JADX INFO: loaded from: classes2.dex */
public final class RemoteActionCompat implements androidx.versionedparcelable.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @c1({c1.a.LIBRARY_GROUP})
    public IconCompat f42097a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @c1({c1.a.LIBRARY_GROUP})
    public CharSequence f42098b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @c1({c1.a.LIBRARY_GROUP})
    public CharSequence f42099c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @c1({c1.a.LIBRARY_GROUP})
    public PendingIntent f42100d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @c1({c1.a.LIBRARY_GROUP})
    public boolean f42101e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @c1({c1.a.LIBRARY_GROUP})
    public boolean f42102f;

    @x0(26)
    static class a {
        private a() {
        }

        static RemoteAction a(Icon icon, CharSequence charSequence, CharSequence charSequence2, PendingIntent pendingIntent) {
            return new RemoteAction(icon, charSequence, charSequence2, pendingIntent);
        }

        static PendingIntent b(RemoteAction remoteAction) {
            return remoteAction.getActionIntent();
        }

        static CharSequence c(RemoteAction remoteAction) {
            return remoteAction.getContentDescription();
        }

        static Icon d(RemoteAction remoteAction) {
            return remoteAction.getIcon();
        }

        static CharSequence e(RemoteAction remoteAction) {
            return remoteAction.getTitle();
        }

        static boolean f(RemoteAction remoteAction) {
            return remoteAction.isEnabled();
        }

        static void g(RemoteAction remoteAction, boolean z10) {
            remoteAction.setEnabled(z10);
        }
    }

    @x0(28)
    static class b {
        private b() {
        }

        static void a(RemoteAction remoteAction, boolean z10) {
            remoteAction.setShouldShowIcon(z10);
        }

        static boolean b(RemoteAction remoteAction) {
            return remoteAction.shouldShowIcon();
        }
    }

    public RemoteActionCompat(IconCompat iconCompat, CharSequence charSequence, CharSequence charSequence2, PendingIntent pendingIntent) {
        iconCompat.getClass();
        this.f42097a = iconCompat;
        charSequence.getClass();
        this.f42098b = charSequence;
        charSequence2.getClass();
        this.f42099c = charSequence2;
        pendingIntent.getClass();
        this.f42100d = pendingIntent;
        this.f42101e = true;
        this.f42102f = true;
    }

    @x0(26)
    public static RemoteActionCompat a(RemoteAction remoteAction) {
        remoteAction.getClass();
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat(IconCompat.l(remoteAction.getIcon()), remoteAction.getTitle(), remoteAction.getContentDescription(), remoteAction.getActionIntent());
        remoteActionCompat.f42101e = remoteAction.isEnabled();
        if (Build.VERSION.SDK_INT >= 28) {
            remoteActionCompat.f42102f = b.b(remoteAction);
        }
        return remoteActionCompat;
    }

    public PendingIntent b() {
        return this.f42100d;
    }

    public CharSequence c() {
        return this.f42099c;
    }

    public IconCompat d() {
        return this.f42097a;
    }

    public CharSequence e() {
        return this.f42098b;
    }

    public boolean k() {
        return this.f42101e;
    }

    public void l(boolean z10) {
        this.f42101e = z10;
    }

    public void m(boolean z10) {
        this.f42102f = z10;
    }

    @SuppressLint({"KotlinPropertyAccess"})
    public boolean n() {
        return this.f42102f;
    }

    @x0(26)
    public RemoteAction o() {
        RemoteAction remoteAction = new RemoteAction(this.f42097a.J(), this.f42098b, this.f42099c, this.f42100d);
        remoteAction.setEnabled(this.f42101e);
        if (Build.VERSION.SDK_INT >= 28) {
            b.a(remoteAction, this.f42102f);
        }
        return remoteAction;
    }

    @c1({c1.a.LIBRARY_GROUP})
    public RemoteActionCompat() {
    }

    public RemoteActionCompat(RemoteActionCompat remoteActionCompat) {
        remoteActionCompat.getClass();
        this.f42097a = remoteActionCompat.f42097a;
        this.f42098b = remoteActionCompat.f42098b;
        this.f42099c = remoteActionCompat.f42099c;
        this.f42100d = remoteActionCompat.f42100d;
        this.f42101e = remoteActionCompat.f42101e;
        this.f42102f = remoteActionCompat.f42102f;
    }
}