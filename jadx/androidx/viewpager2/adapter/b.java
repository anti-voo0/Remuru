package androidx.viewpager2.adapter;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.o0;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: FragmentViewHolder.java */
/* JADX INFO: loaded from: classes3.dex */
public final class b extends RecyclerView.e0 {
    private b(@o0 FrameLayout frameLayout) {
        super(frameLayout);
    }

    @o0
    static b a(@o0 ViewGroup viewGroup) {
        FrameLayout frameLayout = new FrameLayout(viewGroup.getContext());
        frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        frameLayout.setId(View.generateViewId());
        frameLayout.setSaveEnabled(false);
        return new b((View) frameLayout);
    }

    @o0
    FrameLayout b() {
        return (FrameLayout) this.itemView;
    }
}