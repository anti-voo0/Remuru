package androidx.activity;

import android.content.res.Resources;
import android.graphics.Color;
import android.os.Build;
import android.view.View;
import android.view.Window;
import androidx.activity.u1;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: EdgeToEdge.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a'\u0010\u0005\u001a\u00020\u0004*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\" \u0010\u000e\u001a\u00020\u00078\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b\b\u0010\t\u0012\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000b\" \u0010\u0012\u001a\u00020\u00078\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b\u000f\u0010\t\u0012\u0004\b\u0011\u0010\r\u001a\u0004\b\u0010\u0010\u000b\"\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u0014¨\u0006\u0016"}, d2 = {"Landroidx/activity/ComponentActivity;", "Landroidx/activity/u1;", "statusBarStyle", "navigationBarStyle", "", "c", "(Landroidx/activity/ComponentActivity;Landroidx/activity/u1;Landroidx/activity/u1;)V", "", "a", "I", "g", "()I", "h", "()V", "DefaultLightScrim", "b", "e", "f", "DefaultDarkScrim", "Landroidx/activity/u0;", "Landroidx/activity/u0;", "Impl", "activity"}, k = 2, mv = {2, 0, 0}, xi = 48)
@JvmName(name = "EdgeToEdge")
@SourceDebugExtension({"SMAP\nEdgeToEdge.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EdgeToEdge.kt\nandroidx/activity/EdgeToEdge\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,366:1\n1#2:367\n*E\n"})
public final class j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f1383a = Color.argb(230, 255, 255, 255);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f1384b = Color.argb(128, 27, 27, 27);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.m
    private static u0 f1385c;

    @JvmOverloads
    @JvmName(name = "enable")
    public static final void a(@qd.l ComponentActivity componentActivity) {
        Intrinsics.p(componentActivity, "<this>");
        d(componentActivity, null, null, 3, null);
    }

    @JvmOverloads
    @JvmName(name = "enable")
    public static final void b(@qd.l ComponentActivity componentActivity, @qd.l u1 statusBarStyle) {
        Intrinsics.p(componentActivity, "<this>");
        Intrinsics.p(statusBarStyle, "statusBarStyle");
        d(componentActivity, statusBarStyle, null, 2, null);
    }

    @JvmOverloads
    @JvmName(name = "enable")
    public static final void c(@qd.l ComponentActivity componentActivity, @qd.l u1 statusBarStyle, @qd.l u1 navigationBarStyle) {
        Intrinsics.p(componentActivity, "<this>");
        Intrinsics.p(statusBarStyle, "statusBarStyle");
        Intrinsics.p(navigationBarStyle, "navigationBarStyle");
        View decorView = componentActivity.getWindow().getDecorView();
        Intrinsics.o(decorView, "getDecorView(...)");
        Function1<Resources, Boolean> function1E = statusBarStyle.e();
        Resources resources = decorView.getResources();
        Intrinsics.o(resources, "getResources(...)");
        boolean zBooleanValue = function1E.invoke(resources).booleanValue();
        Function1<Resources, Boolean> function1E2 = navigationBarStyle.e();
        Resources resources2 = decorView.getResources();
        Intrinsics.o(resources2, "getResources(...)");
        boolean zBooleanValue2 = function1E2.invoke(resources2).booleanValue();
        u0 s0Var = f1385c;
        if (s0Var == null) {
            int i10 = Build.VERSION.SDK_INT;
            s0Var = i10 >= 35 ? new s0() : i10 >= 30 ? new r0() : i10 >= 29 ? new q0() : i10 >= 28 ? new n0() : new l0();
            f1385c = s0Var;
        }
        u0 u0Var = s0Var;
        Window window = componentActivity.getWindow();
        Intrinsics.o(window, "getWindow(...)");
        u0Var.b(statusBarStyle, navigationBarStyle, window, decorView, zBooleanValue, zBooleanValue2);
        Window window2 = componentActivity.getWindow();
        Intrinsics.o(window2, "getWindow(...)");
        u0Var.a(window2);
    }

    public static /* synthetic */ void d(ComponentActivity componentActivity, u1 u1Var, u1 u1Var2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            u1Var = u1.a.f(u1.f1494e, 0, 0, null, 4, null);
        }
        if ((i10 & 2) != 0) {
            u1Var2 = u1.a.f(u1.f1494e, f1383a, f1384b, null, 4, null);
        }
        c(componentActivity, u1Var, u1Var2);
    }

    public static final int e() {
        return f1384b;
    }

    @androidx.annotation.m1
    public static /* synthetic */ void f() {
    }

    public static final int g() {
        return f1383a;
    }

    @androidx.annotation.m1
    public static /* synthetic */ void h() {
    }
}