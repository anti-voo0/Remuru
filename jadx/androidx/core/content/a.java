package androidx.core.content;

import android.content.ContentProvider;
import android.content.Context;

/* JADX INFO: compiled from: ContentProviderCompat.java */
/* JADX INFO: loaded from: classes2.dex */
public final class a {
    private a() {
    }

    public static Context a(ContentProvider contentProvider) {
        Context context = contentProvider.getContext();
        if (context != null) {
            return context;
        }
        throw new IllegalStateException("Cannot find context from the provider.");
    }
}