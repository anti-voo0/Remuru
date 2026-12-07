package com.google.firebase.analytics.connector;

import android.os.Bundle;
import androidx.annotation.e1;
import androidx.annotation.n1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import com.google.android.gms.common.annotation.KeepForSdk;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: com.google.firebase:firebase-measurement-connector@@20.0.1 */
/* JADX INFO: loaded from: classes5.dex */
public interface a {

    /* JADX INFO: renamed from: com.google.firebase.analytics.connector.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: com.google.firebase:firebase-measurement-connector@@20.0.1 */
    @KeepForSdk
    public interface InterfaceC0933a {
        @KeepForSdk
        void a();

        @KeepForSdk
        void b();

        @KeepForSdk
        void c(@o0 Set<String> set);
    }

    /* JADX INFO: compiled from: com.google.firebase:firebase-measurement-connector@@20.0.1 */
    @KeepForSdk
    public interface b {
        @KeepForSdk
        void a(int i10, @q0 Bundle bundle);
    }

    /* JADX INFO: compiled from: com.google.firebase:firebase-measurement-connector@@20.0.1 */
    @KeepForSdk
    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @o0
        @KeepForSdk
        public String f88165a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @o0
        @KeepForSdk
        public String f88166b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @q0
        @KeepForSdk
        public Object f88167c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @q0
        @KeepForSdk
        public String f88168d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @KeepForSdk
        public long f88169e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @q0
        @KeepForSdk
        public String f88170f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @q0
        @KeepForSdk
        public Bundle f88171g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        @q0
        @KeepForSdk
        public String f88172h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        @q0
        @KeepForSdk
        public Bundle f88173i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        @KeepForSdk
        public long f88174j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        @q0
        @KeepForSdk
        public String f88175k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        @q0
        @KeepForSdk
        public Bundle f88176l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        @KeepForSdk
        public long f88177m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        @KeepForSdk
        public boolean f88178n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        @KeepForSdk
        public long f88179o;
    }

    @KeepForSdk
    void a(@o0 String str, @o0 String str2, @q0 Bundle bundle);

    @KeepForSdk
    void b(@o0 String str, @o0 String str2, @o0 Object obj);

    @n1
    @KeepForSdk
    int c(@e1(min = 1) @o0 String str);

    @KeepForSdk
    void clearConditionalUserProperty(@e1(max = 24, min = 1) @o0 String str, @q0 String str2, @q0 Bundle bundle);

    @n1
    @o0
    @KeepForSdk
    List<c> d(@o0 String str, @e1(max = 23, min = 1) @q0 String str2);

    @q0
    @d6.a
    @KeepForSdk
    InterfaceC0933a e(@o0 String str, @o0 b bVar);

    @KeepForSdk
    void f(@o0 c cVar);

    @n1
    @o0
    @KeepForSdk
    Map<String, Object> g(boolean z10);
}