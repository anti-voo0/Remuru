package com.bumptech.glide.load.engine.bitmap_recycle;

import androidx.compose.material3.ob;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: compiled from: PrettyPrintTreeMap.java */
/* JADX INFO: loaded from: classes3.dex */
class n<K, V> extends TreeMap<K, V> {
    n() {
    }

    @Override // java.util.AbstractMap
    public String toString() {
        StringBuilder sbA = ob.a("( ");
        for (Map.Entry<K, V> entry : entrySet()) {
            sbA.append('{');
            sbA.append(entry.getKey());
            sbA.append(':');
            sbA.append(entry.getValue());
            sbA.append("}, ");
        }
        if (!isEmpty()) {
            sbA.replace(sbA.length() - 2, sbA.length(), "");
        }
        sbA.append(" )");
        return sbA.toString();
    }
}