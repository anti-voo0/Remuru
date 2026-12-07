package com.google.firebase.messaging;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.camera.camera2.internal.q2;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.firebase.messaging.e;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
@SafeParcelable.Class(creator = "RemoteMessageCreator")
@SafeParcelable.Reserved({1})
public final class RemoteMessage extends AbstractSafeParcelable {
    public static final Parcelable.Creator<RemoteMessage> CREATOR = new y0();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f89651d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f89652e = 1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f89653f = 2;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @SafeParcelable.Field(id = 2)
    Bundle f89654a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Map<String, String> f89655b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private d f89656c;

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Bundle f89657a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Map<String, String> f89658b;

        public b(@androidx.annotation.o0 String str) {
            Bundle bundle = new Bundle();
            this.f89657a = bundle;
            this.f89658b = new androidx.collection.a();
            if (TextUtils.isEmpty(str)) {
                throw new IllegalArgumentException(q2.a("Invalid to: ", str));
            }
            bundle.putString("google.to", str);
        }

        @androidx.annotation.o0
        public b a(@androidx.annotation.o0 String str, @androidx.annotation.q0 String str2) {
            this.f89658b.put(str, str2);
            return this;
        }

        @androidx.annotation.o0
        public RemoteMessage b() {
            Bundle bundle = new Bundle();
            for (Map.Entry<String, String> entry : this.f89658b.entrySet()) {
                bundle.putString(entry.getKey(), entry.getValue());
            }
            bundle.putAll(this.f89657a);
            this.f89657a.remove("from");
            return new RemoteMessage(bundle);
        }

        @androidx.annotation.o0
        public b c() {
            this.f89658b.clear();
            return this;
        }

        @androidx.annotation.q0
        public String d() {
            return this.f89657a.getString("message_type");
        }

        @androidx.annotation.o0
        public Map<String, String> e() {
            return this.f89658b;
        }

        @androidx.annotation.o0
        public String f() {
            return this.f89657a.getString("google.message_id", "");
        }

        @androidx.annotation.q0
        public String g() {
            return this.f89657a.getString("message_type");
        }

        @androidx.annotation.g0(from = 0, to = 86400)
        public int h() {
            return Integer.parseInt(this.f89657a.getString("message_type", "0"));
        }

        @androidx.annotation.o0
        public b i(@androidx.annotation.q0 String str) {
            this.f89657a.putString("collapse_key", str);
            return this;
        }

        @androidx.annotation.o0
        public b j(@androidx.annotation.o0 Map<String, String> map) {
            this.f89658b.clear();
            this.f89658b.putAll(map);
            return this;
        }

        @androidx.annotation.o0
        public b k(@androidx.annotation.o0 String str) {
            this.f89657a.putString("google.message_id", str);
            return this;
        }

        @androidx.annotation.o0
        public b l(@androidx.annotation.q0 String str) {
            this.f89657a.putString("message_type", str);
            return this;
        }

        @ShowFirstParty
        @androidx.annotation.o0
        public b m(byte[] bArr) {
            this.f89657a.putByteArray("rawData", bArr);
            return this;
        }

        @androidx.annotation.o0
        public b n(@androidx.annotation.g0(from = 0, to = 86400) int i10) {
            this.f89657a.putString("google.ttl", String.valueOf(i10));
            return this;
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface c {
    }

    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f89659a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f89660b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final String[] f89661c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final String f89662d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final String f89663e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final String[] f89664f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final String f89665g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final String f89666h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final String f89667i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final String f89668j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private final String f89669k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private final String f89670l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private final String f89671m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private final Uri f89672n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private final String f89673o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private final Integer f89674p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final Integer f89675q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private final Integer f89676r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private final int[] f89677s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private final Long f89678t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private final boolean f89679u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private final boolean f89680v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private final boolean f89681w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private final boolean f89682x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private final boolean f89683y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private final long[] f89684z;

        private static String[] p(p0 p0Var, String str) {
            Object[] objArrG = p0Var.g(str);
            if (objArrG == null) {
                return null;
            }
            String[] strArr = new String[objArrG.length];
            for (int i10 = 0; i10 < objArrG.length; i10++) {
                strArr[i10] = String.valueOf(objArrG[i10]);
            }
            return strArr;
        }

        @androidx.annotation.q0
        public Integer A() {
            return this.f89675q;
        }

        @androidx.annotation.q0
        public String a() {
            return this.f89662d;
        }

        @androidx.annotation.q0
        public String[] b() {
            return this.f89664f;
        }

        @androidx.annotation.q0
        public String c() {
            return this.f89663e;
        }

        @androidx.annotation.q0
        public String d() {
            return this.f89671m;
        }

        @androidx.annotation.q0
        public String e() {
            return this.f89670l;
        }

        @androidx.annotation.q0
        public String f() {
            return this.f89669k;
        }

        public boolean g() {
            return this.f89683y;
        }

        public boolean h() {
            return this.f89681w;
        }

        public boolean i() {
            return this.f89682x;
        }

        @androidx.annotation.q0
        public Long j() {
            return this.f89678t;
        }

        @androidx.annotation.q0
        public String k() {
            return this.f89665g;
        }

        @androidx.annotation.q0
        public Uri l() {
            String str = this.f89666h;
            if (str != null) {
                return Uri.parse(str);
            }
            return null;
        }

        @androidx.annotation.q0
        public int[] m() {
            return this.f89677s;
        }

        @androidx.annotation.q0
        public Uri n() {
            return this.f89672n;
        }

        public boolean o() {
            return this.f89680v;
        }

        @androidx.annotation.q0
        public Integer q() {
            return this.f89676r;
        }

        @androidx.annotation.q0
        public Integer r() {
            return this.f89674p;
        }

        @androidx.annotation.q0
        public String s() {
            return this.f89667i;
        }

        public boolean t() {
            return this.f89679u;
        }

        @androidx.annotation.q0
        public String u() {
            return this.f89668j;
        }

        @androidx.annotation.q0
        public String v() {
            return this.f89673o;
        }

        @androidx.annotation.q0
        public String w() {
            return this.f89659a;
        }

        @androidx.annotation.q0
        public String[] x() {
            return this.f89661c;
        }

        @androidx.annotation.q0
        public String y() {
            return this.f89660b;
        }

        @androidx.annotation.q0
        public long[] z() {
            return this.f89684z;
        }

        private d(p0 p0Var) {
            this.f89659a = p0Var.p("gcm.n.title");
            this.f89660b = p0Var.h("gcm.n.title");
            this.f89661c = p(p0Var, "gcm.n.title");
            this.f89662d = p0Var.p("gcm.n.body");
            this.f89663e = p0Var.h("gcm.n.body");
            this.f89664f = p(p0Var, "gcm.n.body");
            this.f89665g = p0Var.p("gcm.n.icon");
            this.f89667i = p0Var.o();
            this.f89668j = p0Var.p("gcm.n.tag");
            this.f89669k = p0Var.p("gcm.n.color");
            this.f89670l = p0Var.p("gcm.n.click_action");
            this.f89671m = p0Var.p("gcm.n.android_channel_id");
            this.f89672n = p0Var.f();
            this.f89666h = p0Var.p("gcm.n.image");
            this.f89673o = p0Var.p("gcm.n.ticker");
            this.f89674p = p0Var.b("gcm.n.notification_priority");
            this.f89675q = p0Var.b("gcm.n.visibility");
            this.f89676r = p0Var.b("gcm.n.notification_count");
            this.f89679u = p0Var.a("gcm.n.sticky");
            this.f89680v = p0Var.a("gcm.n.local_only");
            this.f89681w = p0Var.a("gcm.n.default_sound");
            this.f89682x = p0Var.a("gcm.n.default_vibrate_timings");
            this.f89683y = p0Var.a("gcm.n.default_light_settings");
            this.f89678t = p0Var.j("gcm.n.event_time");
            this.f89677s = p0Var.e();
            this.f89684z = p0Var.q();
        }
    }

    @SafeParcelable.Constructor
    public RemoteMessage(@SafeParcelable.Param(id = 2) Bundle bundle) {
        this.f89654a = bundle;
    }

    private int b(String str) {
        if ("high".equals(str)) {
            return 1;
        }
        return "normal".equals(str) ? 2 : 0;
    }

    @androidx.annotation.q0
    public d c() {
        if (this.f89656c == null && p0.v(this.f89654a)) {
            this.f89656c = new d(new p0(this.f89654a));
        }
        return this.f89656c;
    }

    void e(Intent intent) {
        intent.putExtras(this.f89654a);
    }

    @KeepForSdk
    public Intent f() {
        Intent intent = new Intent();
        intent.putExtras(this.f89654a);
        return intent;
    }

    @androidx.annotation.q0
    public String getCollapseKey() {
        return this.f89654a.getString("collapse_key");
    }

    @androidx.annotation.o0
    public Map<String, String> getData() {
        if (this.f89655b == null) {
            this.f89655b = e.d.a(this.f89654a);
        }
        return this.f89655b;
    }

    @androidx.annotation.q0
    public String getFrom() {
        return this.f89654a.getString("from");
    }

    @androidx.annotation.q0
    public String getMessageId() {
        String string = this.f89654a.getString("google.message_id");
        return string == null ? this.f89654a.getString("message_id") : string;
    }

    @androidx.annotation.q0
    public String getMessageType() {
        return this.f89654a.getString("message_type");
    }

    public int getOriginalPriority() {
        String string = this.f89654a.getString("google.original_priority");
        if (string == null) {
            string = this.f89654a.getString("google.priority");
        }
        return b(string);
    }

    public int getPriority() {
        String string = this.f89654a.getString("google.delivered_priority");
        if (string == null) {
            if ("1".equals(this.f89654a.getString("google.priority_reduced"))) {
                return 2;
            }
            string = this.f89654a.getString("google.priority");
        }
        return b(string);
    }

    @androidx.annotation.q0
    @ShowFirstParty
    public byte[] getRawData() {
        return this.f89654a.getByteArray("rawData");
    }

    @androidx.annotation.q0
    public String getSenderId() {
        return this.f89654a.getString("google.c.sender.id");
    }

    public long getSentTime() {
        Object obj = this.f89654a.get("google.sent_time");
        if (obj instanceof Long) {
            return ((Long) obj).longValue();
        }
        if (!(obj instanceof String)) {
            return 0L;
        }
        try {
            return Long.parseLong((String) obj);
        } catch (NumberFormatException unused) {
            Objects.toString(obj);
            return 0L;
        }
    }

    @androidx.annotation.q0
    public String getTo() {
        return this.f89654a.getString("google.to");
    }

    public int getTtl() {
        Object obj = this.f89654a.get("google.ttl");
        if (obj instanceof Integer) {
            return ((Integer) obj).intValue();
        }
        if (!(obj instanceof String)) {
            return 0;
        }
        try {
            return Integer.parseInt((String) obj);
        } catch (NumberFormatException unused) {
            Objects.toString(obj);
            return 0;
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@androidx.annotation.o0 Parcel parcel, int i10) {
        y0.c(this, parcel, i10);
    }
}