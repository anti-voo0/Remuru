package c9;

import kotlin.Metadata;
import kotlinx.coroutines.j1;
import kotlinx.coroutines.m0;

/* JADX INFO: compiled from: DispatcherProvider.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0004¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lc9/k;", "", "Lkotlinx/coroutines/m0;", "e", "()Lkotlinx/coroutines/m0;", "f", "h", "b", "common_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface k {

    /* JADX INFO: compiled from: DispatcherProvider.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class a {
        @qd.l
        @Deprecated
        public static m0 a(@qd.l k kVar) {
            return k.a(kVar);
        }

        @qd.l
        @Deprecated
        public static m0 b(@qd.l k kVar) {
            return k.g(kVar);
        }

        @qd.l
        @Deprecated
        public static m0 c(@qd.l k kVar) {
            return k.d(kVar);
        }

        @qd.l
        @Deprecated
        public static m0 d(@qd.l k kVar) {
            return k.c(kVar);
        }
    }

    static m0 a(k kVar) {
        kVar.getClass();
        return j1.a();
    }

    static m0 c(k kVar) {
        kVar.getClass();
        return j1.g();
    }

    static m0 d(k kVar) {
        kVar.getClass();
        return j1.e();
    }

    static m0 g(k kVar) {
        kVar.getClass();
        return j1.c();
    }

    @qd.l
    default m0 b() {
        return j1.g();
    }

    @qd.l
    default m0 e() {
        return j1.e();
    }

    @qd.l
    default m0 f() {
        return j1.a();
    }

    @qd.l
    default m0 h() {
        return j1.c();
    }
}