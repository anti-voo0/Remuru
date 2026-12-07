package androidx.recyclerview.widget;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c;
import androidx.recyclerview.widget.k;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: AsyncListDiffer.java */
/* JADX INFO: loaded from: classes3.dex */
public class d<T> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Executor f61554h = new c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final v f61555a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final androidx.recyclerview.widget.c<T> f61556b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    Executor f61557c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List<b<T>> f61558d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @q0
    private List<T> f61559e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @o0
    private List<T> f61560f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    int f61561g;

    /* JADX INFO: compiled from: AsyncListDiffer.java */
    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f61562a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ List f61563b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f61564c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Runnable f61565d;

        /* JADX INFO: renamed from: androidx.recyclerview.widget.d$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: AsyncListDiffer.java */
        class C0571a extends k.b {
            C0571a() {
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.recyclerview.widget.k.b
            public boolean a(int i10, int i11) {
                Object obj = a.this.f61562a.get(i10);
                Object obj2 = a.this.f61563b.get(i11);
                if (obj != null && obj2 != null) {
                    return d.this.f61556b.b().areContentsTheSame(obj, obj2);
                }
                if (obj == null && obj2 == null) {
                    return true;
                }
                throw new AssertionError();
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.recyclerview.widget.k.b
            public boolean b(int i10, int i11) {
                Object obj = a.this.f61562a.get(i10);
                Object obj2 = a.this.f61563b.get(i11);
                return (obj == null || obj2 == null) ? obj == null && obj2 == null : d.this.f61556b.b().areItemsTheSame(obj, obj2);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.recyclerview.widget.k.b
            @q0
            public Object c(int i10, int i11) {
                Object obj = a.this.f61562a.get(i10);
                Object obj2 = a.this.f61563b.get(i11);
                if (obj == null || obj2 == null) {
                    throw new AssertionError();
                }
                return d.this.f61556b.b().getChangePayload(obj, obj2);
            }

            @Override // androidx.recyclerview.widget.k.b
            public int d() {
                return a.this.f61563b.size();
            }

            @Override // androidx.recyclerview.widget.k.b
            public int e() {
                return a.this.f61562a.size();
            }
        }

        /* JADX INFO: compiled from: AsyncListDiffer.java */
        class b implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ k.e f61568a;

            b(k.e eVar) {
                this.f61568a = eVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                a aVar = a.this;
                d dVar = d.this;
                if (dVar.f61561g == aVar.f61564c) {
                    dVar.c(aVar.f61563b, this.f61568a, aVar.f61565d);
                }
            }
        }

        a(List list, List list2, int i10, Runnable runnable) {
            this.f61562a = list;
            this.f61563b = list2;
            this.f61564c = i10;
            this.f61565d = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            d.this.f61557c.execute(new b(k.c(new C0571a(), true)));
        }
    }

    /* JADX INFO: compiled from: AsyncListDiffer.java */
    public interface b<T> {
        void a(@o0 List<T> list, @o0 List<T> list2);
    }

    /* JADX INFO: compiled from: AsyncListDiffer.java */
    private static class c implements Executor {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Handler f61570a = new Handler(Looper.getMainLooper());

        c() {
        }

        @Override // java.util.concurrent.Executor
        public void execute(@o0 Runnable runnable) {
            this.f61570a.post(runnable);
        }
    }

    public d(@o0 RecyclerView.h hVar, @o0 k.f<T> fVar) {
        this(new androidx.recyclerview.widget.b(hVar), new c.a(fVar).a());
    }

    private void d(@o0 List<T> list, @q0 Runnable runnable) {
        Iterator<b<T>> it = this.f61558d.iterator();
        while (it.hasNext()) {
            it.next().a(list, this.f61560f);
        }
        if (runnable != null) {
            runnable.run();
        }
    }

    public void a(@o0 b<T> bVar) {
        this.f61558d.add(bVar);
    }

    @o0
    public List<T> b() {
        return this.f61560f;
    }

    void c(@o0 List<T> list, @o0 k.e eVar, @q0 Runnable runnable) {
        List<T> list2 = this.f61560f;
        this.f61559e = list;
        this.f61560f = Collections.unmodifiableList(list);
        eVar.d(this.f61555a);
        d(list2, runnable);
    }

    public void e(@o0 b<T> bVar) {
        this.f61558d.remove(bVar);
    }

    public void f(@q0 List<T> list) {
        g(list, null);
    }

    public void g(@q0 List<T> list, @q0 Runnable runnable) {
        int i10 = this.f61561g + 1;
        this.f61561g = i10;
        List<T> list2 = this.f61559e;
        if (list == list2) {
            if (runnable != null) {
                runnable.run();
                return;
            }
            return;
        }
        List<T> list3 = this.f61560f;
        if (list == null) {
            int size = list2.size();
            this.f61559e = null;
            this.f61560f = Collections.EMPTY_LIST;
            this.f61555a.g(0, size);
            d(list3, runnable);
            return;
        }
        if (list2 != null) {
            this.f61556b.a().execute(new a(list2, list, i10, runnable));
            return;
        }
        this.f61559e = list;
        this.f61560f = Collections.unmodifiableList(list);
        this.f61555a.d(0, list.size());
        d(list3, runnable);
    }

    public d(@o0 v vVar, @o0 androidx.recyclerview.widget.c<T> cVar) {
        this.f61558d = new CopyOnWriteArrayList();
        this.f61560f = Collections.EMPTY_LIST;
        this.f61555a = vVar;
        this.f61556b = cVar;
        if (cVar.c() != null) {
            this.f61557c = cVar.c();
        } else {
            this.f61557c = f61554h;
        }
    }
}