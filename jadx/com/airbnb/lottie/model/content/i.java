package com.airbnb.lottie.model.content;

import androidx.annotation.q0;
import com.airbnb.lottie.w0;

/* JADX INFO: compiled from: MergePaths.java */
/* JADX INFO: loaded from: classes3.dex */
public class i implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f70462a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f70463b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f70464c;

    /* JADX INFO: compiled from: MergePaths.java */
    public enum a {
        MERGE,
        ADD,
        SUBTRACT,
        INTERSECT,
        EXCLUDE_INTERSECTIONS;

        public static a b(int i10) {
            return i10 != 1 ? i10 != 2 ? i10 != 3 ? i10 != 4 ? i10 != 5 ? MERGE : EXCLUDE_INTERSECTIONS : INTERSECT : SUBTRACT : ADD : MERGE;
        }
    }

    public i(String str, a aVar, boolean z10) {
        this.f70462a = str;
        this.f70463b = aVar;
        this.f70464c = z10;
    }

    @Override // com.airbnb.lottie.model.content.c
    @q0
    public com.airbnb.lottie.animation.content.c a(w0 w0Var, com.airbnb.lottie.k kVar, com.airbnb.lottie.model.layer.b bVar) {
        if (w0Var.K()) {
            return new com.airbnb.lottie.animation.content.l(this);
        }
        com.airbnb.lottie.utils.d.e("Animation contains merge paths but they are disabled.");
        return null;
    }

    public a b() {
        return this.f70463b;
    }

    public String c() {
        return this.f70462a;
    }

    public boolean d() {
        return this.f70464c;
    }

    public String toString() {
        return "MergePaths{mode=" + this.f70463b + '}';
    }
}