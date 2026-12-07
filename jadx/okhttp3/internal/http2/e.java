package okhttp3.internal.http2;

import java.io.Closeable;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.Socket;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.concurrent.c;
import okhttp3.internal.http2.g;
import okio.m;
import okio.m0;
import okio.n;
import okio.o;

/* JADX INFO: compiled from: Http2Connection.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000´\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b)\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010#\n\u0002\b\u0003\u0018\u0000 a2\u00020\u0001:\u0004`ekqB\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J-\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\u0006¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0017\u001a\u00020\u0006¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001b\u001a\u0004\u0018\u00010\r2\u0006\u0010\u001a\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u001b\u0010\u0019J\u0017\u0010\u001e\u001a\u00020\u00122\u0006\u0010\u001d\u001a\u00020\u001cH\u0000¢\u0006\u0004\b\u001e\u0010\u001fJ+\u0010 \u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b \u0010\u000fJ#\u0010!\u001a\u00020\r2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b!\u0010\"J-\u0010%\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\u000b2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0000¢\u0006\u0004\b%\u0010&J/\u0010*\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\u000b2\b\u0010(\u001a\u0004\u0018\u00010'2\u0006\u0010)\u001a\u00020\u001c¢\u0006\u0004\b*\u0010+J\u001f\u0010.\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u00062\u0006\u0010-\u001a\u00020,H\u0000¢\u0006\u0004\b.\u0010/J\u001f\u00101\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u00062\u0006\u00100\u001a\u00020,H\u0000¢\u0006\u0004\b1\u0010/J\u001f\u00103\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u00062\u0006\u00102\u001a\u00020\u001cH\u0000¢\u0006\u0004\b3\u00104J%\u00108\u001a\u00020\u00122\u0006\u00105\u001a\u00020\u000b2\u0006\u00106\u001a\u00020\u00062\u0006\u00107\u001a\u00020\u0006¢\u0006\u0004\b8\u00109J\r\u0010:\u001a\u00020\u0012¢\u0006\u0004\b:\u0010;J\r\u0010<\u001a\u00020\u0012¢\u0006\u0004\b<\u0010;J\r\u0010=\u001a\u00020\u0012¢\u0006\u0004\b=\u0010;J\r\u0010>\u001a\u00020\u0012¢\u0006\u0004\b>\u0010;J\u0015\u0010?\u001a\u00020\u00122\u0006\u00100\u001a\u00020,¢\u0006\u0004\b?\u0010@J\u000f\u0010A\u001a\u00020\u0012H\u0016¢\u0006\u0004\bA\u0010;J)\u0010E\u001a\u00020\u00122\u0006\u0010B\u001a\u00020,2\u0006\u0010C\u001a\u00020,2\b\u0010D\u001a\u0004\u0018\u00010\u0010H\u0000¢\u0006\u0004\bE\u0010FJ#\u0010J\u001a\u00020\u00122\b\b\u0002\u0010G\u001a\u00020\u000b2\b\b\u0002\u0010I\u001a\u00020HH\u0007¢\u0006\u0004\bJ\u0010KJ\u0015\u0010N\u001a\u00020\u00122\u0006\u0010M\u001a\u00020L¢\u0006\u0004\bN\u0010OJ\u0015\u0010Q\u001a\u00020\u000b2\u0006\u0010P\u001a\u00020\u001c¢\u0006\u0004\bQ\u0010RJ\u000f\u0010S\u001a\u00020\u0012H\u0000¢\u0006\u0004\bS\u0010;J\u0017\u0010T\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u0006H\u0000¢\u0006\u0004\bT\u0010UJ%\u0010V\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0000¢\u0006\u0004\bV\u0010WJ-\u0010Y\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010X\u001a\u00020\u000bH\u0000¢\u0006\u0004\bY\u0010ZJ/\u0010]\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u00062\u0006\u0010\\\u001a\u00020[2\u0006\u0010)\u001a\u00020\u00062\u0006\u0010X\u001a\u00020\u000bH\u0000¢\u0006\u0004\b]\u0010^J\u001f\u0010_\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u00062\u0006\u0010-\u001a\u00020,H\u0000¢\u0006\u0004\b_\u0010/R\u001a\u0010c\u001a\u00020\u000b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b`\u0010\u0018\u001a\u0004\ba\u0010bR\u001a\u0010i\u001a\u00020d8\u0000X\u0080\u0004¢\u0006\f\n\u0004\be\u0010f\u001a\u0004\bg\u0010hR&\u0010o\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\r0j8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bk\u0010l\u001a\u0004\bm\u0010nR\u001a\u0010u\u001a\u00020p8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bq\u0010r\u001a\u0004\bs\u0010tR\"\u0010z\u001a\u00020\u00068\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010v\u001a\u0004\bw\u0010\u0016\"\u0004\bx\u0010yR\"\u0010~\u001a\u00020\u00068\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b{\u0010v\u001a\u0004\b|\u0010\u0016\"\u0004\b}\u0010yR\u0017\u0010\u0080\u0001\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u007f\u0010\u0018R\u0016\u0010I\u001a\u00020H8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0081\u0001\u0010\u0082\u0001R\u0018\u0010\u0086\u0001\u001a\u00030\u0083\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0084\u0001\u0010\u0085\u0001R\u0018\u0010\u0088\u0001\u001a\u00030\u0083\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0087\u0001\u0010\u0085\u0001R\u0018\u0010\u008a\u0001\u001a\u00030\u0083\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0089\u0001\u0010\u0085\u0001R\u0018\u0010\u008e\u0001\u001a\u00030\u008b\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008c\u0001\u0010\u008d\u0001R\u0019\u0010\u0091\u0001\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008f\u0001\u0010\u0090\u0001R\u0019\u0010\u0093\u0001\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0092\u0001\u0010\u0090\u0001R\u0019\u0010\u0095\u0001\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0094\u0001\u0010\u0090\u0001R\u0019\u0010\u0097\u0001\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0096\u0001\u0010\u0090\u0001R\u0019\u0010\u0099\u0001\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0098\u0001\u0010\u0090\u0001R\u0019\u0010\u009b\u0001\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009a\u0001\u0010\u0090\u0001R\u0019\u0010\u009d\u0001\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009c\u0001\u0010\u0090\u0001R\u001c\u0010¢\u0001\u001a\u00020L8\u0006¢\u0006\u0010\n\u0006\b\u009e\u0001\u0010\u009f\u0001\u001a\u0006\b \u0001\u0010¡\u0001R(\u0010¦\u0001\u001a\u00020L8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b£\u0001\u0010\u009f\u0001\u001a\u0006\b¤\u0001\u0010¡\u0001\"\u0005\b¥\u0001\u0010OR*\u0010«\u0001\u001a\u00020\u001c2\u0007\u0010§\u0001\u001a\u00020\u001c8\u0006@BX\u0086\u000e¢\u0006\u0010\n\u0006\b¨\u0001\u0010\u0090\u0001\u001a\u0006\b©\u0001\u0010ª\u0001R*\u0010®\u0001\u001a\u00020\u001c2\u0007\u0010§\u0001\u001a\u00020\u001c8\u0006@BX\u0086\u000e¢\u0006\u0010\n\u0006\b¬\u0001\u0010\u0090\u0001\u001a\u0006\b\u00ad\u0001\u0010ª\u0001R*\u0010±\u0001\u001a\u00020\u001c2\u0007\u0010§\u0001\u001a\u00020\u001c8\u0006@BX\u0086\u000e¢\u0006\u0010\n\u0006\b¯\u0001\u0010\u0090\u0001\u001a\u0006\b°\u0001\u0010ª\u0001R*\u0010´\u0001\u001a\u00020\u001c2\u0007\u0010§\u0001\u001a\u00020\u001c8\u0006@BX\u0086\u000e¢\u0006\u0010\n\u0006\b²\u0001\u0010\u0090\u0001\u001a\u0006\b³\u0001\u0010ª\u0001R\u001f\u0010¹\u0001\u001a\u00030µ\u00018\u0000X\u0080\u0004¢\u0006\u000f\n\u0005\b=\u0010¶\u0001\u001a\u0006\b·\u0001\u0010¸\u0001R\u001c\u0010¾\u0001\u001a\u00030º\u00018\u0006¢\u0006\u000f\n\u0005\bE\u0010»\u0001\u001a\u0006\b¼\u0001\u0010½\u0001R!\u0010Ä\u0001\u001a\u00070¿\u0001R\u00020\u00008\u0006¢\u0006\u0010\n\u0006\bÀ\u0001\u0010Á\u0001\u001a\u0006\bÂ\u0001\u0010Ã\u0001R\u001d\u0010Ç\u0001\u001a\t\u0012\u0004\u0012\u00020\u00060Å\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0013\u0010Æ\u0001¨\u0006È\u0001"}, d2 = {"Lokhttp3/internal/http2/e;", "Ljava/io/Closeable;", "Lokhttp3/internal/http2/e$a;", "builder", "<init>", "(Lokhttp3/internal/http2/e$a;)V", "", "associatedStreamId", "", "Lokhttp3/internal/http2/b;", "requestHeaders", "", "out", "Lokhttp3/internal/http2/h;", "f0", "(ILjava/util/List;Z)Lokhttp3/internal/http2/h;", "Ljava/io/IOException;", "e", "", "C", "(Ljava/io/IOException;)V", "k0", "()I", "id", "Z", "(I)Lokhttp3/internal/http2/h;", "streamId", "t0", "", "read", "V0", "(J)V", "p0", "g0", "(Ljava/util/List;Z)Lokhttp3/internal/http2/h;", "outFinished", "alternating", "b1", "(IZLjava/util/List;)V", "Lokio/l;", "buffer", "byteCount", "W0", "(IZLokio/l;J)V", "Lokhttp3/internal/http2/a;", "errorCode", "u1", "(ILokhttp3/internal/http2/a;)V", "statusCode", "r1", "unacknowledgedBytesRead", "y1", "(IJ)V", "reply", "payload1", "payload2", "h1", "(ZII)V", "m1", "()V", "g1", "z", "flush", "M0", "(Lokhttp3/internal/http2/a;)V", "close", "connectionCode", "streamCode", "cause", "A", "(Lokhttp3/internal/http2/a;Lokhttp3/internal/http2/a;Ljava/io/IOException;)V", "sendConnectionPreface", "Lokhttp3/internal/concurrent/d;", "taskRunner", "S0", "(ZLokhttp3/internal/concurrent/d;)V", "Lokhttp3/internal/http2/l;", "settings", "K0", "(Lokhttp3/internal/http2/l;)V", "nowNs", "e0", "(J)Z", "v0", "q0", "(I)Z", "n0", "(ILjava/util/List;)V", "inFinished", "m0", "(ILjava/util/List;Z)V", "Lokio/n;", "source", "l0", "(ILokio/n;IZ)V", "o0", "a", "D", "()Z", "client", "Lokhttp3/internal/http2/e$c;", "b", "Lokhttp3/internal/http2/e$c;", "L", "()Lokhttp3/internal/http2/e$c;", "listener", "", "c", "Ljava/util/Map;", "a0", "()Ljava/util/Map;", "streams", "", "d", "Ljava/lang/String;", "H", "()Ljava/lang/String;", "connectionName", "I", "K", "w0", "(I)V", "lastGoodStreamId", "f", "N", "E0", "nextStreamId", "g", "isShutdown", "h", "Lokhttp3/internal/concurrent/d;", "Lokhttp3/internal/concurrent/c;", "i", "Lokhttp3/internal/concurrent/c;", "writerQueue", "j", "pushQueue", "k", "settingsListenerQueue", "Lokhttp3/internal/http2/k;", "l", "Lokhttp3/internal/http2/k;", "pushObserver", "m", "J", "intervalPingsSent", "n", "intervalPongsReceived", "o", "degradedPingsSent", "p", "degradedPongsReceived", "q", "awaitPingsSent", "r", "awaitPongsReceived", "s", "degradedPongDeadlineNs", "t", "Lokhttp3/internal/http2/l;", "P", "()Lokhttp3/internal/http2/l;", "okHttpSettings", "u", "Q", "H0", "peerSettings", "<set-?>", "v", "T", "()J", "readBytesTotal", "w", "R", "readBytesAcknowledged", "x", "c0", "writeBytesTotal", "y", "b0", "writeBytesMaximum", "Ljava/net/Socket;", "Ljava/net/Socket;", "W", "()Ljava/net/Socket;", "socket", "Lokhttp3/internal/http2/i;", "Lokhttp3/internal/http2/i;", "d0", "()Lokhttp3/internal/http2/i;", "writer", "Lokhttp3/internal/http2/e$d;", "B", "Lokhttp3/internal/http2/e$d;", "V", "()Lokhttp3/internal/http2/e$d;", "readerRunnable", "", "Ljava/util/Set;", "currentPushRequests", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHttp2Connection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Http2Connection.kt\nokhttp3/internal/http2/Http2Connection\n+ 2 TaskQueue.kt\nokhttp3/internal/concurrent/TaskQueue\n+ 3 Util.kt\nokhttp3/internal/Util\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 6 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,1006:1\n84#2,4:1007\n90#2,13:1014\n90#2,13:1027\n90#2,13:1069\n90#2,13:1082\n90#2,13:1095\n90#2,13:1108\n90#2,13:1121\n90#2,13:1134\n563#3:1011\n557#3:1013\n557#3:1040\n615#3,4:1041\n402#3,5:1045\n402#3,5:1053\n402#3,5:1059\n402#3,5:1064\n1#4:1012\n37#5,2:1050\n13309#6:1052\n13310#6:1058\n*S KotlinDebug\n*F\n+ 1 Http2Connection.kt\nokhttp3/internal/http2/Http2Connection\n*L\n152#1:1007,4\n340#1:1014,13\n361#1:1027,13\n506#1:1069,13\n554#1:1082,13\n893#1:1095,13\n911#1:1108,13\n938#1:1121,13\n952#1:1134,13\n183#1:1011\n319#1:1013\n402#1:1040\n446#1:1041,4\n448#1:1045,5\n461#1:1053,5\n467#1:1059,5\n472#1:1064,5\n455#1:1050,2\n460#1:1052\n460#1:1058\n*E\n"})
public final class e implements Closeable, AutoCloseable {

    @qd.l
    public static final b D = new b();
    public static final int E = 16777216;

    @qd.l
    private static final okhttp3.internal.http2.l F;
    public static final int G = 1;
    public static final int H = 2;
    public static final int I = 3;
    public static final int L = 1000000000;

    @qd.l
    private final okhttp3.internal.http2.i A;

    @qd.l
    private final d B;

    @qd.l
    private final Set<Integer> C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f115209a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final c f115210b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final Map<Integer, okhttp3.internal.http2.h> f115211c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final String f115212d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f115213e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f115214f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f115215g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private final okhttp3.internal.concurrent.d f115216h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private final okhttp3.internal.concurrent.c f115217i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.l
    private final okhttp3.internal.concurrent.c f115218j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.l
    private final okhttp3.internal.concurrent.c f115219k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.l
    private final okhttp3.internal.http2.k f115220l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f115221m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long f115222n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f115223o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private long f115224p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f115225q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private long f115226r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private long f115227s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @qd.l
    private final okhttp3.internal.http2.l f115228t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @qd.l
    private okhttp3.internal.http2.l f115229u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private long f115230v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private long f115231w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private long f115232x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private long f115233y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @qd.l
    private final Socket f115234z;

    /* JADX INFO: compiled from: Http2Connection.kt */
    @Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b/\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J5\u0010\u0010\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0018\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001c\u001a\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b\u001f\u0010 R\"\u0010\u0003\u001a\u00020\u00028\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\"\u0010&\u001a\u0004\b'\u0010(R\"\u0010\t\u001a\u00020\b8\u0000@\u0000X\u0080.¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\"\u00104\u001a\u00020\n8\u0000@\u0000X\u0080.¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b)\u00101\"\u0004\b2\u00103R\"\u0010\r\u001a\u00020\f8\u0000@\u0000X\u0080.¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\"\u0010\u000f\u001a\u00020\u000e8\u0000@\u0000X\u0080.¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\"\u0010\u0013\u001a\u00020\u00128\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b=\u0010A\u001a\u0004\b/\u0010B\"\u0004\bC\u0010DR\"\u0010\u0017\u001a\u00020\u00168\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b+\u0010E\u001a\u0004\b;\u0010F\"\u0004\bG\u0010HR\"\u0010\u001b\u001a\u00020\u001a8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b7\u0010I\u001a\u0004\b5\u0010J\"\u0004\bK\u0010L¨\u0006M"}, d2 = {"Lokhttp3/internal/http2/e$a;", "", "", "client", "Lokhttp3/internal/concurrent/d;", "taskRunner", "<init>", "(ZLokhttp3/internal/concurrent/d;)V", "Ljava/net/Socket;", "socket", "", "peerName", "Lokio/n;", "source", "Lokio/m;", "sink", "y", "(Ljava/net/Socket;Ljava/lang/String;Lokio/n;Lokio/m;)Lokhttp3/internal/http2/e$a;", "Lokhttp3/internal/http2/e$c;", "listener", "k", "(Lokhttp3/internal/http2/e$c;)Lokhttp3/internal/http2/e$a;", "Lokhttp3/internal/http2/k;", "pushObserver", "m", "(Lokhttp3/internal/http2/k;)Lokhttp3/internal/http2/e$a;", "", "pingIntervalMillis", "l", "(I)Lokhttp3/internal/http2/e$a;", "Lokhttp3/internal/http2/e;", "a", "()Lokhttp3/internal/http2/e;", "Z", "b", "()Z", "n", "(Z)V", "Lokhttp3/internal/concurrent/d;", "j", "()Lokhttp3/internal/concurrent/d;", "c", "Ljava/net/Socket;", "h", "()Ljava/net/Socket;", "t", "(Ljava/net/Socket;)V", "d", "Ljava/lang/String;", "()Ljava/lang/String;", "o", "(Ljava/lang/String;)V", "connectionName", "e", "Lokio/n;", "i", "()Lokio/n;", "u", "(Lokio/n;)V", "f", "Lokio/m;", "g", "()Lokio/m;", "s", "(Lokio/m;)V", "Lokhttp3/internal/http2/e$c;", "()Lokhttp3/internal/http2/e$c;", "p", "(Lokhttp3/internal/http2/e$c;)V", "Lokhttp3/internal/http2/k;", "()Lokhttp3/internal/http2/k;", "r", "(Lokhttp3/internal/http2/k;)V", "I", "()I", "q", "(I)V", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f115235a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        private final okhttp3.internal.concurrent.d f115236b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Socket f115237c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public String f115238d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public n f115239e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public m f115240f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @qd.l
        private c f115241g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        @qd.l
        private okhttp3.internal.http2.k f115242h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f115243i;

        public a(boolean z10, @qd.l okhttp3.internal.concurrent.d taskRunner) {
            Intrinsics.p(taskRunner, "taskRunner");
            this.f115235a = z10;
            this.f115236b = taskRunner;
            this.f115241g = c.f115245b;
            this.f115242h = okhttp3.internal.http2.k.f115356b;
        }

        public static /* synthetic */ a z(a aVar, Socket socket, String str, n nVar, m mVar, int i10, Object obj) throws IOException {
            if ((i10 & 2) != 0) {
                str = gc.f.S(socket);
            }
            if ((i10 & 4) != 0) {
                nVar = m0.e(m0.v(socket));
            }
            if ((i10 & 8) != 0) {
                mVar = m0.d(m0.q(socket));
            }
            aVar.y(socket, str, nVar, mVar);
            return aVar;
        }

        @qd.l
        public final e a() {
            return new e(this);
        }

        public final boolean b() {
            return this.f115235a;
        }

        @qd.l
        public final String c() {
            String str = this.f115238d;
            if (str != null) {
                return str;
            }
            Intrinsics.S("connectionName");
            throw null;
        }

        @qd.l
        public final c d() {
            return this.f115241g;
        }

        public final int e() {
            return this.f115243i;
        }

        @qd.l
        public final okhttp3.internal.http2.k f() {
            return this.f115242h;
        }

        @qd.l
        public final m g() {
            m mVar = this.f115240f;
            if (mVar != null) {
                return mVar;
            }
            Intrinsics.S("sink");
            throw null;
        }

        @qd.l
        public final Socket h() {
            Socket socket = this.f115237c;
            if (socket != null) {
                return socket;
            }
            Intrinsics.S("socket");
            throw null;
        }

        @qd.l
        public final n i() {
            n nVar = this.f115239e;
            if (nVar != null) {
                return nVar;
            }
            Intrinsics.S("source");
            throw null;
        }

        @qd.l
        public final okhttp3.internal.concurrent.d j() {
            return this.f115236b;
        }

        @qd.l
        public final a k(@qd.l c listener) {
            Intrinsics.p(listener, "listener");
            this.f115241g = listener;
            return this;
        }

        @qd.l
        public final a l(int i10) {
            this.f115243i = i10;
            return this;
        }

        @qd.l
        public final a m(@qd.l okhttp3.internal.http2.k pushObserver) {
            Intrinsics.p(pushObserver, "pushObserver");
            this.f115242h = pushObserver;
            return this;
        }

        public final void n(boolean z10) {
            this.f115235a = z10;
        }

        public final void o(@qd.l String str) {
            Intrinsics.p(str, "<set-?>");
            this.f115238d = str;
        }

        public final void p(@qd.l c cVar) {
            Intrinsics.p(cVar, "<set-?>");
            this.f115241g = cVar;
        }

        public final void q(int i10) {
            this.f115243i = i10;
        }

        public final void r(@qd.l okhttp3.internal.http2.k kVar) {
            Intrinsics.p(kVar, "<set-?>");
            this.f115242h = kVar;
        }

        public final void s(@qd.l m mVar) {
            Intrinsics.p(mVar, "<set-?>");
            this.f115240f = mVar;
        }

        public final void t(@qd.l Socket socket) {
            Intrinsics.p(socket, "<set-?>");
            this.f115237c = socket;
        }

        public final void u(@qd.l n nVar) {
            Intrinsics.p(nVar, "<set-?>");
            this.f115239e = nVar;
        }

        @JvmOverloads
        @qd.l
        public final a v(@qd.l Socket socket) throws IOException {
            Intrinsics.p(socket, "socket");
            z(this, socket, null, null, null, 14, null);
            return this;
        }

        @JvmOverloads
        @qd.l
        public final a w(@qd.l Socket socket, @qd.l String peerName) throws IOException {
            Intrinsics.p(socket, "socket");
            Intrinsics.p(peerName, "peerName");
            z(this, socket, peerName, null, null, 12, null);
            return this;
        }

        @JvmOverloads
        @qd.l
        public final a x(@qd.l Socket socket, @qd.l String peerName, @qd.l n source) throws IOException {
            Intrinsics.p(socket, "socket");
            Intrinsics.p(peerName, "peerName");
            Intrinsics.p(source, "source");
            z(this, socket, peerName, source, null, 8, null);
            return this;
        }

        @JvmOverloads
        @qd.l
        public final a y(@qd.l Socket socket, @qd.l String peerName, @qd.l n source, @qd.l m sink) throws IOException {
            String strConcat;
            Intrinsics.p(socket, "socket");
            Intrinsics.p(peerName, "peerName");
            Intrinsics.p(source, "source");
            Intrinsics.p(sink, "sink");
            this.f115237c = socket;
            if (this.f115235a) {
                strConcat = gc.f.f98162i + ' ' + peerName;
            } else {
                strConcat = "MockWebServer ".concat(peerName);
            }
            o(strConcat);
            this.f115239e = source;
            this.f115240f = sink;
            return this;
        }
    }

    /* JADX INFO: compiled from: Http2Connection.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\u000bR\u0014\u0010\r\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000bR\u0014\u0010\u000f\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\u000b¨\u0006\u0010"}, d2 = {"Lokhttp3/internal/http2/e$b;", "", "<init>", "()V", "Lokhttp3/internal/http2/l;", "DEFAULT_SETTINGS", "Lokhttp3/internal/http2/l;", "a", "()Lokhttp3/internal/http2/l;", "", "AWAIT_PING", "I", "DEGRADED_PING", "DEGRADED_PONG_TIMEOUT_NS", "INTERVAL_PING", "OKHTTP_CLIENT_WINDOW_SIZE", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class b {
        private b() {
        }

        @qd.l
        public final okhttp3.internal.http2.l a() {
            return e.F;
        }

        public b(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: compiled from: Http2Connection.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b&\u0018\u0000 \u000f2\u00020\u0001:\u0001\u0010B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0011"}, d2 = {"Lokhttp3/internal/http2/e$c;", "", "<init>", "()V", "Lokhttp3/internal/http2/h;", "stream", "", "e", "(Lokhttp3/internal/http2/h;)V", "Lokhttp3/internal/http2/e;", "connection", "Lokhttp3/internal/http2/l;", "settings", "d", "(Lokhttp3/internal/http2/e;Lokhttp3/internal/http2/l;)V", "a", "b", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static abstract class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        public static final b f115244a = new b();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        @JvmField
        public static final c f115245b = new a();

        /* JADX INFO: compiled from: Http2Connection.kt */
        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"okhttp3/internal/http2/e$c$a", "Lokhttp3/internal/http2/e$c;", "Lokhttp3/internal/http2/h;", "stream", "", "e", "(Lokhttp3/internal/http2/h;)V", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public static final class a extends c {
            a() {
            }

            @Override // okhttp3.internal.http2.e.c
            public void e(@qd.l okhttp3.internal.http2.h stream) throws IOException {
                Intrinsics.p(stream, "stream");
                stream.d(okhttp3.internal.http2.a.REFUSED_STREAM, null);
            }
        }

        /* JADX INFO: compiled from: Http2Connection.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lokhttp3/internal/http2/e$c$b;", "", "<init>", "()V", "Lokhttp3/internal/http2/e$c;", "REFUSE_INCOMING_STREAMS", "Lokhttp3/internal/http2/e$c;", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public static final class b {
            private b() {
            }

            public b(DefaultConstructorMarker defaultConstructorMarker) {
            }
        }

        public void d(@qd.l e connection, @qd.l okhttp3.internal.http2.l settings) {
            Intrinsics.p(connection, "connection");
            Intrinsics.p(settings, "settings");
        }

        public abstract void e(@qd.l okhttp3.internal.http2.h hVar) throws IOException;
    }

    /* JADX INFO: compiled from: Http2Connection.kt */
    @Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\f\b\u0086\u0004\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u0011\b\u0000\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0003H\u0096\u0002¢\u0006\u0004\b\b\u0010\tJ/\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J5\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\f2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001b\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010 \u001a\u00020\u00032\u0006\u0010\u001d\u001a\u00020\n2\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b \u0010!J\u001d\u0010\"\u001a\u00020\u00032\u0006\u0010\u001d\u001a\u00020\n2\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b\"\u0010!J\u000f\u0010#\u001a\u00020\u0003H\u0016¢\u0006\u0004\b#\u0010\tJ'\u0010'\u001a\u00020\u00032\u0006\u0010$\u001a\u00020\n2\u0006\u0010%\u001a\u00020\f2\u0006\u0010&\u001a\u00020\fH\u0016¢\u0006\u0004\b'\u0010(J'\u0010,\u001a\u00020\u00032\u0006\u0010)\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010+\u001a\u00020*H\u0016¢\u0006\u0004\b,\u0010-J\u001f\u00100\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\f2\u0006\u0010/\u001a\u00020.H\u0016¢\u0006\u0004\b0\u00101J/\u00105\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\f2\u0006\u00102\u001a\u00020\f2\u0006\u00103\u001a\u00020\f2\u0006\u00104\u001a\u00020\nH\u0016¢\u0006\u0004\b5\u00106J-\u00109\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\f2\u0006\u00107\u001a\u00020\f2\f\u00108\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014H\u0016¢\u0006\u0004\b9\u0010:J?\u0010A\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\f2\u0006\u0010<\u001a\u00020;2\u0006\u0010=\u001a\u00020*2\u0006\u0010>\u001a\u00020;2\u0006\u0010?\u001a\u00020\f2\u0006\u0010@\u001a\u00020.H\u0016¢\u0006\u0004\bA\u0010BR\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\bC\u0010D\u001a\u0004\bE\u0010F¨\u0006G"}, d2 = {"Lokhttp3/internal/http2/e$d;", "Lokhttp3/internal/http2/g$c;", "Lkotlin/Function0;", "", "Lokhttp3/internal/http2/g;", "reader", "<init>", "(Lokhttp3/internal/http2/e;Lokhttp3/internal/http2/g;)V", "w", "()V", "", "inFinished", "", "streamId", "Lokio/n;", "source", "length", "E", "(ZILokio/n;I)V", "associatedStreamId", "", "Lokhttp3/internal/http2/b;", "headerBlock", "i", "(ZIILjava/util/List;)V", "Lokhttp3/internal/http2/a;", "errorCode", "d", "(ILokhttp3/internal/http2/a;)V", "clearPrevious", "Lokhttp3/internal/http2/l;", "settings", "h", "(ZLokhttp3/internal/http2/l;)V", "n", "D", "ack", "payload1", "payload2", "l", "(ZII)V", "lastGoodStreamId", "Lokio/o;", "debugData", "e", "(ILokhttp3/internal/http2/a;Lokio/o;)V", "", "windowSizeIncrement", "q", "(IJ)V", "streamDependency", "weight", "exclusive", "F", "(IIIZ)V", "promisedStreamId", "requestHeaders", "j", "(IILjava/util/List;)V", "", "origin", "protocol", "host", "port", "maxAge", "C", "(ILjava/lang/String;Lokio/o;Ljava/lang/String;IJ)V", "a", "Lokhttp3/internal/http2/g;", "o", "()Lokhttp3/internal/http2/g;", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nHttp2Connection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Http2Connection.kt\nokhttp3/internal/http2/Http2Connection$ReaderRunnable\n+ 2 TaskQueue.kt\nokhttp3/internal/concurrent/TaskQueue\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 4 Util.kt\nokhttp3/internal/Util\n*L\n1#1,1006:1\n90#2,13:1007\n90#2,13:1020\n90#2,13:1035\n90#2,13:1049\n37#3,2:1033\n37#3,2:1062\n563#4:1048\n563#4:1064\n*S KotlinDebug\n*F\n+ 1 Http2Connection.kt\nokhttp3/internal/http2/Http2Connection$ReaderRunnable\n*L\n687#1:1007,13\n715#1:1020,13\n758#1:1035,13\n806#1:1049,13\n753#1:1033,2\n824#1:1062,2\n797#1:1048\n841#1:1064\n*E\n"})
    public final class d implements g.c, Function0<Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final okhttp3.internal.http2.g f115246a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ e f115247b;

        /* JADX INFO: compiled from: TaskQueue.kt */
        @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005¸\u0006\u0000"}, d2 = {"okhttp3/internal/concurrent/c$b", "Lokhttp3/internal/concurrent/a;", "", "f", "()J", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nTaskQueue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TaskQueue.kt\nokhttp3/internal/concurrent/TaskQueue$execute$1\n+ 2 Http2Connection.kt\nokhttp3/internal/http2/Http2Connection$ReaderRunnable\n*L\n1#1,218:1\n759#2,2:219\n*E\n"})
        public static final class a extends okhttp3.internal.concurrent.a {

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ e f115248e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ Ref.ObjectRef f115249f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str, boolean z10, e eVar, Ref.ObjectRef objectRef) {
                super(str, z10);
                this.f115248e = eVar;
                this.f115249f = objectRef;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // okhttp3.internal.concurrent.a
            public long f() {
                this.f115248e.L().d(this.f115248e, (okhttp3.internal.http2.l) this.f115249f.f108336a);
                return -1L;
            }
        }

        /* JADX INFO: compiled from: TaskQueue.kt */
        @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005¸\u0006\u0000"}, d2 = {"okhttp3/internal/concurrent/c$b", "Lokhttp3/internal/concurrent/a;", "", "f", "()J", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nTaskQueue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TaskQueue.kt\nokhttp3/internal/concurrent/TaskQueue$execute$1\n+ 2 Http2Connection.kt\nokhttp3/internal/http2/Http2Connection$ReaderRunnable\n+ 3 Util.kt\nokhttp3/internal/Util\n*L\n1#1,218:1\n688#2,5:219\n693#2,2:226\n696#2:231\n402#3,2:224\n404#3,3:228\n*S KotlinDebug\n*F\n+ 1 Http2Connection.kt\nokhttp3/internal/http2/Http2Connection$ReaderRunnable\n*L\n692#1:224,2\n692#1:228,3\n*E\n"})
        public static final class b extends okhttp3.internal.concurrent.a {

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ e f115250e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ okhttp3.internal.http2.h f115251f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(String str, boolean z10, e eVar, okhttp3.internal.http2.h hVar) {
                super(str, z10);
                this.f115250e = eVar;
                this.f115251f = hVar;
            }

            @Override // okhttp3.internal.concurrent.a
            public long f() {
                try {
                    this.f115250e.L().e(this.f115251f);
                    return -1L;
                } catch (IOException e10) {
                    okhttp3.internal.platform.j.f115432a.getClass();
                    okhttp3.internal.platform.j.f115433b.m("Http2Connection.Listener failure for " + this.f115250e.H(), 4, e10);
                    try {
                        this.f115251f.d(okhttp3.internal.http2.a.PROTOCOL_ERROR, e10);
                        return -1L;
                    } catch (IOException unused) {
                        return -1L;
                    }
                }
            }
        }

        /* JADX INFO: compiled from: TaskQueue.kt */
        @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005¸\u0006\u0000"}, d2 = {"okhttp3/internal/concurrent/c$b", "Lokhttp3/internal/concurrent/a;", "", "f", "()J", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nTaskQueue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TaskQueue.kt\nokhttp3/internal/concurrent/TaskQueue$execute$1\n+ 2 Http2Connection.kt\nokhttp3/internal/http2/Http2Connection$ReaderRunnable\n*L\n1#1,218:1\n807#2,2:219\n*E\n"})
        public static final class c extends okhttp3.internal.concurrent.a {

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ e f115252e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ int f115253f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            final /* synthetic */ int f115254g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(String str, boolean z10, e eVar, int i10, int i11) {
                super(str, z10);
                this.f115252e = eVar;
                this.f115253f = i10;
                this.f115254g = i11;
            }

            @Override // okhttp3.internal.concurrent.a
            public long f() {
                this.f115252e.h1(true, this.f115253f, this.f115254g);
                return -1L;
            }
        }

        /* JADX INFO: renamed from: okhttp3.internal.http2.e$d$d, reason: collision with other inner class name */
        /* JADX INFO: compiled from: TaskQueue.kt */
        @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005¸\u0006\u0000"}, d2 = {"okhttp3/internal/concurrent/c$b", "Lokhttp3/internal/concurrent/a;", "", "f", "()J", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nTaskQueue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TaskQueue.kt\nokhttp3/internal/concurrent/TaskQueue$execute$1\n+ 2 Http2Connection.kt\nokhttp3/internal/http2/Http2Connection$ReaderRunnable\n*L\n1#1,218:1\n716#2,2:219\n*E\n"})
        public static final class C1262d extends okhttp3.internal.concurrent.a {

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ d f115255e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ boolean f115256f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            final /* synthetic */ okhttp3.internal.http2.l f115257g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C1262d(String str, boolean z10, d dVar, boolean z11, okhttp3.internal.http2.l lVar) {
                super(str, z10);
                this.f115255e = dVar;
                this.f115256f = z11;
                this.f115257g = lVar;
            }

            @Override // okhttp3.internal.concurrent.a
            public long f() {
                this.f115255e.n(this.f115256f, this.f115257g);
                return -1L;
            }
        }

        public d(@qd.l e eVar, okhttp3.internal.http2.g reader) {
            Intrinsics.p(reader, "reader");
            this.f115247b = eVar;
            this.f115246a = reader;
        }

        @Override // okhttp3.internal.http2.g.c
        public void C(int i10, @qd.l String origin, @qd.l o protocol, @qd.l String host, int i11, long j10) {
            Intrinsics.p(origin, "origin");
            Intrinsics.p(protocol, "protocol");
            Intrinsics.p(host, "host");
        }

        @Override // okhttp3.internal.http2.g.c
        public void D() {
        }

        @Override // okhttp3.internal.http2.g.c
        public void E(boolean z10, int i10, @qd.l n source, int i11) throws IOException {
            Intrinsics.p(source, "source");
            if (this.f115247b.q0(i10)) {
                this.f115247b.l0(i10, source, i11, z10);
                return;
            }
            okhttp3.internal.http2.h hVarZ = this.f115247b.Z(i10);
            if (hVarZ == null) {
                this.f115247b.u1(i10, okhttp3.internal.http2.a.PROTOCOL_ERROR);
                long j10 = i11;
                this.f115247b.V0(j10);
                source.skip(j10);
                return;
            }
            hVarZ.y(source, i11);
            if (z10) {
                hVarZ.z(gc.f.f98155b, true);
            }
        }

        @Override // okhttp3.internal.http2.g.c
        public void F(int i10, int i11, int i12, boolean z10) {
        }

        @Override // okhttp3.internal.http2.g.c
        public void d(int i10, @qd.l okhttp3.internal.http2.a errorCode) {
            Intrinsics.p(errorCode, "errorCode");
            if (this.f115247b.q0(i10)) {
                this.f115247b.o0(i10, errorCode);
                return;
            }
            okhttp3.internal.http2.h hVarT0 = this.f115247b.t0(i10);
            if (hVarT0 != null) {
                hVarT0.A(errorCode);
            }
        }

        @Override // okhttp3.internal.http2.g.c
        public void e(int i10, @qd.l okhttp3.internal.http2.a errorCode, @qd.l o debugData) {
            int i11;
            Object[] array;
            Intrinsics.p(errorCode, "errorCode");
            Intrinsics.p(debugData, "debugData");
            debugData.s();
            e eVar = this.f115247b;
            synchronized (eVar) {
                array = eVar.a0().values().toArray(new okhttp3.internal.http2.h[0]);
                eVar.f115215g = true;
                Unit unit = Unit.f107790a;
            }
            for (okhttp3.internal.http2.h hVar : (okhttp3.internal.http2.h[]) array) {
                if (hVar.k() > i10 && hVar.v()) {
                    hVar.A(okhttp3.internal.http2.a.REFUSED_STREAM);
                    this.f115247b.t0(hVar.k());
                }
            }
        }

        @Override // okhttp3.internal.http2.g.c
        public void h(boolean z10, @qd.l okhttp3.internal.http2.l settings) {
            Intrinsics.p(settings, "settings");
            this.f115247b.f115217i.n(new C1262d(this.f115247b.H() + " applyAndAckSettings", true, this, z10, settings), 0L);
        }

        @Override // okhttp3.internal.http2.g.c
        public void i(boolean z10, int i10, int i11, @qd.l List<okhttp3.internal.http2.b> headerBlock) {
            Intrinsics.p(headerBlock, "headerBlock");
            if (this.f115247b.q0(i10)) {
                this.f115247b.m0(i10, headerBlock, z10);
                return;
            }
            e eVar = this.f115247b;
            synchronized (eVar) {
                okhttp3.internal.http2.h hVarZ = eVar.Z(i10);
                if (hVarZ != null) {
                    Unit unit = Unit.f107790a;
                    hVarZ.z(gc.f.c0(headerBlock), z10);
                    return;
                }
                if (eVar.f115215g) {
                    return;
                }
                if (i10 <= eVar.K()) {
                    return;
                }
                if (i10 % 2 == eVar.N() % 2) {
                    return;
                }
                okhttp3.internal.http2.h hVar = new okhttp3.internal.http2.h(i10, eVar, false, z10, gc.f.c0(headerBlock));
                eVar.w0(i10);
                eVar.a0().put(Integer.valueOf(i10), hVar);
                eVar.f115216h.j().n(new b(eVar.H() + '[' + i10 + "] onStream", true, eVar, hVar), 0L);
            }
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() throws Throwable {
            w();
            return Unit.f107790a;
        }

        @Override // okhttp3.internal.http2.g.c
        public void j(int i10, int i11, @qd.l List<okhttp3.internal.http2.b> requestHeaders) throws Throwable {
            Intrinsics.p(requestHeaders, "requestHeaders");
            this.f115247b.n0(i11, requestHeaders);
        }

        @Override // okhttp3.internal.http2.g.c
        public void l(boolean z10, int i10, int i11) {
            if (!z10) {
                this.f115247b.f115217i.n(new c(this.f115247b.H() + " ping", true, this.f115247b, i10, i11), 0L);
                return;
            }
            e eVar = this.f115247b;
            synchronized (eVar) {
                try {
                    if (i10 == 1) {
                        eVar.f115222n++;
                    } else if (i10 != 2) {
                        if (i10 == 3) {
                            eVar.f115226r++;
                            eVar.notifyAll();
                        }
                        Unit unit = Unit.f107790a;
                    } else {
                        eVar.f115224p++;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r13v1 */
        /* JADX WARN: Type inference failed for: r13v2, types: [T, okhttp3.internal.http2.l] */
        /* JADX WARN: Type inference failed for: r13v3 */
        public final void n(boolean z10, @qd.l okhttp3.internal.http2.l settings) {
            ?? r13;
            long jE;
            int i10;
            okhttp3.internal.http2.h[] hVarArr;
            Intrinsics.p(settings, "settings");
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            okhttp3.internal.http2.i iVarD0 = this.f115247b.d0();
            e eVar = this.f115247b;
            synchronized (iVarD0) {
                synchronized (eVar) {
                    try {
                        okhttp3.internal.http2.l lVarQ = eVar.Q();
                        if (z10) {
                            r13 = settings;
                        } else {
                            okhttp3.internal.http2.l lVar = new okhttp3.internal.http2.l();
                            lVar.j(lVarQ);
                            lVar.j(settings);
                            r13 = lVar;
                        }
                        objectRef.f108336a = r13;
                        jE = ((long) r13.e()) - ((long) lVarQ.e());
                        hVarArr = (jE == 0 || eVar.a0().isEmpty()) ? null : (okhttp3.internal.http2.h[]) eVar.a0().values().toArray(new okhttp3.internal.http2.h[0]);
                        eVar.H0((okhttp3.internal.http2.l) objectRef.f108336a);
                        eVar.f115219k.n(new a(eVar.H() + " onSettings", true, eVar, objectRef), 0L);
                        Unit unit = Unit.f107790a;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                try {
                    eVar.d0().a((okhttp3.internal.http2.l) objectRef.f108336a);
                } catch (IOException e10) {
                    eVar.C(e10);
                }
                Unit unit2 = Unit.f107790a;
            }
            if (hVarArr != null) {
                for (okhttp3.internal.http2.h hVar : hVarArr) {
                    synchronized (hVar) {
                        hVar.a(jE);
                        Unit unit3 = Unit.f107790a;
                    }
                }
            }
        }

        @qd.l
        public final okhttp3.internal.http2.g o() {
            return this.f115246a;
        }

        @Override // okhttp3.internal.http2.g.c
        public void q(int i10, long j10) {
            if (i10 == 0) {
                e eVar = this.f115247b;
                synchronized (eVar) {
                    eVar.f115233y = eVar.b0() + j10;
                    eVar.notifyAll();
                    Unit unit = Unit.f107790a;
                }
                return;
            }
            okhttp3.internal.http2.h hVarZ = this.f115247b.Z(i10);
            if (hVarZ != null) {
                synchronized (hVarZ) {
                    hVarZ.a(j10);
                    Unit unit2 = Unit.f107790a;
                }
            }
        }

        public void w() throws Throwable {
            okhttp3.internal.http2.a aVar = okhttp3.internal.http2.a.INTERNAL_ERROR;
            try {
                try {
                    this.f115246a.c(this);
                    while (this.f115246a.b(false, this)) {
                    }
                    try {
                        this.f115247b.A(okhttp3.internal.http2.a.NO_ERROR, okhttp3.internal.http2.a.CANCEL, null);
                        gc.f.o(this.f115246a);
                    } catch (IOException e10) {
                        e = e10;
                        okhttp3.internal.http2.a aVar2 = okhttp3.internal.http2.a.PROTOCOL_ERROR;
                        this.f115247b.A(aVar2, aVar2, e);
                        gc.f.o(this.f115246a);
                    }
                } catch (Throwable th) {
                    th = th;
                    this.f115247b.A(aVar, aVar, null);
                    gc.f.o(this.f115246a);
                    throw th;
                }
            } catch (IOException e11) {
                e = e11;
            } catch (Throwable th2) {
                th = th2;
                this.f115247b.A(aVar, aVar, null);
                gc.f.o(this.f115246a);
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: okhttp3.internal.http2.e$e, reason: collision with other inner class name */
    /* JADX INFO: compiled from: TaskQueue.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005¸\u0006\u0000"}, d2 = {"okhttp3/internal/concurrent/c$b", "Lokhttp3/internal/concurrent/a;", "", "f", "()J", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTaskQueue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TaskQueue.kt\nokhttp3/internal/concurrent/TaskQueue$execute$1\n+ 2 Http2Connection.kt\nokhttp3/internal/http2/Http2Connection\n+ 3 Util.kt\nokhttp3/internal/Util\n*L\n1#1,218:1\n939#2:219\n940#2,8:222\n948#2:233\n402#3,2:220\n404#3,3:230\n*S KotlinDebug\n*F\n+ 1 Http2Connection.kt\nokhttp3/internal/http2/Http2Connection\n*L\n939#1:220,2\n939#1:230,3\n*E\n"})
    public static final class C1263e extends okhttp3.internal.concurrent.a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ e f115258e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ int f115259f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ okio.l f115260g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ int f115261h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ boolean f115262i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C1263e(String str, boolean z10, e eVar, int i10, okio.l lVar, int i11, boolean z11) {
            super(str, z10);
            this.f115258e = eVar;
            this.f115259f = i10;
            this.f115260g = lVar;
            this.f115261h = i11;
            this.f115262i = z11;
        }

        @Override // okhttp3.internal.concurrent.a
        public long f() {
            try {
                this.f115258e.f115220l.c(this.f115259f, this.f115260g, this.f115261h, this.f115262i);
                this.f115258e.d0().g(this.f115259f, okhttp3.internal.http2.a.CANCEL);
                synchronized (this.f115258e) {
                    this.f115258e.C.remove(Integer.valueOf(this.f115259f));
                }
                return -1L;
            } catch (IOException unused) {
                return -1L;
            }
        }
    }

    /* JADX INFO: compiled from: TaskQueue.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005¸\u0006\u0000"}, d2 = {"okhttp3/internal/concurrent/c$b", "Lokhttp3/internal/concurrent/a;", "", "f", "()J", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTaskQueue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TaskQueue.kt\nokhttp3/internal/concurrent/TaskQueue$execute$1\n+ 2 Http2Connection.kt\nokhttp3/internal/http2/Http2Connection\n+ 3 Util.kt\nokhttp3/internal/Util\n*L\n1#1,218:1\n912#2,2:219\n914#2,7:223\n921#2:233\n402#3,2:221\n404#3,3:230\n*S KotlinDebug\n*F\n+ 1 Http2Connection.kt\nokhttp3/internal/http2/Http2Connection\n*L\n913#1:221,2\n913#1:230,3\n*E\n"})
    public static final class f extends okhttp3.internal.concurrent.a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ e f115263e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ int f115264f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ List f115265g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ boolean f115266h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(String str, boolean z10, e eVar, int i10, List list, boolean z11) {
            super(str, z10);
            this.f115263e = eVar;
            this.f115264f = i10;
            this.f115265g = list;
            this.f115266h = z11;
        }

        @Override // okhttp3.internal.concurrent.a
        public long f() {
            this.f115263e.f115220l.b(this.f115264f, this.f115265g, this.f115266h);
            try {
                this.f115263e.d0().g(this.f115264f, okhttp3.internal.http2.a.CANCEL);
                synchronized (this.f115263e) {
                    this.f115263e.C.remove(Integer.valueOf(this.f115264f));
                }
                return -1L;
            } catch (IOException unused) {
                return -1L;
            }
        }
    }

    /* JADX INFO: compiled from: TaskQueue.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005¸\u0006\u0000"}, d2 = {"okhttp3/internal/concurrent/c$b", "Lokhttp3/internal/concurrent/a;", "", "f", "()J", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTaskQueue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TaskQueue.kt\nokhttp3/internal/concurrent/TaskQueue$execute$1\n+ 2 Http2Connection.kt\nokhttp3/internal/http2/Http2Connection\n+ 3 Util.kt\nokhttp3/internal/Util\n*L\n1#1,218:1\n894#2,2:219\n896#2,7:223\n903#2:233\n402#3,2:221\n404#3,3:230\n*S KotlinDebug\n*F\n+ 1 Http2Connection.kt\nokhttp3/internal/http2/Http2Connection\n*L\n895#1:221,2\n895#1:230,3\n*E\n"})
    public static final class g extends okhttp3.internal.concurrent.a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ e f115267e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ int f115268f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ List f115269g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(String str, boolean z10, e eVar, int i10, List list) {
            super(str, z10);
            this.f115267e = eVar;
            this.f115268f = i10;
            this.f115269g = list;
        }

        @Override // okhttp3.internal.concurrent.a
        public long f() {
            this.f115267e.f115220l.a(this.f115268f, this.f115269g);
            try {
                this.f115267e.d0().g(this.f115268f, okhttp3.internal.http2.a.CANCEL);
                synchronized (this.f115267e) {
                    this.f115267e.C.remove(Integer.valueOf(this.f115268f));
                }
                return -1L;
            } catch (IOException unused) {
                return -1L;
            }
        }
    }

    /* JADX INFO: compiled from: TaskQueue.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005¸\u0006\u0000"}, d2 = {"okhttp3/internal/concurrent/c$b", "Lokhttp3/internal/concurrent/a;", "", "f", "()J", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTaskQueue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TaskQueue.kt\nokhttp3/internal/concurrent/TaskQueue$execute$1\n+ 2 Http2Connection.kt\nokhttp3/internal/http2/Http2Connection\n*L\n1#1,218:1\n953#2,5:219\n*E\n"})
    public static final class h extends okhttp3.internal.concurrent.a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ e f115270e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ int f115271f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ okhttp3.internal.http2.a f115272g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(String str, boolean z10, e eVar, int i10, okhttp3.internal.http2.a aVar) {
            super(str, z10);
            this.f115270e = eVar;
            this.f115271f = i10;
            this.f115272g = aVar;
        }

        @Override // okhttp3.internal.concurrent.a
        public long f() {
            this.f115270e.f115220l.d(this.f115271f, this.f115272g);
            synchronized (this.f115270e) {
                this.f115270e.C.remove(Integer.valueOf(this.f115271f));
                Unit unit = Unit.f107790a;
            }
            return -1L;
        }
    }

    /* JADX INFO: compiled from: TaskQueue.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005¸\u0006\u0000"}, d2 = {"okhttp3/internal/concurrent/c$b", "Lokhttp3/internal/concurrent/a;", "", "f", "()J", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTaskQueue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TaskQueue.kt\nokhttp3/internal/concurrent/TaskQueue$execute$1\n+ 2 Http2Connection.kt\nokhttp3/internal/http2/Http2Connection\n*L\n1#1,218:1\n555#2,2:219\n*E\n"})
    public static final class i extends okhttp3.internal.concurrent.a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ e f115273e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(String str, boolean z10, e eVar) {
            super(str, z10);
            this.f115273e = eVar;
        }

        @Override // okhttp3.internal.concurrent.a
        public long f() {
            this.f115273e.h1(false, 2, 0);
            return -1L;
        }
    }

    /* JADX INFO: compiled from: TaskQueue.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005¸\u0006\u0000"}, d2 = {"okhttp3/internal/concurrent/c$c", "Lokhttp3/internal/concurrent/a;", "", "f", "()J", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTaskQueue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TaskQueue.kt\nokhttp3/internal/concurrent/TaskQueue$schedule$2\n+ 2 Http2Connection.kt\nokhttp3/internal/http2/Http2Connection\n*L\n1#1,218:1\n153#2,14:219\n*E\n"})
    public static final class j extends okhttp3.internal.concurrent.a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ e f115274e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ long f115275f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(String str, e eVar, long j10) {
            super(str, false, 2, null);
            this.f115274e = eVar;
            this.f115275f = j10;
        }

        @Override // okhttp3.internal.concurrent.a
        public long f() {
            boolean z10;
            synchronized (this.f115274e) {
                if (this.f115274e.f115222n < this.f115274e.f115221m) {
                    z10 = true;
                } else {
                    this.f115274e.f115221m++;
                    z10 = false;
                }
            }
            if (z10) {
                this.f115274e.C(null);
                return -1L;
            }
            this.f115274e.h1(false, 1, 0);
            return this.f115275f;
        }
    }

    /* JADX INFO: compiled from: TaskQueue.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005¸\u0006\u0000"}, d2 = {"okhttp3/internal/concurrent/c$b", "Lokhttp3/internal/concurrent/a;", "", "f", "()J", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTaskQueue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TaskQueue.kt\nokhttp3/internal/concurrent/TaskQueue$execute$1\n+ 2 Http2Connection.kt\nokhttp3/internal/http2/Http2Connection\n*L\n1#1,218:1\n341#2,6:219\n*E\n"})
    public static final class k extends okhttp3.internal.concurrent.a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ e f115276e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ int f115277f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ okhttp3.internal.http2.a f115278g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(String str, boolean z10, e eVar, int i10, okhttp3.internal.http2.a aVar) {
            super(str, z10);
            this.f115276e = eVar;
            this.f115277f = i10;
            this.f115278g = aVar;
        }

        @Override // okhttp3.internal.concurrent.a
        public long f() {
            try {
                this.f115276e.r1(this.f115277f, this.f115278g);
                return -1L;
            } catch (IOException e10) {
                this.f115276e.C(e10);
                return -1L;
            }
        }
    }

    /* JADX INFO: compiled from: TaskQueue.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005¸\u0006\u0000"}, d2 = {"okhttp3/internal/concurrent/c$b", "Lokhttp3/internal/concurrent/a;", "", "f", "()J", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTaskQueue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TaskQueue.kt\nokhttp3/internal/concurrent/TaskQueue$execute$1\n+ 2 Http2Connection.kt\nokhttp3/internal/http2/Http2Connection\n*L\n1#1,218:1\n362#2,6:219\n*E\n"})
    public static final class l extends okhttp3.internal.concurrent.a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ e f115279e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ int f115280f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ long f115281g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(String str, boolean z10, e eVar, int i10, long j10) {
            super(str, z10);
            this.f115279e = eVar;
            this.f115280f = i10;
            this.f115281g = j10;
        }

        @Override // okhttp3.internal.concurrent.a
        public long f() {
            try {
                this.f115279e.d0().q(this.f115280f, this.f115281g);
                return -1L;
            } catch (IOException e10) {
                this.f115279e.C(e10);
                return -1L;
            }
        }
    }

    static {
        okhttp3.internal.http2.l lVar = new okhttp3.internal.http2.l();
        lVar.k(7, 65535);
        lVar.k(5, 16384);
        F = lVar;
    }

    public e(@qd.l a builder) {
        Intrinsics.p(builder, "builder");
        boolean zB = builder.b();
        this.f115209a = zB;
        this.f115210b = builder.d();
        this.f115211c = new LinkedHashMap();
        String strC = builder.c();
        this.f115212d = strC;
        this.f115214f = builder.b() ? 3 : 2;
        okhttp3.internal.concurrent.d dVarJ = builder.j();
        this.f115216h = dVarJ;
        okhttp3.internal.concurrent.c cVarJ = dVarJ.j();
        this.f115217i = cVarJ;
        this.f115218j = dVarJ.j();
        this.f115219k = dVarJ.j();
        this.f115220l = builder.f();
        okhttp3.internal.http2.l lVar = new okhttp3.internal.http2.l();
        if (builder.b()) {
            lVar.k(7, 16777216);
        }
        this.f115228t = lVar;
        this.f115229u = F;
        this.f115233y = r2.e();
        this.f115234z = builder.h();
        this.A = new okhttp3.internal.http2.i(builder.g(), zB);
        this.B = new d(this, new okhttp3.internal.http2.g(builder.i(), zB));
        this.C = new LinkedHashSet();
        if (builder.e() != 0) {
            long nanos = TimeUnit.MILLISECONDS.toNanos(builder.e());
            cVarJ.n(new j(androidx.camera.core.k.a(strC, " ping"), this, nanos), nanos);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void C(IOException iOException) {
        okhttp3.internal.http2.a aVar = okhttp3.internal.http2.a.PROTOCOL_ERROR;
        A(aVar, aVar, iOException);
    }

    public static /* synthetic */ void U0(e eVar, boolean z10, okhttp3.internal.concurrent.d dVar, int i10, Object obj) throws IOException {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        if ((i10 & 2) != 0) {
            dVar = okhttp3.internal.concurrent.d.f114953i;
        }
        eVar.S0(z10, dVar);
    }

    private final okhttp3.internal.http2.h f0(int i10, List<okhttp3.internal.http2.b> list, boolean z10) throws Throwable {
        Throwable th;
        boolean z11 = !z10;
        synchronized (this.A) {
            try {
                try {
                    synchronized (this) {
                        try {
                            if (this.f115214f > 1073741823) {
                                try {
                                    M0(okhttp3.internal.http2.a.REFUSED_STREAM);
                                } catch (Throwable th2) {
                                    th = th2;
                                }
                            }
                            try {
                                if (this.f115215g) {
                                    throw new ConnectionShutdownException();
                                }
                                int i11 = this.f115214f;
                                this.f115214f = i11 + 2;
                                okhttp3.internal.http2.h hVar = new okhttp3.internal.http2.h(i11, this, z11, false, null);
                                boolean z12 = !z10 || this.f115232x >= this.f115233y || hVar.t() >= hVar.s();
                                if (hVar.w()) {
                                    this.f115211c.put(Integer.valueOf(i11), hVar);
                                }
                                Unit unit = Unit.f107790a;
                                if (i10 == 0) {
                                    this.A.f(z11, i11, list);
                                } else {
                                    if (this.f115209a) {
                                        throw new IllegalArgumentException("client streams shouldn't have associated stream IDs");
                                    }
                                    this.A.j(i10, i11, list);
                                }
                                if (z12) {
                                    this.A.flush();
                                }
                                return hVar;
                            } catch (Throwable th3) {
                                th = th3;
                            }
                        } catch (Throwable th4) {
                            th = th4;
                        }
                        th = th;
                        throw th;
                    }
                } catch (Throwable th5) {
                    th = th5;
                    throw th;
                }
            } catch (Throwable th6) {
                th = th6;
                throw th;
            }
        }
    }

    public final void A(@qd.l okhttp3.internal.http2.a connectionCode, @qd.l okhttp3.internal.http2.a streamCode, @qd.m IOException iOException) {
        int i10;
        Object[] array;
        Intrinsics.p(connectionCode, "connectionCode");
        Intrinsics.p(streamCode, "streamCode");
        if (gc.f.f98161h && Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + this);
        }
        try {
            M0(connectionCode);
        } catch (IOException unused) {
        }
        synchronized (this) {
            try {
                if (this.f115211c.isEmpty()) {
                    array = null;
                } else {
                    array = this.f115211c.values().toArray(new okhttp3.internal.http2.h[0]);
                    this.f115211c.clear();
                }
                Unit unit = Unit.f107790a;
            } catch (Throwable th) {
                throw th;
            }
        }
        okhttp3.internal.http2.h[] hVarArr = (okhttp3.internal.http2.h[]) array;
        if (hVarArr != null) {
            for (okhttp3.internal.http2.h hVar : hVarArr) {
                try {
                    hVar.d(streamCode, iOException);
                } catch (IOException unused2) {
                }
            }
        }
        try {
            this.A.close();
        } catch (IOException unused3) {
        }
        try {
            this.f115234z.close();
        } catch (IOException unused4) {
        }
        this.f115217i.u();
        this.f115218j.u();
        this.f115219k.u();
    }

    public final boolean D() {
        return this.f115209a;
    }

    public final void E0(int i10) {
        this.f115214f = i10;
    }

    @qd.l
    public final String H() {
        return this.f115212d;
    }

    public final void H0(@qd.l okhttp3.internal.http2.l lVar) {
        Intrinsics.p(lVar, "<set-?>");
        this.f115229u = lVar;
    }

    public final int K() {
        return this.f115213e;
    }

    public final void K0(@qd.l okhttp3.internal.http2.l settings) throws IOException {
        Intrinsics.p(settings, "settings");
        synchronized (this.A) {
            synchronized (this) {
                if (this.f115215g) {
                    throw new ConnectionShutdownException();
                }
                this.f115228t.j(settings);
                Unit unit = Unit.f107790a;
            }
            this.A.h(settings);
        }
    }

    @qd.l
    public final c L() {
        return this.f115210b;
    }

    public final void M0(@qd.l okhttp3.internal.http2.a statusCode) throws IOException {
        Intrinsics.p(statusCode, "statusCode");
        synchronized (this.A) {
            Ref.IntRef intRef = new Ref.IntRef();
            synchronized (this) {
                if (this.f115215g) {
                    return;
                }
                this.f115215g = true;
                int i10 = this.f115213e;
                intRef.f108334a = i10;
                Unit unit = Unit.f107790a;
                this.A.e(i10, statusCode, gc.f.f98154a);
            }
        }
    }

    public final int N() {
        return this.f115214f;
    }

    @JvmOverloads
    public final void N0() throws IOException {
        U0(this, false, null, 3, null);
    }

    @qd.l
    public final okhttp3.internal.http2.l P() {
        return this.f115228t;
    }

    @qd.l
    public final okhttp3.internal.http2.l Q() {
        return this.f115229u;
    }

    public final long R() {
        return this.f115231w;
    }

    @JvmOverloads
    public final void R0(boolean z10) throws IOException {
        U0(this, z10, null, 2, null);
    }

    @JvmOverloads
    public final void S0(boolean z10, @qd.l okhttp3.internal.concurrent.d taskRunner) throws IOException {
        Intrinsics.p(taskRunner, "taskRunner");
        if (z10) {
            this.A.L0();
            this.A.h(this.f115228t);
            if (this.f115228t.e() != 65535) {
                this.A.q(0, r5 - 65535);
            }
        }
        taskRunner.j().n(new c.b(this.f115212d, true, this.B), 0L);
    }

    public final long T() {
        return this.f115230v;
    }

    @qd.l
    public final d V() {
        return this.B;
    }

    public final synchronized void V0(long j10) {
        long j11 = this.f115230v + j10;
        this.f115230v = j11;
        long j12 = j11 - this.f115231w;
        if (j12 >= this.f115228t.e() / 2) {
            y1(0, j12);
            this.f115231w += j12;
        }
    }

    @qd.l
    public final Socket W() {
        return this.f115234z;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0035, code lost:
    
        r2 = java.lang.Math.min((int) java.lang.Math.min(r12, r6 - r4), r8.A.J3());
        r6 = r2;
        r8.f115232x += r6;
        r4 = kotlin.Unit.f107790a;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void W0(int i10, boolean z10, @qd.m okio.l lVar, long j10) throws IOException {
        int iMin;
        long j11;
        if (j10 == 0) {
            this.A.S2(z10, i10, lVar, 0);
            return;
        }
        while (j10 > 0) {
            synchronized (this) {
                while (true) {
                    try {
                        try {
                            long j12 = this.f115232x;
                            long j13 = this.f115233y;
                            if (j12 < j13) {
                                break;
                            } else {
                                if (!this.f115211c.containsKey(Integer.valueOf(i10))) {
                                    throw new IOException("stream closed");
                                }
                                wait();
                            }
                        } catch (InterruptedException unused) {
                            Thread.currentThread().interrupt();
                            throw new InterruptedIOException();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    throw th;
                }
            }
            j10 -= j11;
            this.A.S2(z10 && j10 == 0, i10, lVar, iMin);
        }
    }

    @qd.m
    public final synchronized okhttp3.internal.http2.h Z(int i10) {
        return this.f115211c.get(Integer.valueOf(i10));
    }

    @qd.l
    public final Map<Integer, okhttp3.internal.http2.h> a0() {
        return this.f115211c;
    }

    public final long b0() {
        return this.f115233y;
    }

    public final void b1(int i10, boolean z10, @qd.l List<okhttp3.internal.http2.b> alternating) throws IOException {
        Intrinsics.p(alternating, "alternating");
        this.A.f(z10, i10, alternating);
    }

    public final long c0() {
        return this.f115232x;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        A(okhttp3.internal.http2.a.NO_ERROR, okhttp3.internal.http2.a.CANCEL, null);
    }

    @qd.l
    public final okhttp3.internal.http2.i d0() {
        return this.A;
    }

    public final synchronized boolean e0(long j10) {
        if (this.f115215g) {
            return false;
        }
        if (this.f115224p < this.f115223o) {
            if (j10 >= this.f115227s) {
                return false;
            }
        }
        return true;
    }

    public final void flush() throws IOException {
        this.A.flush();
    }

    @qd.l
    public final okhttp3.internal.http2.h g0(@qd.l List<okhttp3.internal.http2.b> requestHeaders, boolean z10) throws IOException {
        Intrinsics.p(requestHeaders, "requestHeaders");
        return f0(0, requestHeaders, z10);
    }

    public final void g1() throws InterruptedException {
        synchronized (this) {
            this.f115225q++;
        }
        h1(false, 3, 1330343787);
    }

    public final void h1(boolean z10, int i10, int i11) {
        try {
            this.A.l(z10, i10, i11);
        } catch (IOException e10) {
            C(e10);
        }
    }

    public final synchronized int k0() {
        return this.f115211c.size();
    }

    public final void l0(int i10, @qd.l n source, int i11, boolean z10) throws IOException {
        Intrinsics.p(source, "source");
        okio.l lVar = new okio.l();
        long j10 = i11;
        source.M3(j10);
        source.D4(lVar, j10);
        this.f115218j.n(new C1263e(this.f115212d + '[' + i10 + "] onData", true, this, i10, lVar, i11, z10), 0L);
    }

    public final void m0(int i10, @qd.l List<okhttp3.internal.http2.b> requestHeaders, boolean z10) {
        Intrinsics.p(requestHeaders, "requestHeaders");
        this.f115218j.n(new f(this.f115212d + '[' + i10 + "] onHeaders", true, this, i10, requestHeaders, z10), 0L);
    }

    public final void m1() throws InterruptedException {
        g1();
        z();
    }

    public final void n0(int i10, @qd.l List<okhttp3.internal.http2.b> requestHeaders) throws Throwable {
        Throwable th;
        Intrinsics.p(requestHeaders, "requestHeaders");
        synchronized (this) {
            try {
                if (!this.C.contains(Integer.valueOf(i10))) {
                    this.C.add(Integer.valueOf(i10));
                    this.f115218j.n(new g(this.f115212d + '[' + i10 + "] onRequest", true, this, i10, requestHeaders), 0L);
                    return;
                }
                try {
                    u1(i10, okhttp3.internal.http2.a.PROTOCOL_ERROR);
                    return;
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Throwable th3) {
                th = th3;
            }
            throw th;
        }
    }

    public final void o0(int i10, @qd.l okhttp3.internal.http2.a errorCode) {
        Intrinsics.p(errorCode, "errorCode");
        this.f115218j.n(new h(this.f115212d + '[' + i10 + "] onReset", true, this, i10, errorCode), 0L);
    }

    @qd.l
    public final okhttp3.internal.http2.h p0(int i10, @qd.l List<okhttp3.internal.http2.b> requestHeaders, boolean z10) throws IOException {
        Intrinsics.p(requestHeaders, "requestHeaders");
        if (this.f115209a) {
            throw new IllegalStateException("Client cannot push requests.");
        }
        return f0(i10, requestHeaders, z10);
    }

    public final boolean q0(int i10) {
        return i10 != 0 && (i10 & 1) == 0;
    }

    public final void r1(int i10, @qd.l okhttp3.internal.http2.a statusCode) throws IOException {
        Intrinsics.p(statusCode, "statusCode");
        this.A.g(i10, statusCode);
    }

    @qd.m
    public final synchronized okhttp3.internal.http2.h t0(int i10) {
        okhttp3.internal.http2.h hVarRemove;
        hVarRemove = this.f115211c.remove(Integer.valueOf(i10));
        notifyAll();
        return hVarRemove;
    }

    public final void u1(int i10, @qd.l okhttp3.internal.http2.a errorCode) {
        Intrinsics.p(errorCode, "errorCode");
        this.f115217i.n(new k(this.f115212d + '[' + i10 + "] writeSynReset", true, this, i10, errorCode), 0L);
    }

    public final void v0() {
        synchronized (this) {
            long j10 = this.f115224p;
            long j11 = this.f115223o;
            if (j10 < j11) {
                return;
            }
            this.f115223o = j11 + 1;
            this.f115227s = System.nanoTime() + ((long) 1000000000);
            Unit unit = Unit.f107790a;
            this.f115217i.n(new i(android.support.v4.media.c.a(new StringBuilder(), this.f115212d, " ping"), true, this), 0L);
        }
    }

    public final void w0(int i10) {
        this.f115213e = i10;
    }

    public final void y1(int i10, long j10) {
        this.f115217i.n(new l(this.f115212d + '[' + i10 + "] windowUpdate", true, this, i10, j10), 0L);
    }

    public final synchronized void z() throws InterruptedException {
        while (this.f115226r < this.f115225q) {
            wait();
        }
    }
}