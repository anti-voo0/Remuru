package androidx.core.view;

import android.graphics.Point;
import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: compiled from: DragStartHelper.java */
/* JADX INFO: loaded from: classes2.dex */
public class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final View f43872a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f43873b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f43874c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f43875d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f43876e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final View.OnLongClickListener f43877f = new View.OnLongClickListener() { // from class: androidx.core.view.b0
        @Override // android.view.View.OnLongClickListener
        public final boolean onLongClick(View view) {
            return this.f43856a.d(view);
        }
    };

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final View.OnTouchListener f43878g = new View.OnTouchListener() { // from class: androidx.core.view.c0
        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View view, MotionEvent motionEvent) {
            return this.f43858a.e(view, motionEvent);
        }
    };

    /* JADX INFO: compiled from: DragStartHelper.java */
    public interface a {
        boolean a(View view, d0 d0Var);
    }

    public d0(View view, a aVar) {
        this.f43872a = view;
        this.f43873b = aVar;
    }

    public void a() {
        this.f43872a.setOnLongClickListener(this.f43877f);
        this.f43872a.setOnTouchListener(this.f43878g);
    }

    public void b() {
        this.f43872a.setOnLongClickListener(null);
        this.f43872a.setOnTouchListener(null);
    }

    public void c(Point point) {
        point.set(this.f43874c, this.f43875d);
    }

    public boolean d(View view) {
        if (this.f43876e) {
            return true;
        }
        boolean zA = this.f43873b.a(view, this);
        this.f43876e = zA;
        return zA;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0046  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean e(View view, MotionEvent motionEvent) {
        int x10 = (int) motionEvent.getX();
        int y10 = (int) motionEvent.getY();
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f43874c = x10;
            this.f43875d = y10;
        } else if (action == 1) {
            this.f43876e = false;
        } else if (action != 2) {
            if (action == 3) {
            }
        } else if (u0.l(motionEvent, 8194) && (motionEvent.getButtonState() & 1) != 0 && !this.f43876e && (this.f43874c != x10 || this.f43875d != y10)) {
            this.f43874c = x10;
            this.f43875d = y10;
            boolean zA = this.f43873b.a(view, this);
            this.f43876e = zA;
            return zA;
        }
        return false;
    }
}