package androidx.core.app;

import android.app.Notification;
import android.app.PendingIntent;
import android.app.Person;
import android.app.RemoteInput;
import android.content.Context;
import android.content.LocusId;
import android.graphics.drawable.Icon;
import android.media.AudioAttributes;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.RemoteViews;
import androidx.annotation.c1;
import androidx.annotation.x0;
import androidx.core.app.y;
import androidx.core.graphics.drawable.IconCompat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: NotificationCompatBuilder.java */
/* JADX INFO: loaded from: classes2.dex */
@c1({c1.a.LIBRARY_GROUP_PREFIX})
class a0 implements u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f42104a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Notification.Builder f42105b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final y.n f42106c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private RemoteViews f42107d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private RemoteViews f42108e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List<Bundle> f42109f = new ArrayList();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Bundle f42110g = new Bundle();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f42111h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private RemoteViews f42112i;

    /* JADX INFO: compiled from: NotificationCompatBuilder.java */
    @x0(20)
    static class a {
        private a() {
        }

        static Notification.Builder a(Notification.Builder builder, Notification.Action action) {
            return builder.addAction(action);
        }

        static Notification.Action.Builder b(Notification.Action.Builder builder, Bundle bundle) {
            return builder.addExtras(bundle);
        }

        static Notification.Action.Builder c(Notification.Action.Builder builder, RemoteInput remoteInput) {
            return builder.addRemoteInput(remoteInput);
        }

        static Notification.Action d(Notification.Action.Builder builder) {
            return builder.build();
        }

        static Notification.Action.Builder e(int i10, CharSequence charSequence, PendingIntent pendingIntent) {
            return new Notification.Action.Builder(i10, charSequence, pendingIntent);
        }

        static String f(Notification notification) {
            return notification.getGroup();
        }

        static Notification.Builder g(Notification.Builder builder, String str) {
            return builder.setGroup(str);
        }

        static Notification.Builder h(Notification.Builder builder, boolean z10) {
            return builder.setGroupSummary(z10);
        }

        static Notification.Builder i(Notification.Builder builder, boolean z10) {
            return builder.setLocalOnly(z10);
        }

        static Notification.Builder j(Notification.Builder builder, String str) {
            return builder.setSortKey(str);
        }
    }

    /* JADX INFO: compiled from: NotificationCompatBuilder.java */
    @x0(21)
    static class b {
        private b() {
        }

        static Notification.Builder a(Notification.Builder builder, String str) {
            return builder.addPerson(str);
        }

        static Notification.Builder b(Notification.Builder builder, String str) {
            return builder.setCategory(str);
        }

        static Notification.Builder c(Notification.Builder builder, int i10) {
            return builder.setColor(i10);
        }

        static Notification.Builder d(Notification.Builder builder, Notification notification) {
            return builder.setPublicVersion(notification);
        }

        static Notification.Builder e(Notification.Builder builder, Uri uri, Object obj) {
            return builder.setSound(uri, (AudioAttributes) obj);
        }

        static Notification.Builder f(Notification.Builder builder, int i10) {
            return builder.setVisibility(i10);
        }
    }

    /* JADX INFO: compiled from: NotificationCompatBuilder.java */
    @x0(23)
    static class c {
        private c() {
        }

        static Notification.Action.Builder a(Icon icon, CharSequence charSequence, PendingIntent pendingIntent) {
            return new Notification.Action.Builder(icon, charSequence, pendingIntent);
        }

        static Notification.Builder b(Notification.Builder builder, Icon icon) {
            return builder.setLargeIcon(icon);
        }

        static Notification.Builder c(Notification.Builder builder, Object obj) {
            return builder.setSmallIcon((Icon) obj);
        }
    }

    /* JADX INFO: compiled from: NotificationCompatBuilder.java */
    @x0(24)
    static class d {
        private d() {
        }

        static Notification.Action.Builder a(Notification.Action.Builder builder, boolean z10) {
            return builder.setAllowGeneratedReplies(z10);
        }

        static Notification.Builder b(Notification.Builder builder, RemoteViews remoteViews) {
            return builder.setCustomBigContentView(remoteViews);
        }

        static Notification.Builder c(Notification.Builder builder, RemoteViews remoteViews) {
            return builder.setCustomContentView(remoteViews);
        }

        static Notification.Builder d(Notification.Builder builder, RemoteViews remoteViews) {
            return builder.setCustomHeadsUpContentView(remoteViews);
        }

        static Notification.Builder e(Notification.Builder builder, CharSequence[] charSequenceArr) {
            return builder.setRemoteInputHistory(charSequenceArr);
        }
    }

    /* JADX INFO: compiled from: NotificationCompatBuilder.java */
    @x0(26)
    static class e {
        private e() {
        }

        static Notification.Builder a(Context context, String str) {
            return new Notification.Builder(context, str);
        }

        static Notification.Builder b(Notification.Builder builder, int i10) {
            return builder.setBadgeIconType(i10);
        }

        static Notification.Builder c(Notification.Builder builder, boolean z10) {
            return builder.setColorized(z10);
        }

        static Notification.Builder d(Notification.Builder builder, int i10) {
            return builder.setGroupAlertBehavior(i10);
        }

        static Notification.Builder e(Notification.Builder builder, CharSequence charSequence) {
            return builder.setSettingsText(charSequence);
        }

        static Notification.Builder f(Notification.Builder builder, String str) {
            return builder.setShortcutId(str);
        }

        static Notification.Builder g(Notification.Builder builder, long j10) {
            return builder.setTimeoutAfter(j10);
        }
    }

    /* JADX INFO: compiled from: NotificationCompatBuilder.java */
    @x0(28)
    static class f {
        private f() {
        }

        static Notification.Builder a(Notification.Builder builder, Person person) {
            return builder.addPerson(person);
        }

        static Notification.Action.Builder b(Notification.Action.Builder builder, int i10) {
            return builder.setSemanticAction(i10);
        }
    }

    /* JADX INFO: compiled from: NotificationCompatBuilder.java */
    @x0(29)
    static class g {
        private g() {
        }

        static Notification.Builder a(Notification.Builder builder, boolean z10) {
            return builder.setAllowSystemGeneratedContextualActions(z10);
        }

        static Notification.Builder b(Notification.Builder builder, Notification.BubbleMetadata bubbleMetadata) {
            return builder.setBubbleMetadata(bubbleMetadata);
        }

        static Notification.Action.Builder c(Notification.Action.Builder builder, boolean z10) {
            return builder.setContextual(z10);
        }

        static Notification.Builder d(Notification.Builder builder, Object obj) {
            return builder.setLocusId((LocusId) obj);
        }
    }

    /* JADX INFO: compiled from: NotificationCompatBuilder.java */
    @x0(31)
    static class h {
        private h() {
        }

        static Notification.Action.Builder a(Notification.Action.Builder builder, boolean z10) {
            return builder.setAuthenticationRequired(z10);
        }

        static Notification.Builder b(Notification.Builder builder, int i10) {
            return builder.setForegroundServiceBehavior(i10);
        }
    }

    a0(y.n nVar) {
        int i10;
        this.f42106c = nVar;
        Context context = nVar.f42547a;
        this.f42104a = context;
        Notification.Builder builder = new Notification.Builder(context, nVar.L);
        this.f42105b = builder;
        Notification notification = nVar.U;
        int i11 = 0;
        builder.setWhen(notification.when).setSmallIcon(notification.icon, notification.iconLevel).setContent(notification.contentView).setTicker(notification.tickerText, nVar.f42555i).setVibrate(notification.vibrate).setLights(notification.ledARGB, notification.ledOnMS, notification.ledOffMS).setOngoing((notification.flags & 2) != 0).setOnlyAlertOnce((notification.flags & 8) != 0).setAutoCancel((notification.flags & 16) != 0).setDefaults(notification.defaults).setContentTitle(nVar.f42551e).setContentText(nVar.f42552f).setContentInfo(nVar.f42557k).setContentIntent(nVar.f42553g).setDeleteIntent(notification.deleteIntent).setFullScreenIntent(nVar.f42554h, (notification.flags & 128) != 0).setNumber(nVar.f42558l).setProgress(nVar.f42567u, nVar.f42568v, nVar.f42569w);
        IconCompat iconCompat = nVar.f42556j;
        builder.setLargeIcon(iconCompat == null ? null : iconCompat.K(context));
        builder.setSubText(nVar.f42564r).setUsesChronometer(nVar.f42561o).setPriority(nVar.f42559m);
        y.AbstractC0335y abstractC0335y = nVar.f42563q;
        if (abstractC0335y instanceof y.o) {
            ArrayList<y.b> arrayListD = ((y.o) abstractC0335y).D();
            int size = arrayListD.size();
            int i12 = 0;
            while (i12 < size) {
                y.b bVar = arrayListD.get(i12);
                i12++;
                b(bVar);
            }
        } else {
            ArrayList<y.b> arrayList = nVar.f42548b;
            int size2 = arrayList.size();
            int i13 = 0;
            while (i13 < size2) {
                y.b bVar2 = arrayList.get(i13);
                i13++;
                b(bVar2);
            }
        }
        Bundle bundle = nVar.E;
        if (bundle != null) {
            this.f42110g.putAll(bundle);
        }
        int i14 = Build.VERSION.SDK_INT;
        this.f42107d = nVar.I;
        this.f42108e = nVar.J;
        this.f42105b.setShowWhen(nVar.f42560n);
        this.f42105b.setLocalOnly(nVar.A);
        this.f42105b.setGroup(nVar.f42570x);
        this.f42105b.setSortKey(nVar.f42572z);
        this.f42105b.setGroupSummary(nVar.f42571y);
        this.f42111h = nVar.Q;
        this.f42105b.setCategory(nVar.D);
        this.f42105b.setColor(nVar.F);
        this.f42105b.setVisibility(nVar.G);
        this.f42105b.setPublicVersion(nVar.H);
        this.f42105b.setSound(notification.sound, notification.audioAttributes);
        List listE = i14 < 28 ? e(g(nVar.f42549c), nVar.X) : nVar.X;
        if (listE != null && !listE.isEmpty()) {
            Iterator it = listE.iterator();
            while (it.hasNext()) {
                this.f42105b.addPerson((String) it.next());
            }
        }
        this.f42112i = nVar.K;
        if (nVar.f42550d.size() > 0) {
            Bundle bundle2 = nVar.t().getBundle("android.car.EXTENSIONS");
            bundle2 = bundle2 == null ? new Bundle() : bundle2;
            Bundle bundle3 = new Bundle(bundle2);
            Bundle bundle4 = new Bundle();
            for (int i15 = 0; i15 < nVar.f42550d.size(); i15++) {
                bundle4.putBundle(Integer.toString(i15), c0.j(nVar.f42550d.get(i15)));
            }
            bundle2.putBundle("invisible_actions", bundle4);
            bundle3.putBundle("invisible_actions", bundle4);
            nVar.t().putBundle("android.car.EXTENSIONS", bundle2);
            this.f42110g.putBundle("android.car.EXTENSIONS", bundle3);
        }
        int i16 = Build.VERSION.SDK_INT;
        Object obj = nVar.W;
        if (obj != null) {
            c.c(this.f42105b, obj);
        }
        this.f42105b.setExtras(nVar.E);
        this.f42105b.setRemoteInputHistory(nVar.f42566t);
        RemoteViews remoteViews = nVar.I;
        if (remoteViews != null) {
            this.f42105b.setCustomContentView(remoteViews);
        }
        RemoteViews remoteViews2 = nVar.J;
        if (remoteViews2 != null) {
            this.f42105b.setCustomBigContentView(remoteViews2);
        }
        RemoteViews remoteViews3 = nVar.K;
        if (remoteViews3 != null) {
            this.f42105b.setCustomHeadsUpContentView(remoteViews3);
        }
        this.f42105b.setBadgeIconType(nVar.M);
        this.f42105b.setSettingsText(nVar.f42565s);
        this.f42105b.setShortcutId(nVar.N);
        this.f42105b.setTimeoutAfter(nVar.P);
        this.f42105b.setGroupAlertBehavior(nVar.Q);
        if (nVar.C) {
            this.f42105b.setColorized(nVar.B);
        }
        if (!TextUtils.isEmpty(nVar.L)) {
            this.f42105b.setSound(null).setDefaults(0).setLights(0, 0, 0).setVibrate(null);
        }
        if (i16 >= 28) {
            ArrayList<k0> arrayList2 = nVar.f42549c;
            int size3 = arrayList2.size();
            while (i11 < size3) {
                k0 k0Var = arrayList2.get(i11);
                i11++;
                f.a(this.f42105b, k0Var.k());
            }
        }
        int i17 = Build.VERSION.SDK_INT;
        if (i17 >= 29) {
            g.a(this.f42105b, nVar.S);
            g.b(this.f42105b, y.m.k(nVar.T));
            androidx.core.content.b0 b0Var = nVar.O;
            if (b0Var != null) {
                g.d(this.f42105b, b0Var.c());
            }
        }
        if (i17 >= 31 && (i10 = nVar.R) != 0) {
            h.b(this.f42105b, i10);
        }
        if (nVar.V) {
            if (this.f42106c.f42571y) {
                this.f42111h = 2;
            } else {
                this.f42111h = 1;
            }
            this.f42105b.setVibrate(null);
            this.f42105b.setSound(null);
            int i18 = notification.defaults & (-4);
            notification.defaults = i18;
            this.f42105b.setDefaults(i18);
            if (TextUtils.isEmpty(this.f42106c.f42570x)) {
                this.f42105b.setGroup("silent");
            }
            this.f42105b.setGroupAlertBehavior(this.f42111h);
        }
    }

    private void b(y.b bVar) {
        IconCompat iconCompatF = bVar.f();
        Notification.Action.Builder builder = new Notification.Action.Builder(iconCompatF != null ? iconCompatF.J() : null, bVar.j(), bVar.a());
        if (bVar.g() != null) {
            for (RemoteInput remoteInput : m0.d(bVar.g())) {
                builder.addRemoteInput(remoteInput);
            }
        }
        Bundle bundle = bVar.d() != null ? new Bundle(bVar.d()) : new Bundle();
        bundle.putBoolean("android.support.allowGeneratedReplies", bVar.b());
        int i10 = Build.VERSION.SDK_INT;
        builder.setAllowGeneratedReplies(bVar.b());
        bundle.putInt("android.support.action.semanticAction", bVar.h());
        if (i10 >= 28) {
            f.b(builder, bVar.h());
        }
        if (i10 >= 29) {
            g.c(builder, bVar.l());
        }
        if (i10 >= 31) {
            h.a(builder, bVar.k());
        }
        bundle.putBoolean("android.support.action.showsUserInterface", bVar.i());
        builder.addExtras(bundle);
        this.f42105b.addAction(builder.build());
    }

    private static List<String> e(List<String> list, List<String> list2) {
        if (list == null) {
            return list2;
        }
        if (list2 == null) {
            return list;
        }
        androidx.collection.d dVar = new androidx.collection.d(list2.size() + list.size());
        dVar.addAll(list);
        dVar.addAll(list2);
        return new ArrayList(dVar);
    }

    private static List<String> g(List<k0> list) {
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(list.size());
        Iterator<k0> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().j());
        }
        return arrayList;
    }

    private void h(Notification notification) {
        notification.sound = null;
        notification.vibrate = null;
        notification.defaults &= -4;
    }

    @Override // androidx.core.app.u
    public Notification.Builder a() {
        return this.f42105b;
    }

    public Notification c() {
        Bundle bundle;
        y.AbstractC0335y abstractC0335y = this.f42106c.f42563q;
        if (abstractC0335y != null) {
            abstractC0335y.b(this);
        }
        Notification notificationD = d();
        y.n nVar = this.f42106c;
        RemoteViews remoteViews = nVar.I;
        if (remoteViews != null) {
            notificationD.contentView = remoteViews;
        }
        if (abstractC0335y != null) {
            nVar.f42563q.getClass();
        }
        if (abstractC0335y != null && (bundle = notificationD.extras) != null) {
            abstractC0335y.a(bundle);
        }
        return notificationD;
    }

    protected Notification d() {
        return this.f42105b.build();
    }

    Context f() {
        return this.f42104a;
    }
}