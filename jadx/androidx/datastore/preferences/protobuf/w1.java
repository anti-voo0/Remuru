package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.p1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: ListFieldSchema.java */
/* JADX INFO: loaded from: classes2.dex */
abstract class w1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final w1 f45198a = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final w1 f45199b = new c();

    /* JADX INFO: compiled from: ListFieldSchema.java */
    private static final class b extends w1 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final Class<?> f45200c = Collections.unmodifiableList(Collections.EMPTY_LIST).getClass();

        private b() {
        }

        static <E> List<E> f(Object obj, long j10) {
            return (List) q4.O(obj, j10);
        }

        private static <L> List<L> g(Object obj, long j10, int i10) {
            List<L> list = (List) q4.O(obj, j10);
            if (list.isEmpty()) {
                List<L> u1Var = list instanceof v1 ? new u1(i10) : ((list instanceof e3) && (list instanceof p1.k)) ? ((p1.k) list).a2(i10) : new ArrayList<>(i10);
                q4.q0(obj, j10, u1Var);
                return u1Var;
            }
            if (f45200c.isAssignableFrom(list.getClass())) {
                ArrayList arrayList = new ArrayList(list.size() + i10);
                arrayList.addAll(list);
                q4.q0(obj, j10, arrayList);
                return arrayList;
            }
            if (list instanceof p4) {
                u1 u1Var2 = new u1(list.size() + i10);
                u1Var2.addAll((p4) list);
                q4.q0(obj, j10, u1Var2);
                return u1Var2;
            }
            if ((list instanceof e3) && (list instanceof p1.k)) {
                p1.k kVar = (p1.k) list;
                if (!kVar.b0()) {
                    p1.k kVarA2 = kVar.a2(list.size() + i10);
                    q4.q0(obj, j10, kVarA2);
                    return kVarA2;
                }
            }
            return list;
        }

        @Override // androidx.datastore.preferences.protobuf.w1
        void c(Object obj, long j10) {
            Object objUnmodifiableList;
            List list = (List) q4.O(obj, j10);
            if (list instanceof v1) {
                objUnmodifiableList = ((v1) list).N();
            } else {
                if (f45200c.isAssignableFrom(list.getClass())) {
                    return;
                }
                if ((list instanceof e3) && (list instanceof p1.k)) {
                    p1.k kVar = (p1.k) list;
                    if (kVar.b0()) {
                        kVar.R();
                        return;
                    }
                    return;
                }
                objUnmodifiableList = Collections.unmodifiableList(list);
            }
            q4.q0(obj, j10, objUnmodifiableList);
        }

        @Override // androidx.datastore.preferences.protobuf.w1
        <E> void d(Object obj, Object obj2, long j10) {
            List list = (List) q4.O(obj2, j10);
            List listG = g(obj, j10, list.size());
            int size = listG.size();
            int size2 = list.size();
            if (size > 0 && size2 > 0) {
                listG.addAll(list);
            }
            if (size > 0) {
                list = listG;
            }
            q4.q0(obj, j10, list);
        }

        @Override // androidx.datastore.preferences.protobuf.w1
        <L> List<L> e(Object obj, long j10) {
            return g(obj, j10, 10);
        }

        b(a aVar) {
        }
    }

    /* JADX INFO: compiled from: ListFieldSchema.java */
    private static final class c extends w1 {
        private c() {
        }

        static <E> p1.k<E> f(Object obj, long j10) {
            return (p1.k) q4.O(obj, j10);
        }

        @Override // androidx.datastore.preferences.protobuf.w1
        void c(Object obj, long j10) {
            ((p1.k) q4.O(obj, j10)).R();
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v2 */
        /* JADX WARN: Type inference failed for: r0v3, types: [java.util.List] */
        /* JADX WARN: Type inference failed for: r0v5 */
        /* JADX WARN: Type inference failed for: r0v6 */
        /* JADX WARN: Type inference failed for: r0v7 */
        /* JADX WARN: Type inference failed for: r0v8 */
        /* JADX WARN: Type inference failed for: r0v9 */
        /* JADX WARN: Type inference failed for: r6v2, types: [androidx.datastore.preferences.protobuf.p1$k, java.util.Collection, java.util.List] */
        /* JADX WARN: Type inference failed for: r6v3, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r6v4 */
        @Override // androidx.datastore.preferences.protobuf.w1
        <E> void d(Object obj, Object obj2, long j10) {
            p1.k kVar = (p1.k) q4.O(obj, j10);
            ?? r62 = (p1.k) q4.O(obj2, j10);
            int size = kVar.size();
            int size2 = r62.size();
            ?? r02 = kVar;
            r02 = kVar;
            if (size > 0 && size2 > 0) {
                boolean zB0 = kVar.b0();
                ?? A2 = kVar;
                if (!zB0) {
                    A2 = kVar.a2(size2 + size);
                }
                A2.addAll(r62);
                r02 = A2;
            }
            if (size > 0) {
                r62 = r02;
            }
            q4.q0(obj, j10, r62);
        }

        @Override // androidx.datastore.preferences.protobuf.w1
        <L> List<L> e(Object obj, long j10) {
            p1.k kVar = (p1.k) q4.O(obj, j10);
            if (kVar.b0()) {
                return kVar;
            }
            int size = kVar.size();
            p1.k kVarA2 = kVar.a2(size == 0 ? 10 : size * 2);
            q4.q0(obj, j10, kVarA2);
            return kVarA2;
        }

        c(a aVar) {
        }
    }

    private w1() {
    }

    static w1 a() {
        return f45198a;
    }

    static w1 b() {
        return f45199b;
    }

    abstract void c(Object obj, long j10);

    abstract <L> void d(Object obj, Object obj2, long j10);

    abstract <L> List<L> e(Object obj, long j10);

    w1(a aVar) {
    }
}