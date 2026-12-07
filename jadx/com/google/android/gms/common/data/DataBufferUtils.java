package com.google.android.gms.common.data;

import android.os.Bundle;
import androidx.annotation.o0;
import com.google.android.gms.common.annotation.KeepForSdk;
import java.util.ArrayList;
import java.util.Iterator;
import org.jsoup.select.h;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class DataBufferUtils {

    @o0
    @KeepForSdk
    public static final String KEY_NEXT_PAGE_TOKEN = "next_page_token";

    @o0
    @KeepForSdk
    public static final String KEY_PREV_PAGE_TOKEN = "prev_page_token";

    private DataBufferUtils() {
    }

    @o0
    public static <T, E extends Freezable<T>> ArrayList<T> freezeAndClose(@o0 DataBuffer<E> dataBuffer) {
        h hVar = (ArrayList<T>) new ArrayList(dataBuffer.getCount());
        try {
            Iterator it = dataBuffer.iterator();
            while (it.hasNext()) {
                hVar.add(((Freezable) it.next()).freeze());
            }
            return hVar;
        } finally {
            dataBuffer.close();
        }
    }

    public static boolean hasData(@o0 DataBuffer<?> dataBuffer) {
        return dataBuffer != null && dataBuffer.getCount() > 0;
    }

    public static boolean hasNextPage(@o0 DataBuffer<?> dataBuffer) {
        Bundle metadata = dataBuffer.getMetadata();
        return (metadata == null || metadata.getString("next_page_token") == null) ? false : true;
    }

    public static boolean hasPrevPage(@o0 DataBuffer<?> dataBuffer) {
        Bundle metadata = dataBuffer.getMetadata();
        return (metadata == null || metadata.getString("prev_page_token") == null) ? false : true;
    }
}