package com.hivemq.client.internal.util.collections;

import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.internal.util.Checks;
import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
public interface ImmutableIntList {
    @NotNull
    static Builder builder() {
        return new Builder();
    }

    @NotNull
    static ImmutableIntList copyOf(int[] iArr) {
        Checks.notNull(iArr, "Int array");
        int length = iArr.length;
        return length != 0 ? length != 1 ? new ImmutableIntArray((int[]) iArr.clone()) : new ImmutableIntElement(iArr[0]) : ImmutableEmptyIntList.INSTANCE;
    }

    @NotNull
    static ImmutableIntList of() {
        return ImmutableEmptyIntList.INSTANCE;
    }

    int get(int i10);

    default boolean isEmpty() {
        return size() == 0;
    }

    int size();

    public static class Builder {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        private static final int INITIAL_CAPACITY = 4;
        private int[] array;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f91449i;
        private int size;

        private int newCapacity(int i10) {
            return i10 + (i10 >> 1);
        }

        @NotNull
        public Builder add(int i10) {
            int i11 = this.size;
            if (i11 == 0) {
                this.f91449i = i10;
                this.size = 1;
                return this;
            }
            int[] iArr = this.array;
            if (iArr == null) {
                this.array = new int[4];
            } else if (i11 == iArr.length) {
                this.array = Arrays.copyOf(iArr, newCapacity(iArr.length));
            }
            int i12 = this.size;
            if (i12 == 1) {
                this.array[0] = this.f91449i;
            }
            int[] iArr2 = this.array;
            this.size = i12 + 1;
            iArr2[i12] = i10;
            return this;
        }

        @NotNull
        public ImmutableIntList build() {
            int i10 = this.size;
            if (i10 == 0) {
                return ImmutableEmptyIntList.INSTANCE;
            }
            if (i10 == 1) {
                return new ImmutableIntElement(this.f91449i);
            }
            int[] iArr = this.array;
            return iArr.length == i10 ? new ImmutableIntArray(iArr) : new ImmutableIntArray(Arrays.copyOfRange(iArr, 0, i10));
        }

        private Builder() {
        }

        private Builder(int i10) {
            if (i10 > 1) {
                this.array = new int[i10];
            }
        }
    }

    @NotNull
    static Builder builder(int i10) {
        return new Builder(i10);
    }

    @NotNull
    static ImmutableIntList of(int i10) {
        return new ImmutableIntElement(i10);
    }

    @NotNull
    static ImmutableIntList of(int i10, int i11) {
        return new ImmutableIntArray(i10, i11);
    }

    @NotNull
    static ImmutableIntList of(int i10, int i11, int i12) {
        return new ImmutableIntArray(i10, i11, i12);
    }

    @NotNull
    static ImmutableIntList of(int i10, int i11, int i12, @NotNull int... iArr) {
        Checks.notNull(iArr, "Int array");
        int[] iArr2 = new int[iArr.length + 3];
        iArr2[0] = i10;
        iArr2[0] = i11;
        iArr2[0] = i12;
        System.arraycopy(iArr, 0, iArr2, 3, iArr.length);
        return new ImmutableIntArray(iArr2);
    }
}