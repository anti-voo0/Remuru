package androidx.core.app;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.ActivityOptions;
import android.app.PendingIntent;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.util.Pair;
import android.view.View;
import androidx.annotation.c1;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: compiled from: ActivityOptionsCompat.java */
/* JADX INFO: loaded from: classes2.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f42203a = "android.activity.usage_time";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f42204b = "android.usage_time_packages";

    /* JADX INFO: compiled from: ActivityOptionsCompat.java */
    private static class a extends g {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final ActivityOptions f42205c;

        a(ActivityOptions activityOptions) {
            this.f42205c = activityOptions;
        }

        @Override // androidx.core.app.g
        public Rect a() {
            return this.f42205c.getLaunchBounds();
        }

        @Override // androidx.core.app.g
        public int b() {
            return this.f42205c.getLaunchDisplayId();
        }

        @Override // androidx.core.app.g
        public void k(PendingIntent pendingIntent) {
            this.f42205c.requestUsageTimeReport(pendingIntent);
        }

        @Override // androidx.core.app.g
        public g l(Rect rect) {
            return new a(this.f42205c.setLaunchBounds(rect));
        }

        @Override // androidx.core.app.g
        public g m(int i10) {
            this.f42205c.setLaunchDisplayId(i10);
            return this;
        }

        @Override // androidx.core.app.g
        @SuppressLint({"WrongConstant"})
        public g n(int i10) {
            int i11 = Build.VERSION.SDK_INT;
            if (i11 >= 34) {
                this.f42205c.setPendingIntentBackgroundActivityStartMode(i10);
                return this;
            }
            if (i11 >= 33) {
                this.f42205c.setPendingIntentBackgroundActivityLaunchAllowed(i10 != 2);
            }
            return this;
        }

        @Override // androidx.core.app.g
        public g o(boolean z10) {
            return Build.VERSION.SDK_INT < 34 ? this : new a(this.f42205c.setShareIdentityEnabled(z10));
        }

        @Override // androidx.core.app.g
        public Bundle p() {
            return this.f42205c.toBundle();
        }

        @Override // androidx.core.app.g
        public void q(g gVar) {
            if (gVar instanceof a) {
                this.f42205c.update(((a) gVar).f42205c);
            }
        }
    }

    /* JADX INFO: compiled from: ActivityOptionsCompat.java */
    @c1({c1.a.LIBRARY})
    @Retention(RetentionPolicy.SOURCE)
    public @interface b {
    }

    protected g() {
    }

    public static g c() {
        return new a(ActivityOptions.makeBasic());
    }

    public static g d(View view, int i10, int i11, int i12, int i13) {
        return new a(ActivityOptions.makeClipRevealAnimation(view, i10, i11, i12, i13));
    }

    public static g e(Context context, int i10, int i11) {
        return new a(ActivityOptions.makeCustomAnimation(context, i10, i11));
    }

    public static g f(View view, int i10, int i11, int i12, int i13) {
        return new a(ActivityOptions.makeScaleUpAnimation(view, i10, i11, i12, i13));
    }

    public static g g(Activity activity, View view, String str) {
        return new a(ActivityOptions.makeSceneTransitionAnimation(activity, view, str));
    }

    public static g h(Activity activity, androidx.core.util.p<View, String>... pVarArr) {
        Pair[] pairArr;
        if (pVarArr != null) {
            pairArr = new Pair[pVarArr.length];
            for (int i10 = 0; i10 < pVarArr.length; i10++) {
                androidx.core.util.p<View, String> pVar = pVarArr[i10];
                pairArr[i10] = Pair.create(pVar.f43661a, pVar.f43662b);
            }
        } else {
            pairArr = null;
        }
        return new a(ActivityOptions.makeSceneTransitionAnimation(activity, pairArr));
    }

    public static g i() {
        return new a(ActivityOptions.makeTaskLaunchBehind());
    }

    public static g j(View view, Bitmap bitmap, int i10, int i11) {
        return new a(ActivityOptions.makeThumbnailScaleUpAnimation(view, bitmap, i10, i11));
    }

    public Rect a() {
        return null;
    }

    public int b() {
        return -1;
    }

    public void k(PendingIntent pendingIntent) {
    }

    public g l(Rect rect) {
        return this;
    }

    public g m(int i10) {
        return this;
    }

    public g n(int i10) {
        return this;
    }

    public g o(boolean z10) {
        return this;
    }

    public Bundle p() {
        return null;
    }

    public void q(g gVar) {
    }
}