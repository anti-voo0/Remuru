package org.jsoup.select;

/* JADX INFO: compiled from: NodeVisitor.java */
/* JADX INFO: loaded from: classes7.dex */
@FunctionalInterface
public interface o {
    default void a(org.jsoup.nodes.v vVar, int i10) {
    }

    default void b(org.jsoup.nodes.v vVar) {
        n.c(this, vVar);
    }

    void c(org.jsoup.nodes.v vVar, int i10);
}