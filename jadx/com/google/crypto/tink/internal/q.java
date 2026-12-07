package com.google.crypto.tink.internal;

import com.google.crypto.tink.a1;
import com.google.crypto.tink.x0;

/* JADX INFO: compiled from: KeysetHandleInterface.java */
/* JADX INFO: loaded from: classes5.dex */
public interface q {

    /* JADX INFO: compiled from: KeysetHandleInterface.java */
    public interface a {
        boolean a();

        int getId();

        x0 getKey();

        a1 getStatus();
    }

    a a(int i10);

    a b();

    int size();
}