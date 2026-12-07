package com.qiniu.android.storage;

import android.annotation.TargetApi;
import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: UploadSourceUri.java */
/* JADX INFO: loaded from: classes5.dex */
@TargetApi(19)
class e0 extends d0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Exception f94106h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Uri f94107i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private ContentResolver f94108j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f94109k;

    e0(Uri uri, ContentResolver contentResolver) {
        super(null);
        this.f94106h = null;
        this.f94109k = "";
        this.f94107i = uri;
        this.f94108j = contentResolver;
        h();
        p();
    }

    private InputStream n() throws Exception {
        ContentResolver contentResolverO;
        if (this.f94107i == null || (contentResolverO = o()) == null) {
            return null;
        }
        return contentResolverO.openInputStream(this.f94107i);
    }

    private ContentResolver o() {
        ContentResolver contentResolver = this.f94108j;
        if (contentResolver != null) {
            return contentResolver;
        }
        Context contextA = com.qiniu.android.utils.g.a();
        if (contextA != null) {
            this.f94108j = contextA.getContentResolver();
        }
        return this.f94108j;
    }

    private void p() {
        Uri uri = this.f94107i;
        if (uri == null) {
            return;
        }
        if ("file".equals(uri.getScheme())) {
            r();
        } else {
            q();
        }
    }

    private void q() {
        Cursor cursorQuery;
        String string;
        ContentResolver contentResolverO = o();
        if (contentResolverO == null) {
            return;
        }
        try {
            cursorQuery = contentResolverO.query(this.f94107i, null, null, null, null, null);
        } catch (Exception e10) {
            e10.printStackTrace();
            cursorQuery = null;
        }
        Cursor cursor = cursorQuery;
        try {
            if (cursor == null) {
                return;
            }
            try {
                if (cursor.moveToFirst()) {
                    int columnIndex = cursor.getColumnIndex("_data");
                    if (columnIndex > 0 && !cursor.isNull(columnIndex) && (string = cursor.getString(columnIndex)) != null) {
                        File file = new File(string);
                        m(file.length());
                        j(file.getName());
                        this.f94109k = (file.lastModified() / 1000) + "";
                        return;
                    }
                    int columnIndex2 = cursor.getColumnIndex("_size");
                    if (columnIndex2 > 0 && !cursor.isNull(columnIndex2)) {
                        m(cursor.getLong(columnIndex2));
                    }
                    int columnIndex3 = cursor.getColumnIndex("_display_name");
                    if (columnIndex3 > 0 && !cursor.isNull(columnIndex3)) {
                        j(cursor.getString(columnIndex3));
                    }
                    int columnIndex4 = cursor.getColumnIndex("date_modified");
                    if (columnIndex4 > 0 && !cursor.isNull(columnIndex4)) {
                        this.f94109k = cursor.getString(columnIndex4);
                    }
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        } finally {
            cursor.close();
        }
    }

    private void r() {
        if (this.f94107i.getPath() != null) {
            File file = new File(this.f94107i.getPath());
            if (file.exists() && file.isFile()) {
                j(file.getName());
                m(file.length());
                this.f94109k = file.lastModified() + "";
            }
        }
    }

    @Override // com.qiniu.android.storage.d0, com.qiniu.android.storage.b0
    public void a() {
        InputStream inputStreamI = i();
        if (inputStreamI != null) {
            try {
                try {
                    inputStreamI.close();
                } catch (IOException unused) {
                    inputStreamI.close();
                }
            } catch (IOException unused2) {
            }
        }
    }

    @Override // com.qiniu.android.storage.d0, com.qiniu.android.storage.b0
    public boolean b() {
        Uri uri = this.f94107i;
        return (uri == null || com.qiniu.android.utils.w.d(uri.getScheme())) ? false : true;
    }

    @Override // com.qiniu.android.storage.d0, com.qiniu.android.storage.b0
    public String d() {
        return c() + "_" + this.f94109k;
    }

    @Override // com.qiniu.android.storage.d0, com.qiniu.android.storage.b0
    String f() {
        return "Uri";
    }

    @Override // com.qiniu.android.storage.d0, com.qiniu.android.storage.b0
    public byte[] g(int i10, long j10) throws IOException {
        if (this.f94106h == null) {
            return super.g(i10, j10);
        }
        throw new IOException("Uri read data exception: " + this.f94106h, this.f94106h);
    }

    @Override // com.qiniu.android.storage.d0, com.qiniu.android.storage.b0
    public boolean h() {
        super.h();
        a();
        InputStream inputStreamN = null;
        this.f94106h = null;
        try {
            inputStreamN = n();
            l(inputStreamN);
        } catch (Exception e10) {
            this.f94106h = e10;
        }
        return inputStreamN != null;
    }
}