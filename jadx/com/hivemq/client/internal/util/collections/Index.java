package com.hivemq.client.internal.util.collections;

import com.hivemq.client.internal.annotations.NotThreadSafe;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.Nullable;
import com.hivemq.client.internal.util.Pow2Util;
import java.util.Arrays;
import java.util.NoSuchElementException;
import java.util.function.Consumer;
import java.util.function.Function;

/* JADX INFO: loaded from: classes5.dex */
@NotThreadSafe
public class Index<E, K> {
    private static final int MAX_CAPACITY = 1073741824;
    private int nodeCount;
    private int nodeThreshold;
    private int size;

    @NotNull
    private final Spec<E, K> spec;

    @Nullable
    private Object[] table;

    private static class Node {
        final int hash;

        @NotNull
        Object next;

        @NotNull
        Object value;

        Node(int i10, @NotNull Object obj, @NotNull Object obj2) {
            this.hash = i10;
            this.value = obj;
            this.next = obj2;
        }
    }

    public static class Spec<E, K> {
        private static final int DEFAULT_MIN_CAPACITY = 16;
        private static final float DEFAULT_NODE_THRESHOLD_FACTOR = 0.25f;

        @NotNull
        final Function<? super E, ? extends K> keyFunction;
        final int minCapacity;
        final float nodeThresholdFactor;

        public Spec(@NotNull Function<? super E, ? extends K> function) {
            this(function, 16, DEFAULT_NODE_THRESHOLD_FACTOR);
        }

        public Spec(@NotNull Function<? super E, ? extends K> function, int i10) {
            this(function, i10, DEFAULT_NODE_THRESHOLD_FACTOR);
        }

        public Spec(@NotNull Function<? super E, ? extends K> function, float f10) {
            this(function, 16, f10);
        }

        public Spec(@NotNull Function<? super E, ? extends K> function, int i10, float f10) {
            this.keyFunction = function;
            this.minCapacity = i10;
            this.nodeThresholdFactor = f10;
        }
    }

    public Index(@NotNull Spec<E, K> spec) {
        this.spec = spec;
        int iRoundToPowerOf2Bits = 1 << Pow2Util.roundToPowerOf2Bits(spec.minCapacity);
        this.table = new Object[iRoundToPowerOf2Bits];
        calcThresholds(iRoundToPowerOf2Bits);
    }

    private void added() {
        this.size++;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x009a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void addedNode() {
        Object[] objArr;
        int i10;
        Object obj;
        int i11 = this.nodeCount + 1;
        this.nodeCount = i11;
        if (i11 > this.nodeThreshold) {
            Object[] objArr2 = this.table;
            if (objArr2.length < 1073741824) {
                int length = objArr2.length;
                int i12 = length << 1;
                int i13 = i12 - 1;
                Object[] objArr3 = new Object[i12];
                int i14 = 0;
                int i15 = 0;
                while (i14 < length) {
                    Object obj2 = objArr2[i14];
                    if (obj2 == null) {
                        objArr = objArr2;
                    } else if (obj2.getClass() == Node.class) {
                        Node node = (Node) obj2;
                        int i16 = i14 + length;
                        Node node2 = null;
                        Node node3 = null;
                        Node node4 = null;
                        Node node5 = null;
                        while (true) {
                            if ((node.hash & i13) == i14) {
                                if (node3 == null) {
                                    objArr3[i14] = node;
                                } else {
                                    node3.next = node;
                                    node4 = node3;
                                }
                                node3 = node;
                            } else {
                                if (node2 == null) {
                                    objArr3[i16] = node;
                                } else {
                                    node2.next = node;
                                    node5 = node2;
                                }
                                node2 = node;
                            }
                            i10 = i15 + 1;
                            obj = node.next;
                            objArr = objArr2;
                            if (obj.getClass() != Node.class) {
                                break;
                            }
                            node = (Node) obj;
                            i15 = i10;
                            objArr2 = objArr;
                        }
                        E eCast = cast(obj);
                        if ((this.spec.keyFunction.apply(eCast).hashCode() & i13) == i14) {
                            if (node3 == null) {
                                objArr3[i14] = eCast;
                            } else {
                                node3.next = eCast;
                            }
                            if (node2 == null) {
                                i15 = i10;
                            } else if (node5 == null) {
                                objArr3[i16] = node2.value;
                            } else {
                                node5.next = node2.value;
                            }
                        } else {
                            if (node2 == null) {
                                objArr3[i16] = eCast;
                            } else {
                                node2.next = eCast;
                            }
                            if (node3 != null) {
                                if (node4 == null) {
                                    objArr3[i14] = node3.value;
                                } else {
                                    node4.next = node3.value;
                                }
                            }
                        }
                    } else {
                        objArr = objArr2;
                        objArr3[this.spec.keyFunction.apply(cast(obj2)).hashCode() & i13] = obj2;
                    }
                    i14++;
                    objArr2 = objArr;
                }
                this.table = objArr3;
                this.nodeCount = i15;
                calcThresholds(i12);
            }
        }
    }

    private void calcThresholds(int i10) {
        this.nodeThreshold = (int) (i10 * this.spec.nodeThresholdFactor);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    private E cast(@NotNull Object obj) {
        return obj;
    }

    private void removed() {
        Node node;
        Object obj;
        int i10 = this.size - 1;
        this.size = i10;
        if (i10 < this.nodeThreshold) {
            Object[] objArr = this.table;
            if (objArr.length > this.spec.minCapacity) {
                int length = objArr.length;
                int i11 = length >> 1;
                Object[] objArr2 = new Object[i11];
                int i12 = this.nodeCount;
                System.arraycopy(objArr, 0, objArr2, 0, i11);
                for (int i13 = i11; i13 < length; i13++) {
                    Object obj2 = objArr[i13];
                    if (obj2 != null) {
                        int i14 = i13 - i11;
                        Object obj3 = objArr2[i14];
                        if (obj3 == null) {
                            objArr2[i14] = obj2;
                        } else {
                            if (obj3.getClass() == Node.class) {
                                while (true) {
                                    node = (Node) obj3;
                                    obj = node.next;
                                    if (obj.getClass() != Node.class) {
                                        break;
                                    } else {
                                        obj3 = obj;
                                    }
                                }
                                node.next = new Node(this.spec.keyFunction.apply(cast(obj)).hashCode(), obj, obj2);
                            } else {
                                objArr2[i14] = new Node(this.spec.keyFunction.apply(cast(obj3)).hashCode(), obj3, obj2);
                            }
                            i12++;
                        }
                    }
                }
                this.table = objArr2;
                this.nodeCount = i12;
                calcThresholds(i11);
            }
        }
    }

    private void removedNode() {
        this.nodeCount--;
    }

    @NotNull
    public E any() {
        for (Object obj : this.table) {
            if (obj != null) {
                return obj.getClass() == Node.class ? cast(((Node) obj).value) : cast(obj);
            }
        }
        throw new NoSuchElementException();
    }

    public void clear() {
        if (this.size > 0) {
            Object[] objArr = this.table;
            int length = objArr.length;
            int i10 = this.spec.minCapacity;
            if (length == i10) {
                Arrays.fill(objArr, (Object) null);
            } else {
                this.table = new Object[i10];
            }
            this.size = 0;
            this.nodeCount = 0;
            calcThresholds(this.spec.minCapacity);
        }
    }

    public void forEach(@NotNull Consumer<? super E> consumer) {
        for (Object obj : this.table) {
            if (obj != null) {
                if (obj.getClass() == Node.class) {
                    do {
                        Node node = (Node) obj;
                        consumer.accept(cast(node.value));
                        obj = node.next;
                    } while (obj.getClass() == Node.class);
                    consumer.accept(cast(obj));
                } else {
                    consumer.accept(cast(obj));
                }
            }
        }
    }

    @Nullable
    public E get(@NotNull K k10) {
        Object[] objArr = this.table;
        int iHashCode = k10.hashCode();
        Object obj = objArr[(objArr.length - 1) & iHashCode];
        if (obj == null) {
            return null;
        }
        if (obj.getClass() != Node.class) {
            E eCast = cast(obj);
            if (this.spec.keyFunction.apply(eCast).equals(k10)) {
                return eCast;
            }
            return null;
        }
        do {
            Node node = (Node) obj;
            if (node.hash == iHashCode && this.spec.keyFunction.apply(cast(node.value)).equals(k10)) {
                return cast(node.value);
            }
            obj = node.next;
        } while (obj.getClass() == Node.class);
        E eCast2 = cast(obj);
        if (this.spec.keyFunction.apply(eCast2).equals(k10)) {
            return eCast2;
        }
        return null;
    }

    @Nullable
    public E put(@NotNull E e10) {
        return put(e10, true);
    }

    @Nullable
    public E putIfAbsent(@NotNull E e10) {
        return put(e10, false);
    }

    @Nullable
    public E remove(@NotNull K k10) {
        Object[] objArr = this.table;
        int iHashCode = k10.hashCode();
        int length = (objArr.length - 1) & iHashCode;
        Object obj = objArr[length];
        if (obj == null) {
            return null;
        }
        if (obj.getClass() != Node.class) {
            E eCast = cast(obj);
            if (!this.spec.keyFunction.apply(eCast).equals(k10)) {
                return null;
            }
            objArr[length] = null;
            removed();
            return eCast;
        }
        Node node = (Node) obj;
        if (node.hash == iHashCode && this.spec.keyFunction.apply(cast(node.value)).equals(k10)) {
            objArr[length] = node.next;
            removedNode();
            removed();
            return cast(node.value);
        }
        Object obj2 = node.next;
        if (obj2.getClass() != Node.class) {
            E eCast2 = cast(obj2);
            if (!this.spec.keyFunction.apply(eCast2).equals(k10)) {
                return null;
            }
            objArr[length] = node.value;
            removedNode();
            removed();
            return eCast2;
        }
        while (true) {
            Node node2 = (Node) obj2;
            if (node2.hash == iHashCode && this.spec.keyFunction.apply(cast(node2.value)).equals(k10)) {
                node.next = node2.next;
                removedNode();
                removed();
                return cast(node2.value);
            }
            obj2 = node2.next;
            if (obj2.getClass() != Node.class) {
                E eCast3 = cast(obj2);
                if (!this.spec.keyFunction.apply(eCast3).equals(k10)) {
                    return null;
                }
                node.next = node2.value;
                removedNode();
                removed();
                return eCast3;
            }
            node = node2;
        }
    }

    public int size() {
        return this.size;
    }

    @Nullable
    private E put(@NotNull E e10, boolean z10) {
        Object[] objArr = this.table;
        K kApply = this.spec.keyFunction.apply(e10);
        int iHashCode = kApply.hashCode();
        int length = (objArr.length - 1) & iHashCode;
        Object obj = objArr[length];
        if (obj == null) {
            objArr[length] = e10;
            added();
            return null;
        }
        if (obj.getClass() != Node.class) {
            E eCast = cast(obj);
            K kApply2 = this.spec.keyFunction.apply(eCast);
            if (kApply2.equals(kApply)) {
                if (z10) {
                    objArr[length] = e10;
                }
                return eCast;
            }
            objArr[length] = new Node(kApply2.hashCode(), obj, e10);
            added();
            addedNode();
            return null;
        }
        while (true) {
            Node node = (Node) obj;
            if (node.hash == iHashCode && this.spec.keyFunction.apply(cast(node.value)).equals(kApply)) {
                Object obj2 = node.value;
                if (z10) {
                    node.value = e10;
                }
                return cast(obj2);
            }
            Object obj3 = node.next;
            if (obj3.getClass() != Node.class) {
                E eCast2 = cast(obj3);
                K kApply3 = this.spec.keyFunction.apply(eCast2);
                if (kApply3.equals(kApply)) {
                    if (z10) {
                        node.next = e10;
                    }
                    return eCast2;
                }
                node.next = new Node(kApply3.hashCode(), obj3, e10);
                added();
                addedNode();
                return null;
            }
            obj = obj3;
        }
    }
}