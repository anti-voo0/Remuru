package com.hivemq.client.internal.util.collections;

import android.support.v4.media.b;
import com.hivemq.client.annotations.Immutable;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.Nullable;
import com.hivemq.client.internal.util.Checks;

/* JADX INFO: loaded from: classes5.dex */
@Immutable
class ImmutableIntElement implements ImmutableIntList {
    private final int element;

    ImmutableIntElement(int i10) {
        this.element = i10;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ImmutableIntList)) {
            return false;
        }
        ImmutableIntList immutableIntList = (ImmutableIntList) obj;
        return immutableIntList.size() == 1 && this.element == immutableIntList.get(0);
    }

    @Override // com.hivemq.client.internal.util.collections.ImmutableIntList
    public int get(int i10) {
        Checks.index(i10, 1);
        return this.element;
    }

    public int hashCode() {
        return this.element + 31;
    }

    @Override // com.hivemq.client.internal.util.collections.ImmutableIntList
    public int size() {
        return 1;
    }

    @NotNull
    public String toString() {
        return b.a(new StringBuilder("["), this.element, "]");
    }
}