package e8;

import android.widget.AbsListView;

/* JADX INFO: compiled from: PauseOnScrollListener.java */
/* JADX INFO: loaded from: classes5.dex */
public class c implements AbsListView.OnScrollListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private com.nostra13.universalimageloader.core.d f96548a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f96549b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f96550c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final AbsListView.OnScrollListener f96551d;

    public c(com.nostra13.universalimageloader.core.d dVar, boolean z10, boolean z11) {
        this(dVar, z10, z11, null);
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScroll(AbsListView absListView, int i10, int i11, int i12) {
        AbsListView.OnScrollListener onScrollListener = this.f96551d;
        if (onScrollListener != null) {
            onScrollListener.onScroll(absListView, i10, i11, i12);
        }
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(AbsListView absListView, int i10) {
        if (i10 == 0) {
            this.f96548a.O();
        } else if (i10 != 1) {
            if (i10 == 2 && this.f96550c) {
                this.f96548a.N();
            }
        } else if (this.f96549b) {
            this.f96548a.N();
        }
        AbsListView.OnScrollListener onScrollListener = this.f96551d;
        if (onScrollListener != null) {
            onScrollListener.onScrollStateChanged(absListView, i10);
        }
    }

    public c(com.nostra13.universalimageloader.core.d dVar, boolean z10, boolean z11, AbsListView.OnScrollListener onScrollListener) {
        this.f96548a = dVar;
        this.f96549b = z10;
        this.f96550c = z11;
        this.f96551d = onScrollListener;
    }
}