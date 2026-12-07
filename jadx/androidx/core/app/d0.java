package androidx.core.app;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationChannelGroup;
import android.app.NotificationManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Build;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.Message;
import android.os.RemoteException;
import android.provider.Settings;
import android.service.notification.StatusBarNotification;
import android.support.v4.app.INotificationSideChannel;
import android.util.Log;
import androidx.annotation.b1;
import androidx.annotation.c1;
import androidx.annotation.m1;
import androidx.annotation.x0;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: NotificationManagerCompat.java */
/* JADX INFO: loaded from: classes2.dex */
public final class d0 {
    public static final int A = 4;
    public static final int B = 5;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static final int f42155h = 19;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int f42156i = 1000;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final int f42157j = 6;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @androidx.annotation.b0("sEnabledNotificationListenersLock")
    private static String f42160m = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @androidx.annotation.b0("sLock")
    private static l f42163p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int f42164q = 1;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int f42165r = 2;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final int f42166s = 3;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final int f42167t = 4;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final int f42168u = 0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final int f42169v = -1000;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final int f42170w = 0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final int f42171x = 1;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final int f42172y = 2;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final int f42173z = 3;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f42174a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final NotificationManager f42175b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f42150c = "NotifManCompat";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f42151d = "checkOpNoThrow";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f42152e = "OP_POST_NOTIFICATION";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String f42153f = "android.support.useSideChannel";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String f42154g = "android.support.BIND_NOTIFICATION_SIDE_CHANNEL";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f42158k = "enabled_notification_listeners";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final Object f42159l = new Object();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @androidx.annotation.b0("sEnabledNotificationListenersLock")
    private static Set<String> f42161n = new HashSet();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final Object f42162o = new Object();

    /* JADX INFO: compiled from: NotificationManagerCompat.java */
    @x0(23)
    static class a {
        private a() {
        }

        static List<StatusBarNotification> a(NotificationManager notificationManager) {
            StatusBarNotification[] activeNotifications = notificationManager.getActiveNotifications();
            return activeNotifications == null ? new ArrayList() : Arrays.asList(activeNotifications);
        }

        static int b(NotificationManager notificationManager) {
            return notificationManager.getCurrentInterruptionFilter();
        }
    }

    /* JADX INFO: compiled from: NotificationManagerCompat.java */
    @x0(24)
    static class b {
        private b() {
        }

        static boolean a(NotificationManager notificationManager) {
            return notificationManager.areNotificationsEnabled();
        }

        static int b(NotificationManager notificationManager) {
            return notificationManager.getImportance();
        }
    }

    /* JADX INFO: compiled from: NotificationManagerCompat.java */
    @x0(26)
    static class c {
        private c() {
        }

        static void a(NotificationManager notificationManager, NotificationChannel notificationChannel) {
            notificationManager.createNotificationChannel(notificationChannel);
        }

        static void b(NotificationManager notificationManager, NotificationChannelGroup notificationChannelGroup) {
            notificationManager.createNotificationChannelGroup(notificationChannelGroup);
        }

        static void c(NotificationManager notificationManager, List<NotificationChannelGroup> list) {
            notificationManager.createNotificationChannelGroups(list);
        }

        static void d(NotificationManager notificationManager, List<NotificationChannel> list) {
            notificationManager.createNotificationChannels(list);
        }

        static void e(NotificationManager notificationManager, String str) {
            notificationManager.deleteNotificationChannel(str);
        }

        static void f(NotificationManager notificationManager, String str) {
            notificationManager.deleteNotificationChannelGroup(str);
        }

        static String g(NotificationChannel notificationChannel) {
            return notificationChannel.getId();
        }

        static String h(NotificationChannelGroup notificationChannelGroup) {
            return notificationChannelGroup.getId();
        }

        static NotificationChannel i(NotificationManager notificationManager, String str) {
            return notificationManager.getNotificationChannel(str);
        }

        static List<NotificationChannelGroup> j(NotificationManager notificationManager) {
            return notificationManager.getNotificationChannelGroups();
        }

        static List<NotificationChannel> k(NotificationManager notificationManager) {
            return notificationManager.getNotificationChannels();
        }
    }

    /* JADX INFO: compiled from: NotificationManagerCompat.java */
    @x0(28)
    static class d {
        private d() {
        }

        static NotificationChannelGroup a(NotificationManager notificationManager, String str) {
            return notificationManager.getNotificationChannelGroup(str);
        }
    }

    /* JADX INFO: compiled from: NotificationManagerCompat.java */
    @x0(30)
    static class e {
        private e() {
        }

        static NotificationChannel a(NotificationManager notificationManager, String str, String str2) {
            return notificationManager.getNotificationChannel(str, str2);
        }

        static String b(NotificationChannel notificationChannel) {
            return notificationChannel.getParentChannelId();
        }
    }

    /* JADX INFO: compiled from: NotificationManagerCompat.java */
    @x0(34)
    static class f {
        private f() {
        }

        static boolean a(NotificationManager notificationManager) {
            return notificationManager.canUseFullScreenIntent();
        }
    }

    /* JADX INFO: compiled from: NotificationManagerCompat.java */
    @c1({c1.a.LIBRARY_GROUP_PREFIX})
    @Retention(RetentionPolicy.SOURCE)
    public @interface h {
    }

    /* JADX INFO: compiled from: NotificationManagerCompat.java */
    private static class j implements m {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final String f42183a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f42184b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final String f42185c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final Notification f42186d;

        j(String str, int i10, String str2, Notification notification) {
            this.f42183a = str;
            this.f42184b = i10;
            this.f42185c = str2;
            this.f42186d = notification;
        }

        @Override // androidx.core.app.d0.m
        public void a(INotificationSideChannel iNotificationSideChannel) throws RemoteException {
            iNotificationSideChannel.notify(this.f42183a, this.f42184b, this.f42185c, this.f42186d);
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder("NotifyTask[packageName:");
            sb2.append(this.f42183a);
            sb2.append(", id:");
            sb2.append(this.f42184b);
            sb2.append(", tag:");
            return android.support.v4.media.c.a(sb2, this.f42185c, "]");
        }
    }

    /* JADX INFO: compiled from: NotificationManagerCompat.java */
    private static class k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final ComponentName f42187a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final IBinder f42188b;

        k(ComponentName componentName, IBinder iBinder) {
            this.f42187a = componentName;
            this.f42188b = iBinder;
        }
    }

    /* JADX INFO: compiled from: NotificationManagerCompat.java */
    private static class l implements Handler.Callback, ServiceConnection {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final int f42189f = 0;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final int f42190g = 1;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final int f42191h = 2;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final int f42192i = 3;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f42193a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final HandlerThread f42194b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Handler f42195c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Map<ComponentName, a> f42196d = new HashMap();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Set<String> f42197e = new HashSet();

        /* JADX INFO: compiled from: NotificationManagerCompat.java */
        private static class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final ComponentName f42198a;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            INotificationSideChannel f42200c;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            boolean f42199b = false;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            ArrayDeque<m> f42201d = new ArrayDeque<>();

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            int f42202e = 0;

            a(ComponentName componentName) {
                this.f42198a = componentName;
            }
        }

        l(Context context) {
            this.f42193a = context;
            HandlerThread handlerThread = new HandlerThread("NotificationManagerCompat");
            this.f42194b = handlerThread;
            handlerThread.start();
            this.f42195c = new Handler(handlerThread.getLooper(), this);
        }

        private boolean a(a aVar) {
            if (aVar.f42199b) {
                return true;
            }
            boolean zBindService = this.f42193a.bindService(new Intent("android.support.BIND_NOTIFICATION_SIDE_CHANNEL").setComponent(aVar.f42198a), this, 33);
            aVar.f42199b = zBindService;
            if (zBindService) {
                aVar.f42202e = 0;
            } else {
                Objects.toString(aVar.f42198a);
                this.f42193a.unbindService(this);
            }
            return aVar.f42199b;
        }

        private void b(a aVar) {
            if (aVar.f42199b) {
                this.f42193a.unbindService(this);
                aVar.f42199b = false;
            }
            aVar.f42200c = null;
        }

        private void c(m mVar) {
            j();
            for (a aVar : this.f42196d.values()) {
                aVar.f42201d.add(mVar);
                g(aVar);
            }
        }

        private void d(ComponentName componentName) {
            a aVar = this.f42196d.get(componentName);
            if (aVar != null) {
                g(aVar);
            }
        }

        private void e(ComponentName componentName, IBinder iBinder) {
            a aVar = this.f42196d.get(componentName);
            if (aVar != null) {
                aVar.f42200c = INotificationSideChannel.Stub.asInterface(iBinder);
                aVar.f42202e = 0;
                g(aVar);
            }
        }

        private void f(ComponentName componentName) {
            a aVar = this.f42196d.get(componentName);
            if (aVar != null) {
                b(aVar);
            }
        }

        private void g(a aVar) {
            if (Log.isLoggable("NotifManCompat", 3)) {
                Objects.toString(aVar.f42198a);
                aVar.f42201d.size();
            }
            if (aVar.f42201d.isEmpty()) {
                return;
            }
            if (!a(aVar) || aVar.f42200c == null) {
                i(aVar);
                return;
            }
            while (true) {
                m mVarPeek = aVar.f42201d.peek();
                if (mVarPeek == null) {
                    break;
                }
                try {
                    if (Log.isLoggable("NotifManCompat", 3)) {
                        mVarPeek.toString();
                    }
                    mVarPeek.a(aVar.f42200c);
                    aVar.f42201d.remove();
                } catch (DeadObjectException unused) {
                    if (Log.isLoggable("NotifManCompat", 3)) {
                        Objects.toString(aVar.f42198a);
                    }
                } catch (RemoteException unused2) {
                    Objects.toString(aVar.f42198a);
                }
            }
            if (aVar.f42201d.isEmpty()) {
                return;
            }
            i(aVar);
        }

        private void i(a aVar) {
            if (this.f42195c.hasMessages(3, aVar.f42198a)) {
                return;
            }
            int i10 = aVar.f42202e + 1;
            aVar.f42202e = i10;
            if (i10 > 6) {
                aVar.f42201d.size();
                Objects.toString(aVar.f42198a);
                aVar.f42201d.clear();
            } else {
                Log.isLoggable("NotifManCompat", 3);
                this.f42195c.sendMessageDelayed(this.f42195c.obtainMessage(3, aVar.f42198a), (1 << r0) * 1000);
            }
        }

        private void j() {
            Set<String> setT = d0.t(this.f42193a);
            if (setT.equals(this.f42197e)) {
                return;
            }
            this.f42197e = setT;
            List<ResolveInfo> listQueryIntentServices = this.f42193a.getPackageManager().queryIntentServices(new Intent().setAction("android.support.BIND_NOTIFICATION_SIDE_CHANNEL"), 0);
            HashSet<ComponentName> hashSet = new HashSet();
            for (ResolveInfo resolveInfo : listQueryIntentServices) {
                if (setT.contains(resolveInfo.serviceInfo.packageName)) {
                    ServiceInfo serviceInfo = resolveInfo.serviceInfo;
                    ComponentName componentName = new ComponentName(serviceInfo.packageName, serviceInfo.name);
                    if (resolveInfo.serviceInfo.permission != null) {
                        componentName.toString();
                    } else {
                        hashSet.add(componentName);
                    }
                }
            }
            for (ComponentName componentName2 : hashSet) {
                if (!this.f42196d.containsKey(componentName2)) {
                    if (Log.isLoggable("NotifManCompat", 3)) {
                        Objects.toString(componentName2);
                    }
                    this.f42196d.put(componentName2, new a(componentName2));
                }
            }
            Iterator<Map.Entry<ComponentName, a>> it = this.f42196d.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry<ComponentName, a> next = it.next();
                if (!hashSet.contains(next.getKey())) {
                    if (Log.isLoggable("NotifManCompat", 3)) {
                        Objects.toString(next.getKey());
                    }
                    b(next.getValue());
                    it.remove();
                }
            }
        }

        public void h(m mVar) {
            this.f42195c.obtainMessage(0, mVar).sendToTarget();
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i10 = message.what;
            if (i10 == 0) {
                c((m) message.obj);
                return true;
            }
            if (i10 == 1) {
                k kVar = (k) message.obj;
                e(kVar.f42187a, kVar.f42188b);
                return true;
            }
            if (i10 == 2) {
                f((ComponentName) message.obj);
                return true;
            }
            if (i10 != 3) {
                return false;
            }
            d((ComponentName) message.obj);
            return true;
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            if (Log.isLoggable("NotifManCompat", 3)) {
                Objects.toString(componentName);
            }
            this.f42195c.obtainMessage(1, new k(componentName, iBinder)).sendToTarget();
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            if (Log.isLoggable("NotifManCompat", 3)) {
                Objects.toString(componentName);
            }
            this.f42195c.obtainMessage(2, componentName).sendToTarget();
        }
    }

    /* JADX INFO: compiled from: NotificationManagerCompat.java */
    private interface m {
        void a(INotificationSideChannel iNotificationSideChannel) throws RemoteException;
    }

    private d0(Context context) {
        this.f42174a = context;
        this.f42175b = (NotificationManager) context.getSystemService("notification");
    }

    private void I(m mVar) {
        synchronized (f42162o) {
            try {
                if (f42163p == null) {
                    f42163p = new l(this.f42174a.getApplicationContext());
                }
                f42163p.h(mVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static boolean J(Notification notification) {
        Bundle bundle = notification.extras;
        return bundle != null && bundle.getBoolean("android.support.useSideChannel");
    }

    public static d0 q(Context context) {
        return new d0(context);
    }

    public static Set<String> t(Context context) {
        Set<String> set;
        String string = Settings.Secure.getString(context.getContentResolver(), "enabled_notification_listeners");
        synchronized (f42159l) {
            if (string != null) {
                try {
                    if (!string.equals(f42160m)) {
                        String[] strArrSplit = string.split(":", -1);
                        HashSet hashSet = new HashSet(strArrSplit.length);
                        for (String str : strArrSplit) {
                            ComponentName componentNameUnflattenFromString = ComponentName.unflattenFromString(str);
                            if (componentNameUnflattenFromString != null) {
                                hashSet.add(componentNameUnflattenFromString.getPackageName());
                            }
                        }
                        f42161n = hashSet;
                        f42160m = string;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            set = f42161n;
        }
        return set;
    }

    public w A(String str) {
        if (Build.VERSION.SDK_INT >= 28) {
            NotificationChannelGroup notificationChannelGroupZ = z(str);
            if (notificationChannelGroupZ != null) {
                return new w(notificationChannelGroupZ);
            }
            return null;
        }
        NotificationChannelGroup notificationChannelGroupZ2 = z(str);
        if (notificationChannelGroupZ2 != null) {
            return new w(notificationChannelGroupZ2, this.f42175b.getNotificationChannels());
        }
        return null;
    }

    public List<NotificationChannelGroup> B() {
        return this.f42175b.getNotificationChannelGroups();
    }

    public List<w> C() {
        int i10 = Build.VERSION.SDK_INT;
        List<NotificationChannelGroup> notificationChannelGroups = this.f42175b.getNotificationChannelGroups();
        if (notificationChannelGroups.isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        List<NotificationChannel> notificationChannels = i10 >= 28 ? Collections.EMPTY_LIST : this.f42175b.getNotificationChannels();
        ArrayList arrayList = new ArrayList(notificationChannelGroups.size());
        for (NotificationChannelGroup notificationChannelGroup : notificationChannelGroups) {
            if (Build.VERSION.SDK_INT >= 28) {
                arrayList.add(new w(notificationChannelGroup));
            } else {
                arrayList.add(new w(notificationChannelGroup, notificationChannels));
            }
        }
        return arrayList;
    }

    public List<NotificationChannel> D() {
        return this.f42175b.getNotificationChannels();
    }

    public List<v> E() {
        List<NotificationChannel> notificationChannels = this.f42175b.getNotificationChannels();
        if (notificationChannels.isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList = new ArrayList(notificationChannels.size());
        Iterator<NotificationChannel> it = notificationChannels.iterator();
        while (it.hasNext()) {
            arrayList.add(new v(it.next()));
        }
        return arrayList;
    }

    @b1("android.permission.POST_NOTIFICATIONS")
    public void F(int i10, Notification notification) {
        G(null, i10, notification);
    }

    @b1("android.permission.POST_NOTIFICATIONS")
    public void G(String str, int i10, Notification notification) {
        if (!J(notification)) {
            this.f42175b.notify(str, i10, notification);
        } else {
            I(new j(this.f42174a.getPackageName(), i10, str, notification));
            this.f42175b.cancel(str, i10);
        }
    }

    @b1("android.permission.POST_NOTIFICATIONS")
    public void H(List<i> list) {
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            i iVar = list.get(i10);
            G(iVar.f42180a, iVar.f42181b, iVar.f42182c);
        }
    }

    public boolean a() {
        return this.f42175b.areNotificationsEnabled();
    }

    public boolean b() {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 < 29) {
            return true;
        }
        return i10 < 34 ? this.f42174a.checkSelfPermission("android.permission.USE_FULL_SCREEN_INTENT") == 0 : f.a(this.f42175b);
    }

    public void c(int i10) {
        d(null, i10);
    }

    public void d(String str, int i10) {
        this.f42175b.cancel(str, i10);
    }

    public void e() {
        this.f42175b.cancelAll();
    }

    public void f(NotificationChannel notificationChannel) {
        this.f42175b.createNotificationChannel(notificationChannel);
    }

    public void g(v vVar) {
        f(vVar.m());
    }

    public void h(NotificationChannelGroup notificationChannelGroup) {
        this.f42175b.createNotificationChannelGroup(notificationChannelGroup);
    }

    public void i(w wVar) {
        h(wVar.f());
    }

    public void j(List<NotificationChannelGroup> list) {
        this.f42175b.createNotificationChannelGroups(list);
    }

    public void k(List<w> list) {
        if (list.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList(list.size());
        Iterator<w> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().f());
        }
        this.f42175b.createNotificationChannelGroups(arrayList);
    }

    public void l(List<NotificationChannel> list) {
        this.f42175b.createNotificationChannels(list);
    }

    public void m(List<v> list) {
        if (list.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList(list.size());
        Iterator<v> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().m());
        }
        this.f42175b.createNotificationChannels(arrayList);
    }

    public void n(String str) {
        this.f42175b.deleteNotificationChannel(str);
    }

    public void o(String str) {
        this.f42175b.deleteNotificationChannelGroup(str);
    }

    public void p(Collection<String> collection) {
        for (NotificationChannel notificationChannel : this.f42175b.getNotificationChannels()) {
            if (!collection.contains(notificationChannel.getId()) && (Build.VERSION.SDK_INT < 30 || !collection.contains(e.b(notificationChannel)))) {
                this.f42175b.deleteNotificationChannel(notificationChannel.getId());
            }
        }
    }

    public List<StatusBarNotification> r() {
        return a.a(this.f42175b);
    }

    public int s() {
        return this.f42175b.getCurrentInterruptionFilter();
    }

    public int u() {
        return this.f42175b.getImportance();
    }

    public NotificationChannel v(String str) {
        return this.f42175b.getNotificationChannel(str);
    }

    public NotificationChannel w(String str, String str2) {
        return Build.VERSION.SDK_INT >= 30 ? e.a(this.f42175b, str, str2) : this.f42175b.getNotificationChannel(str);
    }

    public v x(String str) {
        NotificationChannel notificationChannel = this.f42175b.getNotificationChannel(str);
        if (notificationChannel != null) {
            return new v(notificationChannel);
        }
        return null;
    }

    public v y(String str, String str2) {
        NotificationChannel notificationChannelW = w(str, str2);
        if (notificationChannelW != null) {
            return new v(notificationChannelW);
        }
        return null;
    }

    public NotificationChannelGroup z(String str) {
        if (Build.VERSION.SDK_INT >= 28) {
            return d.a(this.f42175b, str);
        }
        for (NotificationChannelGroup notificationChannelGroup : this.f42175b.getNotificationChannelGroups()) {
            if (notificationChannelGroup.getId().equals(str)) {
                return notificationChannelGroup;
            }
        }
        return null;
    }

    /* JADX INFO: compiled from: NotificationManagerCompat.java */
    public static class i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final String f42180a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f42181b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Notification f42182c;

        public i(String str, int i10, Notification notification) {
            this.f42180a = str;
            this.f42181b = i10;
            this.f42182c = notification;
        }

        public i(int i10, Notification notification) {
            this(null, i10, notification);
        }
    }

    @m1
    d0(NotificationManager notificationManager, Context context) {
        this.f42174a = context;
        this.f42175b = notificationManager;
    }

    /* JADX INFO: compiled from: NotificationManagerCompat.java */
    private static class g implements m {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final String f42176a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f42177b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final String f42178c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final boolean f42179d;

        g(String str) {
            this.f42176a = str;
            this.f42177b = 0;
            this.f42178c = null;
            this.f42179d = true;
        }

        @Override // androidx.core.app.d0.m
        public void a(INotificationSideChannel iNotificationSideChannel) throws RemoteException {
            if (this.f42179d) {
                iNotificationSideChannel.cancelAll(this.f42176a);
            } else {
                iNotificationSideChannel.cancel(this.f42176a, this.f42177b, this.f42178c);
            }
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder("CancelTask[packageName:");
            sb2.append(this.f42176a);
            sb2.append(", id:");
            sb2.append(this.f42177b);
            sb2.append(", tag:");
            sb2.append(this.f42178c);
            sb2.append(", all:");
            return androidx.appcompat.app.h.a(sb2, this.f42179d, "]");
        }

        g(String str, int i10, String str2) {
            this.f42176a = str;
            this.f42177b = i10;
            this.f42178c = str2;
            this.f42179d = false;
        }
    }
}