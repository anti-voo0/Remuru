package net.time4j.tz.model;

import java.io.Serializable;
import net.time4j.e0;
import net.time4j.g1;
import net.time4j.l0;
import net.time4j.m0;

/* JADX INFO: compiled from: GregorianTimezoneRule.java */
/* JADX INFO: loaded from: classes7.dex */
@net.time4j.format.c("iso8601")
public class g extends d implements Serializable {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final transient byte f114361e;

    protected g(e0 e0Var, int i10, i iVar, int i11) {
        super(i10, iVar, i11);
        this.f114361e = (byte) e0Var.h();
    }

    public static g n(e0 e0Var, int i10, int i11, i iVar, int i12) {
        return new f(e0Var, i10, i11, iVar, i12);
    }

    public static g o(e0 e0Var, int i10, m0 m0Var, i iVar, int i11) {
        return new f(e0Var, i10, m0Var.s(m0.C), iVar, i11);
    }

    public static g p(e0 e0Var, g1 g1Var, int i10, i iVar, int i11) {
        return new h(e0Var, g1Var, i10, iVar, i11);
    }

    public static g q(e0 e0Var, g1 g1Var, m0 m0Var, i iVar, int i10) {
        return new h(e0Var, g1Var, m0Var.s(m0.C), iVar, i10);
    }

    public static g r(e0 e0Var, int i10, g1 g1Var, int i11, i iVar, int i12) {
        return new c(e0Var, i10, g1Var, i11, iVar, i12, true);
    }

    public static g s(e0 e0Var, int i10, g1 g1Var, m0 m0Var, i iVar, int i11) {
        return r(e0Var, i10, g1Var, m0Var.s(m0.C), iVar, i11);
    }

    public static g t(e0 e0Var, int i10, g1 g1Var, int i11, i iVar, int i12) {
        return new c(e0Var, i10, g1Var, i11, iVar, i12, false);
    }

    public static g u(e0 e0Var, int i10, g1 g1Var, m0 m0Var, i iVar, int i11) {
        return t(e0Var, i10, g1Var, m0Var.s(m0.C), iVar, i11);
    }

    @Override // net.time4j.tz.model.d
    protected String a() {
        return "iso8601";
    }

    @Override // net.time4j.tz.model.d
    public final l0 b(int i10) {
        return (l0) j(i10).S(c(), net.time4j.h.DAYS);
    }

    @Override // net.time4j.tz.model.d
    protected int h(long j10) {
        return (int) (net.time4j.base.b.l(j10) >> 32);
    }

    @Override // net.time4j.tz.model.d
    protected int i(net.time4j.base.a aVar) {
        return aVar.l();
    }

    protected l0 j(int i10) {
        throw new AbstractMethodError("Implemented by subclasses.");
    }

    public e0 k() {
        return e0.n(this.f114361e);
    }

    byte l() {
        return this.f114361e;
    }

    protected boolean m(g gVar) {
        return f().equals(gVar.f()) && c() == gVar.c() && d() == gVar.d() && e() == gVar.e() && this.f114361e == gVar.f114361e;
    }
}