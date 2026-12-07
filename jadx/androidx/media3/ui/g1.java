package androidx.media3.ui;

import android.R;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.b;
import androidx.media3.common.m1;
import androidx.media3.common.q4;
import androidx.media3.common.r4;
import androidx.media3.common.t4;
import androidx.media3.common.x4;
import androidx.media3.ui.u0;
import com.google.common.collect.k6;
import com.google.common.collect.m6;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: TrackSelectionDialogBuilder.java */
/* JADX INFO: loaded from: classes3.dex */
@androidx.media3.common.util.h1
public final class g1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f58144a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CharSequence f58145b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<x4.a> f58146c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final a f58147d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @androidx.annotation.h1
    private int f58148e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f58149f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f58150g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f58151h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @androidx.annotation.q0
    private d1 f58152i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f58153j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private m6<q4, r4> f58154k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @androidx.annotation.q0
    private Comparator<androidx.media3.common.m0> f58155l;

    /* JADX INFO: compiled from: TrackSelectionDialogBuilder.java */
    public interface a {
        void a(boolean z10, Map<q4, r4> map);
    }

    public g1(Context context, CharSequence charSequence, List<x4.a> list, a aVar) {
        this.f58144a = context;
        this.f58145b = charSequence;
        this.f58146c = k6.z(list);
        this.f58147d = aVar;
        this.f58154k = m6.r();
    }

    public static /* synthetic */ void a(m1 m1Var, int i10, boolean z10, Map map) {
        if (m1Var.b0(29)) {
            t4.c cVarM = m1Var.k0().M();
            cVarM.E0(i10, z10);
            cVarM.N(i10);
            Iterator it = map.values().iterator();
            while (it.hasNext()) {
                cVarM.J((r4) it.next());
            }
            m1Var.O0(cVarM.K());
        }
    }

    @androidx.annotation.q0
    private Dialog d() {
        try {
            Class cls = Integer.TYPE;
            Object objNewInstance = b.a.class.getConstructor(Context.class, cls).newInstance(this.f58144a, Integer.valueOf(this.f58148e));
            View viewInflate = LayoutInflater.from((Context) b.a.class.getMethod("getContext", null).invoke(objNewInstance, null)).inflate(u0.i.f58418j, (ViewGroup) null);
            DialogInterface.OnClickListener onClickListenerO = o(viewInflate);
            b.a.class.getMethod("setTitle", CharSequence.class).invoke(objNewInstance, this.f58145b);
            b.a.class.getMethod("setView", View.class).invoke(objNewInstance, viewInflate);
            b.a.class.getMethod("setPositiveButton", cls, DialogInterface.OnClickListener.class).invoke(objNewInstance, Integer.valueOf(R.string.ok), onClickListenerO);
            b.a.class.getMethod("setNegativeButton", cls, DialogInterface.OnClickListener.class).invoke(objNewInstance, Integer.valueOf(R.string.cancel), null);
            return (Dialog) b.a.class.getMethod("create", null).invoke(objNewInstance, null);
        } catch (ClassNotFoundException unused) {
            return null;
        } catch (Exception e10) {
            throw new IllegalStateException(e10);
        }
    }

    private Dialog e() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this.f58144a, this.f58148e);
        View viewInflate = LayoutInflater.from(builder.getContext()).inflate(u0.i.f58418j, (ViewGroup) null);
        return builder.setTitle(this.f58145b).setView(viewInflate).setPositiveButton(R.string.ok, o(viewInflate)).setNegativeButton(R.string.cancel, (DialogInterface.OnClickListener) null).create();
    }

    private DialogInterface.OnClickListener o(View view) {
        final TrackSelectionView trackSelectionView = (TrackSelectionView) view.findViewById(u0.g.f58368b0);
        trackSelectionView.l(this.f58150g);
        trackSelectionView.k(this.f58149f);
        trackSelectionView.m(this.f58151h);
        d1 d1Var = this.f58152i;
        if (d1Var != null) {
            trackSelectionView.n(d1Var);
        }
        trackSelectionView.f(this.f58146c, this.f58153j, this.f58154k, this.f58155l, null);
        return new DialogInterface.OnClickListener() { // from class: androidx.media3.ui.e1
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                g1 g1Var = this.f58099a;
                TrackSelectionView trackSelectionView2 = trackSelectionView;
                g1Var.f58147d.a(trackSelectionView2.d(), trackSelectionView2.e());
            }
        };
    }

    public Dialog c() {
        Dialog dialogD = d();
        return dialogD == null ? e() : dialogD;
    }

    public g1 f(boolean z10) {
        this.f58149f = z10;
        return this;
    }

    public g1 g(boolean z10) {
        this.f58150g = z10;
        return this;
    }

    public g1 h(boolean z10) {
        this.f58153j = z10;
        return this;
    }

    public g1 i(@androidx.annotation.q0 r4 r4Var) {
        this.f58154k = m6.h(r4Var == null ? Collections.EMPTY_MAP : m6.s(r4Var.f48582a, r4Var));
        return this;
    }

    public g1 j(Map<q4, r4> map) {
        this.f58154k = m6.h(map);
        return this;
    }

    public g1 k(boolean z10) {
        this.f58151h = z10;
        return this;
    }

    public g1 l(@androidx.annotation.h1 int i10) {
        this.f58148e = i10;
        return this;
    }

    public void m(@androidx.annotation.q0 Comparator<androidx.media3.common.m0> comparator) {
        this.f58155l = comparator;
    }

    public g1 n(@androidx.annotation.q0 d1 d1Var) {
        this.f58152i = d1Var;
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public g1(Context context, CharSequence charSequence, final m1 m1Var, final int i10) {
        this.f58144a = context;
        this.f58145b = charSequence;
        k6 k6VarC = (m1Var.b0(30) ? m1Var.W() : x4.f49176b).c();
        this.f58146c = new ArrayList();
        for (int i11 = 0; i11 < k6VarC.size(); i11++) {
            x4.a aVar = (x4.a) k6VarC.get(i11);
            if (aVar.g() == i10) {
                this.f58146c.add(aVar);
            }
        }
        this.f58154k = m1Var.k0().H;
        this.f58147d = new a() { // from class: androidx.media3.ui.f1
            @Override // androidx.media3.ui.g1.a
            public final void a(boolean z10, Map map) {
                g1.a(m1Var, i10, z10, map);
            }
        };
    }
}