package androidx.transition;

import android.content.Context;
import android.util.AttributeSet;

/* JADX INFO: loaded from: classes3.dex */
public class AutoTransition extends TransitionSet {
    public AutoTransition() {
        o1();
    }

    private void o1() {
        k1(1);
        T0(new Fade(2)).T0(new ChangeBounds()).T0(new Fade(1));
    }

    public AutoTransition(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o1();
    }
}