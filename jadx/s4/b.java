package s4;

import android.media.MediaDataSource;
import coil3.fetch.j;
import coil3.util.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import qd.m;
import r4.b;

/* JADX INFO: compiled from: MediaDataSourceFetcherServiceLoaderTarget.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0011\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\bH\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Ls4/b;", "Lcoil3/util/l;", "Landroid/media/MediaDataSource;", "<init>", "()V", "Lr4/b$a;", "a", "()Lr4/b$a;", "Lkotlin/reflect/KClass;", "type", "()Lkotlin/reflect/KClass;", "coil-video_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class b implements l<MediaDataSource> {
    @m
    public b.a a() {
        return new b.a();
    }

    @Override // coil3.util.l
    public j.a<MediaDataSource> factory() {
        return new b.a();
    }

    @Override // coil3.util.l
    @m
    public KClass<MediaDataSource> type() {
        return Reflection.d(MediaDataSource.class);
    }
}