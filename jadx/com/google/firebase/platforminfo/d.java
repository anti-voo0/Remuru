package com.google.firebase.platforminfo;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: GlobalLibraryVersionRegistrar.java */
/* JADX INFO: loaded from: classes5.dex */
public class d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile d f90101b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set<f> f90102a = new HashSet();

    d() {
    }

    public static d a() {
        d dVar;
        d dVar2 = f90101b;
        if (dVar2 != null) {
            return dVar2;
        }
        synchronized (d.class) {
            try {
                dVar = f90101b;
                if (dVar == null) {
                    dVar = new d();
                    f90101b = dVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return dVar;
    }

    Set<f> b() {
        Set<f> setUnmodifiableSet;
        synchronized (this.f90102a) {
            setUnmodifiableSet = Collections.unmodifiableSet(this.f90102a);
        }
        return setUnmodifiableSet;
    }

    public void c(String str, String str2) {
        synchronized (this.f90102a) {
            this.f90102a.add(new a(str, str2));
        }
    }
}