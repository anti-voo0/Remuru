package com.google.android.libraries.places.internal;

import androidx.fragment.app.v0;
import com.google.common.base.VerifyException;
import com.google.common.base.y0;
import java.util.Collections;
import java.util.EnumSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzbzk {
    private zzbzk() {
    }

    static Set zza(Map map) {
        Set setZzc = zzc(map, "retryableStatusCodes");
        y0.q(setZzc != null, "%s is required in retry policy", "retryableStatusCodes");
        y0.q(true ^ setZzc.contains(zzbnd.OK), "%s must not contain OK", "retryableStatusCodes");
        return setZzc;
    }

    static Set zzb(Map map) {
        Set setZzc = zzc(map, "nonFatalStatusCodes");
        if (setZzc == null) {
            return Collections.unmodifiableSet(EnumSet.noneOf(zzbnd.class));
        }
        y0.q(!setZzc.contains(zzbnd.OK), "%s must not contain OK", "nonFatalStatusCodes");
        return setZzc;
    }

    private static Set zzc(Map map, String str) {
        zzbnd zzbndVarZzg;
        List listZza = zzbtu.zza(map, str);
        if (listZza == null) {
            return null;
        }
        EnumSet enumSetNoneOf = EnumSet.noneOf(zzbnd.class);
        for (Object obj : listZza) {
            if (obj instanceof Double) {
                Double d10 = (Double) obj;
                int iIntValue = d10.intValue();
                y0.q(((double) iIntValue) == d10.doubleValue(), "Status code %s is not integral", obj);
                zzbndVarZzg = zzbng.zza(iIntValue).zzg();
                y0.q(zzbndVarZzg.zza() == d10.intValue(), "Status code %s is not valid", obj);
            } else {
                if (!(obj instanceof String)) {
                    String strValueOf = String.valueOf(obj);
                    String strValueOf2 = String.valueOf(obj.getClass());
                    throw new VerifyException(androidx.fragment.app.c.a(new StringBuilder(strValueOf.length() + 65 + strValueOf2.length()), "Can not convert status code ", strValueOf, " to Status.Code, because its type is ", strValueOf2));
                }
                try {
                    zzbnd zzbndVar = zzbnd.OK;
                    zzbndVarZzg = (zzbnd) Enum.valueOf(zzbnd.class, (String) obj);
                } catch (IllegalArgumentException e10) {
                    String strValueOf3 = String.valueOf(obj);
                    throw new VerifyException(v0.a(new StringBuilder(strValueOf3.length() + 25), "Status code ", strValueOf3, " is not valid"), e10);
                }
            }
            enumSetNoneOf.add(zzbndVarZzg);
        }
        return Collections.unmodifiableSet(enumSetNoneOf);
    }
}