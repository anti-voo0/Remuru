package androidx.core.app;

import android.annotation.SuppressLint;
import android.app.Notification;
import android.app.PendingIntent;
import android.app.Person;
import android.app.RemoteInput;
import android.content.Context;
import android.content.LocusId;
import android.content.pm.PackageManager;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.media.AudioAttributes;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.os.SystemClock;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.text.style.TextAppearanceSpan;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RemoteViews;
import android.widget.TextView;
import androidx.annotation.c1;
import androidx.annotation.w0;
import androidx.annotation.x0;
import androidx.core.app.k0;
import androidx.core.app.m0;
import androidx.core.graphics.drawable.IconCompat;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import k1.a;

/* JADX INFO: compiled from: NotificationCompat.java */
/* JADX INFO: loaded from: classes2.dex */
public class y {
    public static final int A = 2;

    @c1({c1.a.LIBRARY_GROUP_PREFIX})
    public static final int A0 = 3;
    public static final int B0 = 1;
    public static final int C0 = 0;
    public static final int D0 = -1;
    public static final int Z0 = 0;

    /* JADX INFO: renamed from: a1, reason: collision with root package name */
    public static final int f42390a1 = 1;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    public static final int f42393b1 = 2;

    /* JADX INFO: renamed from: c1, reason: collision with root package name */
    public static final int f42396c1 = 0;

    /* JADX INFO: renamed from: d1, reason: collision with root package name */
    public static final int f42399d1 = 1;

    /* JADX INFO: renamed from: e1, reason: collision with root package name */
    public static final int f42402e1 = 2;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f42406g = -1;

    /* JADX INFO: renamed from: g1, reason: collision with root package name */
    public static final int f42408g1 = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f42409h = 1;

    /* JADX INFO: renamed from: h1, reason: collision with root package name */
    public static final int f42411h1 = 1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f42412i = 2;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public static final int f42414i1 = 2;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f42415j = 4;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f42417k = -1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f42419l = 1;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int f42421m = 2;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int f42423n = 4;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int f42425o = 8;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int f42427p = 16;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int f42429q = 32;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int f42431r = 64;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Deprecated
    public static final int f42433s = 128;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final int f42435t = 256;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final int f42437u = 512;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final int f42439v = 4096;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final int f42441w = 0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final int f42443x = -1;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final int f42445y = -2;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final int f42447z = 1;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    @androidx.annotation.l
    public static final int f42448z0 = 0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    @SuppressLint({"ActionValue"})
    public static final String f42424n0 = "android.callPerson";
    public static final String M0 = "social";

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    @SuppressLint({"ActionValue"})
    public static final String f42416j0 = "android.messages.historic";
    public static final String I0 = "event";

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    @SuppressLint({"ActionValue"})
    public static final String f42404f0 = "android.selfDisplayName";
    public static final String E0 = "call";

    /* JADX INFO: renamed from: f1, reason: collision with root package name */
    public static final String f42405f1 = "silent";

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    @SuppressLint({"ActionValue"})
    public static final String f42392b0 = "android.people.list";

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    @SuppressLint({"ActionValue"})
    public static final String f42442w0 = "android.declineColor";
    public static final String V0 = "location_sharing";

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    @SuppressLint({"ActionValue"})
    public static final String f42434s0 = "android.answerIntent";
    public static final String R0 = "reminder";

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    @SuppressLint({"ActionValue"})
    public static final String f42426o0 = "android.callPersonCompat";
    public static final String N0 = "err";

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    @SuppressLint({"ActionValue"})
    public static final String f42418k0 = "android.isGroupConversation";
    public static final String J0 = "promo";

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    @SuppressLint({"ActionValue"})
    public static final String f42407g0 = "android.messagingStyleUser";
    public static final String F0 = "navigation";

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    @SuppressLint({"ActionValue"})
    public static final String f42395c0 = "android.backgroundImageUri";

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    @SuppressLint({"ActionValue"})
    public static final String f42444x0 = "android.hiddenConversationTitle";
    public static final String W0 = "stopwatch";

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    @SuppressLint({"ActionValue"})
    public static final String f42436t0 = "android.declineIntent";
    public static final String S0 = "recommendation";

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    @SuppressLint({"ActionValue"})
    public static final String f42428p0 = "android.verificationIcon";
    public static final String O0 = "transport";

    @SuppressLint({"ActionValue"})
    public static final String B = "android.title";

    @SuppressLint({"ActionValue"})
    public static final String C = "android.title.big";

    @SuppressLint({"ActionValue"})
    public static final String D = "android.text";

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    @SuppressLint({"ActionValue"})
    public static final String f42420l0 = "android.callType";

    @SuppressLint({"ActionValue"})
    public static final String E = "android.subText";
    public static final String K0 = "alarm";

    @SuppressLint({"ActionValue"})
    public static final String F = "android.remoteInputHistory";

    @SuppressLint({"ActionValue"})
    public static final String G = "android.infoText";

    @SuppressLint({"ActionValue"})
    public static final String H = "android.summaryText";

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    @SuppressLint({"ActionValue"})
    public static final String f42410h0 = "android.conversationTitle";
    public static final String G0 = "msg";

    @SuppressLint({"ActionValue"})
    public static final String I = "android.bigText";

    @SuppressLint({"ActionValue"})
    public static final String J = "android.icon";

    @SuppressLint({"ActionValue"})
    public static final String K = "android.largeIcon";

    @SuppressLint({"ActionValue"})
    public static final String L = "android.largeIcon.big";

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    @SuppressLint({"ActionValue"})
    public static final String f42398d0 = "android.mediaSession";

    @SuppressLint({"ActionValue"})
    public static final String M = "android.progress";

    @SuppressLint({"ActionValue"})
    public static final String N = "android.progressMax";

    @SuppressLint({"ActionValue"})
    public static final String O = "android.progressIndeterminate";

    @SuppressLint({"ActionValue"})
    public static final String P = "android.showChronometer";

    @SuppressLint({"ActionValue"})
    public static final String Q = "android.chronometerCountDown";

    @SuppressLint({"ActionValue"})
    public static final String R = "android.colorized";

    @SuppressLint({"ActionValue"})
    public static final String S = "android.showWhen";

    @SuppressLint({"ActionValue"})
    public static final String T = "android.picture";

    @SuppressLint({"ActionValue"})
    public static final String U = "android.pictureIcon";

    @SuppressLint({"ActionValue"})
    public static final String V = "android.pictureContentDescription";

    @SuppressLint({"ActionValue"})
    public static final String W = "android.showBigPictureWhenCollapsed";

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    @SuppressLint({"ActionValue"})
    public static final String f42446y0 = "android.audioContents";

    @SuppressLint({"ActionValue"})
    public static final String X = "android.textLines";
    public static final String X0 = "missed_call";

    @SuppressLint({"ActionValue"})
    public static final String Y = "android.template";
    public static final String Z = "androidx.core.app.extra.COMPAT_TEMPLATE";

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    @SuppressLint({"ActionValue"})
    public static final String f42438u0 = "android.hangUpIntent";
    public static final String T0 = "status";

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    @SuppressLint({"ActionValue"})
    public static final String f42430q0 = "android.verificationIconCompat";
    public static final String P0 = "sys";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f42388a = "NotifCompat";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @SuppressLint({"ActionValue"})
    public static final String f42391b = "android.intent.category.NOTIFICATION_PREFERENCES";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @SuppressLint({"ActionValue"})
    public static final String f42394c = "android.intent.extra.CHANNEL_ID";

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    @SuppressLint({"ActionValue"})
    public static final String f42422m0 = "android.callIsVideo";
    public static final String L0 = "progress";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @SuppressLint({"ActionValue"})
    public static final String f42397d = "android.intent.extra.CHANNEL_GROUP_ID";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @SuppressLint({"ActionValue"})
    public static final String f42400e = "android.intent.extra.NOTIFICATION_TAG";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @SuppressLint({"ActionValue"})
    public static final String f42403f = "android.intent.extra.NOTIFICATION_ID";

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    @SuppressLint({"ActionValue"})
    public static final String f42413i0 = "android.messages";
    public static final String H0 = "email";

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    @SuppressLint({"ActionValue"})
    public static final String f42401e0 = "android.compactActions";

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    @SuppressLint({"ActionValue"})
    @Deprecated
    public static final String f42389a0 = "android.people";
    public static final String Y0 = "voicemail";

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    @SuppressLint({"ActionValue"})
    public static final String f42440v0 = "android.answerColor";
    public static final String U0 = "workout";

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    @SuppressLint({"ActionValue"})
    public static final String f42432r0 = "android.verificationText";
    public static final String Q0 = "service";

    /* JADX INFO: compiled from: NotificationCompat.java */
    public static class b {

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public static final int f42475m = 0;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public static final int f42476n = 1;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public static final int f42477o = 2;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public static final int f42478p = 3;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final int f42479q = 4;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public static final int f42480r = 5;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public static final int f42481s = 6;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public static final int f42482t = 7;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public static final int f42483u = 8;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public static final int f42484v = 9;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public static final int f42485w = 10;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        static final String f42486x = "android.support.action.showsUserInterface";

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        static final String f42487y = "android.support.action.semanticAction";

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Bundle f42488a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private IconCompat f42489b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final m0[] f42490c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final m0[] f42491d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f42492e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        boolean f42493f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final int f42494g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final boolean f42495h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        @Deprecated
        public int f42496i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public CharSequence f42497j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public PendingIntent f42498k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private boolean f42499l;

        /* JADX INFO: compiled from: NotificationCompat.java */
        public static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final IconCompat f42500a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final CharSequence f42501b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private final PendingIntent f42502c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private boolean f42503d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private final Bundle f42504e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private ArrayList<m0> f42505f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            private int f42506g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            private boolean f42507h;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            private boolean f42508i;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            private boolean f42509j;

            /* JADX INFO: renamed from: androidx.core.app.y$b$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: NotificationCompat.java */
            @x0(20)
            static class C0332a {
                private C0332a() {
                }

                static Bundle a(Notification.Action action) {
                    return action.getExtras();
                }

                static RemoteInput[] b(Notification.Action action) {
                    return action.getRemoteInputs();
                }
            }

            /* JADX INFO: renamed from: androidx.core.app.y$b$a$b, reason: collision with other inner class name */
            /* JADX INFO: compiled from: NotificationCompat.java */
            @x0(23)
            static class C0333b {
                private C0333b() {
                }

                static Icon a(Notification.Action action) {
                    return action.getIcon();
                }
            }

            /* JADX INFO: compiled from: NotificationCompat.java */
            @x0(24)
            static class c {
                private c() {
                }

                static boolean a(Notification.Action action) {
                    return action.getAllowGeneratedReplies();
                }
            }

            /* JADX INFO: compiled from: NotificationCompat.java */
            @x0(28)
            static class d {
                private d() {
                }

                static int a(Notification.Action action) {
                    return action.getSemanticAction();
                }
            }

            /* JADX INFO: compiled from: NotificationCompat.java */
            @x0(29)
            static class e {
                private e() {
                }

                static boolean a(Notification.Action action) {
                    return action.isContextual();
                }
            }

            /* JADX INFO: compiled from: NotificationCompat.java */
            @x0(31)
            static class f {
                private f() {
                }

                static boolean a(Notification.Action action) {
                    return action.isAuthenticationRequired();
                }
            }

            public a(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent) {
                this(iconCompat, charSequence, pendingIntent, new Bundle(), null, true, 0, true, false, false);
            }

            private void d() {
                if (this.f42508i && this.f42502c == null) {
                    throw new NullPointerException("Contextual Actions must contain a valid PendingIntent");
                }
            }

            @c1({c1.a.LIBRARY_GROUP_PREFIX})
            public static a f(Notification.Action action) {
                a aVar = C0333b.a(action) != null ? new a(IconCompat.m(C0333b.a(action)), action.title, action.actionIntent) : new a(action.icon, action.title, action.actionIntent);
                RemoteInput[] remoteInputArrB = C0332a.b(action);
                if (remoteInputArrB != null && remoteInputArrB.length != 0) {
                    for (RemoteInput remoteInput : remoteInputArrB) {
                        aVar.b(m0.a.c(remoteInput));
                    }
                }
                int i10 = Build.VERSION.SDK_INT;
                aVar.f42503d = c.a(action);
                if (i10 >= 28) {
                    aVar.f42506g = d.a(action);
                }
                if (i10 >= 29) {
                    aVar.f42508i = e.a(action);
                }
                if (i10 >= 31) {
                    aVar.f42509j = f.a(action);
                }
                aVar.a(C0332a.a(action));
                return aVar;
            }

            public a a(Bundle bundle) {
                if (bundle != null) {
                    this.f42504e.putAll(bundle);
                }
                return this;
            }

            public a b(m0 m0Var) {
                if (this.f42505f == null) {
                    this.f42505f = new ArrayList<>();
                }
                if (m0Var != null) {
                    this.f42505f.add(m0Var);
                }
                return this;
            }

            public b c() {
                d();
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList<m0> arrayList3 = this.f42505f;
                if (arrayList3 != null) {
                    int size = arrayList3.size();
                    int i10 = 0;
                    while (i10 < size) {
                        m0 m0Var = arrayList3.get(i10);
                        i10++;
                        m0 m0Var2 = m0Var;
                        if (m0Var2.r()) {
                            arrayList.add(m0Var2);
                        } else {
                            arrayList2.add(m0Var2);
                        }
                    }
                }
                return new b(this.f42500a, this.f42501b, this.f42502c, this.f42504e, arrayList2.isEmpty() ? null : (m0[]) arrayList2.toArray(new m0[arrayList2.size()]), arrayList.isEmpty() ? null : (m0[]) arrayList.toArray(new m0[arrayList.size()]), this.f42503d, this.f42506g, this.f42507h, this.f42508i, this.f42509j);
            }

            public a e(InterfaceC0334b interfaceC0334b) {
                interfaceC0334b.a(this);
                return this;
            }

            public Bundle g() {
                return this.f42504e;
            }

            public a h(boolean z10) {
                this.f42503d = z10;
                return this;
            }

            public a i(boolean z10) {
                this.f42509j = z10;
                return this;
            }

            public a j(boolean z10) {
                this.f42508i = z10;
                return this;
            }

            public a k(int i10) {
                this.f42506g = i10;
                return this;
            }

            public a l(boolean z10) {
                this.f42507h = z10;
                return this;
            }

            public a(int i10, CharSequence charSequence, PendingIntent pendingIntent) {
                this(i10 != 0 ? IconCompat.w(null, "", i10) : null, charSequence, pendingIntent, new Bundle(), null, true, 0, true, false, false);
            }

            public a(b bVar) {
                this(bVar.f(), bVar.f42497j, bVar.f42498k, new Bundle(bVar.f42488a), bVar.g(), bVar.b(), bVar.h(), bVar.f42493f, bVar.l(), bVar.k());
            }

            private a(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent, Bundle bundle, m0[] m0VarArr, boolean z10, int i10, boolean z11, boolean z12, boolean z13) {
                this.f42503d = true;
                this.f42507h = true;
                this.f42500a = iconCompat;
                this.f42501b = n.A(charSequence);
                this.f42502c = pendingIntent;
                this.f42504e = bundle;
                this.f42505f = m0VarArr == null ? null : new ArrayList<>(Arrays.asList(m0VarArr));
                this.f42503d = z10;
                this.f42506g = i10;
                this.f42507h = z11;
                this.f42508i = z12;
                this.f42509j = z13;
            }
        }

        /* JADX INFO: renamed from: androidx.core.app.y$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: NotificationCompat.java */
        public interface InterfaceC0334b {
            a a(a aVar);
        }

        /* JADX INFO: compiled from: NotificationCompat.java */
        @Retention(RetentionPolicy.SOURCE)
        public @interface c {
        }

        public b(int i10, CharSequence charSequence, PendingIntent pendingIntent) {
            this(i10 != 0 ? IconCompat.w(null, "", i10) : null, charSequence, pendingIntent);
        }

        public PendingIntent a() {
            return this.f42498k;
        }

        public boolean b() {
            return this.f42492e;
        }

        public m0[] c() {
            return this.f42491d;
        }

        public Bundle d() {
            return this.f42488a;
        }

        @Deprecated
        public int e() {
            return this.f42496i;
        }

        public IconCompat f() {
            int i10;
            if (this.f42489b == null && (i10 = this.f42496i) != 0) {
                this.f42489b = IconCompat.w(null, "", i10);
            }
            return this.f42489b;
        }

        public m0[] g() {
            return this.f42490c;
        }

        public int h() {
            return this.f42494g;
        }

        public boolean i() {
            return this.f42493f;
        }

        public CharSequence j() {
            return this.f42497j;
        }

        public boolean k() {
            return this.f42499l;
        }

        public boolean l() {
            return this.f42495h;
        }

        /* JADX INFO: compiled from: NotificationCompat.java */
        public static final class d implements InterfaceC0334b {

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private static final String f42510e = "android.wearable.EXTENSIONS";

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private static final String f42511f = "flags";

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            private static final String f42512g = "inProgressLabel";

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            private static final String f42513h = "confirmLabel";

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            private static final String f42514i = "cancelLabel";

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            private static final int f42515j = 1;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            private static final int f42516k = 2;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            private static final int f42517l = 4;

            /* JADX INFO: renamed from: m, reason: collision with root package name */
            private static final int f42518m = 1;

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private int f42519a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private CharSequence f42520b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private CharSequence f42521c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private CharSequence f42522d;

            public d() {
                this.f42519a = 1;
            }

            private void l(int i10, boolean z10) {
                if (z10) {
                    this.f42519a = i10 | this.f42519a;
                } else {
                    this.f42519a = (~i10) & this.f42519a;
                }
            }

            @Override // androidx.core.app.y.b.InterfaceC0334b
            public a a(a aVar) {
                Bundle bundle = new Bundle();
                int i10 = this.f42519a;
                if (i10 != 1) {
                    bundle.putInt("flags", i10);
                }
                CharSequence charSequence = this.f42520b;
                if (charSequence != null) {
                    bundle.putCharSequence("inProgressLabel", charSequence);
                }
                CharSequence charSequence2 = this.f42521c;
                if (charSequence2 != null) {
                    bundle.putCharSequence("confirmLabel", charSequence2);
                }
                CharSequence charSequence3 = this.f42522d;
                if (charSequence3 != null) {
                    bundle.putCharSequence("cancelLabel", charSequence3);
                }
                aVar.g().putBundle("android.wearable.EXTENSIONS", bundle);
                return aVar;
            }

            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public d clone() {
                d dVar = new d();
                dVar.f42519a = this.f42519a;
                dVar.f42520b = this.f42520b;
                dVar.f42521c = this.f42521c;
                dVar.f42522d = this.f42522d;
                return dVar;
            }

            @Deprecated
            public CharSequence c() {
                return this.f42522d;
            }

            @Deprecated
            public CharSequence d() {
                return this.f42521c;
            }

            public boolean e() {
                return (this.f42519a & 4) != 0;
            }

            public boolean f() {
                return (this.f42519a & 2) != 0;
            }

            @Deprecated
            public CharSequence g() {
                return this.f42520b;
            }

            public boolean h() {
                return (this.f42519a & 1) != 0;
            }

            public d i(boolean z10) {
                l(1, z10);
                return this;
            }

            @Deprecated
            public d j(CharSequence charSequence) {
                this.f42522d = charSequence;
                return this;
            }

            @Deprecated
            public d k(CharSequence charSequence) {
                this.f42521c = charSequence;
                return this;
            }

            public d m(boolean z10) {
                l(4, z10);
                return this;
            }

            public d n(boolean z10) {
                l(2, z10);
                return this;
            }

            @Deprecated
            public d o(CharSequence charSequence) {
                this.f42520b = charSequence;
                return this;
            }

            public d(b bVar) {
                this.f42519a = 1;
                Bundle bundle = bVar.d().getBundle("android.wearable.EXTENSIONS");
                if (bundle != null) {
                    this.f42519a = bundle.getInt("flags", 1);
                    this.f42520b = bundle.getCharSequence("inProgressLabel");
                    this.f42521c = bundle.getCharSequence("confirmLabel");
                    this.f42522d = bundle.getCharSequence("cancelLabel");
                }
            }
        }

        public b(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent) {
            this(iconCompat, charSequence, pendingIntent, new Bundle(), (m0[]) null, (m0[]) null, true, 0, true, false, false);
        }

        b(int i10, CharSequence charSequence, PendingIntent pendingIntent, Bundle bundle, m0[] m0VarArr, m0[] m0VarArr2, boolean z10, int i11, boolean z11, boolean z12, boolean z13) {
            this(i10 != 0 ? IconCompat.w(null, "", i10) : null, charSequence, pendingIntent, bundle, m0VarArr, m0VarArr2, z10, i11, z11, z12, z13);
        }

        b(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent, Bundle bundle, m0[] m0VarArr, m0[] m0VarArr2, boolean z10, int i10, boolean z11, boolean z12, boolean z13) {
            this.f42493f = true;
            this.f42489b = iconCompat;
            if (iconCompat != null && iconCompat.B() == 2) {
                this.f42496i = iconCompat.y();
            }
            this.f42497j = n.A(charSequence);
            this.f42498k = pendingIntent;
            this.f42488a = bundle == null ? new Bundle() : bundle;
            this.f42490c = m0VarArr;
            this.f42491d = m0VarArr2;
            this.f42492e = z10;
            this.f42494g = i10;
            this.f42493f = z11;
            this.f42495h = z12;
            this.f42499l = z13;
        }
    }

    /* JADX INFO: compiled from: NotificationCompat.java */
    @x0(20)
    static class c {
        private c() {
        }

        static boolean a(RemoteInput remoteInput) {
            return remoteInput.getAllowFreeFormInput();
        }

        static CharSequence[] b(RemoteInput remoteInput) {
            return remoteInput.getChoices();
        }

        static Bundle c(Notification.Action action) {
            return action.getExtras();
        }

        static Bundle d(RemoteInput remoteInput) {
            return remoteInput.getExtras();
        }

        static String e(Notification notification) {
            return notification.getGroup();
        }

        static CharSequence f(RemoteInput remoteInput) {
            return remoteInput.getLabel();
        }

        static RemoteInput[] g(Notification.Action action) {
            return action.getRemoteInputs();
        }

        static String h(RemoteInput remoteInput) {
            return remoteInput.getResultKey();
        }

        static String i(Notification notification) {
            return notification.getSortKey();
        }
    }

    /* JADX INFO: compiled from: NotificationCompat.java */
    @x0(23)
    static class d {
        private d() {
        }

        static Icon a(Notification.Action action) {
            return action.getIcon();
        }
    }

    /* JADX INFO: compiled from: NotificationCompat.java */
    @x0(24)
    static class e {
        private e() {
        }

        static boolean a(Notification.Action action) {
            return action.getAllowGeneratedReplies();
        }
    }

    /* JADX INFO: compiled from: NotificationCompat.java */
    @x0(26)
    static class f {
        private f() {
        }

        static int a(Notification notification) {
            return notification.getBadgeIconType();
        }

        static String b(Notification notification) {
            return notification.getChannelId();
        }

        static int c(Notification notification) {
            return notification.getGroupAlertBehavior();
        }

        static CharSequence d(Notification notification) {
            return notification.getSettingsText();
        }

        static String e(Notification notification) {
            return notification.getShortcutId();
        }

        static long f(Notification notification) {
            return notification.getTimeoutAfter();
        }
    }

    /* JADX INFO: compiled from: NotificationCompat.java */
    @x0(28)
    static class g {
        private g() {
        }

        static int a(Notification.Action action) {
            return action.getSemanticAction();
        }
    }

    /* JADX INFO: compiled from: NotificationCompat.java */
    @x0(29)
    static class h {
        private h() {
        }

        static boolean a(Notification notification) {
            return notification.getAllowSystemGeneratedContextualActions();
        }

        static Notification.BubbleMetadata b(Notification notification) {
            return notification.getBubbleMetadata();
        }

        static int c(RemoteInput remoteInput) {
            return remoteInput.getEditChoicesBeforeSending();
        }

        static LocusId d(Notification notification) {
            return notification.getLocusId();
        }

        static boolean e(Notification.Action action) {
            return action.isContextual();
        }
    }

    /* JADX INFO: compiled from: NotificationCompat.java */
    @x0(31)
    static class i {
        private i() {
        }

        static boolean a(Notification.Action action) {
            return action.isAuthenticationRequired();
        }
    }

    /* JADX INFO: compiled from: NotificationCompat.java */
    @c1({c1.a.LIBRARY_GROUP_PREFIX})
    @Retention(RetentionPolicy.SOURCE)
    public @interface j {
    }

    /* JADX INFO: compiled from: NotificationCompat.java */
    public static class k extends AbstractC0335y {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final String f42523j = "androidx.core.app.NotificationCompat$BigPictureStyle";

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private IconCompat f42524e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private IconCompat f42525f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f42526g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private CharSequence f42527h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private boolean f42528i;

        /* JADX INFO: compiled from: NotificationCompat.java */
        @x0(23)
        private static class a {
            private a() {
            }

            @x0(23)
            static void a(Notification.BigPictureStyle bigPictureStyle, Icon icon) {
                bigPictureStyle.bigLargeIcon(icon);
            }
        }

        /* JADX INFO: compiled from: NotificationCompat.java */
        @x0(31)
        private static class b {
            private b() {
            }

            @x0(31)
            static void a(Notification.BigPictureStyle bigPictureStyle, Icon icon) {
                bigPictureStyle.bigPicture(icon);
            }

            @x0(31)
            static void b(Notification.BigPictureStyle bigPictureStyle, CharSequence charSequence) {
                bigPictureStyle.setContentDescription(charSequence);
            }

            @x0(31)
            static void c(Notification.BigPictureStyle bigPictureStyle, boolean z10) {
                bigPictureStyle.showBigPictureWhenCollapsed(z10);
            }
        }

        public k() {
        }

        private static IconCompat A(Parcelable parcelable) {
            if (parcelable == null) {
                return null;
            }
            if (parcelable instanceof Icon) {
                return IconCompat.l((Icon) parcelable);
            }
            if (parcelable instanceof Bitmap) {
                return IconCompat.r((Bitmap) parcelable);
            }
            return null;
        }

        @c1({c1.a.LIBRARY_GROUP_PREFIX})
        public static IconCompat F(Bundle bundle) {
            if (bundle == null) {
                return null;
            }
            Parcelable parcelable = bundle.getParcelable("android.picture");
            return parcelable != null ? A(parcelable) : A(bundle.getParcelable("android.pictureIcon"));
        }

        public k B(Bitmap bitmap) {
            this.f42525f = bitmap == null ? null : IconCompat.r(bitmap);
            this.f42526g = true;
            return this;
        }

        @x0(23)
        public k C(Icon icon) {
            this.f42525f = icon == null ? null : IconCompat.l(icon);
            this.f42526g = true;
            return this;
        }

        public k D(Bitmap bitmap) {
            this.f42524e = bitmap == null ? null : IconCompat.r(bitmap);
            return this;
        }

        @x0(31)
        public k E(Icon icon) {
            this.f42524e = IconCompat.l(icon);
            return this;
        }

        public k G(CharSequence charSequence) {
            this.f42643b = n.A(charSequence);
            return this;
        }

        @x0(31)
        public k H(CharSequence charSequence) {
            this.f42527h = charSequence;
            return this;
        }

        public k I(CharSequence charSequence) {
            this.f42644c = n.A(charSequence);
            this.f42645d = true;
            return this;
        }

        @x0(31)
        public k J(boolean z10) {
            this.f42528i = z10;
            return this;
        }

        @Override // androidx.core.app.y.AbstractC0335y
        @c1({c1.a.LIBRARY_GROUP_PREFIX})
        public void b(androidx.core.app.u uVar) {
            Notification.BigPictureStyle bigContentTitle = new Notification.BigPictureStyle(uVar.a()).setBigContentTitle(this.f42643b);
            IconCompat iconCompat = this.f42524e;
            if (iconCompat != null) {
                if (Build.VERSION.SDK_INT >= 31) {
                    b.a(bigContentTitle, this.f42524e.K(uVar instanceof androidx.core.app.a0 ? ((androidx.core.app.a0) uVar).f() : null));
                } else if (iconCompat.B() == 1) {
                    bigContentTitle = bigContentTitle.bigPicture(this.f42524e.x());
                }
            }
            if (this.f42526g) {
                if (this.f42525f == null) {
                    bigContentTitle.bigLargeIcon((Bitmap) null);
                } else {
                    a.a(bigContentTitle, this.f42525f.K(uVar instanceof androidx.core.app.a0 ? ((androidx.core.app.a0) uVar).f() : null));
                }
            }
            if (this.f42645d) {
                bigContentTitle.setSummaryText(this.f42644c);
            }
            if (Build.VERSION.SDK_INT >= 31) {
                b.c(bigContentTitle, this.f42528i);
                b.b(bigContentTitle, this.f42527h);
            }
        }

        @Override // androidx.core.app.y.AbstractC0335y
        @c1({c1.a.LIBRARY_GROUP_PREFIX})
        protected void g(Bundle bundle) {
            super.g(bundle);
            bundle.remove("android.largeIcon.big");
            bundle.remove("android.picture");
            bundle.remove("android.pictureIcon");
            bundle.remove("android.showBigPictureWhenCollapsed");
        }

        @Override // androidx.core.app.y.AbstractC0335y
        @c1({c1.a.LIBRARY_GROUP_PREFIX})
        protected String t() {
            return "androidx.core.app.NotificationCompat$BigPictureStyle";
        }

        @Override // androidx.core.app.y.AbstractC0335y
        @c1({c1.a.LIBRARY_GROUP_PREFIX})
        protected void y(Bundle bundle) {
            super.y(bundle);
            if (bundle.containsKey("android.largeIcon.big")) {
                this.f42525f = A(bundle.getParcelable("android.largeIcon.big"));
                this.f42526g = true;
            }
            this.f42524e = F(bundle);
            this.f42528i = bundle.getBoolean("android.showBigPictureWhenCollapsed");
        }

        public k(n nVar) {
            z(nVar);
        }
    }

    /* JADX INFO: compiled from: NotificationCompat.java */
    public static class l extends AbstractC0335y {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final String f42529f = "androidx.core.app.NotificationCompat$BigTextStyle";

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private CharSequence f42530e;

        public l() {
        }

        public l A(CharSequence charSequence) {
            this.f42530e = n.A(charSequence);
            return this;
        }

        public l B(CharSequence charSequence) {
            this.f42643b = n.A(charSequence);
            return this;
        }

        public l C(CharSequence charSequence) {
            this.f42644c = n.A(charSequence);
            this.f42645d = true;
            return this;
        }

        @Override // androidx.core.app.y.AbstractC0335y
        @c1({c1.a.LIBRARY_GROUP_PREFIX})
        public void a(Bundle bundle) {
            super.a(bundle);
        }

        @Override // androidx.core.app.y.AbstractC0335y
        @c1({c1.a.LIBRARY_GROUP_PREFIX})
        public void b(androidx.core.app.u uVar) {
            Notification.BigTextStyle bigTextStyleBigText = new Notification.BigTextStyle(uVar.a()).setBigContentTitle(this.f42643b).bigText(this.f42530e);
            if (this.f42645d) {
                bigTextStyleBigText.setSummaryText(this.f42644c);
            }
        }

        @Override // androidx.core.app.y.AbstractC0335y
        @c1({c1.a.LIBRARY_GROUP_PREFIX})
        protected void g(Bundle bundle) {
            super.g(bundle);
            bundle.remove("android.bigText");
        }

        @Override // androidx.core.app.y.AbstractC0335y
        @c1({c1.a.LIBRARY_GROUP_PREFIX})
        protected String t() {
            return "androidx.core.app.NotificationCompat$BigTextStyle";
        }

        @Override // androidx.core.app.y.AbstractC0335y
        @c1({c1.a.LIBRARY_GROUP_PREFIX})
        protected void y(Bundle bundle) {
            super.y(bundle);
            this.f42530e = bundle.getCharSequence("android.bigText");
        }

        public l(n nVar) {
            z(nVar);
        }
    }

    /* JADX INFO: compiled from: NotificationCompat.java */
    public static final class m {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final int f42531h = 1;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final int f42532i = 2;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private PendingIntent f42533a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private PendingIntent f42534b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private IconCompat f42535c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f42536d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @androidx.annotation.q
        private int f42537e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f42538f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private String f42539g;

        /* JADX INFO: compiled from: NotificationCompat.java */
        @x0(29)
        private static class a {
            private a() {
            }

            @x0(29)
            static m a(Notification.BubbleMetadata bubbleMetadata) {
                if (bubbleMetadata == null || bubbleMetadata.getIntent() == null) {
                    return null;
                }
                c cVar = new c(bubbleMetadata.getIntent(), IconCompat.l(bubbleMetadata.getIcon()));
                cVar.b(bubbleMetadata.getAutoExpandBubble());
                cVar.c(bubbleMetadata.getDeleteIntent());
                cVar.i(bubbleMetadata.isNotificationSuppressed());
                if (bubbleMetadata.getDesiredHeight() != 0) {
                    cVar.d(bubbleMetadata.getDesiredHeight());
                }
                if (bubbleMetadata.getDesiredHeightResId() != 0) {
                    cVar.e(bubbleMetadata.getDesiredHeightResId());
                }
                return cVar.a();
            }

            @x0(29)
            static Notification.BubbleMetadata b(m mVar) {
                if (mVar == null || mVar.g() == null) {
                    return null;
                }
                Notification.BubbleMetadata.Builder suppressNotification = new Notification.BubbleMetadata.Builder().setIcon(mVar.f().J()).setIntent(mVar.g()).setDeleteIntent(mVar.c()).setAutoExpandBubble(mVar.b()).setSuppressNotification(mVar.i());
                if (mVar.d() != 0) {
                    suppressNotification.setDesiredHeight(mVar.d());
                }
                if (mVar.e() != 0) {
                    suppressNotification.setDesiredHeightResId(mVar.e());
                }
                return suppressNotification.build();
            }
        }

        /* JADX INFO: compiled from: NotificationCompat.java */
        @x0(30)
        private static class b {
            private b() {
            }

            @x0(30)
            static m a(Notification.BubbleMetadata bubbleMetadata) {
                if (bubbleMetadata == null) {
                    return null;
                }
                c cVar = bubbleMetadata.getShortcutId() != null ? new c(bubbleMetadata.getShortcutId()) : new c(bubbleMetadata.getIntent(), IconCompat.l(bubbleMetadata.getIcon()));
                cVar.b(bubbleMetadata.getAutoExpandBubble());
                cVar.c(bubbleMetadata.getDeleteIntent());
                cVar.i(bubbleMetadata.isNotificationSuppressed());
                if (bubbleMetadata.getDesiredHeight() != 0) {
                    cVar.d(bubbleMetadata.getDesiredHeight());
                }
                if (bubbleMetadata.getDesiredHeightResId() != 0) {
                    cVar.e(bubbleMetadata.getDesiredHeightResId());
                }
                return cVar.a();
            }

            @x0(30)
            static Notification.BubbleMetadata b(m mVar) {
                if (mVar == null) {
                    return null;
                }
                Notification.BubbleMetadata.Builder builder = mVar.h() != null ? new Notification.BubbleMetadata.Builder(mVar.h()) : new Notification.BubbleMetadata.Builder(mVar.g(), mVar.f().J());
                builder.setDeleteIntent(mVar.c()).setAutoExpandBubble(mVar.b()).setSuppressNotification(mVar.i());
                if (mVar.d() != 0) {
                    builder.setDesiredHeight(mVar.d());
                }
                if (mVar.e() != 0) {
                    builder.setDesiredHeightResId(mVar.e());
                }
                return builder.build();
            }
        }

        /* JADX INFO: compiled from: NotificationCompat.java */
        public static final class c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private PendingIntent f42540a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private IconCompat f42541b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private int f42542c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            @androidx.annotation.q
            private int f42543d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private int f42544e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private PendingIntent f42545f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            private String f42546g;

            @Deprecated
            public c() {
            }

            private c f(int i10, boolean z10) {
                if (z10) {
                    this.f42544e = i10 | this.f42544e;
                    return this;
                }
                this.f42544e = (~i10) & this.f42544e;
                return this;
            }

            public m a() {
                String str = this.f42546g;
                if (str == null && this.f42540a == null) {
                    throw new NullPointerException("Must supply pending intent or shortcut to bubble");
                }
                if (str == null && this.f42541b == null) {
                    throw new NullPointerException("Must supply an icon or shortcut for the bubble");
                }
                PendingIntent pendingIntent = this.f42540a;
                PendingIntent pendingIntent2 = this.f42545f;
                IconCompat iconCompat = this.f42541b;
                int i10 = this.f42542c;
                int i11 = this.f42543d;
                int i12 = this.f42544e;
                m mVar = new m(pendingIntent, pendingIntent2, iconCompat, i10, i11, i12, str);
                mVar.j(i12);
                return mVar;
            }

            public c b(boolean z10) {
                f(1, z10);
                return this;
            }

            public c c(PendingIntent pendingIntent) {
                this.f42545f = pendingIntent;
                return this;
            }

            public c d(@androidx.annotation.r(unit = 0) int i10) {
                this.f42542c = Math.max(i10, 0);
                this.f42543d = 0;
                return this;
            }

            public c e(@androidx.annotation.q int i10) {
                this.f42543d = i10;
                this.f42542c = 0;
                return this;
            }

            public c g(IconCompat iconCompat) {
                if (this.f42546g != null) {
                    throw new IllegalStateException("Created as a shortcut bubble, cannot set an Icon. Consider using BubbleMetadata.Builder(PendingIntent,Icon) instead.");
                }
                if (iconCompat == null) {
                    throw new NullPointerException("Bubbles require non-null icon");
                }
                this.f42541b = iconCompat;
                return this;
            }

            public c h(PendingIntent pendingIntent) {
                if (this.f42546g != null) {
                    throw new IllegalStateException("Created as a shortcut bubble, cannot set a PendingIntent. Consider using BubbleMetadata.Builder(PendingIntent,Icon) instead.");
                }
                if (pendingIntent == null) {
                    throw new NullPointerException("Bubble requires non-null pending intent");
                }
                this.f42540a = pendingIntent;
                return this;
            }

            public c i(boolean z10) {
                f(2, z10);
                return this;
            }

            @x0(30)
            public c(String str) {
                if (TextUtils.isEmpty(str)) {
                    throw new NullPointerException("Bubble requires a non-null shortcut id");
                }
                this.f42546g = str;
            }

            public c(PendingIntent pendingIntent, IconCompat iconCompat) {
                if (pendingIntent == null) {
                    throw new NullPointerException("Bubble requires non-null pending intent");
                }
                if (iconCompat != null) {
                    this.f42540a = pendingIntent;
                    this.f42541b = iconCompat;
                    return;
                }
                throw new NullPointerException("Bubbles require non-null icon");
            }
        }

        public static m a(Notification.BubbleMetadata bubbleMetadata) {
            if (bubbleMetadata == null) {
                return null;
            }
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 30) {
                return b.a(bubbleMetadata);
            }
            if (i10 == 29) {
                return a.a(bubbleMetadata);
            }
            return null;
        }

        public static Notification.BubbleMetadata k(m mVar) {
            if (mVar == null) {
                return null;
            }
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 30) {
                return b.b(mVar);
            }
            if (i10 == 29) {
                return a.b(mVar);
            }
            return null;
        }

        public boolean b() {
            return (this.f42538f & 1) != 0;
        }

        public PendingIntent c() {
            return this.f42534b;
        }

        @androidx.annotation.r(unit = 0)
        public int d() {
            return this.f42536d;
        }

        @androidx.annotation.q
        public int e() {
            return this.f42537e;
        }

        @SuppressLint({"InvalidNullConversion"})
        public IconCompat f() {
            return this.f42535c;
        }

        @SuppressLint({"InvalidNullConversion"})
        public PendingIntent g() {
            return this.f42533a;
        }

        public String h() {
            return this.f42539g;
        }

        public boolean i() {
            return (this.f42538f & 2) != 0;
        }

        @c1({c1.a.LIBRARY_GROUP_PREFIX})
        public void j(int i10) {
            this.f42538f = i10;
        }

        private m(PendingIntent pendingIntent, PendingIntent pendingIntent2, IconCompat iconCompat, int i10, @androidx.annotation.q int i11, int i12, String str) {
            this.f42533a = pendingIntent;
            this.f42535c = iconCompat;
            this.f42536d = i10;
            this.f42537e = i11;
            this.f42534b = pendingIntent2;
            this.f42538f = i12;
            this.f42539g = str;
        }
    }

    /* JADX INFO: compiled from: NotificationCompat.java */
    public static class o extends AbstractC0335y {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public static final int f42574p = 0;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final int f42575q = 1;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public static final int f42576r = 2;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public static final int f42577s = 3;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f42579e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private k0 f42580f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private PendingIntent f42581g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private PendingIntent f42582h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private PendingIntent f42583i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private boolean f42584j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private Integer f42585k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private Integer f42586l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private IconCompat f42587m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private CharSequence f42588n;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private static final String f42578t = "key_action_priority";

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private static final String f42573o = "androidx.core.app.NotificationCompat$CallStyle";

        /* JADX INFO: compiled from: NotificationCompat.java */
        @x0(20)
        static class a {
            private a() {
            }

            static Notification.Action.Builder a(Notification.Action.Builder builder, Bundle bundle) {
                return builder.addExtras(bundle);
            }

            static Notification.Action.Builder b(Notification.Action.Builder builder, RemoteInput remoteInput) {
                return builder.addRemoteInput(remoteInput);
            }

            static Notification.Action c(Notification.Action.Builder builder) {
                return builder.build();
            }

            static Notification.Action.Builder d(int i10, CharSequence charSequence, PendingIntent pendingIntent) {
                return new Notification.Action.Builder(i10, charSequence, pendingIntent);
            }
        }

        /* JADX INFO: compiled from: NotificationCompat.java */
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
        }

        /* JADX INFO: compiled from: NotificationCompat.java */
        @x0(23)
        static class c {
            private c() {
            }

            static Parcelable a(Icon icon) {
                return icon;
            }

            static Notification.Action.Builder b(Icon icon, CharSequence charSequence, PendingIntent pendingIntent) {
                return new Notification.Action.Builder(icon, charSequence, pendingIntent);
            }

            static void c(Notification.Builder builder, Icon icon) {
                builder.setLargeIcon(icon);
            }
        }

        /* JADX INFO: compiled from: NotificationCompat.java */
        @x0(24)
        static class d {
            private d() {
            }

            static Notification.Action.Builder a(Notification.Action.Builder builder, boolean z10) {
                return builder.setAllowGeneratedReplies(z10);
            }
        }

        /* JADX INFO: compiled from: NotificationCompat.java */
        @x0(28)
        static class e {
            private e() {
            }

            static Notification.Builder a(Notification.Builder builder, Person person) {
                return builder.addPerson(person);
            }

            static Parcelable b(Person person) {
                return person;
            }
        }

        /* JADX INFO: compiled from: NotificationCompat.java */
        @x0(31)
        static class f {
            private f() {
            }

            static Notification.CallStyle a(Person person, PendingIntent pendingIntent, PendingIntent pendingIntent2) {
                return Notification.CallStyle.forIncomingCall(person, pendingIntent, pendingIntent2);
            }

            static Notification.CallStyle b(Person person, PendingIntent pendingIntent) {
                return Notification.CallStyle.forOngoingCall(person, pendingIntent);
            }

            static Notification.CallStyle c(Person person, PendingIntent pendingIntent, PendingIntent pendingIntent2) {
                return Notification.CallStyle.forScreeningCall(person, pendingIntent, pendingIntent2);
            }

            static Notification.CallStyle d(Notification.CallStyle callStyle, @androidx.annotation.l int i10) {
                return callStyle.setAnswerButtonColorHint(i10);
            }

            static Notification.Action.Builder e(Notification.Action.Builder builder, boolean z10) {
                return builder.setAuthenticationRequired(z10);
            }

            static Notification.CallStyle f(Notification.CallStyle callStyle, @androidx.annotation.l int i10) {
                return callStyle.setDeclineButtonColorHint(i10);
            }

            static Notification.CallStyle g(Notification.CallStyle callStyle, boolean z10) {
                return callStyle.setIsVideo(z10);
            }

            static Notification.CallStyle h(Notification.CallStyle callStyle, Icon icon) {
                return callStyle.setVerificationIcon(icon);
            }

            static Notification.CallStyle i(Notification.CallStyle callStyle, CharSequence charSequence) {
                return callStyle.setVerificationText(charSequence);
            }
        }

        /* JADX INFO: compiled from: NotificationCompat.java */
        @c1({c1.a.LIBRARY_GROUP_PREFIX})
        @Retention(RetentionPolicy.SOURCE)
        public @interface g {
        }

        public o() {
        }

        public static o A(k0 k0Var, PendingIntent pendingIntent, PendingIntent pendingIntent2) {
            Objects.requireNonNull(pendingIntent, "declineIntent is required");
            Objects.requireNonNull(pendingIntent2, "answerIntent is required");
            return new o(1, k0Var, null, pendingIntent, pendingIntent2);
        }

        public static o B(k0 k0Var, PendingIntent pendingIntent) {
            Objects.requireNonNull(pendingIntent, "hangUpIntent is required");
            return new o(2, k0Var, pendingIntent, null, null);
        }

        public static o C(k0 k0Var, PendingIntent pendingIntent, PendingIntent pendingIntent2) {
            Objects.requireNonNull(pendingIntent, "hangUpIntent is required");
            Objects.requireNonNull(pendingIntent2, "answerIntent is required");
            return new o(3, k0Var, pendingIntent, null, pendingIntent2);
        }

        private String E() {
            int i10 = this.f42579e;
            if (i10 == 1) {
                return this.f42642a.f42547a.getResources().getString(a.h.f104319e);
            }
            if (i10 == 2) {
                return this.f42642a.f42547a.getResources().getString(a.h.f104320f);
            }
            if (i10 != 3) {
                return null;
            }
            return this.f42642a.f42547a.getResources().getString(a.h.f104321g);
        }

        private boolean F(b bVar) {
            return bVar != null && bVar.d().getBoolean("key_action_priority");
        }

        @x0(20)
        private b G(int i10, int i11, Integer num, int i12, PendingIntent pendingIntent) {
            if (num == null) {
                num = Integer.valueOf(androidx.core.content.e.getColor(this.f42642a.f42547a, i12));
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) this.f42642a.f42547a.getResources().getString(i11));
            spannableStringBuilder.setSpan(new ForegroundColorSpan(num.intValue()), 0, spannableStringBuilder.length(), 18);
            b bVarC = new b.a(IconCompat.v(this.f42642a.f42547a, i10), spannableStringBuilder, pendingIntent).c();
            bVarC.f42488a.putBoolean("key_action_priority", true);
            return bVarC;
        }

        @x0(20)
        private b H() {
            int i10 = a.d.f104238c;
            int i11 = a.d.f104236a;
            PendingIntent pendingIntent = this.f42581g;
            if (pendingIntent == null) {
                return null;
            }
            boolean z10 = this.f42584j;
            return G(z10 ? i10 : i11, z10 ? a.h.f104316b : a.h.f104315a, this.f42585k, a.b.f104210c, pendingIntent);
        }

        @x0(20)
        private b I() {
            int i10 = a.d.f104240e;
            PendingIntent pendingIntent = this.f42582h;
            return pendingIntent == null ? G(i10, a.h.f104318d, this.f42586l, a.b.f104211d, this.f42583i) : G(i10, a.h.f104317c, this.f42586l, a.b.f104211d, pendingIntent);
        }

        @c1({c1.a.LIBRARY_GROUP_PREFIX})
        @x0(20)
        public ArrayList<b> D() {
            b bVarI = I();
            b bVarH = H();
            ArrayList<b> arrayList = new ArrayList<>(3);
            arrayList.add(bVarI);
            ArrayList<b> arrayList2 = this.f42642a.f42548b;
            int i10 = 2;
            if (arrayList2 != null) {
                int size = arrayList2.size();
                int i11 = 0;
                while (i11 < size) {
                    b bVar = arrayList2.get(i11);
                    i11++;
                    b bVar2 = bVar;
                    if (bVar2.l()) {
                        arrayList.add(bVar2);
                    } else if (!F(bVar2) && i10 > 1) {
                        arrayList.add(bVar2);
                        i10--;
                    }
                    if (bVarH != null && i10 == 1) {
                        arrayList.add(bVarH);
                        i10--;
                    }
                }
            }
            if (bVarH != null && i10 >= 1) {
                arrayList.add(bVarH);
            }
            return arrayList;
        }

        public o J(@androidx.annotation.l int i10) {
            this.f42585k = Integer.valueOf(i10);
            return this;
        }

        public o K(@androidx.annotation.l int i10) {
            this.f42586l = Integer.valueOf(i10);
            return this;
        }

        public o L(boolean z10) {
            this.f42584j = z10;
            return this;
        }

        public o M(Bitmap bitmap) {
            this.f42587m = IconCompat.r(bitmap);
            return this;
        }

        @x0(23)
        public o N(Icon icon) {
            this.f42587m = icon == null ? null : IconCompat.l(icon);
            return this;
        }

        public o O(CharSequence charSequence) {
            this.f42588n = charSequence;
            return this;
        }

        @Override // androidx.core.app.y.AbstractC0335y
        @c1({c1.a.LIBRARY_GROUP_PREFIX})
        public void a(Bundle bundle) {
            super.a(bundle);
            bundle.putInt("android.callType", this.f42579e);
            bundle.putBoolean("android.callIsVideo", this.f42584j);
            k0 k0Var = this.f42580f;
            if (k0Var != null) {
                if (Build.VERSION.SDK_INT >= 28) {
                    bundle.putParcelable("android.callPerson", e.b(k0Var.k()));
                } else {
                    bundle.putParcelable("android.callPersonCompat", k0Var.m());
                }
            }
            IconCompat iconCompat = this.f42587m;
            if (iconCompat != null) {
                bundle.putParcelable("android.verificationIcon", c.a(iconCompat.K(this.f42642a.f42547a)));
            }
            bundle.putCharSequence("android.verificationText", this.f42588n);
            bundle.putParcelable("android.answerIntent", this.f42581g);
            bundle.putParcelable("android.declineIntent", this.f42582h);
            bundle.putParcelable("android.hangUpIntent", this.f42583i);
            Integer num = this.f42585k;
            if (num != null) {
                bundle.putInt("android.answerColor", num.intValue());
            }
            Integer num2 = this.f42586l;
            if (num2 != null) {
                bundle.putInt("android.declineColor", num2.intValue());
            }
        }

        @Override // androidx.core.app.y.AbstractC0335y
        @c1({c1.a.LIBRARY_GROUP_PREFIX})
        public void b(androidx.core.app.u uVar) {
            int i10 = Build.VERSION.SDK_INT;
            CharSequence charSequenceE = null;
            callStyleA = null;
            Notification.CallStyle callStyleA = null;
            charSequenceE = null;
            if (i10 < 31) {
                Notification.Builder builderA = uVar.a();
                k0 k0Var = this.f42580f;
                builderA.setContentTitle(k0Var != null ? k0Var.f() : null);
                Bundle bundle = this.f42642a.E;
                if (bundle != null && bundle.containsKey("android.text")) {
                    charSequenceE = this.f42642a.E.getCharSequence("android.text");
                }
                if (charSequenceE == null) {
                    charSequenceE = E();
                }
                builderA.setContentText(charSequenceE);
                k0 k0Var2 = this.f42580f;
                if (k0Var2 != null) {
                    if (k0Var2.d() != null) {
                        c.c(builderA, this.f42580f.d().K(this.f42642a.f42547a));
                    }
                    if (i10 >= 28) {
                        e.a(builderA, this.f42580f.k());
                    } else {
                        b.a(builderA, this.f42580f.g());
                    }
                }
                b.b(builderA, "call");
                return;
            }
            int i11 = this.f42579e;
            if (i11 == 1) {
                callStyleA = f.a(this.f42580f.k(), this.f42582h, this.f42581g);
            } else if (i11 == 2) {
                callStyleA = f.b(this.f42580f.k(), this.f42583i);
            } else if (i11 == 3) {
                callStyleA = f.c(this.f42580f.k(), this.f42583i, this.f42581g);
            } else if (Log.isLoggable("NotifCompat", 3)) {
                String.valueOf(this.f42579e);
            }
            if (callStyleA != null) {
                callStyleA.setBuilder(uVar.a());
                Integer num = this.f42585k;
                if (num != null) {
                    f.d(callStyleA, num.intValue());
                }
                Integer num2 = this.f42586l;
                if (num2 != null) {
                    f.f(callStyleA, num2.intValue());
                }
                f.i(callStyleA, this.f42588n);
                IconCompat iconCompat = this.f42587m;
                if (iconCompat != null) {
                    f.h(callStyleA, iconCompat.K(this.f42642a.f42547a));
                }
                f.g(callStyleA, this.f42584j);
            }
        }

        @Override // androidx.core.app.y.AbstractC0335y
        @c1({c1.a.LIBRARY_GROUP_PREFIX})
        protected String t() {
            return "androidx.core.app.NotificationCompat$CallStyle";
        }

        @Override // androidx.core.app.y.AbstractC0335y
        @c1({c1.a.LIBRARY_GROUP_PREFIX})
        protected void y(Bundle bundle) {
            super.y(bundle);
            this.f42579e = bundle.getInt("android.callType");
            this.f42584j = bundle.getBoolean("android.callIsVideo");
            if (Build.VERSION.SDK_INT >= 28 && bundle.containsKey("android.callPerson")) {
                this.f42580f = k0.b.a(androidx.core.app.x.a(bundle.getParcelable("android.callPerson")));
            } else if (bundle.containsKey("android.callPersonCompat")) {
                this.f42580f = k0.b(bundle.getBundle("android.callPersonCompat"));
            }
            if (bundle.containsKey("android.verificationIcon")) {
                this.f42587m = IconCompat.l((Icon) bundle.getParcelable("android.verificationIcon"));
            } else if (bundle.containsKey("android.verificationIconCompat")) {
                this.f42587m = IconCompat.e(bundle.getBundle("android.verificationIconCompat"));
            }
            this.f42588n = bundle.getCharSequence("android.verificationText");
            this.f42581g = (PendingIntent) bundle.getParcelable("android.answerIntent");
            this.f42582h = (PendingIntent) bundle.getParcelable("android.declineIntent");
            this.f42583i = (PendingIntent) bundle.getParcelable("android.hangUpIntent");
            this.f42585k = bundle.containsKey("android.answerColor") ? Integer.valueOf(bundle.getInt("android.answerColor")) : null;
            this.f42586l = bundle.containsKey("android.declineColor") ? Integer.valueOf(bundle.getInt("android.declineColor")) : null;
        }

        public o(n nVar) {
            z(nVar);
        }

        private o(int i10, k0 k0Var, PendingIntent pendingIntent, PendingIntent pendingIntent2, PendingIntent pendingIntent3) {
            if (k0Var != null && !TextUtils.isEmpty(k0Var.f())) {
                this.f42579e = i10;
                this.f42580f = k0Var;
                this.f42581g = pendingIntent3;
                this.f42582h = pendingIntent2;
                this.f42583i = pendingIntent;
                return;
            }
            throw new IllegalArgumentException("person must have a non-empty a name");
        }
    }

    /* JADX INFO: compiled from: NotificationCompat.java */
    public static class q extends AbstractC0335y {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final String f42617e = "androidx.core.app.NotificationCompat$DecoratedCustomViewStyle";

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final int f42618f = 3;

        /* JADX INFO: compiled from: NotificationCompat.java */
        @x0(24)
        static class a {
            private a() {
            }

            static Notification.Style a() {
                return new Notification.DecoratedCustomViewStyle();
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x003b  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private RemoteViews A(RemoteViews remoteViews, boolean z10) {
            int i10 = 0;
            RemoteViews remoteViewsC = c(true, a.g.f104311f, false);
            remoteViewsC.removeAllViews(a.e.L);
            List<b> listC = C(this.f42642a.f42548b);
            if (!z10 || listC == null) {
                i10 = 8;
            } else {
                ArrayList arrayList = (ArrayList) listC;
                int iMin = Math.min(arrayList.size(), 3);
                if (iMin > 0) {
                    for (int i11 = 0; i11 < iMin; i11++) {
                        remoteViewsC.addView(a.e.L, B((b) arrayList.get(i11)));
                    }
                }
            }
            remoteViewsC.setViewVisibility(a.e.L, i10);
            remoteViewsC.setViewVisibility(a.e.I, i10);
            e(remoteViewsC, remoteViews);
            return remoteViewsC;
        }

        private RemoteViews B(b bVar) {
            boolean z10 = bVar.f42498k == null;
            RemoteViews remoteViews = new RemoteViews(this.f42642a.f42547a.getPackageName(), z10 ? a.g.f104310e : a.g.f104309d);
            IconCompat iconCompatF = bVar.f();
            if (iconCompatF != null) {
                remoteViews.setImageViewBitmap(a.e.J, o(iconCompatF, a.b.f104212e));
            }
            remoteViews.setTextViewText(a.e.K, bVar.f42497j);
            if (!z10) {
                remoteViews.setOnClickPendingIntent(a.e.H, bVar.f42498k);
            }
            remoteViews.setContentDescription(a.e.H, bVar.f42497j);
            return remoteViews;
        }

        private static List<b> C(List<b> list) {
            if (list == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            for (b bVar : list) {
                if (!bVar.l()) {
                    arrayList.add(bVar);
                }
            }
            return arrayList;
        }

        @x0(24)
        public static List<CharSequence> D(Context context, Notification notification) {
            if (!Notification.DecoratedCustomViewStyle.class.getName().equals(notification.extras.getString("android.template"))) {
                return Collections.EMPTY_LIST;
            }
            RemoteViews remoteViews = notification.contentView;
            if (remoteViews == null && notification.bigContentView == null && notification.headsUpContentView == null) {
                return Collections.EMPTY_LIST;
            }
            RemoteViews remoteViews2 = notification.bigContentView;
            if (remoteViews2 != null) {
                remoteViews = remoteViews2;
            } else if (remoteViews == null) {
                remoteViews = notification.headsUpContentView;
            }
            String str = remoteViews.getPackage();
            try {
                Context contextCreatePackageContext = context.createPackageContext(str, 0);
                contextCreatePackageContext.setTheme(context.getPackageManager().getApplicationInfo(str, 0).theme);
                View viewApply = remoteViews.apply(contextCreatePackageContext, null);
                ArrayList arrayList = new ArrayList();
                E(viewApply, arrayList);
                return arrayList;
            } catch (PackageManager.NameNotFoundException e10) {
                throw new RuntimeException(e10);
            }
        }

        private static void E(View view, ArrayList<CharSequence> arrayList) {
            CharSequence text;
            if (!(view instanceof ViewGroup)) {
                return;
            }
            int i10 = 0;
            while (true) {
                ViewGroup viewGroup = (ViewGroup) view;
                if (i10 >= viewGroup.getChildCount()) {
                    return;
                }
                View childAt = viewGroup.getChildAt(i10);
                if ((childAt instanceof TextView) && (text = ((TextView) childAt).getText()) != null && text.length() > 0) {
                    arrayList.add(text);
                }
                if (childAt instanceof ViewGroup) {
                    E(childAt, arrayList);
                }
                i10++;
            }
        }

        @Override // androidx.core.app.y.AbstractC0335y
        @c1({c1.a.LIBRARY_GROUP_PREFIX})
        public void b(androidx.core.app.u uVar) {
            uVar.a().setStyle(a.a());
        }

        @Override // androidx.core.app.y.AbstractC0335y
        @c1({c1.a.LIBRARY_GROUP_PREFIX})
        public boolean r() {
            return true;
        }

        @Override // androidx.core.app.y.AbstractC0335y
        @c1({c1.a.LIBRARY_GROUP_PREFIX})
        protected String t() {
            return "androidx.core.app.NotificationCompat$DecoratedCustomViewStyle";
        }

        @Override // androidx.core.app.y.AbstractC0335y
        @c1({c1.a.LIBRARY_GROUP_PREFIX})
        public RemoteViews v(androidx.core.app.u uVar) {
            return null;
        }

        @Override // androidx.core.app.y.AbstractC0335y
        @c1({c1.a.LIBRARY_GROUP_PREFIX})
        public RemoteViews w(androidx.core.app.u uVar) {
            return null;
        }

        @Override // androidx.core.app.y.AbstractC0335y
        @c1({c1.a.LIBRARY_GROUP_PREFIX})
        public RemoteViews x(androidx.core.app.u uVar) {
            return null;
        }
    }

    /* JADX INFO: compiled from: NotificationCompat.java */
    public interface r {
        n a(n nVar);
    }

    /* JADX INFO: compiled from: NotificationCompat.java */
    @c1({c1.a.LIBRARY_GROUP_PREFIX})
    @Retention(RetentionPolicy.SOURCE)
    public @interface s {
    }

    /* JADX INFO: compiled from: NotificationCompat.java */
    @c1({c1.a.LIBRARY_GROUP_PREFIX})
    @Retention(RetentionPolicy.SOURCE)
    public @interface v {
    }

    /* JADX INFO: compiled from: NotificationCompat.java */
    @c1({c1.a.LIBRARY_GROUP_PREFIX})
    @Retention(RetentionPolicy.SOURCE)
    public @interface w {
    }

    /* JADX INFO: compiled from: NotificationCompat.java */
    @c1({c1.a.LIBRARY_GROUP_PREFIX})
    @Retention(RetentionPolicy.SOURCE)
    public @interface x {
    }

    /* JADX INFO: renamed from: androidx.core.app.y$y, reason: collision with other inner class name */
    /* JADX INFO: compiled from: NotificationCompat.java */
    public static abstract class AbstractC0335y {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @c1({c1.a.LIBRARY_GROUP_PREFIX})
        protected n f42642a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        CharSequence f42643b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        CharSequence f42644c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f42645d = false;

        /* JADX INFO: renamed from: androidx.core.app.y$y$a */
        /* JADX INFO: compiled from: NotificationCompat.java */
        @x0(24)
        static class a {
            private a() {
            }

            static void a(RemoteViews remoteViews, int i10, boolean z10) {
                remoteViews.setChronometerCountDown(i10, z10);
            }
        }

        private int f() {
            Resources resources = this.f42642a.f42547a.getResources();
            int dimensionPixelSize = resources.getDimensionPixelSize(a.c.f104234u);
            int dimensionPixelSize2 = resources.getDimensionPixelSize(a.c.f104235v);
            float fH = (h(resources.getConfiguration().fontScale, 1.0f, 1.3f) - 1.0f) / 0.29999995f;
            return Math.round((fH * dimensionPixelSize2) + ((1.0f - fH) * dimensionPixelSize));
        }

        private static float h(float f10, float f11, float f12) {
            return f10 < f11 ? f11 : f10 > f12 ? f12 : f10;
        }

        static AbstractC0335y i(String str) {
            if (str == null) {
                return null;
            }
            switch (str) {
                case "androidx.core.app.NotificationCompat$DecoratedCustomViewStyle":
                    return new q();
                case "androidx.core.app.NotificationCompat$BigPictureStyle":
                    return new k();
                case "androidx.core.app.NotificationCompat$CallStyle":
                    return new o();
                case "androidx.core.app.NotificationCompat$InboxStyle":
                    return new t();
                case "androidx.core.app.NotificationCompat$BigTextStyle":
                    return new l();
                case "androidx.core.app.NotificationCompat$MessagingStyle":
                    return new u();
                default:
                    return null;
            }
        }

        private static AbstractC0335y j(String str) {
            if (str == null) {
                return null;
            }
            if (str.equals(Notification.BigPictureStyle.class.getName())) {
                return new k();
            }
            if (str.equals(Notification.BigTextStyle.class.getName())) {
                return new l();
            }
            if (str.equals(Notification.InboxStyle.class.getName())) {
                return new t();
            }
            if (str.equals(Notification.MessagingStyle.class.getName())) {
                return new u();
            }
            if (str.equals(Notification.DecoratedCustomViewStyle.class.getName())) {
                return new q();
            }
            return null;
        }

        static AbstractC0335y k(Bundle bundle) {
            AbstractC0335y abstractC0335yI = i(bundle.getString("androidx.core.app.extra.COMPAT_TEMPLATE"));
            return abstractC0335yI != null ? abstractC0335yI : (bundle.containsKey("android.selfDisplayName") || bundle.containsKey("android.messagingStyleUser")) ? new u() : (bundle.containsKey("android.picture") || bundle.containsKey("android.pictureIcon")) ? new k() : bundle.containsKey("android.bigText") ? new l() : bundle.containsKey("android.textLines") ? new t() : bundle.containsKey("android.callType") ? new o() : j(bundle.getString("android.template"));
        }

        static AbstractC0335y l(Bundle bundle) {
            AbstractC0335y abstractC0335yK = k(bundle);
            if (abstractC0335yK == null) {
                return null;
            }
            try {
                abstractC0335yK.y(bundle);
                return abstractC0335yK;
            } catch (ClassCastException unused) {
                return null;
            }
        }

        private Bitmap n(int i10, int i11, int i12) {
            return p(IconCompat.v(this.f42642a.f42547a, i10), i11, i12);
        }

        private Bitmap p(IconCompat iconCompat, int i10, int i11) {
            Drawable drawableE = iconCompat.E(this.f42642a.f42547a);
            int intrinsicWidth = i11 == 0 ? drawableE.getIntrinsicWidth() : i11;
            if (i11 == 0) {
                i11 = drawableE.getIntrinsicHeight();
            }
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(intrinsicWidth, i11, Bitmap.Config.ARGB_8888);
            drawableE.setBounds(0, 0, intrinsicWidth, i11);
            if (i10 != 0) {
                drawableE.mutate().setColorFilter(new PorterDuffColorFilter(i10, PorterDuff.Mode.SRC_IN));
            }
            drawableE.draw(new Canvas(bitmapCreateBitmap));
            return bitmapCreateBitmap;
        }

        private Bitmap q(int i10, int i11, int i12, int i13) {
            int i14 = a.d.f104249n;
            if (i13 == 0) {
                i13 = 0;
            }
            Bitmap bitmapN = n(i14, i13, i11);
            Canvas canvas = new Canvas(bitmapN);
            Drawable drawableMutate = this.f42642a.f42547a.getResources().getDrawable(i10).mutate();
            drawableMutate.setFilterBitmap(true);
            int i15 = (i11 - i12) / 2;
            int i16 = i12 + i15;
            drawableMutate.setBounds(i15, i15, i16, i16);
            drawableMutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_ATOP));
            drawableMutate.draw(canvas);
            return bitmapN;
        }

        @c1({c1.a.LIBRARY_GROUP_PREFIX})
        public static AbstractC0335y s(Notification notification) {
            Bundle bundle = notification.extras;
            if (bundle == null) {
                return null;
            }
            return l(bundle);
        }

        private void u(RemoteViews remoteViews) {
            remoteViews.setViewVisibility(a.e.f104302x0, 8);
            remoteViews.setViewVisibility(a.e.f104298v0, 8);
            remoteViews.setViewVisibility(a.e.f104296u0, 8);
        }

        @c1({c1.a.LIBRARY_GROUP_PREFIX})
        public void a(Bundle bundle) {
            if (this.f42645d) {
                bundle.putCharSequence("android.summaryText", this.f42644c);
            }
            CharSequence charSequence = this.f42643b;
            if (charSequence != null) {
                bundle.putCharSequence("android.title.big", charSequence);
            }
            String strT = t();
            if (strT != null) {
                bundle.putString("androidx.core.app.extra.COMPAT_TEMPLATE", strT);
            }
        }

        @c1({c1.a.LIBRARY_GROUP_PREFIX})
        public void b(androidx.core.app.u uVar) {
        }

        /* JADX WARN: Removed duplicated region for block: B:34:0x0108  */
        /* JADX WARN: Removed duplicated region for block: B:43:0x0146  */
        /* JADX WARN: Removed duplicated region for block: B:49:0x018e  */
        /* JADX WARN: Removed duplicated region for block: B:52:0x0193  */
        /* JADX WARN: Removed duplicated region for block: B:53:0x0195  */
        /* JADX WARN: Removed duplicated region for block: B:57:0x019e  */
        @c1({c1.a.LIBRARY_GROUP_PREFIX})
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public RemoteViews c(boolean z10, int i10, boolean z11) {
            boolean z12;
            boolean z13;
            CharSequence charSequence;
            Resources resources = this.f42642a.f42547a.getResources();
            RemoteViews remoteViews = new RemoteViews(this.f42642a.f42547a.getPackageName(), i10);
            this.f42642a.getClass();
            n nVar = this.f42642a;
            if (nVar.f42556j != null) {
                remoteViews.setViewVisibility(a.e.T, 0);
                remoteViews.setImageViewBitmap(a.e.T, o(this.f42642a.f42556j, 0));
                if (z10 && this.f42642a.U.icon != 0) {
                    int dimensionPixelSize = resources.getDimensionPixelSize(a.c.f104229p);
                    int dimensionPixelSize2 = dimensionPixelSize - (resources.getDimensionPixelSize(a.c.f104231r) * 2);
                    n nVar2 = this.f42642a;
                    remoteViews.setImageViewBitmap(a.e.f104262d0, q(nVar2.U.icon, dimensionPixelSize, dimensionPixelSize2, nVar2.r()));
                    remoteViews.setViewVisibility(a.e.f104262d0, 0);
                }
            } else if (z10 && nVar.U.icon != 0) {
                remoteViews.setViewVisibility(a.e.T, 0);
                int dimensionPixelSize3 = resources.getDimensionPixelSize(a.c.f104226m) - resources.getDimensionPixelSize(a.c.f104223j);
                int dimensionPixelSize4 = resources.getDimensionPixelSize(a.c.f104232s);
                n nVar3 = this.f42642a;
                remoteViews.setImageViewBitmap(a.e.T, q(nVar3.U.icon, dimensionPixelSize3, dimensionPixelSize4, nVar3.r()));
            }
            CharSequence charSequence2 = this.f42642a.f42551e;
            if (charSequence2 != null) {
                remoteViews.setTextViewText(a.e.f104302x0, charSequence2);
            }
            CharSequence charSequence3 = this.f42642a.f42552f;
            boolean z14 = true;
            if (charSequence3 != null) {
                remoteViews.setTextViewText(a.e.f104296u0, charSequence3);
                z12 = true;
            } else {
                z12 = false;
            }
            n nVar4 = this.f42642a;
            CharSequence charSequence4 = nVar4.f42557k;
            if (charSequence4 != null) {
                remoteViews.setTextViewText(a.e.V, charSequence4);
                remoteViews.setViewVisibility(a.e.V, 0);
            } else {
                if (nVar4.f42558l <= 0) {
                    remoteViews.setViewVisibility(a.e.V, 8);
                    z13 = false;
                    charSequence = this.f42642a.f42564r;
                    if (charSequence != null) {
                        remoteViews.setTextViewText(a.e.f104296u0, charSequence);
                        CharSequence charSequence5 = this.f42642a.f42552f;
                        if (charSequence5 != null) {
                            remoteViews.setTextViewText(a.e.f104298v0, charSequence5);
                            remoteViews.setViewVisibility(a.e.f104298v0, 0);
                            if (z11) {
                                remoteViews.setTextViewTextSize(a.e.f104296u0, 0, resources.getDimensionPixelSize(a.c.f104233t));
                            }
                            remoteViews.setViewPadding(a.e.X, 0, 0, 0, 0);
                        } else {
                            remoteViews.setViewVisibility(a.e.f104298v0, 8);
                        }
                    }
                    if (this.f42642a.z() != 0) {
                        z14 = z13;
                    } else if (this.f42642a.f42561o) {
                        remoteViews.setViewVisibility(a.e.O, 0);
                        remoteViews.setLong(a.e.O, "setBase", (SystemClock.elapsedRealtime() - System.currentTimeMillis()) + this.f42642a.z());
                        remoteViews.setBoolean(a.e.O, "setStarted", true);
                        boolean z15 = this.f42642a.f42562p;
                        if (z15) {
                            a.a(remoteViews, a.e.O, z15);
                        }
                    } else {
                        remoteViews.setViewVisibility(a.e.f104300w0, 0);
                        remoteViews.setLong(a.e.f104300w0, "setTime", this.f42642a.z());
                    }
                    remoteViews.setViewVisibility(a.e.f104264e0, !z14 ? 0 : 8);
                    remoteViews.setViewVisibility(a.e.Y, z12 ? 0 : 8);
                    return remoteViews;
                }
                if (this.f42642a.f42558l > resources.getInteger(a.f.f104305a)) {
                    remoteViews.setTextViewText(a.e.V, resources.getString(a.h.f104322h));
                } else {
                    remoteViews.setTextViewText(a.e.V, NumberFormat.getIntegerInstance().format(this.f42642a.f42558l));
                }
                remoteViews.setViewVisibility(a.e.V, 0);
            }
            z12 = true;
            z13 = true;
            charSequence = this.f42642a.f42564r;
            if (charSequence != null) {
            }
            if (this.f42642a.z() != 0) {
            }
            remoteViews.setViewVisibility(a.e.f104264e0, !z14 ? 0 : 8);
            remoteViews.setViewVisibility(a.e.Y, z12 ? 0 : 8);
            return remoteViews;
        }

        public Notification d() {
            n nVar = this.f42642a;
            if (nVar != null) {
                return nVar.h();
            }
            return null;
        }

        @c1({c1.a.LIBRARY_GROUP_PREFIX})
        public void e(RemoteViews remoteViews, RemoteViews remoteViews2) {
            u(remoteViews);
            remoteViews.removeAllViews(a.e.f104258b0);
            remoteViews.addView(a.e.f104258b0, remoteViews2.clone());
            remoteViews.setViewVisibility(a.e.f104258b0, 0);
            remoteViews.setViewPadding(a.e.f104260c0, 0, f(), 0, 0);
        }

        @c1({c1.a.LIBRARY_GROUP_PREFIX})
        protected void g(Bundle bundle) {
            bundle.remove("android.summaryText");
            bundle.remove("android.title.big");
            bundle.remove("androidx.core.app.extra.COMPAT_TEMPLATE");
        }

        @c1({c1.a.LIBRARY_GROUP_PREFIX})
        public Bitmap m(int i10, int i11) {
            return n(i10, i11, 0);
        }

        Bitmap o(IconCompat iconCompat, int i10) {
            return p(iconCompat, i10, 0);
        }

        @c1({c1.a.LIBRARY_GROUP_PREFIX})
        public boolean r() {
            return this instanceof o;
        }

        @c1({c1.a.LIBRARY_GROUP_PREFIX})
        protected String t() {
            return null;
        }

        @c1({c1.a.LIBRARY_GROUP_PREFIX})
        public RemoteViews v(androidx.core.app.u uVar) {
            return null;
        }

        @c1({c1.a.LIBRARY_GROUP_PREFIX})
        public RemoteViews w(androidx.core.app.u uVar) {
            return null;
        }

        @c1({c1.a.LIBRARY_GROUP_PREFIX})
        public RemoteViews x(androidx.core.app.u uVar) {
            return null;
        }

        @c1({c1.a.LIBRARY_GROUP_PREFIX})
        protected void y(Bundle bundle) {
            if (bundle.containsKey("android.summaryText")) {
                this.f42644c = bundle.getCharSequence("android.summaryText");
                this.f42645d = true;
            }
            this.f42643b = bundle.getCharSequence("android.title.big");
        }

        public void z(n nVar) {
            if (this.f42642a != nVar) {
                this.f42642a = nVar;
                if (nVar != null) {
                    nVar.z0(this);
                }
            }
        }
    }

    @Deprecated
    public y() {
    }

    public static String A(Notification notification) {
        return notification.getShortcutId();
    }

    public static boolean B(Notification notification) {
        return notification.extras.getBoolean("android.showWhen");
    }

    public static String C(Notification notification) {
        return notification.getSortKey();
    }

    public static CharSequence D(Notification notification) {
        return notification.extras.getCharSequence("android.subText");
    }

    public static long E(Notification notification) {
        return notification.getTimeoutAfter();
    }

    public static boolean F(Notification notification) {
        return notification.extras.getBoolean("android.showChronometer");
    }

    public static int G(Notification notification) {
        return notification.visibility;
    }

    public static boolean H(Notification notification) {
        return (notification.flags & 512) != 0;
    }

    public static Bitmap I(Context context, Bitmap bitmap) {
        if (bitmap == null || Build.VERSION.SDK_INT >= 27) {
            return bitmap;
        }
        Resources resources = context.getResources();
        int dimensionPixelSize = resources.getDimensionPixelSize(a.c.f104220g);
        int dimensionPixelSize2 = resources.getDimensionPixelSize(a.c.f104219f);
        if (bitmap.getWidth() <= dimensionPixelSize && bitmap.getHeight() <= dimensionPixelSize2) {
            return bitmap;
        }
        double dMin = Math.min(((double) dimensionPixelSize) / ((double) Math.max(1, bitmap.getWidth())), ((double) dimensionPixelSize2) / ((double) Math.max(1, bitmap.getHeight())));
        return Bitmap.createScaledBitmap(bitmap, (int) Math.ceil(((double) bitmap.getWidth()) * dMin), (int) Math.ceil(((double) bitmap.getHeight()) * dMin), true);
    }

    public static b a(Notification notification, int i10) {
        return b(notification.actions[i10]);
    }

    @x0(20)
    static b b(Notification.Action action) {
        m0[] m0VarArr;
        int i10;
        RemoteInput[] remoteInputs = action.getRemoteInputs();
        if (remoteInputs == null) {
            m0VarArr = null;
        } else {
            m0[] m0VarArr2 = new m0[remoteInputs.length];
            for (int i11 = 0; i11 < remoteInputs.length; i11++) {
                RemoteInput remoteInput = remoteInputs[i11];
                m0VarArr2[i11] = new m0(remoteInput.getResultKey(), remoteInput.getLabel(), remoteInput.getChoices(), remoteInput.getAllowFreeFormInput(), Build.VERSION.SDK_INT >= 29 ? h.c(remoteInput) : 0, remoteInput.getExtras(), null);
            }
            m0VarArr = m0VarArr2;
        }
        int i12 = Build.VERSION.SDK_INT;
        boolean z10 = action.getExtras().getBoolean("android.support.allowGeneratedReplies") || action.getAllowGeneratedReplies();
        boolean z11 = action.getExtras().getBoolean("android.support.action.showsUserInterface", true);
        int iA = i12 >= 28 ? g.a(action) : action.getExtras().getInt("android.support.action.semanticAction", 0);
        boolean zE = i12 >= 29 ? h.e(action) : false;
        boolean zA = i12 >= 31 ? i.a(action) : false;
        if (action.getIcon() != null || (i10 = action.icon) == 0) {
            return new b(action.getIcon() != null ? IconCompat.m(action.getIcon()) : null, action.title, action.actionIntent, action.getExtras(), m0VarArr, (m0[]) null, z10, iA, z11, zE, zA);
        }
        return new b(i10, action.title, action.actionIntent, action.getExtras(), m0VarArr, (m0[]) null, z10, iA, z11, zE, zA);
    }

    public static int c(Notification notification) {
        Notification.Action[] actionArr = notification.actions;
        if (actionArr != null) {
            return actionArr.length;
        }
        return 0;
    }

    public static boolean d(Notification notification) {
        if (Build.VERSION.SDK_INT >= 29) {
            return h.a(notification);
        }
        return false;
    }

    public static boolean e(Notification notification) {
        return (notification.flags & 16) != 0;
    }

    public static int f(Notification notification) {
        return notification.getBadgeIconType();
    }

    public static m g(Notification notification) {
        if (Build.VERSION.SDK_INT >= 29) {
            return m.a(h.b(notification));
        }
        return null;
    }

    public static String h(Notification notification) {
        return notification.category;
    }

    public static String i(Notification notification) {
        return notification.getChannelId();
    }

    public static int j(Notification notification) {
        return notification.color;
    }

    public static CharSequence k(Notification notification) {
        return notification.extras.getCharSequence("android.infoText");
    }

    public static CharSequence l(Notification notification) {
        return notification.extras.getCharSequence("android.text");
    }

    public static CharSequence m(Notification notification) {
        return notification.extras.getCharSequence("android.title");
    }

    @w0(expression = "notification.extras")
    @Deprecated
    public static Bundle n(Notification notification) {
        return notification.extras;
    }

    public static String o(Notification notification) {
        return notification.getGroup();
    }

    public static int p(Notification notification) {
        return notification.getGroupAlertBehavior();
    }

    @c1({c1.a.LIBRARY_GROUP_PREFIX})
    static boolean q(Notification notification) {
        return (notification.flags & 128) != 0;
    }

    @x0(21)
    public static List<b> r(Notification notification) {
        Bundle bundle;
        ArrayList arrayList = new ArrayList();
        Bundle bundle2 = notification.extras.getBundle("android.car.EXTENSIONS");
        if (bundle2 != null && (bundle = bundle2.getBundle("invisible_actions")) != null) {
            for (int i10 = 0; i10 < bundle.size(); i10++) {
                arrayList.add(c0.g(bundle.getBundle(Integer.toString(i10))));
            }
        }
        return arrayList;
    }

    public static boolean s(Notification notification) {
        return (notification.flags & 256) != 0;
    }

    public static androidx.core.content.b0 t(Notification notification) {
        LocusId locusIdD;
        if (Build.VERSION.SDK_INT < 29 || (locusIdD = h.d(notification)) == null) {
            return null;
        }
        return androidx.core.content.b0.d(locusIdD);
    }

    static Notification[] u(Bundle bundle, String str) {
        Parcelable[] parcelableArray = bundle.getParcelableArray(str);
        if ((parcelableArray instanceof Notification[]) || parcelableArray == null) {
            return (Notification[]) parcelableArray;
        }
        Notification[] notificationArr = new Notification[parcelableArray.length];
        for (int i10 = 0; i10 < parcelableArray.length; i10++) {
            notificationArr[i10] = (Notification) parcelableArray[i10];
        }
        bundle.putParcelableArray(str, notificationArr);
        return notificationArr;
    }

    public static boolean v(Notification notification) {
        return (notification.flags & 2) != 0;
    }

    public static boolean w(Notification notification) {
        return (notification.flags & 8) != 0;
    }

    public static List<k0> x(Notification notification) {
        ArrayList arrayList = new ArrayList();
        int i10 = 0;
        if (Build.VERSION.SDK_INT >= 28) {
            ArrayList parcelableArrayList = notification.extras.getParcelableArrayList("android.people.list");
            if (parcelableArrayList != null && !parcelableArrayList.isEmpty()) {
                int size = parcelableArrayList.size();
                while (i10 < size) {
                    Object obj = parcelableArrayList.get(i10);
                    i10++;
                    arrayList.add(k0.b.a(androidx.core.app.x.a(obj)));
                }
            }
        } else {
            String[] stringArray = notification.extras.getStringArray("android.people");
            if (stringArray != null && stringArray.length != 0) {
                int length = stringArray.length;
                while (i10 < length) {
                    String str = stringArray[i10];
                    k0.c cVar = new k0.c();
                    cVar.f42246c = str;
                    arrayList.add(new k0(cVar));
                    i10++;
                }
            }
        }
        return arrayList;
    }

    public static Notification y(Notification notification) {
        return notification.publicVersion;
    }

    public static CharSequence z(Notification notification) {
        return notification.getSettingsText();
    }

    /* JADX INFO: compiled from: NotificationCompat.java */
    public static final class p implements r {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @c1({c1.a.LIBRARY_GROUP_PREFIX})
        static final String f42589d = "android.car.EXTENSIONS";

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final String f42590e = "large_icon";

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final String f42591f = "car_conversation";

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final String f42592g = "app_color";

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        @c1({c1.a.LIBRARY_GROUP_PREFIX})
        static final String f42593h = "invisible_actions";

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final String f42594i = "author";

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final String f42595j = "text";

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static final String f42596k = "messages";

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private static final String f42597l = "remote_input";

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private static final String f42598m = "on_reply";

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private static final String f42599n = "on_read";

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private static final String f42600o = "participants";

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private static final String f42601p = "timestamp";

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Bitmap f42602a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private c f42603b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f42604c;

        /* JADX INFO: compiled from: NotificationCompat.java */
        @x0(20)
        static class a {
            private a() {
            }

            static RemoteInput.Builder a(RemoteInput.Builder builder, Bundle bundle) {
                return builder.addExtras(bundle);
            }

            static RemoteInput b(RemoteInput.Builder builder) {
                return builder.build();
            }

            static Parcelable c(RemoteInput remoteInput) {
                return remoteInput;
            }

            static RemoteInput.Builder d(String str) {
                return new RemoteInput.Builder(str);
            }

            static boolean e(RemoteInput remoteInput) {
                return remoteInput.getAllowFreeFormInput();
            }

            static CharSequence[] f(RemoteInput remoteInput) {
                return remoteInput.getChoices();
            }

            static Bundle g(RemoteInput remoteInput) {
                return remoteInput.getExtras();
            }

            static CharSequence h(RemoteInput remoteInput) {
                return remoteInput.getLabel();
            }

            static String i(RemoteInput remoteInput) {
                return remoteInput.getResultKey();
            }

            static RemoteInput.Builder j(RemoteInput.Builder builder, boolean z10) {
                return builder.setAllowFreeFormInput(z10);
            }

            static RemoteInput.Builder k(RemoteInput.Builder builder, CharSequence[] charSequenceArr) {
                return builder.setChoices(charSequenceArr);
            }

            static RemoteInput.Builder l(RemoteInput.Builder builder, CharSequence charSequence) {
                return builder.setLabel(charSequence);
            }
        }

        /* JADX INFO: compiled from: NotificationCompat.java */
        @x0(29)
        static class b {
            private b() {
            }

            static int a(RemoteInput remoteInput) {
                return remoteInput.getEditChoicesBeforeSending();
            }
        }

        /* JADX INFO: compiled from: NotificationCompat.java */
        @Deprecated
        public static class c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final String[] f42605a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final m0 f42606b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private final PendingIntent f42607c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private final PendingIntent f42608d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private final String[] f42609e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private final long f42610f;

            /* JADX INFO: compiled from: NotificationCompat.java */
            public static class a {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                private final List<String> f42611a = new ArrayList();

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                private final String f42612b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                private m0 f42613c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                private PendingIntent f42614d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                private PendingIntent f42615e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                private long f42616f;

                public a(String str) {
                    this.f42612b = str;
                }

                public a a(String str) {
                    if (str != null) {
                        this.f42611a.add(str);
                    }
                    return this;
                }

                public c b() {
                    List<String> list = this.f42611a;
                    return new c((String[]) list.toArray(new String[list.size()]), this.f42613c, this.f42615e, this.f42614d, new String[]{this.f42612b}, this.f42616f);
                }

                public a c(long j10) {
                    this.f42616f = j10;
                    return this;
                }

                public a d(PendingIntent pendingIntent) {
                    this.f42614d = pendingIntent;
                    return this;
                }

                public a e(PendingIntent pendingIntent, m0 m0Var) {
                    this.f42613c = m0Var;
                    this.f42615e = pendingIntent;
                    return this;
                }
            }

            c(String[] strArr, m0 m0Var, PendingIntent pendingIntent, PendingIntent pendingIntent2, String[] strArr2, long j10) {
                this.f42605a = strArr;
                this.f42606b = m0Var;
                this.f42608d = pendingIntent2;
                this.f42607c = pendingIntent;
                this.f42609e = strArr2;
                this.f42610f = j10;
            }

            public long a() {
                return this.f42610f;
            }

            public String[] b() {
                return this.f42605a;
            }

            public String c() {
                String[] strArr = this.f42609e;
                if (strArr.length > 0) {
                    return strArr[0];
                }
                return null;
            }

            public String[] d() {
                return this.f42609e;
            }

            public PendingIntent e() {
                return this.f42608d;
            }

            public m0 f() {
                return this.f42606b;
            }

            public PendingIntent g() {
                return this.f42607c;
            }
        }

        public p() {
            this.f42604c = 0;
        }

        @x0(21)
        private static Bundle b(c cVar) {
            Bundle bundle = new Bundle();
            String str = (cVar.d() == null || cVar.d().length <= 1) ? null : cVar.d()[0];
            int length = cVar.b().length;
            Parcelable[] parcelableArr = new Parcelable[length];
            for (int i10 = 0; i10 < length; i10++) {
                Bundle bundle2 = new Bundle();
                bundle2.putString("text", cVar.b()[i10]);
                bundle2.putString("author", str);
                parcelableArr[i10] = bundle2;
            }
            bundle.putParcelableArray("messages", parcelableArr);
            m0 m0VarF = cVar.f();
            if (m0VarF != null) {
                RemoteInput.Builder builderD = a.d(m0VarF.o());
                a.l(builderD, m0VarF.n());
                a.k(builderD, m0VarF.h());
                a.j(builderD, m0VarF.f());
                a.a(builderD, m0VarF.m());
                bundle.putParcelable("remote_input", a.c(a.b(builderD)));
            }
            bundle.putParcelable("on_reply", cVar.g());
            bundle.putParcelable("on_read", cVar.e());
            bundle.putStringArray("participants", cVar.d());
            bundle.putLong("timestamp", cVar.a());
            return bundle;
        }

        @x0(21)
        private static c f(Bundle bundle) {
            String[] strArr;
            if (bundle == null) {
                return null;
            }
            Parcelable[] parcelableArray = bundle.getParcelableArray("messages");
            if (parcelableArray != null) {
                int length = parcelableArray.length;
                String[] strArr2 = new String[length];
                for (int i10 = 0; i10 < length; i10++) {
                    Parcelable parcelable = parcelableArray[i10];
                    if (parcelable instanceof Bundle) {
                        String string = ((Bundle) parcelable).getString("text");
                        strArr2[i10] = string;
                        if (string != null) {
                        }
                    }
                    return null;
                }
                strArr = strArr2;
            } else {
                strArr = null;
            }
            PendingIntent pendingIntent = (PendingIntent) bundle.getParcelable("on_read");
            PendingIntent pendingIntent2 = (PendingIntent) bundle.getParcelable("on_reply");
            RemoteInput remoteInput = (RemoteInput) bundle.getParcelable("remote_input");
            String[] stringArray = bundle.getStringArray("participants");
            if (stringArray == null || stringArray.length != 1) {
                return null;
            }
            return new c(strArr, remoteInput != null ? new m0(a.i(remoteInput), a.h(remoteInput), a.f(remoteInput), a.e(remoteInput), Build.VERSION.SDK_INT >= 29 ? b.a(remoteInput) : 0, a.g(remoteInput), null) : null, pendingIntent2, pendingIntent, stringArray, bundle.getLong("timestamp"));
        }

        @Override // androidx.core.app.y.r
        public n a(n nVar) {
            Bundle bundle = new Bundle();
            Bitmap bitmap = this.f42602a;
            if (bitmap != null) {
                bundle.putParcelable("large_icon", bitmap);
            }
            int i10 = this.f42604c;
            if (i10 != 0) {
                bundle.putInt("app_color", i10);
            }
            c cVar = this.f42603b;
            if (cVar != null) {
                bundle.putBundle("car_conversation", b(cVar));
            }
            nVar.t().putBundle("android.car.EXTENSIONS", bundle);
            return nVar;
        }

        @androidx.annotation.l
        public int c() {
            return this.f42604c;
        }

        public Bitmap d() {
            return this.f42602a;
        }

        @Deprecated
        public c e() {
            return this.f42603b;
        }

        public p g(@androidx.annotation.l int i10) {
            this.f42604c = i10;
            return this;
        }

        public p h(Bitmap bitmap) {
            this.f42602a = bitmap;
            return this;
        }

        @Deprecated
        public p i(c cVar) {
            this.f42603b = cVar;
            return this;
        }

        public p(Notification notification) {
            this.f42604c = 0;
            Bundle bundle = notification.extras;
            Bundle bundle2 = bundle == null ? null : bundle.getBundle("android.car.EXTENSIONS");
            if (bundle2 != null) {
                this.f42602a = (Bitmap) bundle2.getParcelable("large_icon");
                this.f42604c = bundle2.getInt("app_color", 0);
                this.f42603b = f(bundle2.getBundle("car_conversation"));
            }
        }
    }

    /* JADX INFO: compiled from: NotificationCompat.java */
    public static class t extends AbstractC0335y {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final String f42619f = "androidx.core.app.NotificationCompat$InboxStyle";

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private ArrayList<CharSequence> f42620e = new ArrayList<>();

        public t() {
        }

        public t A(CharSequence charSequence) {
            if (charSequence != null) {
                this.f42620e.add(n.A(charSequence));
            }
            return this;
        }

        public t B(CharSequence charSequence) {
            this.f42643b = n.A(charSequence);
            return this;
        }

        public t C(CharSequence charSequence) {
            this.f42644c = n.A(charSequence);
            this.f42645d = true;
            return this;
        }

        @Override // androidx.core.app.y.AbstractC0335y
        @c1({c1.a.LIBRARY_GROUP_PREFIX})
        public void b(androidx.core.app.u uVar) {
            Notification.InboxStyle bigContentTitle = new Notification.InboxStyle(uVar.a()).setBigContentTitle(this.f42643b);
            if (this.f42645d) {
                bigContentTitle.setSummaryText(this.f42644c);
            }
            ArrayList<CharSequence> arrayList = this.f42620e;
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                CharSequence charSequence = arrayList.get(i10);
                i10++;
                bigContentTitle.addLine(charSequence);
            }
        }

        @Override // androidx.core.app.y.AbstractC0335y
        @c1({c1.a.LIBRARY_GROUP_PREFIX})
        protected void g(Bundle bundle) {
            super.g(bundle);
            bundle.remove("android.textLines");
        }

        @Override // androidx.core.app.y.AbstractC0335y
        @c1({c1.a.LIBRARY_GROUP_PREFIX})
        protected String t() {
            return "androidx.core.app.NotificationCompat$InboxStyle";
        }

        @Override // androidx.core.app.y.AbstractC0335y
        @c1({c1.a.LIBRARY_GROUP_PREFIX})
        protected void y(Bundle bundle) {
            super.y(bundle);
            this.f42620e.clear();
            if (bundle.containsKey("android.textLines")) {
                Collections.addAll(this.f42620e, bundle.getCharSequenceArray("android.textLines"));
            }
        }

        public t(n nVar) {
            z(nVar);
        }
    }

    /* JADX INFO: compiled from: NotificationCompat.java */
    public static final class z implements r {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final String f42646f = "TvExtender";

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @c1({c1.a.LIBRARY_GROUP_PREFIX})
        static final String f42647g = "android.tv.EXTENSIONS";

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        @c1({c1.a.LIBRARY_GROUP_PREFIX})
        private static final String f42648h = "flags";

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        static final String f42649i = "content_intent";

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        static final String f42650j = "delete_intent";

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        static final String f42651k = "channel_id";

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        static final String f42652l = "suppressShowOverApps";

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private static final int f42653m = 1;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f42654a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f42655b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private PendingIntent f42656c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private PendingIntent f42657d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f42658e;

        public z() {
            this.f42654a = 1;
        }

        @Override // androidx.core.app.y.r
        public n a(n nVar) {
            Bundle bundle = new Bundle();
            bundle.putInt("flags", this.f42654a);
            bundle.putString("channel_id", this.f42655b);
            bundle.putBoolean("suppressShowOverApps", this.f42658e);
            PendingIntent pendingIntent = this.f42656c;
            if (pendingIntent != null) {
                bundle.putParcelable("content_intent", pendingIntent);
            }
            PendingIntent pendingIntent2 = this.f42657d;
            if (pendingIntent2 != null) {
                bundle.putParcelable("delete_intent", pendingIntent2);
            }
            nVar.t().putBundle("android.tv.EXTENSIONS", bundle);
            return nVar;
        }

        public String b() {
            return this.f42655b;
        }

        public PendingIntent c() {
            return this.f42656c;
        }

        public PendingIntent d() {
            return this.f42657d;
        }

        public boolean e() {
            return (this.f42654a & 1) != 0;
        }

        public boolean f() {
            return this.f42658e;
        }

        public z g(String str) {
            this.f42655b = str;
            return this;
        }

        public z h(PendingIntent pendingIntent) {
            this.f42656c = pendingIntent;
            return this;
        }

        public z i(PendingIntent pendingIntent) {
            this.f42657d = pendingIntent;
            return this;
        }

        public z j(boolean z10) {
            this.f42658e = z10;
            return this;
        }

        public z(Notification notification) {
            Bundle bundle = notification.extras;
            Bundle bundle2 = bundle == null ? null : bundle.getBundle("android.tv.EXTENSIONS");
            if (bundle2 != null) {
                this.f42654a = bundle2.getInt("flags");
                this.f42655b = bundle2.getString("channel_id");
                this.f42658e = bundle2.getBoolean("suppressShowOverApps");
                this.f42656c = (PendingIntent) bundle2.getParcelable("content_intent");
                this.f42657d = (PendingIntent) bundle2.getParcelable("delete_intent");
            }
        }
    }

    /* JADX INFO: compiled from: NotificationCompat.java */
    public static class u extends AbstractC0335y {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final String f42621j = "androidx.core.app.NotificationCompat$MessagingStyle";

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public static final int f42622k = 25;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final List<d> f42623e = new ArrayList();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final List<d> f42624f = new ArrayList();

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private k0 f42625g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private CharSequence f42626h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private Boolean f42627i;

        /* JADX INFO: compiled from: NotificationCompat.java */
        @x0(24)
        static class a {
            private a() {
            }

            static Notification.MessagingStyle a(Notification.MessagingStyle messagingStyle, Notification.MessagingStyle.Message message) {
                return messagingStyle.addMessage(message);
            }

            static Notification.MessagingStyle b(CharSequence charSequence) {
                return new Notification.MessagingStyle(charSequence);
            }

            static Notification.MessagingStyle c(Notification.MessagingStyle messagingStyle, CharSequence charSequence) {
                return messagingStyle.setConversationTitle(charSequence);
            }
        }

        /* JADX INFO: compiled from: NotificationCompat.java */
        @x0(26)
        static class b {
            private b() {
            }

            static Notification.MessagingStyle a(Notification.MessagingStyle messagingStyle, Notification.MessagingStyle.Message message) {
                return messagingStyle.addHistoricMessage(message);
            }
        }

        /* JADX INFO: compiled from: NotificationCompat.java */
        @x0(28)
        static class c {
            private c() {
            }

            static Notification.MessagingStyle a(Person person) {
                return new Notification.MessagingStyle(person);
            }

            static Notification.MessagingStyle b(Notification.MessagingStyle messagingStyle, boolean z10) {
                return messagingStyle.setGroupConversation(z10);
            }
        }

        u() {
        }

        public static u E(Notification notification) {
            AbstractC0335y abstractC0335yS = AbstractC0335y.s(notification);
            if (abstractC0335yS instanceof u) {
                return (u) abstractC0335yS;
            }
            return null;
        }

        private d F() {
            for (int size = this.f42623e.size() - 1; size >= 0; size--) {
                d dVar = this.f42623e.get(size);
                if (dVar.g() != null && !TextUtils.isEmpty(dVar.g().f())) {
                    return dVar;
                }
            }
            if (this.f42623e.isEmpty()) {
                return null;
            }
            return (d) androidx.appcompat.view.menu.d.a(this.f42623e, 1);
        }

        private boolean L() {
            for (int size = this.f42623e.size() - 1; size >= 0; size--) {
                d dVar = this.f42623e.get(size);
                if (dVar.g() != null && dVar.g().f() == null) {
                    return true;
                }
            }
            return false;
        }

        private TextAppearanceSpan N(int i10) {
            return new TextAppearanceSpan(null, 0, 0, ColorStateList.valueOf(i10), null);
        }

        private CharSequence O(d dVar) {
            androidx.core.text.a aVarC = androidx.core.text.a.c();
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            CharSequence charSequenceF = dVar.g() == null ? "" : dVar.g().f();
            int iR = -16777216;
            if (TextUtils.isEmpty(charSequenceF)) {
                charSequenceF = this.f42625g.f();
                if (this.f42642a.r() != 0) {
                    iR = this.f42642a.r();
                }
            }
            CharSequence charSequenceM = aVarC.m(charSequenceF);
            spannableStringBuilder.append(charSequenceM);
            spannableStringBuilder.setSpan(N(iR), spannableStringBuilder.length() - ((SpannableStringBuilder) charSequenceM).length(), spannableStringBuilder.length(), 33);
            spannableStringBuilder.append((CharSequence) "  ").append(aVarC.m(dVar.i() != null ? dVar.i() : ""));
            return spannableStringBuilder;
        }

        public u A(d dVar) {
            if (dVar != null) {
                this.f42624f.add(dVar);
                if (this.f42624f.size() > 25) {
                    this.f42624f.remove(0);
                }
            }
            return this;
        }

        public u B(d dVar) {
            if (dVar != null) {
                this.f42623e.add(dVar);
                if (this.f42623e.size() > 25) {
                    this.f42623e.remove(0);
                }
            }
            return this;
        }

        public u C(CharSequence charSequence, long j10, k0 k0Var) {
            B(new d(charSequence, j10, k0Var));
            return this;
        }

        @Deprecated
        public u D(CharSequence charSequence, long j10, CharSequence charSequence2) {
            List<d> list = this.f42623e;
            k0.c cVar = new k0.c();
            cVar.f42244a = charSequence2;
            list.add(new d(charSequence, j10, new k0(cVar)));
            if (this.f42623e.size() > 25) {
                this.f42623e.remove(0);
            }
            return this;
        }

        public CharSequence G() {
            return this.f42626h;
        }

        public List<d> H() {
            return this.f42624f;
        }

        public List<d> I() {
            return this.f42623e;
        }

        public k0 J() {
            return this.f42625g;
        }

        @Deprecated
        public CharSequence K() {
            return this.f42625g.f();
        }

        public boolean M() {
            n nVar = this.f42642a;
            if (nVar != null && nVar.f42547a.getApplicationInfo().targetSdkVersion < 28 && this.f42627i == null) {
                return this.f42626h != null;
            }
            Boolean bool = this.f42627i;
            if (bool != null) {
                return bool.booleanValue();
            }
            return false;
        }

        public u P(CharSequence charSequence) {
            this.f42626h = charSequence;
            return this;
        }

        public u Q(boolean z10) {
            this.f42627i = Boolean.valueOf(z10);
            return this;
        }

        @Override // androidx.core.app.y.AbstractC0335y
        public void a(Bundle bundle) {
            super.a(bundle);
            bundle.putCharSequence("android.selfDisplayName", this.f42625g.f());
            bundle.putBundle("android.messagingStyleUser", this.f42625g.m());
            bundle.putCharSequence("android.hiddenConversationTitle", this.f42626h);
            if (this.f42626h != null && this.f42627i.booleanValue()) {
                bundle.putCharSequence("android.conversationTitle", this.f42626h);
            }
            if (!this.f42623e.isEmpty()) {
                bundle.putParcelableArray("android.messages", d.a(this.f42623e));
            }
            if (!this.f42624f.isEmpty()) {
                bundle.putParcelableArray("android.messages.historic", d.a(this.f42624f));
            }
            Boolean bool = this.f42627i;
            if (bool != null) {
                bundle.putBoolean("android.isGroupConversation", bool.booleanValue());
            }
        }

        @Override // androidx.core.app.y.AbstractC0335y
        @c1({c1.a.LIBRARY_GROUP_PREFIX})
        public void b(androidx.core.app.u uVar) {
            Q(M());
            Notification.MessagingStyle messagingStyleA = Build.VERSION.SDK_INT >= 28 ? c.a(this.f42625g.k()) : a.b(this.f42625g.f());
            Iterator<d> it = this.f42623e.iterator();
            while (it.hasNext()) {
                a.a(messagingStyleA, it.next().l());
            }
            Iterator<d> it2 = this.f42624f.iterator();
            while (it2.hasNext()) {
                b.a(messagingStyleA, it2.next().l());
            }
            if (this.f42627i.booleanValue() || Build.VERSION.SDK_INT >= 28) {
                a.c(messagingStyleA, this.f42626h);
            }
            if (Build.VERSION.SDK_INT >= 28) {
                c.b(messagingStyleA, this.f42627i.booleanValue());
            }
            messagingStyleA.setBuilder(uVar.a());
        }

        @Override // androidx.core.app.y.AbstractC0335y
        @c1({c1.a.LIBRARY_GROUP_PREFIX})
        protected void g(Bundle bundle) {
            super.g(bundle);
            bundle.remove("android.messagingStyleUser");
            bundle.remove("android.selfDisplayName");
            bundle.remove("android.conversationTitle");
            bundle.remove("android.hiddenConversationTitle");
            bundle.remove("android.messages");
            bundle.remove("android.messages.historic");
            bundle.remove("android.isGroupConversation");
        }

        @Override // androidx.core.app.y.AbstractC0335y
        @c1({c1.a.LIBRARY_GROUP_PREFIX})
        protected String t() {
            return "androidx.core.app.NotificationCompat$MessagingStyle";
        }

        @Override // androidx.core.app.y.AbstractC0335y
        @c1({c1.a.LIBRARY_GROUP_PREFIX})
        protected void y(Bundle bundle) {
            super.y(bundle);
            this.f42623e.clear();
            if (bundle.containsKey("android.messagingStyleUser")) {
                this.f42625g = k0.b(bundle.getBundle("android.messagingStyleUser"));
            } else {
                k0.c cVar = new k0.c();
                cVar.f42244a = bundle.getString("android.selfDisplayName");
                this.f42625g = new k0(cVar);
            }
            CharSequence charSequence = bundle.getCharSequence("android.conversationTitle");
            this.f42626h = charSequence;
            if (charSequence == null) {
                this.f42626h = bundle.getCharSequence("android.hiddenConversationTitle");
            }
            Parcelable[] parcelableArray = bundle.getParcelableArray("android.messages");
            if (parcelableArray != null) {
                this.f42623e.addAll(d.f(parcelableArray));
            }
            Parcelable[] parcelableArray2 = bundle.getParcelableArray("android.messages.historic");
            if (parcelableArray2 != null) {
                this.f42624f.addAll(d.f(parcelableArray2));
            }
            if (bundle.containsKey("android.isGroupConversation")) {
                this.f42627i = Boolean.valueOf(bundle.getBoolean("android.isGroupConversation"));
            }
        }

        @Deprecated
        public u(CharSequence charSequence) {
            k0.c cVar = new k0.c();
            cVar.f42244a = charSequence;
            this.f42625g = new k0(cVar);
        }

        /* JADX INFO: compiled from: NotificationCompat.java */
        public static final class d {

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            static final String f42628g = "text";

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            static final String f42629h = "time";

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            static final String f42630i = "sender";

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            static final String f42631j = "type";

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            static final String f42632k = "uri";

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            static final String f42633l = "extras";

            /* JADX INFO: renamed from: m, reason: collision with root package name */
            static final String f42634m = "person";

            /* JADX INFO: renamed from: n, reason: collision with root package name */
            static final String f42635n = "sender_person";

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final CharSequence f42636a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final long f42637b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private final k0 f42638c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private Bundle f42639d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private String f42640e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private Uri f42641f;

            /* JADX INFO: compiled from: NotificationCompat.java */
            @x0(24)
            static class a {
                private a() {
                }

                static Notification.MessagingStyle.Message a(CharSequence charSequence, long j10, CharSequence charSequence2) {
                    return new Notification.MessagingStyle.Message(charSequence, j10, charSequence2);
                }

                static Notification.MessagingStyle.Message b(Notification.MessagingStyle.Message message, String str, Uri uri) {
                    return message.setData(str, uri);
                }
            }

            /* JADX INFO: compiled from: NotificationCompat.java */
            @x0(28)
            static class b {
                private b() {
                }

                static Parcelable a(Person person) {
                    return person;
                }

                static Notification.MessagingStyle.Message b(CharSequence charSequence, long j10, Person person) {
                    return new Notification.MessagingStyle.Message(charSequence, j10, person);
                }
            }

            public d(CharSequence charSequence, long j10, k0 k0Var) {
                this.f42639d = new Bundle();
                this.f42636a = charSequence;
                this.f42637b = j10;
                this.f42638c = k0Var;
            }

            static Bundle[] a(List<d> list) {
                Bundle[] bundleArr = new Bundle[list.size()];
                int size = list.size();
                for (int i10 = 0; i10 < size; i10++) {
                    bundleArr[i10] = list.get(i10).m();
                }
                return bundleArr;
            }

            static d e(Bundle bundle) {
                k0 k0Var;
                try {
                    if (bundle.containsKey("text") && bundle.containsKey("time")) {
                        if (bundle.containsKey("person")) {
                            k0Var = k0.b(bundle.getBundle("person"));
                        } else if (bundle.containsKey("sender_person") && Build.VERSION.SDK_INT >= 28) {
                            k0Var = k0.b.a(androidx.core.app.x.a(bundle.getParcelable("sender_person")));
                        } else if (bundle.containsKey("sender")) {
                            k0.c cVar = new k0.c();
                            cVar.f42244a = bundle.getCharSequence("sender");
                            k0Var = new k0(cVar);
                        } else {
                            k0Var = null;
                        }
                        d dVar = new d(bundle.getCharSequence("text"), bundle.getLong("time"), k0Var);
                        if (bundle.containsKey("type") && bundle.containsKey("uri")) {
                            String string = bundle.getString("type");
                            Uri uri = (Uri) bundle.getParcelable("uri");
                            dVar.f42640e = string;
                            dVar.f42641f = uri;
                        }
                        if (bundle.containsKey("extras")) {
                            dVar.f42639d.putAll(bundle.getBundle("extras"));
                        }
                        return dVar;
                    }
                } catch (ClassCastException unused) {
                }
                return null;
            }

            static List<d> f(Parcelable[] parcelableArr) {
                d dVarE;
                ArrayList arrayList = new ArrayList(parcelableArr.length);
                for (Parcelable parcelable : parcelableArr) {
                    if ((parcelable instanceof Bundle) && (dVarE = e((Bundle) parcelable)) != null) {
                        arrayList.add(dVarE);
                    }
                }
                return arrayList;
            }

            private Bundle m() {
                Bundle bundle = new Bundle();
                CharSequence charSequence = this.f42636a;
                if (charSequence != null) {
                    bundle.putCharSequence("text", charSequence);
                }
                bundle.putLong("time", this.f42637b);
                k0 k0Var = this.f42638c;
                if (k0Var != null) {
                    bundle.putCharSequence("sender", k0Var.f());
                    if (Build.VERSION.SDK_INT >= 28) {
                        bundle.putParcelable("sender_person", b.a(this.f42638c.k()));
                    } else {
                        bundle.putBundle("person", this.f42638c.m());
                    }
                }
                String str = this.f42640e;
                if (str != null) {
                    bundle.putString("type", str);
                }
                Uri uri = this.f42641f;
                if (uri != null) {
                    bundle.putParcelable("uri", uri);
                }
                Bundle bundle2 = this.f42639d;
                if (bundle2 != null) {
                    bundle.putBundle("extras", bundle2);
                }
                return bundle;
            }

            public String b() {
                return this.f42640e;
            }

            public Uri c() {
                return this.f42641f;
            }

            public Bundle d() {
                return this.f42639d;
            }

            public k0 g() {
                return this.f42638c;
            }

            @Deprecated
            public CharSequence h() {
                k0 k0Var = this.f42638c;
                if (k0Var == null) {
                    return null;
                }
                return k0Var.f();
            }

            public CharSequence i() {
                return this.f42636a;
            }

            public long j() {
                return this.f42637b;
            }

            public d k(String str, Uri uri) {
                this.f42640e = str;
                this.f42641f = uri;
                return this;
            }

            @c1({c1.a.LIBRARY_GROUP_PREFIX})
            @x0(24)
            Notification.MessagingStyle.Message l() {
                Notification.MessagingStyle.Message messageA;
                k0 k0Var = this.f42638c;
                if (Build.VERSION.SDK_INT >= 28) {
                    messageA = b.b(this.f42636a, this.f42637b, k0Var != null ? k0Var.k() : null);
                } else {
                    messageA = a.a(this.f42636a, this.f42637b, k0Var != null ? k0Var.f() : null);
                }
                String str = this.f42640e;
                if (str != null) {
                    a.b(messageA, str, this.f42641f);
                }
                return messageA;
            }

            @Deprecated
            public d(CharSequence charSequence, long j10, CharSequence charSequence2) {
                k0.c cVar = new k0.c();
                cVar.f42244a = charSequence2;
                this(charSequence, j10, new k0(cVar));
            }
        }

        public u(k0 k0Var) {
            if (!TextUtils.isEmpty(k0Var.f())) {
                this.f42625g = k0Var;
                return;
            }
            throw new IllegalArgumentException("User's name must not be empty.");
        }
    }

    /* JADX INFO: compiled from: NotificationCompat.java */
    public static final class a0 implements r {
        private static final int M = 1;
        private static final int N = 2;
        private static final int O = 4;
        private static final int P = 8;
        private static final int Q = 16;
        private static final int R = 32;
        private static final int S = 64;
        private static final int T = 1;
        private static final int U = 8388613;
        private static final int V = 80;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public static final int f42449o = -1;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        @Deprecated
        public static final int f42450p = 0;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        @Deprecated
        public static final int f42451q = 1;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        @Deprecated
        public static final int f42452r = 2;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        @Deprecated
        public static final int f42453s = 3;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        @Deprecated
        public static final int f42454t = 4;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        @Deprecated
        public static final int f42455u = 5;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        @Deprecated
        public static final int f42456v = 0;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        @Deprecated
        public static final int f42457w = -1;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private ArrayList<b> f42461a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f42462b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private PendingIntent f42463c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private ArrayList<Notification> f42464d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Bitmap f42465e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f42466f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f42467g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f42468h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f42469i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private int f42470j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private int f42471k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private int f42472l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private String f42473m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private String f42474n;
        private static final String A = "displayIntent";
        private static final String B = "pages";
        private static final String C = "background";
        private static final String D = "contentIcon";
        private static final String E = "contentIconGravity";
        private static final String F = "contentActionIndex";
        private static final String G = "customSizePreset";
        private static final String H = "customContentHeight";
        private static final String I = "gravity";
        private static final String J = "hintScreenTimeout";
        private static final String K = "dismissalId";
        private static final String L = "bridgeTag";

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private static final String f42458x = "android.wearable.EXTENSIONS";

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private static final String f42459y = "actions";

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private static final String f42460z = "flags";

        /* JADX INFO: compiled from: NotificationCompat.java */
        @x0(20)
        static class a {
            private a() {
            }

            static Notification.Action.Builder a(Notification.Action.Builder builder, Bundle bundle) {
                return builder.addExtras(bundle);
            }

            static Notification.Action.Builder b(Notification.Action.Builder builder, RemoteInput remoteInput) {
                return builder.addRemoteInput(remoteInput);
            }

            static Notification.Action c(Notification.Action.Builder builder) {
                return builder.build();
            }

            static Notification.Action.Builder d(int i10, CharSequence charSequence, PendingIntent pendingIntent) {
                return new Notification.Action.Builder(i10, charSequence, pendingIntent);
            }

            public static b e(ArrayList<Parcelable> arrayList, int i10) {
                return y.b((Notification.Action) arrayList.get(i10));
            }
        }

        /* JADX INFO: compiled from: NotificationCompat.java */
        @x0(23)
        static class b {
            private b() {
            }

            static Notification.Action.Builder a(Icon icon, CharSequence charSequence, PendingIntent pendingIntent) {
                return new Notification.Action.Builder(icon, charSequence, pendingIntent);
            }
        }

        /* JADX INFO: compiled from: NotificationCompat.java */
        @x0(24)
        static class c {
            private c() {
            }

            static Notification.Action.Builder a(Notification.Action.Builder builder, boolean z10) {
                return builder.setAllowGeneratedReplies(z10);
            }
        }

        /* JADX INFO: compiled from: NotificationCompat.java */
        @x0(31)
        static class d {
            private d() {
            }

            static Notification.Action.Builder a(Notification.Action.Builder builder, boolean z10) {
                return builder.setAuthenticationRequired(z10);
            }
        }

        public a0() {
            this.f42461a = new ArrayList<>();
            this.f42462b = 1;
            this.f42464d = new ArrayList<>();
            this.f42467g = 8388613;
            this.f42468h = -1;
            this.f42469i = 0;
            this.f42471k = 80;
        }

        private void N(int i10, boolean z10) {
            if (z10) {
                this.f42462b = i10 | this.f42462b;
            } else {
                this.f42462b = (~i10) & this.f42462b;
            }
        }

        @x0(20)
        private static Notification.Action i(b bVar) {
            int i10 = Build.VERSION.SDK_INT;
            IconCompat iconCompatF = bVar.f();
            Notification.Action.Builder builderA = b.a(iconCompatF == null ? null : iconCompatF.J(), bVar.j(), bVar.a());
            Bundle bundle = bVar.d() != null ? new Bundle(bVar.d()) : new Bundle();
            bundle.putBoolean("android.support.allowGeneratedReplies", bVar.b());
            c.a(builderA, bVar.b());
            if (i10 >= 31) {
                d.a(builderA, bVar.k());
            }
            a.a(builderA, bundle);
            m0[] m0VarArrG = bVar.g();
            if (m0VarArrG != null) {
                for (RemoteInput remoteInput : m0.d(m0VarArrG)) {
                    a.b(builderA, remoteInput);
                }
            }
            return a.c(builderA);
        }

        @Deprecated
        public boolean A() {
            return (this.f42462b & 4) != 0;
        }

        @Deprecated
        public List<Notification> B() {
            return this.f42464d;
        }

        public boolean C() {
            return (this.f42462b & 8) != 0;
        }

        @Deprecated
        public a0 D(Bitmap bitmap) {
            this.f42465e = bitmap;
            return this;
        }

        public a0 E(String str) {
            this.f42474n = str;
            return this;
        }

        public a0 F(int i10) {
            this.f42468h = i10;
            return this;
        }

        @Deprecated
        public a0 G(int i10) {
            this.f42466f = i10;
            return this;
        }

        @Deprecated
        public a0 H(int i10) {
            this.f42467g = i10;
            return this;
        }

        public a0 I(boolean z10) {
            N(1, z10);
            return this;
        }

        @Deprecated
        public a0 J(int i10) {
            this.f42470j = i10;
            return this;
        }

        @Deprecated
        public a0 K(int i10) {
            this.f42469i = i10;
            return this;
        }

        public a0 L(String str) {
            this.f42473m = str;
            return this;
        }

        @Deprecated
        public a0 M(PendingIntent pendingIntent) {
            this.f42463c = pendingIntent;
            return this;
        }

        @Deprecated
        public a0 O(int i10) {
            this.f42471k = i10;
            return this;
        }

        @Deprecated
        public a0 P(boolean z10) {
            N(32, z10);
            return this;
        }

        @Deprecated
        public a0 Q(boolean z10) {
            N(16, z10);
            return this;
        }

        public a0 R(boolean z10) {
            N(64, z10);
            return this;
        }

        @Deprecated
        public a0 S(boolean z10) {
            N(2, z10);
            return this;
        }

        @Deprecated
        public a0 T(int i10) {
            this.f42472l = i10;
            return this;
        }

        @Deprecated
        public a0 U(boolean z10) {
            N(4, z10);
            return this;
        }

        public a0 V(boolean z10) {
            N(8, z10);
            return this;
        }

        @Override // androidx.core.app.y.r
        public n a(n nVar) {
            Bundle bundle = new Bundle();
            if (!this.f42461a.isEmpty()) {
                ArrayList<? extends Parcelable> arrayList = new ArrayList<>(this.f42461a.size());
                ArrayList<b> arrayList2 = this.f42461a;
                int size = arrayList2.size();
                int i10 = 0;
                while (i10 < size) {
                    b bVar = arrayList2.get(i10);
                    i10++;
                    arrayList.add(i(bVar));
                }
                bundle.putParcelableArrayList("actions", arrayList);
            }
            int i11 = this.f42462b;
            if (i11 != 1) {
                bundle.putInt("flags", i11);
            }
            PendingIntent pendingIntent = this.f42463c;
            if (pendingIntent != null) {
                bundle.putParcelable("displayIntent", pendingIntent);
            }
            if (!this.f42464d.isEmpty()) {
                ArrayList<Notification> arrayList3 = this.f42464d;
                bundle.putParcelableArray("pages", (Parcelable[]) arrayList3.toArray(new Notification[arrayList3.size()]));
            }
            Bitmap bitmap = this.f42465e;
            if (bitmap != null) {
                bundle.putParcelable("background", bitmap);
            }
            int i12 = this.f42466f;
            if (i12 != 0) {
                bundle.putInt("contentIcon", i12);
            }
            int i13 = this.f42467g;
            if (i13 != 8388613) {
                bundle.putInt("contentIconGravity", i13);
            }
            int i14 = this.f42468h;
            if (i14 != -1) {
                bundle.putInt("contentActionIndex", i14);
            }
            int i15 = this.f42469i;
            if (i15 != 0) {
                bundle.putInt("customSizePreset", i15);
            }
            int i16 = this.f42470j;
            if (i16 != 0) {
                bundle.putInt("customContentHeight", i16);
            }
            int i17 = this.f42471k;
            if (i17 != 80) {
                bundle.putInt("gravity", i17);
            }
            int i18 = this.f42472l;
            if (i18 != 0) {
                bundle.putInt("hintScreenTimeout", i18);
            }
            String str = this.f42473m;
            if (str != null) {
                bundle.putString("dismissalId", str);
            }
            String str2 = this.f42474n;
            if (str2 != null) {
                bundle.putString("bridgeTag", str2);
            }
            nVar.t().putBundle("android.wearable.EXTENSIONS", bundle);
            return nVar;
        }

        public a0 b(b bVar) {
            this.f42461a.add(bVar);
            return this;
        }

        public a0 c(List<b> list) {
            this.f42461a.addAll(list);
            return this;
        }

        @Deprecated
        public a0 d(Notification notification) {
            this.f42464d.add(notification);
            return this;
        }

        @Deprecated
        public a0 e(List<Notification> list) {
            this.f42464d.addAll(list);
            return this;
        }

        public a0 f() {
            this.f42461a.clear();
            return this;
        }

        @Deprecated
        public a0 g() {
            this.f42464d.clear();
            return this;
        }

        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public a0 clone() {
            a0 a0Var = new a0();
            a0Var.f42461a = new ArrayList<>(this.f42461a);
            a0Var.f42462b = this.f42462b;
            a0Var.f42463c = this.f42463c;
            a0Var.f42464d = new ArrayList<>(this.f42464d);
            a0Var.f42465e = this.f42465e;
            a0Var.f42466f = this.f42466f;
            a0Var.f42467g = this.f42467g;
            a0Var.f42468h = this.f42468h;
            a0Var.f42469i = this.f42469i;
            a0Var.f42470j = this.f42470j;
            a0Var.f42471k = this.f42471k;
            a0Var.f42472l = this.f42472l;
            a0Var.f42473m = this.f42473m;
            a0Var.f42474n = this.f42474n;
            return a0Var;
        }

        public List<b> j() {
            return this.f42461a;
        }

        @Deprecated
        public Bitmap k() {
            return this.f42465e;
        }

        public String l() {
            return this.f42474n;
        }

        public int m() {
            return this.f42468h;
        }

        @Deprecated
        public int n() {
            return this.f42466f;
        }

        @Deprecated
        public int o() {
            return this.f42467g;
        }

        public boolean p() {
            return (this.f42462b & 1) != 0;
        }

        @Deprecated
        public int q() {
            return this.f42470j;
        }

        @Deprecated
        public int r() {
            return this.f42469i;
        }

        public String s() {
            return this.f42473m;
        }

        @Deprecated
        public PendingIntent t() {
            return this.f42463c;
        }

        @Deprecated
        public int u() {
            return this.f42471k;
        }

        @Deprecated
        public boolean v() {
            return (this.f42462b & 32) != 0;
        }

        @Deprecated
        public boolean w() {
            return (this.f42462b & 16) != 0;
        }

        public boolean x() {
            return (this.f42462b & 64) != 0;
        }

        @Deprecated
        public boolean y() {
            return (this.f42462b & 2) != 0;
        }

        @Deprecated
        public int z() {
            return this.f42472l;
        }

        public a0(Notification notification) {
            this.f42461a = new ArrayList<>();
            this.f42462b = 1;
            this.f42464d = new ArrayList<>();
            this.f42467g = 8388613;
            this.f42468h = -1;
            this.f42469i = 0;
            this.f42471k = 80;
            Bundle bundle = notification.extras;
            Bundle bundle2 = bundle != null ? bundle.getBundle("android.wearable.EXTENSIONS") : null;
            if (bundle2 != null) {
                ArrayList parcelableArrayList = bundle2.getParcelableArrayList("actions");
                if (parcelableArrayList != null) {
                    int size = parcelableArrayList.size();
                    b[] bVarArr = new b[size];
                    for (int i10 = 0; i10 < size; i10++) {
                        bVarArr[i10] = a.e(parcelableArrayList, i10);
                    }
                    Collections.addAll(this.f42461a, bVarArr);
                }
                this.f42462b = bundle2.getInt("flags", 1);
                this.f42463c = (PendingIntent) bundle2.getParcelable("displayIntent");
                Notification[] notificationArrU = y.u(bundle2, "pages");
                if (notificationArrU != null) {
                    Collections.addAll(this.f42464d, notificationArrU);
                }
                this.f42465e = (Bitmap) bundle2.getParcelable("background");
                this.f42466f = bundle2.getInt("contentIcon");
                this.f42467g = bundle2.getInt("contentIconGravity", 8388613);
                this.f42468h = bundle2.getInt("contentActionIndex", -1);
                this.f42469i = bundle2.getInt("customSizePreset", 0);
                this.f42470j = bundle2.getInt("customContentHeight");
                this.f42471k = bundle2.getInt("gravity", 80);
                this.f42472l = bundle2.getInt("hintScreenTimeout");
                this.f42473m = bundle2.getString("dismissalId");
                this.f42474n = bundle2.getString("bridgeTag");
            }
        }
    }

    /* JADX INFO: compiled from: NotificationCompat.java */
    public static class n {
        private static final int Y = 5120;
        boolean A;
        boolean B;
        boolean C;
        String D;
        Bundle E;
        int F;
        int G;
        Notification H;
        RemoteViews I;
        RemoteViews J;
        RemoteViews K;
        String L;
        int M;
        String N;
        androidx.core.content.b0 O;
        long P;
        int Q;
        int R;
        boolean S;
        m T;
        Notification U;
        boolean V;
        Object W;

        @Deprecated
        public ArrayList<String> X;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @c1({c1.a.LIBRARY_GROUP_PREFIX})
        public Context f42547a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @c1({c1.a.LIBRARY_GROUP_PREFIX})
        public ArrayList<b> f42548b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @c1({c1.a.LIBRARY_GROUP_PREFIX})
        public ArrayList<k0> f42549c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        ArrayList<b> f42550d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        CharSequence f42551e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        CharSequence f42552f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        PendingIntent f42553g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        PendingIntent f42554h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        RemoteViews f42555i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        IconCompat f42556j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        CharSequence f42557k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        int f42558l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        int f42559m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        boolean f42560n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        boolean f42561o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        boolean f42562p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        AbstractC0335y f42563q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        CharSequence f42564r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        CharSequence f42565s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        CharSequence[] f42566t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f42567u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        int f42568v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        boolean f42569w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        String f42570x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        boolean f42571y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        String f42572z;

        /* JADX INFO: compiled from: NotificationCompat.java */
        @x0(21)
        static class a {
            private a() {
            }

            static AudioAttributes a(AudioAttributes.Builder builder) {
                return builder.build();
            }

            static AudioAttributes.Builder b() {
                return new AudioAttributes.Builder();
            }

            static AudioAttributes.Builder c(AudioAttributes.Builder builder, int i10) {
                return builder.setContentType(i10);
            }

            static AudioAttributes.Builder d(AudioAttributes.Builder builder, int i10) {
                return builder.setLegacyStreamType(i10);
            }

            static AudioAttributes.Builder e(AudioAttributes.Builder builder, int i10) {
                return builder.setUsage(i10);
            }
        }

        /* JADX INFO: compiled from: NotificationCompat.java */
        @x0(23)
        static class b {
            private b() {
            }

            static Icon a(Notification notification) {
                return notification.getLargeIcon();
            }

            static Icon b(Notification notification) {
                return notification.getSmallIcon();
            }
        }

        /* JADX INFO: compiled from: NotificationCompat.java */
        @x0(24)
        static class c {
            private c() {
            }

            static RemoteViews a(Notification.Builder builder) {
                return builder.createHeadsUpContentView();
            }

            static RemoteViews b(Notification.Builder builder) {
                return builder.createContentView();
            }

            static RemoteViews c(Notification.Builder builder) {
                return builder.createHeadsUpContentView();
            }

            static Notification.Builder d(Context context, Notification notification) {
                return Notification.Builder.recoverBuilder(context, notification);
            }
        }

        public n(Context context, String str) {
            this.f42548b = new ArrayList<>();
            this.f42549c = new ArrayList<>();
            this.f42550d = new ArrayList<>();
            this.f42560n = true;
            this.A = false;
            this.F = 0;
            this.G = 0;
            this.M = 0;
            this.Q = 0;
            this.R = 0;
            Notification notification = new Notification();
            this.U = notification;
            this.f42547a = context;
            this.L = str;
            notification.when = System.currentTimeMillis();
            this.U.audioStreamType = -1;
            this.f42559m = 0;
            this.X = new ArrayList<>();
            this.S = true;
        }

        protected static CharSequence A(CharSequence charSequence) {
            return (charSequence != null && charSequence.length() > Y) ? charSequence.subSequence(0, Y) : charSequence;
        }

        private boolean I0() {
            AbstractC0335y abstractC0335y = this.f42563q;
            return abstractC0335y == null || !abstractC0335y.r();
        }

        private void V(int i10, boolean z10) {
            if (z10) {
                Notification notification = this.U;
                notification.flags = i10 | notification.flags;
            } else {
                Notification notification2 = this.U;
                notification2.flags = (~i10) & notification2.flags;
            }
        }

        private static Bundle u(Notification notification, AbstractC0335y abstractC0335y) {
            if (notification.extras == null) {
                return null;
            }
            Bundle bundle = new Bundle(notification.extras);
            bundle.remove("android.title");
            bundle.remove("android.text");
            bundle.remove("android.infoText");
            bundle.remove("android.subText");
            bundle.remove("android.intent.extra.CHANNEL_ID");
            bundle.remove("android.intent.extra.CHANNEL_GROUP_ID");
            bundle.remove("android.showWhen");
            bundle.remove("android.progress");
            bundle.remove("android.progressMax");
            bundle.remove("android.progressIndeterminate");
            bundle.remove("android.chronometerCountDown");
            bundle.remove("android.colorized");
            bundle.remove("android.people.list");
            bundle.remove("android.people");
            bundle.remove("android.support.sortKey");
            bundle.remove("android.support.groupKey");
            bundle.remove("android.support.isGroupSummary");
            bundle.remove("android.support.localOnly");
            bundle.remove("android.support.actionExtras");
            Bundle bundle2 = bundle.getBundle("android.car.EXTENSIONS");
            if (bundle2 != null) {
                Bundle bundle3 = new Bundle(bundle2);
                bundle3.remove("invisible_actions");
                bundle.putBundle("android.car.EXTENSIONS", bundle3);
            }
            if (abstractC0335y != null) {
                abstractC0335y.g(bundle);
            }
            return bundle;
        }

        public n A0(CharSequence charSequence) {
            this.f42564r = A(charSequence);
            return this;
        }

        public n B(boolean z10) {
            this.S = z10;
            return this;
        }

        public n B0(CharSequence charSequence) {
            this.U.tickerText = A(charSequence);
            return this;
        }

        public n C(boolean z10) {
            V(16, z10);
            return this;
        }

        @Deprecated
        public n C0(CharSequence charSequence, RemoteViews remoteViews) {
            this.U.tickerText = A(charSequence);
            this.f42555i = remoteViews;
            return this;
        }

        public n D(int i10) {
            this.M = i10;
            return this;
        }

        public n D0(long j10) {
            this.P = j10;
            return this;
        }

        public n E(m mVar) {
            this.T = mVar;
            return this;
        }

        public n E0(boolean z10) {
            this.f42561o = z10;
            return this;
        }

        public n F(String str) {
            this.D = str;
            return this;
        }

        public n F0(long[] jArr) {
            this.U.vibrate = jArr;
            return this;
        }

        public n G(String str) {
            this.L = str;
            return this;
        }

        public n G0(int i10) {
            this.G = i10;
            return this;
        }

        @x0(24)
        public n H(boolean z10) {
            this.f42562p = z10;
            t().putBoolean("android.chronometerCountDown", z10);
            return this;
        }

        public n H0(long j10) {
            this.U.when = j10;
            return this;
        }

        public n I(@androidx.annotation.l int i10) {
            this.F = i10;
            return this;
        }

        public n J(boolean z10) {
            this.B = z10;
            this.C = true;
            return this;
        }

        public n K(RemoteViews remoteViews) {
            this.U.contentView = remoteViews;
            return this;
        }

        public n L(CharSequence charSequence) {
            this.f42557k = A(charSequence);
            return this;
        }

        public n M(PendingIntent pendingIntent) {
            this.f42553g = pendingIntent;
            return this;
        }

        public n N(CharSequence charSequence) {
            this.f42552f = A(charSequence);
            return this;
        }

        public n O(CharSequence charSequence) {
            this.f42551e = A(charSequence);
            return this;
        }

        public n P(RemoteViews remoteViews) {
            this.J = remoteViews;
            return this;
        }

        public n Q(RemoteViews remoteViews) {
            this.I = remoteViews;
            return this;
        }

        public n R(RemoteViews remoteViews) {
            this.K = remoteViews;
            return this;
        }

        public n S(int i10) {
            Notification notification = this.U;
            notification.defaults = i10;
            if ((i10 & 4) != 0) {
                notification.flags |= 1;
            }
            return this;
        }

        public n T(PendingIntent pendingIntent) {
            this.U.deleteIntent = pendingIntent;
            return this;
        }

        public n U(Bundle bundle) {
            this.E = bundle;
            return this;
        }

        public n W(int i10) {
            this.R = i10;
            return this;
        }

        public n X(PendingIntent pendingIntent, boolean z10) {
            this.f42554h = pendingIntent;
            V(128, z10);
            return this;
        }

        public n Y(String str) {
            this.f42570x = str;
            return this;
        }

        public n Z(int i10) {
            this.Q = i10;
            return this;
        }

        public n a(int i10, CharSequence charSequence, PendingIntent pendingIntent) {
            this.f42548b.add(new b(i10, charSequence, pendingIntent));
            return this;
        }

        public n a0(boolean z10) {
            this.f42571y = z10;
            return this;
        }

        public n b(b bVar) {
            if (bVar != null) {
                this.f42548b.add(bVar);
            }
            return this;
        }

        public n b0(Bitmap bitmap) {
            this.f42556j = bitmap == null ? null : IconCompat.r(y.I(this.f42547a, bitmap));
            return this;
        }

        public n c(Bundle bundle) {
            if (bundle != null) {
                Bundle bundle2 = this.E;
                if (bundle2 == null) {
                    this.E = new Bundle(bundle);
                    return this;
                }
                bundle2.putAll(bundle);
            }
            return this;
        }

        @x0(23)
        public n c0(Icon icon) {
            this.f42556j = icon == null ? null : IconCompat.l(icon);
            return this;
        }

        @x0(21)
        public n d(int i10, CharSequence charSequence, PendingIntent pendingIntent) {
            this.f42550d.add(new b(i10, charSequence, pendingIntent));
            return this;
        }

        public n d0(@androidx.annotation.l int i10, int i11, int i12) {
            Notification notification = this.U;
            notification.ledARGB = i10;
            notification.ledOnMS = i11;
            notification.ledOffMS = i12;
            notification.flags = ((i11 == 0 || i12 == 0) ? 0 : 1) | (notification.flags & (-2));
            return this;
        }

        @x0(21)
        public n e(b bVar) {
            if (bVar != null) {
                this.f42550d.add(bVar);
            }
            return this;
        }

        public n e0(boolean z10) {
            this.A = z10;
            return this;
        }

        public n f(k0 k0Var) {
            if (k0Var != null) {
                this.f42549c.add(k0Var);
            }
            return this;
        }

        public n f0(androidx.core.content.b0 b0Var) {
            this.O = b0Var;
            return this;
        }

        @Deprecated
        public n g(String str) {
            if (str != null && !str.isEmpty()) {
                this.X.add(str);
            }
            return this;
        }

        @Deprecated
        public n g0() {
            this.V = true;
            return this;
        }

        public Notification h() {
            return new androidx.core.app.a0(this).c();
        }

        public n h0(int i10) {
            this.f42558l = i10;
            return this;
        }

        public n i() {
            this.f42548b.clear();
            return this;
        }

        public n i0(boolean z10) {
            V(2, z10);
            return this;
        }

        public n j() {
            this.f42550d.clear();
            Bundle bundle = this.E.getBundle("android.car.EXTENSIONS");
            if (bundle != null) {
                Bundle bundle2 = new Bundle(bundle);
                bundle2.remove("invisible_actions");
                this.E.putBundle("android.car.EXTENSIONS", bundle2);
            }
            return this;
        }

        public n j0(boolean z10) {
            V(8, z10);
            return this;
        }

        public n k() {
            this.f42549c.clear();
            this.X.clear();
            return this;
        }

        public n k0(int i10) {
            this.f42559m = i10;
            return this;
        }

        @SuppressLint({"BuilderSetStyle"})
        public RemoteViews l() {
            if (this.J != null && I0()) {
                return this.J;
            }
            return c.a(c.d(this.f42547a, new androidx.core.app.a0(this).c()));
        }

        public n l0(int i10, int i11, boolean z10) {
            this.f42567u = i10;
            this.f42568v = i11;
            this.f42569w = z10;
            return this;
        }

        @SuppressLint({"BuilderSetStyle"})
        public RemoteViews m() {
            if (this.I != null && I0()) {
                return this.I;
            }
            return c.b(c.d(this.f42547a, new androidx.core.app.a0(this).c()));
        }

        public n m0(Notification notification) {
            this.H = notification;
            return this;
        }

        @SuppressLint({"BuilderSetStyle"})
        public RemoteViews n() {
            if (this.K != null && I0()) {
                return this.K;
            }
            return c.c(c.d(this.f42547a, new androidx.core.app.a0(this).c()));
        }

        public n n0(CharSequence[] charSequenceArr) {
            this.f42566t = charSequenceArr;
            return this;
        }

        public n o(r rVar) {
            rVar.a(this);
            return this;
        }

        public n o0(CharSequence charSequence) {
            this.f42565s = A(charSequence);
            return this;
        }

        @c1({c1.a.LIBRARY_GROUP_PREFIX})
        public RemoteViews p() {
            return this.J;
        }

        public n p0(String str) {
            this.N = str;
            return this;
        }

        @c1({c1.a.LIBRARY_GROUP_PREFIX})
        public m q() {
            return this.T;
        }

        public n q0(androidx.core.content.pm.j jVar) {
            if (jVar != null) {
                this.N = jVar.k();
                if (this.O == null) {
                    if (jVar.o() != null) {
                        this.O = jVar.o();
                    } else if (jVar.k() != null) {
                        this.O = new androidx.core.content.b0(jVar.k());
                    }
                }
                if (this.f42551e == null) {
                    O(jVar.w());
                }
            }
            return this;
        }

        @androidx.annotation.l
        @c1({c1.a.LIBRARY_GROUP_PREFIX})
        public int r() {
            return this.F;
        }

        public n r0(boolean z10) {
            this.f42560n = z10;
            return this;
        }

        @c1({c1.a.LIBRARY_GROUP_PREFIX})
        public RemoteViews s() {
            return this.I;
        }

        public n s0(boolean z10) {
            this.V = z10;
            return this;
        }

        public Bundle t() {
            if (this.E == null) {
                this.E = new Bundle();
            }
            return this.E;
        }

        public n t0(int i10) {
            this.U.icon = i10;
            return this;
        }

        public n u0(int i10, int i11) {
            Notification notification = this.U;
            notification.icon = i10;
            notification.iconLevel = i11;
            return this;
        }

        @c1({c1.a.LIBRARY_GROUP_PREFIX})
        public int v() {
            return this.R;
        }

        @x0(23)
        public n v0(IconCompat iconCompat) {
            this.W = iconCompat.K(this.f42547a);
            return this;
        }

        @c1({c1.a.LIBRARY_GROUP_PREFIX})
        public RemoteViews w() {
            return this.K;
        }

        public n w0(String str) {
            this.f42572z = str;
            return this;
        }

        @Deprecated
        public Notification x() {
            return h();
        }

        public n x0(Uri uri) {
            Notification notification = this.U;
            notification.sound = uri;
            notification.audioStreamType = -1;
            AudioAttributes.Builder builderE = a.e(a.c(a.b(), 4), 5);
            this.U.audioAttributes = a.a(builderE);
            return this;
        }

        @c1({c1.a.LIBRARY_GROUP_PREFIX})
        public int y() {
            return this.f42559m;
        }

        public n y0(Uri uri, int i10) {
            Notification notification = this.U;
            notification.sound = uri;
            notification.audioStreamType = i10;
            AudioAttributes.Builder builderD = a.d(a.c(a.b(), 4), i10);
            this.U.audioAttributes = a.a(builderD);
            return this;
        }

        @c1({c1.a.LIBRARY_GROUP_PREFIX})
        public long z() {
            if (this.f42560n) {
                return this.U.when;
            }
            return 0L;
        }

        public n z0(AbstractC0335y abstractC0335y) {
            if (this.f42563q != abstractC0335y) {
                this.f42563q = abstractC0335y;
                if (abstractC0335y != null) {
                    abstractC0335y.z(this);
                }
            }
            return this;
        }

        @Deprecated
        public n(Context context) {
            this(context, (String) null);
        }

        public n(Context context, Notification notification) {
            ArrayList parcelableArrayList;
            this(context, notification.getChannelId());
            Bundle bundle = notification.extras;
            AbstractC0335y abstractC0335yL = bundle == null ? null : AbstractC0335y.l(bundle);
            O(notification.extras.getCharSequence("android.title")).N(notification.extras.getCharSequence("android.text")).L(notification.extras.getCharSequence("android.infoText")).A0(notification.extras.getCharSequence("android.subText")).o0(notification.getSettingsText()).z0(abstractC0335yL).Y(notification.getGroup()).a0(y.H(notification)).f0(y.t(notification)).H0(notification.when).r0(notification.extras.getBoolean("android.showWhen")).E0(notification.extras.getBoolean("android.showChronometer")).C(y.e(notification)).j0(y.w(notification)).i0(y.v(notification)).e0(y.s(notification)).b0(notification.largeIcon).D(notification.getBadgeIconType()).F(notification.category).E(y.g(notification)).h0(notification.number).B0(notification.tickerText).M(notification.contentIntent).T(notification.deleteIntent).X(notification.fullScreenIntent, y.q(notification)).y0(notification.sound, notification.audioStreamType).F0(notification.vibrate).d0(notification.ledARGB, notification.ledOnMS, notification.ledOffMS).S(notification.defaults).k0(notification.priority).I(notification.color).G0(notification.visibility).m0(notification.publicVersion).w0(notification.getSortKey()).D0(notification.getTimeoutAfter()).p0(notification.getShortcutId()).l0(bundle.getInt("android.progressMax"), bundle.getInt("android.progress"), bundle.getBoolean("android.progressIndeterminate")).B(y.d(notification)).u0(notification.icon, notification.iconLevel).c(u(notification, abstractC0335yL));
            this.W = b.b(notification);
            Icon iconA = b.a(notification);
            if (iconA != null) {
                this.f42556j = IconCompat.l(iconA);
            }
            Notification.Action[] actionArr = notification.actions;
            int i10 = 0;
            if (actionArr != null && actionArr.length != 0) {
                for (Notification.Action action : actionArr) {
                    b(b.a.f(action).c());
                }
            }
            ArrayList arrayList = (ArrayList) y.r(notification);
            if (!arrayList.isEmpty()) {
                int size = arrayList.size();
                int i11 = 0;
                while (i11 < size) {
                    Object obj = arrayList.get(i11);
                    i11++;
                    e((b) obj);
                }
            }
            String[] stringArray = notification.extras.getStringArray("android.people");
            if (stringArray != null && stringArray.length != 0) {
                for (String str : stringArray) {
                    g(str);
                }
            }
            if (Build.VERSION.SDK_INT >= 28 && (parcelableArrayList = notification.extras.getParcelableArrayList("android.people.list")) != null && !parcelableArrayList.isEmpty()) {
                int size2 = parcelableArrayList.size();
                while (i10 < size2) {
                    Object obj2 = parcelableArrayList.get(i10);
                    i10++;
                    f(k0.b.a(androidx.core.app.x.a(obj2)));
                }
            }
            if (bundle.containsKey("android.chronometerCountDown")) {
                H(bundle.getBoolean("android.chronometerCountDown"));
            }
            if (bundle.containsKey("android.colorized")) {
                J(bundle.getBoolean("android.colorized"));
            }
        }
    }
}