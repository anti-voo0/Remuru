package androidx.transition;

import android.annotation.SuppressLint;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: TransitionValues.java */
/* JADX INFO: loaded from: classes3.dex */
public class g0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @SuppressLint({"UnknownNullness"})
    public View f63595b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map<String, Object> f63594a = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final ArrayList<Transition> f63596c = new ArrayList<>();

    @Deprecated
    public g0() {
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof g0)) {
            return false;
        }
        g0 g0Var = (g0) obj;
        return this.f63595b == g0Var.f63595b && this.f63594a.equals(g0Var.f63594a);
    }

    public int hashCode() {
        return this.f63594a.hashCode() + (this.f63595b.hashCode() * 31);
    }

    public String toString() {
        StringBuilder sbA = androidx.camera.core.processing.util.e.a("TransitionValues@" + Integer.toHexString(hashCode()) + ":\n", "    view = ");
        sbA.append(this.f63595b);
        sbA.append("\n");
        String strA = androidx.camera.core.k.a(sbA.toString(), "    values:");
        for (String str : this.f63594a.keySet()) {
            strA = strA + "    " + str + ": " + this.f63594a.get(str) + "\n";
        }
        return strA;
    }

    public g0(View view) {
        this.f63595b = view;
    }
}