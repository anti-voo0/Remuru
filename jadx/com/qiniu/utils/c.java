package com.qiniu.utils;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Environment;
import java.io.File;

/* JADX INFO: compiled from: FileUri.java */
/* JADX INFO: loaded from: classes5.dex */
public class c {
    private static Uri a(Context context, Uri uri) {
        String path;
        if (uri.toString().startsWith("file")) {
            return uri;
        }
        if ("content".equals(uri.getScheme())) {
            Cursor cursorQuery = context.getContentResolver().query(uri, new String[]{"_data"}, null, null, null);
            cursorQuery.moveToFirst();
            path = cursorQuery.getString(0);
            cursorQuery.close();
        } else {
            path = uri.getPath();
        }
        return Uri.parse("file://" + path);
    }

    public static File b(Context context, Uri uri) {
        return new File(a(context, uri).getPath());
    }

    public static File c(Context context) {
        return Environment.getExternalStorageState().equals("mounted") ? Environment.getExternalStorageDirectory() : context.getCacheDir();
    }
}