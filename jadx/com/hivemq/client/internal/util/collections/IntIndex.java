package com.hivemq.client.internal.util.collections;

import com.hivemq.client.internal.annotations.NotThreadSafe;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.Nullable;
import com.hivemq.client.internal.util.Pow2Util;
import java.util.Arrays;
import java.util.function.Consumer;
import java.util.function.ToIntFunction;

/* JADX INFO: loaded from: classes5.dex */
@NotThreadSafe
public class IntIndex<E> {
    private static final int MAX_CAPACITY = 1073741824;
    private int nodeCount;
    private int nodeThreshold;
    private int size;

    @NotNull
    private final Spec<E> spec;

    @Nullable
    private Object[] table;

    private static class Node {
        final int key;

        @NotNull
        Object next;

        @NotNull
        Object value;

        Node(int i10, @NotNull Object obj, @NotNull Object obj2) {
            this.key = i10;
            this.value = obj;
            this.next = obj2;
        }
    }

    public static class Spec<E> {
        private static final int DEFAULT_MIN_CAPACITY = 16;
        private static final float DEFAULT_NODE_THRESHOLD_FACTOR = 0.25f;

        @NotNull
        final ToIntFunction<? super E> keyFunction;
        final int minCapacity;
        final float nodeThresholdFactor;

        public Spec(@NotNull ToIntFunction<? super E> toIntFunction) {
            this(toIntFunction, 16, DEFAULT_NODE_THRESHOLD_FACTOR);
        }

        public Spec(@NotNull ToIntFunction<? super E> toIntFunction, int i10) {
            this(toIntFunction, i10, DEFAULT_NODE_THRESHOLD_FACTOR);
        }

        public Spec(@NotNull ToIntFunction<? super E> toIntFunction, float f10) {
            this(toIntFunction, 16, f10);
        }

        public Spec(@NotNull ToIntFunction<? super E> toIntFunction, int i10, float f10) {
            this.keyFunction = toIntFunction;
            this.minCapacity = i10;
            this.nodeThresholdFactor = f10;
        }
    }

    public IntIndex(@NotNull Spec<E> spec) {
        this.spec = spec;
        int iRoundToPowerOf2Bits = 1 << Pow2Util.roundToPowerOf2Bits(spec.minCapacity);
        this.table = new Object[iRoundToPowerOf2Bits];
        calcThresholds(iRoundToPowerOf2Bits);
    }

    private void added() {
        this.size++;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0096  */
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
                            if ((node.key & i13) == i14) {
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
                        if ((this.spec.keyFunction.applyAsInt(eCast) & i13) == i14) {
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
                        objArr3[this.spec.keyFunction.applyAsInt(cast(obj2)) & i13] = obj2;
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
                                node.next = new Node(this.spec.keyFunction.applyAsInt(cast(obj)), obj, obj2);
                            } else {
                                objArr2[i14] = new Node(this.spec.keyFunction.applyAsInt(cast(obj3)), obj3, obj2);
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
    public E get(int i10) {
        Object obj = this.table[(r0.length - 1) & i10];
        if (obj == null) {
            return null;
        }
        if (obj.getClass() != Node.class) {
            E eCast = cast(obj);
            if (this.spec.keyFunction.applyAsInt(eCast) == i10) {
                return eCast;
            }
            return null;
        }
        do {
            Node node = (Node) obj;
            if (node.key == i10) {
                return cast(node.value);
            }
            obj = node.next;
        } while (obj.getClass() == Node.class);
        E eCast2 = cast(obj);
        if (this.spec.keyFunction.applyAsInt(eCast2) == i10) {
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
    public E remove(int i10) {
        Object[] objArr = this.table;
        int length = (objArr.length - 1) & i10;
        Object obj = objArr[length];
        if (obj == null) {
            return null;
        }
        if (obj.getClass() != Node.class) {
            E eCast = cast(obj);
            if (this.spec.keyFunction.applyAsInt(eCast) != i10) {
                return null;
            }
            objArr[length] = null;
            removed();
            return eCast;
        }
        Node node = (Node) obj;
        if (node.key == i10) {
            objArr[length] = node.next;
            removedNode();
            removed();
            return cast(node.value);
        }
        Object obj2 = node.next;
        if (obj2.getClass() != Node.class) {
            E eCast2 = cast(obj2);
            if (this.spec.keyFunction.applyAsInt(eCast2) != i10) {
                return null;
            }
            objArr[length] = node.value;
            removedNode();
            removed();
            return eCast2;
        }
        while (true) {
            Node node2 = (Node) obj2;
            if (node2.key == i10) {
                node.next = node2.next;
                removedNode();
                removed();
                return cast(node2.value);
            }
            obj2 = node2.next;
            if (obj2.getClass() != Node.class) {
                E eCast3 = cast(obj2);
                if (this.spec.keyFunction.applyAsInt(eCast3) != i10) {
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
        int iApplyAsInt = this.spec.keyFunction.applyAsInt(e10);
        int length = (objArr.length - 1) & iApplyAsInt;
        Object obj = objArr[length];
        if (obj == null) {
            objArr[length] = e10;
            added();
            return null;
        }
        if (obj.getClass() != Node.class) {
            E eCast = cast(obj);
            int iApplyAsInt2 = this.spec.keyFunction.applyAsInt(eCast);
            if (iApplyAsInt2 == iApplyAsInt) {
                if (z10) {
                    objArr[length] = e10;
                }
                return eCast;
            }
            objArr[length] = new Node(iApplyAsInt2, obj, e10);
            added();
            addedNode();
            return null;
        }
        while (true) {
            Node node = (Node) obj;
            if (node.key == iApplyAsInt) {
                Object obj2 = node.value;
                if (z10) {
                    node.value = e10;
                }
                return cast(obj2);
            }
            Object obj3 = node.next;
            if (obj3.getClass() != Node.class) {
                E eCast2 = cast(obj3);
                int iApplyAsInt3 = this.spec.keyFunction.applyAsInt(eCast2);
                if (iApplyAsInt3 == iApplyAsInt) {
                    if (z10) {
                        node.next = e10;
                    }
                    return eCast2;
                }
                node.next = new Node(iApplyAsInt3, obj3, e10);
                added();
                addedNode();
                return null;
            }
            obj = obj3;
        }
    }
}