package com.google.firebase.crashlytics.internal.common;

import androidx.annotation.m1;
import java.io.File;
import java.io.FilenameFilter;
import java.io.IOException;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: CrashlyticsAppQualitySessionsStore.java */
/* JADX INFO: loaded from: classes5.dex */
class n {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f88511d = "aqs.";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final FilenameFilter f88512e = new l();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Comparator<File> f88513f = new m();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.firebase.crashlytics.internal.persistence.g f88514a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @androidx.annotation.q0
    private String f88515b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @androidx.annotation.q0
    private String f88516c = null;

    n(com.google.firebase.crashlytics.internal.persistence.g gVar) {
        this.f88514a = gVar;
    }

    private static void d(com.google.firebase.crashlytics.internal.persistence.g gVar, @androidx.annotation.q0 String str, @androidx.annotation.q0 String str2) {
        if (str == null || str2 == null) {
            return;
        }
        try {
            gVar.r(str, "aqs.".concat(str2)).createNewFile();
        } catch (IOException e10) {
            com.google.firebase.crashlytics.internal.g.f().n("Failed to persist App Quality Sessions session id.", e10);
        }
    }

    @androidx.annotation.q0
    @m1
    static String e(com.google.firebase.crashlytics.internal.persistence.g gVar, @androidx.annotation.o0 String str) {
        List<File> listS = gVar.s(str, f88512e);
        if (!listS.isEmpty()) {
            return ((File) Collections.min(listS, f88513f)).getName().substring(4);
        }
        com.google.firebase.crashlytics.internal.g.f().m("Unable to read App Quality Sessions session id.");
        return null;
    }

    @androidx.annotation.q0
    public synchronized String c(@androidx.annotation.o0 String str) {
        if (Objects.equals(this.f88515b, str)) {
            return this.f88516c;
        }
        return e(this.f88514a, str);
    }

    public synchronized void f(@androidx.annotation.o0 String str) {
        if (!Objects.equals(this.f88516c, str)) {
            d(this.f88514a, this.f88515b, str);
            this.f88516c = str;
        }
    }

    public synchronized void g(@androidx.annotation.q0 String str) {
        if (!Objects.equals(this.f88515b, str)) {
            d(this.f88514a, str, this.f88516c);
            this.f88515b = str;
        }
    }
}