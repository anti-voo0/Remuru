package coil3.decode;

import android.content.res.AssetFileDescriptor;
import coil3.decode.u;
import kotlin.Metadata;

/* JADX INFO: compiled from: ImageSource.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\f\u001a\u0004\b\b\u0010\r¨\u0006\u000e"}, d2 = {"Lcoil3/decode/g;", "Lcoil3/decode/u$a;", "Lcoil3/l0;", "uri", "Landroid/content/res/AssetFileDescriptor;", "assetFileDescriptor", "<init>", "(Lcoil3/l0;Landroid/content/res/AssetFileDescriptor;)V", "a", "Lcoil3/l0;", "b", "()Lcoil3/l0;", "Landroid/content/res/AssetFileDescriptor;", "()Landroid/content/res/AssetFileDescriptor;", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class g extends u.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final coil3.l0 f68914a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final AssetFileDescriptor f68915b;

    public g(@qd.l coil3.l0 l0Var, @qd.l AssetFileDescriptor assetFileDescriptor) {
        this.f68914a = l0Var;
        this.f68915b = assetFileDescriptor;
    }

    @qd.l
    public final AssetFileDescriptor a() {
        return this.f68915b;
    }

    @qd.l
    public final coil3.l0 b() {
        return this.f68914a;
    }
}