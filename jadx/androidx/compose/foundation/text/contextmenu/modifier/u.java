package androidx.compose.foundation.text.contextmenu.modifier;

import androidx.compose.runtime.internal.y0;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: TextContextMenuToolbarHandlerModifier.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\b!\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0000¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\b\u0010\u0003J\u000f\u0010\t\u001a\u00020\u0007H&¢\u0006\u0004\b\t\u0010\u0003R$\u0010\u000e\u001a\u0004\u0018\u00010\u00048\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\u0006\"\u0004\b\f\u0010\rR\"\u0010\u0015\u001a\u00020\u000f8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Landroidx/compose/foundation/text/contextmenu/modifier/u;", "", "<init>", "()V", "Landroidx/compose/foundation/text/contextmenu/modifier/s;", "d", "()Landroidx/compose/foundation/text/contextmenu/modifier/s;", "", "g", "c", "a", "Landroidx/compose/foundation/text/contextmenu/modifier/s;", "e", "(Landroidx/compose/foundation/text/contextmenu/modifier/s;)V", "toolbarHandlerNode", "Landroidx/compose/foundation/text/contextmenu/modifier/t;", "b", "Landroidx/compose/foundation/text/contextmenu/modifier/t;", "()Landroidx/compose/foundation/text/contextmenu/modifier/t;", "f", "(Landroidx/compose/foundation/text/contextmenu/modifier/t;)V", "toolbarHandlerState", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
@SourceDebugExtension({"SMAP\nTextContextMenuToolbarHandlerModifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextContextMenuToolbarHandlerModifier.kt\nandroidx/compose/foundation/text/contextmenu/modifier/ToolbarRequester\n+ 2 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n*L\n1#1,259:1\n51#2,4:260\n*S KotlinDebug\n*F\n+ 1 TextContextMenuToolbarHandlerModifier.kt\nandroidx/compose/foundation/text/contextmenu/modifier/ToolbarRequester\n*L\n52#1:260,4\n*E\n"})
public abstract class u {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f13408c = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.m
    private s f13409a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private t f13410b = t.Uninitialized;

    @qd.m
    public final s a() {
        return this.f13409a;
    }

    @qd.l
    public final t b() {
        return this.f13410b;
    }

    public abstract void c();

    @qd.m
    public final s d() {
        if (!(this.f13410b != t.Uninitialized)) {
            androidx.compose.foundation.internal.g.i("ToolbarRequester is not initialized.");
        }
        return this.f13409a;
    }

    public final void e(@qd.m s sVar) {
        this.f13409a = sVar;
    }

    public final void f(@qd.l t tVar) {
        this.f13410b = tVar;
    }

    public abstract void g();
}