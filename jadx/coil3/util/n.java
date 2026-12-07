package coil3.util;

import java.io.FileNotFoundException;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.UnsignedKt;
import kotlin.random.Random;
import kotlin.random.URandomKt;
import kotlin.text.StringsKt;
import okio.s0;

/* JADX INFO: compiled from: fileSystems.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0004\u001a%\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0013\u0010\b\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u001b\u0010\u000b\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\n\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u000b\u0010\f\"\u0018\u0010\u0010\u001a\u00020\r*\u00020\u00018@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Lokio/v;", "Lokio/s0;", "file", "", "mustCreate", "", "a", "(Lokio/v;Lokio/s0;Z)V", "c", "(Lokio/v;)Lokio/s0;", "directory", "d", "(Lokio/v;Lokio/s0;)V", "", "e", "(Lokio/s0;)Ljava/lang/String;", "extension", "coil-core_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class n {
    public static final void a(@qd.l okio.v vVar, @qd.l s0 s0Var, boolean z10) {
        if (z10) {
            j0.h(vVar.K(s0Var, true));
        } else {
            if (vVar.w(s0Var)) {
                return;
            }
            j0.h(vVar.K(s0Var, false));
        }
    }

    public static /* synthetic */ void b(okio.v vVar, s0 s0Var, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        a(vVar, s0Var, z10);
    }

    @qd.l
    public static final s0 c(@qd.l okio.v vVar) {
        s0 s0VarS;
        do {
            s0VarS = okio.v.f115971c.s("tmp_" + ((Object) UnsignedKt.t(URandomKt.k(Random.f108403a), 10)));
            vVar.getClass();
        } while (okio.internal.d.e(vVar, s0VarS));
        a(vVar, s0VarS, true);
        return s0VarS;
    }

    public static final void d(@qd.l okio.v vVar, @qd.l s0 s0Var) throws IOException {
        try {
            IOException iOException = null;
            for (s0 s0Var2 : vVar.y(s0Var)) {
                try {
                    if (vVar.D(s0Var2).j()) {
                        d(vVar, s0Var2);
                    }
                    vVar.q(s0Var2);
                } catch (IOException e10) {
                    if (iOException == null) {
                        iOException = e10;
                    }
                }
            }
            if (iOException != null) {
                throw iOException;
            }
        } catch (FileNotFoundException unused) {
        }
    }

    @qd.l
    public static final String e(@qd.l s0 s0Var) {
        return StringsKt.N5(s0Var.name(), org.apache.commons.io.j.f116242a, "");
    }
}