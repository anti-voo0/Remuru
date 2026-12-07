package com.google.android.libraries.places.internal;

import com.hivemq.client.internal.shaded.io.netty.util.internal.StringUtil;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import okio.h1;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzui implements zztq {
    private static final Set zza = new HashSet(Arrays.asList(Boolean.class, Byte.class, Short.class, Integer.class, Long.class, Float.class, Double.class));
    private final StringBuilder zzd;
    private boolean zze = false;
    private final String zzb = "[CONTEXT ";
    private final String zzc = " ]";

    public zzui(String str, String str2, StringBuilder sb2) {
        this.zzd = sb2;
    }

    private static int zzc(String str, int i10) {
        while (i10 < str.length()) {
            char cCharAt = str.charAt(i10);
            if (cCharAt < ' ' || cCharAt == '\"' || cCharAt == '\\') {
                return i10;
            }
            i10++;
        }
        return -1;
    }

    @Override // com.google.android.libraries.places.internal.zztq
    public final void zza(String str, Object obj) {
        boolean z10 = this.zze;
        char c10 = StringUtil.SPACE;
        if (z10) {
            this.zzd.append(StringUtil.SPACE);
        } else {
            StringBuilder sb2 = this.zzd;
            if (sb2.length() > 0) {
                if (sb2.length() > 1000 || sb2.indexOf("\n") != -1) {
                    c10 = '\n';
                }
                sb2.append(c10);
            }
            sb2.append(this.zzb);
            this.zze = true;
        }
        StringBuilder sb3 = this.zzd;
        sb3.append(str);
        sb3.append(org.objectweb.asm.signature.b.f117579d);
        if (obj == null) {
            sb3.append(true);
            return;
        }
        if (zza.contains(obj.getClass())) {
            sb3.append(obj);
            return;
        }
        sb3.append('\"');
        String string = obj.toString();
        int i10 = 0;
        while (true) {
            int iZzc = zzc(string, i10);
            if (iZzc == -1) {
                sb3.append((CharSequence) string, i10, string.length());
                sb3.append('\"');
                return;
            }
            sb3.append((CharSequence) string, i10, iZzc);
            i10 = iZzc + 1;
            char cCharAt = string.charAt(iZzc);
            if (cCharAt == '\t') {
                cCharAt = 't';
            } else if (cCharAt == '\n') {
                cCharAt = 'n';
            } else if (cCharAt == '\r') {
                cCharAt = 'r';
            } else if (cCharAt != '\"' && cCharAt != '\\') {
                sb3.append(h1.f115765b);
            }
            sb3.append("\\");
            sb3.append(cCharAt);
        }
    }

    public final void zzb() {
        if (this.zze) {
            this.zzd.append(this.zzc);
        }
    }
}