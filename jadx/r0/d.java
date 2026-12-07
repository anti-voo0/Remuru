package r0;

import androidx.compose.runtime.e5;
import androidx.compose.runtime.internal.y0;
import androidx.compose.runtime.y8;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import qd.l;

/* JADX INFO: compiled from: InputModeManager.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\n\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\fR+\u0010\b\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u00028V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u000e\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lr0/d;", "Lr0/c;", "Lr0/a;", "initialInputMode", "Lr0/b;", "onRequestInputModeChange", "<init>", "(ILr0/b;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "inputMode", "", "a", "(I)Z", "Lr0/b;", "<set-?>", "b", "Landroidx/compose/runtime/e5;", "()I", "c", "(I)V", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
@SourceDebugExtension({"SMAP\nInputModeManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InputModeManager.kt\nandroidx/compose/ui/input/InputModeManagerImpl\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,73:1\n85#2:74\n117#2,2:75\n*S KotlinDebug\n*F\n+ 1 InputModeManager.kt\nandroidx/compose/ui/input/InputModeManagerImpl\n*L\n63#1:74\n63#1:75,2\n*E\n"})
public final class d implements c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f118250c = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    private final b f118251a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @l
    private final e5 f118252b;

    public /* synthetic */ d(int i10, b bVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, bVar);
    }

    @Override // r0.c
    public boolean a(int i10) {
        return this.f118251a.a(i10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // r0.c
    public int b() {
        return ((a) this.f118252b.getValue()).i();
    }

    public void c(int i10) {
        this.f118252b.setValue(a.c(i10));
    }

    private d(int i10, b bVar) {
        this.f118251a = bVar;
        this.f118252b = y8.g(a.c(i10), null, 2, null);
    }
}