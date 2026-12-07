package com.bumptech.glide.provider;

import androidx.annotation.o0;
import com.bumptech.glide.load.ImageHeaderParser;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: ImageHeaderParserRegistry.java */
/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<ImageHeaderParser> f75936a = new ArrayList();

    public synchronized void a(@o0 ImageHeaderParser imageHeaderParser) {
        this.f75936a.add(imageHeaderParser);
    }

    @o0
    public synchronized List<ImageHeaderParser> b() {
        return this.f75936a;
    }
}