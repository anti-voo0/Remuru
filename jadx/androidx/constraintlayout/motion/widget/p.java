package androidx.constraintlayout.motion.widget;

import android.graphics.Canvas;
import android.view.View;
import androidx.constraintlayout.motion.widget.MotionLayout;
import java.util.HashMap;

/* JADX INFO: compiled from: MotionHelperInterface.java */
/* JADX INFO: loaded from: classes2.dex */
public interface p extends a, MotionLayout.k {
    void a(MotionLayout motionLayout);

    void b(MotionLayout motionLayout, HashMap<View, o> map);

    void c(Canvas canvas);

    boolean d();

    boolean f();

    boolean g();

    void j(Canvas canvas);
}