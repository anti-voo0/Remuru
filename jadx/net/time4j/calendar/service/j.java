package net.time4j.calendar.service;

import net.time4j.engine.r;
import net.time4j.engine.v;

/* JADX INFO: compiled from: StdIntegerDateElement.java */
/* JADX INFO: loaded from: classes7.dex */
public class j<T extends r<T>> extends h<Integer, T> {
    private static final long serialVersionUID = -4975173343610190782L;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final transient int f113392d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final transient int f113393e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final transient v<T> f113394f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final transient v<T> f113395g;

    public j(String str, Class<T> cls, int i10, int i11, char c10) {
        super(str, cls, c10, str.startsWith("DAY_OF_"));
        this.f113392d = i10;
        this.f113393e = i11;
        this.f113394f = null;
        this.f113395g = null;
    }

    @Override // net.time4j.engine.q
    /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
    public Integer y0() {
        return Integer.valueOf(this.f113393e);
    }

    @Override // net.time4j.engine.q
    /* JADX INFO: renamed from: P, reason: merged with bridge method [inline-methods] */
    public Integer Y0() {
        return Integer.valueOf(this.f113392d);
    }

    @Override // net.time4j.engine.q
    public Class<Integer> getType() {
        return Integer.class;
    }

    @Override // net.time4j.calendar.service.h, net.time4j.calendar.o0
    public v<T> i() {
        v<T> vVar = this.f113394f;
        return vVar != null ? vVar : super.i();
    }

    @Override // net.time4j.calendar.service.h, net.time4j.calendar.o0
    public v<T> m() {
        v<T> vVar = this.f113395g;
        return vVar != null ? vVar : super.m();
    }

    public j(String str, Class<T> cls, int i10, int i11, char c10, v<T> vVar, v<T> vVar2) {
        super(str, cls, c10, false);
        this.f113392d = i10;
        this.f113393e = i11;
        this.f113394f = vVar;
        this.f113395g = vVar2;
    }
}