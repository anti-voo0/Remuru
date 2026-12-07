package androidx.viewpager.widget;

import android.database.DataSetObservable;
import android.database.DataSetObserver;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.o0;
import androidx.annotation.q0;

/* JADX INFO: compiled from: PagerAdapter.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f64024c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f64025d = -2;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final DataSetObservable f64026a = new DataSetObservable();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private DataSetObserver f64027b;

    @Deprecated
    public void a(@o0 View view, int i10, @o0 Object obj) {
        throw new UnsupportedOperationException("Required method destroyItem was not overridden");
    }

    public void b(@o0 ViewGroup viewGroup, int i10, @o0 Object obj) {
        a(viewGroup, i10, obj);
        throw null;
    }

    @Deprecated
    public void c(@o0 View view) {
    }

    public void d(@o0 ViewGroup viewGroup) {
    }

    public abstract int e();

    public int f(@o0 Object obj) {
        return -1;
    }

    @q0
    public CharSequence g(int i10) {
        return null;
    }

    public float h(int i10) {
        return 1.0f;
    }

    @o0
    @Deprecated
    public Object i(@o0 View view, int i10) {
        throw new UnsupportedOperationException("Required method instantiateItem was not overridden");
    }

    @o0
    public Object j(@o0 ViewGroup viewGroup, int i10) {
        i(viewGroup, i10);
        throw null;
    }

    public abstract boolean k(@o0 View view, @o0 Object obj);

    public void l() {
        synchronized (this) {
            try {
                DataSetObserver dataSetObserver = this.f64027b;
                if (dataSetObserver != null) {
                    dataSetObserver.onChanged();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f64026a.notifyChanged();
    }

    public void m(@o0 DataSetObserver dataSetObserver) {
        this.f64026a.registerObserver(dataSetObserver);
    }

    public void n(@q0 Parcelable parcelable, @q0 ClassLoader classLoader) {
    }

    @q0
    public Parcelable o() {
        return null;
    }

    @Deprecated
    public void p(@o0 View view, int i10, @o0 Object obj) {
    }

    public void q(@o0 ViewGroup viewGroup, int i10, @o0 Object obj) {
    }

    void r(DataSetObserver dataSetObserver) {
        synchronized (this) {
            this.f64027b = dataSetObserver;
        }
    }

    @Deprecated
    public void s(@o0 View view) {
    }

    public void t(@o0 ViewGroup viewGroup) {
    }

    public void u(@o0 DataSetObserver dataSetObserver) {
        this.f64026a.unregisterObserver(dataSetObserver);
    }
}