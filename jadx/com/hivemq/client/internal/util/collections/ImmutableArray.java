package com.hivemq.client.internal.util.collections;

import com.hivemq.client.annotations.Immutable;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.Contract;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.Nullable;
import com.hivemq.client.internal.util.Checks;
import com.hivemq.client.internal.util.collections.ImmutableList;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import java.util.Spliterator;
import java.util.Spliterators;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes5.dex */
@Immutable
class ImmutableArray<E> implements ImmutableList<E> {
    static final /* synthetic */ boolean $assertionsDisabled = false;

    @NotNull
    private final Object[] array;

    private class ArrayIterator implements ImmutableList.ImmutableListIterator<E> {
        private int index;

        ArrayIterator(int i10) {
            this.index = i10;
        }

        @Override // java.util.Iterator
        public void forEachRemaining(@Nullable Consumer<? super E> consumer) {
            Checks.notNull(consumer, "Consumer");
            while (hasNext()) {
                consumer.accept((Object) next());
            }
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public boolean hasNext() {
            return this.index < ImmutableArray.this.getToIndex();
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            return this.index > ImmutableArray.this.getFromIndex();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        @NotNull
        public E next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            Object[] objArr = ImmutableArray.this.array;
            int i10 = this.index;
            this.index = i10 + 1;
            return (E) objArr[i10];
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return this.index - ImmutableArray.this.getFromIndex();
        }

        @Override // java.util.ListIterator
        @NotNull
        public E previous() {
            if (!hasPrevious()) {
                throw new NoSuchElementException();
            }
            Object[] objArr = ImmutableArray.this.array;
            int i10 = this.index - 1;
            this.index = i10;
            return (E) objArr[i10];
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return (this.index - 1) - ImmutableArray.this.getFromIndex();
        }
    }

    private static class SubArray<E> extends ImmutableArray<E> {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        private final int fromIndex;
        private final int toIndex;

        SubArray(@NotNull Object[] objArr, int i10, int i11) {
            super(objArr);
            this.fromIndex = i10;
            this.toIndex = i11;
        }

        @Override // com.hivemq.client.internal.util.collections.ImmutableArray
        public int getFromIndex() {
            return this.fromIndex;
        }

        @Override // com.hivemq.client.internal.util.collections.ImmutableArray
        public int getToIndex() {
            return this.toIndex;
        }

        @Override // com.hivemq.client.internal.util.collections.ImmutableArray, com.hivemq.client.internal.util.collections.ImmutableList, java.util.List
        @NotNull
        public /* bridge */ /* synthetic */ ListIterator listIterator(int i10) {
            return super.listIterator(i10);
        }

        @Override // com.hivemq.client.internal.util.collections.ImmutableArray, com.hivemq.client.internal.util.collections.ImmutableList, java.util.List
        @NotNull
        public /* bridge */ /* synthetic */ List subList(int i10, int i11) {
            return super.subList(i10, i11);
        }

        @Override // com.hivemq.client.internal.util.collections.ImmutableList
        @NotNull
        public ImmutableList<E> trim() {
            return new ImmutableArray(toArray());
        }
    }

    ImmutableArray(@NotNull Object[] objArr) {
        this.array = objArr;
    }

    @Contract("null -> fail")
    @NotNull
    static <E> ImmutableList<E> of(@Nullable Object... objArr) {
        return of(objArr, "Immutable list");
    }

    @Override // java.util.List, java.util.Collection
    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof List)) {
            return false;
        }
        List list = (List) obj;
        int fromIndex = getFromIndex();
        int toIndex = getToIndex();
        if (toIndex - fromIndex != list.size()) {
            return false;
        }
        if (list instanceof RandomAccess) {
            while (fromIndex < toIndex) {
                if (!this.array[fromIndex].equals(list.get(fromIndex))) {
                    return false;
                }
                fromIndex++;
            }
        } else {
            Iterator<E> it = list.iterator();
            while (it.hasNext()) {
                int i10 = fromIndex + 1;
                if (!this.array[fromIndex].equals(it.next())) {
                    return false;
                }
                fromIndex = i10;
            }
        }
        return true;
    }

    @Override // java.lang.Iterable
    public void forEach(@Nullable Consumer<? super E> consumer) {
        Checks.notNull(consumer, "Consumer");
        int toIndex = getToIndex();
        for (int fromIndex = getFromIndex(); fromIndex < toIndex; fromIndex++) {
            consumer.accept(this.array[fromIndex]);
        }
    }

    @Override // com.hivemq.client.internal.util.collections.ImmutableList, java.util.List
    @NotNull
    public E get(int i10) {
        return (E) this.array[Checks.index(i10, size()) + getFromIndex()];
    }

    int getFromIndex() {
        return 0;
    }

    int getToIndex() {
        return this.array.length;
    }

    @Override // java.util.List, java.util.Collection
    public int hashCode() {
        int toIndex = getToIndex();
        int iHashCode = 1;
        for (int fromIndex = getFromIndex(); fromIndex < toIndex; fromIndex++) {
            iHashCode = (iHashCode * 31) + this.array[fromIndex].hashCode();
        }
        return iHashCode;
    }

    @Override // java.util.List
    public int indexOf(@Nullable Object obj) {
        if (obj == null) {
            return -1;
        }
        int fromIndex = getFromIndex();
        int toIndex = getToIndex();
        for (int i10 = fromIndex; i10 < toIndex; i10++) {
            if (obj.equals(this.array[i10])) {
                return i10 - fromIndex;
            }
        }
        return -1;
    }

    @Override // java.util.List
    public int lastIndexOf(@Nullable Object obj) {
        if (obj == null) {
            return -1;
        }
        int fromIndex = getFromIndex();
        for (int toIndex = getToIndex() - 1; toIndex >= fromIndex; toIndex--) {
            if (obj.equals(this.array[toIndex])) {
                return toIndex - fromIndex;
            }
        }
        return -1;
    }

    @Override // java.util.List, java.util.Collection
    public int size() {
        return getToIndex() - getFromIndex();
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    @NotNull
    public Spliterator<E> spliterator() {
        return Spliterators.spliterator(this.array, getFromIndex(), getToIndex(), 1296);
    }

    @Override // java.util.List, java.util.Collection
    @NotNull
    public Object[] toArray() {
        return Arrays.copyOfRange(this.array, getFromIndex(), getToIndex());
    }

    @NotNull
    public String toString() {
        int fromIndex = getFromIndex();
        int toIndex = getToIndex();
        StringBuilder sb2 = new StringBuilder("[");
        while (true) {
            int i10 = fromIndex + 1;
            sb2.append(this.array[fromIndex]);
            if (i10 == toIndex) {
                sb2.append(']');
                return sb2.toString();
            }
            sb2.append(", ");
            fromIndex = i10;
        }
    }

    @Contract("null, _ -> fail")
    @NotNull
    static <E> ImmutableList<E> of(@Nullable Object[] objArr, @NotNull String str) {
        return new ImmutableArray(Checks.elementsNotNull(objArr, str));
    }

    @Override // com.hivemq.client.internal.util.collections.ImmutableList, java.util.List
    @NotNull
    public ImmutableList.ImmutableListIterator<E> listIterator(int i10) {
        return new ArrayIterator(Checks.cursorIndex(i10, size()) + getFromIndex());
    }

    @Override // com.hivemq.client.internal.util.collections.ImmutableList, java.util.List
    @NotNull
    public ImmutableList<E> subList(int i10, int i11) {
        int size = size();
        Checks.indexRange(i10, i11, size);
        int fromIndex = getFromIndex();
        int i12 = i11 - i10;
        return i12 != 0 ? i12 != 1 ? i12 == size ? this : new SubArray(this.array, i10 + fromIndex, fromIndex + i11) : new ImmutableElement(this.array[fromIndex + i10]) : ImmutableEmptyList.of();
    }

    @Override // java.util.List, java.util.Collection
    public <T> T[] toArray(@Nullable T[] tArr) {
        Checks.notNull(tArr, "Array");
        int size = size();
        if (tArr.length < size) {
            tArr = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), size));
        } else if (tArr.length > size) {
            tArr[size] = null;
        }
        System.arraycopy(this.array, getFromIndex(), tArr, 0, size);
        return tArr;
    }
}