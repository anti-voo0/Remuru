package n8;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import qd.l;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: VideoCodecs.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, d2 = {"Ln8/a;", "", "", "codecName", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "VIDEO_CODEC_VP8", "VIDEO_CODEC_VP9", "VIDEO_CODEC_H264", "VIDEO_CODEC_H264_BASELINE", "VIDEO_CODEC_H264_HIGH", "VIDEO_CODEC_AV1", "libjingle_peerconnection_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ a[] $VALUES;

    @l
    private final String codecName;
    public static final a VIDEO_CODEC_VP8 = new a("VIDEO_CODEC_VP8", 0, "VP8");
    public static final a VIDEO_CODEC_VP9 = new a("VIDEO_CODEC_VP9", 1, "VP9");
    public static final a VIDEO_CODEC_H264 = new a("VIDEO_CODEC_H264", 2, "H264");
    public static final a VIDEO_CODEC_H264_BASELINE = new a("VIDEO_CODEC_H264_BASELINE", 3, "H264 Baseline");
    public static final a VIDEO_CODEC_H264_HIGH = new a("VIDEO_CODEC_H264_HIGH", 4, "H264 High");
    public static final a VIDEO_CODEC_AV1 = new a("VIDEO_CODEC_AV1", 5, "AV1");

    static {
        a[] aVarArrA = a();
        $VALUES = aVarArrA;
        $ENTRIES = EnumEntriesKt.c(aVarArrA);
    }

    private a(String str, int i10, String str2) {
        this.codecName = str2;
    }

    private static final /* synthetic */ a[] a() {
        return new a[]{VIDEO_CODEC_VP8, VIDEO_CODEC_VP9, VIDEO_CODEC_H264, VIDEO_CODEC_H264_BASELINE, VIDEO_CODEC_H264_HIGH, VIDEO_CODEC_AV1};
    }

    @l
    public static EnumEntries<a> c() {
        return $ENTRIES;
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) $VALUES.clone();
    }

    @l
    public final String b() {
        return this.codecName;
    }
}