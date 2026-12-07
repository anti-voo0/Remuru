package androidx.compose.runtime.retain;

import androidx.compose.runtime.internal.y0;
import kotlin.Metadata;

/* JADX INFO: compiled from: ForgetfulRetainedValuesStore.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\b\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0003J#\u0010\n\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\r\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\b\u0010\f\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Landroidx/compose/runtime/retain/b;", "Landroidx/compose/runtime/retain/z;", "<init>", "()V", "", "b", "a", "", "key", "defaultValue", "c", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "value", "d", "(Ljava/lang/Object;Ljava/lang/Object;)V", "runtime-retain"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 1)
public final class b implements z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final b f31050a = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f31051b = 0;

    private b() {
    }

    @Override // androidx.compose.runtime.retain.z
    public void a() {
    }

    @Override // androidx.compose.runtime.retain.z
    public void b() {
    }

    @Override // androidx.compose.runtime.retain.z
    @qd.m
    public Object c(@qd.l Object obj, @qd.m Object obj2) {
        return obj2;
    }

    @Override // androidx.compose.runtime.retain.z
    public void d(@qd.l Object obj, @qd.m Object obj2) {
        if (obj2 instanceof p) {
            ((p) obj2).b();
        }
    }
}