package androidx.camera.core.impl;

import android.view.Surface;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.concurrent.futures.d;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: DeferrableSurfaces.java */
/* JADX INFO: loaded from: classes.dex */
public final class g1 {

    /* JADX INFO: compiled from: DeferrableSurfaces.java */
    class a implements androidx.camera.core.impl.utils.futures.c<List<Surface>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f4522a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ d.a f4523b;

        a(boolean z10, d.a aVar) {
            this.f4522a = z10;
            this.f4523b = aVar;
        }

        @Override // androidx.camera.core.impl.utils.futures.c
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(@androidx.annotation.q0 List<Surface> list) {
            list.getClass();
            ArrayList arrayList = new ArrayList(list);
            if (this.f4522a) {
                arrayList.removeAll(Collections.singleton(null));
            }
            this.f4523b.c(arrayList);
        }

        @Override // androidx.camera.core.impl.utils.futures.c
        public void onFailure(@androidx.annotation.o0 Throwable th) {
            if (th instanceof TimeoutException) {
                this.f4523b.f(th);
            } else {
                this.f4523b.c(Collections.EMPTY_LIST);
            }
        }
    }

    private g1() {
    }

    public static /* synthetic */ Object a(final com.google.common.util.concurrent.t1 t1Var, Executor executor, boolean z10, Collection collection, d.a aVar) {
        aVar.a(new Runnable() { // from class: androidx.camera.core.impl.e1
            @Override // java.lang.Runnable
            public final void run() {
                t1Var.cancel(true);
            }
        }, executor);
        androidx.camera.core.impl.utils.futures.n.j(t1Var, new a(z10, aVar), executor);
        return "surfaceList[" + collection + "]";
    }

    public static void c(@androidx.annotation.o0 List<DeferrableSurface> list) {
        Iterator<DeferrableSurface> it = list.iterator();
        while (it.hasNext()) {
            it.next().e();
        }
    }

    public static void d(@androidx.annotation.o0 List<DeferrableSurface> list) throws DeferrableSurface.SurfaceClosedException {
        if (list.isEmpty()) {
            return;
        }
        int i10 = 0;
        do {
            try {
                list.get(i10).m();
                i10++;
            } catch (DeferrableSurface.SurfaceClosedException e10) {
                for (int i11 = i10 - 1; i11 >= 0; i11--) {
                    list.get(i11).e();
                }
                throw e10;
            }
        } while (i10 < list.size());
    }

    @androidx.annotation.o0
    public static com.google.common.util.concurrent.t1<List<Surface>> e(@androidx.annotation.o0 final Collection<DeferrableSurface> collection, final boolean z10, long j10, @androidx.annotation.o0 final Executor executor, @androidx.annotation.o0 ScheduledExecutorService scheduledExecutorService) {
        ArrayList arrayList = new ArrayList();
        Iterator<DeferrableSurface> it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(androidx.camera.core.impl.utils.futures.n.s(it.next().j()));
        }
        final com.google.common.util.concurrent.t1 t1VarQ = androidx.camera.core.impl.utils.futures.n.q(j10, scheduledExecutorService, androidx.camera.core.impl.utils.futures.n.w(arrayList));
        return androidx.concurrent.futures.d.a(new d.c() { // from class: androidx.camera.core.impl.f1
            @Override // androidx.concurrent.futures.d.c
            public final Object a(d.a aVar) {
                return g1.a(t1VarQ, executor, z10, collection, aVar);
            }
        });
    }

    public static boolean f(@androidx.annotation.o0 List<DeferrableSurface> list) {
        try {
            d(list);
            return true;
        } catch (DeferrableSurface.SurfaceClosedException unused) {
            return false;
        }
    }
}