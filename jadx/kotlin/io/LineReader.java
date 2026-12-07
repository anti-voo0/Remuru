package kotlin.io;

import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CoderResult;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: Console.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\u0019\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\r\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0003J\u000f\u0010\u0015\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0015\u0010\u0003J\u001f\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001c\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\u001bR\u0016\u0010\u001f\u001a\u00020\u001d8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\r\u0010\u001eR\u0016\u0010!\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010 R\u0014\u0010$\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010#R\u0014\u0010'\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010&R\u0014\u0010*\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010)R\u0014\u0010.\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0018\u00103\u001a\u00060/j\u0002`08\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102¨\u00064"}, d2 = {"Lkotlin/io/LineReader;", "", "<init>", "()V", "", "endOfInput", "", "b", "(Z)I", "a", "()I", "nBytes", "nChars", "c", "(II)I", "Ljava/nio/charset/Charset;", "charset", "", "g", "(Ljava/nio/charset/Charset;)V", "e", "f", "Ljava/io/InputStream;", "inputStream", "", "d", "(Ljava/io/InputStream;Ljava/nio/charset/Charset;)Ljava/lang/String;", "I", "BUFFER_SIZE", "Ljava/nio/charset/CharsetDecoder;", "Ljava/nio/charset/CharsetDecoder;", "decoder", "Z", "directEOL", "", "[B", "bytes", "", "[C", "chars", "Ljava/nio/ByteBuffer;", "Ljava/nio/ByteBuffer;", "byteBuf", "Ljava/nio/CharBuffer;", "h", "Ljava/nio/CharBuffer;", "charBuf", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "i", "Ljava/lang/StringBuilder;", "sb", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nConsole.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Console.kt\nkotlin/io/LineReader\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,302:1\n1#2:303\n*E\n"})
public final class LineReader {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    public static final LineReader f108111a = new LineReader();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f108112b = 32;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static CharsetDecoder f108113c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static boolean f108114d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @l
    private static final byte[] f108115e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @l
    private static final char[] f108116f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @l
    private static final ByteBuffer f108117g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @l
    private static final CharBuffer f108118h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @l
    private static final StringBuilder f108119i;

    static {
        byte[] bArr = new byte[32];
        f108115e = bArr;
        char[] cArr = new char[32];
        f108116f = cArr;
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        Intrinsics.o(byteBufferWrap, "wrap(...)");
        f108117g = byteBufferWrap;
        CharBuffer charBufferWrap = CharBuffer.wrap(cArr);
        Intrinsics.o(charBufferWrap, "wrap(...)");
        f108118h = charBufferWrap;
        f108119i = new StringBuilder();
    }

    private LineReader() {
    }

    private final int a() {
        ByteBuffer byteBuffer = f108117g;
        byteBuffer.compact();
        int iPosition = byteBuffer.position();
        byteBuffer.position(0);
        return iPosition;
    }

    private final int b(boolean z10) throws CharacterCodingException {
        while (true) {
            CharsetDecoder charsetDecoder = f108113c;
            if (charsetDecoder == null) {
                Intrinsics.S("decoder");
                throw null;
            }
            ByteBuffer byteBuffer = f108117g;
            CharBuffer charBuffer = f108118h;
            CoderResult coderResultDecode = charsetDecoder.decode(byteBuffer, charBuffer, z10);
            Intrinsics.o(coderResultDecode, "decode(...)");
            if (coderResultDecode.isError()) {
                e();
                coderResultDecode.throwException();
            }
            int iPosition = charBuffer.position();
            if (!coderResultDecode.isOverflow()) {
                return iPosition;
            }
            StringBuilder sb2 = f108119i;
            char[] cArr = f108116f;
            int i10 = iPosition - 1;
            sb2.append(cArr, 0, i10);
            charBuffer.position(0);
            charBuffer.limit(32);
            charBuffer.put(cArr[i10]);
        }
    }

    private final int c(int i10, int i11) throws CharacterCodingException {
        ByteBuffer byteBuffer = f108117g;
        byteBuffer.limit(i10);
        f108118h.position(i11);
        int iB = b(true);
        CharsetDecoder charsetDecoder = f108113c;
        if (charsetDecoder == null) {
            Intrinsics.S("decoder");
            throw null;
        }
        charsetDecoder.reset();
        byteBuffer.position(0);
        return iB;
    }

    private final void e() {
        CharsetDecoder charsetDecoder = f108113c;
        if (charsetDecoder == null) {
            Intrinsics.S("decoder");
            throw null;
        }
        charsetDecoder.reset();
        f108117g.position(0);
        f108119i.setLength(0);
    }

    private final void f() {
        StringBuilder sb2 = f108119i;
        sb2.setLength(32);
        sb2.trimToSize();
    }

    private final void g(Charset charset) {
        CharsetDecoder charsetDecoderNewDecoder = charset.newDecoder();
        Intrinsics.o(charsetDecoderNewDecoder, "newDecoder(...)");
        f108113c = charsetDecoderNewDecoder;
        ByteBuffer byteBuffer = f108117g;
        byteBuffer.clear();
        CharBuffer charBuffer = f108118h;
        charBuffer.clear();
        byteBuffer.put((byte) 10);
        byteBuffer.flip();
        CharsetDecoder charsetDecoder = f108113c;
        if (charsetDecoder == null) {
            Intrinsics.S("decoder");
            throw null;
        }
        boolean z10 = false;
        charsetDecoder.decode(byteBuffer, charBuffer, false);
        if (charBuffer.position() == 1 && charBuffer.get(0) == '\n') {
            z10 = true;
        }
        f108114d = z10;
        e();
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x0078, code lost:
    
        if (r10 <= 0) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x007a, code lost:
    
        r0 = kotlin.io.LineReader.f108116f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0080, code lost:
    
        if (r0[r10 - 1] != '\n') goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0082, code lost:
    
        r1 = r10 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0084, code lost:
    
        if (r1 <= 0) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x008c, code lost:
    
        if (r0[r10 - 2] != '\r') goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x008e, code lost:
    
        r10 = r10 - 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0091, code lost:
    
        r10 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0092, code lost:
    
        r0 = kotlin.io.LineReader.f108119i;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0098, code lost:
    
        if (r0.length() != 0) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00a2, code lost:
    
        return new java.lang.String(kotlin.io.LineReader.f108116f, 0, r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00a3, code lost:
    
        r0.append(kotlin.io.LineReader.f108116f, 0, r10);
        r10 = r0.toString();
        kotlin.jvm.internal.Intrinsics.o(r10, "toString(...)");
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00b5, code lost:
    
        if (r0.length() <= 32) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00b7, code lost:
    
        f();
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00ba, code lost:
    
        r0.setLength(0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00be, code lost:
    
        return r10;
     */
    @m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized String d(@l InputStream inputStream, @l Charset charset) {
        int iC;
        try {
            Intrinsics.p(inputStream, "inputStream");
            Intrinsics.p(charset, "charset");
            CharsetDecoder charsetDecoder = f108113c;
            if (charsetDecoder == null) {
                g(charset);
            } else {
                if (charsetDecoder == null) {
                    Intrinsics.S("decoder");
                    throw null;
                }
                if (!Intrinsics.g(charsetDecoder.charset(), charset)) {
                    g(charset);
                }
            }
            int iA = 0;
            int iB = 0;
            while (true) {
                int i10 = inputStream.read();
                if (i10 != -1) {
                    int i11 = iA + 1;
                    f108115e[iA] = (byte) i10;
                    if (i10 == 10 || i11 == 32 || !f108114d) {
                        ByteBuffer byteBuffer = f108117g;
                        byteBuffer.limit(i11);
                        f108118h.position(iB);
                        iB = b(false);
                        if (iB > 0 && f108116f[iB - 1] == '\n') {
                            byteBuffer.position(0);
                            iC = iB;
                            break;
                        }
                        iA = a();
                    } else {
                        iA = i11;
                    }
                } else {
                    if (f108119i.length() == 0 && iA == 0 && iB == 0) {
                        return null;
                    }
                    iC = c(iA, iB);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}