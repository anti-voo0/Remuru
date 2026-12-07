package androidx.core.app;

import android.app.Notification;
import android.app.NotificationChannel;
import android.media.AudioAttributes;
import android.net.Uri;
import android.os.Build;
import android.provider.Settings;
import androidx.annotation.x0;

/* JADX INFO: compiled from: NotificationChannelCompat.java */
/* JADX INFO: loaded from: classes2.dex */
public class v {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final String f42360s = "miscellaneous";

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final boolean f42361t = true;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final int f42362u = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final String f42363a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    CharSequence f42364b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f42365c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    String f42366d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    String f42367e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    boolean f42368f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    Uri f42369g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    AudioAttributes f42370h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    boolean f42371i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    int f42372j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    boolean f42373k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    long[] f42374l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    String f42375m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    String f42376n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f42377o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f42378p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f42379q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f42380r;

    /* JADX INFO: compiled from: NotificationChannelCompat.java */
    @x0(26)
    static class a {
        private a() {
        }

        static boolean a(NotificationChannel notificationChannel) {
            return notificationChannel.canBypassDnd();
        }

        static boolean b(NotificationChannel notificationChannel) {
            return notificationChannel.canShowBadge();
        }

        static NotificationChannel c(String str, CharSequence charSequence, int i10) {
            return new NotificationChannel(str, charSequence, i10);
        }

        static void d(NotificationChannel notificationChannel, boolean z10) {
            notificationChannel.enableLights(z10);
        }

        static void e(NotificationChannel notificationChannel, boolean z10) {
            notificationChannel.enableVibration(z10);
        }

        static AudioAttributes f(NotificationChannel notificationChannel) {
            return notificationChannel.getAudioAttributes();
        }

        static String g(NotificationChannel notificationChannel) {
            return notificationChannel.getDescription();
        }

        static String h(NotificationChannel notificationChannel) {
            return notificationChannel.getGroup();
        }

        static String i(NotificationChannel notificationChannel) {
            return notificationChannel.getId();
        }

        static int j(NotificationChannel notificationChannel) {
            return notificationChannel.getImportance();
        }

        static int k(NotificationChannel notificationChannel) {
            return notificationChannel.getLightColor();
        }

        static int l(NotificationChannel notificationChannel) {
            return notificationChannel.getLockscreenVisibility();
        }

        static CharSequence m(NotificationChannel notificationChannel) {
            return notificationChannel.getName();
        }

        static Uri n(NotificationChannel notificationChannel) {
            return notificationChannel.getSound();
        }

        static long[] o(NotificationChannel notificationChannel) {
            return notificationChannel.getVibrationPattern();
        }

        static void p(NotificationChannel notificationChannel, String str) {
            notificationChannel.setDescription(str);
        }

        static void q(NotificationChannel notificationChannel, String str) {
            notificationChannel.setGroup(str);
        }

        static void r(NotificationChannel notificationChannel, int i10) {
            notificationChannel.setLightColor(i10);
        }

        static void s(NotificationChannel notificationChannel, boolean z10) {
            notificationChannel.setShowBadge(z10);
        }

        static void t(NotificationChannel notificationChannel, Uri uri, AudioAttributes audioAttributes) {
            notificationChannel.setSound(uri, audioAttributes);
        }

        static void u(NotificationChannel notificationChannel, long[] jArr) {
            notificationChannel.setVibrationPattern(jArr);
        }

        static boolean v(NotificationChannel notificationChannel) {
            return notificationChannel.shouldShowLights();
        }

        static boolean w(NotificationChannel notificationChannel) {
            return notificationChannel.shouldVibrate();
        }
    }

    /* JADX INFO: compiled from: NotificationChannelCompat.java */
    @x0(29)
    static class b {
        private b() {
        }

        static boolean a(NotificationChannel notificationChannel) {
            return notificationChannel.canBubble();
        }
    }

    /* JADX INFO: compiled from: NotificationChannelCompat.java */
    @x0(30)
    static class c {
        private c() {
        }

        static String a(NotificationChannel notificationChannel) {
            return notificationChannel.getConversationId();
        }

        static String b(NotificationChannel notificationChannel) {
            return notificationChannel.getParentChannelId();
        }

        static boolean c(NotificationChannel notificationChannel) {
            return notificationChannel.isImportantConversation();
        }

        static void d(NotificationChannel notificationChannel, String str, String str2) {
            notificationChannel.setConversationId(str, str2);
        }
    }

    /* JADX INFO: compiled from: NotificationChannelCompat.java */
    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final v f42381a;

        public d(String str, int i10) {
            this.f42381a = new v(str, i10);
        }

        public v a() {
            return this.f42381a;
        }

        public d b(String str, String str2) {
            if (Build.VERSION.SDK_INT >= 30) {
                v vVar = this.f42381a;
                vVar.f42375m = str;
                vVar.f42376n = str2;
            }
            return this;
        }

        public d c(String str) {
            this.f42381a.f42366d = str;
            return this;
        }

        public d d(String str) {
            this.f42381a.f42367e = str;
            return this;
        }

        public d e(int i10) {
            this.f42381a.f42365c = i10;
            return this;
        }

        public d f(int i10) {
            this.f42381a.f42372j = i10;
            return this;
        }

        public d g(boolean z10) {
            this.f42381a.f42371i = z10;
            return this;
        }

        public d h(CharSequence charSequence) {
            this.f42381a.f42364b = charSequence;
            return this;
        }

        public d i(boolean z10) {
            this.f42381a.f42368f = z10;
            return this;
        }

        public d j(Uri uri, AudioAttributes audioAttributes) {
            v vVar = this.f42381a;
            vVar.f42369g = uri;
            vVar.f42370h = audioAttributes;
            return this;
        }

        public d k(boolean z10) {
            this.f42381a.f42373k = z10;
            return this;
        }

        public d l(long[] jArr) {
            v vVar = this.f42381a;
            vVar.f42373k = jArr != null && jArr.length > 0;
            vVar.f42374l = jArr;
            return this;
        }
    }

    v(String str, int i10) {
        this.f42368f = true;
        this.f42369g = Settings.System.DEFAULT_NOTIFICATION_URI;
        this.f42372j = 0;
        str.getClass();
        this.f42363a = str;
        this.f42365c = i10;
        this.f42370h = Notification.AUDIO_ATTRIBUTES_DEFAULT;
    }

    public boolean a() {
        return this.f42379q;
    }

    public boolean b() {
        return this.f42377o;
    }

    public boolean c() {
        return this.f42368f;
    }

    public AudioAttributes d() {
        return this.f42370h;
    }

    public String e() {
        return this.f42376n;
    }

    public String f() {
        return this.f42366d;
    }

    public String g() {
        return this.f42367e;
    }

    public String h() {
        return this.f42363a;
    }

    public int i() {
        return this.f42365c;
    }

    public int j() {
        return this.f42372j;
    }

    public int k() {
        return this.f42378p;
    }

    public CharSequence l() {
        return this.f42364b;
    }

    NotificationChannel m() {
        String str;
        String str2;
        int i10 = Build.VERSION.SDK_INT;
        NotificationChannel notificationChannel = new NotificationChannel(this.f42363a, this.f42364b, this.f42365c);
        notificationChannel.setDescription(this.f42366d);
        notificationChannel.setGroup(this.f42367e);
        notificationChannel.setShowBadge(this.f42368f);
        notificationChannel.setSound(this.f42369g, this.f42370h);
        notificationChannel.enableLights(this.f42371i);
        notificationChannel.setLightColor(this.f42372j);
        notificationChannel.setVibrationPattern(this.f42374l);
        notificationChannel.enableVibration(this.f42373k);
        if (i10 >= 30 && (str = this.f42375m) != null && (str2 = this.f42376n) != null) {
            c.d(notificationChannel, str, str2);
        }
        return notificationChannel;
    }

    public String n() {
        return this.f42375m;
    }

    public Uri o() {
        return this.f42369g;
    }

    public long[] p() {
        return this.f42374l;
    }

    public boolean q() {
        return this.f42380r;
    }

    public boolean r() {
        return this.f42371i;
    }

    public boolean s() {
        return this.f42373k;
    }

    public d t() {
        d dVar = new d(this.f42363a, this.f42365c);
        dVar.h(this.f42364b);
        dVar.c(this.f42366d);
        dVar.d(this.f42367e);
        dVar.i(this.f42368f);
        dVar.j(this.f42369g, this.f42370h);
        dVar.g(this.f42371i);
        dVar.f(this.f42372j);
        dVar.k(this.f42373k);
        dVar.l(this.f42374l);
        dVar.b(this.f42375m, this.f42376n);
        return dVar;
    }

    @x0(26)
    v(NotificationChannel notificationChannel) {
        this(notificationChannel.getId(), notificationChannel.getImportance());
        this.f42364b = notificationChannel.getName();
        this.f42366d = notificationChannel.getDescription();
        this.f42367e = notificationChannel.getGroup();
        this.f42368f = notificationChannel.canShowBadge();
        this.f42369g = notificationChannel.getSound();
        this.f42370h = notificationChannel.getAudioAttributes();
        this.f42371i = notificationChannel.shouldShowLights();
        this.f42372j = notificationChannel.getLightColor();
        this.f42373k = notificationChannel.shouldVibrate();
        this.f42374l = notificationChannel.getVibrationPattern();
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 30) {
            this.f42375m = c.b(notificationChannel);
            this.f42376n = c.a(notificationChannel);
        }
        this.f42377o = notificationChannel.canBypassDnd();
        this.f42378p = notificationChannel.getLockscreenVisibility();
        if (i10 >= 29) {
            this.f42379q = b.a(notificationChannel);
        }
        if (i10 >= 30) {
            this.f42380r = c.c(notificationChannel);
        }
    }
}