package androidx.activity.result;

import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.l0;
import androidx.lifecycle.d0;
import androidx.lifecycle.j0;
import androidx.lifecycle.o0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.random.Random;
import kotlin.sequences.SequencesKt;

/* JADX INFO: compiled from: ActivityResultRegistry.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\b\b&\u0018\u0000 \u000e2\u00020\u0001:\u00037=:B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J?\u0010\u000e\u001a\u00020\r\"\u0004\b\u0000\u0010\u00042\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\t2\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0015\u0010\u0016JI\u0010\u001e\u001a\u00020\r\"\u0004\b\u0000\u0010\u0017\"\u0004\b\u0001\u0010\u00042\u0006\u0010\u0018\u001a\u00020\u00072\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00192\u0006\u0010\u001b\u001a\u00028\u00002\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH'¢\u0006\u0004\b\u001e\u0010\u001fJQ\u0010%\u001a\b\u0012\u0004\u0012\u00028\u00000$\"\u0004\b\u0000\u0010\u0017\"\u0004\b\u0001\u0010\u00042\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010!\u001a\u00020 2\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00192\f\u0010#\u001a\b\u0012\u0004\u0012\u00028\u00010\"¢\u0006\u0004\b%\u0010&JI\u0010'\u001a\b\u0012\u0004\u0012\u00028\u00000$\"\u0004\b\u0000\u0010\u0017\"\u0004\b\u0001\u0010\u00042\u0006\u0010\u0006\u001a\u00020\u00052\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00192\f\u0010#\u001a\b\u0012\u0004\u0012\u00028\u00010\"¢\u0006\u0004\b'\u0010(J\u0017\u0010)\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u0005H\u0001¢\u0006\u0004\b)\u0010\u0011J\u0015\u0010,\u001a\u00020\r2\u0006\u0010+\u001a\u00020*¢\u0006\u0004\b,\u0010-J\u0017\u0010/\u001a\u00020\r2\b\u0010.\u001a\u0004\u0018\u00010*¢\u0006\u0004\b/\u0010-J)\u00101\u001a\u0002002\u0006\u0010\u0018\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0007¢\u0006\u0004\b1\u00102J%\u00104\u001a\u000200\"\u0004\b\u0000\u0010\u00042\u0006\u0010\u0018\u001a\u00020\u00072\u0006\u00103\u001a\u00028\u0000H\u0007¢\u0006\u0004\b4\u00105R \u00109\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0005068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R \u0010;\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0007068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u00108R \u0010>\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020<068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u00108R\u001a\u0010B\u001a\b\u0012\u0004\u0012\u00020\u00050?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010AR$\u0010C\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000b068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u00108R\"\u0010D\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0001068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00108R\u0014\u0010F\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u0010E¨\u0006G"}, d2 = {"Landroidx/activity/result/m;", "", "<init>", "()V", "O", "", "key", "", "resultCode", "Landroid/content/Intent;", "data", "Landroidx/activity/result/m$a;", "callbackAndContract", "", "h", "(Ljava/lang/String;ILandroid/content/Intent;Landroidx/activity/result/m$a;)V", "q", "(Ljava/lang/String;)V", "i", "()I", "rc", "e", "(ILjava/lang/String;)V", "I", "requestCode", "Lb/a;", "contract", "input", "Landroidx/core/app/g;", "options", "k", "(ILb/a;Ljava/lang/Object;Landroidx/core/app/g;)V", "Landroidx/lifecycle/o0;", "lifecycleOwner", "Landroidx/activity/result/a;", "callback", "Landroidx/activity/result/i;", "n", "(Ljava/lang/String;Landroidx/lifecycle/o0;Lb/a;Landroidx/activity/result/a;)Landroidx/activity/result/i;", "o", "(Ljava/lang/String;Lb/a;Landroidx/activity/result/a;)Landroidx/activity/result/i;", "r", "Landroid/os/Bundle;", "outState", "m", "(Landroid/os/Bundle;)V", "savedInstanceState", "l", "", "f", "(IILandroid/content/Intent;)Z", "result", "g", "(ILjava/lang/Object;)Z", "", "a", "Ljava/util/Map;", "rcToKey", "b", "keyToRc", "Landroidx/activity/result/m$c;", "c", "keyToLifecycleContainers", "", "d", "Ljava/util/List;", "launchedKeys", "keyToCallback", "parsedPendingResults", "Landroid/os/Bundle;", "pendingResults", "activity"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nActivityResultRegistry.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ActivityResultRegistry.kt\nandroidx/activity/result/ActivityResultRegistry\n+ 2 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n*L\n1#1,422:1\n127#2,2:423\n*S KotlinDebug\n*F\n+ 1 ActivityResultRegistry.kt\nandroidx/activity/result/ActivityResultRegistry\n*L\n380#1:423,2\n*E\n"})
public abstract class m {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final int f1459n = 65536;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final Map<Integer, String> f1460a = new LinkedHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final Map<String, Integer> f1461b = new LinkedHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final Map<String, c> f1462c = new LinkedHashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final List<String> f1463d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final transient Map<String, a<?>> f1464e = new LinkedHashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final Map<String, Object> f1465f = new LinkedHashMap();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private final Bundle f1466g = new Bundle();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private static final String f1454i = "KEY_COMPONENT_ACTIVITY_REGISTERED_RCS";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.l
    private static final String f1455j = "KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.l
    private static final String f1456k = "KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.l
    private static final String f1457l = "KEY_COMPONENT_ACTIVITY_PENDING_RESULT";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @qd.l
    private static final String f1458m = "ActivityResultRegistry";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private static final b f1453h = new b();

    /* JADX INFO: compiled from: ActivityResultRegistry.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B'\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0010\u0010\u0006\u001a\f\u0012\u0002\b\u0003\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0004\b\u0007\u0010\bR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\t\u0010\u000bR!\u0010\u0006\u001a\f\u0012\u0002\b\u0003\u0012\u0004\u0012\u00028\u00000\u00058\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u000e¨\u0006\u000f"}, d2 = {"Landroidx/activity/result/m$a;", "O", "", "Landroidx/activity/result/a;", "callback", "Lb/a;", "contract", "<init>", "(Landroidx/activity/result/a;Lb/a;)V", "a", "Landroidx/activity/result/a;", "()Landroidx/activity/result/a;", "b", "Lb/a;", "()Lb/a;", "activity"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class a<O> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final androidx.activity.result.a<O> f1467a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        private final b.a<?, O> f1468b;

        public a(@qd.l androidx.activity.result.a<O> callback, @qd.l b.a<?, O> contract) {
            Intrinsics.p(callback, "callback");
            Intrinsics.p(contract, "contract");
            this.f1467a = callback;
            this.f1468b = contract;
        }

        @qd.l
        public final androidx.activity.result.a<O> a() {
            return this.f1467a;
        }

        @qd.l
        public final b.a<?, O> b() {
            return this.f1468b;
        }
    }

    /* JADX INFO: compiled from: ActivityResultRegistry.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u0006R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Landroidx/activity/result/m$b;", "", "<init>", "()V", "", "KEY_COMPONENT_ACTIVITY_REGISTERED_RCS", "Ljava/lang/String;", "KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS", "KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS", "KEY_COMPONENT_ACTIVITY_PENDING_RESULTS", "LOG_TAG", "", "INITIAL_REQUEST_CODE_VALUE", "I", "activity"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class b {
        private b() {
        }

        public b(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: compiled from: ActivityResultRegistry.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010!\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0011¨\u0006\u0013"}, d2 = {"Landroidx/activity/result/m$c;", "", "Landroidx/lifecycle/d0;", "lifecycle", "<init>", "(Landroidx/lifecycle/d0;)V", "Landroidx/lifecycle/j0;", "observer", "", "a", "(Landroidx/lifecycle/j0;)V", "b", "()V", "Landroidx/lifecycle/d0;", "c", "()Landroidx/lifecycle/d0;", "", "Ljava/util/List;", "observers", "activity"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nActivityResultRegistry.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ActivityResultRegistry.kt\nandroidx/activity/result/ActivityResultRegistry$LifecycleContainer\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,422:1\n1863#2,2:423\n*S KotlinDebug\n*F\n+ 1 ActivityResultRegistry.kt\nandroidx/activity/result/ActivityResultRegistry$LifecycleContainer\n*L\n402#1:423,2\n*E\n"})
    private static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final d0 f1469a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        private final List<j0> f1470b;

        public c(@qd.l d0 lifecycle) {
            Intrinsics.p(lifecycle, "lifecycle");
            this.f1469a = lifecycle;
            this.f1470b = new ArrayList();
        }

        public final void a(@qd.l j0 observer) {
            Intrinsics.p(observer, "observer");
            this.f1469a.c(observer);
            this.f1470b.add(observer);
        }

        public final void b() {
            Iterator<T> it = this.f1470b.iterator();
            while (it.hasNext()) {
                this.f1469a.g((j0) it.next());
            }
            this.f1470b.clear();
        }

        @qd.l
        public final d0 c() {
            return this.f1469a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [I] */
    /* JADX INFO: compiled from: ActivityResultRegistry.kt */
    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J!\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0002\u001a\u00028\u00002\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\tR\u001e\u0010\r\u001a\f\u0012\u0004\u0012\u00028\u0000\u0012\u0002\b\u00030\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"androidx/activity/result/m$d", "Landroidx/activity/result/i;", "input", "Landroidx/core/app/g;", "options", "", "c", "(Ljava/lang/Object;Landroidx/core/app/g;)V", "d", "()V", "Lb/a;", "a", "()Lb/a;", "contract", "activity"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class d<I> extends i<I> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f1472b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ b.a<I, O> f1473c;

        d(String str, b.a<I, O> aVar) {
            this.f1472b = str;
            this.f1473c = aVar;
        }

        @Override // androidx.activity.result.i
        public b.a<I, ?> a() {
            return (b.a<I, ?>) this.f1473c;
        }

        @Override // androidx.activity.result.i
        public void c(I i10, androidx.core.app.g gVar) throws Exception {
            Object obj = m.this.f1461b.get(this.f1472b);
            Object obj2 = this.f1473c;
            if (obj == null) {
                throw new IllegalStateException(("Attempting to launch an unregistered ActivityResultLauncher with contract " + obj2 + " and input " + i10 + ". You must ensure the ActivityResultLauncher is registered before calling launch().").toString());
            }
            int iIntValue = ((Number) obj).intValue();
            m.this.f1463d.add(this.f1472b);
            try {
                m.this.k(iIntValue, this.f1473c, i10, gVar);
            } catch (Exception e10) {
                m.this.f1463d.remove(this.f1472b);
                throw e10;
            }
        }

        @Override // androidx.activity.result.i
        public void d() {
            m.this.r(this.f1472b);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [I] */
    /* JADX INFO: compiled from: ActivityResultRegistry.kt */
    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J!\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0002\u001a\u00028\u00002\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\tR\u001e\u0010\r\u001a\f\u0012\u0004\u0012\u00028\u0000\u0012\u0002\b\u00030\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"androidx/activity/result/m$e", "Landroidx/activity/result/i;", "input", "Landroidx/core/app/g;", "options", "", "c", "(Ljava/lang/Object;Landroidx/core/app/g;)V", "d", "()V", "Lb/a;", "a", "()Lb/a;", "contract", "activity"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class e<I> extends i<I> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f1475b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ b.a<I, O> f1476c;

        e(String str, b.a<I, O> aVar) {
            this.f1475b = str;
            this.f1476c = aVar;
        }

        @Override // androidx.activity.result.i
        public b.a<I, ?> a() {
            return (b.a<I, ?>) this.f1476c;
        }

        @Override // androidx.activity.result.i
        public void c(I i10, androidx.core.app.g gVar) throws Exception {
            Object obj = m.this.f1461b.get(this.f1475b);
            Object obj2 = this.f1476c;
            if (obj == null) {
                throw new IllegalStateException(("Attempting to launch an unregistered ActivityResultLauncher with contract " + obj2 + " and input " + i10 + ". You must ensure the ActivityResultLauncher is registered before calling launch().").toString());
            }
            int iIntValue = ((Number) obj).intValue();
            m.this.f1463d.add(this.f1475b);
            try {
                m.this.k(iIntValue, this.f1476c, i10, gVar);
            } catch (Exception e10) {
                m.this.f1463d.remove(this.f1475b);
                throw e10;
            }
        }

        @Override // androidx.activity.result.i
        public void d() {
            m.this.r(this.f1475b);
        }
    }

    private final void e(int i10, String str) {
        this.f1460a.put(Integer.valueOf(i10), str);
        this.f1461b.put(str, Integer.valueOf(i10));
    }

    private final <O> void h(String str, int i10, Intent intent, a<O> aVar) {
        if ((aVar != null ? aVar.a() : null) == null || !this.f1463d.contains(str)) {
            this.f1465f.remove(str);
            this.f1466g.putParcelable(str, new ActivityResult(i10, intent));
        } else {
            aVar.a().a(aVar.b().c(i10, intent));
            this.f1463d.remove(str);
        }
    }

    private final int i() {
        for (Number number : SequencesKt.u(new l())) {
            if (!this.f1460a.containsKey(Integer.valueOf(number.intValue()))) {
                return number.intValue();
            }
        }
        throw new NoSuchElementException("Sequence contains no element matching the predicate.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Integer j() {
        return Integer.valueOf(Random.f108403a.m(2147418112) + 65536);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void p(m mVar, String str, androidx.activity.result.a aVar, b.a aVar2, o0 o0Var, d0.a event) {
        Intrinsics.p(o0Var, "<unused var>");
        Intrinsics.p(event, "event");
        if (d0.a.ON_START != event) {
            if (d0.a.ON_STOP == event) {
                mVar.f1464e.remove(str);
                return;
            } else {
                if (d0.a.ON_DESTROY == event) {
                    mVar.r(str);
                    return;
                }
                return;
            }
        }
        mVar.f1464e.put(str, new a<>(aVar, aVar2));
        if (mVar.f1465f.containsKey(str)) {
            Object obj = mVar.f1465f.get(str);
            mVar.f1465f.remove(str);
            aVar.a(obj);
        }
        ActivityResult activityResult = (ActivityResult) androidx.core.os.d.b(mVar.f1466g, str, ActivityResult.class);
        if (activityResult != null) {
            mVar.f1466g.remove(str);
            aVar.a(aVar2.c(activityResult.b(), activityResult.a()));
        }
    }

    private final void q(String str) {
        if (this.f1461b.get(str) != null) {
            return;
        }
        e(i(), str);
    }

    @l0
    public final boolean f(int i10, int i11, @qd.m Intent intent) {
        String str = this.f1460a.get(Integer.valueOf(i10));
        if (str == null) {
            return false;
        }
        h(str, i11, intent, this.f1464e.get(str));
        return true;
    }

    @l0
    public final <O> boolean g(int i10, O o10) {
        String str = this.f1460a.get(Integer.valueOf(i10));
        if (str == null) {
            return false;
        }
        a<?> aVar = this.f1464e.get(str);
        if ((aVar != null ? aVar.a() : null) == null) {
            this.f1466g.remove(str);
            this.f1465f.put(str, o10);
            return true;
        }
        androidx.activity.result.a<?> aVarA = aVar.a();
        Intrinsics.n(aVarA, "null cannot be cast to non-null type androidx.activity.result.ActivityResultCallback<O of androidx.activity.result.ActivityResultRegistry.dispatchResult>");
        if (!this.f1463d.remove(str)) {
            return true;
        }
        aVarA.a(o10);
        return true;
    }

    @l0
    public abstract <I, O> void k(int i10, @qd.l b.a<I, O> aVar, I i11, @qd.m androidx.core.app.g gVar);

    public final void l(@qd.m Bundle bundle) {
        if (bundle == null) {
            return;
        }
        ArrayList<Integer> integerArrayList = bundle.getIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS");
        ArrayList<String> stringArrayList = bundle.getStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS");
        if (stringArrayList == null || integerArrayList == null) {
            return;
        }
        ArrayList<String> stringArrayList2 = bundle.getStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS");
        if (stringArrayList2 != null) {
            this.f1463d.addAll(stringArrayList2);
        }
        Bundle bundle2 = bundle.getBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT");
        if (bundle2 != null) {
            this.f1466g.putAll(bundle2);
        }
        int size = stringArrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            String str = stringArrayList.get(i10);
            if (this.f1461b.containsKey(str)) {
                Integer numRemove = this.f1461b.remove(str);
                if (!this.f1466g.containsKey(str)) {
                    TypeIntrinsics.k(this.f1460a).remove(numRemove);
                }
            }
            Integer num = integerArrayList.get(i10);
            Intrinsics.o(num, "get(...)");
            int iIntValue = num.intValue();
            String str2 = stringArrayList.get(i10);
            Intrinsics.o(str2, "get(...)");
            e(iIntValue, str2);
        }
    }

    public final void m(@qd.l Bundle outState) {
        Intrinsics.p(outState, "outState");
        outState.putIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS", new ArrayList<>(this.f1461b.values()));
        outState.putStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS", new ArrayList<>(this.f1461b.keySet()));
        outState.putStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS", new ArrayList<>(this.f1463d));
        outState.putBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT", new Bundle(this.f1466g));
    }

    @qd.l
    public final <I, O> i<I> n(@qd.l final String key, @qd.l o0 lifecycleOwner, @qd.l final b.a<I, O> contract, @qd.l final androidx.activity.result.a<O> callback) {
        Intrinsics.p(key, "key");
        Intrinsics.p(lifecycleOwner, "lifecycleOwner");
        Intrinsics.p(contract, "contract");
        Intrinsics.p(callback, "callback");
        d0 lifecycle = lifecycleOwner.getLifecycle();
        if (lifecycle.d().c(d0.b.STARTED)) {
            throw new IllegalStateException(("LifecycleOwner " + lifecycleOwner + " is attempting to register while current state is " + lifecycle.d() + ". LifecycleOwners must call register before they are STARTED.").toString());
        }
        q(key);
        c cVar = this.f1462c.get(key);
        if (cVar == null) {
            cVar = new c(lifecycle);
        }
        cVar.a(new j0() { // from class: androidx.activity.result.k
            @Override // androidx.lifecycle.j0
            public final void k(o0 o0Var, d0.a aVar) {
                m.p(this.f1449a, key, callback, contract, o0Var, aVar);
            }
        });
        this.f1462c.put(key, cVar);
        return new d(key, contract);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @qd.l
    public final <I, O> i<I> o(@qd.l String key, @qd.l b.a<I, O> contract, @qd.l androidx.activity.result.a<O> callback) {
        Intrinsics.p(key, "key");
        Intrinsics.p(contract, "contract");
        Intrinsics.p(callback, "callback");
        q(key);
        this.f1464e.put(key, new a<>(callback, contract));
        if (this.f1465f.containsKey(key)) {
            Object obj = this.f1465f.get(key);
            this.f1465f.remove(key);
            callback.a(obj);
        }
        ActivityResult activityResult = (ActivityResult) androidx.core.os.d.b(this.f1466g, key, ActivityResult.class);
        if (activityResult != null) {
            this.f1466g.remove(key);
            callback.a(contract.c(activityResult.b(), activityResult.a()));
        }
        return new e(key, contract);
    }

    @l0
    public final void r(@qd.l String key) {
        Integer numRemove;
        Intrinsics.p(key, "key");
        if (!this.f1463d.contains(key) && (numRemove = this.f1461b.remove(key)) != null) {
            this.f1460a.remove(numRemove);
        }
        this.f1464e.remove(key);
        if (this.f1465f.containsKey(key)) {
            Objects.toString(this.f1465f.get(key));
            this.f1465f.remove(key);
        }
        if (this.f1466g.containsKey(key)) {
            Objects.toString((ActivityResult) androidx.core.os.d.b(this.f1466g, key, ActivityResult.class));
            this.f1466g.remove(key);
        }
        c cVar = this.f1462c.get(key);
        if (cVar != null) {
            cVar.b();
            this.f1462c.remove(key);
        }
    }
}