package androidx.core.view.insets;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.core.graphics.m;
import androidx.core.view.d1;
import androidx.core.view.o3;
import androidx.core.view.r2;
import androidx.core.view.y1;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: SystemBarStateMonitor.java */
/* JADX INFO: loaded from: classes2.dex */
class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final View f44094a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ArrayList<c> f44095b = new ArrayList<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private m f44096c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private m f44097d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f44098e;

    /* JADX INFO: compiled from: SystemBarStateMonitor.java */
    class a extends View {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ViewGroup f44099a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Context context, ViewGroup viewGroup) {
            super(context);
            this.f44099a = viewGroup;
        }

        @Override // android.view.View
        protected void onConfigurationChanged(Configuration configuration) {
            Drawable background = this.f44099a.getBackground();
            int color = background instanceof ColorDrawable ? ((ColorDrawable) background).getColor() : 0;
            if (i.this.f44098e != color) {
                i.this.f44098e = color;
                for (int size = i.this.f44095b.size() - 1; size >= 0; size--) {
                    ((c) i.this.f44095b.get(size)).e(color);
                }
            }
        }
    }

    /* JADX INFO: compiled from: SystemBarStateMonitor.java */
    class b extends r2.b {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final HashMap<r2, Integer> f44101e;

        b(int i10) {
            super(i10);
            this.f44101e = new HashMap<>();
        }

        private boolean f(r2 r2Var) {
            return (r2Var.f() & 519) != 0;
        }

        @Override // androidx.core.view.r2.b
        public void b(r2 r2Var) {
            if (f(r2Var)) {
                this.f44101e.remove(r2Var);
                for (int size = i.this.f44095b.size() - 1; size >= 0; size--) {
                    ((c) i.this.f44095b.get(size)).a();
                }
            }
        }

        @Override // androidx.core.view.r2.b
        public void c(r2 r2Var) {
            if (f(r2Var)) {
                for (int size = i.this.f44095b.size() - 1; size >= 0; size--) {
                    ((c) i.this.f44095b.get(size)).d();
                }
            }
        }

        @Override // androidx.core.view.r2.b
        public o3 d(o3 o3Var, List<r2> list) {
            RectF rectF = new RectF(1.0f, 1.0f, 1.0f, 1.0f);
            int i10 = 0;
            for (int size = list.size() - 1; size >= 0; size--) {
                r2 r2Var = list.get(size);
                Integer num = this.f44101e.get(r2Var);
                if (num != null) {
                    int iIntValue = num.intValue();
                    float fA = r2Var.a();
                    if ((iIntValue & 1) != 0) {
                        rectF.left = fA;
                    }
                    if ((iIntValue & 2) != 0) {
                        rectF.top = fA;
                    }
                    if ((iIntValue & 4) != 0) {
                        rectF.right = fA;
                    }
                    if ((iIntValue & 8) != 0) {
                        rectF.bottom = fA;
                    }
                    i10 |= iIntValue;
                }
            }
            m mVarI = i.this.i(o3Var);
            for (int size2 = i.this.f44095b.size() - 1; size2 >= 0; size2--) {
                ((c) i.this.f44095b.get(size2)).b(i10, mVarI, rectF);
            }
            return o3Var;
        }

        @Override // androidx.core.view.r2.b
        public r2.a e(r2 r2Var, r2.a aVar) {
            if (!f(r2Var)) {
                return aVar;
            }
            m mVarB = aVar.b();
            m mVarA = aVar.a();
            int i10 = mVarB.f43020a != mVarA.f43020a ? 1 : 0;
            if (mVarB.f43021b != mVarA.f43021b) {
                i10 |= 2;
            }
            if (mVarB.f43022c != mVarA.f43022c) {
                i10 |= 4;
            }
            if (mVarB.f43023d != mVarA.f43023d) {
                i10 |= 8;
            }
            this.f44101e.put(r2Var, Integer.valueOf(i10));
            return aVar;
        }
    }

    /* JADX INFO: compiled from: SystemBarStateMonitor.java */
    interface c {
        void a();

        void b(int i10, m mVar, RectF rectF);

        void c(m mVar, m mVar2);

        void d();

        void e(int i10);
    }

    i(ViewGroup viewGroup) {
        m mVar = m.f43019e;
        this.f44096c = mVar;
        this.f44097d = mVar;
        Drawable background = viewGroup.getBackground();
        this.f44098e = background instanceof ColorDrawable ? ((ColorDrawable) background).getColor() : 0;
        a aVar = new a(viewGroup.getContext(), viewGroup);
        this.f44094a = aVar;
        aVar.setWillNotDraw(true);
        y1.l2(aVar, new d1() { // from class: androidx.core.view.insets.g
            @Override // androidx.core.view.d1
            public final o3 onApplyWindowInsets(View view, o3 o3Var) {
                i.b(this.f44092a, view, o3Var);
                return o3Var;
            }
        });
        y1.I2(aVar, new b(0));
        viewGroup.addView(aVar, 0);
    }

    public static /* synthetic */ void a(i iVar) {
        ViewParent parent = iVar.f44094a.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(iVar.f44094a);
        }
    }

    public static /* synthetic */ o3 b(i iVar, View view, o3 o3Var) {
        m mVarI = iVar.i(o3Var);
        m mVarJ = iVar.j(o3Var);
        if (!mVarI.equals(iVar.f44096c) || !mVarJ.equals(iVar.f44097d)) {
            iVar.f44096c = mVarI;
            iVar.f44097d = mVarJ;
            for (int size = iVar.f44095b.size() - 1; size >= 0; size--) {
                iVar.f44095b.get(size).c(mVarI, mVarJ);
            }
        }
        return o3Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public m i(o3 o3Var) {
        return m.c(o3Var.f(519), o3Var.f(64));
    }

    private m j(o3 o3Var) {
        return m.c(o3Var.g(519), o3Var.g(64));
    }

    void g(c cVar) {
        if (this.f44095b.contains(cVar)) {
            return;
        }
        this.f44095b.add(cVar);
        cVar.c(this.f44096c, this.f44097d);
        cVar.e(this.f44098e);
    }

    void h() {
        this.f44094a.post(new Runnable() { // from class: androidx.core.view.insets.h
            @Override // java.lang.Runnable
            public final void run() {
                i.a(this.f44093a);
            }
        });
    }

    boolean k() {
        return !this.f44095b.isEmpty();
    }

    void l(c cVar) {
        this.f44095b.remove(cVar);
    }
}