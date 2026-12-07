package androidx.emoji2.text.flatbuffer;

import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.CoderResult;
import java.nio.charset.StandardCharsets;

/* JADX INFO: compiled from: Utf8Old.java */
/* JADX INFO: loaded from: classes2.dex */
public class y extends w {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ThreadLocal<a> f45575b = ThreadLocal.withInitial(new x());

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: Utf8Old.java */
    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final CharsetEncoder f45576a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final CharsetDecoder f45577b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        CharSequence f45578c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        ByteBuffer f45579d = null;

        a() {
            Charset charset = StandardCharsets.UTF_8;
            this.f45576a = charset.newEncoder();
            this.f45577b = charset.newDecoder();
        }
    }

    public static /* synthetic */ a f() {
        return new a();
    }

    @Override // androidx.emoji2.text.flatbuffer.w
    public String a(ByteBuffer byteBuffer, int i10, int i11) {
        CharsetDecoder charsetDecoder = f45575b.get().f45577b;
        charsetDecoder.reset();
        ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
        byteBufferDuplicate.position(i10);
        byteBufferDuplicate.limit(i10 + i11);
        try {
            return charsetDecoder.decode(byteBufferDuplicate).toString();
        } catch (CharacterCodingException e10) {
            throw new IllegalArgumentException("Bad encoding", e10);
        }
    }

    @Override // androidx.emoji2.text.flatbuffer.w
    public void b(CharSequence charSequence, ByteBuffer byteBuffer) {
        a aVar = f45575b.get();
        if (aVar.f45578c != charSequence) {
            c(charSequence);
        }
        byteBuffer.put(aVar.f45579d);
    }

    @Override // androidx.emoji2.text.flatbuffer.w
    public int c(CharSequence charSequence) {
        a aVar = f45575b.get();
        int iMaxBytesPerChar = (int) (aVar.f45576a.maxBytesPerChar() * charSequence.length());
        ByteBuffer byteBuffer = aVar.f45579d;
        if (byteBuffer == null || byteBuffer.capacity() < iMaxBytesPerChar) {
            aVar.f45579d = ByteBuffer.allocate(Math.max(128, iMaxBytesPerChar));
        }
        aVar.f45579d.clear();
        aVar.f45578c = charSequence;
        CoderResult coderResultEncode = aVar.f45576a.encode(charSequence instanceof CharBuffer ? (CharBuffer) charSequence : CharBuffer.wrap(charSequence), aVar.f45579d, true);
        if (coderResultEncode.isError()) {
            try {
                coderResultEncode.throwException();
            } catch (CharacterCodingException e10) {
                throw new IllegalArgumentException("bad character encoding", e10);
            }
        }
        aVar.f45579d.flip();
        return aVar.f45579d.remaining();
    }
}