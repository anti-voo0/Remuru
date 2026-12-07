package a9;

import androidx.compose.animation.core.r1;
import androidx.compose.animation.y2;
import androidx.compose.foundation.h4;
import androidx.compose.runtime.internal.y0;
import androidx.compose.runtime.snapshots.p0;
import androidx.constraintlayout.core.dsl.p;
import androidx.media3.exoplayer.audio.t0;
import androidx.room.c1;
import androidx.room.w;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: FileMessage.kt */
/* JADX INFO: loaded from: classes6.dex */
@w(tableName = "file_messages")
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u0006\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\bY\b\u0087\b\u0018\u00002\u00020\u0001Bé\u0002\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u001b\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010 \u001a\u00020\u001f\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\"\u001a\u00020\u001f\u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010$\u001a\u00020\u0002\u0012\b\b\u0002\u0010%\u001a\u00020\u0002¢\u0006\u0004\b&\u0010'J\r\u0010(\u001a\u00020\u0005¢\u0006\u0004\b(\u0010)J\r\u0010*\u001a\u00020\u001b¢\u0006\u0004\b*\u0010+J\u0010\u0010,\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b,\u0010-J\u0010\u0010.\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b.\u0010-J\u0012\u0010/\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b/\u0010)J\u0012\u00100\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b0\u0010)J\u0012\u00101\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b1\u0010)J\u0012\u00102\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b2\u00103J\u0012\u00104\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b4\u0010)J\u0012\u00105\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b5\u0010)J\u0012\u00106\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b6\u0010)J\u0012\u00107\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b7\u0010)J\u0012\u00108\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b8\u0010)J\u0012\u00109\u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0004\b9\u0010:J\u0012\u0010;\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b;\u00103J\u0012\u0010<\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b<\u00103J\u0012\u0010=\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b=\u0010)J\u0012\u0010>\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b>\u00103J\u0012\u0010?\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b?\u00103J\u0010\u0010@\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b@\u0010-J\u0010\u0010A\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\bA\u0010-J\u0012\u0010B\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\bB\u0010)J\u0012\u0010C\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bC\u00103J\u0012\u0010D\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\bD\u0010)J\u0010\u0010E\u001a\u00020\u001bHÆ\u0003¢\u0006\u0004\bE\u0010+J\u0012\u0010F\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\bF\u0010)J\u0012\u0010G\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\bG\u0010)J\u0010\u0010H\u001a\u00020\u001fHÆ\u0003¢\u0006\u0004\bH\u0010IJ\u0012\u0010J\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\bJ\u0010)J\u0010\u0010K\u001a\u00020\u001fHÆ\u0003¢\u0006\u0004\bK\u0010IJ\u0012\u0010L\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\bL\u0010)J\u0010\u0010M\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\bM\u0010-J\u0010\u0010N\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\bN\u0010-Jò\u0002\u0010O\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0016\u001a\u00020\u00022\b\b\u0002\u0010\u0017\u001a\u00020\u00022\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u001c\u001a\u00020\u001b2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010 \u001a\u00020\u001f2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\"\u001a\u00020\u001f2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010$\u001a\u00020\u00022\b\b\u0002\u0010%\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\bO\u0010PJ\u0010\u0010Q\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\bQ\u0010)J\u0010\u0010R\u001a\u00020\u001fHÖ\u0001¢\u0006\u0004\bR\u0010IJ\u001a\u0010T\u001a\u00020\u001b2\b\u0010S\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\bT\u0010UR\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b,\u0010V\u001a\u0004\bW\u0010-R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b7\u0010V\u001a\u0004\bX\u0010-R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b8\u0010Y\u001a\u0004\bZ\u0010)R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b9\u0010Y\u001a\u0004\b[\u0010)R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b;\u0010Y\u001a\u0004\b\\\u0010)R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b<\u0010]\u001a\u0004\b^\u00103R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b=\u0010Y\u001a\u0004\b_\u0010)R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b>\u0010Y\u001a\u0004\b`\u0010)R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b?\u0010Y\u001a\u0004\ba\u0010)R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b@\u0010Y\u001a\u0004\bb\u0010)R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\bA\u0010Y\u001a\u0004\bc\u0010)R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b.\u0010d\u001a\u0004\be\u0010:R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bB\u0010]\u001a\u0004\bf\u00103R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bC\u0010]\u001a\u0004\bg\u00103R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\bD\u0010Y\u001a\u0004\bh\u0010)R\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bE\u0010]\u001a\u0004\bi\u00103R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bF\u0010]\u001a\u0004\bj\u00103R\u0017\u0010\u0016\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bG\u0010V\u001a\u0004\bk\u0010-R\u0017\u0010\u0017\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bH\u0010V\u001a\u0004\bV\u0010-R\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\bJ\u0010Y\u001a\u0004\bl\u0010)R\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bK\u0010]\u001a\u0004\bm\u00103R\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\bL\u0010Y\u001a\u0004\bn\u0010)R\u0017\u0010\u001c\u001a\u00020\u001b8\u0006¢\u0006\f\n\u0004\b/\u0010l\u001a\u0004\bo\u0010+R\u0019\u0010\u001d\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\bM\u0010Y\u001a\u0004\bp\u0010)R\u0019\u0010\u001e\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\bN\u0010Y\u001a\u0004\bq\u0010)R\u0017\u0010 \u001a\u00020\u001f8\u0006¢\u0006\f\n\u0004\b0\u0010e\u001a\u0004\br\u0010IR\u0019\u0010!\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b1\u0010Y\u001a\u0004\bs\u0010)R\u0017\u0010\"\u001a\u00020\u001f8\u0006¢\u0006\f\n\u0004\b2\u0010e\u001a\u0004\bt\u0010IR\u0019\u0010#\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b4\u0010Y\u001a\u0004\bu\u0010)R\u0017\u0010$\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b5\u0010V\u001a\u0004\bv\u0010-R\u0017\u0010%\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b6\u0010V\u001a\u0004\bw\u0010-¨\u0006x"}, d2 = {"La9/b;", "", "", "id", "messageId", "", "type", "fileName", "fileHash", "fileSize", "fileKey", "path", "uri", "tmpPathForUri", "downloadUrl", "", "duration", "imageWidth", "imageHeight", "thumbnailUrl", "thumbnailWidth", "thumbnailHeight", "urlExpire", "fileExpire", "thumbnailHash", "thumbnailSize", "thumbnailName", "", "isVoicePlayed", "imagePath", "thumbnailPath", "", "originalEncryptType", "originalEncryptKey", "thumbnailEncryptType", "thumbnailEncryptKey", "thumbnailUrlExpire", "thumbnailFileExpire", "<init>", "(JJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;JJLjava/lang/String;Ljava/lang/Long;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;ILjava/lang/String;ILjava/lang/String;JJ)V", "n0", "()Ljava/lang/String;", "l0", "()Z", "a", "()J", "l", "w", "z", "A", "B", "()Ljava/lang/Long;", "C", "D", "E", "b", "c", "d", "()Ljava/lang/Double;", "e", "f", "g", "h", "i", "j", "k", "m", "n", "o", "p", "q", "r", "s", "()I", "t", "u", "v", "x", "y", "F", "(JJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;JJLjava/lang/String;Ljava/lang/Long;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;ILjava/lang/String;ILjava/lang/String;JJ)La9/b;", "toString", "hashCode", "other", "equals", "(Ljava/lang/Object;)Z", "J", "O", "S", "Ljava/lang/String;", "i0", "M", "K", "Ljava/lang/Long;", "N", "L", "V", "j0", "h0", "H", "Ljava/lang/Double;", "I", "R", "P", "e0", "g0", "a0", "k0", "Z", "d0", "b0", "m0", "Q", "c0", "U", "T", "X", "W", "f0", "Y", "common_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@y0(parameters = 1)
public final class b {
    public static final int F = 0;

    @m
    private final String A;
    private final int B;

    @m
    private final String C;
    private final long D;
    private final long E;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @c1(autoGenerate = true)
    private final long f66a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f67b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @m
    private final String f68c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @m
    private final String f69d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @m
    private final String f70e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @m
    private final Long f71f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @m
    private final String f72g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @m
    private final String f73h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @m
    private final String f74i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @m
    private final String f75j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @m
    private final String f76k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @m
    private final Double f77l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @m
    private final Long f78m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @m
    private final Long f79n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @m
    private final String f80o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @m
    private final Long f81p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @m
    private final Long f82q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final long f83r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final long f84s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @m
    private final String f85t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @m
    private final Long f86u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @m
    private final String f87v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final boolean f88w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @m
    private final String f89x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @m
    private final String f90y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final int f91z;

    public b() {
        this(0L, 0L, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0L, 0L, null, null, null, false, null, null, 0, null, 0, null, 0L, 0L, Integer.MAX_VALUE, null);
    }

    public static b G(b bVar, long j10, long j11, String str, String str2, String str3, Long l10, String str4, String str5, String str6, String str7, String str8, Double d10, Long l11, Long l12, String str9, Long l13, Long l14, long j12, long j13, String str10, Long l15, String str11, boolean z10, String str12, String str13, int i10, String str14, int i11, String str15, long j14, long j15, int i12, Object obj) {
        long j16 = (i12 & 1) != 0 ? bVar.f66a : j10;
        long j17 = (i12 & 2) != 0 ? bVar.f67b : j11;
        String str16 = (i12 & 4) != 0 ? bVar.f68c : str;
        String str17 = (i12 & 8) != 0 ? bVar.f69d : str2;
        String str18 = (i12 & 16) != 0 ? bVar.f70e : str3;
        Long l16 = (i12 & 32) != 0 ? bVar.f71f : l10;
        String str19 = (i12 & 64) != 0 ? bVar.f72g : str4;
        String str20 = (i12 & 128) != 0 ? bVar.f73h : str5;
        String str21 = (i12 & 256) != 0 ? bVar.f74i : str6;
        String str22 = (i12 & 512) != 0 ? bVar.f75j : str7;
        String str23 = (i12 & 1024) != 0 ? bVar.f76k : str8;
        Double d11 = (i12 & 2048) != 0 ? bVar.f77l : d10;
        long j18 = j16;
        Long l17 = (i12 & 4096) != 0 ? bVar.f78m : l11;
        Long l18 = (i12 & 8192) != 0 ? bVar.f79n : l12;
        Long l19 = l17;
        String str24 = (i12 & 16384) != 0 ? bVar.f80o : str9;
        Long l20 = (i12 & 32768) != 0 ? bVar.f81p : l13;
        Long l21 = (i12 & 65536) != 0 ? bVar.f82q : l14;
        String str25 = str24;
        long j19 = (i12 & 131072) != 0 ? bVar.f83r : j12;
        long j20 = (i12 & 262144) != 0 ? bVar.f84s : j13;
        String str26 = (i12 & 524288) != 0 ? bVar.f85t : str10;
        Long l22 = (i12 & 1048576) != 0 ? bVar.f86u : l15;
        String str27 = str26;
        String str28 = (i12 & 2097152) != 0 ? bVar.f87v : str11;
        boolean z11 = (i12 & 4194304) != 0 ? bVar.f88w : z10;
        String str29 = (i12 & 8388608) != 0 ? bVar.f89x : str12;
        String str30 = (i12 & 16777216) != 0 ? bVar.f90y : str13;
        int i13 = (i12 & androidx.compose.runtime.composer.linkbuffer.f.f30044c) != 0 ? bVar.f91z : i10;
        String str31 = (i12 & 67108864) != 0 ? bVar.A : str14;
        int i14 = (i12 & 134217728) != 0 ? bVar.B : i11;
        String str32 = (i12 & 268435456) != 0 ? bVar.C : str15;
        Long l23 = l22;
        long j21 = (i12 & 536870912) != 0 ? bVar.D : j14;
        long j22 = (i12 & 1073741824) != 0 ? bVar.E : j15;
        bVar.getClass();
        return new b(j18, j17, str16, str17, str18, l16, str19, str20, str21, str22, str23, d11, l19, l18, str25, l20, l21, j19, j20, str27, l23, str28, z11, str29, str30, i13, str31, i14, str32, j21, j22);
    }

    @m
    public final String A() {
        return this.f70e;
    }

    @m
    public final Long B() {
        return this.f71f;
    }

    @m
    public final String C() {
        return this.f72g;
    }

    @m
    public final String D() {
        return this.f73h;
    }

    @m
    public final String E() {
        return this.f74i;
    }

    @l
    public final b F(long j10, long j11, @m String str, @m String str2, @m String str3, @m Long l10, @m String str4, @m String str5, @m String str6, @m String str7, @m String str8, @m Double d10, @m Long l11, @m Long l12, @m String str9, @m Long l13, @m Long l14, long j12, long j13, @m String str10, @m Long l15, @m String str11, boolean z10, @m String str12, @m String str13, int i10, @m String str14, int i11, @m String str15, long j14, long j15) {
        return new b(j10, j11, str, str2, str3, l10, str4, str5, str6, str7, str8, d10, l11, l12, str9, l13, l14, j12, j13, str10, l15, str11, z10, str12, str13, i10, str14, i11, str15, j14, j15);
    }

    @m
    public final String H() {
        return this.f76k;
    }

    @m
    public final Double I() {
        return this.f77l;
    }

    public final long J() {
        return this.f84s;
    }

    @m
    public final String K() {
        return this.f70e;
    }

    @m
    public final String L() {
        return this.f72g;
    }

    @m
    public final String M() {
        return this.f69d;
    }

    @m
    public final Long N() {
        return this.f71f;
    }

    public final long O() {
        return this.f66a;
    }

    @m
    public final Long P() {
        return this.f79n;
    }

    @m
    public final String Q() {
        return this.f89x;
    }

    @m
    public final Long R() {
        return this.f78m;
    }

    public final long S() {
        return this.f67b;
    }

    @m
    public final String T() {
        return this.A;
    }

    public final int U() {
        return this.f91z;
    }

    @m
    public final String V() {
        return this.f73h;
    }

    @m
    public final String W() {
        return this.C;
    }

    public final int X() {
        return this.B;
    }

    public final long Y() {
        return this.E;
    }

    @m
    public final String Z() {
        return this.f85t;
    }

    public final long a() {
        return this.f66a;
    }

    @m
    public final Long a0() {
        return this.f82q;
    }

    @m
    public final String b() {
        return this.f75j;
    }

    @m
    public final String b0() {
        return this.f87v;
    }

    @m
    public final String c() {
        return this.f76k;
    }

    @m
    public final String c0() {
        return this.f90y;
    }

    @m
    public final Double d() {
        return this.f77l;
    }

    @m
    public final Long d0() {
        return this.f86u;
    }

    @m
    public final Long e() {
        return this.f78m;
    }

    @m
    public final String e0() {
        return this.f80o;
    }

    public boolean equals(@m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f66a == bVar.f66a && this.f67b == bVar.f67b && Intrinsics.g(this.f68c, bVar.f68c) && Intrinsics.g(this.f69d, bVar.f69d) && Intrinsics.g(this.f70e, bVar.f70e) && Intrinsics.g(this.f71f, bVar.f71f) && Intrinsics.g(this.f72g, bVar.f72g) && Intrinsics.g(this.f73h, bVar.f73h) && Intrinsics.g(this.f74i, bVar.f74i) && Intrinsics.g(this.f75j, bVar.f75j) && Intrinsics.g(this.f76k, bVar.f76k) && Intrinsics.g(this.f77l, bVar.f77l) && Intrinsics.g(this.f78m, bVar.f78m) && Intrinsics.g(this.f79n, bVar.f79n) && Intrinsics.g(this.f80o, bVar.f80o) && Intrinsics.g(this.f81p, bVar.f81p) && Intrinsics.g(this.f82q, bVar.f82q) && this.f83r == bVar.f83r && this.f84s == bVar.f84s && Intrinsics.g(this.f85t, bVar.f85t) && Intrinsics.g(this.f86u, bVar.f86u) && Intrinsics.g(this.f87v, bVar.f87v) && this.f88w == bVar.f88w && Intrinsics.g(this.f89x, bVar.f89x) && Intrinsics.g(this.f90y, bVar.f90y) && this.f91z == bVar.f91z && Intrinsics.g(this.A, bVar.A) && this.B == bVar.B && Intrinsics.g(this.C, bVar.C) && this.D == bVar.D && this.E == bVar.E;
    }

    @m
    public final Long f() {
        return this.f79n;
    }

    public final long f0() {
        return this.D;
    }

    @m
    public final String g() {
        return this.f80o;
    }

    @m
    public final Long g0() {
        return this.f81p;
    }

    @m
    public final Long h() {
        return this.f81p;
    }

    @m
    public final String h0() {
        return this.f75j;
    }

    public int hashCode() {
        int iA = h4.a(this.f67b, Long.hashCode(this.f66a) * 31, 31);
        String str = this.f68c;
        int iHashCode = (iA + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f69d;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f70e;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Long l10 = this.f71f;
        int iHashCode4 = (iHashCode3 + (l10 == null ? 0 : l10.hashCode())) * 31;
        String str4 = this.f72g;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f73h;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.f74i;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.f75j;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.f76k;
        int iHashCode9 = (iHashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31;
        Double d10 = this.f77l;
        int iHashCode10 = (iHashCode9 + (d10 == null ? 0 : d10.hashCode())) * 31;
        Long l11 = this.f78m;
        int iHashCode11 = (iHashCode10 + (l11 == null ? 0 : l11.hashCode())) * 31;
        Long l12 = this.f79n;
        int iHashCode12 = (iHashCode11 + (l12 == null ? 0 : l12.hashCode())) * 31;
        String str9 = this.f80o;
        int iHashCode13 = (iHashCode12 + (str9 == null ? 0 : str9.hashCode())) * 31;
        Long l13 = this.f81p;
        int iHashCode14 = (iHashCode13 + (l13 == null ? 0 : l13.hashCode())) * 31;
        Long l14 = this.f82q;
        int iA2 = h4.a(this.f84s, h4.a(this.f83r, (iHashCode14 + (l14 == null ? 0 : l14.hashCode())) * 31, 31), 31);
        String str10 = this.f85t;
        int iHashCode15 = (iA2 + (str10 == null ? 0 : str10.hashCode())) * 31;
        Long l15 = this.f86u;
        int iHashCode16 = (iHashCode15 + (l15 == null ? 0 : l15.hashCode())) * 31;
        String str11 = this.f87v;
        int iA3 = y2.a(this.f88w, (iHashCode16 + (str11 == null ? 0 : str11.hashCode())) * 31, 31);
        String str12 = this.f89x;
        int iHashCode17 = (iA3 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.f90y;
        int iA4 = r1.a(this.f91z, (iHashCode17 + (str13 == null ? 0 : str13.hashCode())) * 31, 31);
        String str14 = this.A;
        int iA5 = r1.a(this.B, (iA4 + (str14 == null ? 0 : str14.hashCode())) * 31, 31);
        String str15 = this.C;
        return Long.hashCode(this.E) + h4.a(this.D, (iA5 + (str15 != null ? str15.hashCode() : 0)) * 31, 31);
    }

    @m
    public final Long i() {
        return this.f82q;
    }

    @m
    public final String i0() {
        return this.f68c;
    }

    public final long j() {
        return this.f83r;
    }

    @m
    public final String j0() {
        return this.f74i;
    }

    public final long k() {
        return this.f84s;
    }

    public final long k0() {
        return this.f83r;
    }

    public final long l() {
        return this.f67b;
    }

    public final boolean l0() {
        return (this.f73h == null && this.f74i == null) ? false : true;
    }

    @m
    public final String m() {
        return this.f85t;
    }

    public final boolean m0() {
        return this.f88w;
    }

    @m
    public final Long n() {
        return this.f86u;
    }

    @l
    public final String n0() {
        Double d10 = this.f77l;
        return (d10 != null ? Integer.valueOf(MathKt.K0(d10.doubleValue())) : null) + "\"";
    }

    @m
    public final String o() {
        return this.f87v;
    }

    public final boolean p() {
        return this.f88w;
    }

    @m
    public final String q() {
        return this.f89x;
    }

    @m
    public final String r() {
        return this.f90y;
    }

    public final int s() {
        return this.f91z;
    }

    @m
    public final String t() {
        return this.A;
    }

    @l
    public String toString() {
        long j10 = this.f66a;
        long j11 = this.f67b;
        String str = this.f68c;
        String str2 = this.f69d;
        String str3 = this.f70e;
        Long l10 = this.f71f;
        String str4 = this.f72g;
        String str5 = this.f73h;
        String str6 = this.f74i;
        String str7 = this.f75j;
        String str8 = this.f76k;
        Double d10 = this.f77l;
        Long l11 = this.f78m;
        Long l12 = this.f79n;
        String str9 = this.f80o;
        Long l13 = this.f81p;
        Long l14 = this.f82q;
        long j12 = this.f83r;
        long j13 = this.f84s;
        String str10 = this.f85t;
        Long l15 = this.f86u;
        String str11 = this.f87v;
        boolean z10 = this.f88w;
        String str12 = this.f89x;
        String str13 = this.f90y;
        int i10 = this.f91z;
        String str14 = this.A;
        int i11 = this.B;
        String str15 = this.C;
        long j14 = this.D;
        long j15 = this.E;
        StringBuilder sbA = p0.a("FileMessage(id=", j10, ", messageId=");
        androidx.constraintlayout.core.parser.d.a(sbA, j11, ", type=", str);
        p.a(sbA, ", fileName=", str2, ", fileHash=", str3);
        sbA.append(", fileSize=");
        sbA.append(l10);
        sbA.append(", fileKey=");
        sbA.append(str4);
        p.a(sbA, ", path=", str5, ", uri=", str6);
        p.a(sbA, ", tmpPathForUri=", str7, ", downloadUrl=", str8);
        sbA.append(", duration=");
        sbA.append(d10);
        sbA.append(", imageWidth=");
        sbA.append(l11);
        sbA.append(", imageHeight=");
        sbA.append(l12);
        sbA.append(", thumbnailUrl=");
        sbA.append(str9);
        sbA.append(", thumbnailWidth=");
        sbA.append(l13);
        sbA.append(", thumbnailHeight=");
        sbA.append(l14);
        t0.a(sbA, ", urlExpire=", j12, ", fileExpire=");
        androidx.constraintlayout.core.parser.d.a(sbA, j13, ", thumbnailHash=", str10);
        sbA.append(", thumbnailSize=");
        sbA.append(l15);
        sbA.append(", thumbnailName=");
        sbA.append(str11);
        sbA.append(", isVoicePlayed=");
        sbA.append(z10);
        sbA.append(", imagePath=");
        sbA.append(str12);
        sbA.append(", thumbnailPath=");
        sbA.append(str13);
        sbA.append(", originalEncryptType=");
        sbA.append(i10);
        sbA.append(", originalEncryptKey=");
        sbA.append(str14);
        sbA.append(", thumbnailEncryptType=");
        sbA.append(i11);
        androidx.concurrent.futures.a.a(sbA, ", thumbnailEncryptKey=", str15, ", thumbnailUrlExpire=");
        sbA.append(j14);
        return androidx.exifinterface.media.a.a(sbA, ", thumbnailFileExpire=", j15, ")");
    }

    public final int u() {
        return this.B;
    }

    @m
    public final String v() {
        return this.C;
    }

    @m
    public final String w() {
        return this.f68c;
    }

    public final long x() {
        return this.D;
    }

    public final long y() {
        return this.E;
    }

    @m
    public final String z() {
        return this.f69d;
    }

    public b(long j10, long j11, @m String str, @m String str2, @m String str3, @m Long l10, @m String str4, @m String str5, @m String str6, @m String str7, @m String str8, @m Double d10, @m Long l11, @m Long l12, @m String str9, @m Long l13, @m Long l14, long j12, long j13, @m String str10, @m Long l15, @m String str11, boolean z10, @m String str12, @m String str13, int i10, @m String str14, int i11, @m String str15, long j14, long j15) {
        this.f66a = j10;
        this.f67b = j11;
        this.f68c = str;
        this.f69d = str2;
        this.f70e = str3;
        this.f71f = l10;
        this.f72g = str4;
        this.f73h = str5;
        this.f74i = str6;
        this.f75j = str7;
        this.f76k = str8;
        this.f77l = d10;
        this.f78m = l11;
        this.f79n = l12;
        this.f80o = str9;
        this.f81p = l13;
        this.f82q = l14;
        this.f83r = j12;
        this.f84s = j13;
        this.f85t = str10;
        this.f86u = l15;
        this.f87v = str11;
        this.f88w = z10;
        this.f89x = str12;
        this.f90y = str13;
        this.f91z = i10;
        this.A = str14;
        this.B = i11;
        this.C = str15;
        this.D = j14;
        this.E = j15;
    }

    public /* synthetic */ b(long j10, long j11, String str, String str2, String str3, Long l10, String str4, String str5, String str6, String str7, String str8, Double d10, Long l11, Long l12, String str9, Long l13, Long l14, long j12, long j13, String str10, Long l15, String str11, boolean z10, String str12, String str13, int i10, String str14, int i11, String str15, long j14, long j15, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? 0L : j10, (i12 & 2) != 0 ? 0L : j11, (i12 & 4) != 0 ? null : str, (i12 & 8) != 0 ? null : str2, (i12 & 16) != 0 ? null : str3, (i12 & 32) != 0 ? null : l10, (i12 & 64) != 0 ? null : str4, (i12 & 128) != 0 ? null : str5, (i12 & 256) != 0 ? null : str6, (i12 & 512) != 0 ? null : str7, (i12 & 1024) != 0 ? null : str8, (i12 & 2048) != 0 ? null : d10, (i12 & 4096) != 0 ? null : l11, (i12 & 8192) != 0 ? null : l12, (i12 & 16384) != 0 ? null : str9, (i12 & 32768) != 0 ? null : l13, (i12 & 65536) != 0 ? null : l14, (i12 & 131072) != 0 ? 0L : j12, (i12 & 262144) != 0 ? 0L : j13, (i12 & 524288) != 0 ? null : str10, (i12 & 1048576) != 0 ? null : l15, (i12 & 2097152) != 0 ? null : str11, (i12 & 4194304) != 0 ? false : z10, (i12 & 8388608) != 0 ? null : str12, (i12 & 16777216) != 0 ? null : str13, (i12 & androidx.compose.runtime.composer.linkbuffer.f.f30044c) != 0 ? 0 : i10, (i12 & 67108864) != 0 ? null : str14, (i12 & 134217728) == 0 ? i11 : 0, (i12 & 268435456) != 0 ? null : str15, (i12 & 536870912) != 0 ? 0L : j14, (i12 & 1073741824) != 0 ? 0L : j15);
    }
}