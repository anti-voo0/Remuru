package androidx.appcompat.app;

import android.content.Context;
import android.content.DialogInterface;
import android.database.Cursor;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Message;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ListAdapter;
import android.widget.ListView;
import androidx.annotation.c1;
import androidx.annotation.g1;
import androidx.annotation.h1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.appcompat.app.AlertController;
import d.a;

/* JADX INFO: compiled from: AlertDialog.java */
/* JADX INFO: loaded from: classes.dex */
public class b extends p implements DialogInterface {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static final int f1744h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static final int f1745i = 1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final AlertController f1746g;

    /* JADX INFO: compiled from: AlertDialog.java */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AlertController.f f1747a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f1748b;

        public a(@o0 Context context) {
            this(context, b.v(context, 0));
        }

        @c1({c1.a.LIBRARY_GROUP_PREFIX})
        public a A(boolean z10) {
            this.f1747a.Q = z10;
            return this;
        }

        public a B(@androidx.annotation.e int i10, int i11, DialogInterface.OnClickListener onClickListener) {
            AlertController.f fVar = this.f1747a;
            fVar.f1606v = fVar.f1585a.getResources().getTextArray(i10);
            AlertController.f fVar2 = this.f1747a;
            fVar2.f1608x = onClickListener;
            fVar2.I = i11;
            fVar2.H = true;
            return this;
        }

        public a C(Cursor cursor, int i10, String str, DialogInterface.OnClickListener onClickListener) {
            AlertController.f fVar = this.f1747a;
            fVar.K = cursor;
            fVar.f1608x = onClickListener;
            fVar.I = i10;
            fVar.L = str;
            fVar.H = true;
            return this;
        }

        public a D(ListAdapter listAdapter, int i10, DialogInterface.OnClickListener onClickListener) {
            AlertController.f fVar = this.f1747a;
            fVar.f1607w = listAdapter;
            fVar.f1608x = onClickListener;
            fVar.I = i10;
            fVar.H = true;
            return this;
        }

        public a E(CharSequence[] charSequenceArr, int i10, DialogInterface.OnClickListener onClickListener) {
            AlertController.f fVar = this.f1747a;
            fVar.f1606v = charSequenceArr;
            fVar.f1608x = onClickListener;
            fVar.I = i10;
            fVar.H = true;
            return this;
        }

        public a F(@g1 int i10) {
            AlertController.f fVar = this.f1747a;
            fVar.f1590f = fVar.f1585a.getText(i10);
            return this;
        }

        public a G(int i10) {
            AlertController.f fVar = this.f1747a;
            fVar.f1610z = null;
            fVar.f1609y = i10;
            fVar.E = false;
            return this;
        }

        @c1({c1.a.LIBRARY_GROUP_PREFIX})
        @Deprecated
        public a H(View view, int i10, int i11, int i12, int i13) {
            AlertController.f fVar = this.f1747a;
            fVar.f1610z = view;
            fVar.f1609y = 0;
            fVar.E = true;
            fVar.A = i10;
            fVar.B = i11;
            fVar.C = i12;
            fVar.D = i13;
            return this;
        }

        public b I() {
            b bVarCreate = create();
            bVarCreate.show();
            return bVarCreate;
        }

        public a a(ListAdapter listAdapter, DialogInterface.OnClickListener onClickListener) {
            AlertController.f fVar = this.f1747a;
            fVar.f1607w = listAdapter;
            fVar.f1608x = onClickListener;
            return this;
        }

        public a b(boolean z10) {
            this.f1747a.f1602r = z10;
            return this;
        }

        public a c(Cursor cursor, DialogInterface.OnClickListener onClickListener, String str) {
            AlertController.f fVar = this.f1747a;
            fVar.K = cursor;
            fVar.L = str;
            fVar.f1608x = onClickListener;
            return this;
        }

        @o0
        public b create() {
            b bVar = new b(this.f1747a.f1585a, this.f1748b);
            this.f1747a.a(bVar.f1746g);
            bVar.setCancelable(this.f1747a.f1602r);
            if (this.f1747a.f1602r) {
                bVar.setCanceledOnTouchOutside(true);
            }
            bVar.setOnCancelListener(this.f1747a.f1603s);
            bVar.setOnDismissListener(this.f1747a.f1604t);
            DialogInterface.OnKeyListener onKeyListener = this.f1747a.f1605u;
            if (onKeyListener != null) {
                bVar.setOnKeyListener(onKeyListener);
            }
            return bVar;
        }

        public a d(@q0 View view) {
            this.f1747a.f1591g = view;
            return this;
        }

        public a e(@androidx.annotation.v int i10) {
            this.f1747a.f1587c = i10;
            return this;
        }

        public a f(@q0 Drawable drawable) {
            this.f1747a.f1588d = drawable;
            return this;
        }

        public a g(@androidx.annotation.f int i10) {
            TypedValue typedValue = new TypedValue();
            this.f1747a.f1585a.getTheme().resolveAttribute(i10, typedValue, true);
            this.f1747a.f1587c = typedValue.resourceId;
            return this;
        }

        @o0
        public Context getContext() {
            return this.f1747a.f1585a;
        }

        @Deprecated
        public a h(boolean z10) {
            this.f1747a.N = z10;
            return this;
        }

        public a i(@androidx.annotation.e int i10, DialogInterface.OnClickListener onClickListener) {
            AlertController.f fVar = this.f1747a;
            fVar.f1606v = fVar.f1585a.getResources().getTextArray(i10);
            this.f1747a.f1608x = onClickListener;
            return this;
        }

        public a j(CharSequence[] charSequenceArr, DialogInterface.OnClickListener onClickListener) {
            AlertController.f fVar = this.f1747a;
            fVar.f1606v = charSequenceArr;
            fVar.f1608x = onClickListener;
            return this;
        }

        public a k(@g1 int i10) {
            AlertController.f fVar = this.f1747a;
            fVar.f1592h = fVar.f1585a.getText(i10);
            return this;
        }

        public a l(@q0 CharSequence charSequence) {
            this.f1747a.f1592h = charSequence;
            return this;
        }

        public a m(@androidx.annotation.e int i10, boolean[] zArr, DialogInterface.OnMultiChoiceClickListener onMultiChoiceClickListener) {
            AlertController.f fVar = this.f1747a;
            fVar.f1606v = fVar.f1585a.getResources().getTextArray(i10);
            AlertController.f fVar2 = this.f1747a;
            fVar2.J = onMultiChoiceClickListener;
            fVar2.F = zArr;
            fVar2.G = true;
            return this;
        }

        public a n(Cursor cursor, String str, String str2, DialogInterface.OnMultiChoiceClickListener onMultiChoiceClickListener) {
            AlertController.f fVar = this.f1747a;
            fVar.K = cursor;
            fVar.J = onMultiChoiceClickListener;
            fVar.M = str;
            fVar.L = str2;
            fVar.G = true;
            return this;
        }

        public a o(CharSequence[] charSequenceArr, boolean[] zArr, DialogInterface.OnMultiChoiceClickListener onMultiChoiceClickListener) {
            AlertController.f fVar = this.f1747a;
            fVar.f1606v = charSequenceArr;
            fVar.J = onMultiChoiceClickListener;
            fVar.F = zArr;
            fVar.G = true;
            return this;
        }

        public a p(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
            AlertController.f fVar = this.f1747a;
            fVar.f1596l = charSequence;
            fVar.f1598n = onClickListener;
            return this;
        }

        public a q(Drawable drawable) {
            this.f1747a.f1597m = drawable;
            return this;
        }

        public a r(@g1 int i10, DialogInterface.OnClickListener onClickListener) {
            AlertController.f fVar = this.f1747a;
            fVar.f1599o = fVar.f1585a.getText(i10);
            this.f1747a.f1601q = onClickListener;
            return this;
        }

        public a s(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
            AlertController.f fVar = this.f1747a;
            fVar.f1599o = charSequence;
            fVar.f1601q = onClickListener;
            return this;
        }

        public a setNegativeButton(@g1 int i10, DialogInterface.OnClickListener onClickListener) {
            AlertController.f fVar = this.f1747a;
            fVar.f1596l = fVar.f1585a.getText(i10);
            this.f1747a.f1598n = onClickListener;
            return this;
        }

        public a setPositiveButton(@g1 int i10, DialogInterface.OnClickListener onClickListener) {
            AlertController.f fVar = this.f1747a;
            fVar.f1593i = fVar.f1585a.getText(i10);
            this.f1747a.f1595k = onClickListener;
            return this;
        }

        public a setTitle(@q0 CharSequence charSequence) {
            this.f1747a.f1590f = charSequence;
            return this;
        }

        public a setView(View view) {
            AlertController.f fVar = this.f1747a;
            fVar.f1610z = view;
            fVar.f1609y = 0;
            fVar.E = false;
            return this;
        }

        public a t(Drawable drawable) {
            this.f1747a.f1600p = drawable;
            return this;
        }

        public a u(DialogInterface.OnCancelListener onCancelListener) {
            this.f1747a.f1603s = onCancelListener;
            return this;
        }

        public a v(DialogInterface.OnDismissListener onDismissListener) {
            this.f1747a.f1604t = onDismissListener;
            return this;
        }

        public a w(AdapterView.OnItemSelectedListener onItemSelectedListener) {
            this.f1747a.O = onItemSelectedListener;
            return this;
        }

        public a x(DialogInterface.OnKeyListener onKeyListener) {
            this.f1747a.f1605u = onKeyListener;
            return this;
        }

        public a y(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
            AlertController.f fVar = this.f1747a;
            fVar.f1593i = charSequence;
            fVar.f1595k = onClickListener;
            return this;
        }

        public a z(Drawable drawable) {
            this.f1747a.f1594j = drawable;
            return this;
        }

        public a(@o0 Context context, @h1 int i10) {
            this.f1747a = new AlertController.f(new ContextThemeWrapper(context, b.v(context, i10)));
            this.f1748b = i10;
        }
    }

    protected b(@o0 Context context) {
        this(context, 0);
    }

    static int v(@o0 Context context, @h1 int i10) {
        if (((i10 >>> 24) & 255) >= 1) {
            return i10;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(a.b.N, typedValue, true);
        return typedValue.resourceId;
    }

    public void A(View view) {
        this.f1746g.n(view);
    }

    public void B(int i10) {
        this.f1746g.o(i10);
    }

    public void C(Drawable drawable) {
        this.f1746g.p(drawable);
    }

    public void D(int i10) {
        TypedValue typedValue = new TypedValue();
        getContext().getTheme().resolveAttribute(i10, typedValue, true);
        this.f1746g.o(typedValue.resourceId);
    }

    public void E(CharSequence charSequence) {
        this.f1746g.q(charSequence);
    }

    public void F(View view) {
        this.f1746g.u(view);
    }

    public void G(View view, int i10, int i11, int i12, int i13) {
        this.f1746g.v(view, i10, i11, i12, i13);
    }

    @Override // androidx.appcompat.app.p, androidx.activity.i0, android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f1746g.f();
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i10, KeyEvent keyEvent) {
        if (this.f1746g.h(i10, keyEvent)) {
            return true;
        }
        return super.onKeyDown(i10, keyEvent);
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i10, KeyEvent keyEvent) {
        if (this.f1746g.i(i10, keyEvent)) {
            return true;
        }
        return super.onKeyUp(i10, keyEvent);
    }

    @Override // androidx.appcompat.app.p, android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        this.f1746g.s(charSequence);
    }

    public Button t(int i10) {
        return this.f1746g.c(i10);
    }

    public ListView u() {
        return this.f1746g.e();
    }

    public void w(int i10, CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
        this.f1746g.l(i10, charSequence, onClickListener, null, null);
    }

    public void x(int i10, CharSequence charSequence, Drawable drawable, DialogInterface.OnClickListener onClickListener) {
        this.f1746g.l(i10, charSequence, onClickListener, null, drawable);
    }

    public void y(int i10, CharSequence charSequence, Message message) {
        this.f1746g.l(i10, charSequence, null, message, null);
    }

    @c1({c1.a.LIBRARY_GROUP_PREFIX})
    void z(int i10) {
        this.f1746g.m(i10);
    }

    protected b(@o0 Context context, @h1 int i10) {
        super(context, v(context, i10));
        this.f1746g = new AlertController(getContext(), this, getWindow());
    }

    protected b(@o0 Context context, boolean z10, @q0 DialogInterface.OnCancelListener onCancelListener) {
        this(context, 0);
        setCancelable(z10);
        setOnCancelListener(onCancelListener);
    }
}