package org.java_websocket_new.util;

import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CodingErrorAction;
import org.java_websocket_new.exceptions.InvalidDataException;

/* JADX INFO: compiled from: Charsetfunctions.java */
/* JADX INFO: loaded from: classes7.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static CodingErrorAction f116712a = CodingErrorAction.REPORT;

    public static byte[] a(String str) {
        try {
            return str.getBytes("ASCII");
        } catch (UnsupportedEncodingException e10) {
            throw new RuntimeException(e10);
        }
    }

    public static void b(String[] strArr) throws InvalidDataException {
        f(g("\u0000"));
        c(a("\u0000"));
    }

    public static String c(byte[] bArr) {
        return d(bArr, 0, bArr.length);
    }

    public static String d(byte[] bArr, int i10, int i11) {
        try {
            return new String(bArr, i10, i11, "ASCII");
        } catch (UnsupportedEncodingException e10) {
            throw new RuntimeException(e10);
        }
    }

    public static String e(ByteBuffer byteBuffer) throws InvalidDataException {
        CharsetDecoder charsetDecoderNewDecoder = Charset.forName("UTF8").newDecoder();
        charsetDecoderNewDecoder.onMalformedInput(f116712a);
        charsetDecoderNewDecoder.onUnmappableCharacter(f116712a);
        try {
            byteBuffer.mark();
            String string = charsetDecoderNewDecoder.decode(byteBuffer).toString();
            byteBuffer.reset();
            return string;
        } catch (CharacterCodingException e10) {
            throw new InvalidDataException(1007, e10);
        }
    }

    public static String f(byte[] bArr) throws InvalidDataException {
        return e(ByteBuffer.wrap(bArr));
    }

    public static byte[] g(String str) {
        try {
            return str.getBytes("UTF8");
        } catch (UnsupportedEncodingException e10) {
            throw new RuntimeException(e10);
        }
    }
}