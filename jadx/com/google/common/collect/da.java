package com.google.common.collect;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: SortedLists.java */
/* JADX INFO: loaded from: classes4.dex */
@z3
@com.google.common.annotations.b
final class da {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: SortedLists.java */
    static abstract class b {
        public static final b NEXT_LOWER = new a("NEXT_LOWER", 0);
        public static final b NEXT_HIGHER = new C0863b("NEXT_HIGHER", 1);
        public static final b INVERTED_INSERTION_INDEX = new c("INVERTED_INSERTION_INDEX", 2);
        private static final /* synthetic */ b[] $VALUES = a();

        /* JADX INFO: compiled from: SortedLists.java */
        enum a extends b {
            a(String $enum$name, int $enum$ordinal) {
                super($enum$name, $enum$ordinal);
            }

            @Override // com.google.common.collect.da.b
            int b(int higherIndex) {
                return higherIndex - 1;
            }
        }

        /* JADX INFO: renamed from: com.google.common.collect.da$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: SortedLists.java */
        enum C0863b extends b {
            C0863b(String $enum$name, int $enum$ordinal) {
                super($enum$name, $enum$ordinal);
            }

            @Override // com.google.common.collect.da.b
            public int b(int higherIndex) {
                return higherIndex;
            }
        }

        /* JADX INFO: compiled from: SortedLists.java */
        enum c extends b {
            c(String $enum$name, int $enum$ordinal) {
                super($enum$name, $enum$ordinal);
            }

            @Override // com.google.common.collect.da.b
            public int b(int higherIndex) {
                return ~higherIndex;
            }
        }

        private b(String $enum$name, int $enum$ordinal) {
        }

        private static /* synthetic */ b[] a() {
            return new b[]{NEXT_LOWER, NEXT_HIGHER, INVERTED_INSERTION_INDEX};
        }

        public static b valueOf(String name) {
            return (b) Enum.valueOf(b.class, name);
        }

        public static b[] values() {
            return (b[]) $VALUES.clone();
        }

        abstract int b(int higherIndex);

        b(String str, int i10, a aVar) {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: SortedLists.java */
    static abstract class c {
        public static final c ANY_PRESENT = new a("ANY_PRESENT", 0);
        public static final c LAST_PRESENT = new b("LAST_PRESENT", 1);
        public static final c FIRST_PRESENT = new C0864c("FIRST_PRESENT", 2);
        public static final c FIRST_AFTER = new d("FIRST_AFTER", 3);
        public static final c LAST_BEFORE = new e("LAST_BEFORE", 4);
        private static final /* synthetic */ c[] $VALUES = a();

        /* JADX INFO: compiled from: SortedLists.java */
        enum a extends c {
            a(String $enum$name, int $enum$ordinal) {
                super($enum$name, $enum$ordinal);
            }

            @Override // com.google.common.collect.da.c
            <E> int b(Comparator<? super E> comparator, @a9 E key, List<? extends E> list, int foundIndex) {
                return foundIndex;
            }
        }

        /* JADX INFO: compiled from: SortedLists.java */
        enum b extends c {
            b(String $enum$name, int $enum$ordinal) {
                super($enum$name, $enum$ordinal);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.google.common.collect.da.c
            <E> int b(Comparator<? super E> comparator, @a9 E e10, List<? extends E> list, int i10) {
                int size = list.size() - 1;
                while (i10 < size) {
                    int i11 = ((i10 + size) + 1) >>> 1;
                    if (comparator.compare(list.get(i11), e10) > 0) {
                        size = i11 - 1;
                    } else {
                        i10 = i11;
                    }
                }
                return i10;
            }
        }

        /* JADX INFO: renamed from: com.google.common.collect.da$c$c, reason: collision with other inner class name */
        /* JADX INFO: compiled from: SortedLists.java */
        enum C0864c extends c {
            C0864c(String $enum$name, int $enum$ordinal) {
                super($enum$name, $enum$ordinal);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.google.common.collect.da.c
            <E> int b(Comparator<? super E> comparator, @a9 E e10, List<? extends E> list, int i10) {
                int i11 = 0;
                while (i11 < i10) {
                    int i12 = (i11 + i10) >>> 1;
                    if (comparator.compare(list.get(i12), e10) < 0) {
                        i11 = i12 + 1;
                    } else {
                        i10 = i12;
                    }
                }
                return i11;
            }
        }

        /* JADX INFO: compiled from: SortedLists.java */
        enum d extends c {
            d(String $enum$name, int $enum$ordinal) {
                super($enum$name, $enum$ordinal);
            }

            @Override // com.google.common.collect.da.c
            public <E> int b(Comparator<? super E> comparator, @a9 E key, List<? extends E> list, int foundIndex) {
                return c.LAST_PRESENT.b(comparator, key, list, foundIndex) + 1;
            }
        }

        /* JADX INFO: compiled from: SortedLists.java */
        enum e extends c {
            e(String $enum$name, int $enum$ordinal) {
                super($enum$name, $enum$ordinal);
            }

            @Override // com.google.common.collect.da.c
            public <E> int b(Comparator<? super E> comparator, @a9 E key, List<? extends E> list, int foundIndex) {
                return c.FIRST_PRESENT.b(comparator, key, list, foundIndex) - 1;
            }
        }

        private c(String $enum$name, int $enum$ordinal) {
        }

        private static /* synthetic */ c[] a() {
            return new c[]{ANY_PRESENT, LAST_PRESENT, FIRST_PRESENT, FIRST_AFTER, LAST_BEFORE};
        }

        public static c valueOf(String name) {
            return (c) Enum.valueOf(c.class, name);
        }

        public static c[] values() {
            return (c[]) $VALUES.clone();
        }

        abstract <E> int b(Comparator<? super E> comparator, @a9 E key, List<? extends E> list, int foundIndex);

        c(String str, int i10, a aVar) {
        }
    }

    private da() {
    }

    public static <E, K extends Comparable> int a(List<E> list, com.google.common.base.t<? super E, K> keyFunction, K key, c presentBehavior, b absentBehavior) {
        key.getClass();
        return b(list, keyFunction, key, s8.f83305e, presentBehavior, absentBehavior);
    }

    public static <E, K> int b(List<E> list, com.google.common.base.t<? super E, K> keyFunction, @a9 K key, Comparator<? super K> keyComparator, c presentBehavior, b absentBehavior) {
        return d(w7.D(list, keyFunction), key, keyComparator, presentBehavior, absentBehavior);
    }

    public static <E extends Comparable> int c(List<? extends E> list, E e10, c presentBehavior, b absentBehavior) {
        e10.getClass();
        return d(list, e10, s8.f83305e, presentBehavior, absentBehavior);
    }

    public static <E> int d(List<? extends E> list, @a9 E e10, Comparator<? super E> comparator, c cVar, b bVar) {
        comparator.getClass();
        list.getClass();
        cVar.getClass();
        bVar.getClass();
        if (!(list instanceof RandomAccess)) {
            list = new ArrayList(list);
        }
        int size = list.size() - 1;
        int i10 = 0;
        while (i10 <= size) {
            int i11 = (i10 + size) >>> 1;
            int iCompare = comparator.compare(e10, list.get(i11));
            if (iCompare < 0) {
                size = i11 - 1;
            } else {
                if (iCompare <= 0) {
                    return i10 + cVar.b(comparator, e10, list.subList(i10, size + 1), i11 - i10);
                }
                i10 = i11 + 1;
            }
        }
        return bVar.b(i10);
    }
}