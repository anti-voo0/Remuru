package com.airbnb.lottie.network;

import androidx.annotation.c1;

/* JADX INFO: compiled from: FileExtension.java */
/* JADX INFO: loaded from: classes3.dex */
@c1({c1.a.LIBRARY})
public enum c {
    JSON(".json"),
    ZIP(".zip");

    public final String extension;

    c(String str) {
        this.extension = str;
    }

    public String b() {
        return ".temp" + this.extension;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.extension;
    }
}