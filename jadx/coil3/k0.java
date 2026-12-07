package coil3;

import android.content.Context;
import android.widget.ImageView;
import coil3.request.f;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: singletonImageLoaders.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aC\u0010\u000b\u001a\u00020\n*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0019\b\u0002\u0010\t\u001a\u0013\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0002\b\bH\u0086\b¢\u0006\u0004\b\u000b\u0010\f\u001a\u0014\u0010\r\u001a\u00020\u0007*\u00020\u0000H\u0086\b¢\u0006\u0004\b\r\u0010\u000e\"\u0016\u0010\u0004\u001a\u00020\u0003*\u00020\u000f8Æ\u0002¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011\"\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u0012*\u00020\u00008Æ\u0002¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Landroid/widget/ImageView;", "", "data", "Lcoil3/t;", "imageLoader", "Lkotlin/Function1;", "Lcoil3/request/f$a;", "", "Lkotlin/ExtensionFunctionType;", "builder", "Lcoil3/request/d;", "d", "(Landroid/widget/ImageView;Ljava/lang/Object;Lcoil3/t;Lkotlin/jvm/functions/Function1;)Lcoil3/request/d;", "a", "(Landroid/widget/ImageView;)V", "Landroid/content/Context;", "b", "(Landroid/content/Context;)Lcoil3/t;", "Lcoil3/request/l;", "c", "(Landroid/widget/ImageView;)Lcoil3/request/l;", "result", "coil_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nsingletonImageLoaders.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 singletonImageLoaders.android.kt\ncoil3/SingletonImageLoaders_androidKt\n*L\n1#1,60:1\n17#1:61\n*S KotlinDebug\n*F\n+ 1 singletonImageLoaders.android.kt\ncoil3/SingletonImageLoaders_androidKt\n*L\n37#1:61\n*E\n"})
public final class k0 {

    /* JADX INFO: compiled from: singletonImageLoaders.android.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
    public static final class a implements Function1<f.a, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f69234a = new a();

        public final void d(f.a aVar) {
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(f.a aVar) {
            return Unit.f107790a;
        }
    }

    public static final void a(@qd.l ImageView imageView) {
        coil3.util.c.a(imageView);
    }

    @qd.l
    public static final t b(@qd.l Context context) {
        return g0.a(context);
    }

    @qd.m
    public static final coil3.request.l c(@qd.l ImageView imageView) {
        return coil3.util.c.b(imageView);
    }

    @qd.l
    public static final coil3.request.d d(@qd.l ImageView imageView, @qd.m Object obj, @qd.l t tVar, @qd.l Function1<? super f.a, Unit> function1) {
        f.a aVar = new f.a(imageView.getContext());
        aVar.f(obj);
        coil3.request.k.e0(aVar, imageView);
        function1.invoke(aVar);
        return tVar.d(aVar.d());
    }

    public static /* synthetic */ coil3.request.d e(ImageView imageView, Object obj, t tVar, Function1 function1, int i10, Object obj2) {
        if ((i10 & 2) != 0) {
            tVar = g0.a(imageView.getContext());
        }
        if ((i10 & 4) != 0) {
            function1 = a.f69234a;
        }
        f.a aVar = new f.a(imageView.getContext());
        aVar.f(obj);
        coil3.request.k.e0(aVar, imageView);
        function1.invoke(aVar);
        return tVar.d(aVar.d());
    }
}