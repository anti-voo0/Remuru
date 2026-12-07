package com.airbnb.lottie.animation.content;

import android.annotation.TargetApi;
import android.graphics.Path;
import com.airbnb.lottie.model.content.i;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: compiled from: MergePathsContent.java */
/* JADX INFO: loaded from: classes3.dex */
@TargetApi(19)
public class l implements n, j {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f69833d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.airbnb.lottie.model.content.i f69835f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Path f69830a = new Path();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Path f69831b = new Path();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Path f69832c = new Path();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List<n> f69834e = new ArrayList();

    /* JADX INFO: compiled from: MergePathsContent.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f69836a;

        static {
            int[] iArr = new int[i.a.values().length];
            f69836a = iArr;
            try {
                iArr[i.a.MERGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f69836a[i.a.ADD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f69836a[i.a.SUBTRACT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f69836a[i.a.INTERSECT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f69836a[i.a.EXCLUDE_INTERSECTIONS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public l(com.airbnb.lottie.model.content.i iVar) {
        this.f69833d = iVar.c();
        this.f69835f = iVar;
    }

    private void d() {
        for (int i10 = 0; i10 < this.f69834e.size(); i10++) {
            this.f69832c.addPath(this.f69834e.get(i10).getPath());
        }
    }

    @TargetApi(19)
    private void g(Path.Op op) {
        this.f69831b.reset();
        this.f69830a.reset();
        for (int size = this.f69834e.size() - 1; size >= 1; size--) {
            n nVar = this.f69834e.get(size);
            if (nVar instanceof d) {
                d dVar = (d) nVar;
                List listK = dVar.k();
                for (int size2 = listK.size() - 1; size2 >= 0; size2--) {
                    Path path = ((n) listK.get(size2)).getPath();
                    path.transform(dVar.l());
                    this.f69831b.addPath(path);
                }
            } else {
                this.f69831b.addPath(nVar.getPath());
            }
        }
        n nVar2 = this.f69834e.get(0);
        if (nVar2 instanceof d) {
            d dVar2 = (d) nVar2;
            List listK2 = dVar2.k();
            for (int i10 = 0; i10 < listK2.size(); i10++) {
                Path path2 = ((n) listK2.get(i10)).getPath();
                path2.transform(dVar2.l());
                this.f69830a.addPath(path2);
            }
        } else {
            this.f69830a.set(nVar2.getPath());
        }
        this.f69832c.op(this.f69830a, this.f69831b, op);
    }

    @Override // com.airbnb.lottie.animation.content.j
    public void b(ListIterator<c> listIterator) {
        while (listIterator.hasPrevious() && listIterator.previous() != this) {
        }
        while (listIterator.hasPrevious()) {
            c cVarPrevious = listIterator.previous();
            if (cVarPrevious instanceof n) {
                this.f69834e.add((n) cVarPrevious);
                listIterator.remove();
            }
        }
    }

    @Override // com.airbnb.lottie.animation.content.c
    public void e(List<c> list, List<c> list2) {
        for (int i10 = 0; i10 < this.f69834e.size(); i10++) {
            this.f69834e.get(i10).e(list, list2);
        }
    }

    @Override // com.airbnb.lottie.animation.content.c
    public String getName() {
        return this.f69833d;
    }

    @Override // com.airbnb.lottie.animation.content.n
    public Path getPath() {
        this.f69832c.reset();
        if (this.f69835f.d()) {
            return this.f69832c;
        }
        int i10 = a.f69836a[this.f69835f.b().ordinal()];
        if (i10 == 1) {
            d();
        } else if (i10 == 2) {
            g(Path.Op.UNION);
        } else if (i10 == 3) {
            g(Path.Op.REVERSE_DIFFERENCE);
        } else if (i10 == 4) {
            g(Path.Op.INTERSECT);
        } else if (i10 == 5) {
            g(Path.Op.XOR);
        }
        return this.f69832c;
    }
}