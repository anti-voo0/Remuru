package okio;

import java.io.IOException;
import java.io.InputStream;
import java.nio.channels.ReadableByteChannel;
import java.nio.charset.Charset;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;

/* JADX INFO: compiled from: BufferedSource.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0010\n\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u00012\u00020\u0002J\u000f\u0010\u0004\u001a\u00020\u0003H'¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H&¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H&¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0013H&¢\u0006\u0004\b\u0016\u0010\u0015J\u000f\u0010\u0018\u001a\u00020\u0017H&¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0017H&¢\u0006\u0004\b\u001a\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\tH&¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\tH&¢\u0006\u0004\b\u001d\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\tH&¢\u0006\u0004\b\u001e\u0010\u001cJ\u000f\u0010\u001f\u001a\u00020\tH&¢\u0006\u0004\b\u001f\u0010\u001cJ\u0017\u0010 \u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b \u0010\rJ\u000f\u0010\"\u001a\u00020!H&¢\u0006\u0004\b\"\u0010#J\u0017\u0010$\u001a\u00020!2\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b$\u0010%J\u0017\u0010(\u001a\u00020\u00172\u0006\u0010'\u001a\u00020&H&¢\u0006\u0004\b(\u0010)J)\u0010-\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010+*\u00020*2\f\u0010'\u001a\b\u0012\u0004\u0012\u00028\u00000,H&¢\u0006\u0004\b-\u0010.J\u000f\u00100\u001a\u00020/H&¢\u0006\u0004\b0\u00101J\u0017\u00102\u001a\u00020/2\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b2\u00103J\u0017\u00105\u001a\u00020\u00172\u0006\u00104\u001a\u00020/H&¢\u0006\u0004\b5\u00106J\u0017\u00107\u001a\u00020\u000b2\u0006\u00104\u001a\u00020/H&¢\u0006\u0004\b7\u00108J'\u00105\u001a\u00020\u00172\u0006\u00104\u001a\u00020/2\u0006\u00109\u001a\u00020\u00172\u0006\u0010\n\u001a\u00020\u0017H&¢\u0006\u0004\b5\u0010:J\u001f\u0010;\u001a\u00020\u000b2\u0006\u00104\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b;\u0010<J\u0017\u0010>\u001a\u00020\t2\u0006\u00104\u001a\u00020=H&¢\u0006\u0004\b>\u0010?J\u000f\u0010A\u001a\u00020@H&¢\u0006\u0004\bA\u0010BJ\u0017\u0010C\u001a\u00020@2\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\bC\u0010DJ\u0011\u0010E\u001a\u0004\u0018\u00010@H&¢\u0006\u0004\bE\u0010BJ\u000f\u0010F\u001a\u00020@H&¢\u0006\u0004\bF\u0010BJ\u0017\u0010H\u001a\u00020@2\u0006\u0010G\u001a\u00020\tH&¢\u0006\u0004\bH\u0010DJ\u000f\u0010I\u001a\u00020\u0017H&¢\u0006\u0004\bI\u0010\u0019J\u0017\u0010L\u001a\u00020@2\u0006\u0010K\u001a\u00020JH&¢\u0006\u0004\bL\u0010MJ\u001f\u0010N\u001a\u00020@2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010K\u001a\u00020JH&¢\u0006\u0004\bN\u0010OJ\u0017\u0010Q\u001a\u00020\t2\u0006\u0010P\u001a\u00020\u0010H&¢\u0006\u0004\bQ\u0010RJ\u001f\u0010T\u001a\u00020\t2\u0006\u0010P\u001a\u00020\u00102\u0006\u0010S\u001a\u00020\tH&¢\u0006\u0004\bT\u0010UJ'\u0010W\u001a\u00020\t2\u0006\u0010P\u001a\u00020\u00102\u0006\u0010S\u001a\u00020\t2\u0006\u0010V\u001a\u00020\tH&¢\u0006\u0004\bW\u0010XJ\u0017\u0010Z\u001a\u00020\t2\u0006\u0010Y\u001a\u00020!H&¢\u0006\u0004\bZ\u0010[J\u001f\u0010\\\u001a\u00020\t2\u0006\u0010Y\u001a\u00020!2\u0006\u0010S\u001a\u00020\tH&¢\u0006\u0004\b\\\u0010]J\u0017\u0010_\u001a\u00020\t2\u0006\u0010^\u001a\u00020!H&¢\u0006\u0004\b_\u0010[J\u001f\u0010`\u001a\u00020\t2\u0006\u0010^\u001a\u00020!2\u0006\u0010S\u001a\u00020\tH&¢\u0006\u0004\b`\u0010]J\u001f\u0010a\u001a\u00020\u00062\u0006\u00109\u001a\u00020\t2\u0006\u0010Y\u001a\u00020!H&¢\u0006\u0004\ba\u0010bJ/\u0010d\u001a\u00020\u00062\u0006\u00109\u001a\u00020\t2\u0006\u0010Y\u001a\u00020!2\u0006\u0010c\u001a\u00020\u00172\u0006\u0010\n\u001a\u00020\u0017H&¢\u0006\u0004\bd\u0010eJ\u000f\u0010f\u001a\u00020\u0000H&¢\u0006\u0004\bf\u0010gJ\u000f\u0010i\u001a\u00020hH&¢\u0006\u0004\bi\u0010jR\u0014\u0010\u0004\u001a\u00020\u00038&X¦\u0004¢\u0006\u0006\u001a\u0004\bk\u0010\u0005\u0082\u0001\u0002\u0003lø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006mÀ\u0006\u0001"}, d2 = {"Lokio/n;", "Lokio/c1;", "Ljava/nio/channels/ReadableByteChannel;", "Lokio/l;", "buffer", "()Lokio/l;", "", "c4", "()Z", "", "byteCount", "", "M3", "(J)V", "request", "(J)Z", "", "readByte", "()B", "", "readShort", "()S", "l1", "", "readInt", "()I", "z4", "readLong", "()J", "o1", "h4", "D2", "skip", "Lokio/o;", "j2", "()Lokio/o;", "C1", "(J)Lokio/o;", "Lokio/q0;", "options", "N4", "(Lokio/q0;)I", "", "T", "Lokio/g1;", "h3", "(Lokio/g1;)Ljava/lang/Object;", "", "L1", "()[B", "y3", "(J)[B", "sink", "read", "([B)I", "readFully", "([B)V", "offset", "([BII)I", "T2", "(Lokio/l;J)V", "Lokio/a1;", "x2", "(Lokio/a1;)J", "", "r2", "()Ljava/lang/String;", "v1", "(J)Ljava/lang/String;", "Q0", "v3", "limit", "a3", "f2", "Ljava/nio/charset/Charset;", "charset", "c2", "(Ljava/nio/charset/Charset;)Ljava/lang/String;", "t2", "(JLjava/nio/charset/Charset;)Ljava/lang/String;", "b", "t1", "(B)J", "fromIndex", "O0", "(BJ)J", "toIndex", "U2", "(BJJ)J", "bytes", "J0", "(Lokio/o;)J", "y0", "(Lokio/o;J)J", "targetBytes", "P0", "q1", "Y0", "(JLokio/o;)Z", "bytesOffset", "w3", "(JLokio/o;II)Z", "peek", "()Lokio/n;", "Ljava/io/InputStream;", "r0", "()Ljava/io/InputStream;", "getBuffer", "Lokio/w0;", "okio"}, k = 1, mv = {1, 9, 0}, xi = 48)
public interface n extends c1, ReadableByteChannel {
    @qd.l
    o C1(long j10) throws IOException;

    long D2() throws IOException;

    long J0(@qd.l o oVar) throws IOException;

    @qd.l
    byte[] L1() throws IOException;

    void M3(long j10) throws IOException;

    int N4(@qd.l q0 q0Var) throws IOException;

    long O0(byte b10, long j10) throws IOException;

    long P0(@qd.l o oVar) throws IOException;

    @qd.m
    String Q0() throws IOException;

    void T2(@qd.l l lVar, long j10) throws IOException;

    long U2(byte b10, long j10, long j11) throws IOException;

    boolean Y0(long j10, @qd.l o oVar) throws IOException;

    @qd.l
    String a3(long j10) throws IOException;

    @Deprecated(level = DeprecationLevel.WARNING, message = "moved to val: use getBuffer() instead", replaceWith = @ReplaceWith(expression = "buffer", imports = {}))
    @qd.l
    l buffer();

    @qd.l
    String c2(@qd.l Charset charset) throws IOException;

    boolean c4() throws IOException;

    int f2() throws IOException;

    @qd.l
    l getBuffer();

    @qd.m
    <T> T h3(@qd.l g1<T> g1Var) throws IOException;

    long h4() throws IOException;

    @qd.l
    o j2() throws IOException;

    short l1() throws IOException;

    long o1() throws IOException;

    @qd.l
    n peek();

    long q1(@qd.l o oVar, long j10) throws IOException;

    @qd.l
    InputStream r0();

    @qd.l
    String r2() throws IOException;

    int read(@qd.l byte[] bArr) throws IOException;

    int read(@qd.l byte[] bArr, int i10, int i11) throws IOException;

    byte readByte() throws IOException;

    void readFully(@qd.l byte[] bArr) throws IOException;

    int readInt() throws IOException;

    long readLong() throws IOException;

    short readShort() throws IOException;

    boolean request(long j10) throws IOException;

    void skip(long j10) throws IOException;

    long t1(byte b10) throws IOException;

    @qd.l
    String t2(long j10, @qd.l Charset charset) throws IOException;

    @qd.l
    String v1(long j10) throws IOException;

    @qd.l
    String v3() throws IOException;

    boolean w3(long j10, @qd.l o oVar, int i10, int i11) throws IOException;

    long x2(@qd.l a1 a1Var) throws IOException;

    long y0(@qd.l o oVar, long j10) throws IOException;

    @qd.l
    byte[] y3(long j10) throws IOException;

    int z4() throws IOException;
}