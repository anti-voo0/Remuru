package androidx.camera.core.internal.utils;

import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.camera.core.j2;

/* JADX INFO: compiled from: VideoUtil.java */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f5077a = "VideoUtil";

    private e() {
    }

    @q0
    public static String a(@o0 ContentResolver contentResolver, @o0 Uri uri) {
        Uri uri2;
        Cursor cursorQuery = null;
        try {
            try {
                uri2 = uri;
                try {
                    cursorQuery = contentResolver.query(uri2, new String[]{"_data"}, null, null, null);
                    cursorQuery.getClass();
                    int columnIndexOrThrow = cursorQuery.getColumnIndexOrThrow("_data");
                    cursorQuery.moveToFirst();
                    String string = cursorQuery.getString(columnIndexOrThrow);
                    cursorQuery.close();
                    return string;
                } catch (RuntimeException e10) {
                    e = e10;
                    j2.c("VideoUtil", String.format("Failed in getting absolute path for Uri %s with Exception %s", uri2.toString(), e.toString()));
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    return "";
                }
            } catch (RuntimeException e11) {
                e = e11;
                uri2 = uri;
            }
        } finally {
        }
    }
}