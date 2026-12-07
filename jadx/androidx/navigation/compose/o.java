package androidx.navigation.compose;

import androidx.navigation.c2;
import androidx.navigation.compose.n;
import androidx.navigation.d2;
import androidx.navigation.g3;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;

/* JADX INFO: compiled from: DialogNavigatorDestinationBuilder.kt */
/* JADX INFO: loaded from: classes3.dex */
@d2
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B:\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0017\u0010\r\u001a\u0013\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\u0002\b\f¢\u0006\u0004\b\u000e\u0010\u000fB[\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u0010\u0012\u001b\u0010\u0015\u001a\u0017\u0012\u0004\u0012\u00020\u0012\u0012\r\u0012\u000b\u0012\u0002\b\u00030\u0013¢\u0006\u0002\b\u00140\u0011\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0017\u0010\r\u001a\u0013\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\u0002\b\f¢\u0006\u0004\b\u000e\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001b\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR%\u0010\r\u001a\u0013\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\u0002\b\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Landroidx/navigation/compose/o;", "Landroidx/navigation/c2;", "Landroidx/navigation/compose/n$b;", "Landroidx/navigation/compose/n;", "navigator", "", "route", "Landroidx/compose/ui/window/l;", "dialogProperties", "Lkotlin/Function1;", "Landroidx/navigation/p0;", "", "Landroidx/compose/runtime/q;", "content", "<init>", "(Landroidx/navigation/compose/n;Ljava/lang/String;Landroidx/compose/ui/window/l;Lkotlin/jvm/functions/Function3;)V", "Lkotlin/reflect/KClass;", "", "Lkotlin/reflect/KType;", "Landroidx/navigation/g3;", "Lkotlin/jvm/JvmSuppressWildcards;", "typeMap", "(Landroidx/navigation/compose/n;Lkotlin/reflect/KClass;Ljava/util/Map;Landroidx/compose/ui/window/l;Lkotlin/jvm/functions/Function3;)V", "q", "()Landroidx/navigation/compose/n$b;", "i", "Landroidx/navigation/compose/n;", "dialogNavigator", "j", "Landroidx/compose/ui/window/l;", "k", "Lkotlin/jvm/functions/Function3;", "navigation-compose_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
public final class o extends c2<n.b> {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f58875l = 8;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private final n f58876i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.window.l f58877j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.l
    private final Function3<androidx.navigation.p0, androidx.compose.runtime.h0, Integer, Unit> f58878k;

    /* JADX WARN: Multi-variable type inference failed */
    public o(@qd.l n nVar, @qd.l String str, @qd.l androidx.compose.ui.window.l lVar, @qd.l Function3<? super androidx.navigation.p0, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3) {
        super(nVar, str);
        this.f58876i = nVar;
        this.f58877j = lVar;
        this.f58878k = function3;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.navigation.c2
    @qd.l
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public n.b o() {
        return new n.b(this.f58876i, this.f58877j, this.f58878k);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public o(@qd.l n nVar, @qd.l KClass<?> kClass, @qd.l Map<KType, g3<?>> map, @qd.l androidx.compose.ui.window.l lVar, @qd.l Function3<? super androidx.navigation.p0, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3) {
        super(nVar, kClass, map);
        this.f58876i = nVar;
        this.f58877j = lVar;
        this.f58878k = function3;
    }
}