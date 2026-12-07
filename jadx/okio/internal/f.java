package okio.internal;

import android.support.v4.media.session.PlaybackStateCompat;
import java.io.EOFException;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okio.a1;
import okio.c1;
import okio.f1;
import okio.v0;

/* JADX INFO: compiled from: RealBufferedSink.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a$\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0080\b¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u001c\u0010\u000b\u001a\u00020\n*\u00020\u00002\u0006\u0010\t\u001a\u00020\bH\u0080\b¢\u0006\u0004\b\u000b\u0010\f\u001a,\u0010\u000f\u001a\u00020\n*\u00020\u00002\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\rH\u0080\b¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u001c\u0010\u0013\u001a\u00020\n*\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u0011H\u0080\b¢\u0006\u0004\b\u0013\u0010\u0014\u001a,\u0010\u0017\u001a\u00020\n*\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\rH\u0080\b¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u001c\u0010\u001a\u001a\u00020\n*\u00020\u00002\u0006\u0010\u0019\u001a\u00020\rH\u0080\b¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u001c\u0010\u001d\u001a\u00020\n*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u001cH\u0080\b¢\u0006\u0004\b\u001d\u0010\u001e\u001a,\u0010\u001f\u001a\u00020\n*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u001c2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\rH\u0080\b¢\u0006\u0004\b\u001f\u0010 \u001a\u001c\u0010\"\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020!H\u0080\b¢\u0006\u0004\b\"\u0010#\u001a$\u0010$\u001a\u00020\n*\u00020\u00002\u0006\u0010\u0002\u001a\u00020!2\u0006\u0010\u0004\u001a\u00020\u0003H\u0080\b¢\u0006\u0004\b$\u0010%\u001a\u001c\u0010'\u001a\u00020\n*\u00020\u00002\u0006\u0010&\u001a\u00020\rH\u0080\b¢\u0006\u0004\b'\u0010\u001b\u001a\u001c\u0010)\u001a\u00020\n*\u00020\u00002\u0006\u0010(\u001a\u00020\rH\u0080\b¢\u0006\u0004\b)\u0010\u001b\u001a\u001c\u0010*\u001a\u00020\n*\u00020\u00002\u0006\u0010(\u001a\u00020\rH\u0080\b¢\u0006\u0004\b*\u0010\u001b\u001a\u001c\u0010+\u001a\u00020\n*\u00020\u00002\u0006\u0010$\u001a\u00020\rH\u0080\b¢\u0006\u0004\b+\u0010\u001b\u001a\u001c\u0010,\u001a\u00020\n*\u00020\u00002\u0006\u0010$\u001a\u00020\rH\u0080\b¢\u0006\u0004\b,\u0010\u001b\u001a\u001c\u0010(\u001a\u00020\n*\u00020\u00002\u0006\u0010*\u001a\u00020\u0003H\u0080\b¢\u0006\u0004\b(\u0010-\u001a\u001c\u0010.\u001a\u00020\n*\u00020\u00002\u0006\u0010*\u001a\u00020\u0003H\u0080\b¢\u0006\u0004\b.\u0010-\u001a\u001c\u0010/\u001a\u00020\n*\u00020\u00002\u0006\u0010*\u001a\u00020\u0003H\u0080\b¢\u0006\u0004\b/\u0010-\u001a\u001c\u00100\u001a\u00020\n*\u00020\u00002\u0006\u0010*\u001a\u00020\u0003H\u0080\b¢\u0006\u0004\b0\u0010-\u001a\u0014\u00101\u001a\u00020\n*\u00020\u0000H\u0080\b¢\u0006\u0004\b1\u00102\u001a\u0014\u0010&\u001a\u00020\n*\u00020\u0000H\u0080\b¢\u0006\u0004\b&\u00102\u001a\u0014\u00103\u001a\u00020\u0005*\u00020\u0000H\u0080\b¢\u0006\u0004\b3\u00104\u001a\u0014\u00105\u001a\u00020\u0005*\u00020\u0000H\u0080\b¢\u0006\u0004\b5\u00104\u001a\u0014\u00107\u001a\u000206*\u00020\u0000H\u0080\b¢\u0006\u0004\b7\u00108\u001a\u0014\u00109\u001a\u00020\u0011*\u00020\u0000H\u0080\b¢\u0006\u0004\b9\u0010:¨\u0006;"}, d2 = {"Lokio/v0;", "Lokio/l;", "source", "", "byteCount", "", "l", "(Lokio/v0;Lokio/l;J)V", "Lokio/o;", "byteString", "Lokio/m;", "g", "(Lokio/v0;Lokio/o;)Lokio/m;", "", "offset", "h", "(Lokio/v0;Lokio/o;II)Lokio/m;", "", "string", "w", "(Lokio/v0;Ljava/lang/String;)Lokio/m;", "beginIndex", "endIndex", "x", "(Lokio/v0;Ljava/lang/String;II)Lokio/m;", "codePoint", "y", "(Lokio/v0;I)Lokio/m;", "", "j", "(Lokio/v0;[B)Lokio/m;", "k", "(Lokio/v0;[BII)Lokio/m;", "Lokio/c1;", "m", "(Lokio/v0;Lokio/c1;)J", "i", "(Lokio/v0;Lokio/c1;J)Lokio/m;", "b", "n", "s", "u", "v", "q", "r", "(Lokio/v0;J)Lokio/m;", "t", "o", "p", "c", "(Lokio/v0;)Lokio/m;", "d", "(Lokio/v0;)V", "a", "Lokio/f1;", "e", "(Lokio/v0;)Lokio/f1;", "f", "(Lokio/v0;)Ljava/lang/String;", "okio"}, k = 2, mv = {1, 9, 0}, xi = 48)
@JvmName(name = "-RealBufferedSink")
@SourceDebugExtension({"SMAP\nRealBufferedSink.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RealBufferedSink.kt\nokio/internal/-RealBufferedSink\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 RealBufferedSink.kt\nokio/RealBufferedSink\n*L\n1#1,219:1\n1#2:220\n51#3:221\n51#3:222\n51#3:223\n51#3:224\n51#3:225\n51#3:226\n51#3:227\n51#3:228\n51#3:229\n51#3:230\n51#3:231\n51#3:232\n51#3:233\n51#3:234\n51#3:235\n51#3:236\n51#3:237\n51#3:238\n51#3:239\n51#3:240\n51#3:241\n51#3:242\n51#3:243\n51#3:244\n51#3:245\n51#3:246\n51#3:247\n*S KotlinDebug\n*F\n+ 1 RealBufferedSink.kt\nokio/internal/-RealBufferedSink\n*L\n35#1:221\n41#1:222\n51#1:223\n57#1:224\n67#1:225\n73#1:226\n79#1:227\n89#1:228\n96#1:229\n107#1:230\n117#1:231\n123#1:232\n129#1:233\n135#1:234\n141#1:235\n147#1:236\n153#1:237\n159#1:238\n165#1:239\n171#1:240\n172#1:241\n178#1:242\n179#1:243\n185#1:244\n186#1:245\n198#1:246\n199#1:247\n*E\n"})
public final class f {
    public static final void a(@qd.l v0 v0Var) throws Throwable {
        Intrinsics.p(v0Var, "<this>");
        if (v0Var.f115975c) {
            return;
        }
        try {
            if (v0Var.f115974b.size() > 0) {
                a1 a1Var = v0Var.f115973a;
                okio.l lVar = v0Var.f115974b;
                a1Var.m3(lVar, lVar.size());
            }
            th = null;
        } catch (Throwable th) {
            th = th;
        }
        try {
            v0Var.f115973a.close();
        } catch (Throwable th2) {
            if (th == null) {
                th = th2;
            }
        }
        v0Var.f115975c = true;
        if (th != null) {
            throw th;
        }
    }

    @qd.l
    public static final okio.m b(@qd.l v0 v0Var) throws IOException {
        Intrinsics.p(v0Var, "<this>");
        if (v0Var.f115975c) {
            throw new IllegalStateException("closed");
        }
        long size = v0Var.f115974b.size();
        if (size > 0) {
            v0Var.f115973a.m3(v0Var.f115974b, size);
        }
        return v0Var;
    }

    @qd.l
    public static final okio.m c(@qd.l v0 v0Var) throws IOException {
        Intrinsics.p(v0Var, "<this>");
        if (v0Var.f115975c) {
            throw new IllegalStateException("closed");
        }
        long jE = v0Var.f115974b.e();
        if (jE > 0) {
            v0Var.f115973a.m3(v0Var.f115974b, jE);
        }
        return v0Var;
    }

    public static final void d(@qd.l v0 v0Var) throws IOException {
        Intrinsics.p(v0Var, "<this>");
        if (v0Var.f115975c) {
            throw new IllegalStateException("closed");
        }
        if (v0Var.f115974b.size() > 0) {
            a1 a1Var = v0Var.f115973a;
            okio.l lVar = v0Var.f115974b;
            a1Var.m3(lVar, lVar.size());
        }
        v0Var.f115973a.flush();
    }

    @qd.l
    public static final f1 e(@qd.l v0 v0Var) {
        Intrinsics.p(v0Var, "<this>");
        return v0Var.f115973a.I();
    }

    @qd.l
    public static final String f(@qd.l v0 v0Var) {
        Intrinsics.p(v0Var, "<this>");
        return "buffer(" + v0Var.f115973a + ')';
    }

    @qd.l
    public static final okio.m g(@qd.l v0 v0Var, @qd.l okio.o byteString) throws IOException {
        Intrinsics.p(v0Var, "<this>");
        Intrinsics.p(byteString, "byteString");
        if (v0Var.f115975c) {
            throw new IllegalStateException("closed");
        }
        v0Var.f115974b.k0(byteString);
        v0Var.W2();
        return v0Var;
    }

    @qd.l
    public static final okio.m h(@qd.l v0 v0Var, @qd.l okio.o byteString, int i10, int i11) throws IOException {
        Intrinsics.p(v0Var, "<this>");
        Intrinsics.p(byteString, "byteString");
        if (v0Var.f115975c) {
            throw new IllegalStateException("closed");
        }
        okio.l lVar = v0Var.f115974b;
        lVar.getClass();
        byteString.u0(lVar, i10, i11);
        v0Var.W2();
        return v0Var;
    }

    @qd.l
    public static final okio.m i(@qd.l v0 v0Var, @qd.l c1 source, long j10) throws IOException {
        Intrinsics.p(v0Var, "<this>");
        Intrinsics.p(source, "source");
        while (j10 > 0) {
            long jD4 = source.D4(v0Var.f115974b, j10);
            if (jD4 == -1) {
                throw new EOFException();
            }
            j10 -= jD4;
            v0Var.W2();
        }
        return v0Var;
    }

    @qd.l
    public static final okio.m j(@qd.l v0 v0Var, @qd.l byte[] source) throws IOException {
        Intrinsics.p(v0Var, "<this>");
        Intrinsics.p(source, "source");
        if (v0Var.f115975c) {
            throw new IllegalStateException("closed");
        }
        v0Var.f115974b.n0(source);
        v0Var.W2();
        return v0Var;
    }

    @qd.l
    public static final okio.m k(@qd.l v0 v0Var, @qd.l byte[] source, int i10, int i11) throws IOException {
        Intrinsics.p(v0Var, "<this>");
        Intrinsics.p(source, "source");
        if (v0Var.f115975c) {
            throw new IllegalStateException("closed");
        }
        v0Var.f115974b.o0(source, i10, i11);
        v0Var.W2();
        return v0Var;
    }

    public static final void l(@qd.l v0 v0Var, @qd.l okio.l source, long j10) throws IOException {
        Intrinsics.p(v0Var, "<this>");
        Intrinsics.p(source, "source");
        if (v0Var.f115975c) {
            throw new IllegalStateException("closed");
        }
        v0Var.f115974b.m3(source, j10);
        v0Var.W2();
    }

    public static final long m(@qd.l v0 v0Var, @qd.l c1 source) throws IOException {
        Intrinsics.p(v0Var, "<this>");
        Intrinsics.p(source, "source");
        long j10 = 0;
        while (true) {
            long jD4 = source.D4(v0Var.f115974b, PlaybackStateCompat.ACTION_PLAY_FROM_URI);
            if (jD4 == -1) {
                return j10;
            }
            j10 += jD4;
            v0Var.W2();
        }
    }

    @qd.l
    public static final okio.m n(@qd.l v0 v0Var, int i10) throws IOException {
        Intrinsics.p(v0Var, "<this>");
        if (v0Var.f115975c) {
            throw new IllegalStateException("closed");
        }
        v0Var.f115974b.p0(i10);
        v0Var.W2();
        return v0Var;
    }

    @qd.l
    public static final okio.m o(@qd.l v0 v0Var, long j10) throws IOException {
        Intrinsics.p(v0Var, "<this>");
        if (v0Var.f115975c) {
            throw new IllegalStateException("closed");
        }
        v0Var.f115974b.q0(j10);
        v0Var.W2();
        return v0Var;
    }

    @qd.l
    public static final okio.m p(@qd.l v0 v0Var, long j10) throws IOException {
        Intrinsics.p(v0Var, "<this>");
        if (v0Var.f115975c) {
            throw new IllegalStateException("closed");
        }
        v0Var.f115974b.t0(j10);
        v0Var.W2();
        return v0Var;
    }

    @qd.l
    public static final okio.m q(@qd.l v0 v0Var, int i10) throws IOException {
        Intrinsics.p(v0Var, "<this>");
        if (v0Var.f115975c) {
            throw new IllegalStateException("closed");
        }
        v0Var.f115974b.v0(i10);
        v0Var.W2();
        return v0Var;
    }

    @qd.l
    public static final okio.m r(@qd.l v0 v0Var, int i10) throws IOException {
        Intrinsics.p(v0Var, "<this>");
        if (v0Var.f115975c) {
            throw new IllegalStateException("closed");
        }
        v0Var.f115974b.w0(i10);
        v0Var.W2();
        return v0Var;
    }

    @qd.l
    public static final okio.m s(@qd.l v0 v0Var, long j10) throws IOException {
        Intrinsics.p(v0Var, "<this>");
        if (v0Var.f115975c) {
            throw new IllegalStateException("closed");
        }
        v0Var.f115974b.H0(j10);
        v0Var.W2();
        return v0Var;
    }

    @qd.l
    public static final okio.m t(@qd.l v0 v0Var, long j10) throws IOException {
        Intrinsics.p(v0Var, "<this>");
        if (v0Var.f115975c) {
            throw new IllegalStateException("closed");
        }
        v0Var.f115974b.K0(j10);
        v0Var.W2();
        return v0Var;
    }

    @qd.l
    public static final okio.m u(@qd.l v0 v0Var, int i10) throws IOException {
        Intrinsics.p(v0Var, "<this>");
        if (v0Var.f115975c) {
            throw new IllegalStateException("closed");
        }
        v0Var.f115974b.M0(i10);
        v0Var.W2();
        return v0Var;
    }

    @qd.l
    public static final okio.m v(@qd.l v0 v0Var, int i10) throws IOException {
        Intrinsics.p(v0Var, "<this>");
        if (v0Var.f115975c) {
            throw new IllegalStateException("closed");
        }
        v0Var.f115974b.N0(i10);
        v0Var.W2();
        return v0Var;
    }

    @qd.l
    public static final okio.m w(@qd.l v0 v0Var, @qd.l String string) throws IOException {
        Intrinsics.p(v0Var, "<this>");
        Intrinsics.p(string, "string");
        if (v0Var.f115975c) {
            throw new IllegalStateException("closed");
        }
        v0Var.f115974b.h1(string);
        v0Var.W2();
        return v0Var;
    }

    @qd.l
    public static final okio.m x(@qd.l v0 v0Var, @qd.l String string, int i10, int i11) throws IOException {
        Intrinsics.p(v0Var, "<this>");
        Intrinsics.p(string, "string");
        if (v0Var.f115975c) {
            throw new IllegalStateException("closed");
        }
        v0Var.f115974b.m1(string, i10, i11);
        v0Var.W2();
        return v0Var;
    }

    @qd.l
    public static final okio.m y(@qd.l v0 v0Var, int i10) throws IOException {
        Intrinsics.p(v0Var, "<this>");
        if (v0Var.f115975c) {
            throw new IllegalStateException("closed");
        }
        v0Var.f115974b.r1(i10);
        v0Var.W2();
        return v0Var;
    }
}