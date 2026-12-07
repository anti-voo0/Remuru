package com.google.firebase.platforminfo;

import androidx.annotation.q0;
import kotlin.KotlinVersion;

/* JADX INFO: compiled from: KotlinDetector.java */
/* JADX INFO: loaded from: classes5.dex */
public final class e {
    private e() {
    }

    @q0
    public static String a() {
        try {
            return KotlinVersion.f107734g.toString();
        } catch (NoClassDefFoundError unused) {
            return null;
        }
    }
}