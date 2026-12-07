package net.time4j.tz.model;

import java.io.IOException;
import java.io.Serializable;
import java.util.Collections;
import java.util.List;
import net.time4j.tz.m;
import net.time4j.tz.p;
import net.time4j.tz.q;

/* JADX INFO: compiled from: EmptyTransitionModel.java */
/* JADX INFO: loaded from: classes7.dex */
final class e implements m, Serializable {
    private static final long serialVersionUID = 1374714021808040253L;
    private final p offset;

    e(p pVar) {
        this.offset = pVar;
    }

    @Override // net.time4j.tz.m
    public List<q> a() {
        return Collections.EMPTY_LIST;
    }

    @Override // net.time4j.tz.m
    public q b(net.time4j.base.f fVar) {
        return null;
    }

    @Override // net.time4j.tz.m
    public boolean c() {
        return false;
    }

    @Override // net.time4j.tz.m
    public void d(Appendable appendable) throws IOException {
        Appendable appendableAppend = appendable.append("*** Fixed offset:");
        String str = l.f114370a;
        appendableAppend.append(str).append(">>> ");
        appendable.append(this.offset.b()).append(str);
    }

    @Override // net.time4j.tz.m
    public q e(net.time4j.base.a aVar, net.time4j.base.g gVar) {
        return null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof e) {
            return this.offset.equals(((e) obj).offset);
        }
        return false;
    }

    @Override // net.time4j.tz.m
    public List<q> f(net.time4j.base.f fVar, net.time4j.base.f fVar2) {
        return Collections.EMPTY_LIST;
    }

    @Override // net.time4j.tz.m
    public p g() {
        return this.offset;
    }

    @Override // net.time4j.tz.m
    public List<p> h(net.time4j.base.a aVar, net.time4j.base.g gVar) {
        return Collections.singletonList(this.offset);
    }

    public int hashCode() {
        return this.offset.hashCode();
    }

    @Override // net.time4j.tz.m
    public q i(net.time4j.base.f fVar) {
        return null;
    }

    @Override // net.time4j.tz.m
    public boolean isEmpty() {
        return true;
    }

    public String toString() {
        return "EmptyTransitionModel=" + this.offset.b();
    }
}