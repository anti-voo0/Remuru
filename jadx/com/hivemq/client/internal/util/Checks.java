package com.hivemq.client.internal.util;

import androidx.camera.camera2.internal.y4;
import androidx.camera.core.k;
import androidx.compose.runtime.collection.e;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.Contract;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.Nullable;
import com.hivemq.client.internal.util.collections.ImmutableList;

/* JADX INFO: loaded from: classes5.dex */
public final class Checks {
    private Checks() {
    }

    public static int cursorIndex(int i10, int i11) {
        if (i10 >= 0 && i10 <= i11) {
            return i10;
        }
        if (i10 < 0) {
            throw new IndexOutOfBoundsException(y4.a("Cursor index must not be smaller than 0, but was ", i10, "."));
        }
        throw new IndexOutOfBoundsException(e.a("Cursor index must not be greater than the size (", i11, "), but was ", i10, "."));
    }

    @Contract("null, _, _ -> fail")
    @NotNull
    public static <E> E elementNotNull(@Nullable E e10, @NotNull String str, int i10) {
        if (e10 != null) {
            return e10;
        }
        throw new NullPointerException(str + " must not contain a null element, found at index " + i10 + ".");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public static <S, T extends S> ImmutableList<T> elementsNotImplemented(@NotNull ImmutableList<S> immutableList, @NotNull Class<T> cls, @NotNull String str) {
        for (int i10 = 0; i10 < immutableList.size(); i10++) {
            notImplementedInternal(immutableList.get(i10), cls, str);
        }
        return immutableList;
    }

    @Contract("null, _ -> fail")
    @NotNull
    public static <T> T[] elementsNotNull(@Nullable T[] tArr, @NotNull String str) {
        notNull(tArr, str);
        for (int i10 = 0; i10 < tArr.length; i10++) {
            elementNotNull(tArr[i10], str, i10);
        }
        return tArr;
    }

    public static int index(int i10, int i11) {
        if (i10 >= 0 && i10 < i11) {
            return i10;
        }
        if (i10 < 0) {
            throw new IndexOutOfBoundsException(y4.a("Index must not be smaller than 0, but was ", i10, "."));
        }
        throw new IndexOutOfBoundsException(e.a("Index must not be greater than or equal to the size (", i11, "), but was ", i10, "."));
    }

    public static void indexRange(int i10, int i11, int i12) {
        if (i10 < 0 || i10 > i11 || i11 > i12) {
            if (i10 < 0) {
                throw new IndexOutOfBoundsException(y4.a("Start index must not be smaller than 0, but was ", i10, "."));
            }
            if (i10 <= i11) {
                throw new IndexOutOfBoundsException(e.a("End index must not be greater than or equal to the size (", i12, "), but was ", i11, "."));
            }
            throw new IndexOutOfBoundsException(e.a("Start index must not be greater than the end index, but ", i10, " > ", i11, "."));
        }
    }

    @Contract("null, _ -> fail")
    @NotNull
    public static String notEmpty(@Nullable String str, @NotNull String str2) {
        notNull(str, str2);
        if (str.isEmpty()) {
            throw new IllegalArgumentException(k.a(str2, " must be at least one character long."));
        }
        return str;
    }

    @Contract("null, _, _ -> fail")
    @NotNull
    public static <S, T extends S> T notImplemented(@Nullable S s10, @NotNull Class<T> cls, @NotNull String str) {
        return (T) notImplementedInternal(notNull(s10, str), cls, str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    private static <S, T extends S> T notImplementedInternal(@NotNull S s10, @NotNull Class<T> cls, @NotNull String str) {
        if (cls.isInstance(s10)) {
            return s10;
        }
        StringBuilder sbA = androidx.camera.core.processing.util.e.a(str, " must not be implemented by the user, but was implemented by ");
        sbA.append(s10.getClass().getTypeName());
        sbA.append(".");
        throw new IllegalArgumentException(sbA.toString());
    }

    @Contract("null, _, _ -> null")
    @Nullable
    public static <S, T extends S> T notImplementedOrNull(@Nullable S s10, @NotNull Class<T> cls, @NotNull String str) {
        if (s10 == null) {
            return null;
        }
        return (T) notImplementedInternal(s10, cls, str);
    }

    @Contract("null, _ -> fail")
    @NotNull
    public static <T> T notNull(@Nullable T t10, @NotNull String str) {
        if (t10 != null) {
            return t10;
        }
        throw new NullPointerException(k.a(str, " must not be null."));
    }

    public static long range(long j10, long j11, long j12, @NotNull String str) {
        if (j10 < j11) {
            throw new IllegalArgumentException(str + " must not be smaller than " + j11);
        }
        if (j10 <= j12) {
            return j10;
        }
        throw new IllegalArgumentException(str + " must not be greater than " + j12);
    }

    @Contract("false, _ -> fail")
    public static void state(boolean z10, @NotNull String str) {
        if (!z10) {
            throw new IllegalStateException(str);
        }
    }

    @NotNull
    public static <T> T stateNotNull(@Nullable T t10, @NotNull String str) {
        if (t10 != null) {
            return t10;
        }
        throw new IllegalStateException(k.a(str, " must not be null. This must not happen and is a bug."));
    }

    public static long unsignedInt(long j10, @NotNull String str) {
        if (UnsignedDataTypes.isUnsignedInt(j10)) {
            return j10;
        }
        throw new IllegalArgumentException(str + " must not exceed the value range of unsigned int [0, 4294967295], but was " + j10 + ".");
    }

    public static int unsignedShort(int i10, @NotNull String str) {
        if (UnsignedDataTypes.isUnsignedShort(i10)) {
            return i10;
        }
        throw new IllegalArgumentException(str + " must not exceed the value range of unsigned short [0, 65535], but was " + i10 + ".");
    }

    public static int unsignedShortNotZero(int i10, @NotNull String str) {
        if (i10 == 0) {
            throw new IllegalArgumentException(k.a(str, " must not be zero."));
        }
        unsignedShort(i10, str);
        return i10;
    }
}