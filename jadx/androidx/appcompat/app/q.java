package androidx.appcompat.app;

import android.app.Dialog;
import android.os.Bundle;
import androidx.annotation.c1;
import androidx.annotation.j0;
import androidx.annotation.o0;
import androidx.annotation.q0;

/* JADX INFO: compiled from: AppCompatDialogFragment.java */
/* JADX INFO: loaded from: classes.dex */
public class q extends androidx.fragment.app.o {
    public q() {
    }

    @Override // androidx.fragment.app.o
    @o0
    public Dialog onCreateDialog(@q0 Bundle bundle) {
        return new p(getContext(), getTheme());
    }

    @Override // androidx.fragment.app.o
    @c1({c1.a.LIBRARY_GROUP_PREFIX})
    public void setupDialog(@o0 Dialog dialog, int i10) {
        if (!(dialog instanceof p)) {
            super.setupDialog(dialog, i10);
            return;
        }
        p pVar = (p) dialog;
        if (i10 != 1 && i10 != 2) {
            if (i10 != 3) {
                return;
            } else {
                dialog.getWindow().addFlags(24);
            }
        }
        pVar.s(1);
    }

    public q(@j0 int i10) {
        super(i10);
    }
}