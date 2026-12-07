package androidx.camera.lifecycle;

import android.content.Context;
import androidx.camera.lifecycle.j;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import qd.m;

/* JADX INFO: compiled from: ProcessCameraProviderExt.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001c\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0086@¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Landroidx/camera/lifecycle/j$a;", "Landroid/content/Context;", "context", "Landroidx/camera/lifecycle/j;", "a", "(Landroidx/camera/lifecycle/j$a;Landroid/content/Context;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "camera-lifecycle_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class k {
    @m
    public static final Object a(@qd.l j.a aVar, @qd.l Context context, @qd.l Continuation<? super j> continuation) {
        return androidx.concurrent.futures.f.b(aVar.c(context), continuation);
    }
}