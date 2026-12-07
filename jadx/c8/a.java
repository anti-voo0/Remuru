package c8;

import android.graphics.Bitmap;
import com.nostra13.universalimageloader.utils.c;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: DiskCache.java */
/* JADX INFO: loaded from: classes5.dex */
public interface a {
    File b();

    boolean c(String str, Bitmap bitmap) throws IOException;

    void clear();

    void close();

    boolean d(String str, InputStream inputStream, c.a aVar) throws IOException;

    File get(String str);

    boolean remove(String str);
}