package net.time4j.format.expert;

import java.io.IOException;
import java.util.Set;

/* JADX INFO: compiled from: FormatProcessor.java */
/* JADX INFO: loaded from: classes7.dex */
interface i<V> {
    net.time4j.engine.q<V> a();

    i<V> b(net.time4j.engine.q<V> qVar);

    i<V> c(c<?> cVar, net.time4j.engine.d dVar, int i10);

    void d(CharSequence charSequence, w wVar, net.time4j.engine.d dVar, x<?> xVar, boolean z10);

    boolean e();

    int f(net.time4j.engine.p pVar, Appendable appendable, net.time4j.engine.d dVar, Set<h> set, boolean z10) throws IOException;
}