package h5;

/* JADX INFO: compiled from: Retries.java */
/* JADX INFO: loaded from: classes3.dex */
public final class b {
    private b() {
    }

    public static <TInput, TResult, TException extends Throwable> TResult a(int i10, TInput tinput, a<TInput, TResult, TException> aVar, c<TInput, TResult> cVar) throws Throwable {
        TResult tresult;
        if (i10 < 1) {
            return (TResult) aVar.apply(tinput);
        }
        do {
            tresult = (TResult) aVar.apply(tinput);
            tinput = cVar.a(tinput, tresult);
            if (tinput == null) {
                break;
            }
            i10--;
        } while (i10 >= 1);
        return tresult;
    }
}