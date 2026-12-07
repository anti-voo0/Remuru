package com.google.android.datatransport.runtime.firebase.transport;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import m6.a;

/* JADX INFO: compiled from: LogSourceMetrics.java */
/* JADX INFO: loaded from: classes3.dex */
public final class d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final d f77517c = new a().b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f77518a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<c> f77519b;

    /* JADX INFO: compiled from: LogSourceMetrics.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f77520a = "";

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private List<c> f77521b = new ArrayList();

        a() {
        }

        public a a(c cVar) {
            this.f77521b.add(cVar);
            return this;
        }

        public d b() {
            return new d(this.f77520a, Collections.unmodifiableList(this.f77521b));
        }

        public a c(List<c> list) {
            this.f77521b = list;
            return this;
        }

        public a d(String str) {
            this.f77520a = str;
            return this;
        }
    }

    d(String str, List<c> list) {
        this.f77518a = str;
        this.f77519b = list;
    }

    public static d a() {
        return f77517c;
    }

    public static a d() {
        return new a();
    }

    @com.google.firebase.encoders.proto.d(tag = 2)
    @a.InterfaceC1212a(name = "logEventDropped")
    public List<c> b() {
        return this.f77519b;
    }

    @com.google.firebase.encoders.proto.d(tag = 1)
    public String c() {
        return this.f77518a;
    }
}