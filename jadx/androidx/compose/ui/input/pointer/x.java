package androidx.compose.ui.input.pointer;

import kotlin.Metadata;

/* JADX INFO: compiled from: PointerEvent.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b)\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u0019\u0010\u0007\u001a\u00020\u0006*\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b\u001a\u0011\u0010\t\u001a\u00020\u0004*\u00020\u0003¢\u0006\u0004\b\t\u0010\n\u001a\u0011\u0010\u000b\u001a\u00020\u0004*\u00020\u0003¢\u0006\u0004\b\u000b\u0010\n\"\u0015\u0010\u000e\u001a\u00020\u0006*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\f\u0010\r\"\u0015\u0010\u0010\u001a\u00020\u0006*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\r\"\u0015\u0010\u0012\u001a\u00020\u0006*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\r\"\u0015\u0010\u0014\u001a\u00020\u0006*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\r\"\u0015\u0010\u0016\u001a\u00020\u0006*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\r\"\u0015\u0010\u0018\u001a\u00020\u0006*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\r\"\u0015\u0010\u001a\u001a\u00020\u0006*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\r\"\u0015\u0010\u001c\u001a\u00020\u0006*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\r\"\u0015\u0010\u001e\u001a\u00020\u0006*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\r\"\u0015\u0010 \u001a\u00020\u0006*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u001f\u0010\r\"\u0015\u0010\"\u001a\u00020\u0006*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b!\u0010\r\"\u0015\u0010$\u001a\u00020\u0006*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b#\u0010\r\"\u0015\u0010&\u001a\u00020\u0006*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b%\u0010\r\"\u0015\u0010(\u001a\u00020\u0006*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b'\u0010\r\"\u0015\u0010*\u001a\u00020\u0006*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b)\u0010\r\"\u0015\u0010,\u001a\u00020\u0006*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b+\u0010\r*\f\b\u0000\u0010-\"\u00020\u00042\u00020\u0004*\f\b\u0000\u0010.\"\u00020\u00042\u00020\u0004¨\u0006/"}, d2 = {"Landroidx/compose/ui/input/pointer/s0;", "a", "()I", "Landroidx/compose/ui/input/pointer/r;", "", "buttonIndex", "", "n", "(II)Z", "c", "(I)I", "d", "o", "(I)Z", "isPrimaryPressed", "q", "isSecondaryPressed", "t", "isTertiaryPressed", "g", "isBackPressed", "j", "isForwardPressed", "b", "areAnyPressed", "i", "isCtrlPressed", "l", "isMetaPressed", "f", "isAltPressed", "e", "isAltGraphPressed", "s", "isSymPressed", "r", "isShiftPressed", "k", "isFunctionPressed", "h", "isCapsLockOn", "p", "isScrollLockOn", "m", "isNumLockOn", "NativePointerButtons", "NativePointerKeyboardModifiers", "ui"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class x {
    public static final int a() {
        return 0;
    }

    public static final boolean b(int i10) {
        return i10 != 0;
    }

    public static final int c(int i10) {
        if (i10 == 0) {
            return -1;
        }
        int i11 = 0;
        for (int i12 = (i10 & (-97)) | ((i10 & 96) >>> 5); (i12 & 1) == 0; i12 >>>= 1) {
            i11++;
        }
        return i11;
    }

    public static final int d(int i10) {
        int i11 = -1;
        for (int i12 = (i10 & (-97)) | ((i10 & 96) >>> 5); i12 != 0; i12 >>>= 1) {
            i11++;
        }
        return i11;
    }

    public static final boolean e(int i10) {
        return false;
    }

    public static final boolean f(int i10) {
        return (i10 & 2) != 0;
    }

    public static final boolean g(int i10) {
        return (i10 & 8) != 0;
    }

    public static final boolean h(int i10) {
        return (i10 & 1048576) != 0;
    }

    public static final boolean i(int i10) {
        return (i10 & 4096) != 0;
    }

    public static final boolean j(int i10) {
        return (i10 & 16) != 0;
    }

    public static final boolean k(int i10) {
        return (i10 & 8) != 0;
    }

    public static final boolean l(int i10) {
        return (i10 & 65536) != 0;
    }

    public static final boolean m(int i10) {
        return (i10 & 2097152) != 0;
    }

    public static final boolean n(int i10, int i11) {
        return i11 != 0 ? i11 != 1 ? (i11 == 2 || i11 == 3 || i11 == 4) ? (i10 & (1 << i11)) != 0 : (i10 & (1 << (i11 + 2))) != 0 : q(i10) : o(i10);
    }

    public static final boolean o(int i10) {
        return (i10 & 33) != 0;
    }

    public static final boolean p(int i10) {
        return (i10 & 4194304) != 0;
    }

    public static final boolean q(int i10) {
        return (i10 & 66) != 0;
    }

    public static final boolean r(int i10) {
        return (i10 & 1) != 0;
    }

    public static final boolean s(int i10) {
        return (i10 & 4) != 0;
    }

    public static final boolean t(int i10) {
        return (i10 & 4) != 0;
    }
}