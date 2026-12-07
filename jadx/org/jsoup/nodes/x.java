package org.jsoup.nodes;

import java.util.Iterator;
import java.util.List;
import java.util.Spliterator;
import java.util.Spliterators;
import java.util.stream.Stream;
import java.util.stream.StreamSupport;
import org.jsoup.nodes.f;
import org.w3c.dom.Node;

/* JADX INFO: compiled from: NodeUtils.java */
/* JADX INFO: loaded from: classes7.dex */
final class x {
    x() {
    }

    static f.a a(v vVar) {
        f fVarC0 = vVar.C0();
        return fVarC0 != null ? fVarC0.E4() : new f("").E4();
    }

    static org.jsoup.parser.r b(v vVar) {
        f fVarC0 = vVar.C0();
        return fVarC0 != null ? fVarC0.J4() : new org.jsoup.parser.r(new org.jsoup.parser.m());
    }

    static <T extends v> List<T> c(String str, o oVar, Class<T> cls) {
        org.jsoup.helper.k.n(str);
        org.jsoup.helper.k.q(oVar);
        org.jsoup.helper.k.q(cls);
        org.jsoup.helper.l lVar = new org.jsoup.helper.l();
        lVar.l(false);
        return lVar.q(lVar.p(str, (Node) lVar.j(oVar).getUserData("jsoupContextNode")), cls);
    }

    static <T extends v> Spliterator<T> d(Iterator<T> it) {
        return Spliterators.spliteratorUnknownSize(it, 273);
    }

    static <T extends v> Stream<T> e(v vVar, Class<T> cls) {
        return StreamSupport.stream(Spliterators.spliteratorUnknownSize(new w(vVar, cls), 273), false);
    }
}