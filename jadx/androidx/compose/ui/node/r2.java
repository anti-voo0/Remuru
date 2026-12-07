package androidx.compose.ui.node;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: TraversableNode.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\bf\u0018\u0000 \u00062\u00020\u0001:\u0001\u0007R\u0014\u0010\u0005\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\bÀ\u0006\u0001"}, d2 = {"Landroidx/compose/ui/node/r2;", "Landroidx/compose/ui/node/j;", "", "v6", "()Ljava/lang/Object;", "traverseKey", "U", "a", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface r2 extends j {

    @qd.l
    public static final a U = a.f34787a;

    /* JADX INFO: compiled from: TraversableNode.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Landroidx/compose/ui/node/r2$a;", "", "<init>", "()V", "a", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ a f34787a = new a();

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* JADX INFO: renamed from: androidx.compose.ui.node.r2$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: TraversableNode.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/ui/node/r2$a$a;", "", "<init>", "(Ljava/lang/String;I)V", "ContinueTraversal", "SkipSubtreeAndContinueTraversal", "CancelTraversal", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class EnumC0258a {
            private static final /* synthetic */ EnumEntries $ENTRIES;
            private static final /* synthetic */ EnumC0258a[] $VALUES;
            public static final EnumC0258a ContinueTraversal = new EnumC0258a("ContinueTraversal", 0);
            public static final EnumC0258a SkipSubtreeAndContinueTraversal = new EnumC0258a("SkipSubtreeAndContinueTraversal", 1);
            public static final EnumC0258a CancelTraversal = new EnumC0258a("CancelTraversal", 2);

            static {
                EnumC0258a[] enumC0258aArrA = a();
                $VALUES = enumC0258aArrA;
                $ENTRIES = EnumEntriesKt.c(enumC0258aArrA);
            }

            private EnumC0258a(String str, int i10) {
            }

            private static final /* synthetic */ EnumC0258a[] a() {
                return new EnumC0258a[]{ContinueTraversal, SkipSubtreeAndContinueTraversal, CancelTraversal};
            }

            @qd.l
            public static EnumEntries<EnumC0258a> b() {
                return $ENTRIES;
            }

            public static EnumC0258a valueOf(String str) {
                return (EnumC0258a) Enum.valueOf(EnumC0258a.class, str);
            }

            public static EnumC0258a[] values() {
                return (EnumC0258a[]) $VALUES.clone();
            }
        }

        private a() {
        }
    }

    @qd.l
    Object v6();
}