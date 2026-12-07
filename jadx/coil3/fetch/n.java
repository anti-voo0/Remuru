package coil3.fetch;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import coil3.decode.w;
import coil3.decode.x;
import coil3.fetch.j;
import coil3.l0;
import coil3.m0;
import coil3.request.p;
import coil3.t;
import coil3.util.k0;
import coil3.util.z;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ResourceUriFetcher.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001:\u0001\fB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bH\u0096@¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u000eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcoil3/fetch/n;", "Lcoil3/fetch/j;", "Lcoil3/l0;", "data", "Lcoil3/request/p;", "options", "<init>", "(Lcoil3/l0;Lcoil3/request/p;)V", "", "b", "(Lcoil3/l0;)Ljava/lang/Void;", "Lcoil3/fetch/i;", "a", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcoil3/l0;", "Lcoil3/request/p;", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nResourceUriFetcher.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ResourceUriFetcher.kt\ncoil3/fetch/ResourceUriFetcher\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 bitmaps.kt\ncoil3/util/BitmapsKt\n+ 4 BitmapDrawable.kt\nandroidx/core/graphics/drawable/BitmapDrawableKt\n*L\n1#1,101:1\n1#2:102\n51#3:103\n28#4:104\n*S KotlinDebug\n*F\n+ 1 ResourceUriFetcher.kt\ncoil3/fetch/ResourceUriFetcher\n*L\n63#1:103\n63#1:104\n*E\n"})
public final class n implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final l0 f69040a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final p f69041b;

    /* JADX INFO: compiled from: ResourceUriFetcher.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0007\u0010\bJ)\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcoil3/fetch/n$a;", "Lcoil3/fetch/j$a;", "Lcoil3/l0;", "<init>", "()V", "data", "", "c", "(Lcoil3/l0;)Z", "Lcoil3/request/p;", "options", "Lcoil3/t;", "imageLoader", "Lcoil3/fetch/j;", "b", "(Lcoil3/l0;Lcoil3/request/p;Lcoil3/t;)Lcoil3/fetch/j;", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a implements j.a<l0> {
        private final boolean c(l0 l0Var) {
            return Intrinsics.g(l0Var.e(), "android.resource");
        }

        @Override // coil3.fetch.j.a
        @qd.m
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public j a(@qd.l l0 l0Var, @qd.l p pVar, @qd.l t tVar) {
            if (c(l0Var)) {
                return new n(l0Var, pVar);
            }
            return null;
        }
    }

    public n(@qd.l l0 l0Var, @qd.l p pVar) {
        this.f69040a = l0Var;
        this.f69041b = pVar;
    }

    private final Void b(l0 l0Var) {
        throw new IllegalStateException("Invalid android.resource URI: " + l0Var);
    }

    @Override // coil3.fetch.j
    @qd.m
    public Object a(@qd.l Continuation<? super i> continuation) {
        Integer numP1;
        String strA = this.f69040a.a();
        if (strA != null) {
            if (StringsKt.O3(strA)) {
                strA = null;
            }
            if (strA != null) {
                String str = (String) CollectionsKt.A3(m0.f(this.f69040a));
                if (str == null || (numP1 = StringsKt.p1(str)) == null) {
                    b(this.f69040a);
                    throw null;
                }
                int iIntValue = numP1.intValue();
                Context contextC = this.f69041b.c();
                Resources resources = strA.equals(contextC.getPackageName()) ? contextC.getResources() : contextC.getPackageManager().getResourcesForApplication(strA);
                TypedValue typedValue = new TypedValue();
                resources.getValue(iIntValue, typedValue, true);
                CharSequence charSequence = typedValue.string;
                String strB = z.f69671a.b(charSequence.subSequence(StringsKt.X3(charSequence, '/', 0, false, 6, null), charSequence.length()).toString());
                if (!Intrinsics.g(strB, "text/xml")) {
                    TypedValue typedValue2 = new TypedValue();
                    return new o(new x(okio.m0.e(okio.m0.u(resources.openRawResource(iIntValue, typedValue2))), this.f69041b.g(), new w(strA, iIntValue, typedValue2.density)), strB, coil3.decode.h.DISK);
                }
                Drawable drawableC = strA.equals(contextC.getPackageName()) ? coil3.util.f.c(contextC, iIntValue) : coil3.util.f.f(contextC, resources, iIntValue);
                boolean zL = k0.l(drawableC);
                if (zL) {
                    drawableC = new BitmapDrawable(contextC.getResources(), coil3.util.k.f69640a.a(drawableC, coil3.request.k.F(this.f69041b), this.f69041b.l(), this.f69041b.k(), this.f69041b.j() == coil3.size.c.INEXACT));
                }
                return new l(coil3.x.e(drawableC), zL, coil3.decode.h.DISK);
            }
        }
        b(this.f69040a);
        throw null;
    }
}