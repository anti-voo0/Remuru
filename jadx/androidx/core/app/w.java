package androidx.core.app;

import android.app.NotificationChannel;
import android.app.NotificationChannelGroup;
import android.os.Build;
import androidx.annotation.x0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: NotificationChannelGroupCompat.java */
/* JADX INFO: loaded from: classes2.dex */
public class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final String f42382a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    CharSequence f42383b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    String f42384c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f42385d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private List<v> f42386e;

    /* JADX INFO: compiled from: NotificationChannelGroupCompat.java */
    @x0(26)
    static class a {
        private a() {
        }

        static NotificationChannelGroup a(String str, CharSequence charSequence) {
            return new NotificationChannelGroup(str, charSequence);
        }

        static List<NotificationChannel> b(NotificationChannelGroup notificationChannelGroup) {
            return notificationChannelGroup.getChannels();
        }

        static String c(NotificationChannel notificationChannel) {
            return notificationChannel.getGroup();
        }

        static String d(NotificationChannelGroup notificationChannelGroup) {
            return notificationChannelGroup.getId();
        }

        static CharSequence e(NotificationChannelGroup notificationChannelGroup) {
            return notificationChannelGroup.getName();
        }
    }

    /* JADX INFO: compiled from: NotificationChannelGroupCompat.java */
    @x0(28)
    static class b {
        private b() {
        }

        static String a(NotificationChannelGroup notificationChannelGroup) {
            return notificationChannelGroup.getDescription();
        }

        static boolean b(NotificationChannelGroup notificationChannelGroup) {
            return notificationChannelGroup.isBlocked();
        }

        static void c(NotificationChannelGroup notificationChannelGroup, String str) {
            notificationChannelGroup.setDescription(str);
        }
    }

    /* JADX INFO: compiled from: NotificationChannelGroupCompat.java */
    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final w f42387a;

        public c(String str) {
            this.f42387a = new w(str);
        }

        public w a() {
            return this.f42387a;
        }

        public c b(String str) {
            this.f42387a.f42384c = str;
            return this;
        }

        public c c(CharSequence charSequence) {
            this.f42387a.f42383b = charSequence;
            return this;
        }
    }

    w(String str) {
        this.f42386e = Collections.EMPTY_LIST;
        str.getClass();
        this.f42382a = str;
    }

    @x0(26)
    private List<v> b(List<NotificationChannel> list) {
        ArrayList arrayList = new ArrayList();
        for (NotificationChannel notificationChannel : list) {
            if (this.f42382a.equals(notificationChannel.getGroup())) {
                arrayList.add(new v(notificationChannel));
            }
        }
        return arrayList;
    }

    public List<v> a() {
        return this.f42386e;
    }

    public String c() {
        return this.f42384c;
    }

    public String d() {
        return this.f42382a;
    }

    public CharSequence e() {
        return this.f42383b;
    }

    NotificationChannelGroup f() {
        int i10 = Build.VERSION.SDK_INT;
        NotificationChannelGroup notificationChannelGroup = new NotificationChannelGroup(this.f42382a, this.f42383b);
        if (i10 >= 28) {
            b.c(notificationChannelGroup, this.f42384c);
        }
        return notificationChannelGroup;
    }

    public boolean g() {
        return this.f42385d;
    }

    public c h() {
        c cVar = new c(this.f42382a);
        CharSequence charSequence = this.f42383b;
        w wVar = cVar.f42387a;
        wVar.f42383b = charSequence;
        wVar.f42384c = this.f42384c;
        return cVar;
    }

    @x0(28)
    w(NotificationChannelGroup notificationChannelGroup) {
        this(notificationChannelGroup, Collections.EMPTY_LIST);
    }

    @x0(26)
    w(NotificationChannelGroup notificationChannelGroup, List<NotificationChannel> list) {
        this(notificationChannelGroup.getId());
        this.f42383b = notificationChannelGroup.getName();
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 28) {
            this.f42384c = b.a(notificationChannelGroup);
        }
        if (i10 >= 28) {
            this.f42385d = b.b(notificationChannelGroup);
            this.f42386e = b(notificationChannelGroup.getChannels());
        } else {
            this.f42386e = b(list);
        }
    }
}