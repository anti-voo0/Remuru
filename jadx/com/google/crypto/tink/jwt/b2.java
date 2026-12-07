package com.google.crypto.tink.jwt;

import java.time.Instant;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: VerifiedJwt.java */
/* JADX INFO: loaded from: classes5.dex */
@y5.j
public final class b2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a2 f86075a;

    b2(a2 rawJwt) {
        this.f86075a = rawJwt;
    }

    public boolean A() {
        return this.f86075a.E();
    }

    public boolean B(String name) {
        return this.f86075a.F(name);
    }

    public Set<String> a() {
        return this.f86075a.a();
    }

    public List<String> b() throws JwtInvalidException {
        return this.f86075a.c();
    }

    public Boolean c(String name) throws JwtInvalidException {
        return this.f86075a.d(name);
    }

    public Instant d() throws JwtInvalidException {
        return this.f86075a.e();
    }

    public Instant e() throws JwtInvalidException {
        return this.f86075a.g();
    }

    public String f() throws JwtInvalidException {
        return this.f86075a.h();
    }

    public String g(String name) throws JwtInvalidException {
        return this.f86075a.i(name);
    }

    public String h(String name) throws JwtInvalidException {
        return this.f86075a.j(name);
    }

    public String i() throws JwtInvalidException {
        return this.f86075a.l();
    }

    public Instant j() throws JwtInvalidException {
        return this.f86075a.m();
    }

    public Double k(String name) throws JwtInvalidException {
        return this.f86075a.n(name);
    }

    public String l(String name) throws JwtInvalidException {
        return this.f86075a.o(name);
    }

    public String m() throws JwtInvalidException {
        return this.f86075a.q();
    }

    public String n() throws JwtInvalidException {
        return this.f86075a.r();
    }

    public boolean o() {
        return this.f86075a.s();
    }

    public boolean p(String name) {
        return this.f86075a.t(name);
    }

    public boolean q() {
        return this.f86075a.u();
    }

    public boolean r() {
        return this.f86075a.v();
    }

    public boolean s() {
        return this.f86075a.w();
    }

    public boolean t(String name) {
        return this.f86075a.x(name);
    }

    public String toString() {
        return "verified{" + this.f86075a + "}";
    }

    public boolean u(String name) {
        return this.f86075a.y(name);
    }

    public boolean v() {
        return this.f86075a.z();
    }

    public boolean w() {
        return this.f86075a.A();
    }

    public boolean x(String name) {
        return this.f86075a.B(name);
    }

    public boolean y(String name) {
        return this.f86075a.C(name);
    }

    public boolean z() {
        return this.f86075a.D();
    }
}