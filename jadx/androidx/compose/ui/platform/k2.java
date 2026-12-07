package androidx.compose.ui.platform;

import kotlin.Metadata;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;

/* JADX INFO: compiled from: InspectableValue.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0016\u0010\n\u001a\u0004\u0018\u00010\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0016\u0010\r\u001a\u0004\u0018\u00010\u00018VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Landroidx/compose/ui/platform/k2;", "", "Lkotlin/sequences/Sequence;", "Landroidx/compose/ui/platform/f5;", "O", "()Lkotlin/sequences/Sequence;", "inspectableElements", "", "l0", "()Ljava/lang/String;", "nameFallback", "o", "()Ljava/lang/Object;", "valueOverride", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface k2 {

    /* JADX INFO: compiled from: InspectableValue.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        @qd.l
        @Deprecated
        public static Sequence<f5> a(@qd.l k2 k2Var) {
            return k2.z(k2Var);
        }

        @qd.m
        @Deprecated
        public static String b(@qd.l k2 k2Var) {
            k2Var.getClass();
            return null;
        }

        @qd.m
        @Deprecated
        public static Object c(@qd.l k2 k2Var) {
            k2Var.getClass();
            return null;
        }
    }

    static /* synthetic */ String L(k2 k2Var) {
        k2Var.getClass();
        return null;
    }

    static /* synthetic */ Object W(k2 k2Var) {
        k2Var.getClass();
        return null;
    }

    static Sequence z(k2 k2Var) {
        k2Var.getClass();
        return SequencesKt.l();
    }

    @qd.l
    default Sequence<f5> O() {
        return SequencesKt.l();
    }

    @qd.m
    default String l0() {
        return null;
    }

    @qd.m
    default Object o() {
        return null;
    }
}