package okio.internal;

import android.support.v4.media.session.PlaybackStateCompat;
import androidx.camera.camera2.internal.u;
import androidx.compose.runtime.snapshots.p0;
import java.io.EOFException;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.CharsKt;
import kotlin.text.Charsets;
import okio.a1;
import okio.f1;
import okio.m0;
import okio.q0;
import okio.t0;
import okio.w0;

/* JADX INFO: compiled from: RealBufferedSource.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\n\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a$\u0010\u0005\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0080\b¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0014\u0010\b\u001a\u00020\u0007*\u00020\u0000H\u0080\b¢\u0006\u0004\b\b\u0010\t\u001a\u001c\u0010\u000b\u001a\u00020\n*\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\u0080\b¢\u0006\u0004\b\u000b\u0010\f\u001a\u001c\u0010\r\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\u0080\b¢\u0006\u0004\b\r\u0010\u000e\u001a\u0014\u0010\u0010\u001a\u00020\u000f*\u00020\u0000H\u0080\b¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0014\u0010\u0013\u001a\u00020\u0012*\u00020\u0000H\u0080\b¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u001c\u0010\u0015\u001a\u00020\u0012*\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\u0080\b¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u001c\u0010\u001a\u001a\u00020\u0019*\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u0017H\u0080\b¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u0014\u0010\u001d\u001a\u00020\u001c*\u00020\u0000H\u0080\b¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u001c\u0010\u001f\u001a\u00020\u001c*\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\u0080\b¢\u0006\u0004\b\u001f\u0010 \u001a\u001c\u0010!\u001a\u00020\n*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u001cH\u0080\b¢\u0006\u0004\b!\u0010\"\u001a,\u0010$\u001a\u00020\u0019*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u001c2\u0006\u0010#\u001a\u00020\u00192\u0006\u0010\u0004\u001a\u00020\u0019H\u0080\b¢\u0006\u0004\b$\u0010%\u001a$\u0010&\u001a\u00020\n*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0080\b¢\u0006\u0004\b&\u0010'\u001a\u001c\u0010)\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020(H\u0080\b¢\u0006\u0004\b)\u0010*\u001a\u0014\u0010,\u001a\u00020+*\u00020\u0000H\u0080\b¢\u0006\u0004\b,\u0010-\u001a\u001c\u0010.\u001a\u00020+*\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\u0080\b¢\u0006\u0004\b.\u0010/\u001a\u0016\u00100\u001a\u0004\u0018\u00010+*\u00020\u0000H\u0080\b¢\u0006\u0004\b0\u0010-\u001a\u001c\u00102\u001a\u00020+*\u00020\u00002\u0006\u00101\u001a\u00020\u0003H\u0080\b¢\u0006\u0004\b2\u0010/\u001a\u0014\u00103\u001a\u00020\u0019*\u00020\u0000H\u0080\b¢\u0006\u0004\b3\u00104\u001a\u0014\u00106\u001a\u000205*\u00020\u0000H\u0080\b¢\u0006\u0004\b6\u00107\u001a\u0014\u00108\u001a\u000205*\u00020\u0000H\u0080\b¢\u0006\u0004\b8\u00107\u001a\u0014\u00109\u001a\u00020\u0019*\u00020\u0000H\u0080\b¢\u0006\u0004\b9\u00104\u001a\u0014\u0010:\u001a\u00020\u0019*\u00020\u0000H\u0080\b¢\u0006\u0004\b:\u00104\u001a\u0014\u0010;\u001a\u00020\u0003*\u00020\u0000H\u0080\b¢\u0006\u0004\b;\u0010<\u001a\u0014\u0010=\u001a\u00020\u0003*\u00020\u0000H\u0080\b¢\u0006\u0004\b=\u0010<\u001a\u0014\u0010>\u001a\u00020\u0003*\u00020\u0000H\u0080\b¢\u0006\u0004\b>\u0010<\u001a\u0014\u0010?\u001a\u00020\u0003*\u00020\u0000H\u0080\b¢\u0006\u0004\b?\u0010<\u001a\u001c\u0010@\u001a\u00020\n*\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\u0080\b¢\u0006\u0004\b@\u0010\f\u001a,\u0010C\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\b\u001a\u00020\u000f2\u0006\u0010A\u001a\u00020\u00032\u0006\u0010B\u001a\u00020\u0003H\u0080\b¢\u0006\u0004\bC\u0010D\u001a$\u0010F\u001a\u00020\u0003*\u00020\u00002\u0006\u0010E\u001a\u00020\u00122\u0006\u0010A\u001a\u00020\u0003H\u0080\b¢\u0006\u0004\bF\u0010G\u001a$\u0010I\u001a\u00020\u0003*\u00020\u00002\u0006\u0010H\u001a\u00020\u00122\u0006\u0010A\u001a\u00020\u0003H\u0080\b¢\u0006\u0004\bI\u0010G\u001a4\u0010K\u001a\u00020\u0007*\u00020\u00002\u0006\u0010#\u001a\u00020\u00032\u0006\u0010E\u001a\u00020\u00122\u0006\u0010J\u001a\u00020\u00192\u0006\u0010\u0004\u001a\u00020\u0019H\u0080\b¢\u0006\u0004\bK\u0010L\u001a\u0014\u0010N\u001a\u00020M*\u00020\u0000H\u0080\b¢\u0006\u0004\bN\u0010O\u001a\u0014\u0010P\u001a\u00020\n*\u00020\u0000H\u0080\b¢\u0006\u0004\bP\u0010Q\u001a\u0014\u0010S\u001a\u00020R*\u00020\u0000H\u0080\b¢\u0006\u0004\bS\u0010T\u001a\u0014\u0010U\u001a\u00020+*\u00020\u0000H\u0080\b¢\u0006\u0004\bU\u0010-¨\u0006V"}, d2 = {"Lokio/w0;", "Lokio/l;", "sink", "", "byteCount", "i", "(Lokio/w0;Lokio/l;J)J", "", "b", "(Lokio/w0;)Z", "", "F", "(Lokio/w0;J)V", "E", "(Lokio/w0;J)Z", "", "k", "(Lokio/w0;)B", "Lokio/o;", "n", "(Lokio/w0;)Lokio/o;", "o", "(Lokio/w0;J)Lokio/o;", "Lokio/q0;", "options", "", "G", "(Lokio/w0;Lokio/q0;)I", "", "l", "(Lokio/w0;)[B", "m", "(Lokio/w0;J)[B", "r", "(Lokio/w0;[B)V", "offset", "h", "(Lokio/w0;[BII)I", "q", "(Lokio/w0;Lokio/l;J)V", "Lokio/a1;", "j", "(Lokio/w0;Lokio/a1;)J", "", "z", "(Lokio/w0;)Ljava/lang/String;", "A", "(Lokio/w0;J)Ljava/lang/String;", "C", "limit", "D", "B", "(Lokio/w0;)I", "", "x", "(Lokio/w0;)S", "y", "t", "u", "v", "(Lokio/w0;)J", "w", "p", "s", "H", "fromIndex", "toIndex", "c", "(Lokio/w0;BJJ)J", "bytes", "d", "(Lokio/w0;Lokio/o;J)J", "targetBytes", "e", "bytesOffset", "g", "(Lokio/w0;JLokio/o;II)Z", "Lokio/n;", "f", "(Lokio/w0;)Lokio/n;", "a", "(Lokio/w0;)V", "Lokio/f1;", "I", "(Lokio/w0;)Lokio/f1;", "J", "okio"}, k = 2, mv = {1, 9, 0}, xi = 48)
@JvmName(name = "-RealBufferedSource")
@SourceDebugExtension({"SMAP\nRealBufferedSource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RealBufferedSource.kt\nokio/internal/-RealBufferedSource\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 RealBufferedSource.kt\nokio/RealBufferedSource\n+ 4 Util.kt\nokio/-SegmentedByteString\n*L\n1#1,404:1\n1#2:405\n62#3:406\n62#3:407\n62#3:408\n62#3:409\n62#3:410\n62#3:411\n62#3:412\n62#3:413\n62#3:414\n62#3:415\n62#3:416\n62#3:417\n62#3:418\n62#3:419\n62#3:420\n62#3:421\n62#3:422\n62#3:423\n62#3:424\n62#3:425\n62#3:426\n62#3:427\n62#3:428\n62#3:430\n62#3:431\n62#3:432\n62#3:433\n62#3:434\n62#3:435\n62#3:436\n62#3:437\n62#3:438\n62#3:439\n62#3:440\n62#3:441\n62#3:442\n62#3:443\n62#3:444\n62#3:445\n62#3:446\n62#3:447\n62#3:448\n62#3:449\n62#3:451\n62#3:452\n62#3:453\n62#3:454\n62#3:455\n62#3:456\n62#3:457\n62#3:458\n62#3:459\n62#3:460\n62#3:461\n62#3:462\n62#3:463\n62#3:464\n62#3:465\n62#3:466\n62#3:467\n62#3:468\n62#3:469\n62#3:470\n62#3:471\n62#3:472\n62#3:473\n62#3:474\n62#3:475\n62#3:476\n62#3:477\n89#4:429\n89#4:450\n*S KotlinDebug\n*F\n+ 1 RealBufferedSource.kt\nokio/internal/-RealBufferedSource\n*L\n41#1:406\n43#1:407\n47#1:408\n48#1:409\n53#1:410\n63#1:411\n64#1:412\n71#1:413\n75#1:414\n76#1:415\n81#1:416\n88#1:417\n95#1:418\n100#1:419\n108#1:420\n109#1:421\n114#1:422\n123#1:423\n124#1:424\n131#1:425\n137#1:426\n139#1:427\n143#1:428\n144#1:430\n152#1:431\n156#1:432\n161#1:433\n162#1:434\n165#1:435\n168#1:436\n169#1:437\n170#1:438\n176#1:439\n177#1:440\n182#1:441\n189#1:442\n190#1:443\n195#1:444\n203#1:445\n205#1:446\n206#1:447\n208#1:448\n211#1:449\n213#1:451\n221#1:452\n228#1:453\n233#1:454\n238#1:455\n243#1:456\n248#1:457\n253#1:458\n258#1:459\n266#1:460\n277#1:461\n285#1:462\n299#1:463\n306#1:464\n309#1:465\n310#1:466\n321#1:467\n326#1:468\n327#1:469\n340#1:470\n343#1:471\n344#1:472\n356#1:473\n359#1:474\n360#1:475\n385#1:476\n398#1:477\n143#1:429\n211#1:450\n*E\n"})
public final class g {
    @qd.l
    public static final String A(@qd.l w0 w0Var, long j10) throws EOFException {
        Intrinsics.p(w0Var, "<this>");
        w0Var.M3(j10);
        okio.l lVar = w0Var.f115980b;
        lVar.getClass();
        return lVar.t2(j10, Charsets.f108688b);
    }

    public static final int B(@qd.l w0 w0Var) throws EOFException {
        Intrinsics.p(w0Var, "<this>");
        w0Var.M3(1L);
        byte bY = w0Var.f115980b.y(0L);
        if ((bY & 224) == 192) {
            w0Var.M3(2L);
        } else if ((bY & 240) == 224) {
            w0Var.M3(3L);
        } else if ((bY & 248) == 240) {
            w0Var.M3(4L);
        }
        return w0Var.f115980b.f2();
    }

    @qd.m
    public static final String C(@qd.l w0 w0Var) {
        Intrinsics.p(w0Var, "<this>");
        long jT1 = w0Var.t1((byte) 10);
        if (jT1 != -1) {
            return a.j0(w0Var.f115980b, jT1);
        }
        if (w0Var.f115980b.size() != 0) {
            return w0Var.v1(w0Var.f115980b.size());
        }
        return null;
    }

    @qd.l
    public static final String D(@qd.l w0 w0Var, long j10) throws EOFException {
        Intrinsics.p(w0Var, "<this>");
        if (j10 < 0) {
            throw new IllegalArgumentException(u.a("limit < 0: ", j10).toString());
        }
        long j11 = j10 == Long.MAX_VALUE ? Long.MAX_VALUE : j10 + 1;
        long jU2 = w0Var.U2((byte) 10, 0L, j11);
        if (jU2 != -1) {
            return a.j0(w0Var.f115980b, jU2);
        }
        if (j11 < Long.MAX_VALUE && w0Var.request(j11) && w0Var.f115980b.y(j11 - 1) == 13 && w0Var.request(j11 + 1) && w0Var.f115980b.y(j11) == 10) {
            return a.j0(w0Var.f115980b, j11);
        }
        okio.l lVar = new okio.l();
        okio.l lVar2 = w0Var.f115980b;
        lVar2.o(lVar, 0L, Math.min(32, lVar2.size()));
        throw new EOFException("\\n not found: limit=" + Math.min(w0Var.f115980b.size(), j10) + " content=" + lVar.j2().u() + (char) 8230);
    }

    public static final boolean E(@qd.l w0 w0Var, long j10) {
        Intrinsics.p(w0Var, "<this>");
        if (j10 < 0) {
            throw new IllegalArgumentException(u.a("byteCount < 0: ", j10).toString());
        }
        if (w0Var.f115981c) {
            throw new IllegalStateException("closed");
        }
        while (w0Var.f115980b.size() < j10) {
            if (w0Var.f115979a.D4(w0Var.f115980b, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
                return false;
            }
        }
        return true;
    }

    public static final void F(@qd.l w0 w0Var, long j10) throws EOFException {
        Intrinsics.p(w0Var, "<this>");
        if (!w0Var.request(j10)) {
            throw new EOFException();
        }
    }

    public static final int G(@qd.l w0 w0Var, @qd.l q0 options) throws EOFException {
        Intrinsics.p(w0Var, "<this>");
        Intrinsics.p(options, "options");
        if (w0Var.f115981c) {
            throw new IllegalStateException("closed");
        }
        do {
            int iL0 = a.l0(w0Var.f115980b, options, true);
            if (iL0 != -2) {
                if (iL0 == -1) {
                    return -1;
                }
                w0Var.f115980b.skip(options.l()[iL0].s());
                return iL0;
            }
        } while (w0Var.f115979a.D4(w0Var.f115980b, PlaybackStateCompat.ACTION_PLAY_FROM_URI) != -1);
        return -1;
    }

    public static final void H(@qd.l w0 w0Var, long j10) throws EOFException {
        Intrinsics.p(w0Var, "<this>");
        if (w0Var.f115981c) {
            throw new IllegalStateException("closed");
        }
        while (j10 > 0) {
            if (w0Var.f115980b.size() == 0 && w0Var.f115979a.D4(w0Var.f115980b, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
                throw new EOFException();
            }
            long jMin = Math.min(j10, w0Var.f115980b.size());
            w0Var.f115980b.skip(jMin);
            j10 -= jMin;
        }
    }

    @qd.l
    public static final f1 I(@qd.l w0 w0Var) {
        Intrinsics.p(w0Var, "<this>");
        return w0Var.f115979a.I();
    }

    @qd.l
    public static final String J(@qd.l w0 w0Var) {
        Intrinsics.p(w0Var, "<this>");
        return "buffer(" + w0Var.f115979a + ')';
    }

    public static final void a(@qd.l w0 w0Var) throws IOException {
        Intrinsics.p(w0Var, "<this>");
        if (w0Var.f115981c) {
            return;
        }
        w0Var.f115981c = true;
        w0Var.f115979a.close();
        w0Var.f115980b.c();
    }

    public static final boolean b(@qd.l w0 w0Var) {
        Intrinsics.p(w0Var, "<this>");
        if (w0Var.f115981c) {
            throw new IllegalStateException("closed");
        }
        return w0Var.f115980b.c4() && w0Var.f115979a.D4(w0Var.f115980b, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1;
    }

    public static final long c(@qd.l w0 w0Var, byte b10, long j10, long j11) {
        Intrinsics.p(w0Var, "<this>");
        if (w0Var.f115981c) {
            throw new IllegalStateException("closed");
        }
        if (0 > j10 || j10 > j11) {
            StringBuilder sbA = p0.a("fromIndex=", j10, " toIndex=");
            sbA.append(j11);
            throw new IllegalArgumentException(sbA.toString().toString());
        }
        long jMax = j10;
        while (jMax < j11) {
            byte b11 = b10;
            long j12 = j11;
            long jU2 = w0Var.f115980b.U2(b11, jMax, j12);
            if (jU2 != -1) {
                return jU2;
            }
            long size = w0Var.f115980b.size();
            if (size >= j12 || w0Var.f115979a.D4(w0Var.f115980b, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
                break;
            }
            jMax = Math.max(jMax, size);
            b10 = b11;
            j11 = j12;
        }
        return -1L;
    }

    public static final long d(@qd.l w0 w0Var, @qd.l okio.o bytes, long j10) throws IOException {
        Intrinsics.p(w0Var, "<this>");
        Intrinsics.p(bytes, "bytes");
        if (w0Var.f115981c) {
            throw new IllegalStateException("closed");
        }
        while (true) {
            long jY0 = w0Var.f115980b.y0(bytes, j10);
            if (jY0 != -1) {
                return jY0;
            }
            long size = w0Var.f115980b.size();
            if (w0Var.f115979a.D4(w0Var.f115980b, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
                return -1L;
            }
            j10 = Math.max(j10, (size - ((long) bytes.s())) + 1);
        }
    }

    public static final long e(@qd.l w0 w0Var, @qd.l okio.o targetBytes, long j10) {
        Intrinsics.p(w0Var, "<this>");
        Intrinsics.p(targetBytes, "targetBytes");
        if (w0Var.f115981c) {
            throw new IllegalStateException("closed");
        }
        while (true) {
            long jQ1 = w0Var.f115980b.q1(targetBytes, j10);
            if (jQ1 != -1) {
                return jQ1;
            }
            long size = w0Var.f115980b.size();
            if (w0Var.f115979a.D4(w0Var.f115980b, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
                return -1L;
            }
            j10 = Math.max(j10, size);
        }
    }

    @qd.l
    public static final okio.n f(@qd.l w0 w0Var) {
        Intrinsics.p(w0Var, "<this>");
        return m0.e(new t0(w0Var));
    }

    public static final boolean g(@qd.l w0 w0Var, long j10, @qd.l okio.o bytes, int i10, int i11) {
        Intrinsics.p(w0Var, "<this>");
        Intrinsics.p(bytes, "bytes");
        if (w0Var.f115981c) {
            throw new IllegalStateException("closed");
        }
        if (j10 < 0 || i10 < 0 || i11 < 0 || bytes.s() - i10 < i11) {
            return false;
        }
        for (int i12 = 0; i12 < i11; i12++) {
            long j11 = ((long) i12) + j10;
            if (!w0Var.request(1 + j11) || w0Var.f115980b.y(j11) != bytes.G(i10 + i12)) {
                return false;
            }
        }
        return true;
    }

    public static final int h(@qd.l w0 w0Var, @qd.l byte[] sink, int i10, int i11) {
        Intrinsics.p(w0Var, "<this>");
        Intrinsics.p(sink, "sink");
        long j10 = i11;
        okio.i.e(sink.length, i10, j10);
        if (w0Var.f115980b.size() == 0) {
            if (i11 == 0) {
                return 0;
            }
            if (w0Var.f115979a.D4(w0Var.f115980b, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
                return -1;
            }
        }
        return w0Var.f115980b.read(sink, i10, (int) Math.min(j10, w0Var.f115980b.size()));
    }

    public static final long i(@qd.l w0 w0Var, @qd.l okio.l sink, long j10) {
        Intrinsics.p(w0Var, "<this>");
        Intrinsics.p(sink, "sink");
        if (j10 < 0) {
            throw new IllegalArgumentException(u.a("byteCount < 0: ", j10).toString());
        }
        if (w0Var.f115981c) {
            throw new IllegalStateException("closed");
        }
        if (w0Var.f115980b.size() == 0) {
            if (j10 == 0) {
                return 0L;
            }
            if (w0Var.f115979a.D4(w0Var.f115980b, PlaybackStateCompat.ACTION_PLAY_FROM_URI) == -1) {
                return -1L;
            }
        }
        return w0Var.f115980b.D4(sink, Math.min(j10, w0Var.f115980b.size()));
    }

    public static final long j(@qd.l w0 w0Var, @qd.l a1 sink) throws IOException {
        Intrinsics.p(w0Var, "<this>");
        Intrinsics.p(sink, "sink");
        long j10 = 0;
        while (w0Var.f115979a.D4(w0Var.f115980b, PlaybackStateCompat.ACTION_PLAY_FROM_URI) != -1) {
            long jE = w0Var.f115980b.e();
            if (jE > 0) {
                j10 += jE;
                sink.m3(w0Var.f115980b, jE);
            }
        }
        if (w0Var.f115980b.size() <= 0) {
            return j10;
        }
        long size = w0Var.f115980b.size() + j10;
        okio.l lVar = w0Var.f115980b;
        sink.m3(lVar, lVar.size());
        return size;
    }

    public static final byte k(@qd.l w0 w0Var) throws EOFException {
        Intrinsics.p(w0Var, "<this>");
        w0Var.M3(1L);
        return w0Var.f115980b.readByte();
    }

    @qd.l
    public static final byte[] l(@qd.l w0 w0Var) throws IOException {
        Intrinsics.p(w0Var, "<this>");
        w0Var.f115980b.o3(w0Var.f115979a);
        return w0Var.f115980b.L1();
    }

    @qd.l
    public static final byte[] m(@qd.l w0 w0Var, long j10) throws EOFException {
        Intrinsics.p(w0Var, "<this>");
        w0Var.M3(j10);
        return w0Var.f115980b.y3(j10);
    }

    @qd.l
    public static final okio.o n(@qd.l w0 w0Var) throws IOException {
        Intrinsics.p(w0Var, "<this>");
        w0Var.f115980b.o3(w0Var.f115979a);
        return w0Var.f115980b.j2();
    }

    @qd.l
    public static final okio.o o(@qd.l w0 w0Var, long j10) throws EOFException {
        Intrinsics.p(w0Var, "<this>");
        w0Var.M3(j10);
        return w0Var.f115980b.C1(j10);
    }

    public static final long p(@qd.l w0 w0Var) throws EOFException {
        byte bY;
        Intrinsics.p(w0Var, "<this>");
        w0Var.M3(1L);
        long j10 = 0;
        while (true) {
            long j11 = j10 + 1;
            if (!w0Var.request(j11)) {
                break;
            }
            bY = w0Var.f115980b.y(j10);
            if ((bY < 48 || bY > 57) && !(j10 == 0 && bY == 45)) {
                break;
            }
            j10 = j11;
        }
        if (j10 == 0) {
            CharsKt.a(16);
            String string = Integer.toString(bY, 16);
            Intrinsics.o(string, "toString(...)");
            throw new NumberFormatException("Expected a digit or '-' but was 0x".concat(string));
        }
        return w0Var.f115980b.h4();
    }

    public static final void q(@qd.l w0 w0Var, @qd.l okio.l sink, long j10) throws IOException {
        Intrinsics.p(w0Var, "<this>");
        Intrinsics.p(sink, "sink");
        try {
            w0Var.M3(j10);
            w0Var.f115980b.T2(sink, j10);
        } catch (EOFException e10) {
            sink.o3(w0Var.f115980b);
            throw e10;
        }
    }

    public static final void r(@qd.l w0 w0Var, @qd.l byte[] sink) throws EOFException {
        Intrinsics.p(w0Var, "<this>");
        Intrinsics.p(sink, "sink");
        try {
            w0Var.M3(sink.length);
            w0Var.f115980b.readFully(sink);
        } catch (EOFException e10) {
            int i10 = 0;
            while (w0Var.f115980b.size() > 0) {
                okio.l lVar = w0Var.f115980b;
                int i11 = lVar.read(sink, i10, (int) lVar.size());
                if (i11 == -1) {
                    throw new AssertionError();
                }
                i10 += i11;
            }
            throw e10;
        }
    }

    public static final long s(@qd.l w0 w0Var) throws EOFException {
        byte bY;
        Intrinsics.p(w0Var, "<this>");
        w0Var.M3(1L);
        int i10 = 0;
        while (true) {
            int i11 = i10 + 1;
            if (!w0Var.request(i11)) {
                break;
            }
            bY = w0Var.f115980b.y(i10);
            if ((bY < 48 || bY > 57) && ((bY < 97 || bY > 102) && (bY < 65 || bY > 70))) {
                break;
            }
            i10 = i11;
        }
        if (i10 == 0) {
            CharsKt.a(16);
            String string = Integer.toString(bY, 16);
            Intrinsics.o(string, "toString(...)");
            throw new NumberFormatException("Expected leading [0-9a-fA-F] character but was 0x".concat(string));
        }
        return w0Var.f115980b.D2();
    }

    public static final int t(@qd.l w0 w0Var) throws EOFException {
        Intrinsics.p(w0Var, "<this>");
        w0Var.M3(4L);
        return w0Var.f115980b.readInt();
    }

    public static final int u(@qd.l w0 w0Var) throws EOFException {
        Intrinsics.p(w0Var, "<this>");
        w0Var.M3(4L);
        return w0Var.f115980b.z4();
    }

    public static final long v(@qd.l w0 w0Var) throws EOFException {
        Intrinsics.p(w0Var, "<this>");
        w0Var.M3(8L);
        return w0Var.f115980b.readLong();
    }

    public static final long w(@qd.l w0 w0Var) throws EOFException {
        Intrinsics.p(w0Var, "<this>");
        w0Var.M3(8L);
        return w0Var.f115980b.o1();
    }

    public static final short x(@qd.l w0 w0Var) throws EOFException {
        Intrinsics.p(w0Var, "<this>");
        w0Var.M3(2L);
        return w0Var.f115980b.readShort();
    }

    public static final short y(@qd.l w0 w0Var) throws EOFException {
        Intrinsics.p(w0Var, "<this>");
        w0Var.M3(2L);
        return w0Var.f115980b.l1();
    }

    @qd.l
    public static final String z(@qd.l w0 w0Var) throws IOException {
        Intrinsics.p(w0Var, "<this>");
        w0Var.f115980b.o3(w0Var.f115979a);
        return w0Var.f115980b.r2();
    }
}