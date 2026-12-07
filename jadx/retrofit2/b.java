package retrofit2;

import java.io.IOException;
import okhttp3.d0;

/* JADX INFO: compiled from: Call.java */
/* JADX INFO: loaded from: classes8.dex */
public interface b<T> extends Cloneable {
    s<T> F() throws IOException;

    void V2(d<T> dVar);

    void cancel();

    /* JADX INFO: renamed from: clone */
    b<T> mo24clone();

    boolean g1();

    boolean y1();

    d0 z();
}