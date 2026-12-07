package com.google.android.material.listitem;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.o0;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: ListItemViewHolder.java */
/* JADX INFO: loaded from: classes4.dex */
public class d extends RecyclerView.e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @o0
    private final ListItemLayout f79757a;

    public d(@o0 View view) {
        super(view);
        this.f79757a = d();
    }

    @o0
    private ListItemLayout d() {
        View view = this.itemView;
        if (view instanceof ListItemLayout) {
            return (ListItemLayout) view;
        }
        if (view instanceof ViewGroup) {
            int childCount = ((ViewGroup) view).getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = ((ViewGroup) this.itemView).getChildAt(i10);
                if (childAt instanceof ListItemLayout) {
                    return (ListItemLayout) childAt;
                }
            }
        }
        throw new IllegalStateException("Didn't find ListItemLayout in root itemView or among itemView's children.");
    }

    public void a() {
        c(getBindingAdapterPosition(), getBindingAdapter().getItemCount());
    }

    public void b(int i10) {
        this.f79757a.Q(i10);
    }

    public void c(int i10, int i11) {
        if (i10 == -1 || i11 == 0) {
            return;
        }
        this.f79757a.R(i10, i11);
    }
}