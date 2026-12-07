package okio;

import android.support.v4.media.session.PlaybackStateCompat;
import java.io.EOFException;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: RealBufferedSink.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00012\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J'\u0010\u0015\u001a\u00020\u00012\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000b\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u00012\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ'\u0010\u001d\u001a\u00020\u00012\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u00132\u0006\u0010\u001c\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010 \u001a\u00020\u00012\u0006\u0010\u001f\u001a\u00020\u0013H\u0016¢\u0006\u0004\b \u0010!J\u001f\u0010$\u001a\u00020\u00012\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b$\u0010%J/\u0010&\u001a\u00020\u00012\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u00132\u0006\u0010\u001c\u001a\u00020\u00132\u0006\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b&\u0010'J\u0017\u0010)\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020(H\u0016¢\u0006\u0004\b)\u0010*J'\u0010)\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020(2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000b\u001a\u00020\u0013H\u0016¢\u0006\u0004\b)\u0010+J\u0017\u0010)\u001a\u00020\u00132\u0006\u0010\t\u001a\u00020,H\u0016¢\u0006\u0004\b)\u0010-J\u0017\u0010/\u001a\u00020\n2\u0006\u0010\t\u001a\u00020.H\u0016¢\u0006\u0004\b/\u00100J\u001f\u00101\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020.2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b1\u00102J\u0017\u00104\u001a\u00020\u00012\u0006\u00103\u001a\u00020\u0013H\u0016¢\u0006\u0004\b4\u0010!J\u0017\u00106\u001a\u00020\u00012\u0006\u00105\u001a\u00020\u0013H\u0016¢\u0006\u0004\b6\u0010!J\u0017\u00107\u001a\u00020\u00012\u0006\u00105\u001a\u00020\u0013H\u0016¢\u0006\u0004\b7\u0010!J\u0017\u00109\u001a\u00020\u00012\u0006\u00108\u001a\u00020\u0013H\u0016¢\u0006\u0004\b9\u0010!J\u0017\u0010:\u001a\u00020\u00012\u0006\u00108\u001a\u00020\u0013H\u0016¢\u0006\u0004\b:\u0010!J\u0017\u0010<\u001a\u00020\u00012\u0006\u0010;\u001a\u00020\nH\u0016¢\u0006\u0004\b<\u0010=J\u0017\u0010>\u001a\u00020\u00012\u0006\u0010;\u001a\u00020\nH\u0016¢\u0006\u0004\b>\u0010=J\u0017\u0010?\u001a\u00020\u00012\u0006\u0010;\u001a\u00020\nH\u0016¢\u0006\u0004\b?\u0010=J\u0017\u0010@\u001a\u00020\u00012\u0006\u0010;\u001a\u00020\nH\u0016¢\u0006\u0004\b@\u0010=J\u000f\u0010A\u001a\u00020\u0001H\u0016¢\u0006\u0004\bA\u0010BJ\u000f\u0010C\u001a\u00020\u0001H\u0016¢\u0006\u0004\bC\u0010BJ\u000f\u0010E\u001a\u00020DH\u0016¢\u0006\u0004\bE\u0010FJ\u000f\u0010G\u001a\u00020\fH\u0016¢\u0006\u0004\bG\u0010HJ\u000f\u0010J\u001a\u00020IH\u0016¢\u0006\u0004\bJ\u0010KJ\u000f\u0010L\u001a\u00020\fH\u0016¢\u0006\u0004\bL\u0010HJ\u000f\u0010N\u001a\u00020MH\u0016¢\u0006\u0004\bN\u0010OJ\u000f\u0010P\u001a\u00020\u0017H\u0016¢\u0006\u0004\bP\u0010QR\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bR\u0010SR\u0014\u0010U\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b3\u0010TR\u0016\u0010X\u001a\u00020I8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\bV\u0010WR\u001b\u0010\u0007\u001a\u00020\u00068Ö\u0002X\u0096\u0004¢\u0006\f\u0012\u0004\bR\u0010H\u001a\u0004\bY\u0010\b¨\u0006Z"}, d2 = {"Lokio/v0;", "Lokio/m;", "Lokio/a1;", "sink", "<init>", "(Lokio/a1;)V", "Lokio/l;", "buffer", "()Lokio/l;", "source", "", "byteCount", "", "m3", "(Lokio/l;J)V", "Lokio/o;", "byteString", "v2", "(Lokio/o;)Lokio/m;", "", "offset", "H1", "(Lokio/o;II)Lokio/m;", "", "string", "i3", "(Ljava/lang/String;)Lokio/m;", "beginIndex", "endIndex", "c1", "(Ljava/lang/String;II)Lokio/m;", "codePoint", "N2", "(I)Lokio/m;", "Ljava/nio/charset/Charset;", "charset", "s4", "(Ljava/lang/String;Ljava/nio/charset/Charset;)Lokio/m;", "p1", "(Ljava/lang/String;IILjava/nio/charset/Charset;)Lokio/m;", "", "write", "([B)Lokio/m;", "([BII)Lokio/m;", "Ljava/nio/ByteBuffer;", "(Ljava/nio/ByteBuffer;)I", "Lokio/c1;", "o3", "(Lokio/c1;)J", "m2", "(Lokio/c1;J)Lokio/m;", "b", "writeByte", "s", "writeShort", "Z1", "i", "writeInt", "P1", "v", "writeLong", "(J)Lokio/m;", "G0", "s1", "i2", "W2", "()Lokio/m;", "L2", "Ljava/io/OutputStream;", "M4", "()Ljava/io/OutputStream;", "flush", "()V", "", "isOpen", "()Z", "close", "Lokio/f1;", "I", "()Lokio/f1;", "toString", "()Ljava/lang/String;", "a", "Lokio/a1;", "Lokio/l;", "bufferField", "c", "Z", "closed", "getBuffer", "okio"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRealBufferedSink.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RealBufferedSink.kt\nokio/RealBufferedSink\n+ 2 RealBufferedSink.kt\nokio/internal/-RealBufferedSink\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,142:1\n51#1:146\n51#1:152\n51#1:157\n51#1:162\n51#1:167\n51#1:172\n51#1:175\n51#1:176\n51#1:180\n51#1:185\n51#1:188\n51#1:192\n51#1:201\n51#1:210\n51#1:215\n51#1:220\n51#1:225\n51#1:230\n51#1:235\n51#1:240\n51#1:245\n51#1:250\n51#1:255\n51#1:261\n51#1:267\n51#1:279\n34#2:143\n35#2:145\n36#2,2:147\n40#2:149\n41#2:151\n42#2:153\n50#2:154\n51#2:156\n52#2:158\n56#2:159\n57#2:161\n58#2:163\n66#2:164\n67#2:166\n68#2:168\n72#2:169\n73#2:171\n74#2:173\n78#2:177\n79#2:179\n80#2:181\n88#2:182\n89#2:184\n90#2:186\n94#2,3:189\n97#2,5:193\n105#2,3:198\n108#2,5:202\n116#2:207\n117#2:209\n118#2:211\n122#2:212\n123#2:214\n124#2:216\n128#2:217\n129#2:219\n130#2:221\n134#2:222\n135#2:224\n136#2:226\n140#2:227\n141#2:229\n142#2:231\n146#2:232\n147#2:234\n148#2:236\n152#2:237\n153#2:239\n154#2:241\n158#2:242\n159#2:244\n160#2:246\n164#2:247\n165#2:249\n166#2:251\n170#2:252\n171#2:254\n172#2,2:256\n177#2:258\n178#2:260\n179#2,2:262\n184#2:264\n185#2:266\n186#2,4:268\n192#2,7:272\n199#2,16:280\n216#2:296\n218#2:297\n1#3:144\n1#3:150\n1#3:155\n1#3:160\n1#3:165\n1#3:170\n1#3:174\n1#3:178\n1#3:183\n1#3:187\n1#3:208\n1#3:213\n1#3:218\n1#3:223\n1#3:228\n1#3:233\n1#3:238\n1#3:243\n1#3:248\n1#3:253\n1#3:259\n1#3:265\n*S KotlinDebug\n*F\n+ 1 RealBufferedSink.kt\nokio/RealBufferedSink\n*L\n55#1:146\n56#1:152\n58#1:157\n59#1:162\n61#1:167\n63#1:172\n67#1:175\n78#1:176\n82#1:180\n84#1:185\n88#1:188\n93#1:192\n94#1:201\n95#1:210\n96#1:215\n97#1:220\n98#1:225\n99#1:230\n100#1:235\n101#1:240\n102#1:245\n103#1:250\n104#1:255\n105#1:261\n134#1:267\n138#1:279\n55#1:143\n55#1:145\n55#1:147,2\n56#1:149\n56#1:151\n56#1:153\n58#1:154\n58#1:156\n58#1:158\n59#1:159\n59#1:161\n59#1:163\n61#1:164\n61#1:166\n61#1:168\n63#1:169\n63#1:171\n63#1:173\n82#1:177\n82#1:179\n82#1:181\n84#1:182\n84#1:184\n84#1:186\n93#1:189,3\n93#1:193,5\n94#1:198,3\n94#1:202,5\n95#1:207\n95#1:209\n95#1:211\n96#1:212\n96#1:214\n96#1:216\n97#1:217\n97#1:219\n97#1:221\n98#1:222\n98#1:224\n98#1:226\n99#1:227\n99#1:229\n99#1:231\n100#1:232\n100#1:234\n100#1:236\n101#1:237\n101#1:239\n101#1:241\n102#1:242\n102#1:244\n102#1:246\n103#1:247\n103#1:249\n103#1:251\n104#1:252\n104#1:254\n104#1:256,2\n105#1:258\n105#1:260\n105#1:262,2\n134#1:264\n134#1:266\n134#1:268,4\n138#1:272,7\n138#1:280,16\n139#1:296\n140#1:297\n55#1:144\n56#1:150\n58#1:155\n59#1:160\n61#1:165\n63#1:170\n82#1:178\n84#1:183\n95#1:208\n96#1:213\n97#1:218\n98#1:223\n99#1:228\n100#1:233\n101#1:238\n102#1:243\n103#1:248\n104#1:253\n105#1:259\n134#1:265\n*E\n"})
public final class v0 implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    @JvmField
    public final a1 f115973a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    @JvmField
    public final l f115974b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @JvmField
    public boolean f115975c;

    public v0(@qd.l a1 sink) {
        Intrinsics.p(sink, "sink");
        this.f115973a = sink;
        this.f115974b = new l();
    }

    public static /* synthetic */ void a() {
    }

    @Override // okio.m
    @qd.l
    public m G0(long j10) throws IOException {
        if (this.f115975c) {
            throw new IllegalStateException("closed");
        }
        this.f115974b.K0(j10);
        W2();
        return this;
    }

    @Override // okio.m
    @qd.l
    public m H1(@qd.l o byteString, int i10, int i11) throws IOException {
        Intrinsics.p(byteString, "byteString");
        if (this.f115975c) {
            throw new IllegalStateException("closed");
        }
        l lVar = this.f115974b;
        lVar.getClass();
        byteString.u0(lVar, i10, i11);
        W2();
        return this;
    }

    @Override // okio.a1
    @qd.l
    public f1 I() {
        return this.f115973a.I();
    }

    @Override // okio.m
    @qd.l
    public m L2() throws IOException {
        if (this.f115975c) {
            throw new IllegalStateException("closed");
        }
        long size = this.f115974b.size();
        if (size > 0) {
            this.f115973a.m3(this.f115974b, size);
        }
        return this;
    }

    @Override // okio.m
    @qd.l
    public OutputStream M4() {
        return new a();
    }

    @Override // okio.m
    @qd.l
    public m N2(int i10) throws IOException {
        if (this.f115975c) {
            throw new IllegalStateException("closed");
        }
        this.f115974b.r1(i10);
        W2();
        return this;
    }

    @Override // okio.m
    @qd.l
    public m P1(int i10) throws IOException {
        if (this.f115975c) {
            throw new IllegalStateException("closed");
        }
        this.f115974b.w0(i10);
        W2();
        return this;
    }

    @Override // okio.m
    @qd.l
    public m W2() throws IOException {
        if (this.f115975c) {
            throw new IllegalStateException("closed");
        }
        long jE = this.f115974b.e();
        if (jE > 0) {
            this.f115973a.m3(this.f115974b, jE);
        }
        return this;
    }

    @Override // okio.m
    @qd.l
    public m Z1(int i10) throws IOException {
        if (this.f115975c) {
            throw new IllegalStateException("closed");
        }
        this.f115974b.N0(i10);
        W2();
        return this;
    }

    @Override // okio.m
    @qd.l
    public l buffer() {
        return this.f115974b;
    }

    @Override // okio.m
    @qd.l
    public m c1(@qd.l String string, int i10, int i11) throws IOException {
        Intrinsics.p(string, "string");
        if (this.f115975c) {
            throw new IllegalStateException("closed");
        }
        this.f115974b.m1(string, i10, i11);
        W2();
        return this;
    }

    @Override // okio.a1, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws Throwable {
        if (this.f115975c) {
            return;
        }
        try {
            if (this.f115974b.size() > 0) {
                a1 a1Var = this.f115973a;
                l lVar = this.f115974b;
                a1Var.m3(lVar, lVar.size());
            }
            th = null;
        } catch (Throwable th) {
            th = th;
        }
        try {
            this.f115973a.close();
        } catch (Throwable th2) {
            if (th == null) {
                th = th2;
            }
        }
        this.f115975c = true;
        if (th != null) {
            throw th;
        }
    }

    @Override // okio.m, okio.a1, java.io.Flushable
    public void flush() {
        if (this.f115975c) {
            throw new IllegalStateException("closed");
        }
        if (this.f115974b.size() > 0) {
            a1 a1Var = this.f115973a;
            l lVar = this.f115974b;
            a1Var.m3(lVar, lVar.size());
        }
        this.f115973a.flush();
    }

    @Override // okio.m
    @qd.l
    public l getBuffer() {
        return this.f115974b;
    }

    @Override // okio.m
    @qd.l
    public m i2(long j10) throws IOException {
        if (this.f115975c) {
            throw new IllegalStateException("closed");
        }
        this.f115974b.t0(j10);
        W2();
        return this;
    }

    @Override // okio.m
    @qd.l
    public m i3(@qd.l String string) throws IOException {
        Intrinsics.p(string, "string");
        if (this.f115975c) {
            throw new IllegalStateException("closed");
        }
        this.f115974b.h1(string);
        W2();
        return this;
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return !this.f115975c;
    }

    @Override // okio.m
    @qd.l
    public m m2(@qd.l c1 source, long j10) throws IOException {
        Intrinsics.p(source, "source");
        while (j10 > 0) {
            long jD4 = source.D4(this.f115974b, j10);
            if (jD4 == -1) {
                throw new EOFException();
            }
            j10 -= jD4;
            W2();
        }
        return this;
    }

    @Override // okio.a1
    public void m3(@qd.l l source, long j10) throws IOException {
        Intrinsics.p(source, "source");
        if (this.f115975c) {
            throw new IllegalStateException("closed");
        }
        this.f115974b.m3(source, j10);
        W2();
    }

    @Override // okio.m
    public long o3(@qd.l c1 source) throws IOException {
        Intrinsics.p(source, "source");
        long j10 = 0;
        while (true) {
            long jD4 = source.D4(this.f115974b, PlaybackStateCompat.ACTION_PLAY_FROM_URI);
            if (jD4 == -1) {
                return j10;
            }
            j10 += jD4;
            W2();
        }
    }

    @Override // okio.m
    @qd.l
    public m p1(@qd.l String string, int i10, int i11, @qd.l Charset charset) throws IOException {
        Intrinsics.p(string, "string");
        Intrinsics.p(charset, "charset");
        if (this.f115975c) {
            throw new IllegalStateException("closed");
        }
        this.f115974b.R0(string, i10, i11, charset);
        W2();
        return this;
    }

    @Override // okio.m
    @qd.l
    public m s1(long j10) throws IOException {
        if (this.f115975c) {
            throw new IllegalStateException("closed");
        }
        this.f115974b.q0(j10);
        W2();
        return this;
    }

    @Override // okio.m
    @qd.l
    public m s4(@qd.l String string, @qd.l Charset charset) throws IOException {
        Intrinsics.p(string, "string");
        Intrinsics.p(charset, "charset");
        if (this.f115975c) {
            throw new IllegalStateException("closed");
        }
        this.f115974b.S0(string, charset);
        W2();
        return this;
    }

    @qd.l
    public String toString() {
        return "buffer(" + this.f115973a + ')';
    }

    @Override // okio.m
    @qd.l
    public m v2(@qd.l o byteString) throws IOException {
        Intrinsics.p(byteString, "byteString");
        if (this.f115975c) {
            throw new IllegalStateException("closed");
        }
        this.f115974b.k0(byteString);
        W2();
        return this;
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(@qd.l ByteBuffer source) throws IOException {
        Intrinsics.p(source, "source");
        if (this.f115975c) {
            throw new IllegalStateException("closed");
        }
        int iWrite = this.f115974b.write(source);
        W2();
        return iWrite;
    }

    @Override // okio.m
    @qd.l
    public m writeByte(int i10) throws IOException {
        if (this.f115975c) {
            throw new IllegalStateException("closed");
        }
        this.f115974b.p0(i10);
        W2();
        return this;
    }

    @Override // okio.m
    @qd.l
    public m writeInt(int i10) throws IOException {
        if (this.f115975c) {
            throw new IllegalStateException("closed");
        }
        this.f115974b.v0(i10);
        W2();
        return this;
    }

    @Override // okio.m
    @qd.l
    public m writeLong(long j10) throws IOException {
        if (this.f115975c) {
            throw new IllegalStateException("closed");
        }
        this.f115974b.H0(j10);
        W2();
        return this;
    }

    @Override // okio.m
    @qd.l
    public m writeShort(int i10) throws IOException {
        if (this.f115975c) {
            throw new IllegalStateException("closed");
        }
        this.f115974b.M0(i10);
        W2();
        return this;
    }

    /* JADX INFO: compiled from: RealBufferedSink.kt */
    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J'\u0010\u0005\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"okio/v0$a", "Ljava/io/OutputStream;", "", "b", "", "write", "(I)V", "", "data", "offset", "byteCount", "([BII)V", "flush", "()V", "close", "", "toString", "()Ljava/lang/String;", "okio"}, k = 1, mv = {1, 9, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nRealBufferedSink.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RealBufferedSink.kt\nokio/RealBufferedSink$outputStream$1\n+ 2 RealBufferedSink.kt\nokio/RealBufferedSink\n*L\n1#1,142:1\n51#2:143\n51#2:144\n*S KotlinDebug\n*F\n+ 1 RealBufferedSink.kt\nokio/RealBufferedSink$outputStream$1\n*L\n111#1:143\n117#1:144\n*E\n"})
    public static final class a extends OutputStream implements AutoCloseable {
        a() {
        }

        @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws Throwable {
            v0.this.close();
        }

        @Override // java.io.OutputStream, java.io.Flushable
        public void flush() {
            v0 v0Var = v0.this;
            if (v0Var.f115975c) {
                return;
            }
            v0Var.flush();
        }

        @qd.l
        public String toString() {
            return v0.this + ".outputStream()";
        }

        @Override // java.io.OutputStream
        public void write(int i10) throws IOException {
            v0 v0Var = v0.this;
            if (v0Var.f115975c) {
                throw new IOException("closed");
            }
            v0Var.f115974b.p0((byte) i10);
            v0.this.W2();
        }

        @Override // java.io.OutputStream
        public void write(@qd.l byte[] data, int i10, int i11) throws IOException {
            Intrinsics.p(data, "data");
            v0 v0Var = v0.this;
            if (!v0Var.f115975c) {
                v0Var.f115974b.o0(data, i10, i11);
                v0.this.W2();
                return;
            }
            throw new IOException("closed");
        }
    }

    @Override // okio.m
    @qd.l
    public m write(@qd.l byte[] source) throws IOException {
        Intrinsics.p(source, "source");
        if (!this.f115975c) {
            this.f115974b.n0(source);
            W2();
            return this;
        }
        throw new IllegalStateException("closed");
    }

    @Override // okio.m
    @qd.l
    public m write(@qd.l byte[] source, int i10, int i11) throws IOException {
        Intrinsics.p(source, "source");
        if (!this.f115975c) {
            this.f115974b.o0(source, i10, i11);
            W2();
            return this;
        }
        throw new IllegalStateException("closed");
    }
}