package androidx.appcompat.widget;

/* JADX INFO: compiled from: RtlSpacingHelper.java */
/* JADX INFO: loaded from: classes.dex */
class l1 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f2906i = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f2907a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f2908b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f2909c = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f2910d = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f2911e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f2912f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f2913g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f2914h = false;

    l1() {
    }

    public int a() {
        return this.f2913g ? this.f2907a : this.f2908b;
    }

    public int b() {
        return this.f2907a;
    }

    public int c() {
        return this.f2908b;
    }

    public int d() {
        return this.f2913g ? this.f2908b : this.f2907a;
    }

    public void e(int i10, int i11) {
        this.f2914h = false;
        if (i10 != Integer.MIN_VALUE) {
            this.f2911e = i10;
            this.f2907a = i10;
        }
        if (i11 != Integer.MIN_VALUE) {
            this.f2912f = i11;
            this.f2908b = i11;
        }
    }

    public void f(boolean z10) {
        if (z10 == this.f2913g) {
            return;
        }
        this.f2913g = z10;
        if (!this.f2914h) {
            this.f2907a = this.f2911e;
            this.f2908b = this.f2912f;
            return;
        }
        if (z10) {
            int i10 = this.f2910d;
            if (i10 == Integer.MIN_VALUE) {
                i10 = this.f2911e;
            }
            this.f2907a = i10;
            int i11 = this.f2909c;
            if (i11 == Integer.MIN_VALUE) {
                i11 = this.f2912f;
            }
            this.f2908b = i11;
            return;
        }
        int i12 = this.f2909c;
        if (i12 == Integer.MIN_VALUE) {
            i12 = this.f2911e;
        }
        this.f2907a = i12;
        int i13 = this.f2910d;
        if (i13 == Integer.MIN_VALUE) {
            i13 = this.f2912f;
        }
        this.f2908b = i13;
    }

    public void g(int i10, int i11) {
        this.f2909c = i10;
        this.f2910d = i11;
        this.f2914h = true;
        if (this.f2913g) {
            if (i11 != Integer.MIN_VALUE) {
                this.f2907a = i11;
            }
            if (i10 != Integer.MIN_VALUE) {
                this.f2908b = i10;
                return;
            }
            return;
        }
        if (i10 != Integer.MIN_VALUE) {
            this.f2907a = i10;
        }
        if (i11 != Integer.MIN_VALUE) {
            this.f2908b = i11;
        }
    }
}