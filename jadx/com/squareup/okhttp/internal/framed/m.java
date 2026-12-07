package com.squareup.okhttp.internal.framed;

import java.io.IOException;
import java.util.List;

/* JADX INFO: compiled from: PushObserver.java */
/* JADX INFO: loaded from: classes7.dex */
public interface m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final m f94961a = new a();

    /* JADX INFO: compiled from: PushObserver.java */
    static class a implements m {
        a() {
        }

        @Override // com.squareup.okhttp.internal.framed.m
        public boolean a(int i10, List<f> list) {
            return true;
        }

        @Override // com.squareup.okhttp.internal.framed.m
        public boolean b(int i10, List<f> list, boolean z10) {
            return true;
        }

        @Override // com.squareup.okhttp.internal.framed.m
        public boolean c(int i10, okio.n nVar, int i11, boolean z10) throws IOException {
            nVar.skip(i11);
            return true;
        }

        @Override // com.squareup.okhttp.internal.framed.m
        public void d(int i10, com.squareup.okhttp.internal.framed.a aVar) {
        }
    }

    boolean a(int i10, List<f> list);

    boolean b(int i10, List<f> list, boolean z10);

    boolean c(int i10, okio.n nVar, int i11, boolean z10) throws IOException;

    void d(int i10, com.squareup.okhttp.internal.framed.a aVar);
}