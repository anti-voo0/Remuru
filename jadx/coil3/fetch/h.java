package coil3.fetch;

import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import coil3.fetch.j;
import coil3.request.p;
import coil3.t;
import coil3.util.k0;
import coil3.x;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: DrawableFetcher.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001:\u0001\tB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bH\u0096@¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcoil3/fetch/h;", "Lcoil3/fetch/j;", "Landroid/graphics/drawable/Drawable;", "data", "Lcoil3/request/p;", "options", "<init>", "(Landroid/graphics/drawable/Drawable;Lcoil3/request/p;)V", "Lcoil3/fetch/i;", "a", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/graphics/drawable/Drawable;", "b", "Lcoil3/request/p;", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDrawableFetcher.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DrawableFetcher.kt\ncoil3/fetch/DrawableFetcher\n+ 2 bitmaps.kt\ncoil3/util/BitmapsKt\n+ 3 BitmapDrawable.kt\nandroidx/core/graphics/drawable/BitmapDrawableKt\n*L\n1#1,45:1\n51#2:46\n28#3:47\n*S KotlinDebug\n*F\n+ 1 DrawableFetcher.kt\ncoil3/fetch/DrawableFetcher\n*L\n29#1:46\n29#1:47\n*E\n"})
public final class h implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final Drawable f69031a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final p f69032b;

    /* JADX INFO: compiled from: DrawableFetcher.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcoil3/fetch/h$a;", "Lcoil3/fetch/j$a;", "Landroid/graphics/drawable/Drawable;", "<init>", "()V", "data", "Lcoil3/request/p;", "options", "Lcoil3/t;", "imageLoader", "Lcoil3/fetch/j;", "b", "(Landroid/graphics/drawable/Drawable;Lcoil3/request/p;Lcoil3/t;)Lcoil3/fetch/j;", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a implements j.a<Drawable> {
        @Override // coil3.fetch.j.a
        public j a(Drawable drawable, p pVar, t tVar) {
            return new h(drawable, pVar);
        }

        @qd.l
        public j b(@qd.l Drawable drawable, @qd.l p pVar, @qd.l t tVar) {
            return new h(drawable, pVar);
        }
    }

    public h(@qd.l Drawable drawable, @qd.l p pVar) {
        this.f69031a = drawable;
        this.f69032b = pVar;
    }

    @Override // coil3.fetch.j
    @qd.m
    public Object a(@qd.l Continuation<? super i> continuation) {
        Drawable bitmapDrawable;
        boolean zL = k0.l(this.f69031a);
        if (zL) {
            bitmapDrawable = new BitmapDrawable(this.f69032b.c().getResources(), coil3.util.k.f69640a.a(this.f69031a, coil3.request.k.F(this.f69032b), this.f69032b.l(), this.f69032b.k(), this.f69032b.j() == coil3.size.c.INEXACT));
        } else {
            bitmapDrawable = this.f69031a;
        }
        return new l(x.e(bitmapDrawable), zL, coil3.decode.h.MEMORY);
    }
}