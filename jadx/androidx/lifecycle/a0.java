package androidx.lifecycle;

import androidx.lifecycle.k2;
import kotlin.Metadata;
import x2.a;

/* JADX INFO: compiled from: HasDefaultViewModelProviderFactory.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001R\u0014\u0010\u0005\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\nÀ\u0006\u0001"}, d2 = {"Landroidx/lifecycle/a0;", "", "Landroidx/lifecycle/k2$c;", "getDefaultViewModelProviderFactory", "()Landroidx/lifecycle/k2$c;", "defaultViewModelProviderFactory", "Lx2/a;", "getDefaultViewModelCreationExtras", "()Lx2/a;", "defaultViewModelCreationExtras", "lifecycle-viewmodel_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface a0 {
    @qd.l
    default x2.a getDefaultViewModelCreationExtras() {
        return a.b.f119643c;
    }

    @qd.l
    k2.c getDefaultViewModelProviderFactory();
}