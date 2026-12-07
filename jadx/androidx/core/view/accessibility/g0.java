package androidx.core.view.accessibility;

import android.os.Bundle;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import androidx.annotation.x0;
import java.util.List;

/* JADX INFO: compiled from: AccessibilityNodeProviderCompat.java */
/* JADX INFO: loaded from: classes2.dex */
public class g0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f43836b = -1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f43837a;

    /* JADX INFO: compiled from: AccessibilityNodeProviderCompat.java */
    static class a extends AccessibilityNodeProvider {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final g0 f43838a;

        a(g0 g0Var) {
            this.f43838a = g0Var;
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public AccessibilityNodeInfo createAccessibilityNodeInfo(int i10) {
            b0 b0VarB = this.f43838a.b(i10);
            if (b0VarB == null) {
                return null;
            }
            return b0VarB.s2();
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public List<AccessibilityNodeInfo> findAccessibilityNodeInfosByText(String str, int i10) {
            this.f43838a.getClass();
            return null;
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public AccessibilityNodeInfo findFocus(int i10) {
            b0 b0VarD = this.f43838a.d(i10);
            if (b0VarD == null) {
                return null;
            }
            return b0VarD.s2();
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public boolean performAction(int i10, int i11, Bundle bundle) {
            return this.f43838a.f(i10, i11, bundle);
        }
    }

    /* JADX INFO: compiled from: AccessibilityNodeProviderCompat.java */
    @x0(26)
    static class b extends a {
        b(g0 g0Var) {
            super(g0Var);
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public void addExtraDataToAccessibilityNodeInfo(int i10, AccessibilityNodeInfo accessibilityNodeInfo, String str, Bundle bundle) {
            this.f43838a.a(i10, b0.t2(accessibilityNodeInfo), str, bundle);
        }
    }

    public g0() {
        this.f43837a = new b(this);
    }

    public void a(int i10, b0 b0Var, String str, Bundle bundle) {
    }

    public b0 b(int i10) {
        return null;
    }

    public List<b0> c(String str, int i10) {
        return null;
    }

    public b0 d(int i10) {
        return null;
    }

    public Object e() {
        return this.f43837a;
    }

    public boolean f(int i10, int i11, Bundle bundle) {
        return false;
    }

    public g0(Object obj) {
        this.f43837a = obj;
    }
}