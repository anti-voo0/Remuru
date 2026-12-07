package okio;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.channels.WritableByteChannel;
import java.nio.charset.Charset;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;

/* JADX INFO: compiled from: BufferedSink.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u00012\u00020\u0002J\u000f\u0010\u0004\u001a\u00020\u0003H'¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\b\u0010\tJ'\u0010\r\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH&¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000fH&¢\u0006\u0004\b\u0011\u0010\u0012J'\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH&¢\u0006\u0004\b\u0011\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u0014H&¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u0018\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u00142\u0006\u0010\f\u001a\u00020\u0015H&¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u001aH&¢\u0006\u0004\b\u001c\u0010\u001dJ'\u0010 \u001a\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\n2\u0006\u0010\u001f\u001a\u00020\nH&¢\u0006\u0004\b \u0010!J\u0017\u0010#\u001a\u00020\u00002\u0006\u0010\"\u001a\u00020\nH&¢\u0006\u0004\b#\u0010$J\u001f\u0010'\u001a\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010&\u001a\u00020%H&¢\u0006\u0004\b'\u0010(J/\u0010)\u001a\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\n2\u0006\u0010\u001f\u001a\u00020\n2\u0006\u0010&\u001a\u00020%H&¢\u0006\u0004\b)\u0010*J\u0017\u0010,\u001a\u00020\u00002\u0006\u0010+\u001a\u00020\nH&¢\u0006\u0004\b,\u0010$J\u0017\u0010.\u001a\u00020\u00002\u0006\u0010-\u001a\u00020\nH&¢\u0006\u0004\b.\u0010$J\u0017\u0010/\u001a\u00020\u00002\u0006\u0010-\u001a\u00020\nH&¢\u0006\u0004\b/\u0010$J\u0017\u00101\u001a\u00020\u00002\u0006\u00100\u001a\u00020\nH&¢\u0006\u0004\b1\u0010$J\u0017\u00102\u001a\u00020\u00002\u0006\u00100\u001a\u00020\nH&¢\u0006\u0004\b2\u0010$J\u0017\u00104\u001a\u00020\u00002\u0006\u00103\u001a\u00020\u0015H&¢\u0006\u0004\b4\u00105J\u0017\u00106\u001a\u00020\u00002\u0006\u00103\u001a\u00020\u0015H&¢\u0006\u0004\b6\u00105J\u0017\u00107\u001a\u00020\u00002\u0006\u00103\u001a\u00020\u0015H&¢\u0006\u0004\b7\u00105J\u0017\u00108\u001a\u00020\u00002\u0006\u00103\u001a\u00020\u0015H&¢\u0006\u0004\b8\u00105J\u000f\u0010:\u001a\u000209H&¢\u0006\u0004\b:\u0010;J\u000f\u0010<\u001a\u00020\u0000H&¢\u0006\u0004\b<\u0010=J\u000f\u0010>\u001a\u00020\u0000H&¢\u0006\u0004\b>\u0010=J\u000f\u0010@\u001a\u00020?H&¢\u0006\u0004\b@\u0010AR\u0014\u0010\u0004\u001a\u00020\u00038&X¦\u0004¢\u0006\u0006\u001a\u0004\bB\u0010\u0005\u0082\u0001\u0002\u0003Cø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006DÀ\u0006\u0001"}, d2 = {"Lokio/m;", "Lokio/a1;", "Ljava/nio/channels/WritableByteChannel;", "Lokio/l;", "buffer", "()Lokio/l;", "Lokio/o;", "byteString", "v2", "(Lokio/o;)Lokio/m;", "", "offset", "byteCount", "H1", "(Lokio/o;II)Lokio/m;", "", "source", "write", "([B)Lokio/m;", "([BII)Lokio/m;", "Lokio/c1;", "", "o3", "(Lokio/c1;)J", "m2", "(Lokio/c1;J)Lokio/m;", "", "string", "i3", "(Ljava/lang/String;)Lokio/m;", "beginIndex", "endIndex", "c1", "(Ljava/lang/String;II)Lokio/m;", "codePoint", "N2", "(I)Lokio/m;", "Ljava/nio/charset/Charset;", "charset", "s4", "(Ljava/lang/String;Ljava/nio/charset/Charset;)Lokio/m;", "p1", "(Ljava/lang/String;IILjava/nio/charset/Charset;)Lokio/m;", "b", "writeByte", "s", "writeShort", "Z1", "i", "writeInt", "P1", "v", "writeLong", "(J)Lokio/m;", "G0", "s1", "i2", "", "flush", "()V", "L2", "()Lokio/m;", "W2", "Ljava/io/OutputStream;", "M4", "()Ljava/io/OutputStream;", "getBuffer", "Lokio/v0;", "okio"}, k = 1, mv = {1, 9, 0}, xi = 48)
public interface m extends a1, WritableByteChannel {
    @qd.l
    m G0(long j10) throws IOException;

    @qd.l
    m H1(@qd.l o oVar, int i10, int i11) throws IOException;

    @qd.l
    m L2() throws IOException;

    @qd.l
    OutputStream M4();

    @qd.l
    m N2(int i10) throws IOException;

    @qd.l
    m P1(int i10) throws IOException;

    @qd.l
    m W2() throws IOException;

    @qd.l
    m Z1(int i10) throws IOException;

    @Deprecated(level = DeprecationLevel.WARNING, message = "moved to val: use getBuffer() instead", replaceWith = @ReplaceWith(expression = "buffer", imports = {}))
    @qd.l
    l buffer();

    @qd.l
    m c1(@qd.l String str, int i10, int i11) throws IOException;

    @Override // okio.a1, java.io.Flushable
    void flush() throws IOException;

    @qd.l
    l getBuffer();

    @qd.l
    m i2(long j10) throws IOException;

    @qd.l
    m i3(@qd.l String str) throws IOException;

    @qd.l
    m m2(@qd.l c1 c1Var, long j10) throws IOException;

    long o3(@qd.l c1 c1Var) throws IOException;

    @qd.l
    m p1(@qd.l String str, int i10, int i11, @qd.l Charset charset) throws IOException;

    @qd.l
    m s1(long j10) throws IOException;

    @qd.l
    m s4(@qd.l String str, @qd.l Charset charset) throws IOException;

    @qd.l
    m v2(@qd.l o oVar) throws IOException;

    @qd.l
    m write(@qd.l byte[] bArr) throws IOException;

    @qd.l
    m write(@qd.l byte[] bArr, int i10, int i11) throws IOException;

    @qd.l
    m writeByte(int i10) throws IOException;

    @qd.l
    m writeInt(int i10) throws IOException;

    @qd.l
    m writeLong(long j10) throws IOException;

    @qd.l
    m writeShort(int i10) throws IOException;
}