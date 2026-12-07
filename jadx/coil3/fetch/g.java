package coil3.fetch;

import android.content.ContentResolver;
import android.content.res.AssetFileDescriptor;
import android.graphics.Point;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import androidx.annotation.m1;
import coil3.decode.x;
import coil3.fetch.j;
import coil3.l0;
import coil3.n0;
import coil3.request.p;
import coil3.size.a;
import coil3.t;
import java.io.FileNotFoundException;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okio.m0;

/* JADX INFO: compiled from: ContentUriFetcher.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001:\u0001\fB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0011\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bH\u0096@¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0011\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcoil3/fetch/g;", "Lcoil3/fetch/j;", "Lcoil3/l0;", "data", "Lcoil3/request/p;", "options", "<init>", "(Lcoil3/l0;Lcoil3/request/p;)V", "Landroid/os/Bundle;", "d", "()Landroid/os/Bundle;", "Lcoil3/fetch/i;", "a", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "b", "(Lcoil3/l0;)Z", "c", "Lcoil3/l0;", "Lcoil3/request/p;", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nContentUriFetcher.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ContentUriFetcher.kt\ncoil3/fetch/ContentUriFetcher\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,103:1\n1#2:104\n*E\n"})
public final class g implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final l0 f69029a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final p f69030b;

    /* JADX INFO: compiled from: ContentUriFetcher.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0007\u0010\bJ)\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcoil3/fetch/g$a;", "Lcoil3/fetch/j$a;", "Lcoil3/l0;", "<init>", "()V", "data", "", "c", "(Lcoil3/l0;)Z", "Lcoil3/request/p;", "options", "Lcoil3/t;", "imageLoader", "Lcoil3/fetch/j;", "b", "(Lcoil3/l0;Lcoil3/request/p;Lcoil3/t;)Lcoil3/fetch/j;", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a implements j.a<l0> {
        private final boolean c(l0 l0Var) {
            return Intrinsics.g(l0Var.e(), "content");
        }

        @Override // coil3.fetch.j.a
        @qd.m
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public j a(@qd.l l0 l0Var, @qd.l p pVar, @qd.l t tVar) {
            if (c(l0Var)) {
                return new g(l0Var, pVar);
            }
            return null;
        }
    }

    public g(@qd.l l0 l0Var, @qd.l p pVar) {
        this.f69029a = l0Var;
        this.f69030b = pVar;
    }

    private final Bundle d() {
        coil3.size.a aVarF = this.f69030b.l().f();
        a.C0700a c0700a = aVarF instanceof a.C0700a ? (a.C0700a) aVarF : null;
        if (c0700a == null) {
            return null;
        }
        int iH = c0700a.h();
        coil3.size.a aVarE = this.f69030b.l().e();
        a.C0700a c0700a2 = aVarE instanceof a.C0700a ? (a.C0700a) aVarE : null;
        if (c0700a2 == null) {
            return null;
        }
        int iH2 = c0700a2.h();
        Bundle bundle = new Bundle(1);
        bundle.putParcelable("android.content.extra.SIZE", new Point(iH, iH2));
        return bundle;
    }

    @Override // coil3.fetch.j
    @qd.m
    public Object a(@qd.l Continuation<? super i> continuation) throws FileNotFoundException {
        AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor;
        Uri uriA = n0.a(this.f69029a);
        ContentResolver contentResolver = this.f69030b.c().getContentResolver();
        if (b(this.f69029a)) {
            assetFileDescriptorOpenAssetFileDescriptor = contentResolver.openAssetFileDescriptor(uriA, "r");
            if (assetFileDescriptorOpenAssetFileDescriptor == null) {
                throw new IllegalStateException(("Unable to find a contact photo associated with '" + uriA + "'.").toString());
            }
        } else if (Build.VERSION.SDK_INT < 29 || !c(this.f69029a)) {
            assetFileDescriptorOpenAssetFileDescriptor = contentResolver.openAssetFileDescriptor(uriA, "r");
            if (assetFileDescriptorOpenAssetFileDescriptor == null) {
                throw new IllegalStateException(("Unable to open '" + uriA + "'.").toString());
            }
        } else {
            assetFileDescriptorOpenAssetFileDescriptor = contentResolver.openTypedAssetFile(uriA, "image/*", d(), null);
            if (assetFileDescriptorOpenAssetFileDescriptor == null) {
                throw new IllegalStateException(("Unable to find a music thumbnail associated with '" + uriA + "'.").toString());
            }
        }
        return new o(new x(m0.e(m0.u(assetFileDescriptorOpenAssetFileDescriptor.createInputStream())), this.f69030b.g(), new coil3.decode.g(this.f69029a, assetFileDescriptorOpenAssetFileDescriptor)), contentResolver.getType(uriA), coil3.decode.h.DISK);
    }

    @m1
    public final boolean b(@qd.l l0 l0Var) {
        return Intrinsics.g(l0Var.a(), "com.android.contacts") && Intrinsics.g(CollectionsKt.A3(coil3.m0.f(l0Var)), "display_photo");
    }

    @m1
    public final boolean c(@qd.l l0 l0Var) {
        List<String> listF;
        int size;
        return Intrinsics.g(l0Var.a(), "media") && (size = (listF = coil3.m0.f(l0Var)).size()) >= 3 && Intrinsics.g(listF.get(size + (-3)), "audio") && Intrinsics.g(listF.get(size + (-2)), "albums");
    }
}