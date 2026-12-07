package androidx.core.view;

import android.annotation.SuppressLint;
import androidx.lifecycle.d0;

/* JADX INFO: compiled from: MenuHost.java */
/* JADX INFO: loaded from: classes2.dex */
public interface n0 {
    void addMenuProvider(t0 t0Var);

    void addMenuProvider(t0 t0Var, androidx.lifecycle.o0 o0Var);

    @SuppressLint({"LambdaLast"})
    void addMenuProvider(t0 t0Var, androidx.lifecycle.o0 o0Var, d0.b bVar);

    void invalidateMenu();

    void removeMenuProvider(t0 t0Var);
}