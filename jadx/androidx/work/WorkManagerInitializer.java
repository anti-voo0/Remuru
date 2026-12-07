package androidx.work;

import android.content.Context;
import androidx.work.c;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class WorkManagerInitializer implements androidx.startup.b<a1> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f64873a = d0.i("WrkMgrInitializer");

    @Override // androidx.startup.b
    @androidx.annotation.o0
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a1 a(@androidx.annotation.o0 Context context) {
        d0.e().getClass();
        a1.F(context, new c(new c.a()));
        return a1.f64895a.b(context);
    }

    @Override // androidx.startup.b
    @androidx.annotation.o0
    public List<Class<? extends androidx.startup.b<?>>> dependencies() {
        return Collections.EMPTY_LIST;
    }
}