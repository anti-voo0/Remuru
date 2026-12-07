package com.google.android.libraries.places.internal;

import androidx.fragment.app.v0;
import com.google.common.annotations.e;
import com.google.common.base.j0;
import java.nio.charset.StandardCharsets;
import java.util.BitSet;
import java.util.Locale;
import java.util.logging.Level;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
@ub.b
public abstract class zzblw {
    public static final /* synthetic */ int zza = 0;
    private static final BitSet zzb;
    private final String zzc;
    private final String zzd;
    private final byte[] zze;

    static {
        BitSet bitSet = new BitSet(127);
        bitSet.set(45);
        bitSet.set(95);
        bitSet.set(46);
        for (char c10 = '0'; c10 <= '9'; c10 = (char) (c10 + 1)) {
            bitSet.set(c10);
        }
        for (char c11 = 'a'; c11 <= 'z'; c11 = (char) (c11 + 1)) {
            bitSet.set(c11);
        }
        zzb = bitSet;
    }

    /* synthetic */ zzblw(String str, boolean z10, Object obj, byte[] bArr) {
        j0.F(str, "name");
        this.zzc = str;
        String lowerCase = str.toLowerCase(Locale.ROOT);
        j0.F(lowerCase, "name");
        j0.e(!lowerCase.isEmpty(), "token must have at least 1 tchar");
        if (lowerCase.equals("connection")) {
            zzblv zzblvVar = zzbma.zza;
            zzbma.zzc.logp(Level.WARNING, "io.grpc.Metadata$Key", "validateName", "Metadata key is 'Connection', which should not be used. That is used by HTTP/1 for connection-specific headers which are not to be forwarded. There is probably an HTTP/1 conversion bug. Simply removing the Connection header is not enough; you should remove all headers it references as well. See RFC 7230 section 6.1", (Throwable) new RuntimeException("exception to show backtrace"));
        }
        int i10 = 0;
        while (i10 < lowerCase.length()) {
            char cCharAt = lowerCase.charAt(i10);
            if (!z10 || cCharAt != ':') {
                j0.j(zzb.get(cCharAt), "Invalid character '%s' in key name '%s'", cCharAt, lowerCase);
            } else if (i10 == 0) {
                i10 = 0;
            } else {
                cCharAt = ':';
                j0.j(zzb.get(cCharAt), "Invalid character '%s' in key name '%s'", cCharAt, lowerCase);
            }
            i10++;
        }
        this.zzd = lowerCase;
        this.zze = lowerCase.getBytes(StandardCharsets.US_ASCII);
    }

    public static zzblw zzc(String str, zzblv zzblvVar) {
        return new zzblu(str, false, zzblvVar, null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return this.zzd.equals(((zzblw) obj).zzd);
    }

    public final int hashCode() {
        return this.zzd.hashCode();
    }

    public final String toString() {
        String str = this.zzd;
        return v0.a(new StringBuilder(String.valueOf(str).length() + 12), "Key{name='", str, "'}");
    }

    abstract byte[] zza(Object obj);

    abstract Object zzb(byte[] bArr);

    public final String zzd() {
        return this.zzd;
    }

    @e
    final byte[] zze() {
        return this.zze;
    }
}