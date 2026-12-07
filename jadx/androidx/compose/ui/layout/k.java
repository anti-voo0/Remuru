package androidx.compose.ui.layout;

import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: BeyondBoundsLayout.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\"\u001f\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00008\u0007¢\u0006\f\n\u0004\b\u0002\u0010\u0003\u001a\u0004\b\u0002\u0010\u0004¨\u0006\u0006"}, d2 = {"Landroidx/compose/ui/modifier/p;", "Landroidx/compose/ui/layout/j;", "a", "Landroidx/compose/ui/modifier/p;", "()Landroidx/compose/ui/modifier/p;", "ModifierLocalBeyondBoundsLayout", "ui"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.ui.modifier.p<j> f34178a = androidx.compose.ui.modifier.g.a(a.f34179b);

    /* JADX INFO: compiled from: BeyondBoundsLayout.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/compose/ui/layout/j;", "d", "()Landroidx/compose/ui/layout/j;"}, k = 3, mv = {2, 1, 0})
    static final class a extends Lambda implements Function0<j> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f34179b = new a(0);

        a() {
            super(0);
        }

        public final j d() {
            return null;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ j invoke() {
            return null;
        }
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Please use DelegatableNode.findNearestBeyondBoundsLayoutAncestor() to access the nearest parent BeyondBoundsLayout.")
    @qd.l
    public static final androidx.compose.ui.modifier.p<j> a() {
        return f34178a;
    }
}