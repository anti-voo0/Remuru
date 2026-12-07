package androidx.media3.datasource.cache;

import androidx.media3.common.util.h1;
import androidx.media3.datasource.v;

/* JADX INFO: compiled from: CacheKeyFactory.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public interface f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f49959a = new e();

    static /* synthetic */ String a(v vVar) {
        String str = vVar.f50137i;
        return str != null ? str : vVar.f50129a.toString();
    }

    String b(v vVar);
}