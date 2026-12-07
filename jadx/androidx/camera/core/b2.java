package androidx.camera.core;

import androidx.annotation.c1;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: compiled from: ImageProcessor.java */
/* JADX INFO: loaded from: classes.dex */
public interface b2 {

    /* JADX INFO: compiled from: ImageProcessor.java */
    @androidx.annotation.c1({c1.a.LIBRARY})
    @Retention(RetentionPolicy.SOURCE)
    public @interface a {
    }

    /* JADX INFO: compiled from: ImageProcessor.java */
    public interface b {
        @androidx.annotation.o0
        c2 a();

        int getOutputFormat();
    }

    /* JADX INFO: compiled from: ImageProcessor.java */
    public interface c {
        @androidx.annotation.o0
        c2 a();
    }

    @androidx.annotation.o0
    c a(@androidx.annotation.o0 b bVar) throws ProcessingException;
}