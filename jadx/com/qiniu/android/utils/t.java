package com.qiniu.android.utils;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: SingleFlight.java */
/* JADX INFO: loaded from: classes5.dex */
public class t<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Map<String, d<T>> f94430a = new HashMap();

    /* JADX INFO: compiled from: SingleFlight.java */
    class a implements c<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ d f94431a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f94432b;

        a(d dVar, String str) {
            this.f94431a = dVar;
            this.f94432b = str;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.qiniu.android.utils.t.c
        public void h(T t10) {
            synchronized (this.f94431a) {
                try {
                    if (this.f94431a.f94434a) {
                        return;
                    }
                    this.f94431a.f94434a = true;
                    this.f94431a.f94436c = t10;
                    ArrayList arrayList = new ArrayList(this.f94431a.f94435b);
                    if (this.f94432b != null) {
                        synchronized (this) {
                            t.this.f94430a.remove(this.f94432b);
                        }
                    }
                    int size = arrayList.size();
                    int i10 = 0;
                    while (i10 < size) {
                        Object obj = arrayList.get(i10);
                        i10++;
                        e eVar = (e) obj;
                        if (eVar != null && eVar.f94438a != null) {
                            eVar.f94438a.h(this.f94431a.f94436c);
                        }
                    }
                } finally {
                }
            }
        }
    }

    /* JADX INFO: compiled from: SingleFlight.java */
    public interface b<T> {
        void a(c<T> cVar) throws Exception;
    }

    /* JADX INFO: compiled from: SingleFlight.java */
    public interface c<T> {
        void h(T t10);
    }

    /* JADX INFO: compiled from: SingleFlight.java */
    private static class d<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f94434a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private List<e<T>> f94435b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private T f94436c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Exception f94437d;

        private d() {
            this.f94434a = false;
            this.f94435b = new ArrayList();
        }
    }

    /* JADX INFO: compiled from: SingleFlight.java */
    private static class e<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private c<T> f94438a;

        private e() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void b(String str, b<T> bVar, c<T> cVar) throws Exception {
        d<T> dVar;
        int i10;
        boolean z10;
        boolean z11;
        if (bVar == null) {
            return;
        }
        synchronized (this) {
            if (str != null) {
                try {
                    dVar = this.f94430a.get(str);
                } catch (Throwable th) {
                    throw th;
                } finally {
                }
            } else {
                dVar = null;
            }
            i10 = 0;
            if (dVar == null) {
                dVar = new d<>();
                if (str != null) {
                    this.f94430a.put(str, dVar);
                }
                z10 = true;
            } else {
                z10 = false;
            }
            synchronized (dVar) {
                z11 = ((d) dVar).f94434a;
                if (!z11) {
                    e eVar = new e();
                    eVar.f94438a = cVar;
                    ((d) dVar).f94435b.add(eVar);
                }
            }
        }
        if (z11) {
            if (((d) dVar).f94437d != null) {
                throw ((d) dVar).f94437d;
            }
            if (cVar != 0) {
                cVar.h(((d) dVar).f94436c);
                return;
            }
            return;
        }
        if (z10) {
            try {
                bVar.a(new a(dVar, str));
            } catch (Exception e10) {
                synchronized (dVar) {
                    try {
                        if (!((d) dVar).f94434a) {
                            ((d) dVar).f94434a = true;
                            ((d) dVar).f94437d = e10;
                            ArrayList arrayList = new ArrayList(((d) dVar).f94435b);
                            if (str != null) {
                                synchronized (this) {
                                    this.f94430a.remove(str);
                                }
                            }
                            int size = arrayList.size();
                            while (i10 < size) {
                                Object obj = arrayList.get(i10);
                                i10++;
                                e eVar2 = (e) obj;
                                if (eVar2 != null && eVar2.f94438a != null) {
                                    throw ((d) dVar).f94437d;
                                }
                            }
                        }
                    } finally {
                    }
                }
            }
        }
    }
}