package com.google.android.libraries.places.internal;

import com.google.common.collect.mb;
import com.google.common.collect.y6;
import java.util.Iterator;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzxi {
    public static final /* synthetic */ int zza = 0;
    private static final y6 zzb = y6.S("http", "https", "mailto", "ftp");
    private static final y6 zzc = y6.U("audio/3gpp2", "audio/3gpp", "audio/aac", "audio/midi", "audio/mp3", "audio/mp4", "audio/mpeg", "audio/oga", "audio/ogg", "audio/opus", "audio/x-m4a", "audio/x-matroska", "audio/x-wav", "audio/wav", "audio/webm", "image/bmp", "image/gif", "image/jpeg", "image/jpg", "image/png", "image/svg+xml", "image/tiff", "image/webp", "image/x-icon", "video/mpeg", "video/mp4", "video/ogg", "video/webm", "video/x-matroska", "font/ttf");
    private static final y6 zzd = y6.J();

    /* JADX WARN: Multi-variable type inference failed */
    public static zzxh zza(String str, zzxh zzxhVar) {
        char cCharAt;
        int i10;
        char cCharAt2;
        char cCharAt3;
        y6 y6Var = zzd;
        String strG = com.google.common.base.c.g(str);
        mb it = zzb.iterator();
        while (true) {
            if (!it.hasNext()) {
                if (strG.startsWith("data:")) {
                    String strG2 = com.google.common.base.c.g(str);
                    if (strG2.startsWith("data:") && strG2.length() > 5) {
                        int i11 = 5;
                        while (i11 < strG2.length() && (cCharAt3 = strG2.charAt(i11)) != ';' && cCharAt3 != ',') {
                            i11++;
                        }
                        if (zzc.contains(strG2.substring(5, i11)) && strG2.startsWith(";base64,", i11) && (i10 = i11 + 8) < strG2.length()) {
                            while (i10 < strG2.length() && (cCharAt2 = strG2.charAt(i10)) != '=') {
                                if ((cCharAt2 < 'a' || cCharAt2 > 'z') && !((cCharAt2 >= '0' && cCharAt2 <= '9') || cCharAt2 == '+' || cCharAt2 == '/')) {
                                    break;
                                }
                                i10++;
                            }
                            while (i10 < strG2.length()) {
                                if (strG2.charAt(i10) == '=') {
                                    i10++;
                                }
                            }
                        }
                    }
                    return zzxhVar;
                }
                Iterator<E> it2 = y6Var.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        if (strG.startsWith(String.valueOf(com.google.common.base.c.g(((zzxd) it2.next()).name()).replace('_', org.objectweb.asm.signature.b.f117578c)).concat(":"))) {
                            break;
                        }
                    } else {
                        for (int i12 = 0; i12 < str.length() && (cCharAt = str.charAt(i12)) != '#' && cCharAt != '/'; i12++) {
                            if (cCharAt != ':') {
                                if (cCharAt == '?') {
                                    break;
                                }
                            }
                        }
                    }
                }
            } else {
                if (strG.startsWith(String.valueOf((String) it.next()).concat(":"))) {
                    break;
                }
            }
        }
        return new zzxh(str);
    }
}