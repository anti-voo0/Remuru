package com.hivemq.client.internal.util.collections;

import com.hivemq.client.annotations.Immutable;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.Contract;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.Nullable;
import com.hivemq.client.internal.util.Checks;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import java.util.function.Predicate;
import java.util.function.UnaryOperator;

/* JADX INFO: loaded from: classes5.dex */
@Immutable
public interface ImmutableList<E> extends List<E>, RandomAccess {

    public interface ImmutableListIterator<E> extends ListIterator<E> {
        @Override // java.util.ListIterator
        @Deprecated
        default void add(@Nullable E e10) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        @Deprecated
        default void remove() {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.ListIterator
        @Deprecated
        default void set(@Nullable E e10) {
            throw new UnsupportedOperationException();
        }
    }

    @NotNull
    static <E> Builder<E> builder() {
        return new Builder<>();
    }

    @Contract("null -> fail")
    @NotNull
    static <E> ImmutableList<E> copyOf(@Nullable E[] eArr) {
        return copyOf(eArr, "Immutable list");
    }

    @NotNull
    static <E> ImmutableList<E> of() {
        return ImmutableEmptyList.of();
    }

    @Override // java.util.List, java.util.Collection
    @Deprecated
    default boolean add(@Nullable E e10) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List, java.util.Collection
    @Deprecated
    default boolean addAll(@NotNull Collection<? extends E> collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List, java.util.Collection
    @Deprecated
    default void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List, java.util.Collection
    default boolean contains(@Nullable Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.List, java.util.Collection
    default boolean containsAll(@NotNull Collection<?> collection) {
        Checks.notNull(collection, "Collection");
        Iterator<?> it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.List
    @NotNull
    E get(int i10);

    @Override // java.util.List, java.util.Collection
    default boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.List
    @NotNull
    ImmutableListIterator<E> listIterator(int i10);

    @Override // java.util.List, java.util.Collection
    @Deprecated
    default boolean remove(@Nullable Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List, java.util.Collection
    @Deprecated
    default boolean removeAll(@NotNull Collection<?> collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    @Deprecated
    default boolean removeIf(@NotNull Predicate<? super E> predicate) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    @Deprecated
    default void replaceAll(@NotNull UnaryOperator<E> unaryOperator) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List, java.util.Collection
    @Deprecated
    default boolean retainAll(@NotNull Collection<?> collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    @Nullable
    @Deprecated
    default E set(int i10, @Nullable E e10) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    @Deprecated
    default void sort(@Nullable Comparator<? super E> comparator) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    @NotNull
    ImmutableList<E> subList(int i10, int i11);

    @NotNull
    default ImmutableList<E> trim() {
        return this;
    }

    public static class Builder<E> {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        private static final int INITIAL_CAPACITY = 4;

        @NotNull
        private Object[] array;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @Nullable
        private E f91450e;
        private int size;

        @NotNull
        private Object[] ensureCapacity(int i10) {
            Object[] objArr = this.array;
            if (objArr == null) {
                this.array = new Object[Math.max(4, i10)];
            } else if (i10 > objArr.length) {
                this.array = Arrays.copyOf(objArr, Math.max(newCapacity(objArr.length), i10), Object[].class);
            }
            E e10 = this.f91450e;
            if (e10 != null) {
                this.array[0] = e10;
                this.f91450e = null;
            }
            return this.array;
        }

        @NotNull
        static <E> E first(@NotNull Collection<E> collection) {
            return collection instanceof List ? (E) ((List) collection).get(0) : collection.iterator().next();
        }

        private int newCapacity(int i10) {
            return i10 + (i10 >> 1);
        }

        @NotNull
        public Builder<E> add(@NotNull E e10) {
            Checks.notNull(e10, "Immutable list element");
            int i10 = this.size;
            if (i10 == 0) {
                this.f91450e = e10;
                this.size = 1;
                return this;
            }
            int i11 = i10 + 1;
            ensureCapacity(i11)[this.size] = e10;
            this.size = i11;
            return this;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @NotNull
        public Builder<E> addAll(@NotNull Collection<? extends E> collection) {
            Checks.notNull(collection, "Immutable list elements");
            int size = collection.size();
            if (size != 0) {
                if (size != 1) {
                    int i10 = this.size + size;
                    Object[] objArrEnsureCapacity = ensureCapacity(i10);
                    if ((collection instanceof List) && (collection instanceof RandomAccess)) {
                        List list = (List) collection;
                        for (int i11 = 0; i11 < size; i11++) {
                            objArrEnsureCapacity[this.size + i11] = Checks.notNull(list.get(i11), "Immutable list");
                        }
                    } else {
                        int i12 = this.size;
                        Iterator<? extends E> it = collection.iterator();
                        while (it.hasNext()) {
                            objArrEnsureCapacity[i12] = Checks.notNull(it.next(), "Immutable list");
                            i12++;
                        }
                    }
                    this.size = i10;
                    return this;
                }
                add(first(collection));
            }
            return this;
        }

        @NotNull
        public ImmutableList<E> build() {
            int i10 = this.size;
            if (i10 == 0) {
                return ImmutableEmptyList.of();
            }
            if (i10 == 1) {
                return new ImmutableElement(this.f91450e);
            }
            Object[] objArr = this.array;
            return objArr.length == i10 ? new ImmutableArray(objArr) : new ImmutableArray(Arrays.copyOfRange(objArr, 0, i10, Object[].class));
        }

        public void ensureFree(int i10) {
            int i11 = this.size + i10;
            if (i11 > 1) {
                ensureCapacity(i11);
            }
        }

        public int getSize() {
            return this.size;
        }

        private Builder() {
        }

        private Builder(int i10) {
            if (i10 > 1) {
                this.array = new Object[i10];
            }
        }
    }

    @NotNull
    static <E> Builder<E> builder(int i10) {
        return new Builder<>(i10);
    }

    @Contract("null, _ -> fail")
    @NotNull
    static <E> ImmutableList<E> copyOf(@Nullable E[] eArr, @NotNull String str) {
        Checks.notNull(eArr, str);
        int length = eArr.length;
        return length != 0 ? length != 1 ? ImmutableArray.of(Arrays.copyOf(eArr, eArr.length, Object[].class), str) : ImmutableElement.of((Object) eArr[0], str) : ImmutableEmptyList.of();
    }

    @Contract("null -> fail")
    @NotNull
    static <E> ImmutableList<E> of(@Nullable E e10) {
        return ImmutableElement.of((Object) e10);
    }

    @Override // java.util.List
    @Deprecated
    default void add(int i10, @Nullable E e10) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    @Deprecated
    default boolean addAll(int i10, @NotNull Collection<? extends E> collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    @NotNull
    default ImmutableListIterator<E> iterator() {
        return listIterator();
    }

    @Override // java.util.List
    @Nullable
    @Deprecated
    default E remove(int i10) {
        throw new UnsupportedOperationException();
    }

    @Contract("null, _ -> fail; _, null -> fail")
    @NotNull
    static <E> ImmutableList<E> of(@Nullable E e10, @Nullable E e11) {
        return ImmutableArray.of(e10, e11);
    }

    @Override // java.util.List
    @NotNull
    default ImmutableListIterator<E> listIterator() {
        return listIterator(0);
    }

    @Contract("null, _, _ -> fail; _, null, _ -> fail; _, _, null -> fail")
    @NotNull
    static <E> ImmutableList<E> of(@Nullable E e10, @Nullable E e11, @Nullable E e12) {
        return ImmutableArray.of(e10, e11, e12);
    }

    @SafeVarargs
    @Contract("null, _, _, _ -> fail; _, null, _, _ -> fail; _, _, null, _ -> fail; _, _, _, null -> fail")
    @NotNull
    static <E> ImmutableList<E> of(@Nullable E e10, @Nullable E e11, @Nullable E e12, @Nullable E... eArr) {
        Checks.notNull(eArr, "Immutable list elements");
        Object[] objArr = new Object[eArr.length + 3];
        objArr[0] = e10;
        objArr[1] = e11;
        objArr[2] = e12;
        System.arraycopy(eArr, 0, objArr, 3, eArr.length);
        return ImmutableArray.of(objArr);
    }

    @Contract("null -> fail")
    @NotNull
    static <E> ImmutableList<E> copyOf(@Nullable Collection<? extends E> collection) {
        return copyOf(collection, "Immutable list");
    }

    @Contract("null, _ -> fail")
    @NotNull
    static <E> ImmutableList<E> copyOf(@Nullable Collection<? extends E> collection, @NotNull String str) {
        Checks.notNull(collection, str);
        if (collection instanceof ImmutableList) {
            return ((ImmutableList) collection).trim();
        }
        int size = collection.size();
        if (size == 0) {
            return ImmutableEmptyList.of();
        }
        if (size != 1) {
            return ImmutableArray.of(collection.toArray(), str);
        }
        return ImmutableElement.of(Builder.first(collection), str);
    }
}