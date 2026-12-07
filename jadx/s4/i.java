package s4;

import android.graphics.Bitmap;
import android.media.MediaMetadataRetriever;
import android.os.Build;
import androidx.activity.c1;
import androidx.annotation.x0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: utils.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u001a.\u0010\u0004\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00028\u00000\u0002H\u0080\b¢\u0006\u0004\b\u0004\u0010\u0005\u001a-\u0010\r\u001a\u0004\u0018\u00010\f*\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a=\u0010\u0011\u001a\u0004\u0018\u00010\f*\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0001¢\u0006\u0004\b\u0011\u0010\u0012\u001a%\u0010\u0014\u001a\u0004\u0018\u00010\f*\u00020\u00012\u0006\u0010\u0013\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0001¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"T", "Landroid/media/MediaMetadataRetriever;", "Lkotlin/Function1;", "block", "d", "(Landroid/media/MediaMetadataRetriever;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "", "timeUs", "", "option", "Landroid/graphics/Bitmap$Config;", "config", "Landroid/graphics/Bitmap;", "b", "(Landroid/media/MediaMetadataRetriever;JILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;", "dstWidth", "dstHeight", "c", "(Landroid/media/MediaMetadataRetriever;JIIILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;", "frameIndex", "a", "(Landroid/media/MediaMetadataRetriever;ILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;", "coil-video_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nutils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 utils.kt\ncoil3/video/internal/UtilsKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,53:1\n1#2:54\n*E\n"})
public final class i {
    @m
    @x0(28)
    public static final Bitmap a(@l MediaMetadataRetriever mediaMetadataRetriever, int i10, @l Bitmap.Config config) {
        MediaMetadataRetriever.BitmapParams bitmapParamsA = h.a();
        bitmapParamsA.setPreferredConfig(config);
        Unit unit = Unit.f107790a;
        return mediaMetadataRetriever.getFrameAtIndex(i10, bitmapParamsA);
    }

    @m
    public static final Bitmap b(@l MediaMetadataRetriever mediaMetadataRetriever, long j10, int i10, @l Bitmap.Config config) {
        if (Build.VERSION.SDK_INT < 30) {
            return mediaMetadataRetriever.getFrameAtTime(j10, i10);
        }
        MediaMetadataRetriever.BitmapParams bitmapParamsA = h.a();
        bitmapParamsA.setPreferredConfig(config);
        return mediaMetadataRetriever.getFrameAtTime(j10, i10, bitmapParamsA);
    }

    @m
    @x0(27)
    public static final Bitmap c(@l MediaMetadataRetriever mediaMetadataRetriever, long j10, int i10, int i11, int i12, @l Bitmap.Config config) {
        if (Build.VERSION.SDK_INT < 30) {
            return mediaMetadataRetriever.getScaledFrameAtTime(j10, i10, i11, i12);
        }
        MediaMetadataRetriever.BitmapParams bitmapParamsA = h.a();
        bitmapParamsA.setPreferredConfig(config);
        return mediaMetadataRetriever.getScaledFrameAtTime(j10, i10, i11, i12, bitmapParamsA);
    }

    public static final <T> T d(@l MediaMetadataRetriever mediaMetadataRetriever, @l Function1<? super MediaMetadataRetriever, ? extends T> function1) throws Exception {
        try {
            T t10 = (T) function1.invoke(mediaMetadataRetriever);
            if (Build.VERSION.SDK_INT >= 29) {
                c1.a(mediaMetadataRetriever);
            } else {
                mediaMetadataRetriever.release();
            }
            return t10;
        } catch (Throwable th) {
            if (Build.VERSION.SDK_INT >= 29) {
                c1.a(mediaMetadataRetriever);
            } else {
                mediaMetadataRetriever.release();
            }
            throw th;
        }
    }
}