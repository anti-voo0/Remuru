package com.airbnb.lottie.model;

import androidx.annotation.c1;
import androidx.compose.foundation.text.modifiers.k0;
import com.airbnb.lottie.model.content.p;
import java.util.List;

/* JADX INFO: compiled from: FontCharacter.java */
/* JADX INFO: loaded from: classes3.dex */
@c1({c1.a.LIBRARY})
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<p> f70522a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final char f70523b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final double f70524c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final double f70525d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f70526e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f70527f;

    public d(List<p> list, char c10, double d10, double d11, String str, String str2) {
        this.f70522a = list;
        this.f70523b = c10;
        this.f70524c = d10;
        this.f70525d = d11;
        this.f70526e = str;
        this.f70527f = str2;
    }

    public static int c(char c10, String str, String str2) {
        return str2.hashCode() + k0.a(str, c10 * 31, 31);
    }

    public List<p> a() {
        return this.f70522a;
    }

    public double b() {
        return this.f70525d;
    }

    public int hashCode() {
        return c(this.f70523b, this.f70527f, this.f70526e);
    }
}