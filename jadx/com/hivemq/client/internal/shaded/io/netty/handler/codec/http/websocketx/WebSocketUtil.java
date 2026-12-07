package com.hivemq.client.internal.shaded.io.netty.handler.codec.http.websocketx;

import com.hivemq.client.internal.shaded.io.netty.buffer.ByteBuf;
import com.hivemq.client.internal.shaded.io.netty.buffer.Unpooled;
import com.hivemq.client.internal.shaded.io.netty.util.CharsetUtil;
import com.hivemq.client.internal.shaded.io.netty.util.concurrent.FastThreadLocal;
import com.hivemq.client.internal.shaded.io.netty.util.internal.PlatformDependent;
import com.hivemq.client.internal.shaded.io.netty.util.internal.SuppressJava6Requirement;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;

/* JADX INFO: loaded from: classes5.dex */
final class WebSocketUtil {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final FastThreadLocal<MessageDigest> MD5 = new FastThreadLocal<MessageDigest>() { // from class: com.hivemq.client.internal.shaded.io.netty.handler.codec.http.websocketx.WebSocketUtil.1
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.hivemq.client.internal.shaded.io.netty.util.concurrent.FastThreadLocal
        public MessageDigest initialValue() throws Exception {
            try {
                return MessageDigest.getInstance("MD5");
            } catch (NoSuchAlgorithmException unused) {
                throw new InternalError("MD5 not supported on this platform - Outdated?");
            }
        }
    };
    private static final FastThreadLocal<MessageDigest> SHA1 = new FastThreadLocal<MessageDigest>() { // from class: com.hivemq.client.internal.shaded.io.netty.handler.codec.http.websocketx.WebSocketUtil.2
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.hivemq.client.internal.shaded.io.netty.util.concurrent.FastThreadLocal
        public MessageDigest initialValue() throws Exception {
            try {
                return MessageDigest.getInstance("SHA1");
            } catch (NoSuchAlgorithmException unused) {
                throw new InternalError("SHA-1 not supported on this platform - Outdated?");
            }
        }
    };

    private WebSocketUtil() {
    }

    @SuppressJava6Requirement(reason = "Guarded with java version check")
    static String base64(byte[] bArr) {
        if (PlatformDependent.javaVersion() >= 8) {
            return Base64.getEncoder().encodeToString(bArr);
        }
        ByteBuf byteBufWrappedBuffer = Unpooled.wrappedBuffer(bArr);
        try {
            ByteBuf byteBufEncode = com.hivemq.client.internal.shaded.io.netty.handler.codec.base64.Base64.encode(byteBufWrappedBuffer);
            try {
                return byteBufEncode.toString(CharsetUtil.UTF_8);
            } finally {
                byteBufEncode.release();
            }
        } finally {
            byteBufWrappedBuffer.release();
        }
    }

    static int byteAtIndex(int i10, int i11) {
        return (i10 >> ((3 - i11) * 8)) & 255;
    }

    private static byte[] digest(FastThreadLocal<MessageDigest> fastThreadLocal, byte[] bArr) {
        MessageDigest messageDigest = fastThreadLocal.get();
        messageDigest.reset();
        return messageDigest.digest(bArr);
    }

    static byte[] md5(byte[] bArr) {
        return digest(MD5, bArr);
    }

    static byte[] randomBytes(int i10) {
        byte[] bArr = new byte[i10];
        PlatformDependent.threadLocalRandom().nextBytes(bArr);
        return bArr;
    }

    static int randomNumber(int i10, int i11) {
        return (int) ((PlatformDependent.threadLocalRandom().nextDouble() * ((double) (i11 - i10))) + ((double) i10));
    }

    static byte[] sha1(byte[] bArr) {
        return digest(SHA1, bArr);
    }
}