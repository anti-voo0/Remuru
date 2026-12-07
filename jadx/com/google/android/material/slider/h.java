package com.google.android.material.slider;

import androidx.annotation.o0;
import java.util.Locale;

/* JADX INFO: compiled from: BasicLabelFormatter.java */
/* JADX INFO: loaded from: classes4.dex */
public final class h implements i {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final long f80875e = 1000000000000L;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f80876f = 1000000000;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f80877g = 1000000;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f80878h = 1000;

    @Override // com.google.android.material.slider.i
    @o0
    public String a(float f10) {
        return f10 >= 1.0E12f ? String.format(Locale.US, "%.1fT", Float.valueOf(f10 / 1.0E12f)) : f10 >= 1.0E9f ? String.format(Locale.US, "%.1fB", Float.valueOf(f10 / 1.0E9f)) : f10 >= 1000000.0f ? String.format(Locale.US, "%.1fM", Float.valueOf(f10 / 1000000.0f)) : f10 >= 1000.0f ? String.format(Locale.US, "%.1fK", Float.valueOf(f10 / 1000.0f)) : String.format(Locale.US, "%.0f", Float.valueOf(f10));
    }
}