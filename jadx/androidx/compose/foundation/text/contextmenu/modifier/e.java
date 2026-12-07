package androidx.compose.foundation.text.contextmenu.modifier;

import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: TextContextMenuModifier.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B&\u0012\u001d\u0010\b\u001a\u0019\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\u0002\b\u0007¢\u0006\u0004\b\t\u0010\nR9\u0010\b\u001a\u0019\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\u0002\b\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\n¨\u0006\u0010"}, d2 = {"Landroidx/compose/foundation/text/contextmenu/modifier/e;", "Landroidx/compose/ui/node/m;", "Landroidx/compose/ui/node/h;", "Lkotlin/Function2;", "Lz/a;", "Landroid/content/Context;", "", "Lkotlin/ExtensionFunctionType;", "builder", "<init>", "(Lkotlin/jvm/functions/Function2;)V", "s", "Lkotlin/jvm/functions/Function2;", "tc", "()Lkotlin/jvm/functions/Function2;", "uc", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class e extends androidx.compose.ui.node.m implements androidx.compose.ui.node.h {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @qd.l
    private Function2<? super z.a, ? super Context, Unit> f13368s;

    public e(@qd.l Function2<? super z.a, ? super Context, Unit> function2) {
        this.f13368s = function2;
        gc(new b(new Function1() { // from class: androidx.compose.foundation.text.contextmenu.modifier.d
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return e.sc(this.f13367a, (z.a) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit sc(e eVar, z.a aVar) {
        eVar.f13368s.invoke(aVar, androidx.compose.ui.node.i.a(eVar, AndroidCompositionLocals_androidKt.c()));
        return Unit.f107790a;
    }

    @qd.l
    public final Function2<z.a, Context, Unit> tc() {
        return this.f13368s;
    }

    public final void uc(@qd.l Function2<? super z.a, ? super Context, Unit> function2) {
        this.f13368s = function2;
    }
}