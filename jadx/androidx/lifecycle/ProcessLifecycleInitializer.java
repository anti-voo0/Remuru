package androidx.lifecycle;

import android.content.Context;
import androidx.lifecycle.h1;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ProcessLifecycleInitializer.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\u000b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u00010\n0\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Landroidx/lifecycle/ProcessLifecycleInitializer;", "Landroidx/startup/b;", "Landroidx/lifecycle/o0;", "<init>", "()V", "Landroid/content/Context;", "context", "b", "(Landroid/content/Context;)Landroidx/lifecycle/o0;", "", "Ljava/lang/Class;", "dependencies", "()Ljava/util/List;", "lifecycle-process_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ProcessLifecycleInitializer implements androidx.startup.b<o0> {
    @Override // androidx.startup.b
    @qd.l
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public o0 a(@qd.l Context context) {
        Intrinsics.p(context, "context");
        androidx.startup.a aVarE = androidx.startup.a.e(context);
        Intrinsics.o(aVarE, "getInstance(...)");
        if (!aVarE.g(ProcessLifecycleInitializer.class)) {
            throw new IllegalStateException("ProcessLifecycleInitializer cannot be initialized lazily.\n               Please ensure that you have:\n               <meta-data\n                   android:name='androidx.lifecycle.ProcessLifecycleInitializer'\n                   android:value='androidx.startup' />\n               under InitializationProvider in your AndroidManifest.xml");
        }
        i0.a(context);
        h1.b bVar = h1.f46781i;
        bVar.c(context);
        bVar.getClass();
        return h1.f46783k;
    }

    @Override // androidx.startup.b
    @qd.l
    public List<Class<? extends androidx.startup.b<?>>> dependencies() {
        return EmptyList.f107855a;
    }
}