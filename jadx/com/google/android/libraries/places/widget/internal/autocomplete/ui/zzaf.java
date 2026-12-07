package com.google.android.libraries.places.widget.internal.autocomplete.ui;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.interpolator.view.animation.b;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.j;
import com.google.android.libraries.places.R;
import com.google.android.libraries.places.internal.zzmx;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzaf extends j {
    private final List zza = new ArrayList();
    private final List zzb = new ArrayList();
    private final List zzc = new ArrayList();
    private final int zzd;

    public zzaf(Resources resources) {
        this.zzd = resources.getDimensionPixelSize(R.dimen.places_autocomplete_vertical_dropdown);
    }

    private final void zzd(RecyclerView.e0 e0Var) {
        List list = this.zzc;
        View view = e0Var.itemView;
        list.add(e0Var);
        long layoutPosition = (((long) e0Var.getLayoutPosition()) * 67) + getMoveDuration();
        view.setTranslationY(-this.zzd);
        view.setAlpha(0.0f);
        ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
        viewPropertyAnimatorAnimate.cancel();
        viewPropertyAnimatorAnimate.translationY(0.0f).alpha(1.0f).setDuration(133L).setInterpolator(new b()).setStartDelay(layoutPosition);
        viewPropertyAnimatorAnimate.setListener(new zzae(this, view, e0Var, viewPropertyAnimatorAnimate)).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: zze, reason: merged with bridge method [inline-methods] */
    public final void zza() {
        if (isRunning()) {
            return;
        }
        dispatchAnimationsFinished();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void zzf(View view) {
        view.setAlpha(1.0f);
        view.setTranslationY(0.0f);
    }

    @Override // androidx.recyclerview.widget.j, androidx.recyclerview.widget.d0
    public final boolean animateAdd(RecyclerView.e0 e0Var) throws Throwable {
        try {
            endAnimation(e0Var);
            e0Var.itemView.setAlpha(0.0f);
            if (e0Var instanceof zzak) {
                if (((zzak) e0Var).zzb()) {
                    this.zza.add(e0Var);
                    return true;
                }
                this.zzb.add(e0Var);
                return true;
            }
            if (((zzq) e0Var).zzb()) {
                this.zza.add(e0Var);
                return true;
            }
            this.zzb.add(e0Var);
            return true;
        } catch (Error e10) {
            e = e10;
            zzmx.zzb(e);
            throw e;
        } catch (RuntimeException e11) {
            e = e11;
            zzmx.zzb(e);
            throw e;
        }
    }

    @Override // androidx.recyclerview.widget.j, androidx.recyclerview.widget.RecyclerView.m
    public final void endAnimation(RecyclerView.e0 e0Var) throws Throwable {
        try {
            super.endAnimation(e0Var);
            if (this.zza.remove(e0Var)) {
                zzf(e0Var.itemView);
                dispatchAddFinished(e0Var);
            }
            zza();
        } catch (Error e10) {
            e = e10;
            zzmx.zzb(e);
            throw e;
        } catch (RuntimeException e11) {
            e = e11;
            zzmx.zzb(e);
            throw e;
        }
    }

    @Override // androidx.recyclerview.widget.j, androidx.recyclerview.widget.RecyclerView.m
    public final void endAnimations() throws Throwable {
        try {
            List list = this.zza;
            int size = list.size();
            while (true) {
                size--;
                if (size < 0) {
                    break;
                }
                RecyclerView.e0 e0Var = (RecyclerView.e0) list.get(size);
                zzf(e0Var.itemView);
                dispatchAddFinished(e0Var);
                list.remove(size);
            }
            List list2 = this.zzc;
            int size2 = list2.size();
            while (true) {
                size2--;
                if (size2 < 0) {
                    super.endAnimations();
                    return;
                }
                ((RecyclerView.e0) list2.get(size2)).itemView.animate().cancel();
            }
        } catch (Error e10) {
            e = e10;
            zzmx.zzb(e);
            throw e;
        } catch (RuntimeException e11) {
            e = e11;
            zzmx.zzb(e);
            throw e;
        }
    }

    @Override // androidx.recyclerview.widget.j, androidx.recyclerview.widget.RecyclerView.m
    public final boolean isRunning() {
        try {
            if (!super.isRunning() && this.zzb.isEmpty() && this.zza.isEmpty()) {
                return !this.zzc.isEmpty();
            }
            return true;
        } catch (Error | RuntimeException e10) {
            zzmx.zzb(e10);
            throw e10;
        }
    }

    @Override // androidx.recyclerview.widget.j, androidx.recyclerview.widget.RecyclerView.m
    public final void runPendingAnimations() throws Throwable {
        try {
            List list = this.zzb;
            Iterator it = list.iterator();
            while (it.hasNext()) {
                super.animateAdd((RecyclerView.e0) it.next());
            }
            list.clear();
            super.runPendingAnimations();
            List list2 = this.zza;
            if (list2.isEmpty()) {
                return;
            }
            ArrayList arrayList = new ArrayList(list2);
            list2.clear();
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                Object obj = arrayList.get(i10);
                i10++;
                RecyclerView.e0 e0Var = (RecyclerView.e0) obj;
                View view = e0Var.itemView;
                this.zzc.add(e0Var);
                long layoutPosition = (((long) e0Var.getLayoutPosition()) * 67) + getMoveDuration();
                view.setTranslationY(-this.zzd);
                view.setAlpha(0.0f);
                ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
                viewPropertyAnimatorAnimate.cancel();
                viewPropertyAnimatorAnimate.translationY(0.0f).alpha(1.0f).setDuration(133L).setInterpolator(new b()).setStartDelay(layoutPosition);
                viewPropertyAnimatorAnimate.setListener(new zzae(this, view, e0Var, viewPropertyAnimatorAnimate)).start();
            }
        } catch (Error e10) {
            e = e10;
            zzmx.zzb(e);
            throw e;
        } catch (RuntimeException e11) {
            e = e11;
            zzmx.zzb(e);
            throw e;
        }
    }

    final /* synthetic */ List zzc() {
        return this.zzc;
    }
}