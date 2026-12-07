package com.nostra13.universalimageloader.core.download;

import android.annotation.TargetApi;
import android.content.ContentResolver;
import android.content.Context;
import android.graphics.Bitmap;
import android.media.ThumbnailUtils;
import android.net.Uri;
import android.provider.ContactsContract;
import android.provider.MediaStore;
import android.webkit.MimeTypeMap;
import com.nostra13.universalimageloader.core.download.b;
import com.nostra13.universalimageloader.utils.c;
import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;

/* JADX INFO: compiled from: BaseImageDownloader.java */
/* JADX INFO: loaded from: classes5.dex */
public class a implements b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f93244d = 5000;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f93245e = 20000;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected static final int f93246f = 32768;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected static final int f93248h = 5;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final Context f93251a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final int f93252b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final int f93253c;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected static final String f93247g = "@#&=*+-_.,:!?()/~'%";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected static final String f93249i = "content://com.android.contacts/";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String f93250j = "UIL doesn't support scheme(protocol) by default [%s]. You should implement this support yourself (BaseImageDownloader.getStreamFromOtherSource(...))";

    /* JADX INFO: renamed from: com.nostra13.universalimageloader.core.download.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BaseImageDownloader.java */
    static /* synthetic */ class C0996a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f93254a;

        static {
            int[] iArr = new int[b.a.values().length];
            f93254a = iArr;
            try {
                iArr[b.a.HTTP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f93254a[b.a.HTTPS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f93254a[b.a.FILE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f93254a[b.a.CONTENT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f93254a[b.a.ASSETS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f93254a[b.a.DRAWABLE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f93254a[b.a.UNKNOWN.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public a(Context context) {
        this(context, 5000, 20000);
    }

    @TargetApi(8)
    private InputStream j(String str) {
        Bitmap bitmapCreateVideoThumbnail = ThumbnailUtils.createVideoThumbnail(str, 2);
        if (bitmapCreateVideoThumbnail == null) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmapCreateVideoThumbnail.compress(Bitmap.CompressFormat.PNG, 0, byteArrayOutputStream);
        return new ByteArrayInputStream(byteArrayOutputStream.toByteArray());
    }

    private boolean k(Uri uri) {
        String type = this.f93251a.getContentResolver().getType(uri);
        return type != null && type.startsWith("video/");
    }

    private boolean l(String str) {
        String mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(MimeTypeMap.getFileExtensionFromUrl(str));
        return mimeTypeFromExtension != null && mimeTypeFromExtension.startsWith("video/");
    }

    @Override // com.nostra13.universalimageloader.core.download.b
    public InputStream a(String str, Object obj) throws IOException {
        switch (C0996a.f93254a[b.a.c(str).ordinal()]) {
            case 1:
            case 2:
                return h(str, obj);
            case 3:
                return g(str, obj);
            case 4:
                return e(str, obj);
            case 5:
                return d(str, obj);
            case 6:
                return f(str, obj);
            default:
                i(str, obj);
                throw null;
        }
    }

    protected HttpURLConnection b(String str, Object obj) throws IOException {
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(Uri.encode(str, "@#&=*+-_.,:!?()/~'%")).openConnection();
        httpURLConnection.setConnectTimeout(this.f93252b);
        httpURLConnection.setReadTimeout(this.f93253c);
        return httpURLConnection;
    }

    @TargetApi(14)
    protected InputStream c(Uri uri) {
        return ContactsContract.Contacts.openContactPhotoInputStream(this.f93251a.getContentResolver(), uri, true);
    }

    protected InputStream d(String str, Object obj) throws IOException {
        return this.f93251a.getAssets().open(b.a.ASSETS.b(str));
    }

    protected InputStream e(String str, Object obj) throws FileNotFoundException {
        ContentResolver contentResolver = this.f93251a.getContentResolver();
        Uri uri = Uri.parse(str);
        if (k(uri)) {
            Bitmap thumbnail = MediaStore.Video.Thumbnails.getThumbnail(contentResolver, Long.valueOf(uri.getLastPathSegment()).longValue(), 1, null);
            if (thumbnail != null) {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                thumbnail.compress(Bitmap.CompressFormat.PNG, 0, byteArrayOutputStream);
                return new ByteArrayInputStream(byteArrayOutputStream.toByteArray());
            }
        } else if (str.startsWith("content://com.android.contacts/")) {
            return c(uri);
        }
        return contentResolver.openInputStream(uri);
    }

    protected InputStream f(String str, Object obj) {
        return this.f93251a.getResources().openRawResource(Integer.parseInt(b.a.DRAWABLE.b(str)));
    }

    protected InputStream g(String str, Object obj) throws IOException {
        String strB = b.a.FILE.b(str);
        return l(str) ? j(strB) : new com.nostra13.universalimageloader.core.assist.a(new BufferedInputStream(new FileInputStream(strB), 32768), (int) new File(strB).length());
    }

    protected InputStream h(String str, Object obj) throws IOException {
        HttpURLConnection httpURLConnectionB = b(str, obj);
        for (int i10 = 0; httpURLConnectionB.getResponseCode() / 100 == 3 && i10 < 5; i10++) {
            httpURLConnectionB = b(httpURLConnectionB.getHeaderField("Location"), obj);
        }
        try {
            InputStream inputStream = httpURLConnectionB.getInputStream();
            if (m(httpURLConnectionB)) {
                return new com.nostra13.universalimageloader.core.assist.a(new BufferedInputStream(inputStream, 32768), httpURLConnectionB.getContentLength());
            }
            c.a(inputStream);
            throw new IOException("Image request failed with response code " + httpURLConnectionB.getResponseCode());
        } catch (IOException e10) {
            c.d(httpURLConnectionB.getErrorStream());
            throw e10;
        }
    }

    protected InputStream i(String str, Object obj) throws IOException {
        throw new UnsupportedOperationException(String.format("UIL doesn't support scheme(protocol) by default [%s]. You should implement this support yourself (BaseImageDownloader.getStreamFromOtherSource(...))", str));
    }

    protected boolean m(HttpURLConnection httpURLConnection) throws IOException {
        return httpURLConnection.getResponseCode() == 200;
    }

    public a(Context context, int i10, int i11) {
        this.f93251a = context.getApplicationContext();
        this.f93252b = i10;
        this.f93253c = i11;
    }
}