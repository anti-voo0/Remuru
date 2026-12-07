package androidx.loader.content;

import android.content.Context;
import android.database.ContentObserver;
import android.os.Handler;
import androidx.annotation.l0;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.core.util.i;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* JADX INFO: compiled from: Loader.java */
/* JADX INFO: loaded from: classes2.dex */
public class c<D> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f47081a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    InterfaceC0421c<D> f47082b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    b<D> f47083c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    Context f47084d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    boolean f47085e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    boolean f47086f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    boolean f47087g = true;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    boolean f47088h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    boolean f47089i = false;

    /* JADX INFO: compiled from: Loader.java */
    public final class a extends ContentObserver {
        public a() {
            super(new Handler());
        }

        @Override // android.database.ContentObserver
        public boolean deliverSelfNotifications() {
            return true;
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z10) {
            c.this.p();
        }
    }

    /* JADX INFO: compiled from: Loader.java */
    public interface b<D> {
        void a(@o0 c<D> cVar);
    }

    /* JADX INFO: renamed from: androidx.loader.content.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Loader.java */
    public interface InterfaceC0421c<D> {
        void a(@o0 c<D> cVar, @q0 D d10);
    }

    public c(@o0 Context context) {
        this.f47084d = context.getApplicationContext();
    }

    public boolean A() {
        boolean z10 = this.f47088h;
        this.f47088h = false;
        this.f47089i |= z10;
        return z10;
    }

    @l0
    public void B(@o0 InterfaceC0421c<D> interfaceC0421c) {
        InterfaceC0421c<D> interfaceC0421c2 = this.f47082b;
        if (interfaceC0421c2 == null) {
            throw new IllegalStateException("No listener register");
        }
        if (interfaceC0421c2 != interfaceC0421c) {
            throw new IllegalArgumentException("Attempting to unregister the wrong listener");
        }
        this.f47082b = null;
    }

    @l0
    public void C(@o0 b<D> bVar) {
        b<D> bVar2 = this.f47083c;
        if (bVar2 == null) {
            throw new IllegalStateException("No listener register");
        }
        if (bVar2 != bVar) {
            throw new IllegalArgumentException("Attempting to unregister the wrong listener");
        }
        this.f47083c = null;
    }

    @l0
    public void a() {
        this.f47086f = true;
    }

    @l0
    public boolean b() {
        return o();
    }

    public void c() {
        this.f47089i = false;
    }

    @o0
    public String d(@q0 D d10) {
        StringBuilder sb2 = new StringBuilder(64);
        i.a(d10, sb2);
        sb2.append("}");
        return sb2.toString();
    }

    @l0
    public void e() {
        b<D> bVar = this.f47083c;
        if (bVar != null) {
            bVar.a(this);
        }
    }

    @l0
    public void f(@q0 D d10) {
        InterfaceC0421c<D> interfaceC0421c = this.f47082b;
        if (interfaceC0421c != null) {
            interfaceC0421c.a(this, d10);
        }
    }

    @Deprecated
    public void g(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.print(str);
        printWriter.print("mId=");
        printWriter.print(this.f47081a);
        printWriter.print(" mListener=");
        printWriter.println(this.f47082b);
        if (this.f47085e || this.f47088h || this.f47089i) {
            printWriter.print(str);
            printWriter.print("mStarted=");
            printWriter.print(this.f47085e);
            printWriter.print(" mContentChanged=");
            printWriter.print(this.f47088h);
            printWriter.print(" mProcessingChange=");
            printWriter.println(this.f47089i);
        }
        if (this.f47086f || this.f47087g) {
            printWriter.print(str);
            printWriter.print("mAbandoned=");
            printWriter.print(this.f47086f);
            printWriter.print(" mReset=");
            printWriter.println(this.f47087g);
        }
    }

    @l0
    public void h() {
        q();
    }

    @o0
    public Context i() {
        return this.f47084d;
    }

    public int j() {
        return this.f47081a;
    }

    public boolean k() {
        return this.f47086f;
    }

    public boolean l() {
        return this.f47087g;
    }

    public boolean m() {
        return this.f47085e;
    }

    @l0
    protected void n() {
    }

    @l0
    protected boolean o() {
        return false;
    }

    @l0
    public void p() {
        if (this.f47085e) {
            h();
        } else {
            this.f47088h = true;
        }
    }

    @l0
    protected void q() {
    }

    @l0
    protected void r() {
    }

    @l0
    protected void s() {
    }

    @l0
    protected void t() {
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(64);
        i.a(this, sb2);
        sb2.append(" id=");
        return android.support.v4.media.b.a(sb2, this.f47081a, "}");
    }

    @l0
    public void u(int i10, @o0 InterfaceC0421c<D> interfaceC0421c) {
        if (this.f47082b != null) {
            throw new IllegalStateException("There is already a listener registered");
        }
        this.f47082b = interfaceC0421c;
        this.f47081a = i10;
    }

    @l0
    public void v(@o0 b<D> bVar) {
        if (this.f47083c != null) {
            throw new IllegalStateException("There is already a listener registered");
        }
        this.f47083c = bVar;
    }

    @l0
    public void w() {
        r();
        this.f47087g = true;
        this.f47085e = false;
        this.f47086f = false;
        this.f47088h = false;
        this.f47089i = false;
    }

    public void x() {
        if (this.f47089i) {
            p();
        }
    }

    @l0
    public final void y() {
        this.f47085e = true;
        this.f47087g = false;
        this.f47086f = false;
        s();
    }

    @l0
    public void z() {
        this.f47085e = false;
        t();
    }
}