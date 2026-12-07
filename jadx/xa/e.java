package xa;

import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.provider.MediaStore;
import com.sand.common.Res;
import m8.b;

/* JADX INFO: compiled from: SDVideoThumbnail.java */
/* JADX INFO: loaded from: classes7.dex */
public class e {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f119725f = 11;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f119726g = 12;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static byte[] f119727h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static byte[] f119728i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f119729a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f119730b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f119731c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Context f119732d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f119733e;

    public e(Context context, long j10) {
        this.f119733e = false;
        i(context);
        this.f119733e = k(j10);
    }

    private static byte[] b(Context context, int i10) {
        if (i10 == 11) {
            if (f119727h == null) {
                f119727h = Res.Raw.read(context, b.m.f111787c);
            }
            return f119727h;
        }
        if (i10 != 12) {
            return null;
        }
        if (f119728i == null) {
            f119728i = Res.Raw.read(context, b.m.f111788d);
        }
        return f119728i;
    }

    private boolean c() {
        Cursor cursorQuery = this.f119732d.getContentResolver().query(MediaStore.Video.Thumbnails.EXTERNAL_CONTENT_URI, new String[]{"height", "width"}, android.support.v4.media.session.b.a(new StringBuilder("video_id="), this.f119729a, " and kind=1"), null, null);
        if (cursorQuery != null) {
            if (cursorQuery.moveToFirst()) {
                this.f119730b = cursorQuery.getInt(0);
                this.f119731c = cursorQuery.getInt(1);
                return true;
            }
            cursorQuery.close();
        }
        return false;
    }

    public static byte[] d(Context context, int i10, int i11) {
        byte[] bArrH = i10 != 11 ? i10 != 12 ? null : h(context, i11, "_data not like '%/DCIM/%'") : h(context, i11, "_data like '%/DCIM/%'");
        return bArrH == null ? b(context, i10) : bArrH;
    }

    public static byte[] h(Context context, int i10, String str) {
        long j10;
        Cursor cursorQuery = context.getContentResolver().query(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, new String[]{"_id"}, str, null, "date_added desc");
        if (cursorQuery != null) {
            j10 = cursorQuery.moveToFirst() ? cursorQuery.getLong(0) : -1L;
            cursorQuery.close();
        } else {
            j10 = -1;
        }
        if (j10 == -1) {
            return null;
        }
        return new f(context, j10).b(i10, 5);
    }

    public Bitmap a(int i10) {
        if (!this.f119733e) {
            return null;
        }
        return MediaStore.Video.Thumbnails.getThumbnail(this.f119732d.getContentResolver(), this.f119729a, 1, com.sand.media.image.a.i(this.f119731c, this.f119730b, i10));
    }

    public byte[] e(int i10) {
        return f(i10, 5);
    }

    public byte[] f(int i10, int i11) {
        Bitmap bitmapA;
        Bitmap bitmapA2 = a(i10);
        if (bitmapA2 == null || (bitmapA = new com.sand.media.image.b(bitmapA2, i10, i11).a()) == null) {
            return null;
        }
        return com.sand.media.image.a.p(bitmapA, Bitmap.CompressFormat.PNG, 100);
    }

    public byte[] g(int i10) {
        return f(i10, 5);
    }

    public void i(Context context) {
        this.f119732d = context;
    }

    public boolean j(String str) {
        a aVarCreateByPath = a.createByPath(this.f119732d, str);
        if (aVarCreateByPath == null) {
            return false;
        }
        return k(aVarCreateByPath.f119710id);
    }

    public boolean k(long j10) {
        this.f119729a = j10;
        return c();
    }

    public e(Context context, String str) {
        this.f119733e = false;
        i(context);
        this.f119733e = j(str);
    }
}