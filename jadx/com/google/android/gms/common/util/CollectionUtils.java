package com.google.android.gms.common.util;

import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.collection.d;
import androidx.compose.foundation.text.input.j;
import com.google.android.gms.common.annotation.KeepForSdk;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import y5.l;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: classes4.dex */
@KeepForSdk
public final class CollectionUtils {
    private CollectionUtils() {
    }

    @KeepForSdk
    public static boolean isEmpty(@q0 Collection<?> collection) {
        if (collection == null) {
            return true;
        }
        return collection.isEmpty();
    }

    @Deprecated
    @l(imports = {"java.util.Collections"}, replacement = "Collections.emptyList()")
    @o0
    @KeepForSdk
    public static <T> List<T> listOf() {
        return Collections.EMPTY_LIST;
    }

    @o0
    @KeepForSdk
    public static <K, V> Map<K, V> mapOf(@o0 K k10, @o0 V v10, @o0 K k11, @o0 V v11, @o0 K k12, @o0 V v12) {
        Map mapZza = zza(3, false);
        mapZza.put(k10, v10);
        mapZza.put(k11, v11);
        mapZza.put(k12, v12);
        return Collections.unmodifiableMap(mapZza);
    }

    @o0
    @KeepForSdk
    public static <K, V> Map<K, V> mapOfKeyValueArrays(@o0 K[] kArr, @o0 V[] vArr) {
        int length = kArr.length;
        int length2 = vArr.length;
        if (length != length2) {
            throw new IllegalArgumentException(j.a("Key and values array lengths not equal: ", length, " != ", length2));
        }
        if (length == 0) {
            return Collections.EMPTY_MAP;
        }
        if (length == 1) {
            return Collections.singletonMap(kArr[0], vArr[0]);
        }
        Map mapZza = zza(length, false);
        for (int i10 = 0; i10 < kArr.length; i10++) {
            mapZza.put(kArr[i10], vArr[i10]);
        }
        return Collections.unmodifiableMap(mapZza);
    }

    @o0
    @KeepForSdk
    public static <T> Set<T> mutableSetOfWithSize(int i10) {
        return i10 == 0 ? new d() : zzb(i10, true);
    }

    @o0
    @KeepForSdk
    @Deprecated
    public static <T> Set<T> setOf(@o0 T t10, @o0 T t11, @o0 T t12) {
        Set setZzb = zzb(3, false);
        setZzb.add(t10);
        setZzb.add(t11);
        setZzb.add(t12);
        return Collections.unmodifiableSet(setZzb);
    }

    private static Map zza(int i10, boolean z10) {
        return i10 <= 256 ? new androidx.collection.a(i10) : new HashMap(i10, 1.0f);
    }

    private static Set zzb(int i10, boolean z10) {
        if (i10 <= (true != z10 ? 256 : 128)) {
            return new d(i10);
        }
        return new HashSet(i10, true != z10 ? 1.0f : 0.75f);
    }

    @Deprecated
    @l(imports = {"java.util.Collections"}, replacement = "Collections.singletonList(item)")
    @o0
    @KeepForSdk
    public static <T> List<T> listOf(@o0 T t10) {
        return Collections.singletonList(t10);
    }

    @o0
    @KeepForSdk
    @Deprecated
    public static <T> List<T> listOf(@o0 T... tArr) {
        int length = tArr.length;
        if (length == 0) {
            return Collections.EMPTY_LIST;
        }
        if (length != 1) {
            return Collections.unmodifiableList(Arrays.asList(tArr));
        }
        return Collections.singletonList(tArr[0]);
    }

    @o0
    @KeepForSdk
    public static <K, V> Map<K, V> mapOf(@o0 K k10, @o0 V v10, @o0 K k11, @o0 V v11, @o0 K k12, @o0 V v12, @o0 K k13, @o0 V v13, @o0 K k14, @o0 V v14, @o0 K k15, @o0 V v15) {
        Map mapZza = zza(6, false);
        mapZza.put(k10, v10);
        mapZza.put(k11, v11);
        mapZza.put(k12, v12);
        mapZza.put(k13, v13);
        mapZza.put(k14, v14);
        mapZza.put(k15, v15);
        return Collections.unmodifiableMap(mapZza);
    }

    @o0
    @KeepForSdk
    @Deprecated
    public static <T> Set<T> setOf(@o0 T... tArr) {
        int length = tArr.length;
        if (length == 0) {
            return Collections.EMPTY_SET;
        }
        if (length == 1) {
            return Collections.singleton(tArr[0]);
        }
        if (length == 2) {
            T t10 = tArr[0];
            T t11 = tArr[1];
            Set setZzb = zzb(2, false);
            setZzb.add(t10);
            setZzb.add(t11);
            return Collections.unmodifiableSet(setZzb);
        }
        if (length == 3) {
            return setOf(tArr[0], tArr[1], tArr[2]);
        }
        if (length != 4) {
            Set setZzb2 = zzb(length, false);
            Collections.addAll(setZzb2, tArr);
            return Collections.unmodifiableSet(setZzb2);
        }
        T t12 = tArr[0];
        T t13 = tArr[1];
        T t14 = tArr[2];
        T t15 = tArr[3];
        Set setZzb3 = zzb(4, false);
        setZzb3.add(t12);
        setZzb3.add(t13);
        setZzb3.add(t14);
        setZzb3.add(t15);
        return Collections.unmodifiableSet(setZzb3);
    }
}