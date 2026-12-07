package com.hivemq.client.internal.util.collections;

import com.hivemq.client.internal.annotations.NotThreadSafe;
import com.hivemq.client.internal.shaded.org.jetbrains.annotations.NotNull;
import com.hivemq.client.internal.util.collections.NodeList;

/* JADX INFO: loaded from: classes5.dex */
@NotThreadSafe
public class HandleList<E> extends NodeList<Handle<E>> {

    public static class Handle<E> extends NodeList.Node<Handle<E>> {

        @NotNull
        private final E element;

        Handle(@NotNull E e10) {
            this.element = e10;
        }

        @NotNull
        public E getElement() {
            return this.element;
        }
    }

    @NotNull
    public Handle<E> add(@NotNull E e10) {
        Handle<E> handle = new Handle<>(e10);
        add(handle);
        return handle;
    }
}