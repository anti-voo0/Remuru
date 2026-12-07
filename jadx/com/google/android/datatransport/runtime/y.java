package com.google.android.datatransport.runtime;

import android.content.Context;
import f5.c;
import java.io.Closeable;
import java.io.IOException;

/* JADX INFO: compiled from: TransportRuntimeComponent.java */
/* JADX INFO: loaded from: classes3.dex */
@f5.c(modules = {com.google.android.datatransport.runtime.backends.f.class, com.google.android.datatransport.runtime.scheduling.persistence.f.class, l.class, com.google.android.datatransport.runtime.scheduling.h.class, com.google.android.datatransport.runtime.scheduling.f.class, com.google.android.datatransport.runtime.time.d.class})
@wb.f
abstract class y implements Closeable, AutoCloseable {

    /* JADX INFO: compiled from: TransportRuntimeComponent.java */
    @c.a
    interface a {
        @f5.b
        a a(Context context);

        y build();
    }

    y() {
    }

    abstract com.google.android.datatransport.runtime.scheduling.persistence.d a();

    abstract x b();

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        a().close();
    }
}