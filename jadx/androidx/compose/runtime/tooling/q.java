package androidx.compose.runtime.tooling;

import kotlin.Metadata;

/* JADX INFO: compiled from: CompositionData.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u001c\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001R\u0014\u0010\u0005\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004R\u0016\u0010\t\u001a\u0004\u0018\u00010\u00068&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\u000b\u001a\u0004\u0018\u00010\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u0004R\u001c\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\u0011\u001a\u0004\u0018\u00010\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0004R\u0014\u0010\u0015\u001a\u00020\u00128VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0017\u001a\u00020\u00128VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0014ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0018À\u0006\u0003"}, d2 = {"Landroidx/compose/runtime/tooling/q;", "Landroidx/compose/runtime/tooling/j;", "", "getKey", "()Ljava/lang/Object;", "key", "", "c", "()Ljava/lang/String;", "sourceInfo", "z", "node", "", "getData", "()Ljava/lang/Iterable;", "data", "b", "identity", "", "e", "()I", "groupSize", "q", "slotsSize", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface q extends j {

    /* JADX INFO: compiled from: CompositionData.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        @qd.m
        @Deprecated
        public static q a(@qd.l q qVar, @qd.l Object obj) {
            qVar.getClass();
            return null;
        }

        @Deprecated
        public static int b(@qd.l q qVar) {
            qVar.getClass();
            return 0;
        }

        @qd.m
        @Deprecated
        public static Object c(@qd.l q qVar) {
            qVar.getClass();
            return null;
        }

        @Deprecated
        public static int d(@qd.l q qVar) {
            qVar.getClass();
            return 0;
        }
    }

    static /* synthetic */ q i(q qVar, Object obj) {
        qVar.getClass();
        return null;
    }

    static /* synthetic */ int j(q qVar) {
        qVar.getClass();
        return 0;
    }

    static /* synthetic */ Object m(q qVar) {
        qVar.getClass();
        return null;
    }

    static /* synthetic */ int o(q qVar) {
        qVar.getClass();
        return 0;
    }

    @qd.m
    default Object b() {
        return null;
    }

    @qd.m
    String c();

    default int e() {
        return 0;
    }

    @qd.l
    Iterable<Object> getData();

    @qd.l
    Object getKey();

    default int q() {
        return 0;
    }

    @qd.m
    Object z();
}