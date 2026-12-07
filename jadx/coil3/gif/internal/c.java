package coil3.gif.internal;

import android.os.Build;
import coil3.decode.k;
import coil3.gif.f;
import coil3.gif.k;
import coil3.util.j;
import kotlin.Metadata;
import qd.l;

/* JADX INFO: compiled from: GifDecoderServiceLoaderTarget.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcoil3/gif/internal/c;", "Lcoil3/util/j;", "<init>", "()V", "Lcoil3/decode/k$a;", "factory", "()Lcoil3/decode/k$a;", "coil-gif_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class c implements j {
    @Override // coil3.util.j
    @l
    public k.a factory() {
        return Build.VERSION.SDK_INT >= 28 ? new f.a(false, 1, null) : new k.a(false, 1, null);
    }
}