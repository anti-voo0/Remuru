package com.google.android.gms.common.internal;

import android.os.Bundle;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.camera.core.impl.utils.i;
import com.google.android.gms.common.annotation.KeepForSdk;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: classes4.dex */
@KeepForSdk
public final class Objects {

    /* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
    @KeepForSdk
    public static final class ToStringHelper {
        private final List zza;
        private final Object zzb;

        /* synthetic */ ToStringHelper(Object obj, zzai zzaiVar) {
            Preconditions.checkNotNull(obj);
            this.zzb = obj;
            this.zza = new ArrayList();
        }

        @o0
        @KeepForSdk
        @y5.a
        public ToStringHelper add(@o0 String str, @q0 Object obj) {
            Preconditions.checkNotNull(str);
            this.zza.add(i.a(str, "=", String.valueOf(obj)));
            return this;
        }

        @o0
        @KeepForSdk
        public String toString() {
            StringBuilder sb2 = new StringBuilder(100);
            sb2.append(this.zzb.getClass().getSimpleName());
            sb2.append('{');
            int size = this.zza.size();
            for (int i10 = 0; i10 < size; i10++) {
                sb2.append((String) this.zza.get(i10));
                if (i10 < size - 1) {
                    sb2.append(", ");
                }
            }
            sb2.append('}');
            return sb2.toString();
        }
    }

    private Objects() {
        throw new AssertionError("Uninstantiable");
    }

    @KeepForSdk
    public static boolean checkBundlesEquality(@o0 Bundle bundle, @o0 Bundle bundle2) {
        if (bundle == null || bundle2 == null) {
            return bundle == bundle2;
        }
        if (bundle.size() != bundle2.size()) {
            return false;
        }
        Set<String> setKeySet = bundle.keySet();
        if (!setKeySet.containsAll(bundle2.keySet())) {
            return false;
        }
        for (String str : setKeySet) {
            if (!equal(bundle.get(str), bundle2.get(str))) {
                return false;
            }
        }
        return true;
    }

    @KeepForSdk
    public static boolean equal(@q0 Object obj, @q0 Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    @KeepForSdk
    public static int hashCode(@o0 Object... objArr) {
        return Arrays.hashCode(objArr);
    }

    @o0
    @KeepForSdk
    public static ToStringHelper toStringHelper(@o0 Object obj) {
        return new ToStringHelper(obj, null);
    }
}