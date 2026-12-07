package u6;

import com.google.firebase.g;
import com.google.firebase.installations.j;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import qd.l;
import x6.b;

/* JADX INFO: compiled from: Installations.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\"\u0015\u0010\b\u001a\u00020\u0003*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lx6/b;", "Lcom/google/firebase/g;", "app", "Lcom/google/firebase/installations/j;", "b", "(Lx6/b;Lcom/google/firebase/g;)Lcom/google/firebase/installations/j;", "a", "(Lx6/b;)Lcom/google/firebase/installations/j;", "installations", "com.google.firebase-firebase-installations"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class a {
    @l
    public static final j a(@l b bVar) {
        Intrinsics.p(bVar, "<this>");
        j jVarU = j.u();
        Intrinsics.o(jVarU, "getInstance()");
        return jVarU;
    }

    @l
    public static final j b(@l b bVar, @l g app) {
        Intrinsics.p(bVar, "<this>");
        Intrinsics.p(app, "app");
        j jVarV = j.v(app);
        Intrinsics.o(jVarV, "getInstance(app)");
        return jVarV;
    }
}