package com.hivemq.client.internal.util.collections;

import com.hivemq.client.annotations.Immutable;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.Nullable;
import com.hivemq.client.internal.util.Checks;
import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
@Immutable
class ImmutableIntArray implements ImmutableIntList {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private final int[] array;

    ImmutableIntArray(int... iArr) {
        this.array = iArr;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ImmutableIntList)) {
            return false;
        }
        if (obj instanceof ImmutableIntArray) {
            return Arrays.equals(this.array, ((ImmutableIntArray) obj).array);
        }
        ImmutableIntList immutableIntList = (ImmutableIntList) obj;
        if (this.array.length != immutableIntList.size()) {
            return false;
        }
        int i10 = 0;
        while (true) {
            int[] iArr = this.array;
            if (i10 >= iArr.length) {
                return true;
            }
            if (iArr[i10] != immutableIntList.get(i10)) {
                return false;
            }
            i10++;
        }
    }

    @Override // com.hivemq.client.internal.util.collections.ImmutableIntList
    public int get(int i10) {
        int[] iArr = this.array;
        return iArr[Checks.index(i10, iArr.length)];
    }

    public int hashCode() {
        return Arrays.hashCode(this.array);
    }

    @Override // com.hivemq.client.internal.util.collections.ImmutableIntList
    public int size() {
        return this.array.length;
    }

    @NotNull
    public String toString() {
        return Arrays.toString(this.array);
    }
}