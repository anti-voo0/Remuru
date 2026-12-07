package xa;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Bitmap;
import android.media.ThumbnailUtils;
import java.io.File;

/* JADX INFO: compiled from: SDVideoThumbnailByFile.java */
/* JADX INFO: loaded from: classes7.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f119734a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f119735b;

    public f(Context context, String str) {
        this.f119734a = str;
        this.f119735b = context;
    }

    public byte[] a(int i10) {
        return b(i10, 5);
    }

    @TargetApi(8)
    public byte[] b(int i10, int i11) {
        Bitmap bitmapCreateVideoThumbnail;
        Bitmap bitmapA;
        if (this.f119734a == null || !new File(this.f119734a).exists() || (bitmapCreateVideoThumbnail = ThumbnailUtils.createVideoThumbnail(this.f119734a, 1)) == null || (bitmapA = new com.sand.media.image.b(bitmapCreateVideoThumbnail, i10, i11).a()) == null) {
            return null;
        }
        return com.sand.media.image.a.p(bitmapA, Bitmap.CompressFormat.PNG, 100);
    }

    public byte[] c(int i10) {
        return b(i10, 5);
    }

    public f(Context context, long j10) {
        a aVarCreateById = a.createById(context, j10);
        if (aVarCreateById != null) {
            this.f119734a = aVarCreateById.path;
        }
        this.f119735b = context;
    }
}