package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.b2;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: Reader.java */
/* JADX INFO: loaded from: classes2.dex */
interface l3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f44910a = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f44911b = 0;

    void A(List<String> list) throws IOException;

    int B() throws IOException;

    void C(List<Long> list) throws IOException;

    void D(List<Integer> list) throws IOException;

    int E() throws IOException;

    long F() throws IOException;

    String G() throws IOException;

    int H() throws IOException;

    String I() throws IOException;

    @Deprecated
    <T> T J(n3<T> n3Var, s0 s0Var) throws IOException;

    <T> T K(Class<T> cls, s0 s0Var) throws IOException;

    @Deprecated
    <T> void L(List<T> list, Class<T> cls, s0 s0Var) throws IOException;

    <T> T M(n3<T> n3Var, s0 s0Var) throws IOException;

    <T> void N(List<T> list, n3<T> n3Var, s0 s0Var) throws IOException;

    @Deprecated
    <T> T O(Class<T> cls, s0 s0Var) throws IOException;

    <T> void P(List<T> list, Class<T> cls, s0 s0Var) throws IOException;

    <K, V> void Q(Map<K, V> map, b2.b<K, V> bVar, s0 s0Var) throws IOException;

    @Deprecated
    <T> void R(List<T> list, n3<T> n3Var, s0 s0Var) throws IOException;

    void a(List<Long> list) throws IOException;

    long b() throws IOException;

    int c() throws IOException;

    int d() throws IOException;

    int e() throws IOException;

    void f(List<Boolean> list) throws IOException;

    w g() throws IOException;

    int getTag();

    void h(List<Integer> list) throws IOException;

    long i() throws IOException;

    void j(List<Long> list) throws IOException;

    void k(List<Integer> list) throws IOException;

    void l(List<Integer> list) throws IOException;

    int m() throws IOException;

    void n(List<String> list) throws IOException;

    void o(List<Float> list) throws IOException;

    boolean p();

    boolean q() throws IOException;

    void r(List<w> list) throws IOException;

    double readDouble() throws IOException;

    float readFloat() throws IOException;

    void s(List<Double> list) throws IOException;

    long t() throws IOException;

    long u() throws IOException;

    void v(List<Integer> list) throws IOException;

    boolean w() throws IOException;

    void x(List<Long> list) throws IOException;

    void y(List<Long> list) throws IOException;

    void z(List<Integer> list) throws IOException;
}