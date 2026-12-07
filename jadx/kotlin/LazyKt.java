package kotlin;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"kotlin/LazyKt__LazyJVMKt", "kotlin/e"}, d2 = {}, k = 4, mv = {2, 2, 0}, xi = 49)
public final class LazyKt extends e {
    private LazyKt() {
    }

    @qd.l
    public static Lazy e(Object obj) {
        return new InitializedLazyImpl(obj);
    }
}