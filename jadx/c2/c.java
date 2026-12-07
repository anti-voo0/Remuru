package c2;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Looper;
import android.view.ViewGroup;
import androidx.annotation.c1;
import androidx.annotation.m1;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.strictmode.FragmentReuseViolation;
import androidx.fragment.app.strictmode.FragmentTagUsageViolation;
import androidx.fragment.app.strictmode.GetRetainInstanceUsageViolation;
import androidx.fragment.app.strictmode.GetTargetFragmentRequestCodeUsageViolation;
import androidx.fragment.app.strictmode.GetTargetFragmentUsageViolation;
import androidx.fragment.app.strictmode.SetRetainInstanceUsageViolation;
import androidx.fragment.app.strictmode.SetTargetFragmentUsageViolation;
import androidx.fragment.app.strictmode.SetUserVisibleHintViolation;
import androidx.fragment.app.strictmode.Violation;
import androidx.fragment.app.strictmode.WrongFragmentContainerViolation;
import androidx.fragment.app.strictmode.WrongNestedHierarchyViolation;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptySet;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: FragmentStrictMode.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000f\bÆ\u0002\u0018\u00002\u00020\u0001:\u0003?69B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0007¢\u0006\u0004\b\u0010\u0010\u0011J'\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0013H\u0007¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0019\u0010\u0018J\u001f\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u001aH\u0007¢\u0006\u0004\b\u001c\u0010\u001dJ'\u0010!\u001a\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u0013H\u0007¢\u0006\u0004\b!\u0010\u0016J\u0017\u0010\"\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\"\u0010\u0018J\u0017\u0010#\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b#\u0010\u0018J\u001f\u0010$\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b$\u0010\u0011J\u0017\u0010'\u001a\u00020\u000b2\u0006\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\b'\u0010(J7\u0010-\u001a\u00020\u001a2\u0006\u0010)\u001a\u00020\u00062\u000e\u0010+\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040*2\u000e\u0010,\u001a\n\u0012\u0006\b\u0001\u0012\u00020%0*H\u0002¢\u0006\u0004\b-\u0010.J\u001f\u0010/\u001a\u00020\u000b2\u0006\u0010)\u001a\u00020\u00062\u0006\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\b/\u00100J\u001f\u00103\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u00102\u001a\u000201H\u0002¢\u0006\u0004\b3\u00104J\u0017\u00105\u001a\u00020\u000b2\u0006\u0010&\u001a\u00020%H\u0007¢\u0006\u0004\b5\u0010(R\u0014\u00108\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b6\u00107R\"\u0010>\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b9\u0010;\"\u0004\b<\u0010=¨\u0006@"}, d2 = {"Lc2/c;", "", "<init>", "()V", "Landroidx/fragment/app/Fragment;", "fragment", "Lc2/c$c;", "d", "(Landroidx/fragment/app/Fragment;)Lc2/c$c;", "", "previousFragmentId", "", "i", "(Landroidx/fragment/app/Fragment;Ljava/lang/String;)V", "Landroid/view/ViewGroup;", "container", "j", "(Landroidx/fragment/app/Fragment;Landroid/view/ViewGroup;)V", "expectedParentFragment", "", "containerId", "s", "(Landroidx/fragment/app/Fragment;Landroidx/fragment/app/Fragment;I)V", "o", "(Landroidx/fragment/app/Fragment;)V", "k", "", "isVisibleToUser", "q", "(Landroidx/fragment/app/Fragment;Z)V", "violatingFragment", "targetFragment", "requestCode", "p", "m", "l", "r", "Landroidx/fragment/app/strictmode/Violation;", "violation", "h", "(Landroidx/fragment/app/strictmode/Violation;)V", "policy", "Ljava/lang/Class;", "fragmentClass", "violationClass", "v", "(Lc2/c$c;Ljava/lang/Class;Ljava/lang/Class;)Z", "e", "(Lc2/c$c;Landroidx/fragment/app/strictmode/Violation;)V", "Ljava/lang/Runnable;", "runnable", "t", "(Landroidx/fragment/app/Fragment;Ljava/lang/Runnable;)V", "n", "b", "Ljava/lang/String;", "TAG", "c", "Lc2/c$c;", "()Lc2/c$c;", "u", "(Lc2/c$c;)V", "defaultPolicy", "a", "fragment_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @l
    private static final String f68556b = "FragmentStrictMode";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    public static final c f68555a = new c();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @l
    private static C0681c f68557c = C0681c.f68559e;

    /* JADX INFO: compiled from: FragmentStrictMode.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lc2/c$a;", "", "<init>", "(Ljava/lang/String;I)V", "PENALTY_LOG", "PENALTY_DEATH", "DETECT_FRAGMENT_REUSE", "DETECT_FRAGMENT_TAG_USAGE", "DETECT_WRONG_NESTED_HIERARCHY", "DETECT_RETAIN_INSTANCE_USAGE", "DETECT_SET_USER_VISIBLE_HINT", "DETECT_TARGET_FRAGMENT_USAGE", "DETECT_WRONG_FRAGMENT_CONTAINER", "fragment_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public enum a {
        PENALTY_LOG,
        PENALTY_DEATH,
        DETECT_FRAGMENT_REUSE,
        DETECT_FRAGMENT_TAG_USAGE,
        DETECT_WRONG_NESTED_HIERARCHY,
        DETECT_RETAIN_INSTANCE_USAGE,
        DETECT_SET_USER_VISIBLE_HINT,
        DETECT_TARGET_FRAGMENT_USAGE,
        DETECT_WRONG_FRAGMENT_CONTAINER
    }

    /* JADX INFO: compiled from: FragmentStrictMode.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0007À\u0006\u0001"}, d2 = {"Lc2/c$b;", "", "Landroidx/fragment/app/strictmode/Violation;", "violation", "", "a", "(Landroidx/fragment/app/strictmode/Violation;)V", "fragment_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public interface b {
        void a(@l Violation violation);
    }

    /* JADX INFO: renamed from: c2.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: FragmentStrictMode.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u0000 \u00192\u00020\u0001:\u0002\u000f\u0012BC\b\u0000\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012 \u0010\f\u001a\u001c\u0012\u0004\u0012\u00020\b\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u000b0\n0\t0\u0007¢\u0006\u0004\b\r\u0010\u000eR \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0011R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R4\u0010\u0018\u001a\u001c\u0012\u0004\u0012\u00020\b\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u000b0\n0\u00020\u00078\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u001a"}, d2 = {"Lc2/c$c;", "", "", "Lc2/c$a;", "flags", "Lc2/c$b;", "listener", "", "", "", "Ljava/lang/Class;", "Landroidx/fragment/app/strictmode/Violation;", "allowedViolations", "<init>", "(Ljava/util/Set;Lc2/c$b;Ljava/util/Map;)V", "a", "Ljava/util/Set;", "()Ljava/util/Set;", "b", "Lc2/c$b;", "()Lc2/c$b;", "c", "Ljava/util/Map;", "()Ljava/util/Map;", "mAllowedViolations", "d", "fragment_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class C0681c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @l
        public static final b f68558d = new b();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @l
        @JvmField
        public static final C0681c f68559e = new C0681c(EmptySet.f107857a, null, MapsKt.z());

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @l
        private final Set<a> f68560a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @m
        private final b f68561b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @l
        private final Map<String, Set<Class<? extends Violation>>> f68562c;

        /* JADX INFO: renamed from: c2.c$c$a */
        /* JADX INFO: compiled from: FragmentStrictMode.kt */
        @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0004\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0006\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0006\u0010\u0005J\u0017\u0010\t\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u000b\u0010\u0005J\u000f\u0010\f\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\f\u0010\u0005J\u000f\u0010\r\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\r\u0010\u0005J\u000f\u0010\u000e\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u000e\u0010\u0005J\u000f\u0010\u000f\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u000f\u0010\u0005J\u000f\u0010\u0010\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0010\u0010\u0005J\u000f\u0010\u0011\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0011\u0010\u0005J/\u0010\u0017\u001a\u00020\u00002\u000e\u0010\u0014\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00130\u00122\u000e\u0010\u0016\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00150\u0012H\u0007¢\u0006\u0004\b\u0017\u0010\u0018J'\u0010\u001a\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u00192\u000e\u0010\u0016\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00150\u0012H\u0007¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001d\u0010\u001eR\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020 0\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010!R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010#R.\u0010&\u001a\u001c\u0012\u0004\u0012\u00020\u0019\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00150\u00120\u001f0$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010%¨\u0006'"}, d2 = {"Lc2/c$c$a;", "", "<init>", "()V", "m", "()Lc2/c$c$a;", "k", "Lc2/c$b;", "listener", "l", "(Lc2/c$b;)Lc2/c$c$a;", "d", "e", "j", "f", "g", "h", "i", "Ljava/lang/Class;", "Landroidx/fragment/app/Fragment;", "fragmentClass", "Landroidx/fragment/app/strictmode/Violation;", "violationClass", "a", "(Ljava/lang/Class;Ljava/lang/Class;)Lc2/c$c$a;", "", "b", "(Ljava/lang/String;Ljava/lang/Class;)Lc2/c$c$a;", "Lc2/c$c;", "c", "()Lc2/c$c;", "", "Lc2/c$a;", "Ljava/util/Set;", "flags", "Lc2/c$b;", "", "Ljava/util/Map;", "mAllowedViolations", "fragment_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public static final class a {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            @m
            private b f68564b;

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            @l
            private final Set<a> f68563a = new LinkedHashSet();

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            @l
            private final Map<String, Set<Class<? extends Violation>>> f68565c = new LinkedHashMap();

            @l
            @SuppressLint({"BuilderSetStyle"})
            public final a a(@l Class<? extends Fragment> fragmentClass, @l Class<? extends Violation> violationClass) {
                Intrinsics.p(fragmentClass, "fragmentClass");
                Intrinsics.p(violationClass, "violationClass");
                b(fragmentClass.getName(), violationClass);
                return this;
            }

            @l
            @SuppressLint({"BuilderSetStyle"})
            public final a b(@l String fragmentClass, @l Class<? extends Violation> violationClass) {
                Intrinsics.p(fragmentClass, "fragmentClass");
                Intrinsics.p(violationClass, "violationClass");
                Set<Class<? extends Violation>> linkedHashSet = this.f68565c.get(fragmentClass);
                if (linkedHashSet == null) {
                    linkedHashSet = new LinkedHashSet<>();
                }
                linkedHashSet.add(violationClass);
                this.f68565c.put(fragmentClass, linkedHashSet);
                return this;
            }

            @l
            public final C0681c c() {
                if (this.f68564b == null && !this.f68563a.contains(a.PENALTY_DEATH)) {
                    m();
                }
                return new C0681c(this.f68563a, this.f68564b, this.f68565c);
            }

            @l
            @SuppressLint({"BuilderSetStyle"})
            public final a d() {
                this.f68563a.add(a.DETECT_FRAGMENT_REUSE);
                return this;
            }

            @l
            @SuppressLint({"BuilderSetStyle"})
            public final a e() {
                this.f68563a.add(a.DETECT_FRAGMENT_TAG_USAGE);
                return this;
            }

            @l
            @SuppressLint({"BuilderSetStyle"})
            public final a f() {
                this.f68563a.add(a.DETECT_RETAIN_INSTANCE_USAGE);
                return this;
            }

            @l
            @SuppressLint({"BuilderSetStyle"})
            public final a g() {
                this.f68563a.add(a.DETECT_SET_USER_VISIBLE_HINT);
                return this;
            }

            @l
            @SuppressLint({"BuilderSetStyle"})
            public final a h() {
                this.f68563a.add(a.DETECT_TARGET_FRAGMENT_USAGE);
                return this;
            }

            @l
            @SuppressLint({"BuilderSetStyle"})
            public final a i() {
                this.f68563a.add(a.DETECT_WRONG_FRAGMENT_CONTAINER);
                return this;
            }

            @l
            @SuppressLint({"BuilderSetStyle"})
            public final a j() {
                this.f68563a.add(a.DETECT_WRONG_NESTED_HIERARCHY);
                return this;
            }

            @l
            @SuppressLint({"BuilderSetStyle"})
            public final a k() {
                this.f68563a.add(a.PENALTY_DEATH);
                return this;
            }

            @l
            @SuppressLint({"BuilderSetStyle"})
            public final a l(@l b listener) {
                Intrinsics.p(listener, "listener");
                this.f68564b = listener;
                return this;
            }

            @l
            @SuppressLint({"BuilderSetStyle"})
            public final a m() {
                this.f68563a.add(a.PENALTY_LOG);
                return this;
            }
        }

        /* JADX INFO: renamed from: c2.c$c$b */
        /* JADX INFO: compiled from: FragmentStrictMode.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lc2/c$c$b;", "", "<init>", "()V", "Lc2/c$c;", "LAX", "Lc2/c$c;", "fragment_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public static final class b {
            private b() {
            }

            public b(DefaultConstructorMarker defaultConstructorMarker) {
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public C0681c(@l Set<? extends a> flags, @m b bVar, @l Map<String, ? extends Set<Class<? extends Violation>>> allowedViolations) {
            Intrinsics.p(flags, "flags");
            Intrinsics.p(allowedViolations, "allowedViolations");
            this.f68560a = flags;
            this.f68561b = bVar;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<String, ? extends Set<Class<? extends Violation>>> entry : allowedViolations.entrySet()) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
            this.f68562c = linkedHashMap;
        }

        @l
        public final Set<a> a() {
            return this.f68560a;
        }

        @m
        public final b b() {
            return this.f68561b;
        }

        @l
        public final Map<String, Set<Class<? extends Violation>>> c() {
            return this.f68562c;
        }
    }

    private c() {
    }

    public static /* synthetic */ void a(String str, Violation violation) {
        g(str, violation);
        throw null;
    }

    private final C0681c d(Fragment fragment) {
        while (fragment != null) {
            if (fragment.isAdded()) {
                FragmentManager parentFragmentManager = fragment.getParentFragmentManager();
                Intrinsics.o(parentFragmentManager, "declaringFragment.parentFragmentManager");
                if (parentFragmentManager.U0() != null) {
                    C0681c c0681cU0 = parentFragmentManager.U0();
                    Intrinsics.m(c0681cU0);
                    return c0681cU0;
                }
            }
            fragment = fragment.getParentFragment();
        }
        return f68557c;
    }

    private final void e(final C0681c c0681c, final Violation violation) {
        Fragment fragmentA = violation.a();
        final String name = fragmentA.getClass().getName();
        c0681c.a().contains(a.PENALTY_LOG);
        if (c0681c.b() != null) {
            t(fragmentA, new Runnable() { // from class: c2.a
                @Override // java.lang.Runnable
                public final void run() {
                    c.f(c0681c, violation);
                }
            });
        }
        if (c0681c.a().contains(a.PENALTY_DEATH)) {
            t(fragmentA, new Runnable() { // from class: c2.b
                @Override // java.lang.Runnable
                public final void run() {
                    c.a(name, violation);
                    throw null;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(C0681c policy, Violation violation) {
        Intrinsics.p(policy, "$policy");
        Intrinsics.p(violation, "$violation");
        policy.b().a(violation);
    }

    private static final void g(String str, Violation violation) {
        Intrinsics.p(violation, "$violation");
        throw violation;
    }

    private final void h(Violation violation) {
        if (FragmentManager.b1(3)) {
            violation.a().getClass();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JvmStatic
    @c1({c1.a.LIBRARY})
    public static final void i(@l Fragment fragment, @l String previousFragmentId) {
        Intrinsics.p(fragment, "fragment");
        Intrinsics.p(previousFragmentId, "previousFragmentId");
        FragmentReuseViolation fragmentReuseViolation = new FragmentReuseViolation(fragment, previousFragmentId);
        c cVar = f68555a;
        cVar.h(fragmentReuseViolation);
        C0681c c0681cD = cVar.d(fragment);
        if (c0681cD.a().contains(a.DETECT_FRAGMENT_REUSE) && cVar.v(c0681cD, fragment.getClass(), fragmentReuseViolation.getClass())) {
            cVar.e(c0681cD, fragmentReuseViolation);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JvmStatic
    @c1({c1.a.LIBRARY})
    public static final void j(@l Fragment fragment, @m ViewGroup viewGroup) {
        Intrinsics.p(fragment, "fragment");
        FragmentTagUsageViolation fragmentTagUsageViolation = new FragmentTagUsageViolation(fragment, viewGroup);
        c cVar = f68555a;
        cVar.h(fragmentTagUsageViolation);
        C0681c c0681cD = cVar.d(fragment);
        if (c0681cD.a().contains(a.DETECT_FRAGMENT_TAG_USAGE) && cVar.v(c0681cD, fragment.getClass(), fragmentTagUsageViolation.getClass())) {
            cVar.e(c0681cD, fragmentTagUsageViolation);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JvmStatic
    @c1({c1.a.LIBRARY})
    public static final void k(@l Fragment fragment) {
        Intrinsics.p(fragment, "fragment");
        GetRetainInstanceUsageViolation getRetainInstanceUsageViolation = new GetRetainInstanceUsageViolation(fragment);
        c cVar = f68555a;
        cVar.h(getRetainInstanceUsageViolation);
        C0681c c0681cD = cVar.d(fragment);
        if (c0681cD.a().contains(a.DETECT_RETAIN_INSTANCE_USAGE) && cVar.v(c0681cD, fragment.getClass(), getRetainInstanceUsageViolation.getClass())) {
            cVar.e(c0681cD, getRetainInstanceUsageViolation);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JvmStatic
    @c1({c1.a.LIBRARY})
    public static final void l(@l Fragment fragment) {
        Intrinsics.p(fragment, "fragment");
        GetTargetFragmentRequestCodeUsageViolation getTargetFragmentRequestCodeUsageViolation = new GetTargetFragmentRequestCodeUsageViolation(fragment);
        c cVar = f68555a;
        cVar.h(getTargetFragmentRequestCodeUsageViolation);
        C0681c c0681cD = cVar.d(fragment);
        if (c0681cD.a().contains(a.DETECT_TARGET_FRAGMENT_USAGE) && cVar.v(c0681cD, fragment.getClass(), getTargetFragmentRequestCodeUsageViolation.getClass())) {
            cVar.e(c0681cD, getTargetFragmentRequestCodeUsageViolation);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JvmStatic
    @c1({c1.a.LIBRARY})
    public static final void m(@l Fragment fragment) {
        Intrinsics.p(fragment, "fragment");
        GetTargetFragmentUsageViolation getTargetFragmentUsageViolation = new GetTargetFragmentUsageViolation(fragment);
        c cVar = f68555a;
        cVar.h(getTargetFragmentUsageViolation);
        C0681c c0681cD = cVar.d(fragment);
        if (c0681cD.a().contains(a.DETECT_TARGET_FRAGMENT_USAGE) && cVar.v(c0681cD, fragment.getClass(), getTargetFragmentUsageViolation.getClass())) {
            cVar.e(c0681cD, getTargetFragmentUsageViolation);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JvmStatic
    @c1({c1.a.LIBRARY})
    public static final void o(@l Fragment fragment) {
        Intrinsics.p(fragment, "fragment");
        SetRetainInstanceUsageViolation setRetainInstanceUsageViolation = new SetRetainInstanceUsageViolation(fragment);
        c cVar = f68555a;
        cVar.h(setRetainInstanceUsageViolation);
        C0681c c0681cD = cVar.d(fragment);
        if (c0681cD.a().contains(a.DETECT_RETAIN_INSTANCE_USAGE) && cVar.v(c0681cD, fragment.getClass(), setRetainInstanceUsageViolation.getClass())) {
            cVar.e(c0681cD, setRetainInstanceUsageViolation);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JvmStatic
    @c1({c1.a.LIBRARY})
    public static final void p(@l Fragment violatingFragment, @l Fragment targetFragment, int i10) {
        Intrinsics.p(violatingFragment, "violatingFragment");
        Intrinsics.p(targetFragment, "targetFragment");
        SetTargetFragmentUsageViolation setTargetFragmentUsageViolation = new SetTargetFragmentUsageViolation(violatingFragment, targetFragment, i10);
        c cVar = f68555a;
        cVar.h(setTargetFragmentUsageViolation);
        C0681c c0681cD = cVar.d(violatingFragment);
        if (c0681cD.a().contains(a.DETECT_TARGET_FRAGMENT_USAGE) && cVar.v(c0681cD, violatingFragment.getClass(), setTargetFragmentUsageViolation.getClass())) {
            cVar.e(c0681cD, setTargetFragmentUsageViolation);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JvmStatic
    @c1({c1.a.LIBRARY})
    public static final void q(@l Fragment fragment, boolean z10) {
        Intrinsics.p(fragment, "fragment");
        SetUserVisibleHintViolation setUserVisibleHintViolation = new SetUserVisibleHintViolation(fragment, z10);
        c cVar = f68555a;
        cVar.h(setUserVisibleHintViolation);
        C0681c c0681cD = cVar.d(fragment);
        if (c0681cD.a().contains(a.DETECT_SET_USER_VISIBLE_HINT) && cVar.v(c0681cD, fragment.getClass(), setUserVisibleHintViolation.getClass())) {
            cVar.e(c0681cD, setUserVisibleHintViolation);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JvmStatic
    @c1({c1.a.LIBRARY})
    public static final void r(@l Fragment fragment, @l ViewGroup container) {
        Intrinsics.p(fragment, "fragment");
        Intrinsics.p(container, "container");
        WrongFragmentContainerViolation wrongFragmentContainerViolation = new WrongFragmentContainerViolation(fragment, container);
        c cVar = f68555a;
        cVar.h(wrongFragmentContainerViolation);
        C0681c c0681cD = cVar.d(fragment);
        if (c0681cD.a().contains(a.DETECT_WRONG_FRAGMENT_CONTAINER) && cVar.v(c0681cD, fragment.getClass(), wrongFragmentContainerViolation.getClass())) {
            cVar.e(c0681cD, wrongFragmentContainerViolation);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JvmStatic
    @c1({c1.a.LIBRARY})
    public static final void s(@l Fragment fragment, @l Fragment expectedParentFragment, int i10) {
        Intrinsics.p(fragment, "fragment");
        Intrinsics.p(expectedParentFragment, "expectedParentFragment");
        WrongNestedHierarchyViolation wrongNestedHierarchyViolation = new WrongNestedHierarchyViolation(fragment, expectedParentFragment, i10);
        c cVar = f68555a;
        cVar.h(wrongNestedHierarchyViolation);
        C0681c c0681cD = cVar.d(fragment);
        if (c0681cD.a().contains(a.DETECT_WRONG_NESTED_HIERARCHY) && cVar.v(c0681cD, fragment.getClass(), wrongNestedHierarchyViolation.getClass())) {
            cVar.e(c0681cD, wrongNestedHierarchyViolation);
        }
    }

    private final void t(Fragment fragment, Runnable runnable) {
        if (!fragment.isAdded()) {
            runnable.run();
            return;
        }
        Handler handlerH = fragment.getParentFragmentManager().O0().h();
        if (Intrinsics.g(handlerH.getLooper(), Looper.myLooper())) {
            runnable.run();
        } else {
            handlerH.post(runnable);
        }
    }

    private final boolean v(C0681c c0681c, Class<? extends Fragment> cls, Class<? extends Violation> cls2) {
        Set<Class<? extends Violation>> set = c0681c.c().get(cls.getName());
        if (set == null) {
            return true;
        }
        if (Intrinsics.g(cls2.getSuperclass(), Violation.class) || !CollectionsKt.a2(set, cls2.getSuperclass())) {
            return !set.contains(cls2);
        }
        return false;
    }

    @l
    public final C0681c c() {
        return f68557c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @m1
    public final void n(@l Violation violation) {
        Intrinsics.p(violation, "violation");
        h(violation);
        Fragment fragmentA = violation.a();
        C0681c c0681cD = d(fragmentA);
        if (v(c0681cD, fragmentA.getClass(), violation.getClass())) {
            e(c0681cD, violation);
        }
    }

    public final void u(@l C0681c c0681c) {
        Intrinsics.p(c0681c, "<set-?>");
        f68557c = c0681c;
    }
}