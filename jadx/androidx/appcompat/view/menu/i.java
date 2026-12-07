package androidx.appcompat.view.menu;

import android.content.DialogInterface;
import android.os.IBinder;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.annotation.o0;
import androidx.appcompat.app.b;
import androidx.appcompat.view.menu.o;
import d.a;

/* JADX INFO: compiled from: MenuDialogHelper.java */
/* JADX INFO: loaded from: classes.dex */
class i implements DialogInterface.OnKeyListener, DialogInterface.OnClickListener, DialogInterface.OnDismissListener, o.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private h f2129a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private androidx.appcompat.app.b f2130b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    f f2131c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private o.a f2132d;

    public i(h hVar) {
        this.f2129a = hVar;
    }

    public void a() {
        androidx.appcompat.app.b bVar = this.f2130b;
        if (bVar != null) {
            bVar.dismiss();
        }
    }

    @Override // androidx.appcompat.view.menu.o.a
    public void b(@o0 h hVar, boolean z10) {
        if (z10 || hVar == this.f2129a) {
            a();
        }
        o.a aVar = this.f2132d;
        if (aVar != null) {
            aVar.b(hVar, z10);
        }
    }

    @Override // androidx.appcompat.view.menu.o.a
    public boolean c(@o0 h hVar) {
        o.a aVar = this.f2132d;
        if (aVar != null) {
            return aVar.c(hVar);
        }
        return false;
    }

    public void d(o.a aVar) {
        this.f2132d = aVar;
    }

    public void e(IBinder iBinder) {
        h hVar = this.f2129a;
        b.a aVar = new b.a(hVar.x());
        f fVar = new f(aVar.getContext(), a.j.f95885q);
        this.f2131c = fVar;
        fVar.j(this);
        this.f2129a.b(this.f2131c);
        aVar.a(this.f2131c.a(), this);
        View viewB = hVar.B();
        if (viewB != null) {
            aVar.d(viewB);
        } else {
            aVar.f(hVar.z());
            aVar.setTitle(hVar.A());
        }
        aVar.x(this);
        androidx.appcompat.app.b bVarCreate = aVar.create();
        this.f2130b = bVarCreate;
        bVarCreate.setOnDismissListener(this);
        WindowManager.LayoutParams attributes = this.f2130b.getWindow().getAttributes();
        attributes.type = 1003;
        if (iBinder != null) {
            attributes.token = iBinder;
        }
        attributes.flags |= 131072;
        this.f2130b.show();
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i10) {
        this.f2129a.P((k) this.f2131c.a().getItem(i10), 0);
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        this.f2131c.b(this.f2129a, true);
    }

    @Override // android.content.DialogInterface.OnKeyListener
    public boolean onKey(DialogInterface dialogInterface, int i10, KeyEvent keyEvent) {
        Window window;
        View decorView;
        KeyEvent.DispatcherState keyDispatcherState;
        View decorView2;
        KeyEvent.DispatcherState keyDispatcherState2;
        if (i10 == 82 || i10 == 4) {
            if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                Window window2 = this.f2130b.getWindow();
                if (window2 != null && (decorView2 = window2.getDecorView()) != null && (keyDispatcherState2 = decorView2.getKeyDispatcherState()) != null) {
                    keyDispatcherState2.startTracking(keyEvent, this);
                    return true;
                }
            } else if (keyEvent.getAction() == 1 && !keyEvent.isCanceled() && (window = this.f2130b.getWindow()) != null && (decorView = window.getDecorView()) != null && (keyDispatcherState = decorView.getKeyDispatcherState()) != null && keyDispatcherState.isTracking(keyEvent)) {
                this.f2129a.f(true);
                dialogInterface.dismiss();
                return true;
            }
        }
        return this.f2129a.performShortcut(i10, keyEvent, 0);
    }
}