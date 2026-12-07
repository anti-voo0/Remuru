package androidx.navigation;

import android.os.Bundle;
import android.view.View;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class n3 implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f59233a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Bundle f59234b;

    public /* synthetic */ n3(int i10, Bundle bundle) {
        this.f59233a = i10;
        this.f59234b = bundle;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        q3.i(this.f59233a, this.f59234b, view);
    }
}