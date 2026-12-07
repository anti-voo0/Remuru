package androidx.compose.ui.modifier;

import androidx.compose.runtime.internal.y0;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ModifierLocalModifierNode.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0001\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005J,\u0010\u000b\u001a\u00020\n\"\u0004\b\u0000\u0010\u00062\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00072\u0006\u0010\t\u001a\u00028\u0000H\u0090\u0002¢\u0006\u0004\b\u000b\u0010\fJ&\u0010\r\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u00062\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007H\u0090\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001c\u0010\u0010\u001a\u00020\u000f2\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\u0007H\u0090\u0002¢\u0006\u0004\b\u0010\u0010\u0011R&\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0005¨\u0006\u0016"}, d2 = {"Landroidx/compose/ui/modifier/a;", "Landroidx/compose/ui/modifier/i;", "Landroidx/compose/ui/modifier/l;", "element", "<init>", "(Landroidx/compose/ui/modifier/l;)V", "T", "Landroidx/compose/ui/modifier/c;", "key", "value", "", "c", "(Landroidx/compose/ui/modifier/c;Ljava/lang/Object;)V", "b", "(Landroidx/compose/ui/modifier/c;)Ljava/lang/Object;", "", "a", "(Landroidx/compose/ui/modifier/c;)Z", "Landroidx/compose/ui/modifier/l;", "d", "()Landroidx/compose/ui/modifier/l;", "e", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
@SourceDebugExtension({"SMAP\nModifierLocalModifierNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ModifierLocalModifierNode.kt\nandroidx/compose/ui/modifier/BackwardsCompatLocalMap\n+ 2 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n*L\n1#1,237:1\n66#2,4:238\n*S KotlinDebug\n*F\n+ 1 ModifierLocalModifierNode.kt\nandroidx/compose/ui/modifier/BackwardsCompatLocalMap\n*L\n71#1:238,4\n*E\n"})
public final class a extends i {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f34456c = 8;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private l<?> f34457b;

    public a(@qd.l l<?> lVar) {
        super(null);
        this.f34457b = lVar;
    }

    @Override // androidx.compose.ui.modifier.i
    public boolean a(@qd.l c<?> cVar) {
        return cVar == this.f34457b.getKey();
    }

    @Override // androidx.compose.ui.modifier.i
    @qd.m
    public <T> T b(@qd.l c<T> cVar) {
        if (cVar != this.f34457b.getKey()) {
            u0.a.i("Check failed.");
        }
        return (T) this.f34457b.getValue();
    }

    @Override // androidx.compose.ui.modifier.i
    public <T> void c(@qd.l c<T> cVar, T t10) {
        throw new IllegalStateException("Set is not allowed on a backwards compat provider");
    }

    @qd.l
    public final l<?> d() {
        return this.f34457b;
    }

    public final void e(@qd.l l<?> lVar) {
        this.f34457b = lVar;
    }
}