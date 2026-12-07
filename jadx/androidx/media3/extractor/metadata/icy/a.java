package androidx.media3.extractor.metadata.icy;

import androidx.annotation.q0;
import androidx.media3.common.g1;
import androidx.media3.common.util.h1;
import java.nio.ByteBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.StandardCharsets;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: IcyDecoder.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class a extends androidx.media3.extractor.metadata.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CharsetDecoder f55607a = StandardCharsets.UTF_8.newDecoder();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CharsetDecoder f55608b = StandardCharsets.ISO_8859_1.newDecoder();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f55605d = "streamtitle";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f55606e = "streamurl";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Pattern f55604c = Pattern.compile("(.+?)='(.*?)';", 32);

    @q0
    private String c(ByteBuffer byteBuffer) {
        try {
            return this.f55607a.decode(byteBuffer).toString();
        } catch (CharacterCodingException unused) {
            try {
                String string = this.f55608b.decode(byteBuffer).toString();
                this.f55608b.reset();
                byteBuffer.rewind();
                return string;
            } catch (CharacterCodingException unused2) {
                this.f55608b.reset();
                byteBuffer.rewind();
                return null;
            } catch (Throwable th) {
                this.f55608b.reset();
                byteBuffer.rewind();
                throw th;
            }
        } finally {
            this.f55607a.reset();
            byteBuffer.rewind();
        }
    }

    @Override // androidx.media3.extractor.metadata.d
    protected g1 b(androidx.media3.extractor.metadata.b bVar, ByteBuffer byteBuffer) {
        String strC = c(byteBuffer);
        byte[] bArr = new byte[byteBuffer.limit()];
        byteBuffer.get(bArr);
        String str = null;
        if (strC == null) {
            return new g1(new c(bArr, null, null));
        }
        Matcher matcher = f55604c.matcher(strC);
        String str2 = null;
        for (int iEnd = 0; matcher.find(iEnd); iEnd = matcher.end()) {
            String strGroup = matcher.group(1);
            String strGroup2 = matcher.group(2);
            if (strGroup != null) {
                String strG = com.google.common.base.c.g(strGroup);
                strG.getClass();
                if (strG.equals("streamurl")) {
                    str2 = strGroup2;
                } else if (strG.equals("streamtitle")) {
                    str = strGroup2;
                }
            }
        }
        return new g1(new c(bArr, str, str2));
    }
}