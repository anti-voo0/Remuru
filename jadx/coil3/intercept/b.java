package coil3.intercept;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import coil3.intercept.a;
import coil3.n;
import coil3.request.f;
import coil3.request.p;
import coil3.size.i;
import coil3.util.k;
import coil3.util.k0;
import coil3.util.w;
import coil3.x;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.ClassReference;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.o2;
import org.apache.commons.io.j;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: EngineInterceptor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a:\u0010\n\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0080@¢\u0006\u0004\b\n\u0010\u000b\u001a7\u0010\u0012\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0000¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcoil3/intercept/a$b;", "result", "Lcoil3/request/f;", "request", "Lcoil3/request/p;", "options", "Lcoil3/j;", "eventListener", "Lcoil3/util/w;", "logger", "c", "(Lcoil3/intercept/a$b;Lcoil3/request/f;Lcoil3/request/p;Lcoil3/j;Lcoil3/util/w;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/graphics/drawable/Drawable;", "drawable", "", "Lq4/c;", "transformations", "Landroid/graphics/Bitmap;", "a", "(Landroid/graphics/drawable/Drawable;Lcoil3/request/p;Ljava/util/List;Lcoil3/util/w;)Landroid/graphics/Bitmap;", "Lcoil3/n;", "image", "", "b", "(Lcoil3/n;)V", "coil-core_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nEngineInterceptor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EngineInterceptor.kt\ncoil3/intercept/EngineInterceptorKt\n+ 2 logging.kt\ncoil3/util/LoggingKt\n+ 3 collections.kt\ncoil3/util/CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 bitmaps.kt\ncoil3/util/BitmapsKt\n+ 6 BitmapDrawable.kt\nandroidx/core/graphics/drawable/BitmapDrawableKt\n*L\n1#1,99:1\n63#2,4:100\n63#2,4:111\n63#2,4:115\n78#3,3:104\n82#3:108\n1#4:107\n51#5:109\n28#6:110\n*S KotlinDebug\n*F\n+ 1 EngineInterceptor.kt\ncoil3/intercept/EngineInterceptorKt\n*L\n43#1:100,4\n74#1:111,4\n80#1:115,4\n53#1:104,3\n53#1:108\n57#1:109\n57#1:110\n*E\n"})
public final class b {

    /* JADX INFO: compiled from: EngineInterceptor.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "coil3.intercept.EngineInterceptorKt", f = "EngineInterceptor.kt", i = {0, 0, 0, 0, 0, 0}, l = {54}, m = "transform", n = {"result", "request", "options", "eventListener", "$this$foldIndices$iv", "i$iv"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "I$0"})
    static final class a extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f69207a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f69208b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f69209c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f69210d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Object f69211e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f69212f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f69213g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        /* synthetic */ Object f69214h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        int f69215i;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @m
        public final Object invokeSuspend(@l Object obj) {
            this.f69214h = obj;
            this.f69215i |= Integer.MIN_VALUE;
            return b.c(null, null, null, null, null, this);
        }
    }

    private static final Bitmap a(Drawable drawable, p pVar, List<? extends q4.c> list, w wVar) {
        if (drawable instanceof BitmapDrawable) {
            Bitmap bitmap = ((BitmapDrawable) drawable).getBitmap();
            Bitmap.Config configD = coil3.util.b.d(bitmap);
            if (ArraysKt.B8(k0.h(), configD)) {
                return bitmap;
            }
            if (wVar != null) {
                w.a aVar = w.a.Info;
                if (wVar.b().compareTo(aVar) <= 0) {
                    wVar.c("EngineInterceptor", aVar, "Converting bitmap with config " + configD + " to apply transformations: " + list + j.f116242a, null);
                }
            }
        } else if (wVar != null) {
            w.a aVar2 = w.a.Info;
            if (wVar.b().compareTo(aVar2) <= 0) {
                wVar.c("EngineInterceptor", aVar2, "Converting drawable of type " + ((ClassReference) Reflection.d(drawable.getClass())).l() + " to apply transformations: " + list + j.f116242a, null);
            }
        }
        return k.f69640a.a(drawable, coil3.request.k.F(pVar), pVar.l(), pVar.k(), pVar.j() == coil3.size.c.INEXACT);
    }

    public static final void b(@l n nVar) {
        Bitmap bitmapB;
        coil3.a aVar = nVar instanceof coil3.a ? (coil3.a) nVar : null;
        if (aVar == null || (bitmapB = aVar.b()) == null) {
            return;
        }
        bitmapB.prepareToDraw();
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x00e7 -> B:12:0x0047). Please report as a decompilation issue!!! */
    @m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object c(@l a.b bVar, @l f fVar, @l p pVar, @l coil3.j jVar, @m w wVar, @l Continuation<? super a.b> continuation) {
        a aVar;
        p pVar2;
        int size;
        a.b bVar2;
        List<q4.c> list;
        int i10;
        coil3.j jVar2;
        a aVar2;
        Bitmap bitmap;
        f fVar2;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i11 = aVar.f69215i;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                aVar.f69215i = i11 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        }
        Object obj = aVar.f69214h;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i12 = aVar.f69215i;
        if (i12 == 0) {
            ResultKt.n(obj);
            List<q4.c> listS = coil3.request.k.S(fVar);
            if (listS.isEmpty()) {
                return bVar;
            }
            Drawable drawableB = x.b(bVar.i(), fVar.c().getResources());
            if (!(drawableB instanceof BitmapDrawable) && !coil3.request.k.w(fVar)) {
                if (wVar != null) {
                    w.a aVar3 = w.a.Info;
                    if (wVar.b().compareTo(aVar3) <= 0) {
                        wVar.c("EngineInterceptor", aVar3, a0.c.a("allowConversionToBitmap=false, skipping transformations for type ", ((ClassReference) Reflection.d(bVar.i().getClass())).l(), j.f116242a), null);
                    }
                }
                return bVar;
            }
            pVar2 = pVar;
            Bitmap bitmapA = a(drawableB, pVar2, listS, wVar);
            jVar.getClass();
            size = listS.size();
            bVar2 = bVar;
            list = listS;
            i10 = 0;
            jVar2 = jVar;
            aVar2 = aVar;
            bitmap = bitmapA;
            fVar2 = fVar;
            if (i10 < size) {
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i13 = aVar.f69213g;
            int i14 = aVar.f69212f;
            List<q4.c> list2 = (List) aVar.f69211e;
            coil3.j jVar3 = (coil3.j) aVar.f69210d;
            p pVar3 = (p) aVar.f69209c;
            f fVar3 = (f) aVar.f69208b;
            a.b bVar3 = (a.b) aVar.f69207a;
            ResultKt.n(obj);
            a aVar4 = aVar;
            int i15 = i13;
            fVar2 = fVar3;
            List<q4.c> list3 = list2;
            pVar2 = pVar3;
            a aVar5 = aVar4;
            o2.y(aVar5.getContext());
            int i16 = i15;
            bitmap = (Bitmap) obj;
            jVar2 = jVar3;
            aVar2 = aVar5;
            bVar2 = bVar3;
            list = list3;
            i10 = i14 + 1;
            size = i16;
            if (i10 < size) {
                q4.c cVar = list.get(i10);
                i iVarL = pVar2.l();
                aVar2.f69207a = bVar2;
                aVar2.f69208b = fVar2;
                aVar2.f69209c = pVar2;
                aVar2.f69210d = jVar2;
                aVar2.f69211e = list;
                aVar2.f69212f = i10;
                aVar2.f69213g = size;
                aVar2.f69215i = 1;
                Object objB = cVar.b(bitmap, iVarL, aVar2);
                if (objB == coroutineSingletons) {
                    return coroutineSingletons;
                }
                aVar4 = aVar2;
                jVar3 = jVar2;
                obj = objB;
                i15 = size;
                i14 = i10;
                list3 = list;
                bVar3 = bVar2;
                a aVar52 = aVar4;
                o2.y(aVar52.getContext());
                int i162 = i15;
                bitmap = (Bitmap) obj;
                jVar2 = jVar3;
                aVar2 = aVar52;
                bVar2 = bVar3;
                list = list3;
                i10 = i14 + 1;
                size = i162;
                if (i10 < size) {
                    jVar2.getClass();
                    return a.b.f(bVar2, x.e(new BitmapDrawable(fVar2.c().getResources(), bitmap)), false, null, null, 14, null);
                }
            }
        }
    }
}