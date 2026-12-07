package coil3.decode;

import android.content.res.AssetFileDescriptor;
import android.graphics.ImageDecoder;
import android.os.Build;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import androidx.annotation.x0;
import coil3.decode.u;
import java.util.concurrent.Callable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okio.s0;

/* JADX INFO: compiled from: StaticImageDecoder.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a%\u0010\u0006\u001a\u0004\u0018\u00010\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcoil3/decode/u;", "Lcoil3/request/p;", "options", "", "animated", "Landroid/graphics/ImageDecoder$Source;", "b", "(Lcoil3/decode/u;Lcoil3/request/p;Z)Landroid/graphics/ImageDecoder$Source;", "coil-core_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class l0 {
    public static AssetFileDescriptor a(AssetFileDescriptor assetFileDescriptor) {
        return assetFileDescriptor;
    }

    @qd.m
    @x0(28)
    @j4.c
    public static final ImageDecoder.Source b(@qd.l u uVar, @qd.l coil3.request.p pVar, boolean z10) {
        s0 s0VarS2;
        if (uVar.X() == okio.v.f115970b && (s0VarS2 = uVar.s2()) != null) {
            return ImageDecoder.createSource(s0VarS2.B());
        }
        u.a metadata = uVar.getMetadata();
        if (metadata instanceof a) {
            return ImageDecoder.createSource(pVar.c().getAssets(), ((a) metadata).a());
        }
        if ((metadata instanceof g) && Build.VERSION.SDK_INT >= 29) {
            try {
                final AssetFileDescriptor assetFileDescriptorA = ((g) metadata).a();
                Os.lseek(assetFileDescriptorA.getFileDescriptor(), assetFileDescriptorA.getStartOffset(), OsConstants.SEEK_SET);
                return ImageDecoder.createSource((Callable<AssetFileDescriptor>) new Callable() { // from class: coil3.decode.k0
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return assetFileDescriptorA;
                    }
                });
            } catch (ErrnoException unused) {
                return null;
            }
        }
        if (metadata instanceof w) {
            w wVar = (w) metadata;
            if (Intrinsics.g(wVar.b(), pVar.c().getPackageName())) {
                return ImageDecoder.createSource(pVar.c().getResources(), wVar.c());
            }
        }
        if (!(metadata instanceof f)) {
            return null;
        }
        if (Build.VERSION.SDK_INT >= 30 || !z10 || ((f) metadata).a().isDirect()) {
            return ImageDecoder.createSource(((f) metadata).a());
        }
        return null;
    }

    private static final AssetFileDescriptor c(AssetFileDescriptor assetFileDescriptor) {
        return assetFileDescriptor;
    }
}