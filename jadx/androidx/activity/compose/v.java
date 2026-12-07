package androidx.activity.compose;

import android.content.Context;
import android.content.ContextWrapper;
import androidx.compose.runtime.g6;
import androidx.compose.runtime.h6;
import androidx.compose.runtime.internal.y0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ActivityResultRegistry.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0086\u0004¢\u0006\u0004\b\u0007\u0010\bR\u001c\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u00048G¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Landroidx/activity/compose/v;", "", "<init>", "()V", "Landroidx/activity/result/n;", "registryOwner", "Landroidx/compose/runtime/h6;", "d", "(Landroidx/activity/result/n;)Landroidx/compose/runtime/h6;", "Landroidx/compose/runtime/g6;", "b", "Landroidx/compose/runtime/g6;", "LocalComposition", "c", "(Landroidx/compose/runtime/h0;I)Landroidx/activity/result/n;", "current", "activity-compose"}, k = 1, mv = {2, 0, 0}, xi = 48)
@y0(parameters = 1)
@SourceDebugExtension({"SMAP\nActivityResultRegistry.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ActivityResultRegistry.kt\nandroidx/activity/compose/LocalActivityResultRegistryOwner\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 ActivityComposeUtils.kt\nandroidx/activity/compose/ActivityComposeUtilsKt\n*L\n1#1,157:1\n75#2:158\n23#3,8:159\n*S KotlinDebug\n*F\n+ 1 ActivityResultRegistry.kt\nandroidx/activity/compose/LocalActivityResultRegistryOwner\n*L\n49#1:158\n49#1:159,8\n*E\n"})
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final v f1352a = new v();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private static final g6<androidx.activity.result.n> f1353b = androidx.compose.runtime.y0.l(null, new u(), 1, null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f1354c = 0;

    private v() {
    }

    public static /* synthetic */ androidx.activity.result.n a() {
        return null;
    }

    private static final androidx.activity.result.n b() {
        return null;
    }

    @qd.m
    @androidx.compose.runtime.q
    @JvmName(name = "getCurrent")
    public final androidx.activity.result.n c(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(1418020823, i10, -1, "androidx.activity.compose.LocalActivityResultRegistryOwner.<get-current> (ActivityResultRegistry.kt:48)");
        }
        androidx.activity.result.n nVar = (androidx.activity.result.n) h0Var.f0(f1353b);
        if (nVar == null) {
            h0Var.N(1213380307);
            Object baseContext = (Context) h0Var.f0(AndroidCompositionLocals_androidKt.c());
            while (true) {
                if (!(baseContext instanceof ContextWrapper)) {
                    baseContext = null;
                    break;
                }
                if (baseContext instanceof androidx.activity.result.n) {
                    break;
                }
                baseContext = ((ContextWrapper) baseContext).getBaseContext();
            }
            nVar = (androidx.activity.result.n) baseContext;
        } else {
            h0Var.N(1213379439);
        }
        h0Var.J();
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return nVar;
    }

    @qd.l
    public final h6<androidx.activity.result.n> d(@qd.l androidx.activity.result.n nVar) {
        return f1353b.e(nVar);
    }
}