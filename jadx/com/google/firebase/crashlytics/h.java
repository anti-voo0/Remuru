package com.google.firebase.crashlytics;

import androidx.annotation.o0;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: CustomKeysAndValues.java */
/* JADX INFO: loaded from: classes5.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Map<String, String> f88391a;

    /* JADX INFO: compiled from: CustomKeysAndValues.java */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Map<String, String> f88392a = new HashMap();

        @o0
        public h b() {
            return new h(this);
        }

        @o0
        public a c(@o0 String str, boolean z10) {
            this.f88392a.put(str, Boolean.toString(z10));
            return this;
        }

        @o0
        public a d(@o0 String str, double d10) {
            this.f88392a.put(str, Double.toString(d10));
            return this;
        }

        @o0
        public a e(@o0 String str, float f10) {
            this.f88392a.put(str, Float.toString(f10));
            return this;
        }

        @o0
        public a f(@o0 String str, int i10) {
            this.f88392a.put(str, Integer.toString(i10));
            return this;
        }

        @o0
        public a g(@o0 String str, long j10) {
            this.f88392a.put(str, Long.toString(j10));
            return this;
        }

        @o0
        public a h(@o0 String str, @o0 String str2) {
            this.f88392a.put(str, str2);
            return this;
        }
    }

    h(@o0 a aVar) {
        this.f88391a = aVar.f88392a;
    }
}