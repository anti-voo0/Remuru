package androidx.media.app;

import android.app.Notification;
import android.app.PendingIntent;
import android.media.session.MediaSession;
import android.os.Bundle;
import android.os.Parcelable;
import android.support.v4.media.session.MediaSessionCompat;
import android.widget.RemoteViews;
import androidx.annotation.c1;
import androidx.annotation.x0;
import androidx.core.app.u;
import androidx.core.app.y;
import androidx.media.q;

/* JADX INFO: compiled from: NotificationCompat.java */
/* JADX INFO: loaded from: classes2.dex */
public class a {

    /* JADX INFO: renamed from: androidx.media.app.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: NotificationCompat.java */
    public static class C0424a extends b {
        private void L(RemoteViews remoteViews) {
            remoteViews.setInt(q.e.f47439z, "setBackgroundColor", this.f42642a.r() != 0 ? this.f42642a.r() : this.f42642a.f42547a.getResources().getColor(q.b.f47371c));
        }

        @Override // androidx.media.app.a.b
        int E(int i10) {
            return i10 <= 3 ? q.g.f47449h : q.g.f47447f;
        }

        @Override // androidx.media.app.a.b
        int F() {
            return this.f42642a.s() != null ? q.g.f47454m : q.g.f47453l;
        }

        @Override // androidx.media.app.a.b, androidx.core.app.y.AbstractC0335y
        @c1({c1.a.LIBRARY_GROUP})
        public void b(u uVar) {
            uVar.a().setStyle(A(new Notification.DecoratedMediaCustomViewStyle()));
        }

        @Override // androidx.media.app.a.b, androidx.core.app.y.AbstractC0335y
        @c1({c1.a.LIBRARY_GROUP})
        public RemoteViews v(u uVar) {
            return null;
        }

        @Override // androidx.media.app.a.b, androidx.core.app.y.AbstractC0335y
        @c1({c1.a.LIBRARY_GROUP})
        public RemoteViews w(u uVar) {
            return null;
        }

        @Override // androidx.core.app.y.AbstractC0335y
        @c1({c1.a.LIBRARY_GROUP})
        public RemoteViews x(u uVar) {
            return null;
        }
    }

    private a() {
    }

    /* JADX INFO: compiled from: NotificationCompat.java */
    public static class b extends y.AbstractC0335y {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final int f47299i = 3;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final int f47300j = 5;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int[] f47301e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        MediaSessionCompat.Token f47302f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        boolean f47303g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        PendingIntent f47304h;

        public b() {
        }

        private RemoteViews D(y.b bVar) {
            boolean z10 = bVar.a() == null;
            RemoteViews remoteViews = new RemoteViews(this.f42642a.f42547a.getPackageName(), q.g.f47444c);
            remoteViews.setImageViewResource(q.e.f47414a, bVar.e());
            if (!z10) {
                remoteViews.setOnClickPendingIntent(q.e.f47414a, bVar.a());
            }
            remoteViews.setContentDescription(q.e.f47414a, bVar.j());
            return remoteViews;
        }

        public static MediaSessionCompat.Token G(Notification notification) {
            Parcelable parcelable;
            Bundle bundle = notification.extras;
            if (bundle == null || (parcelable = bundle.getParcelable("android.mediaSession")) == null) {
                return null;
            }
            return MediaSessionCompat.Token.fromToken(parcelable);
        }

        @x0(21)
        Notification.MediaStyle A(Notification.MediaStyle mediaStyle) {
            int[] iArr = this.f47301e;
            if (iArr != null) {
                mediaStyle.setShowActionsInCompactView(iArr);
            }
            MediaSessionCompat.Token token = this.f47302f;
            if (token != null) {
                mediaStyle.setMediaSession((MediaSession.Token) token.getToken());
            }
            return mediaStyle;
        }

        RemoteViews B() {
            int iMin = Math.min(this.f42642a.f42548b.size(), 5);
            RemoteViews remoteViewsC = c(false, E(iMin), false);
            remoteViewsC.removeAllViews(q.e.f47432s);
            if (iMin > 0) {
                for (int i10 = 0; i10 < iMin; i10++) {
                    remoteViewsC.addView(q.e.f47432s, D((y.b) this.f42642a.f42548b.get(i10)));
                }
            }
            if (!this.f47303g) {
                remoteViewsC.setViewVisibility(q.e.f47422i, 8);
                return remoteViewsC;
            }
            remoteViewsC.setViewVisibility(q.e.f47422i, 0);
            remoteViewsC.setInt(q.e.f47422i, "setAlpha", this.f42642a.f42547a.getResources().getInteger(q.f.f47440a));
            remoteViewsC.setOnClickPendingIntent(q.e.f47422i, this.f47304h);
            return remoteViewsC;
        }

        RemoteViews C() {
            RemoteViews remoteViewsC = c(false, F(), true);
            int size = this.f42642a.f42548b.size();
            int[] iArr = this.f47301e;
            int iMin = iArr == null ? 0 : Math.min(iArr.length, 3);
            remoteViewsC.removeAllViews(q.e.f47432s);
            if (iMin > 0) {
                for (int i10 = 0; i10 < iMin; i10++) {
                    if (i10 >= size) {
                        throw new IllegalArgumentException(String.format("setShowActionsInCompactView: action %d out of bounds (max %d)", Integer.valueOf(i10), Integer.valueOf(size - 1)));
                    }
                    remoteViewsC.addView(q.e.f47432s, D((y.b) this.f42642a.f42548b.get(this.f47301e[i10])));
                }
            }
            if (!this.f47303g) {
                remoteViewsC.setViewVisibility(q.e.f47424k, 0);
                remoteViewsC.setViewVisibility(q.e.f47422i, 8);
                return remoteViewsC;
            }
            remoteViewsC.setViewVisibility(q.e.f47424k, 8);
            remoteViewsC.setViewVisibility(q.e.f47422i, 0);
            remoteViewsC.setOnClickPendingIntent(q.e.f47422i, this.f47304h);
            remoteViewsC.setInt(q.e.f47422i, "setAlpha", this.f42642a.f42547a.getResources().getInteger(q.f.f47440a));
            return remoteViewsC;
        }

        int E(int i10) {
            return i10 <= 3 ? q.g.f47448g : q.g.f47446e;
        }

        int F() {
            return q.g.f47453l;
        }

        public b H(PendingIntent pendingIntent) {
            this.f47304h = pendingIntent;
            return this;
        }

        public b I(MediaSessionCompat.Token token) {
            this.f47302f = token;
            return this;
        }

        public b J(int... iArr) {
            this.f47301e = iArr;
            return this;
        }

        public b K(boolean z10) {
            return this;
        }

        @Override // androidx.core.app.y.AbstractC0335y
        @c1({c1.a.LIBRARY_GROUP})
        public void b(u uVar) {
            uVar.a().setStyle(A(new Notification.MediaStyle()));
        }

        @Override // androidx.core.app.y.AbstractC0335y
        @c1({c1.a.LIBRARY_GROUP})
        public RemoteViews v(u uVar) {
            return null;
        }

        @Override // androidx.core.app.y.AbstractC0335y
        @c1({c1.a.LIBRARY_GROUP})
        public RemoteViews w(u uVar) {
            return null;
        }

        public b(y.n nVar) {
            z(nVar);
        }
    }
}