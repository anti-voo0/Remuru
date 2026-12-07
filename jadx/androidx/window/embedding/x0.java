package androidx.window.embedding;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Intent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: MatcherUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0007\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ!\u0010\r\u001a\u00020\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\f\u001a\u00020\nH\u0000¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\nH\u0000¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\f\u001a\u00020\nH\u0000¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001d\u001a\u00020\u00078\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0011\u0010\u001cR\u0014\u0010\u001f\u001a\u00020\u00048\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0015\u0010\u001e¨\u0006 "}, d2 = {"Landroidx/window/embedding/x0;", "", "<init>", "()V", "", "name", "pattern", "", "e", "(Ljava/lang/String;Ljava/lang/String;)Z", "Landroidx/window/core/a;", "activityComponent", "ruleComponent", "a", "(Landroidx/window/core/a;Landroidx/window/core/a;)Z", "Landroid/app/Activity;", "activity", "b", "(Landroid/app/Activity;Landroidx/window/core/a;)Z", "Landroid/content/Intent;", "intent", "c", "(Landroid/content/Intent;Landroidx/window/core/a;)Z", "packageName", "className", "", "d", "(Ljava/lang/String;Ljava/lang/String;)V", "Z", "sDebugMatchers", "Ljava/lang/String;", "sMatchersTag", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMatcherUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MatcherUtils.kt\nandroidx/window/embedding/MatcherUtils\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,126:1\n1#2:127\n*E\n"})
public final class x0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final boolean f64669b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    public static final String f64670c = "SplitRuleResolution";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final x0 f64668a = new x0();

    private x0() {
    }

    private final boolean e(String str, String str2) {
        if (!StringsKt.n3(str2, "*", false, 2, null)) {
            return false;
        }
        if (Intrinsics.g(str2, "*")) {
            return true;
        }
        if (StringsKt.J3(str2, "*", 0, false, 6, null) != StringsKt.Y3(str2, "*", 0, false, 6, null) || !StringsKt.b2(str2, "*", false, 2, null)) {
            throw new IllegalArgumentException("Name pattern with a wildcard must only contain a single wildcard in the end");
        }
        String strSubstring = str2.substring(0, str2.length() - 1);
        Intrinsics.o(strSubstring, "substring(...)");
        return StringsKt.J2(str, strSubstring, false, 2, null);
    }

    public final boolean a(@qd.m androidx.window.core.a aVar, @qd.l androidx.window.core.a ruleComponent) {
        Intrinsics.p(ruleComponent, "ruleComponent");
        if (aVar == null) {
            return Intrinsics.g(ruleComponent.b(), "*") && Intrinsics.g(ruleComponent.a(), "*");
        }
        if (StringsKt.n3(aVar.toString(), "*", false, 2, null)) {
            throw new IllegalArgumentException("Wildcard can only be part of the rule.");
        }
        return (Intrinsics.g(aVar.b(), ruleComponent.b()) || e(aVar.b(), ruleComponent.b())) && (Intrinsics.g(aVar.a(), ruleComponent.a()) || e(aVar.a(), ruleComponent.a()));
    }

    public final boolean b(@qd.l Activity activity, @qd.l androidx.window.core.a ruleComponent) {
        Intrinsics.p(activity, "activity");
        Intrinsics.p(ruleComponent, "ruleComponent");
        ComponentName componentName = activity.getComponentName();
        Intrinsics.o(componentName, "getComponentName(...)");
        if (a(new androidx.window.core.a(componentName), ruleComponent)) {
            return true;
        }
        Intent intent = activity.getIntent();
        if (intent != null) {
            return f64668a.c(intent, ruleComponent);
        }
        return false;
    }

    public final boolean c(@qd.l Intent intent, @qd.l androidx.window.core.a ruleComponent) {
        String str;
        Intrinsics.p(intent, "intent");
        Intrinsics.p(ruleComponent, "ruleComponent");
        ComponentName component = intent.getComponent();
        if (a(component != null ? new androidx.window.core.a(component) : null, ruleComponent)) {
            return true;
        }
        if (intent.getComponent() == null && (str = intent.getPackage()) != null) {
            return (str.equals(ruleComponent.b()) || e(str, ruleComponent.b())) && Intrinsics.g(ruleComponent.a(), "*");
        }
        return false;
    }

    public final void d(@qd.l String packageName, @qd.l String className) {
        Intrinsics.p(packageName, "packageName");
        Intrinsics.p(className, "className");
        if (packageName.length() <= 0) {
            throw new IllegalArgumentException("Package name must not be empty");
        }
        if (className.length() <= 0) {
            throw new IllegalArgumentException("Activity class name must not be empty");
        }
        if (StringsKt.n3(packageName, "*", false, 2, null) && StringsKt.J3(packageName, "*", 0, false, 6, null) != packageName.length() - 1) {
            throw new IllegalArgumentException("Wildcard in package name is only allowed at the end.");
        }
        if (StringsKt.n3(className, "*", false, 2, null) && StringsKt.J3(className, "*", 0, false, 6, null) != className.length() - 1) {
            throw new IllegalArgumentException("Wildcard in class name is only allowed at the end.");
        }
    }
}