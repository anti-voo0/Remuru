package org.jsoup.select;

/* JADX INFO: compiled from: NodeFilter.java */
/* JADX INFO: loaded from: classes7.dex */
public interface m {

    /* JADX INFO: compiled from: NodeFilter.java */
    public enum a {
        CONTINUE,
        SKIP_CHILDREN,
        SKIP_ENTIRELY,
        REMOVE,
        STOP
    }

    default a a(org.jsoup.nodes.v vVar, int i10) {
        return a.CONTINUE;
    }

    default void b(org.jsoup.nodes.v vVar) {
        n.a(this, vVar);
    }

    a c(org.jsoup.nodes.v vVar, int i10);
}